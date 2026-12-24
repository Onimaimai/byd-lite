package com.byd.lite.charge;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.byd.lite.data.VehicleState;
import com.byd.lite.data.cloud.CloudConfigStore;
import com.byd.lite.data.cloud.SourceMode;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * 充电守护：车辆处于充电状态且电量长时间未变化时，响闹钟铃声提醒检查充电桩。
 * 唯一入口 onState()：由 BydLiteApp 的 onStateChanged 回调在每次成功刷新车辆状态后调用。
 */
public final class ChargeGuard {
    static final String TAG = "ChargeGuard";
    static final String PREF = "byd_lite_charge_guard";
    static final String CHAN = "charge_guard";
    static final int NOTIF_ID = 4101;
    static final long RING_MS = 120_000L;
    static final int CHECK_MIN = 10;
    static final String ACTION_CHECK = "com.byd.lite.charge.CHECK";
    static final String ACTION_STOP = "com.byd.lite.charge.STOP";
    static final String ACTION_SNOOZE = "com.byd.lite.charge.SNOOZE";

    static Ringtone ringtone;
    static int savedVol = -1;

    public static SharedPreferences p(Context c) {
        return c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    /** 时间段：是否只在指定时间段内守护。 */
    public static boolean windowEnabled(Context c) {
        return p(c).getBoolean("window_enabled", false);
    }

    public static int windowStart(Context c) {
        return p(c).getInt("window_start", 22 * 60);
    }

    public static int windowEnd(Context c) {
        return p(c).getInt("window_end", 7 * 60);
    }

    static int nowMinutes() {
        Calendar cal = Calendar.getInstance();
        return cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE);
    }

    /** 当前是否处于守护时间段内；未启用时间段时恒为 true。 */
    public static boolean inWindow(Context c) {
        if (!windowEnabled(c)) return true;
        int s = windowStart(c);
        int e = windowEnd(c);
        if (s == e) return true; // 起止相同视为全天
        int now = nowMinutes();
        return s < e ? (now >= s && now < e) : (now >= s || now < e);
    }

    /** 距离下一次进入时间段的毫秒数；已在时间段内返回 0。 */
    static long millisToWindowStart(Context c) {
        if (!windowEnabled(c) || inWindow(c)) return 0L;
        int s = windowStart(c);
        int now = nowMinutes();
        int delta = s - now;
        if (delta <= 0) delta += 24 * 60;
        return (long) delta * 60_000L;
    }

    static String hhmm(int min) {
        int m = ((min % 1440) + 1440) % 1440;
        return String.format(Locale.getDefault(), "%02d:%02d", m / 60, m % 60);
    }

    static String windowText(Context c) {
        if (!windowEnabled(c)) return "全天守护（未限定时间段）";
        int s = windowStart(c);
        int e = windowEnd(c);
        if (s == e) return "全天守护（起止相同）";
        return "每天 " + hhmm(s) + "–" + hhmm(e) + (s > e ? "（跨天）" : "");
    }

    static long staleMs(Context c) {
        return p(c).getInt("stale_min", 60) * 60_000L;
    }

    static long repeatMs(Context c) {
        return p(c).getInt("repeat_min", 10) * 60_000L;
    }

    public static void onState(Context ctx, VehicleState s) {
        try {
            if (CloudConfigStore.INSTANCE.getMode() != SourceMode.Cloud) return;
        } catch (Throwable t) {
            return;
        }
        SharedPreferences sp = p(ctx);
        long now = System.currentTimeMillis();
        boolean charging = s.getCharging();
        int soc = s.getBatteryPercent();
        boolean enabled = sp.getBoolean("enabled", false);

        // 一次「充电会话」从看到 charging=true 开始，到掉电（电量下降）或充满 100% 结束。
        // 会话内电量未变化就计时；充电中途停了（车端显示未在充电）也继续计时，默认照常提醒。
        boolean session = sp.getBoolean("session", false);
        int lastSoc = sp.getInt("soc", -1);
        long changeAt = sp.getLong("change_at", 0L);
        if (session && (lastSoc >= 0 && soc < lastSoc || soc >= 100)) {
            session = false;
            changeAt = 0;
        }
        if (charging && !session) {
            session = true;
            changeAt = now;
        }
        if (session) {
            if (charging && soc != lastSoc) {
                changeAt = now;
                stopRing(ctx);
            } else if (changeAt == 0) {
                changeAt = now;
            }
        } else {
            stopRing(ctx);
        }
        SharedPreferences.Editor e = sp.edit()
                .putInt("soc", soc)
                .putLong("change_at", changeAt)
                .putLong("seen_at", now)
                .putBoolean("charging", charging)
                .putBoolean("session", session)
                .putInt("power_w", (int) Math.round(s.getChargePowerKw() * 1000));
        if (enabled) ChargeGuardReceiver.schedule(ctx);
        boolean inWin = inWindow(ctx);
        boolean alertable = session && (charging || sp.getBoolean("alert_not_charging", true)) && inWin;
        if (!inWin) {
            // 出了时间段：立即静音并按下次进入时间重新排程
            stopRing(ctx);
            cancelNotif(ctx);
        }
        if (alertable && enabled && now - changeAt >= staleMs(ctx)
                && now - sp.getLong("alert_at", 0L) >= repeatMs(ctx)) {
            e.putLong("alert_at", now);
            alert(ctx, soc, now - changeAt, charging);
        }
        e.apply();
    }

    static void alert(Context ctx, int soc, long staleMs, boolean charging) {
        Log.w(TAG, "alert soc=" + soc + " staleMin=" + staleMs / 60_000 + " charging=" + charging);
        postNotif(ctx, soc, staleMs, charging);
        playRing(ctx);
    }

    static void playRing(Context ctx) {
        stopRing(ctx);
        Ringtone r = null;
        int[] types = {RingtoneManager.TYPE_ALARM, RingtoneManager.TYPE_RINGTONE};
        for (int type : types) {
            try {
                r = RingtoneManager.getRingtone(ctx, RingtoneManager.getDefaultUri(type));
            } catch (Throwable ignore) {
            }
            if (r != null) break;
        }
        if (r == null) return;
        AudioManager am = (AudioManager) ctx.getSystemService(Context.AUDIO_SERVICE);
        int max = am.getStreamMaxVolume(AudioManager.STREAM_ALARM);
        int vol = am.getStreamVolume(AudioManager.STREAM_ALARM);
        if (vol < max / 3) {
            savedVol = vol;
            am.setStreamVolume(AudioManager.STREAM_ALARM, max * 3 / 4, 0);
        } else {
            savedVol = -1;
        }
        r.setAudioAttributes(new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ALARM)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build());
        r.setLooping(true);
        ringtone = r;
        r.play();
        new Handler(Looper.getMainLooper()).postDelayed(() -> stopRing(ctx), RING_MS);
    }

    static void stopRing(Context ctx) {
        if (ringtone != null) {
            try {
                ringtone.stop();
            } catch (Throwable ignore) {
            }
            ringtone = null;
        }
        if (savedVol >= 0 && ctx != null) {
            try {
                ((AudioManager) ctx.getSystemService(Context.AUDIO_SERVICE))
                        .setStreamVolume(AudioManager.STREAM_ALARM, savedVol, 0);
            } catch (Throwable ignore) {
            }
        }
        savedVol = -1;
    }

    static void postNotif(Context ctx, int soc, long staleMs, boolean charging) {
        NotificationManager nm = (NotificationManager) ctx.getSystemService(Context.NOTIFICATION_SERVICE);
        NotificationChannel ch = new NotificationChannel(CHAN, "充电守护提醒", NotificationManager.IMPORTANCE_HIGH);
        ch.setSound(null, null); // 铃声由 App 自己循环播放，避免双重声音
        nm.createNotificationChannel(ch);
        int flags = PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE;
        PendingIntent open = PendingIntent.getActivity(ctx, 0,
                new Intent().setClassName(ctx, "com.byd.lite.MainActivity").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK), flags);
        PendingIntent stop = PendingIntent.getBroadcast(ctx, 1,
                new Intent(ctx, ChargeGuardReceiver.class).setAction(ACTION_STOP), flags);
        PendingIntent snooze = PendingIntent.getBroadcast(ctx, 2,
                new Intent(ctx, ChargeGuardReceiver.class).setAction(ACTION_SNOOZE), flags);
        String text = "电量 " + soc + "%，已 " + staleMs / 60_000 + " 分钟没变化"
                + (charging ? "" : "（车端当前显示未在充电）") + "，请检查充电桩";
        Notification n = new Notification.Builder(ctx, CHAN)
                .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                .setContentTitle("充电异常？电量长时间未变化")
                .setContentText(text)
                .setStyle(new Notification.BigTextStyle().bigText(text))
                .setCategory(Notification.CATEGORY_ALARM)
                .setPriority(Notification.PRIORITY_MAX)
                .setOngoing(true)
                .setContentIntent(open)
                .addAction(new Notification.Action.Builder(null, "停止铃声", stop).build())
                .addAction(new Notification.Action.Builder(null, "忽略本次", snooze).build())
                .build();
        nm.notify(NOTIF_ID, n);
    }

    static void cancelNotif(Context ctx) {
        ((NotificationManager) ctx.getSystemService(Context.NOTIFICATION_SERVICE)).cancel(NOTIF_ID);
    }

    static String fmt(long t) {
        return t <= 0 ? "--" : new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(new Date(t));
    }

    public static String statusText(Context ctx) {
        SharedPreferences sp = p(ctx);
        long changeAt = sp.getLong("change_at", 0L);
        long seenAt = sp.getLong("seen_at", 0L);
        long now = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append("功能：").append(sp.getBoolean("enabled", false) ? "已启用" : "未启用").append('\n');
        sb.append("判定：一次充电会话内电量 ").append(sp.getInt("stale_min", 60)).append(" 分钟未变化 → 响铃，每 ")
                .append(sp.getInt("repeat_min", 10)).append(" 分钟重复；掉电或充满 100% 结束会话\n");
        sb.append("守护时段：").append(windowText(ctx));
        if (windowEnabled(ctx)) sb.append(inWindow(ctx) ? "（当前在时段内）" : "（当前不在时段内，不会提醒）");
        sb.append('\n');
        if (!sp.getBoolean("alert_not_charging", true)) sb.append("车端显示未在充电时不提醒（已关闭）\n");
        if (seenAt > 0) {
            sb.append("最近数据：").append(fmt(seenAt)).append("  电量 ").append(sp.getInt("soc", -1)).append("%  ")
                    .append(sp.getBoolean("charging", false) ? "充电中" : "未充电")
                    .append(sp.getBoolean("session", false) ? "（充电会话计时中）" : "");
            int w = sp.getInt("power_w", 0);
            if (w > 0) sb.append("  功率 ").append(w).append('W');
            sb.append('\n');
        }
        if (changeAt > 0) {
            sb.append("电量计时起点：").append(fmt(changeAt)).append("（已 ").append((now - changeAt) / 60_000).append(" 分钟未变化）\n");
        }
        long nextAt = sp.getLong("next_at", 0L);
        if (nextAt > 0) sb.append("下次后台检查：").append(fmt(nextAt)).append('\n');
        long alertAt = sp.getLong("alert_at", 0L);
        if (alertAt > 0) sb.append("上次提醒：").append(fmt(alertAt)).append('\n');
        return sb.toString();
    }
}
