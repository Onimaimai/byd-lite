package com.materialkolor.quantize;

import com.materialkolor.utils.ColorUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PointProviderLab.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"Lcom/materialkolor/quantize/PointProviderLab;", "Lcom/materialkolor/quantize/PointProvider;", "<init>", "()V", "fromInt", "", "argb", "", "toInt", "point", "distance", "", "a", "b", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PointProviderLab implements PointProvider {
    @Override // com.materialkolor.quantize.PointProvider
    public double[] fromInt(int argb) {
        double[] dArrLabFromArgb = ColorUtils.INSTANCE.labFromArgb(argb);
        return new double[]{dArrLabFromArgb[0], dArrLabFromArgb[1], dArrLabFromArgb[2]};
    }

    @Override // com.materialkolor.quantize.PointProvider
    public int toInt(double[] point) {
        Intrinsics.checkNotNullParameter(point, "point");
        return ColorUtils.INSTANCE.argbFromLab(point[0], point[1], point[2]);
    }

    @Override // com.materialkolor.quantize.PointProvider
    public double distance(double[] a, double[] b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        double d = a[0] - b[0];
        double d2 = a[1] - b[1];
        double d3 = a[2] - b[2];
        return (d * d) + (d2 * d2) + (d3 * d3);
    }
}
