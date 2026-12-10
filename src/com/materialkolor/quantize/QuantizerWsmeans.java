package com.materialkolor.quantize;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* JADX INFO: compiled from: QuantizerWsmeans.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/materialkolor/quantize/QuantizerWsmeans;", "", "<init>", "()V", "MAX_ITERATIONS", "", "MIN_MOVEMENT_DISTANCE", "", "quantize", "", "inputPixels", "", "startingClusters", "maxColors", "Distance", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuantizerWsmeans {
    public static final QuantizerWsmeans INSTANCE = new QuantizerWsmeans();
    private static final int MAX_ITERATIONS = 10;
    private static final double MIN_MOVEMENT_DISTANCE = 3.0d;

    private QuantizerWsmeans() {
    }

    public final Map<Integer, Integer> quantize(int[] inputPixels, int[] startingClusters, int maxColors) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(inputPixels, "inputPixels");
        Intrinsics.checkNotNullParameter(startingClusters, "startingClusters");
        Random Random = RandomKt.Random(272008);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        double[][] dArr = new double[inputPixels.length][];
        int[] iArr = new int[inputPixels.length];
        PointProviderLab pointProviderLab = new PointProviderLab();
        int i4 = 0;
        for (int i5 : inputPixels) {
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i5));
            if (num == null) {
                dArr[i4] = pointProviderLab.fromInt(i5);
                iArr[i4] = i5;
                i4++;
                linkedHashMap.put(Integer.valueOf(i5), 1);
            } else {
                linkedHashMap.put(Integer.valueOf(i5), Integer.valueOf(num.intValue() + 1));
            }
        }
        int[] iArr2 = new int[i4];
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj = linkedHashMap.get(Integer.valueOf(iArr[i6]));
            Intrinsics.checkNotNull(obj);
            iArr2[i6] = ((Number) obj).intValue();
        }
        int iMin = Math.min(maxColors, i4);
        if (!(startingClusters.length == 0)) {
            iMin = Math.min(iMin, startingClusters.length);
        }
        double[][] dArr2 = new double[iMin][];
        int length = startingClusters.length;
        for (int i7 = 0; i7 < length; i7++) {
            dArr2[i7] = pointProviderLab.fromInt(startingClusters[i7]);
        }
        int[] iArr3 = new int[i4];
        for (int i8 = 0; i8 < i4; i8++) {
            iArr3[i8] = Random.nextInt(iMin);
        }
        int[][] iArr4 = new int[iMin][];
        for (int i9 = 0; i9 < iMin; i9++) {
            iArr4[i9] = new int[iMin];
        }
        Distance[][] distanceArr = new Distance[iMin][];
        for (int i10 = 0; i10 < iMin; i10++) {
            Distance[] distanceArr2 = new Distance[iMin];
            for (int i11 = 0; i11 < iMin; i11++) {
                distanceArr2[i11] = new Distance();
            }
            distanceArr[i10] = distanceArr2;
        }
        for (int i12 = 0; i12 < iMin; i12++) {
            distanceArr[i12] = new Distance[iMin];
            for (int i13 = 0; i13 < iMin; i13++) {
                distanceArr[i12][i13] = new Distance();
            }
        }
        int[] iArr5 = new int[iMin];
        int i14 = 0;
        while (true) {
            if (i14 >= 10) {
                i = 0;
                break;
            }
            int i15 = 0;
            while (i15 < iMin) {
                int i16 = i15 + 1;
                int i17 = i16;
                while (i17 < iMin) {
                    double[] dArr3 = dArr2[i15];
                    Intrinsics.checkNotNull(dArr3);
                    double[] dArr4 = dArr2[i17];
                    Intrinsics.checkNotNull(dArr4);
                    int[] iArr6 = iArr2;
                    double dDistance = pointProviderLab.distance(dArr3, dArr4);
                    Distance distance = distanceArr[i17][i15];
                    Intrinsics.checkNotNull(distance);
                    distance.setDistance(dDistance);
                    Distance distance2 = distanceArr[i17][i15];
                    Intrinsics.checkNotNull(distance2);
                    distance2.setIndex(i15);
                    Distance distance3 = distanceArr[i15][i17];
                    Intrinsics.checkNotNull(distance3);
                    distance3.setDistance(dDistance);
                    Distance distance4 = distanceArr[i15][i17];
                    Intrinsics.checkNotNull(distance4);
                    distance4.setIndex(i17);
                    i17++;
                    iArr2 = iArr6;
                    iArr3 = iArr3;
                }
                int[] iArr7 = iArr2;
                int[] iArr8 = iArr3;
                Distance[] distanceArr3 = distanceArr[i15];
                if (distanceArr3.length > 1) {
                    ArraysKt.sortWith(distanceArr3, new Comparator() { // from class: com.materialkolor.quantize.QuantizerWsmeans$quantize$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues((QuantizerWsmeans.Distance) t, (QuantizerWsmeans.Distance) t2);
                        }
                    });
                }
                for (int i18 = 0; i18 < iMin; i18++) {
                    int[] iArr9 = iArr4[i15];
                    Intrinsics.checkNotNull(iArr9);
                    Distance distance5 = distanceArr[i15][i18];
                    Intrinsics.checkNotNull(distance5);
                    iArr9[i18] = distance5.getIndex();
                }
                iArr2 = iArr7;
                iArr3 = iArr8;
                i15 = i16;
            }
            int[] iArr10 = iArr2;
            int[] iArr11 = iArr3;
            i = 0;
            int i19 = 0;
            int i20 = 0;
            while (i19 < i4) {
                double[] dArr5 = dArr[i19];
                Intrinsics.checkNotNull(dArr5);
                int i21 = iArr11[i19];
                double[] dArr6 = dArr2[i21];
                Intrinsics.checkNotNull(dArr6);
                double dDistance2 = pointProviderLab.distance(dArr5, dArr6);
                int i22 = 0;
                int i23 = i19;
                double d = dDistance2;
                int i24 = -1;
                while (i22 < iMin) {
                    Distance distance6 = distanceArr[i21][i22];
                    if (distance6 != null && distance6.getDistance() < 4.0d * dDistance2) {
                        i3 = i20;
                        double[] dArr7 = dArr2[i22];
                        Intrinsics.checkNotNull(dArr7);
                        double dDistance3 = pointProviderLab.distance(dArr5, dArr7);
                        if (dDistance3 < d) {
                            i24 = i22;
                            d = dDistance3;
                        }
                    } else {
                        i3 = i20;
                    }
                    i22++;
                    i20 = i3;
                }
                int i25 = i20;
                if (i24 == -1 || Math.abs(Math.sqrt(d) - Math.sqrt(dDistance2)) <= MIN_MOVEMENT_DISTANCE) {
                    i20 = i25;
                } else {
                    i20 = i25 + 1;
                    iArr11[i23] = i24;
                }
                i19 = i23 + 1;
            }
            if (i20 == 0 && i14 != 0) {
                break;
            }
            double[] dArr8 = new double[iMin];
            double[] dArr9 = new double[iMin];
            double[] dArr10 = new double[iMin];
            ArraysKt.fill$default(iArr5, 0, 0, 0, 6, (Object) null);
            int i26 = 0;
            while (i26 < i4) {
                int i27 = iArr11[i26];
                double[] dArr11 = dArr[i26];
                int i28 = iArr10[i26];
                iArr5[i27] = iArr5[i27] + i28;
                double d2 = dArr8[i27];
                Intrinsics.checkNotNull(dArr11);
                double[] dArr12 = dArr8;
                double[] dArr13 = dArr9;
                double d3 = i28;
                dArr12[i27] = d2 + (dArr11[0] * d3);
                dArr13[i27] = dArr13[i27] + (dArr11[1] * d3);
                dArr10[i27] = dArr10[i27] + (dArr11[2] * d3);
                i26++;
                dArr8 = dArr12;
                dArr9 = dArr13;
            }
            double[] dArr14 = dArr8;
            double[] dArr15 = dArr9;
            int i29 = 0;
            while (i29 < iMin) {
                int i30 = iArr5[i29];
                if (i30 == 0) {
                    dArr2[i29] = new double[]{0.0d, 0.0d, 0.0d};
                    i2 = i29;
                } else {
                    double d4 = dArr14[i29];
                    i2 = i29;
                    double d5 = i30;
                    double d6 = d4 / d5;
                    double d7 = dArr15[i2] / d5;
                    double d8 = dArr10[i2] / d5;
                    double[] dArr16 = dArr2[i2];
                    Intrinsics.checkNotNull(dArr16);
                    dArr16[0] = d6;
                    double[] dArr17 = dArr2[i2];
                    Intrinsics.checkNotNull(dArr17);
                    dArr17[1] = d7;
                    double[] dArr18 = dArr2[i2];
                    Intrinsics.checkNotNull(dArr18);
                    dArr18[2] = d8;
                }
                i29 = i2 + 1;
            }
            i14++;
            iArr2 = iArr10;
            iArr3 = iArr11;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (int i31 = i; i31 < iMin; i31++) {
            int i32 = iArr5[i31];
            if (i32 != 0) {
                double[] dArr19 = dArr2[i31];
                Integer numValueOf = dArr19 != null ? Integer.valueOf(pointProviderLab.toInt(dArr19)) : null;
                if (numValueOf != null && !linkedHashMap2.containsKey(numValueOf)) {
                    linkedHashMap2.put(numValueOf, Integer.valueOf(i32));
                }
            }
        }
        return linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: QuantizerWsmeans.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0000H\u0096\u0082\u0004R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;", "", "<init>", "()V", "index", "", "getIndex", "()I", "setIndex", "(I)V", "distance", "", "getDistance", "()D", "setDistance", "(D)V", "compareTo", "other", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    static final class Distance implements Comparable<Distance> {
        private int index = -1;
        private double distance = -1.0d;

        public final int getIndex() {
            return this.index;
        }

        public final void setIndex(int i) {
            this.index = i;
        }

        public final double getDistance() {
            return this.distance;
        }

        public final void setDistance(double d) {
            this.distance = d;
        }

        @Override // java.lang.Comparable
        public int compareTo(Distance other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Double.compare(this.distance, other.distance);
        }
    }
}
