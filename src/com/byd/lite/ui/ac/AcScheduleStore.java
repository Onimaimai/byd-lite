package com.byd.lite.ui.ac;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: compiled from: AcSchedule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007J\u0016\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/byd/lite/ui/ac/AcScheduleStore;", "", "<init>", "()V", "PREF", "", "load", "Lcom/byd/lite/ui/ac/AcSchedule;", "context", "Landroid/content/Context;", "save", "", "s", "setCycleMode", "mode", "", "durationToSpan", "min", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AcScheduleStore {
    public static final int $stable = 0;
    public static final AcScheduleStore INSTANCE = new AcScheduleStore();
    private static final String PREF = "byd_lite_ac_schedule";

    public final int durationToSpan(int min) {
        if (min == 10) {
            return 1;
        }
        if (min == 15) {
            return 2;
        }
        if (min == 20) {
            return 3;
        }
        if (min != 25) {
            return min != 30 ? 1 : 5;
        }
        return 4;
    }

    private AcScheduleStore() {
    }

    public final AcSchedule load(Context context) {
        Object objM8661constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("byd_lite_ac_schedule", 0);
        String string = sharedPreferences.getString("weekdays", "1,2,3,4,5,6,7");
        Intrinsics.checkNotNull(string);
        List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it.next()).toString());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        boolean z = sharedPreferences.getBoolean("enabled", false);
        try {
            Result.Companion companion = Result.INSTANCE;
            AcScheduleStore acScheduleStore = this;
            String string2 = sharedPreferences.getString("repeat", "DAILY");
            Intrinsics.checkNotNull(string2);
            objM8661constructorimpl = Result.m8661constructorimpl(AcRepeat.valueOf(string2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8661constructorimpl = Result.m8661constructorimpl(ResultKt.createFailure(th));
        }
        AcRepeat acRepeat = AcRepeat.DAILY;
        if (Result.m8667isFailureimpl(objM8661constructorimpl)) {
            objM8661constructorimpl = acRepeat;
        }
        AcRepeat acRepeat2 = (AcRepeat) objM8661constructorimpl;
        Set of = set;
        if (of.isEmpty()) {
            of = SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
        }
        return new AcSchedule(z, acRepeat2, of, sharedPreferences.getInt("hour", 8), sharedPreferences.getInt("minute", 0), sharedPreferences.getInt("durationMin", 10), sharedPreferences.getInt("tempC", 24), sharedPreferences.getInt("cycleMode", 2));
    }

    public final void save(Context context, AcSchedule s) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(s, "s");
        context.getApplicationContext().getSharedPreferences("byd_lite_ac_schedule", 0).edit().putBoolean("enabled", s.getEnabled()).putString("repeat", s.getRepeat().name()).putString("weekdays", CollectionsKt.joinToString$default(CollectionsKt.sorted(s.getWeekdays()), ",", null, null, 0, null, null, 62, null)).putInt("hour", s.getHour()).putInt("minute", s.getMinute()).putInt("durationMin", s.getDurationMin()).putInt("tempC", s.getTempC()).putInt("cycleMode", s.getCycleMode()).apply();
    }

    public final void setCycleMode(Context context, int mode) {
        Intrinsics.checkNotNullParameter(context, "context");
        save(context, AcSchedule.copy$default(load(context), false, null, null, 0, 0, 0, 0, mode, WorkQueueKt.MASK, null));
    }
}
