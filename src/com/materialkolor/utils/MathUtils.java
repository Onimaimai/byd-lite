package com.materialkolor.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MathUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007J\u0016\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J!\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007¨\u0006\u001e"}, d2 = {"Lcom/materialkolor/utils/MathUtils;", "", "<init>", "()V", "signum", "", "num", "", "lerp", "start", "stop", "amount", "sanitizeDegrees", "degrees", "rotationDirection", "from", "to", "differenceDegrees", "a", "b", "matrixMultiply", "", "row", "matrix", "", "([D[[D)[D", "toDegrees", "angrad", "toRadians", "angdeg", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MathUtils {
    public static final MathUtils INSTANCE = new MathUtils();

    public final double lerp(double start, double stop, double amount) {
        return ((1.0d - amount) * start) + (amount * stop);
    }

    public final double sanitizeDegrees(double degrees) {
        double d = degrees % 360.0d;
        return d < 0.0d ? d + 360.0d : d;
    }

    public final int signum(double num) {
        if (num < 0.0d) {
            return -1;
        }
        return num == 0.0d ? 0 : 1;
    }

    public final double toDegrees(double angrad) {
        return angrad * 57.29577951308232d;
    }

    public final double toRadians(double angdeg) {
        return angdeg * 0.017453292519943295d;
    }

    private MathUtils() {
    }

    public final int sanitizeDegrees(int degrees) {
        int i = degrees % 360;
        return i < 0 ? i + 360 : i;
    }

    public final double rotationDirection(double from, double to) {
        return sanitizeDegrees(to - from) <= 180.0d ? 1.0d : -1.0d;
    }

    public final double differenceDegrees(double a, double b) {
        return 180.0d - Math.abs(Math.abs(a - b) - 180.0d);
    }

    public final double[] matrixMultiply(double[] row, double[][] matrix) {
        Intrinsics.checkNotNullParameter(row, "row");
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        double d = row[0];
        double[] dArr = matrix[0];
        double d2 = dArr[0] * d;
        double d3 = row[1];
        double d4 = d2 + (dArr[1] * d3);
        double d5 = row[2];
        double d6 = d4 + (dArr[2] * d5);
        double[] dArr2 = matrix[1];
        double d7 = (dArr2[0] * d) + (dArr2[1] * d3) + (dArr2[2] * d5);
        double[] dArr3 = matrix[2];
        return new double[]{d6, d7, (d * dArr3[0]) + (d3 * dArr3[1]) + (d5 * dArr3[2])};
    }
}
