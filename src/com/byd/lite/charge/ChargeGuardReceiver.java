package com.byd.lite.charge;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.byd.lite.data.CarController;
import com.byd.lite.widget.BgRefresh;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
public final class ChargeGuardReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent == null ? null : intent.getAction();
        if (action == null) {
            return;
        }
        action.hashCode();
        switch (action) {
            case "com.byd.lite.charge.SNOOZE":
                ChargeGuard.stopRing(context);
                ChargeGuard.cancelNotif(context);
                ChargeGuard.p(context).edit().putBoolean("session", false).putLong("change_at", 0L).apply();
                break;
            case "android.intent.action.BOOT_COMPLETED":
                BgRefresh.schedule(context);
                if (ChargeGuard.p(context).getBoolean("enabled", false)) {
                    schedule(context);
                    break;
                }
                break;
            case "com.byd.lite.charge.CHECK":
                check(context);
                break;
            case "com.byd.lite.charge.STOP":
                ChargeGuard.stopRing(context);
                ChargeGuard.cancelNotif(context);
                break;
        }
    }

    static void check(Context context) {
        schedule(context);
        if (ChargeGuard.p(context).getBoolean("enabled", false) && ChargeGuard.inWindow(context)) {
            try {
                CarController.INSTANCE.ensureInit(context);
                BuildersKt__Builders_commonKt.launch$default(CarController.scope, null, null, new Function2() { // from class: com.byd.lite.charge.ChargeGuardReceiver.0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChargeGuardReceiver.lambda$check$0((CoroutineScope) obj, (Continuation) obj2);
                    }
                }, 3, null);
            } catch (Throwable th) {
                Log.w("ChargeGuard", "check failed", th);
            }
        }
    }

    static /* synthetic */ Object lambda$check$0(CoroutineScope coroutineScope, Continuation continuation) {
        return CarController.INSTANCE.refresh(continuation);
    }

    static void schedule(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) ChargeGuardReceiver.class).setAction("com.byd.lite.charge.CHECK"), 201326592);
        long jCurrentTimeMillis = System.currentTimeMillis() + 600000;
        if (ChargeGuard.windowEnabled(context) && !ChargeGuard.inWindow(context)) {
            jCurrentTimeMillis = System.currentTimeMillis() + Math.max(DurationKt.MILLIS_IN_MINUTE, ChargeGuard.millisToWindowStart(context));
        }
        ChargeGuard.p(context).edit().putLong("next_at", jCurrentTimeMillis).apply();
        try {
            alarmManager.setExactAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast);
        } catch (Throwable unused) {
            alarmManager.setWindow(0, jCurrentTimeMillis, 600000L, broadcast);
        }
    }

    static void cancel(Context context) {
        ((AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) ChargeGuardReceiver.class).setAction("com.byd.lite.charge.CHECK"), 201326592));
        ChargeGuard.p(context).edit().remove("next_at").apply();
    }
}
