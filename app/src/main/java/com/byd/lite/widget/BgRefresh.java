package com.byd.lite.widget;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;

import com.byd.lite.data.CarController;

import kotlinx.coroutines.BuildersKt;

/**
 * 桌面小组件的后台刷新：用 AlarmManager 周期唤醒进程，拉一次云端状态。
 *
 * <p>原来的刷新只在 App 有前台 Activity 时由 {@code CarController} 的轮询驱动，
 * 小组件放在桌面上时进程处于后台，轮询被取消，只剩系统 30 分钟一次的
 * {@code updatePeriodMillis}（Doze 下还会被推迟）。这里补一条独立的唤醒链路：
 *
 * <pre>
 * AlarmManager.setAndAllowWhileIdle → 显式广播 BG_REFRESH
 *   → VehicleWidgetProvider.onReceive → BgRefresh.refresh()
 *   → CarController.refresh() → _state 发射 → onStateChanged → WidgetRenderer.updateAll()
 *   → 本次触发末尾重新排下一次
 * </pre>
 *
 * <p>刷新本身跑在 {@code CarController.scope} 上，不占用广播接收器的 goAsync 预算，
 * 因此不受 10 秒超时限制。
 */
public final class BgRefresh {

    /** 后台刷新广播，显式投递给 {@link #PROVIDER}。 */
    public static final String ACTION = "com.byd.lite.widget.BG_REFRESH";

    public static final String PREF = "byd_lite_widget";
    public static final String KEY_ENABLED = "bg_enabled";
    public static final String KEY_MIN = "bg_min";

    /** 默认 5 分钟；区间 [5, 180]，越小越耗电。 */
    public static final int DEFAULT_MIN = 5;
    public static final int MIN_MIN = 5;
    public static final int MAX_MIN = 180;

    private static final String TAG = "BYDLite";
    private static final int REQUEST_CODE = 0x42F1;
    private static final String PROVIDER = "com.byd.lite.widget.VehicleWidgetProvider";
    private static final String PROVIDER_SMALL = "com.byd.lite.widget.VehicleWidgetSmallProvider";

    private BgRefresh() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    public static boolean isEnabled(Context context) {
        return prefs(context).getBoolean(KEY_ENABLED, true);
    }

    public static void setEnabled(Context context, boolean enabled) {
        prefs(context).edit().putBoolean(KEY_ENABLED, enabled).apply();
        if (enabled) {
            schedule(context);
        } else {
            cancel(context);
        }
    }

    /** 后台刷新间隔（分钟），越界值夹到 [MIN_MIN, MAX_MIN]。 */
    public static int intervalMinutes(Context context) {
        int m = prefs(context).getInt(KEY_MIN, DEFAULT_MIN);
        if (m < MIN_MIN) return MIN_MIN;
        if (m > MAX_MIN) return MAX_MIN;
        return m;
    }

    public static void setIntervalMinutes(Context context, int minutes) {
        int m = minutes < MIN_MIN ? MIN_MIN : (minutes > MAX_MIN ? MAX_MIN : minutes);
        prefs(context).edit().putInt(KEY_MIN, m).apply();
        schedule(context);
    }

    /** 桌面上是否还有本应用的小组件实例。 */
    private static boolean hasWidgets(Context context) {
        AppWidgetManager mgr = AppWidgetManager.getInstance(context);
        if (mgr == null) return false;
        String pkg = context.getPackageName();
        for (String cls : new String[]{PROVIDER, PROVIDER_SMALL}) {
            try {
                int[] ids = mgr.getAppWidgetIds(new ComponentName(pkg, cls));
                if (ids != null && ids.length > 0) return true;
            } catch (Throwable ignored) {
                // 组件未安装或 launcher 未响应时按“没有小组件”处理
            }
        }
        return false;
    }

    private static PendingIntent alarmIntent(Context context) {
        Intent intent = new Intent(ACTION);
        intent.setClassName(context.getPackageName(), PROVIDER);
        return PendingIntent.getBroadcast(context, REQUEST_CODE, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    /**
     * 排下一次后台刷新。没有小组件实例、或后台刷新被关掉时，顺手撤掉已有的闹钟。
     * 可重复调用：PendingIntent 用固定 requestCode，等价于覆盖上一次。
     */
    public static void schedule(Context context) {
        if (context == null) return;
        if (!isEnabled(context) || !hasWidgets(context)) {
            cancel(context);
            return;
        }
        AlarmManager am = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        long at = System.currentTimeMillis() + intervalMinutes(context) * 60_000L;
        try {
            // 用 setAndAllowWhileIdle 而不是精确闹钟：不受 SCHEDULE_EXACT_ALARM 授权影响，
            // 且 Doze 下仍可唤醒（每次唤醒间隔系统限制在约 9 分钟以上）。
            am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, alarmIntent(context));
            Log.w(TAG, "bg refresh armed in " + intervalMinutes(context) + "min");
        } catch (Throwable t) {
            Log.w(TAG, "bg refresh arm failed", t);
        }
    }

    /** 撤掉后台刷新闹钟。 */
    public static void cancel(Context context) {
        if (context == null) return;
        AlarmManager am = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        try {
            am.cancel(alarmIntent(context));
        } catch (Throwable ignored) {
            // 取消失败不影响功能，下次 schedule 会覆盖
        }
    }

    /** 上次刷新时间：毫秒时间戳与已格式化的 HH:mm。 */
    public static final String KEY_LAST_MS = "last_refresh_ms";
    public static final String KEY_LAST_TEXT = "last_refresh_hhmm";

    /** 同一分钟内复用格式化结果，避免前台每秒渲染都建 SimpleDateFormat / 写盘。 */
    private static long stampMinute = 0L;
    private static String stampCache = "";

    /** "HH:mm"，并把本次时间记进偏好文件；被小组件渲染调用。 */
    private static synchronized String stampTime(Context context) {
        long now = System.currentTimeMillis();
        long minute = now / 60_000L;
        if (minute == stampMinute && stampCache.length() > 0) return stampCache;
        stampMinute = minute;
        String hhmm;
        try {
            hhmm = new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault())
                    .format(new java.util.Date(now));
        } catch (Throwable t) {
            hhmm = "--:--";
        }
        stampCache = hhmm;
        Log.w(TAG, "widget stamp " + hhmm);
        try {
            prefs(context).edit().putLong(KEY_LAST_MS, now).putString(KEY_LAST_TEXT, hhmm).apply();
        } catch (Throwable ignored) {
            // 写盘失败只影响下次冷启动的初始文案
        }
        return hhmm;
    }

    /**
     * 小组件上显示的刷新时间。大组件带“刷新”前缀，小组件只留 HH:mm 省空间。
     */
    public static String stampText(Context context, boolean shortForm) {
        String hhmm = stampTime(context);
        return shortForm ? hhmm : "刷新 " + hhmm;
    }

    /** 上次刷新的 HH:mm；进程内还没渲染过时读偏好文件里的旧值。 */
    public static String lastStamp(Context context) {
        String v = prefs(context).getString(KEY_LAST_TEXT, "");
        return v == null ? "" : v;
    }

    /**
     * 立刻拉一次云端状态。与轮询走同一条链路（{@code CarController.refresh}），
     * 刷新结果经 onStateChanged 回调落到小组件上。
     */
    public static void refresh(Context context) {
        if (context == null) return;
        try {
            CarController.INSTANCE.ensureInit(context);
            BuildersKt.launch(CarController.scope, kotlin.coroutines.EmptyCoroutineContext.INSTANCE,
                    kotlinx.coroutines.CoroutineStart.DEFAULT,
                    (scope, cont) -> CarController.INSTANCE.refresh(
                            (kotlin.coroutines.Continuation<kotlin.Unit>) cont));
        } catch (Throwable t) {
            Log.w(TAG, "bg refresh failed", t);
        }
    }
}
