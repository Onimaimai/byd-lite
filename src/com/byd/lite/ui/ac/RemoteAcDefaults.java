package com.byd.lite.ui.ac;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AcScheduleEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b"}, d2 = {"Lcom/byd/lite/ui/ac/RemoteAcDefaults;", "", "tempC", "", "durationMin", "cycleMode", "<init>", "(III)V", "getTempC", "()I", "setTempC", "(I)V", "getDurationMin", "setDurationMin", "getCycleMode", "setCycleMode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RemoteAcDefaults {
    public static final int $stable = 8;
    private int cycleMode;
    private int durationMin;
    private int tempC;

    public RemoteAcDefaults() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ RemoteAcDefaults copy$default(RemoteAcDefaults remoteAcDefaults, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = remoteAcDefaults.tempC;
        }
        if ((i4 & 2) != 0) {
            i2 = remoteAcDefaults.durationMin;
        }
        if ((i4 & 4) != 0) {
            i3 = remoteAcDefaults.cycleMode;
        }
        return remoteAcDefaults.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTempC() {
        return this.tempC;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDurationMin() {
        return this.durationMin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCycleMode() {
        return this.cycleMode;
    }

    public final RemoteAcDefaults copy(int tempC, int durationMin, int cycleMode) {
        return new RemoteAcDefaults(tempC, durationMin, cycleMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteAcDefaults)) {
            return false;
        }
        RemoteAcDefaults remoteAcDefaults = (RemoteAcDefaults) other;
        return this.tempC == remoteAcDefaults.tempC && this.durationMin == remoteAcDefaults.durationMin && this.cycleMode == remoteAcDefaults.cycleMode;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.tempC) * 31) + Integer.hashCode(this.durationMin)) * 31) + Integer.hashCode(this.cycleMode);
    }

    public String toString() {
        return "RemoteAcDefaults(tempC=" + this.tempC + ", durationMin=" + this.durationMin + ", cycleMode=" + this.cycleMode + ")";
    }

    public RemoteAcDefaults(int i, int i2, int i3) {
        this.tempC = i;
        this.durationMin = i2;
        this.cycleMode = i3;
    }

    public /* synthetic */ RemoteAcDefaults(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 24 : i, (i4 & 2) != 0 ? 10 : i2, (i4 & 4) != 0 ? 2 : i3);
    }

    public final int getTempC() {
        return this.tempC;
    }

    public final void setTempC(int i) {
        this.tempC = i;
    }

    public final int getDurationMin() {
        return this.durationMin;
    }

    public final void setDurationMin(int i) {
        this.durationMin = i;
    }

    public final int getCycleMode() {
        return this.cycleMode;
    }

    public final void setCycleMode(int i) {
        this.cycleMode = i;
    }
}
