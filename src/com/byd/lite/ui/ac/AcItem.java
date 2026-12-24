package com.byd.lite.ui.ac;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcScheduleEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b7\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\u0011\u0010\u0012J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u0083\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010=\u001a\u00020\u00052\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\t\u0010@\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u0016R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010 \"\u0004\b0\u0010\""}, d2 = {"Lcom/byd/lite/ui/ac/AcItem;", "", "id", "", "enabled", "", "repeat", "", "weekdays", "", "hour", "minute", "action", "durationMin", "tempC", "cycleMode", "times", "<init>", "(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;)V", "getId", "()I", "setId", "(I)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getRepeat", "()Ljava/lang/String;", "setRepeat", "(Ljava/lang/String;)V", "getWeekdays", "()Ljava/util/List;", "setWeekdays", "(Ljava/util/List;)V", "getHour", "setHour", "getMinute", "setMinute", "getAction", "setAction", "getDurationMin", "setDurationMin", "getTempC", "setTempC", "getCycleMode", "setCycleMode", "getTimes", "setTimes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcItem {
    public static final int $stable = 8;
    private String action;
    private int cycleMode;
    private int durationMin;
    private boolean enabled;
    private int hour;
    private int id;
    private int minute;
    private String repeat;
    private int tempC;
    private List<Integer> times;
    private List<Integer> weekdays;

    public AcItem() {
        this(0, false, null, null, 0, 0, null, 0, 0, 0, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcItem copy$default(AcItem acItem, int i, boolean z, String str, List list, int i2, int i3, String str2, int i4, int i5, int i6, List list2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = acItem.id;
        }
        if ((i7 & 2) != 0) {
            z = acItem.enabled;
        }
        if ((i7 & 4) != 0) {
            str = acItem.repeat;
        }
        if ((i7 & 8) != 0) {
            list = acItem.weekdays;
        }
        if ((i7 & 16) != 0) {
            i2 = acItem.hour;
        }
        if ((i7 & 32) != 0) {
            i3 = acItem.minute;
        }
        if ((i7 & 64) != 0) {
            str2 = acItem.action;
        }
        if ((i7 & 128) != 0) {
            i4 = acItem.durationMin;
        }
        if ((i7 & 256) != 0) {
            i5 = acItem.tempC;
        }
        if ((i7 & 512) != 0) {
            i6 = acItem.cycleMode;
        }
        if ((i7 & 1024) != 0) {
            list2 = acItem.times;
        }
        int i8 = i6;
        List list3 = list2;
        int i9 = i4;
        int i10 = i5;
        int i11 = i3;
        String str3 = str2;
        int i12 = i2;
        String str4 = str;
        return acItem.copy(i, z, str4, list, i12, i11, str3, i9, i10, i8, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getCycleMode() {
        return this.cycleMode;
    }

    public final List<Integer> component11() {
        return this.times;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRepeat() {
        return this.repeat;
    }

    public final List<Integer> component4() {
        return this.weekdays;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHour() {
        return this.hour;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMinute() {
        return this.minute;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getDurationMin() {
        return this.durationMin;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getTempC() {
        return this.tempC;
    }

    public final AcItem copy(int id, boolean enabled, String repeat, List<Integer> weekdays, int hour, int minute, String action, int durationMin, int tempC, int cycleMode, List<Integer> times) {
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        Intrinsics.checkNotNullParameter(weekdays, "weekdays");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(times, "times");
        return new AcItem(id, enabled, repeat, weekdays, hour, minute, action, durationMin, tempC, cycleMode, times);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcItem)) {
            return false;
        }
        AcItem acItem = (AcItem) other;
        return this.id == acItem.id && this.enabled == acItem.enabled && Intrinsics.areEqual(this.repeat, acItem.repeat) && Intrinsics.areEqual(this.weekdays, acItem.weekdays) && this.hour == acItem.hour && this.minute == acItem.minute && Intrinsics.areEqual(this.action, acItem.action) && this.durationMin == acItem.durationMin && this.tempC == acItem.tempC && this.cycleMode == acItem.cycleMode && Intrinsics.areEqual(this.times, acItem.times);
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.repeat.hashCode()) * 31) + this.weekdays.hashCode()) * 31) + Integer.hashCode(this.hour)) * 31) + Integer.hashCode(this.minute)) * 31) + this.action.hashCode()) * 31) + Integer.hashCode(this.durationMin)) * 31) + Integer.hashCode(this.tempC)) * 31) + Integer.hashCode(this.cycleMode)) * 31) + this.times.hashCode();
    }

    public String toString() {
        return "AcItem(id=" + this.id + ", enabled=" + this.enabled + ", repeat=" + this.repeat + ", weekdays=" + this.weekdays + ", hour=" + this.hour + ", minute=" + this.minute + ", action=" + this.action + ", durationMin=" + this.durationMin + ", tempC=" + this.tempC + ", cycleMode=" + this.cycleMode + ", times=" + this.times + ")";
    }

    public AcItem(int i, boolean z, String repeat, List<Integer> weekdays, int i2, int i3, String action, int i4, int i5, int i6, List<Integer> times) {
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        Intrinsics.checkNotNullParameter(weekdays, "weekdays");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(times, "times");
        this.id = i;
        this.enabled = z;
        this.repeat = repeat;
        this.weekdays = weekdays;
        this.hour = i2;
        this.minute = i3;
        this.action = action;
        this.durationMin = i4;
        this.tempC = i5;
        this.cycleMode = i6;
        this.times = times;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public /* synthetic */ AcItem(int i, boolean z, String str, List list, int i2, int i3, String str2, int i4, int i5, int i6, List list2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i, (i7 & 2) != 0 ? true : z, (i7 & 4) != 0 ? "DAILY" : str, (i7 & 8) != 0 ? CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7}) : list, (i7 & 16) != 0 ? 8 : i2, (i7 & 32) == 0 ? i3 : 0, (i7 & 64) != 0 ? AcScheduleEngine.ACTION_AC_ON : str2, (i7 & 128) != 0 ? 10 : i4, (i7 & 256) != 0 ? 24 : i5, (i7 & 512) == 0 ? i6 : 2, (i7 & 1024) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final String getRepeat() {
        return this.repeat;
    }

    public final void setRepeat(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.repeat = str;
    }

    public final List<Integer> getWeekdays() {
        return this.weekdays;
    }

    public final void setWeekdays(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.weekdays = list;
    }

    public final int getHour() {
        return this.hour;
    }

    public final void setHour(int i) {
        this.hour = i;
    }

    public final int getMinute() {
        return this.minute;
    }

    public final void setMinute(int i) {
        this.minute = i;
    }

    public final String getAction() {
        return this.action;
    }

    public final void setAction(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.action = str;
    }

    public final int getDurationMin() {
        return this.durationMin;
    }

    public final void setDurationMin(int i) {
        this.durationMin = i;
    }

    public final int getTempC() {
        return this.tempC;
    }

    public final void setTempC(int i) {
        this.tempC = i;
    }

    public final int getCycleMode() {
        return this.cycleMode;
    }

    public final void setCycleMode(int i) {
        this.cycleMode = i;
    }

    public final List<Integer> getTimes() {
        return this.times;
    }

    public final void setTimes(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.times = list;
    }
}
