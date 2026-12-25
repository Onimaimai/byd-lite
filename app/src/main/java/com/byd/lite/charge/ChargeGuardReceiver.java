package com.byd.lite.charge;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;

import com.byd.lite.data.CarController;

import kotlinx.coroutines.BuildersKt;

/** 精确闹钟到点 → 触发一次车辆状态刷新；成功后由 onStateChanged 回调进入 ChargeGuard.onState。 */
public final class ChargeGuardReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context ctx, Intent intent) {
        String a = intent == null ? null : intent.getAction();
        if (a == null) return;
        switch (a) {
            case ChargeGuard.ACTION_STOP:
                ChargeGuard.stopRing(ctx);
                ChargeGuard.cancelNotif(ctx);
                return;
            case ChargeGuard.ACTION_SNOOZE:
                ChargeGuard.stopRing(ctx);
                ChargeGuard.cancelNotif(ctx);
                // 忽略本次：结束本次充电会话，下次看到充电中再重新计时
                ChargeGuard.p(ctx).edit().putBoolean("session", false).putLong("change_at", 0L).apply();
                return;
            case Intent.ACTION_BOOT_COMPLETED:
                // 重启后闹钟全部失效：补排小组件后台刷新
                com.byd.lite.widget.BgRefresh.schedule(ctx);
                if (ChargeGuard.p(ctx).getBoolean("enabled", false)) schedule(ctx);
                return;
            case ChargeGuard.ACTION_CHECK:
                check(ctx);
                return;
            default:
        }
    }

    static void check(Context ctx) {
        schedule(ctx);
        if (!ChargeGuard.p(ctx).getBoolean("enabled", false)) return;
        // 不在守护时间段内：只排下一次唤醒，不发请求也不判断
        if (!ChargeGuard.inWindow(ctx)) return;
        try {
            CarController.INSTANCE.ensureInit(ctx);
            BuildersKt.launch(CarController.scope, kotlin.coroutines.EmptyCoroutineContext.INSTANCE,
                    kotlinx.coroutines.CoroutineStart.DEFAULT,
                    (scope, cont) -> CarController.INSTANCE.refresh((kotlin.coroutines.Continuation<kotlin.Unit>) cont));
        } catch (Throwable t) {
            Log.w(ChargeGuard.TAG, "check failed", t);
        }
    }

    static void schedule(Context ctx) {
        AlarmManager am = (AlarmManager) ctx.getSystemService(Context.ALARM_SERVICE);
        PendingIntent pi = PendingIntent.getBroadcast(ctx, 0,
                new Intent(ctx, ChargeGuardReceiver.class).setAction(ChargeGuard.ACTION_CHECK),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        long at = System.currentTimeMillis() + ChargeGuard.CHECK_MIN * 60_000L;
        if (ChargeGuard.windowEnabled(ctx) && !ChargeGuard.inWindow(ctx)) {
            // 时段外：等到进入时间段的时刻再唤醒，避免整夜轮询
            at = System.currentTimeMillis() + Math.max(60_000L, ChargeGuard.millisToWindowStart(ctx));
        }
        ChargeGuard.p(ctx).edit().putLong("next_at", at).apply();
        try {
            am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
        } catch (Throwable t) {
            am.setWindow(AlarmManager.RTC_WAKEUP, at, 600_000L, pi);
        }
    }

    static void cancel(Context ctx) {
        AlarmManager am = (AlarmManager) ctx.getSystemService(Context.ALARM_SERVICE);
        am.cancel(PendingIntent.getBroadcast(ctx, 0,
                new Intent(ctx, ChargeGuardReceiver.class).setAction(ChargeGuard.ACTION_CHECK),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE));
        ChargeGuard.p(ctx).edit().remove("next_at").apply();
    }
}
