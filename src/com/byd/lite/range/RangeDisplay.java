package com.byd.lite.range;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.byd.lite.trip.BatteryHistory;
import com.byd.lite.trip.CloudObservation;
import com.byd.lite.trip.RangeEstimator;

/* JADX INFO: loaded from: classes3.dex */
public final class RangeDisplay {
    private static Context app;
    private static SharedPreferences.OnSharedPreferenceChangeListener listener;

    private RangeDisplay() {
    }

    public static void init(Context context) {
        if (app != null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        app = applicationContext;
        CloudObservation.init(applicationContext);
        listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.byd.lite.range.RangeDisplay.0
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                RangeDisplay.lambda$init$0(sharedPreferences, str);
            }
        };
        app.getSharedPreferences("byd_range_estimate", 0).registerOnSharedPreferenceChangeListener(listener);
    }

    static /* synthetic */ void lambda$init$0(SharedPreferences sharedPreferences, String str) {
        if ("use_estimated_range".equals(str) || "estimated_range_km".equals(str)) {
            refreshWidgets();
        }
    }

    private static SharedPreferences data() {
        return app.getSharedPreferences("range_observation_v2", 0);
    }

    private static boolean vinOk(String str) {
        return str != null && str.matches("[A-HJ-NPR-Z0-9]{17}");
    }

    public static void observation(String str, long j, int i, boolean z) {
        if (app == null || !vinOk(str)) {
            return;
        }
        data().edit().putLong(str + "_obs", j).putInt(str + "_soc", i).putBoolean(str + "_noncharging", z).apply();
        recompute(str);
    }

    public static synchronized void trip(Context context, String str, long j, long j2, double d) {
        if (app == null) {
            init(context);
        }
        if (vinOk(str) && j > 0 && j2 > j && j2 <= System.currentTimeMillis() && Double.isFinite(d) && d >= 1.0d) {
            SharedPreferences sharedPreferencesData = data();
            if (j2 < sharedPreferencesData.getLong(str + "_trip_end", 0L)) {
                return;
            }
            sharedPreferencesData.edit().putLong(str + "_trip_start", j).putLong(str + "_trip_end", j2).putLong(str + "_km", Double.doubleToRawLongBits(d)).apply();
            recompute(str);
        }
    }

    public static void consumption(String str, long j, double d) {
        if (app == null || !vinOk(str) || j <= 0 || !Double.isFinite(d) || d < 1.0d || d > 100.0d) {
            return;
        }
        data().edit().putLong(str + "_avg", Double.doubleToRawLongBits(d)).putLong(str + "_avg_t", j).apply();
        recompute(str);
    }

    public static double avgFor(String str) {
        if (app != null && vinOk(str)) {
            double dLongBitsToDouble = Double.longBitsToDouble(data().getLong(str + "_avg", 0L));
            if (Double.isFinite(dLongBitsToDouble) && dLongBitsToDouble >= 1.0d && dLongBitsToDouble <= 100.0d) {
                return dLongBitsToDouble;
            }
        }
        return -1.0d;
    }

    public static int socFor(String str) {
        if (app != null && vinOk(str)) {
            int i = data().getInt(str + "_soc", -1);
            if (i >= 0 && i <= 100) {
                return i;
            }
        }
        return -1;
    }

    public static double remainingFor(String str) {
        if (app != null && vinOk(str)) {
            SharedPreferences sharedPreferencesData = data();
            if (sharedPreferencesData.getLong(str + "_result_end", 0L) > 0) {
                if (sharedPreferencesData.getLong(str + "_remaining_obs", 0L) > 0) {
                    double dLongBitsToDouble = Double.longBitsToDouble(sharedPreferencesData.getLong(str + "_remaining", 0L));
                    if (Double.isFinite(dLongBitsToDouble) && dLongBitsToDouble > 0.0d && dLongBitsToDouble <= 3000.0d) {
                        return dLongBitsToDouble;
                    }
                }
            }
        }
        return -1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0227  */
    /* JADX WARN: Code duplicated, block: B:87:0x027c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0280 A[Catch: all -> 0x031a, TryCatch #3 {all -> 0x031a, blocks: (B:14:0x00d4, B:22:0x011e, B:24:0x0128, B:26:0x012e, B:28:0x0134, B:30:0x014c, B:34:0x0157, B:41:0x01a4, B:48:0x01b9, B:56:0x0201, B:60:0x020c, B:63:0x022a, B:69:0x0238, B:73:0x0243, B:80:0x0269, B:86:0x0277, B:89:0x0280, B:96:0x0292, B:98:0x0313, B:97:0x02d5, B:70:0x023d), top: B:124:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02d5 A[Catch: all -> 0x031a, TryCatch #3 {all -> 0x031a, blocks: (B:14:0x00d4, B:22:0x011e, B:24:0x0128, B:26:0x012e, B:28:0x0134, B:30:0x014c, B:34:0x0157, B:41:0x01a4, B:48:0x01b9, B:56:0x0201, B:60:0x020c, B:63:0x022a, B:69:0x0238, B:73:0x0243, B:80:0x0269, B:86:0x0277, B:89:0x0280, B:96:0x0292, B:98:0x0313, B:97:0x02d5, B:70:0x023d), top: B:124:0x00d4 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x02d5, please report this as an issue */
    private static synchronized void recompute(String str) {
        BatteryHistory batteryHistory;
        long j;
        boolean z;
        double d;
        SharedPreferences sharedPreferencesData = data();
        long j2 = sharedPreferencesData.getLong(str + "_trip_start", 0L);
        long j3 = sharedPreferencesData.getLong(str + "_trip_end", 0L);
        if (j2 > 0 && j3 > j2) {
            double dLongBitsToDouble = Double.longBitsToDouble(sharedPreferencesData.getLong(str + "_km", 0L));
            double dLongBitsToDouble2 = Double.longBitsToDouble(sharedPreferencesData.getLong(str + "_avg", 0L));
            long j4 = sharedPreferencesData.getLong(str + "_avg_t", 0L);
            int i = sharedPreferencesData.getInt(str + "_soc", -1);
            long j5 = sharedPreferencesData.getLong(str + "_obs", 0L);
            try {
                BatteryHistory batteryHistory2 = new BatteryHistory(app);
                try {
                    RangeEstimator.Result resultEstimate = batteryHistory2.estimate(str, j2, j3, dLongBitsToDouble);
                    SharedPreferences.Editor editorEdit = sharedPreferencesData.edit();
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    batteryHistory = batteryHistory2;
                    try {
                        sb.append("_result_end");
                        long j6 = sharedPreferencesData.getLong(sb.toString(), 0L);
                        double dLongBitsToDouble3 = Double.longBitsToDouble(sharedPreferencesData.getLong(str + "_capacity", 0L));
                        boolean z2 = dLongBitsToDouble3 >= 5.0d && dLongBitsToDouble3 <= 200.0d;
                        double d2 = -1.0d;
                        if (resultEstimate != null) {
                            j = j4;
                            if (Double.isFinite(resultEstimate.fullRangeKm) && resultEstimate.fullRangeKm >= 1.0d && resultEstimate.fullRangeKm <= 3000.0d) {
                                editorEdit.putLong(str + "_result_end", j3);
                                if (j6 == j3 || resultEstimate.socDropPercentPoints < 5 || dLongBitsToDouble < 8.0d) {
                                    z = z2;
                                } else {
                                    double dLongBitsToDouble4 = Double.longBitsToDouble(sharedPreferencesData.getLong(str + "_cal_km", 0L));
                                    double dLongBitsToDouble5 = Double.longBitsToDouble(sharedPreferencesData.getLong(str + "_cal_drop", 0L));
                                    if (!Double.isFinite(dLongBitsToDouble4) || dLongBitsToDouble4 < 0.0d || dLongBitsToDouble4 > 5000.0d) {
                                        dLongBitsToDouble4 = 0.0d;
                                    }
                                    if (!Double.isFinite(dLongBitsToDouble5) || dLongBitsToDouble5 < 0.0d || dLongBitsToDouble5 > 500.0d) {
                                        dLongBitsToDouble5 = 0.0d;
                                    }
                                    double d3 = dLongBitsToDouble4 + dLongBitsToDouble;
                                    double d4 = dLongBitsToDouble5 + ((double) resultEstimate.socDropPercentPoints);
                                    editorEdit.putLong(str + "_cal_km", Double.doubleToRawLongBits(d3));
                                    editorEdit.putLong(str + "_cal_drop", Double.doubleToRawLongBits(d4));
                                    if (!Double.isFinite(dLongBitsToDouble2) || dLongBitsToDouble2 < 1.0d || dLongBitsToDouble2 > 100.0d || d4 <= 0.0d) {
                                        z = z2;
                                    } else {
                                        double d5 = (dLongBitsToDouble2 * d3) / d4;
                                        if (d5 < 5.0d || d5 > 200.0d) {
                                            z = z2;
                                        } else {
                                            editorEdit.putLong(str + "_capacity", Double.doubleToRawLongBits(d5));
                                            dLongBitsToDouble3 = d5;
                                            z = true;
                                        }
                                    }
                                }
                                d = (!z || !Double.isFinite(dLongBitsToDouble2) || dLongBitsToDouble2 < 1.0d || dLongBitsToDouble2 > 100.0d) ? resultEstimate.fullRangeKm : (dLongBitsToDouble3 * 100.0d) / dLongBitsToDouble2;
                                if (d >= 1.0d) {
                                    editorEdit.putLong(str + "_full", Double.doubleToRawLongBits(d));
                                }
                            }
                            if (i >= 0 && i <= 100) {
                                if (!z && Double.isFinite(dLongBitsToDouble2) && dLongBitsToDouble2 >= 1.0d && dLongBitsToDouble2 <= 100.0d) {
                                    d2 = (((double) i) * dLongBitsToDouble3) / dLongBitsToDouble2;
                                } else if (d >= 1.0d) {
                                    d2 = (d * ((double) i)) / 100.0d;
                                }
                            }
                            if (d2 <= 0.0d && d2 <= 3000.0d && j5 > 0) {
                                editorEdit.putLong(str + "_remaining", Double.doubleToRawLongBits(d2));
                                editorEdit.putLong(str + "_remaining_obs", j5);
                                editorEdit.putLong(str + "_remaining_avg_t", j);
                            } else {
                                editorEdit.remove(str + "_remaining").remove(str + "_remaining_obs").remove(str + "_remaining_avg_t");
                            }
                            editorEdit.apply();
                            batteryHistory.close();
                            refreshWidgets();
                        }
                        j = j4;
                        z = z2;
                        d = -1.0d;
                        if (i >= 0) {
                            if (!z) {
                                if (d >= 1.0d) {
                                    d2 = (d * ((double) i)) / 100.0d;
                                }
                            } else if (d >= 1.0d) {
                                d2 = (d * ((double) i)) / 100.0d;
                            }
                        }
                        if (d2 <= 0.0d) {
                            editorEdit.remove(str + "_remaining").remove(str + "_remaining_obs").remove(str + "_remaining_avg_t");
                        } else {
                            editorEdit.remove(str + "_remaining").remove(str + "_remaining_obs").remove(str + "_remaining_avg_t");
                        }
                        editorEdit.apply();
                        batteryHistory.close();
                        refreshWidgets();
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        try {
                            batteryHistory.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    batteryHistory = batteryHistory2;
                }
            } catch (Exception unused) {
            }
        }
    }

    public static String text(int i, String str) {
        String str2 = i + " km";
        Context context = app;
        if (context != null) {
            try {
                if (context.getSharedPreferences("byd_range_estimate", 0).getBoolean("use_estimated_range", false) && vinOk(str)) {
                    SharedPreferences sharedPreferencesData = data();
                    long j = sharedPreferencesData.getLong(str + "_result_end", 0L);
                    double dLongBitsToDouble = Double.longBitsToDouble(sharedPreferencesData.getLong(str + "_remaining", 0L));
                    int iEstimate = RangePolicy.estimate(System.currentTimeMillis(), sharedPreferencesData.getLong(str + "_remaining_obs", 0L), sharedPreferencesData.getInt(str + "_soc", -1), sharedPreferencesData.getBoolean(str + "_noncharging", false), j, dLongBitsToDouble);
                    if (iEstimate >= 0) {
                        return iEstimate + " km";
                    }
                }
            } catch (Exception unused) {
            }
        }
        return str2;
    }

    public static String compactText(int i, String str) {
        return text(i, str).replace(" ", "");
    }

    public static String homeText(int i, String str) {
        String str2 = i + " km";
        Context context = app;
        if (context == null) {
            return i + " km";
        }
        try {
            if (!context.getSharedPreferences("byd_range_estimate", 0).getBoolean("use_estimated_range", false)) {
                return i + " km";
            }
            if (vinOk(str)) {
                SharedPreferences sharedPreferencesData = data();
                double dLongBitsToDouble = Double.longBitsToDouble(sharedPreferencesData.getLong(str + "_remaining", 0L));
                int iEstimate = RangePolicy.estimate(System.currentTimeMillis(), sharedPreferencesData.getLong(str + "_remaining_obs", 0L), sharedPreferencesData.getInt(str + "_soc", -1), sharedPreferencesData.getBoolean(str + "_noncharging", false), sharedPreferencesData.getLong(str + "_result_end", 0L), dLongBitsToDouble);
                if (iEstimate >= 0) {
                    return iEstimate + " km·动态";
                }
            }
            return str2;
        } catch (Exception unused) {
        }
    }

    public static void refreshWidgets() {
        Context context = app;
        if (context == null) {
            return;
        }
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        String[] strArr = {"com.byd.lite.widget.VehicleWidgetProvider", "com.byd.lite.widget.VehicleWidgetSmallProvider"};
        for (int i = 0; i < 2; i++) {
            ComponentName componentName = new ComponentName(app, strArr[i]);
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(componentName);
            if (appWidgetIds.length != 0) {
                Intent intent = new Intent("android.appwidget.action.APPWIDGET_UPDATE");
                intent.setComponent(componentName);
                intent.putExtra("appWidgetIds", appWidgetIds);
                app.sendBroadcast(intent);
            }
        }
    }
}
