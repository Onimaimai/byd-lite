package com.byd.lite.range;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/** Display-only selection. Never changes the vehicle snapshot or sends commands. */
public final class RangeDisplay {
    private static Context app;
    private static SharedPreferences.OnSharedPreferenceChangeListener listener;
    private RangeDisplay() {}
    public static void init(Context context) {
        if (app != null) return;
        app = context.getApplicationContext();
        com.byd.lite.trip.CloudObservation.init(app);
        listener = (sp, key) -> {
            if ("use_estimated_range".equals(key) || "estimated_range_km".equals(key)) refreshWidgets();
        };
        app.getSharedPreferences("byd_range_estimate", 0).registerOnSharedPreferenceChangeListener(listener);
    }
    private static SharedPreferences data() { return app.getSharedPreferences("range_observation_v2", 0); }
    private static boolean vinOk(String v) { return v != null && v.matches("[A-HJ-NPR-Z0-9]{17}"); }
    public static void observation(String vin, long t, int soc, boolean noncharging) {
        if (app == null || !vinOk(vin)) return;
        data().edit().putLong(vin+"_obs", t).putInt(vin+"_soc", soc).putBoolean(vin+"_noncharging", noncharging).apply();
        recompute(vin);
    }
    public static synchronized void trip(Context context, String vin, long start, long end, double km) {
        if (app == null) init(context);
        if (!vinOk(vin) || start<=0 || end<=start || end>System.currentTimeMillis() || !Double.isFinite(km) || km<1) return;
        SharedPreferences p=data();
        if (end < p.getLong(vin+"_trip_end",0)) return;
        p.edit().putLong(vin+"_trip_start",start).putLong(vin+"_trip_end",end).putLong(vin+"_km",Double.doubleToRawLongBits(km)).apply();
        recompute(vin);
    }
    /**
     * 行程对齐：用户删除云端行程后，本地 _trip_* 仍残留着比现存最新行程更新的数据
     * （trip() 只接受更新的行程，永远不会被旧数据覆盖），导致动态续航继续使用被删行程。
     * 本方法在拉取行程列表后调用：若本地残留 _trip_end 比 latestEnd 更新则清除，
     * 随后正常喂入现存的行程即可重建估算链路。
     */
    public static void dropTripsAfter(String vin, long latestEnd) {
        if (app == null || !vinOk(vin) || latestEnd <= 0) return;
        SharedPreferences p = data();
        long stored = p.getLong(vin+"_trip_end", 0);
        if (stored > latestEnd) {
            p.edit().remove(vin+"_trip_start").remove(vin+"_trip_end").remove(vin+"_km").apply();
        }
    }
    /** Recent-50km average consumption (kWh/100km) from the same cloud status response. */
    public static void consumption(String vin, long t, double avg) {
        if (app == null || !vinOk(vin) || t<=0 || !Double.isFinite(avg) || avg<1 || avg>100) return;
        // 滚动平均：车端“最近50km”本身是滑动窗口，单次值受短期工况（暖风高峰/拥堵）影响波动大。
        // 取最近 5 次上报的均值作为 avg，平滑尖峰；容量推导（avg*sKm/sDrop）也随之更稳。
        SharedPreferences p=data();
        String hist=p.getString(vin+"_avg_hist","");
        java.util.List<Double> samples=new java.util.ArrayList<Double>();
        if (hist!=null && !hist.isEmpty()) {
            for (String s : hist.split(",")) {
                try { double v=Double.parseDouble(s); if (v>=1 && v<=100) samples.add(v); } catch (Exception ignored) {}
            }
        }
        samples.add(avg);
        while (samples.size()>5) samples.remove(0);
        double sum=0; for (double v : samples) sum+=v;
        double smooth=sum/samples.size();
        StringBuilder sb=new StringBuilder();
        for (double v : samples) { if (sb.length()>0) sb.append(','); sb.append(v); }
        data().edit().putLong(vin+"_avg",Double.doubleToRawLongBits(smooth))
            .putLong(vin+"_avg_t",t)
            .putString(vin+"_avg_hist",sb.toString()).apply();
        recompute(vin);
    }
    public static double avgFor(String vin) {
        if (app == null || !vinOk(vin)) return -1;
        double avg=Double.longBitsToDouble(data().getLong(vin+"_avg",0));
        return Double.isFinite(avg) && avg>=1 && avg<=100 ? avg : -1;
    }
    public static int socFor(String vin) {
        if (app == null || !vinOk(vin)) return -1;
        int soc=data().getInt(vin+"_soc",-1);
        return soc>=0 && soc<=100 ? soc : -1;
    }
    public static double remainingFor(String vin) {
        if (app == null || !vinOk(vin)) return -1;
        SharedPreferences p=data();
        if (p.getLong(vin+"_result_end",0)<=0 || p.getLong(vin+"_remaining_obs",0)<=0) return -1;
        double v=Double.longBitsToDouble(p.getLong(vin+"_remaining",0));
        return Double.isFinite(v) && v>0 && v<=3000 ? v : -1;
    }
    private static synchronized void recompute(String vin) {
        SharedPreferences p=data(); long start=p.getLong(vin+"_trip_start",0), end=p.getLong(vin+"_trip_end",0);
        if (start<=0 || end<=start) return;
        double km=Double.longBitsToDouble(p.getLong(vin+"_km",0));
        double avg=Double.longBitsToDouble(p.getLong(vin+"_avg",0));
        long avgT=p.getLong(vin+"_avg_t",0);
        int soc=p.getInt(vin+"_soc",-1);
        long obs=p.getLong(vin+"_obs",0);
        try (com.byd.lite.trip.BatteryHistory h=new com.byd.lite.trip.BatteryHistory(app)) {
            com.byd.lite.trip.RangeEstimator.Result r=h.estimate(vin,start,end,km);
            SharedPreferences.Editor e=p.edit();
            long prevEnd=p.getLong(vin+"_result_end",0);
            double cap=Double.longBitsToDouble(p.getLong(vin+"_capacity",0));
            boolean capValid=cap>=5 && cap<=200;
            double full=-1;
            if (r!=null && Double.isFinite(r.fullRangeKm) && r.fullRangeKm>=1 && r.fullRangeKm<=3000) {
                e.putLong(vin+"_result_end",end);
                // Only trips whose SOC drop is large enough to be meaningful calibrate capacity.
                // Integer SOC quantisation makes a 1-3% drop carry +/-20-30% error: a 9.2 km / 3%
                // trip once produced 47 kWh while a 3.9 km / 2% trip produced 30 kWh for the same car.
                // Qualifying trips are accumulated (sum km / sum drop) so the noise averages out.
                if (prevEnd!=end && r.socDropPercentPoints>=5 && km>=8) {
                    double sKm=Double.longBitsToDouble(p.getLong(vin+"_cal_km",0));
                    double sDrop=Double.longBitsToDouble(p.getLong(vin+"_cal_drop",0));
                    if (!Double.isFinite(sKm) || sKm<0 || sKm>5000) sKm=0;
                    if (!Double.isFinite(sDrop) || sDrop<0 || sDrop>500) sDrop=0;
                    sKm+=km; sDrop+=r.socDropPercentPoints;
                    e.putLong(vin+"_cal_km",Double.doubleToRawLongBits(sKm));
                    e.putLong(vin+"_cal_drop",Double.doubleToRawLongBits(sDrop));
                    if (Double.isFinite(avg) && avg>=1 && avg<=100 && sDrop>0) {
                        double derived=avg*sKm/sDrop;
                        if (derived>=5 && derived<=200) {
                            cap=derived; capValid=true;
                            e.putLong(vin+"_capacity",Double.doubleToRawLongBits(cap));
                        }
                    }
                }
                if (capValid && Double.isFinite(avg) && avg>=1 && avg<=100) full=cap*100.0/avg;
                else full=r.fullRangeKm;
                if (full>=1) e.putLong(vin+"_full",Double.doubleToRawLongBits(full));
            }
            // Dynamic range: current SOC * capacity / latest 50km average consumption.
            // Updated on every cloud status refresh (also while driving), using only the
            // last completed trip to learn capacity and the latest SOC/average for projection.
            double remaining=-1;
            if (soc>=0 && soc<=100) {
                if (capValid && Double.isFinite(avg) && avg>=1 && avg<=100) remaining=soc*cap/avg;
                else if (full>=1) remaining=full*soc/100.0;
            }
            if (remaining>0 && remaining<=3000 && obs>0) {
                e.putLong(vin+"_remaining",Double.doubleToRawLongBits(remaining));
                e.putLong(vin+"_remaining_obs",obs);
                e.putLong(vin+"_remaining_avg_t",avgT);
            } else {
                e.remove(vin+"_remaining").remove(vin+"_remaining_obs").remove(vin+"_remaining_avg_t");
            }
            e.apply();
        } catch (Exception ignored) { /* Keep last valid result until its own expiry. */ }
        refreshWidgets();
    }
    public static String text(int original, String vin) {
        String fallback=original+" km";
        if(app==null) return fallback;
        try {
            if (!app.getSharedPreferences("byd_range_estimate",0).getBoolean("use_estimated_range",false)) return fallback;
            if (!vinOk(vin)) return fallback;
            SharedPreferences p=data();
            long end=p.getLong(vin+"_result_end",0);
            double remaining=Double.longBitsToDouble(p.getLong(vin+"_remaining",0));
            int value=RangePolicy.estimate(System.currentTimeMillis(),p.getLong(vin+"_remaining_obs",0),p.getInt(vin+"_soc",-1),p.getBoolean(vin+"_noncharging",false),end,remaining);
            return value<0 ? fallback : value+" km";
        } catch (Exception ignored) { return fallback; }
    }
    /** Widget variant: no space between number and unit, matching the widget's "82%" battery style. */
    public static String compactText(int original, String vin) {
        return text(original, vin).replace(" ", "");
    }
    /** Compact single-line variant used only by the fixed-height home vehicle card. */
    public static String homeText(int original, String vin) {
        String fallback=original+" km";
        if(app==null) return original+" km";
        try {
            if (!app.getSharedPreferences("byd_range_estimate",0).getBoolean("use_estimated_range",false)) return original+" km";
            if (!vinOk(vin)) return fallback;
            SharedPreferences p=data();
            double remaining=Double.longBitsToDouble(p.getLong(vin+"_remaining",0));
            int value=RangePolicy.estimate(System.currentTimeMillis(),p.getLong(vin+"_remaining_obs",0),p.getInt(vin+"_soc",-1),p.getBoolean(vin+"_noncharging",false),p.getLong(vin+"_result_end",0),remaining);
            return value<0 ? fallback : value+" km·动态";
        } catch (Exception ignored) { return fallback; }
    }
    public static void refreshWidgets() {
        if (app == null) return;
        AppWidgetManager mgr = AppWidgetManager.getInstance(app);
        for (String name : new String[]{"com.byd.lite.widget.VehicleWidgetProvider", "com.byd.lite.widget.VehicleWidgetSmallProvider"}) {
            ComponentName component = new ComponentName(app, name);
            int[] ids = mgr.getAppWidgetIds(component);
            if (ids.length == 0) continue;
            Intent i = new Intent(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
            i.setComponent(component);
            i.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids);
            app.sendBroadcast(i);
        }
    }
}
