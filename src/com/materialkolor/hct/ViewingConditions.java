package com.materialkolor.hct;

import com.materialkolor.utils.ColorUtils;
import com.materialkolor.utils.MathUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ViewingConditions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0013\n\u0002\b\u0013\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cBY\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/materialkolor/hct/ViewingConditions;", "", "n", "", "aw", "nbb", "ncb", "c", "nc", "rgbD", "", "fl", "flRoot", "z", "<init>", "(DDDDDD[DDDD)V", "getN", "()D", "getAw", "getNbb", "getNcb", "getC", "getNc", "getRgbD", "()[D", "getFl", "getFlRoot", "getZ", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ViewingConditions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final ViewingConditions DEFAULT;
    private final double aw;
    private final double c;
    private final double fl;
    private final double flRoot;
    private final double n;
    private final double nbb;
    private final double nc;
    private final double ncb;
    private final double[] rgbD;
    private final double z;

    public /* synthetic */ ViewingConditions(double d, double d2, double d3, double d4, double d5, double d6, double[] dArr, double d7, double d8, double d9, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, d4, d5, d6, dArr, d7, d8, d9);
    }

    private ViewingConditions(double d, double d2, double d3, double d4, double d5, double d6, double[] dArr, double d7, double d8, double d9) {
        this.n = d;
        this.aw = d2;
        this.nbb = d3;
        this.ncb = d4;
        this.c = d5;
        this.nc = d6;
        this.rgbD = dArr;
        this.fl = d7;
        this.flRoot = d8;
        this.z = d9;
    }

    public final double getN() {
        return this.n;
    }

    public final double getAw() {
        return this.aw;
    }

    public final double getNbb() {
        return this.nbb;
    }

    public final double getNcb() {
        return this.ncb;
    }

    public final double getC() {
        return this.c;
    }

    public final double getNc() {
        return this.nc;
    }

    public final double[] getRgbD() {
        return this.rgbD;
    }

    public final double getFl() {
        return this.fl;
    }

    public final double getFlRoot() {
        return this.flRoot;
    }

    public final double getZ() {
        return this.z;
    }

    /* JADX INFO: compiled from: ViewingConditions.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/materialkolor/hct/ViewingConditions$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/materialkolor/hct/ViewingConditions;", "getDEFAULT", "()Lcom/materialkolor/hct/ViewingConditions;", "make", "whitePoint", "", "adaptingLuminance", "", "backgroundLstar", "surround", "discountingIlluminant", "", "defaultWithBackgroundLstar", "lstar", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewingConditions getDEFAULT() {
            return ViewingConditions.DEFAULT;
        }

        public final ViewingConditions make(double[] whitePoint, double adaptingLuminance, double backgroundLstar, double surround, boolean discountingIlluminant) {
            double dLerp;
            Intrinsics.checkNotNullParameter(whitePoint, "whitePoint");
            double dMax = Math.max(0.1d, backgroundLstar);
            double[][] xYZ_TO_CAM16RGB$material_color_utilities = Cam16.INSTANCE.getXYZ_TO_CAM16RGB$material_color_utilities();
            double d = whitePoint[0];
            double[] dArr = xYZ_TO_CAM16RGB$material_color_utilities[0];
            double d2 = dArr[0] * d;
            double d3 = whitePoint[1];
            double d4 = d2 + (dArr[1] * d3);
            double d5 = whitePoint[2];
            double d6 = d4 + (dArr[2] * d5);
            double[] dArr2 = xYZ_TO_CAM16RGB$material_color_utilities[1];
            double d7 = (dArr2[0] * d) + (dArr2[1] * d3) + (dArr2[2] * d5);
            double[] dArr3 = xYZ_TO_CAM16RGB$material_color_utilities[2];
            double d8 = (d * dArr3[0]) + (d3 * dArr3[1]) + (d5 * dArr3[2]);
            double d9 = (surround / 10.0d) + 0.8d;
            if (d9 >= 0.9d) {
                dLerp = MathUtils.INSTANCE.lerp(0.59d, 0.69d, (d9 - 0.9d) * 10.0d);
            } else {
                dLerp = MathUtils.INSTANCE.lerp(0.525d, 0.59d, (d9 - 0.8d) * 10.0d);
            }
            double d10 = dLerp;
            double dCoerceIn = RangesKt.coerceIn(discountingIlluminant ? 1.0d : (1.0d - (Math.exp(((-adaptingLuminance) - 42.0d) / 92.0d) * 0.2777777777777778d)) * d9, 0.0d, 1.0d);
            double[] dArr4 = {(((100.0d / d6) * dCoerceIn) + 1.0d) - dCoerceIn, (((100.0d / d7) * dCoerceIn) + 1.0d) - dCoerceIn, (((100.0d / d8) * dCoerceIn) + 1.0d) - dCoerceIn};
            double d11 = 5.0d * adaptingLuminance;
            double d12 = 1.0d / (d11 + 1.0d);
            double d13 = d12 * d12 * d12 * d12;
            double d14 = 1.0d - d13;
            double dCbrt = (d13 * adaptingLuminance) + (d14 * 0.1d * d14 * Math.cbrt(d11));
            double dYFromLstar = ColorUtils.INSTANCE.yFromLstar(dMax) / whitePoint[1];
            double dSqrt = Math.sqrt(dYFromLstar) + 1.48d;
            double dPow = 0.725d / Math.pow(dYFromLstar, 0.2d);
            double[] dArr5 = {Math.pow(((dArr4[0] * dCbrt) * d6) / 100.0d, 0.42d), Math.pow(((dArr4[1] * dCbrt) * d7) / 100.0d, 0.42d), Math.pow(((dArr4[2] * dCbrt) * d8) / 100.0d, 0.42d)};
            double d15 = dArr5[0];
            double d16 = (d15 * 400.0d) / (d15 + 27.13d);
            double d17 = dArr5[1];
            double d18 = (d17 * 400.0d) / (d17 + 27.13d);
            double d19 = dArr5[2];
            double[] dArr6 = {d16, d18, (400.0d * d19) / (d19 + 27.13d)};
            return new ViewingConditions(dYFromLstar, ((dArr6[0] * 2.0d) + dArr6[1] + (dArr6[2] * 0.05d)) * dPow, dPow, dPow, d10, d9, dArr4, dCbrt, Math.pow(dCbrt, 0.25d), dSqrt, null);
        }

        public final ViewingConditions defaultWithBackgroundLstar(double lstar) {
            return make(ColorUtils.INSTANCE.whitePointD65(), (ColorUtils.INSTANCE.yFromLstar(50.0d) * 63.66197723675813d) / 100.0d, lstar, 2.0d, false);
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        DEFAULT = companion.defaultWithBackgroundLstar(50.0d);
    }
}
