package com.byd.lite.ui.ac;

import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcSchedule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J_\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0014\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\bHÖ\u0081\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017Ê\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0000¨\u0006+"}, d2 = {"Lcom/byd/lite/ui/ac/AcSchedule;", "", "enabled", "", "repeat", "Lcom/byd/lite/ui/ac/AcRepeat;", "weekdays", "", "", "hour", "minute", "durationMin", "tempC", "cycleMode", "<init>", "(ZLcom/byd/lite/ui/ac/AcRepeat;Ljava/util/Set;IIIII)V", "getEnabled", "()Z", "getRepeat", "()Lcom/byd/lite/ui/ac/AcRepeat;", "getWeekdays", "()Ljava/util/Set;", "getHour", "()I", "getMinute", "getDurationMin", "getTempC", "getCycleMode", "effectiveWeekdays", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class AcSchedule {
    public static final int $stable = 8;
    private final int cycleMode;
    private final int durationMin;
    private final boolean enabled;
    private final int hour;
    private final int minute;
    private final AcRepeat repeat;
    private final int tempC;
    private final Set<Integer> weekdays;

    /* JADX INFO: compiled from: AcSchedule.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AcRepeat.values().length];
            try {
                iArr[AcRepeat.ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcRepeat.DAILY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AcRepeat.WEEKDAYS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AcRepeat.WEEKENDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AcRepeat.CUSTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AcSchedule() {
        this(false, null, null, 0, 0, 0, 0, 0, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcSchedule copy$default(AcSchedule acSchedule, boolean z, AcRepeat acRepeat, Set set, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z = acSchedule.enabled;
        }
        if ((i6 & 2) != 0) {
            acRepeat = acSchedule.repeat;
        }
        if ((i6 & 4) != 0) {
            set = acSchedule.weekdays;
        }
        if ((i6 & 8) != 0) {
            i = acSchedule.hour;
        }
        if ((i6 & 16) != 0) {
            i2 = acSchedule.minute;
        }
        if ((i6 & 32) != 0) {
            i3 = acSchedule.durationMin;
        }
        if ((i6 & 64) != 0) {
            i4 = acSchedule.tempC;
        }
        if ((i6 & 128) != 0) {
            i5 = acSchedule.cycleMode;
        }
        int i7 = i4;
        int i8 = i5;
        int i9 = i2;
        int i10 = i3;
        return acSchedule.copy(z, acRepeat, set, i, i9, i10, i7, i8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AcRepeat getRepeat() {
        return this.repeat;
    }

    public final Set<Integer> component3() {
        return this.weekdays;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHour() {
        return this.hour;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMinute() {
        return this.minute;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDurationMin() {
        return this.durationMin;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTempC() {
        return this.tempC;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getCycleMode() {
        return this.cycleMode;
    }

    public final AcSchedule copy(boolean enabled, AcRepeat repeat, Set<Integer> weekdays, int hour, int minute, int durationMin, int tempC, int cycleMode) {
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        Intrinsics.checkNotNullParameter(weekdays, "weekdays");
        return new AcSchedule(enabled, repeat, weekdays, hour, minute, durationMin, tempC, cycleMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcSchedule)) {
            return false;
        }
        AcSchedule acSchedule = (AcSchedule) other;
        return this.enabled == acSchedule.enabled && this.repeat == acSchedule.repeat && Intrinsics.areEqual(this.weekdays, acSchedule.weekdays) && this.hour == acSchedule.hour && this.minute == acSchedule.minute && this.durationMin == acSchedule.durationMin && this.tempC == acSchedule.tempC && this.cycleMode == acSchedule.cycleMode;
    }

    public int hashCode() {
        return (((((((((((((Boolean.hashCode(this.enabled) * 31) + this.repeat.hashCode()) * 31) + this.weekdays.hashCode()) * 31) + Integer.hashCode(this.hour)) * 31) + Integer.hashCode(this.minute)) * 31) + Integer.hashCode(this.durationMin)) * 31) + Integer.hashCode(this.tempC)) * 31) + Integer.hashCode(this.cycleMode);
    }

    public String toString() {
        return "AcSchedule(enabled=" + this.enabled + ", repeat=" + this.repeat + ", weekdays=" + this.weekdays + ", hour=" + this.hour + ", minute=" + this.minute + ", durationMin=" + this.durationMin + ", tempC=" + this.tempC + ", cycleMode=" + this.cycleMode + ")";
    }

    public AcSchedule(boolean z, AcRepeat repeat, Set<Integer> weekdays, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        Intrinsics.checkNotNullParameter(weekdays, "weekdays");
        this.enabled = z;
        this.repeat = repeat;
        this.weekdays = weekdays;
        this.hour = i;
        this.minute = i2;
        this.durationMin = i3;
        this.tempC = i4;
        this.cycleMode = i5;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public /* synthetic */ AcSchedule(boolean z, AcRepeat acRepeat, Set set, int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? false : z, (i6 & 2) != 0 ? AcRepeat.DAILY : acRepeat, (i6 & 4) != 0 ? SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7}) : set, (i6 & 8) != 0 ? 8 : i, (i6 & 16) != 0 ? 0 : i2, (i6 & 32) != 0 ? 10 : i3, (i6 & 64) != 0 ? 24 : i4, (i6 & 128) != 0 ? 2 : i5);
    }

    public final AcRepeat getRepeat() {
        return this.repeat;
    }

    public final Set<Integer> getWeekdays() {
        return this.weekdays;
    }

    public final int getHour() {
        return this.hour;
    }

    public final int getMinute() {
        return this.minute;
    }

    public final int getDurationMin() {
        return this.durationMin;
    }

    public final int getTempC() {
        return this.tempC;
    }

    public final int getCycleMode() {
        return this.cycleMode;
    }

    public final Set<Integer> effectiveWeekdays() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.repeat.ordinal()];
        if (i == 1 || i == 2) {
            return SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
        }
        if (i == 3) {
            return SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 4, 5});
        }
        if (i == 4) {
            return SetsKt.setOf((Object[]) new Integer[]{6, 7});
        }
        if (i == 5) {
            return this.weekdays.isEmpty() ? SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7}) : this.weekdays;
        }
        throw new NoWhenBranchMatchedException();
    }
}
