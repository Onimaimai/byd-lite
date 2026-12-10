package com.materialkolor.hct;

import com.materialkolor.utils.ColorUtils;
import com.materialkolor.utils.MathUtils;
import com.materialkolor.utils.PowKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Cam16.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#BQ\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0000J\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/materialkolor/hct/Cam16;", "", "hue", "", "chroma", "j", "q", "m", "s", "jstar", "astar", "bstar", "<init>", "(DDDDDDDDD)V", "getHue", "()D", "getChroma", "getJ", "getQ", "getM", "getS", "getJstar", "getAstar", "getBstar", "tempArray", "", "distance", "other", "toInt", "", "viewed", "viewingConditions", "Lcom/materialkolor/hct/ViewingConditions;", "xyzInViewingConditions", "returnArray", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Cam16 {
    private final double astar;
    private final double bstar;
    private final double chroma;
    private final double hue;
    private final double j;
    private final double jstar;
    private final double m;
    private final double q;
    private final double s;
    private final double[] tempArray;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final double[][] XYZ_TO_CAM16RGB = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
    private static final double[][] CAM16RGB_TO_XYZ = {new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};

    public /* synthetic */ Cam16(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, d4, d5, d6, d7, d8, d9);
    }

    private Cam16(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.hue = d;
        this.chroma = d2;
        this.j = d3;
        this.q = d4;
        this.m = d5;
        this.s = d6;
        this.jstar = d7;
        this.astar = d8;
        this.bstar = d9;
        this.tempArray = new double[]{0.0d, 0.0d, 0.0d};
    }

    public final double getHue() {
        return this.hue;
    }

    public final double getChroma() {
        return this.chroma;
    }

    public final double getJ() {
        return this.j;
    }

    public final double getQ() {
        return this.q;
    }

    public final double getM() {
        return this.m;
    }

    public final double getS() {
        return this.s;
    }

    public final double getJstar() {
        return this.jstar;
    }

    public final double getAstar() {
        return this.astar;
    }

    public final double getBstar() {
        return this.bstar;
    }

    public final double distance(Cam16 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        double d = this.jstar - other.jstar;
        double d2 = this.astar - other.astar;
        double d3 = this.bstar - other.bstar;
        return Math.pow(Math.sqrt((d * d) + (d2 * d2) + (d3 * d3)), 0.63d) * 1.41d;
    }

    public final int toInt() {
        return viewed(ViewingConditions.INSTANCE.getDEFAULT());
    }

    public final int viewed(ViewingConditions viewingConditions) {
        Intrinsics.checkNotNullParameter(viewingConditions, "viewingConditions");
        double[] dArrXyzInViewingConditions = xyzInViewingConditions(viewingConditions, this.tempArray);
        return ColorUtils.INSTANCE.argbFromXyz(dArrXyzInViewingConditions[0], dArrXyzInViewingConditions[1], dArrXyzInViewingConditions[2]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final double[] xyzInViewingConditions(ViewingConditions viewingConditions, double[] returnArray) {
        double dSqrt;
        Intrinsics.checkNotNullParameter(viewingConditions, "viewingConditions");
        double d = this.chroma;
        if (d == 0.0d) {
            dSqrt = 0.0d;
        } else {
            double d2 = this.j;
            if (d2 == 0.0d) {
                dSqrt = 0.0d;
            } else {
                dSqrt = d / Math.sqrt(d2 / 100.0d);
            }
        }
        double dPow = PowKt.pow(dSqrt / PowKt.pow(1.64d - PowKt.pow(0.29d, viewingConditions.getN()), 0.73d), 1.1111111111111112d);
        double radians = MathUtils.INSTANCE.toRadians(this.hue);
        double dCos = (Math.cos(2.0d + radians) + 3.8d) * 0.25d;
        double aw = viewingConditions.getAw() * PowKt.pow(this.j / 100.0d, (1.0d / viewingConditions.getC()) / viewingConditions.getZ());
        double nc = dCos * 3846.153846153846d * viewingConditions.getNc() * viewingConditions.getNcb();
        double nbb = aw / viewingConditions.getNbb();
        double dSin = Math.sin(radians);
        double dCos2 = Math.cos(radians);
        double d3 = (((0.305d + nbb) * 23.0d) * dPow) / (((nc * 23.0d) + ((11.0d * dPow) * dCos2)) + ((dPow * 108.0d) * dSin));
        double d4 = dCos2 * d3;
        double d5 = d3 * dSin;
        double d6 = nbb * 460.0d;
        double d7 = (((451.0d * d4) + d6) + (288.0d * d5)) / 1403.0d;
        double d8 = ((d6 - (891.0d * d4)) - (261.0d * d5)) / 1403.0d;
        double d9 = ((d6 - (d4 * 220.0d)) - (d5 * 6300.0d)) / 1403.0d;
        double dSignum = ((double) MathUtils.INSTANCE.signum(d7)) * (100.0d / viewingConditions.getFl()) * PowKt.pow(Math.max(0.0d, (Math.abs(d7) * 27.13d) / (400.0d - Math.abs(d7))), 2.380952380952381d);
        double dSignum2 = ((double) MathUtils.INSTANCE.signum(d8)) * (100.0d / viewingConditions.getFl()) * PowKt.pow(Math.max(0.0d, (Math.abs(d8) * 27.13d) / (400.0d - Math.abs(d8))), 2.380952380952381d);
        double dSignum3 = ((double) MathUtils.INSTANCE.signum(d9)) * (100.0d / viewingConditions.getFl()) * PowKt.pow(Math.max(0.0d, (Math.abs(d9) * 27.13d) / (400.0d - Math.abs(d9))), 2.380952380952381d);
        double d10 = dSignum / viewingConditions.getRgbD()[0];
        double d11 = dSignum2 / viewingConditions.getRgbD()[1];
        double d12 = dSignum3 / viewingConditions.getRgbD()[2];
        double[][] dArr = CAM16RGB_TO_XYZ;
        double[] dArr2 = dArr[0];
        double d13 = (dArr2[0] * d10) + (dArr2[1] * d11) + (dArr2[2] * d12);
        double[] dArr3 = dArr[1];
        double d14 = (dArr3[0] * d10) + (dArr3[1] * d11) + (dArr3[2] * d12);
        double[] dArr4 = dArr[2];
        double d15 = (d10 * dArr4[0]) + (d11 * dArr4[1]) + (d12 * dArr4[2]);
        if (returnArray != null) {
            returnArray[0] = d13;
            returnArray[1] = d14;
            returnArray[2] = d15;
            return returnArray;
        }
        return new double[]{d13, d14, d15};
    }

    /* JADX INFO: compiled from: Cam16.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0013\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J&\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0015J(\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001e\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015J&\u0010!\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\b¨\u0006\""}, d2 = {"Lcom/materialkolor/hct/Cam16$Companion;", "", "<init>", "()V", "XYZ_TO_CAM16RGB", "", "", "getXYZ_TO_CAM16RGB$material_color_utilities", "()[[D", "[[D", "CAM16RGB_TO_XYZ", "getCAM16RGB_TO_XYZ$material_color_utilities", "fromInt", "Lcom/materialkolor/hct/Cam16;", "argb", "", "fromIntInViewingConditions", "viewingConditions", "Lcom/materialkolor/hct/ViewingConditions;", "fromXyzInViewingConditions", "x", "", "y", "z", "fromJch", "j", "c", "h", "fromJchInViewingConditions", "fromUcs", "jstar", "astar", "bstar", "fromUcsInViewingConditions", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final double[][] getXYZ_TO_CAM16RGB$material_color_utilities() {
            return Cam16.XYZ_TO_CAM16RGB;
        }

        public final double[][] getCAM16RGB_TO_XYZ$material_color_utilities() {
            return Cam16.CAM16RGB_TO_XYZ;
        }

        public final Cam16 fromInt(int argb) {
            return fromIntInViewingConditions(argb, ViewingConditions.INSTANCE.getDEFAULT());
        }

        public final Cam16 fromIntInViewingConditions(int argb, ViewingConditions viewingConditions) {
            Intrinsics.checkNotNullParameter(viewingConditions, "viewingConditions");
            double dLinearized = ColorUtils.INSTANCE.linearized((16711680 & argb) >> 16);
            double dLinearized2 = ColorUtils.INSTANCE.linearized((65280 & argb) >> 8);
            double dLinearized3 = ColorUtils.INSTANCE.linearized(argb & 255);
            return fromXyzInViewingConditions((0.41233895d * dLinearized) + (0.35762064d * dLinearized2) + (0.18051042d * dLinearized3), (0.2126d * dLinearized) + (0.7152d * dLinearized2) + (0.0722d * dLinearized3), (dLinearized * 0.01932141d) + (dLinearized2 * 0.11916382d) + (dLinearized3 * 0.95034478d), viewingConditions);
        }

        public final Cam16 fromXyzInViewingConditions(double x, double y, double z, ViewingConditions viewingConditions) {
            Intrinsics.checkNotNullParameter(viewingConditions, "viewingConditions");
            double[][] xYZ_TO_CAM16RGB$material_color_utilities = getXYZ_TO_CAM16RGB$material_color_utilities();
            double[] dArr = xYZ_TO_CAM16RGB$material_color_utilities[0];
            double d = (dArr[0] * x) + (dArr[1] * y) + (dArr[2] * z);
            double[] dArr2 = xYZ_TO_CAM16RGB$material_color_utilities[1];
            double d2 = (dArr2[0] * x) + (dArr2[1] * y) + (dArr2[2] * z);
            double[] dArr3 = xYZ_TO_CAM16RGB$material_color_utilities[2];
            double d3 = (dArr3[0] * x) + (dArr3[1] * y) + (dArr3[2] * z);
            double d4 = viewingConditions.getRgbD()[0] * d;
            double d5 = viewingConditions.getRgbD()[1] * d2;
            double d6 = viewingConditions.getRgbD()[2] * d3;
            double dPow = PowKt.pow((viewingConditions.getFl() * Math.abs(d4)) / 100.0d, 0.42d);
            double dPow2 = PowKt.pow((viewingConditions.getFl() * Math.abs(d5)) / 100.0d, 0.42d);
            double dPow3 = PowKt.pow((viewingConditions.getFl() * Math.abs(d6)) / 100.0d, 0.42d);
            double dSignum = ((((double) MathUtils.INSTANCE.signum(d4)) * 400.0d) * dPow) / (dPow + 27.13d);
            double dSignum2 = ((((double) MathUtils.INSTANCE.signum(d5)) * 400.0d) * dPow2) / (dPow2 + 27.13d);
            double dSignum3 = ((((double) MathUtils.INSTANCE.signum(d6)) * 400.0d) * dPow3) / (dPow3 + 27.13d);
            double d7 = (((dSignum * 11.0d) + ((-12.0d) * dSignum2)) + dSignum3) / 11.0d;
            double d8 = ((dSignum + dSignum2) - (dSignum3 * 2.0d)) / 9.0d;
            double d9 = dSignum2 * 20.0d;
            double d10 = (((dSignum * 20.0d) + d9) + (21.0d * dSignum3)) / 20.0d;
            double d11 = (((dSignum * 40.0d) + d9) + dSignum3) / 20.0d;
            double dSanitizeDegrees = MathUtils.INSTANCE.sanitizeDegrees(MathUtils.INSTANCE.toDegrees(Math.atan2(d8, d7)));
            double radians = MathUtils.INSTANCE.toRadians(dSanitizeDegrees);
            double dPow4 = PowKt.pow((d11 * viewingConditions.getNbb()) / viewingConditions.getAw(), viewingConditions.getC() * viewingConditions.getZ()) * 100.0d;
            double d12 = dPow4 / 100.0d;
            double c = (4.0d / viewingConditions.getC()) * Math.sqrt(d12) * (viewingConditions.getAw() + 4.0d) * viewingConditions.getFlRoot();
            double dPow5 = PowKt.pow(1.64d - PowKt.pow(0.29d, viewingConditions.getN()), 0.73d) * PowKt.pow(((((((Math.cos(MathUtils.INSTANCE.toRadians(dSanitizeDegrees < 20.14d ? 360.0d + dSanitizeDegrees : dSanitizeDegrees) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * viewingConditions.getNc()) * viewingConditions.getNcb()) * Math.hypot(d7, d8)) / (d10 + 0.305d), 0.9d);
            double dSqrt = dPow5 * Math.sqrt(d12);
            double flRoot = dSqrt * viewingConditions.getFlRoot();
            double dSqrt2 = Math.sqrt((dPow5 * viewingConditions.getC()) / (viewingConditions.getAw() + 4.0d)) * 50.0d;
            double d13 = (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d);
            double dLog1p = Math.log1p(0.0228d * flRoot) * 43.859649122807014d;
            return new Cam16(dSanitizeDegrees, dSqrt, dPow4, c, flRoot, dSqrt2, d13, dLog1p * Math.cos(radians), dLog1p * Math.sin(radians), null);
        }

        public final Cam16 fromJch(double j, double c, double h) {
            return fromJchInViewingConditions(j, c, h, ViewingConditions.INSTANCE.getDEFAULT());
        }

        private final Cam16 fromJchInViewingConditions(double j, double c, double h, ViewingConditions viewingConditions) {
            double d = j / 100.0d;
            double c2 = (4.0d / viewingConditions.getC()) * Math.sqrt(d) * (viewingConditions.getAw() + 4.0d) * viewingConditions.getFlRoot();
            double flRoot = c * viewingConditions.getFlRoot();
            double dSqrt = Math.sqrt(((c / Math.sqrt(d)) * viewingConditions.getC()) / (viewingConditions.getAw() + 4.0d)) * 50.0d;
            double radians = MathUtils.INSTANCE.toRadians(h);
            double d2 = (1.7000000000000002d * j) / ((0.007d * j) + 1.0d);
            double dLog1p = Math.log1p(0.0228d * flRoot) * 43.859649122807014d;
            return new Cam16(h, c, j, c2, flRoot, dSqrt, d2, dLog1p * Math.cos(radians), dLog1p * Math.sin(radians), null);
        }

        public final Cam16 fromUcs(double jstar, double astar, double bstar) {
            return fromUcsInViewingConditions(jstar, astar, bstar, ViewingConditions.INSTANCE.getDEFAULT());
        }

        public final Cam16 fromUcsInViewingConditions(double jstar, double astar, double bstar, ViewingConditions viewingConditions) {
            Intrinsics.checkNotNullParameter(viewingConditions, "viewingConditions");
            double dExpm1 = (Math.expm1(Math.hypot(astar, bstar) * 0.0228d) / 0.0228d) / viewingConditions.getFlRoot();
            double dAtan2 = Math.atan2(bstar, astar) * 57.29577951308232d;
            if (dAtan2 < 0.0d) {
                dAtan2 += 360.0d;
            }
            return fromJchInViewingConditions(jstar / (1.0d - ((jstar - 100.0d) * 0.007d)), dExpm1, dAtan2, viewingConditions);
        }
    }
}
