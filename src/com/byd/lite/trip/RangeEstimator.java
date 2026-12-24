package com.byd.lite.trip;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class RangeEstimator {
    public static final long MAX_EDGE_MS = 300000;
    public static final long MAX_GAP_MS = 900000;
    public static final long TRIP_MAX_GAP_MS = 2700000;

    public static final class Sample {
        public final boolean charging;
        public final int soc;
        public final long timeMs;
        public final boolean trusted;

        public Sample(long j, int i, boolean z, boolean z2) {
            this.timeMs = j;
            this.soc = i;
            this.charging = z;
            this.trusted = z2;
        }
    }

    public static final class Result {
        public final int endSoc;
        public final double fullRangeKm;
        public final double percentPer100Km;
        public final double remainingRangeKm;
        public final int socDropPercentPoints;
        public final int startSoc;

        Result(double d, double d2, double d3, int i, int i2, int i3) {
            this.percentPer100Km = d;
            this.fullRangeKm = d2;
            this.remainingRangeKm = d3;
            this.socDropPercentPoints = i;
            this.startSoc = i2;
            this.endSoc = i3;
        }
    }

    public static Result estimate(long j, long j2, double d, List<Sample> list) {
        if (j > 0 && j2 > j && Double.isFinite(d) && d >= 1.0d && list != null && list.size() >= 2) {
            for (int i = 0; i < list.size(); i++) {
                Sample sample = list.get(i);
                if (sample == null || (i > 0 && sample.timeMs <= list.get(i - 1).timeMs)) {
                    return null;
                }
            }
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < list.size(); i4++) {
                if (list.get(i4).timeMs <= j) {
                    i3 = i4;
                }
            }
            if (i3 < 0) {
                for (int i5 = 0; i5 < list.size(); i5++) {
                    Sample sample2 = list.get(i5);
                    if (sample2.timeMs > j) {
                        if (sample2.timeMs - j > MAX_EDGE_MS) {
                            break;
                        }
                        i3 = i5;
                        break;
                    }
                }
            }
            if (i3 < 0) {
                return null;
            }
            int i6 = i3 + 1;
            for (int i7 = i6; i7 < list.size(); i7++) {
                if (list.get(i7).timeMs >= j2) {
                    i2 = i7;
                    break;
                }
            }
            if (i2 < 0) {
                int i8 = i2;
                for (int i9 = i6; i9 < list.size() && list.get(i9).timeMs < j2; i9++) {
                    i8 = i9;
                }
                if (i8 < 0 || j2 - list.get(i8).timeMs > MAX_EDGE_MS) {
                    return null;
                }
                i2 = i8;
            }
            if (i2 > i6 && list.get(i2).timeMs - j2 > MAX_EDGE_MS) {
                int i10 = i2 - 1;
                if (j2 - list.get(i10).timeMs <= MAX_EDGE_MS) {
                    i2 = i10;
                }
            }
            if (i2 <= i3) {
                return null;
            }
            Sample sample3 = list.get(i3);
            Sample sample4 = list.get(i2);
            if (j - sample3.timeMs <= MAX_EDGE_MS && sample4.timeMs - j2 <= MAX_EDGE_MS) {
                int i11 = i2;
                int i12 = i3;
                Result resultCompute = compute(j, j2, d, list, i12, i11, true);
                return resultCompute != null ? resultCompute : compute(j, j2, d, list, i12, i11, false);
            }
        }
        return null;
    }

    private static Result compute(long j, long j2, double d, List<Sample> list, int i, int i2, boolean z) {
        Sample sample = list.get(i);
        int i3 = i;
        Sample sample2 = null;
        while (i3 <= i2) {
            Sample sample3 = list.get(i3);
            if ((z && (!sample3.trusted || sample3.charging)) || sample3.soc < 0 || sample3.soc > 100) {
                return null;
            }
            if (sample2 != null) {
                if (sample3.timeMs - sample2.timeMs > TRIP_MAX_GAP_MS) {
                    return null;
                }
                if (sample3.soc > sample2.soc && (sample3.soc - sample2.soc > 1 || sample3.soc > sample.soc)) {
                    return null;
                }
            }
            i3++;
            sample2 = sample3;
        }
        Sample sample4 = list.get(i2);
        int i4 = sample.soc - sample4.soc;
        if (i4 < 2) {
            return null;
        }
        double d2 = i4;
        return new Result((d2 * 100.0d) / d, (100.0d * d) / d2, (((double) sample4.soc) * d) / d2, i4, sample.soc, sample4.soc);
    }
}
