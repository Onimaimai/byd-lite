package com.byd.lite.charge;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.core.app.NotificationCompat;
import com.byd.lite.data.VehicleState;
import com.byd.lite.data.cloud.CloudConfigStore;
import com.byd.lite.data.cloud.SourceMode;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.time.DurationKt;

/* JADX INFO: loaded from: classes3.dex */
public final class ChargeGuard {
    static final String ACTION_CHECK = "com.byd.lite.charge.CHECK";
    static final String ACTION_SNOOZE = "com.byd.lite.charge.SNOOZE";
    static final String ACTION_STOP = "com.byd.lite.charge.STOP";
    static final String CHAN = "charge_guard";
    static final int CHECK_MIN = 10;
    static final int NOTIF_ID = 4101;
    static final String PREF = "byd_lite_charge_guard";
    static final long RING_MS = 120000;
    static final String TAG = "ChargeGuard";
    static Ringtone ringtone = null;
    static int savedVol = -1;

    public static SharedPreferences p(Context context) {
        return context.getSharedPreferences(PREF, 0);
    }

    public static boolean windowEnabled(Context context) {
        return p(context).getBoolean("window_enabled", false);
    }

    public static int windowStart(Context context) {
        return p(context).getInt("window_start", 1320);
    }

    public static int windowEnd(Context context) {
        return p(context).getInt("window_end", 420);
    }

    static int nowMinutes() {
        Calendar calendar = Calendar.getInstance();
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    public static boolean inWindow(Context context) {
        int iWindowStart;
        int iWindowEnd;
        if (!windowEnabled(context) || (iWindowStart = windowStart(context)) == (iWindowEnd = windowEnd(context))) {
            return true;
        }
        int iNowMinutes = nowMinutes();
        if (iWindowStart < iWindowEnd) {
            return iNowMinutes >= iWindowStart && iNowMinutes < iWindowEnd;
        }
        return iNowMinutes >= iWindowStart || iNowMinutes < iWindowEnd;
    }

    static long millisToWindowStart(Context context) {
        if (!windowEnabled(context) || inWindow(context)) {
            return 0L;
        }
        int iWindowStart = windowStart(context) - nowMinutes();
        if (iWindowStart <= 0) {
            iWindowStart += 1440;
        }
        return ((long) iWindowStart) * DurationKt.MILLIS_IN_MINUTE;
    }

    static String hhmm(int i) {
        int i2 = ((i % 1440) + 1440) % 1440;
        return String.format(Locale.getDefault(), "%02d:%02d", Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60));
    }

    static String windowText(Context context) {
        if (!windowEnabled(context)) {
            return "全天守护（未限定时间段）";
        }
        int iWindowStart = windowStart(context);
        int iWindowEnd = windowEnd(context);
        if (iWindowStart == iWindowEnd) {
            return "全天守护（起止相同）";
        }
        return "每天 " + hhmm(iWindowStart) + "–" + hhmm(iWindowEnd) + (iWindowStart > iWindowEnd ? "（跨天）" : "");
    }

    static long staleMs(Context context) {
        return ((long) p(context).getInt("stale_min", 60)) * DurationKt.MILLIS_IN_MINUTE;
    }

    static long repeatMs(Context context) {
        return ((long) p(context).getInt("repeat_min", 10)) * DurationKt.MILLIS_IN_MINUTE;
    }

    public static void onState(Context context, VehicleState vehicleState) {
        try {
            if (CloudConfigStore.INSTANCE.getMode() != SourceMode.Cloud) {
                return;
            }
            SharedPreferences sharedPreferencesP = p(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean charging = vehicleState.getCharging();
            int batteryPercent = vehicleState.getBatteryPercent();
            boolean z = sharedPreferencesP.getBoolean("enabled", false);
            boolean z2 = sharedPreferencesP.getBoolean("session", false);
            int i = sharedPreferencesP.getInt("soc", -1);
            long j = sharedPreferencesP.getLong("change_at", 0L);
            if (z2 && ((i >= 0 && batteryPercent < i) || batteryPercent >= 100)) {
                j = 0;
                z2 = false;
            }
            if (charging && !z2) {
                j = jCurrentTimeMillis;
                z2 = true;
            }
            if (z2) {
                if (charging && batteryPercent != i) {
                    stopRing(context);
                } else if (j == 0) {
                }
                j = jCurrentTimeMillis;
            } else {
                stopRing(context);
            }
            SharedPreferences.Editor editorPutInt = sharedPreferencesP.edit().putInt("soc", batteryPercent).putLong("change_at", j).putLong("seen_at", jCurrentTimeMillis).putBoolean("charging", charging).putBoolean("session", z2).putInt("power_w", (int) Math.round(vehicleState.getChargePowerKw() * 1000.0d));
            if (z) {
                ChargeGuardReceiver.schedule(context);
            }
            boolean zInWindow = inWindow(context);
            boolean z3 = z2 && (charging || sharedPreferencesP.getBoolean("alert_not_charging", true)) && zInWindow;
            if (!zInWindow) {
                stopRing(context);
                cancelNotif(context);
            }
            if (z3 && z) {
                long j2 = jCurrentTimeMillis - j;
                if (j2 >= staleMs(context) && jCurrentTimeMillis - sharedPreferencesP.getLong("alert_at", 0L) >= repeatMs(context)) {
                    editorPutInt.putLong("alert_at", jCurrentTimeMillis);
                    alert(context, batteryPercent, j2, charging);
                }
            }
            editorPutInt.apply();
        } catch (Throwable unused) {
        }
    }

    static void alert(Context context, int i, long j, boolean z) {
        Log.w(TAG, "alert soc=" + i + " staleMin=" + (j / DurationKt.MILLIS_IN_MINUTE) + " charging=" + z);
        postNotif(context, i, j, z);
        playRing(context);
    }

    static void playRing(final Context context) {
        stopRing(context);
        int[] iArr = {4, 1};
        Ringtone ringtone2 = null;
        for (int i = 0; i < 2; i++) {
            try {
                ringtone2 = RingtoneManager.getRingtone(context, RingtoneManager.getDefaultUri(iArr[i]));
            } catch (Throwable unused) {
            }
            if (ringtone2 != null) {
                break;
            }
        }
        if (ringtone2 == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        int streamMaxVolume = audioManager.getStreamMaxVolume(4);
        int streamVolume = audioManager.getStreamVolume(4);
        if (streamVolume < streamMaxVolume / 3) {
            savedVol = streamVolume;
            audioManager.setStreamVolume(4, (streamMaxVolume * 3) / 4, 0);
        } else {
            savedVol = -1;
        }
        ringtone2.setAudioAttributes(new AudioAttributes.Builder().setUsage(4).setContentType(4).build());
        ringtone2.setLooping(true);
        ringtone = ringtone2;
        ringtone2.play();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byd.lite.charge.ChargeGuard.0
            @Override // java.lang.Runnable
            public final void run() {
                ChargeGuard.stopRing(context);
            }
        }, RING_MS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void stopRing(Context context) {
        Ringtone ringtone2 = ringtone;
        if (ringtone2 != null) {
            try {
                ringtone2.stop();
            } catch (Throwable unused) {
            }
            ringtone = null;
        }
        if (savedVol >= 0 && context != null) {
            try {
                ((AudioManager) context.getSystemService("audio")).setStreamVolume(4, savedVol, 0);
            } catch (Throwable unused2) {
            }
        }
        savedVol = -1;
    }

    static void postNotif(Context context, int i, long j, boolean z) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        NotificationChannel notificationChannel = new NotificationChannel(CHAN, "充电守护提醒", 4);
        notificationChannel.setSound(null, null);
        notificationManager.createNotificationChannel(notificationChannel);
        PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent().setClassName(context, "com.byd.lite.MainActivity").addFlags(GroupFlagsKt.IsMovableContentFlag), 201326592);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 1, new Intent(context, (Class<?>) ChargeGuardReceiver.class).setAction(ACTION_STOP), 201326592);
        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 2, new Intent(context, (Class<?>) ChargeGuardReceiver.class).setAction(ACTION_SNOOZE), 201326592);
        String str = "电量 " + i + "%，已 " + (j / DurationKt.MILLIS_IN_MINUTE) + " 分钟没变化" + (z ? "" : "（车端当前显示未在充电）") + "，请检查充电桩";
        notificationManager.notify(NOTIF_ID, new Notification.Builder(context, CHAN).setSmallIcon(R.drawable.ic_lock_idle_alarm).setContentTitle("充电异常？电量长时间未变化").setContentText(str).setStyle(new Notification.BigTextStyle().bigText(str)).setCategory(NotificationCompat.CATEGORY_ALARM).setPriority(2).setOngoing(true).setContentIntent(activity).addAction(new Notification.Action.Builder((Icon) null, "停止铃声", broadcast).build()).addAction(new Notification.Action.Builder((Icon) null, "忽略本次", broadcast2).build()).build());
    }

    static void cancelNotif(Context context) {
        ((NotificationManager) context.getSystemService("notification")).cancel(NOTIF_ID);
    }

    static String fmt(long j) {
        return j <= 0 ? "--" : new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(new Date(j));
    }

    public static String statusText(Context context) {
        SharedPreferences sharedPreferencesP = p(context);
        long j = sharedPreferencesP.getLong("change_at", 0L);
        long j2 = sharedPreferencesP.getLong("seen_at", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("功能：");
        sb.append(sharedPreferencesP.getBoolean("enabled", false) ? "已启用" : "未启用");
        sb.append("\n判定：一次充电会话内电量 ");
        sb.append(sharedPreferencesP.getInt("stale_min", 60));
        sb.append(" 分钟未变化 → 响铃，每 ");
        sb.append(sharedPreferencesP.getInt("repeat_min", 10));
        sb.append(" 分钟重复；掉电或充满 100% 结束会话\n守护时段：");
        sb.append(windowText(context));
        if (windowEnabled(context)) {
            sb.append(inWindow(context) ? "（当前在时段内）" : "（当前不在时段内，不会提醒）");
        }
        sb.append('\n');
        if (!sharedPreferencesP.getBoolean("alert_not_charging", true)) {
            sb.append("车端显示未在充电时不提醒（已关闭）\n");
        }
        if (j2 > 0) {
            sb.append("最近数据：");
            sb.append(fmt(j2));
            sb.append("  电量 ");
            sb.append(sharedPreferencesP.getInt("soc", -1));
            sb.append("%  ");
            sb.append(sharedPreferencesP.getBoolean("charging", false) ? "充电中" : "未充电");
            sb.append(sharedPreferencesP.getBoolean("session", false) ? "（充电会话计时中）" : "");
            int i = sharedPreferencesP.getInt("power_w", 0);
            if (i > 0) {
                sb.append("  功率 ");
                sb.append(i);
                sb.append('W');
            }
            sb.append('\n');
        }
        if (j > 0) {
            sb.append("电量计时起点：");
            sb.append(fmt(j));
            sb.append("（已 ");
            sb.append((jCurrentTimeMillis - j) / DurationKt.MILLIS_IN_MINUTE);
            sb.append(" 分钟未变化）\n");
        }
        long j3 = sharedPreferencesP.getLong("next_at", 0L);
        if (j3 > 0) {
            sb.append("下次后台检查：");
            sb.append(fmt(j3));
            sb.append('\n');
        }
        long j4 = sharedPreferencesP.getLong("alert_at", 0L);
        if (j4 > 0) {
            sb.append("上次提醒：");
            sb.append(fmt(j4));
            sb.append('\n');
        }
        return sb.toString();
    }
}
