package com.byd.lite.range;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;

/**
 * 续航展示层（2026-12-29 精简，行程功能删除后 v1 学习链路一并移除）。
 * 全部估算委托 RangeEstimatorV2；本类保留公共 API：homeText（App/小组件）、
 * learningSummary（设置页）、resetLearning、acObservation/lastAcSession（空调会话记录）。
 */
public class RangeDisplay {
    private static Context app;
    private static final android.content.SharedPreferences.OnSharedPreferenceChangeListener listener =
        new android.content.SharedPreferences.OnSharedPreferenceChangeListener() {
            @Override public void onSharedPreferenceChanged(SharedPreferences p, String k) {
                if ("use_estimated_range".equals(k)) refreshWidgets();
            }
        };

    public static void init(Context c) {
        if (app != null) return;
        app = c != null ? c.getApplicationContext() : null;
        if (app != null) {
            app.getSharedPreferences("byd_range_estimate", 0)
                .registerOnSharedPreferenceChangeListener(listener);
        }
    }

    private static SharedPreferences data() { return app.getSharedPreferences("range_observation_v2", 0); }
    private static boolean vinOk(String v) { return v != null && v.matches("[A-HJ-NPR-Z0-9]{17}"); }

    /** 首页大字：动态续航优先（v2），关闭开关或数据不足回退原车值。 */
    public static String homeText(int original, String vin) {
        if (app == null) return original + " km";
        try {
            boolean enabled = app.getSharedPreferences("byd_range_estimate", 0)
                .getBoolean("use_estimated_range", false);
            if (enabled && vinOk(vin)) {
                int v2 = RangeEstimatorV2.INSTANCE.estimate(app, vin);
                if (v2 >= 1) return v2 + " km·动态";
            }
        } catch (Throwable ignored) {}
        return original + " km";
    }

    /** 小组件紧凑变体：无空格（与电池 "82%" 风格一致）。 */
    public static String compactText(int original, String vin) {
        return homeText(original, vin).replace(" ", "");
    }

    /** 学习卡摘要：v2。 */
    public static String learningSummary(String vin) {
        try {
            if (app != null && vinOk(vin)) {
                String s = RangeEstimatorV2.INSTANCE.summary(app, vin);
                if (!s.isEmpty()) return s;
            }
        } catch (Throwable ignored) {}
        return "";
    }

    /** 重置学习：容量回设计值 42。 */
    public static void resetLearning(String vin) {
        try {
            if (app != null && vinOk(vin)) RangeEstimatorV2.INSTANCE.reset(app, vin);
        } catch (Throwable ignored) {}
        refreshWidgets();
    }

    /**
     * 空调会话记录：acOn false→true 记开始；true→false 记结束并保存（预约页诊断卡）。
     */
    public static void acObservation(String vin, long t, boolean acOn) {
        if (app == null || !vinOk(vin)) return;
        SharedPreferences p = data();
        long t0 = p.getLong(vin+"_ac_t0", 0);
        boolean on = p.getBoolean(vin+"_ac_on", false);
        if (acOn) {
            if (!on) {
                p.edit().putLong(vin+"_ac_t0", t).putBoolean(vin+"_ac_on", true).apply();
            }
        } else if (on) {
            if (t0 > 0 && t > t0) {
                p.edit().putLong(vin+"_ac_last_t0", t0).putLong(vin+"_ac_last_t1", t).apply();
            }
            p.edit().putLong(vin+"_ac_t0", 0).putBoolean(vin+"_ac_on", false).apply();
        }
    }

    /** 上次空调会话摘要："19:50 - 20:05（15 分钟）"；无记录返回空串。 */
    public static String lastAcSession(String vin) {
        if (app == null || !vinOk(vin)) return "";
        SharedPreferences p = data();
        long t0 = p.getLong(vin+"_ac_last_t0", 0);
        long t1 = p.getLong(vin+"_ac_last_t1", 0);
        if (t0 <= 0 || t1 <= t0) return "";
        java.text.SimpleDateFormat hm = new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault());
        long min = (t1 - t0) / 60000L;
        return hm.format(new java.util.Date(t0)) + " - " + hm.format(new java.util.Date(t1)) + "（" + min + " 分钟）";
    }

    public static void refreshWidgets() {
        if (app == null) return;
        try {
            AppWidgetManager mgr = AppWidgetManager.getInstance(app);
            for (String name : new String[]{"com.byd.lite.widget.VehicleWidgetProvider", "com.byd.lite.widget.VehicleWidgetSmallProvider"}) {
                ComponentName component = new ComponentName(app, name);
                int[] ids = mgr.getAppWidgetIds(component);
                if (ids.length == 0) continue;
                int[] toUpdate = java.util.Arrays.copyOf(ids, ids.length);
                mgr.notifyAppWidgetViewDataChanged(toUpdate, 0);
                android.content.Intent intent = new android.content.Intent(app, com.byd.lite.widget.VehicleWidgetProvider.class);
                intent.setAction(android.appwidget.AppWidgetManager.ACTION_APPWIDGET_UPDATE);
                intent.putExtra(android.appwidget.AppWidgetManager.EXTRA_APPWIDGET_IDS, toUpdate);
                app.sendBroadcast(intent);
            }
        } catch (Throwable ignored) {}
    }
}
