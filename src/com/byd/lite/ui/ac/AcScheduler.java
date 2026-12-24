package com.byd.lite.ui.ac;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import java.util.Calendar;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcSchedule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/byd/lite/ui/ac/AcScheduler;", "", "<init>", "()V", "ACTION", "", "REQ", "", "apply", "", "context", "Landroid/content/Context;", "nextTrigger", "", "s", "Lcom/byd/lite/ui/ac/AcSchedule;", "from", "isoWeekday", "cal", "Ljava/util/Calendar;", "pending", "Landroid/app/PendingIntent;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AcScheduler {
    public static final int $stable = 0;
    public static final String ACTION = "com.byd.lite.action.AC_SCHEDULE";
    public static final AcScheduler INSTANCE = new AcScheduler();
    private static final int REQ = 1001;

    private AcScheduler() {
    }

    public final void apply(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        PendingIntent pendingIntentPending = pending(context);
        alarmManager.cancel(pendingIntentPending);
        AcSchedule acScheduleLoad = AcScheduleStore.INSTANCE.load(context);
        if (acScheduleLoad.getEnabled()) {
            long jNextTrigger = nextTrigger(acScheduleLoad, System.currentTimeMillis());
            if (alarmManager.canScheduleExactAlarms()) {
                alarmManager.setExactAndAllowWhileIdle(0, jNextTrigger, pendingIntentPending);
            } else {
                alarmManager.set(0, jNextTrigger, pendingIntentPending);
            }
        }
    }

    public final long nextTrigger(AcSchedule s, long from) {
        Intrinsics.checkNotNullParameter(s, "s");
        Set<Integer> setEffectiveWeekdays = s.effectiveWeekdays();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(from);
        calendar.set(11, s.getHour());
        calendar.set(12, s.getMinute());
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= from) {
            calendar.add(6, 1);
        }
        for (int i = 0; i < 8; i++) {
            AcScheduler acScheduler = INSTANCE;
            Intrinsics.checkNotNull(calendar);
            if (setEffectiveWeekdays.contains(Integer.valueOf(acScheduler.isoWeekday(calendar)))) {
                return calendar.getTimeInMillis();
            }
            calendar.add(6, 1);
        }
        return calendar.getTimeInMillis();
    }

    private final int isoWeekday(Calendar cal) {
        int i = cal.get(7);
        if (i == 1) {
            return 7;
        }
        return i - 1;
    }

    private final PendingIntent pending(Context context) {
        Intent action = new Intent(context, (Class<?>) AcScheduleReceiver.class).setAction("com.byd.lite.action.AC_SCHEDULE");
        Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 1001, action, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }
}
