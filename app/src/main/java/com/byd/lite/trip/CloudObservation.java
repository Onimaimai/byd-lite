package com.byd.lite.trip;

import android.content.Context;
import org.json.JSONObject;
import java.util.Iterator;

/** Raw, bounded cloud response observations. Time is device receipt time, not vehicle sample time. */
public final class CloudObservation {
    private CloudObservation() {}
    private static Context app;
    public static void init(Context c) { app=c.getApplicationContext(); }
    private static final class Found { Object value; int count; }
    private static void scan(JSONObject o, String key, Found f, int depth) {
        if (depth>12) { f.count=2; return; }
        Iterator<String> keys=o.keys();
        while (keys.hasNext()) {
            String k=keys.next(); Object v=o.opt(k);
            if (key.equals(k)) { f.count++; f.value=v; }
            if (v instanceof JSONObject) scan((JSONObject)v,key,f,depth+1);
            if (f.count>1) return;
        }
    }
    private static Found find(JSONObject o,String k) {
        Found f=new Found(); scan(o,k,f,0); return f;
    }
    private static Integer integer(JSONObject o,String k) {
        Found f=find(o,k);
        if(f.count!=1 || f.value==null || f.value==JSONObject.NULL) return null;
        try { String s=f.value.toString().trim(); if(!s.matches("-?\\d{1,3}")) return null; return Integer.valueOf(s); }
        catch(Exception e) { return null; }
    }
    private static Double number(JSONObject o,String k) {
        Found f=find(o,k);
        if(f.count!=1 || f.value==null || f.value==JSONObject.NULL) return null;
        try {
            double d=Double.parseDouble(f.value.toString().trim());
            return Double.isFinite(d) ? d : null;
        } catch(Exception e) { return null; }
    }
    /** Called only at completion of getFullStatus for its captured request VIN. */
    public static void record(JSONObject response,String requestVin) {
        try {
            Context c=app;
            if(c==null || response==null || requestVin==null || !requestVin.matches("[A-HJ-NPR-Z0-9]{17}")) return;
            Integer soc=integer(response,"elecPercent");
            if(soc==null || soc<0 || soc>100) return;

            Integer charge=integer(response,"chargeState");
            Integer chargingState=integer(response,"chargingState");
            // Official app payloads use chargeState=15 while chargingState=0 when not charging.
            // Any explicit "charging" signal wins; only treat the interval as non-charging when
            // every known charging flag is a clear non-charging value.
            boolean anyKnown=false, anyCharging=false;
            if (charge!=null && (charge==0 || charge==1)) { anyKnown=true; if (charge==1) anyCharging=true; }
            else if (charge!=null && charge==15) { anyKnown=true; }
            if (chargingState!=null && (chargingState==0 || chargingState==1)) { anyKnown=true; if (chargingState==1) anyCharging=true; }
            boolean known=anyKnown;
            boolean charging=!known || anyCharging;
            try(BatteryHistory h=new BatteryHistory(c)) {
                long received=System.currentTimeMillis();
                h.recordCloudObservation(requestVin,received,soc,charging,known);
                com.byd.lite.range.RangeDisplay.observation(requestVin,received,soc,known && !charging);
                // 充电功率积分（rate，kW）：估算充入电量
                Double rate=number(response,"rate");
                if(rate!=null) {
                    double p=rate<0?-rate:rate;
                    com.byd.lite.range.RangeDisplay.chargeObservation(requestVin,received,charging,p);
                }
                // 空调会话记录（status==1 为开）
                Integer acStatus=integer(response,"status");
                if(acStatus!=null) {
                    com.byd.lite.range.RangeDisplay.acObservation(requestVin,received,acStatus==1);
                }
            }
            // 动态续航 v2：独立喂给 RangeEstimatorV2（不依赖行程/estimate 链路）
            try {
                Integer soc2=integer(response,"elecPercent");
                Double recent=number(response,"energyConsumption");
                Object totalC=response.opt("totalConsumption");
                double total=0;
                if(totalC!=null) {
                    java.util.regex.Matcher tm=java.util.regex.Pattern.compile("([0-9]+(?:\\.[0-9]+)?)").matcher(totalC.toString().trim());
                    if(tm.find()) { try { total=Double.parseDouble(tm.group(1)); } catch(Exception ignored) {} }
                }
                Double speedD=number(response,"speed");
                Double odoD=number(response,"totalMileage");
                if(soc2!=null && recent!=null && odoD!=null) {
                    com.byd.lite.range.RangeEstimatorV2.INSTANCE.observe(
                        c, requestVin, soc2.intValue(), recent.doubleValue(), total,
                        speedD==null?-1:speedD.intValue(), odoD.intValue());
                }
            } catch(Throwable ignored) {}
            Double avg=number(response,"energyConsumption");
            if (avg!=null && avg>=1 && avg<=100)
                com.byd.lite.range.RangeDisplay.consumption(requestVin,System.currentTimeMillis(),avg);
            // 车端总电耗（如「16.3度/百公里」）：长期基准，用于容量推导锚定
            Object total=response.opt("totalConsumption");
            if (total!=null) {
                java.util.regex.Matcher m=java.util.regex.Pattern.compile("([0-9]+(?:\\.[0-9]+)?)").matcher(total.toString().trim());
                if (m.find()) {
                    try {
                        double v=Double.parseDouble(m.group(1));
                        com.byd.lite.range.RangeDisplay.baseConsumption(requestVin,v);
                    } catch (Exception ignored) {}
                }
            }
        } catch(Exception ignored) { /* never affect vehicle refresh */ }
    }
}
