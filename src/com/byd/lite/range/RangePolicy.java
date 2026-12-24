package com.byd.lite.range;

/* JADX INFO: loaded from: classes3.dex */
public final class RangePolicy {
    public static final long OBS_MAX = 1800000;
    public static final long RESULT_MAX = 604800000;

    public static int estimate(long j, long j2, int i, boolean z, long j3, double d) {
        if (j2 <= 0 || j2 > j || j - j2 > OBS_MAX || j3 <= 0 || j3 > j || j - j3 > RESULT_MAX || j2 < j3 || i < 0 || i > 100 || !Double.isFinite(d) || d < 1.0d || d > 3000.0d) {
            return -1;
        }
        return (int) Math.round(d);
    }
}
