package com.materialkolor.dynamiccolor;

import com.materialkolor.utils.MathUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: ContrastCurve.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/materialkolor/dynamiccolor/ContrastCurve;", "", "low", "", "normal", "medium", "high", "<init>", "(DDDD)V", "get", "contrastLevel", "equals", "", "other", "hashCode", "", "toString", "", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContrastCurve {
    private final double high;
    private final double low;
    private final double medium;
    private final double normal;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContrastCurve)) {
            return false;
        }
        ContrastCurve contrastCurve = (ContrastCurve) other;
        return Double.compare(this.low, contrastCurve.low) == 0 && Double.compare(this.normal, contrastCurve.normal) == 0 && Double.compare(this.medium, contrastCurve.medium) == 0 && Double.compare(this.high, contrastCurve.high) == 0;
    }

    public int hashCode() {
        return (((((Double.hashCode(this.low) * 31) + Double.hashCode(this.normal)) * 31) + Double.hashCode(this.medium)) * 31) + Double.hashCode(this.high);
    }

    public String toString() {
        return "ContrastCurve(low=" + this.low + ", normal=" + this.normal + ", medium=" + this.medium + ", high=" + this.high + ")";
    }

    public ContrastCurve(double d, double d2, double d3, double d4) {
        this.low = d;
        this.normal = d2;
        this.medium = d3;
        this.high = d4;
    }

    public final double get(double contrastLevel) {
        if (contrastLevel <= -1.0d) {
            return this.low;
        }
        if (contrastLevel < 0.0d) {
            return MathUtils.INSTANCE.lerp(this.low, this.normal, (contrastLevel - (-1.0d)) / 1.0d);
        }
        if (contrastLevel < 0.5d) {
            return MathUtils.INSTANCE.lerp(this.normal, this.medium, (contrastLevel - 0.0d) / 0.5d);
        }
        if (contrastLevel < 1.0d) {
            return MathUtils.INSTANCE.lerp(this.medium, this.high, (contrastLevel - 0.5d) / 0.5d);
        }
        return this.high;
    }
}
