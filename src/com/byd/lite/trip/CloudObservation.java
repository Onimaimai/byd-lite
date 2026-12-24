package com.byd.lite.trip;

import android.content.Context;
import com.byd.lite.range.RangeDisplay;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class CloudObservation {
    private static Context app;

    private CloudObservation() {
    }

    private static final class Found {
        int count;
        Object value;

        private Found() {
        }
    }

    public static void init(Context context) {
        app = context.getApplicationContext();
    }

    private static void scan(JSONObject jSONObject, String str, Found found, int i) {
        if (i > 12) {
            found.count = 2;
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (str.equals(next)) {
                found.count++;
                found.value = objOpt;
            }
            if (objOpt instanceof JSONObject) {
                scan((JSONObject) objOpt, str, found, i + 1);
            }
            if (found.count > 1) {
                return;
            }
        }
    }

    private static Found find(JSONObject jSONObject, String str) {
        Found found = new Found();
        scan(jSONObject, str, found, 0);
        return found;
    }

    private static Integer integer(JSONObject jSONObject, String str) {
        Found foundFind = find(jSONObject, str);
        if (foundFind.count == 1 && foundFind.value != null && foundFind.value != JSONObject.NULL) {
            try {
                String strTrim = foundFind.value.toString().trim();
                if (strTrim.matches("-?\\d{1,3}")) {
                    return Integer.valueOf(strTrim);
                }
                return null;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static Double number(JSONObject jSONObject, String str) {
        Found foundFind = find(jSONObject, str);
        if (foundFind.count == 1 && foundFind.value != null && foundFind.value != JSONObject.NULL) {
            try {
                double d = Double.parseDouble(foundFind.value.toString().trim());
                if (Double.isFinite(d)) {
                    return Double.valueOf(d);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    public static void record(JSONObject jSONObject, String str) {
        Integer numInteger;
        boolean z;
        boolean z2;
        boolean z3;
        try {
            Context context = app;
            if (context != null && jSONObject != null && str != null && str.matches("[A-HJ-NPR-Z0-9]{17}") && (numInteger = integer(jSONObject, "elecPercent")) != null && numInteger.intValue() >= 0 && numInteger.intValue() <= 100) {
                Integer numInteger2 = integer(jSONObject, "chargeState");
                Integer numInteger3 = integer(jSONObject, "chargingState");
                boolean z4 = false;
                if (numInteger2 == null || !(numInteger2.intValue() == 0 || numInteger2.intValue() == 1)) {
                    if (numInteger2 == null || numInteger2.intValue() != 15) {
                        z = false;
                        z2 = z;
                    } else {
                        z2 = false;
                        z = true;
                    }
                } else if (numInteger2.intValue() == 1) {
                    z = true;
                    z2 = z;
                } else {
                    z2 = false;
                    z = true;
                }
                if (numInteger3 == null || !(numInteger3.intValue() == 0 || numInteger3.intValue() == 1)) {
                    z3 = z;
                } else if (numInteger3.intValue() == 1) {
                    z2 = true;
                    z3 = true;
                } else {
                    z3 = true;
                }
                boolean z5 = !z3 || z2;
                BatteryHistory batteryHistory = new BatteryHistory(context);
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    batteryHistory.recordCloudObservation(str, jCurrentTimeMillis, numInteger.intValue(), z5, z3);
                    int iIntValue = numInteger.intValue();
                    if (z3 && !z5) {
                        z4 = true;
                    }
                    RangeDisplay.observation(str, jCurrentTimeMillis, iIntValue, z4);
                    batteryHistory.close();
                    Double dNumber = number(jSONObject, "energyConsumption");
                    if (dNumber == null || dNumber.doubleValue() < 1.0d || dNumber.doubleValue() > 100.0d) {
                        return;
                    }
                    RangeDisplay.consumption(str, System.currentTimeMillis(), dNumber.doubleValue());
                } catch (Throwable th) {
                    try {
                        batteryHistory.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
