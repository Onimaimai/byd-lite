package com.byd.lite.range;

import android.content.Context;
import org.json.JSONObject;

/**
 * 车况观测入口（2026-12-29，随行程功能删除而从 trip.CloudObservation 迁出）。
 * 每轮云端车况刷新调用：解析关键键值，喂动态续航 v2 与空调会话记录。
 */
public final class VehicleObservation {
    private static Context app;

    public static void init(Context c) {
        app = c != null ? c.getApplicationContext() : null;
    }

    public static void record(JSONObject response, String requestVin) {
        try {
            if (app == null || response == null || requestVin == null
                || !requestVin.matches("[A-HJ-NPR-Z0-9]{17}")) return;
            Integer soc = integer(response, "elecPercent");
            if (soc == null || soc < 0 || soc > 100) return;

            // 动态续航 v2：SOC + 近期/总电耗 + 里程 + 车速
            Double recent = number(response, "energyConsumption");
            Object totalC = response.opt("totalConsumption");
            double total = 0;
            if (totalC != null) {
                java.util.regex.Matcher tm = java.util.regex.Pattern
                    .compile("([0-9]+(?:\\.[0-9]+)?)").matcher(totalC.toString().trim());
                if (tm.find()) {
                    try { total = Double.parseDouble(tm.group(1)); } catch (Exception ignored) {}
                }
            }
            Double speedD = number(response, "speed");
            Double odoD = number(response, "totalMileage");
            if (recent != null && odoD != null) {
                RangeEstimatorV2.INSTANCE.observe(app, requestVin, soc.intValue(),
                    recent.doubleValue(), total, speedD == null ? -1 : speedD.intValue(), odoD.intValue());
            }

            // 空调会话记录（预约页诊断卡）：status==1 为开
            Integer acStatus = integer(response, "status");
            if (acStatus != null) {
                RangeDisplay.acObservation(requestVin, System.currentTimeMillis(), acStatus == 1);
            }
        } catch (Throwable ignored) {}
    }

    private static Integer integer(JSONObject o, String k) {
        Object v = o.opt(k);
        if (v == null || v == JSONObject.NULL) return null;
        try { return Integer.parseInt(v.toString().trim()); } catch (Exception e) { return null; }
    }

    private static Double number(JSONObject o, String k) {
        Object v = o.opt(k);
        if (v == null || v == JSONObject.NULL) return null;
        try {
            double d = Double.parseDouble(v.toString().trim());
            return Double.isFinite(d) ? d : null;
        } catch (Exception e) { return null; }
    }
}
