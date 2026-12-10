package com.materialkolor.temperature;

import com.materialkolor.hct.Hct;
import com.materialkolor.utils.ColorUtils;
import com.materialkolor.utils.MathUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemperatureCache.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0003J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010&\u001a\u00020\u0014H\u0016J\b\u0010'\u001a\u00020(H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u001c\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0012R\u001c\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0012R\"\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u000f¨\u0006*"}, d2 = {"Lcom/materialkolor/temperature/TemperatureCache;", "", "input", "Lcom/materialkolor/hct/Hct;", "<init>", "(Lcom/materialkolor/hct/Hct;)V", "precomputedComplement", "precomputedHctsByTemp", "", "precomputedHctsByHue", "precomputedTempsByHct", "", "", "complement", "getComplement", "()Lcom/materialkolor/hct/Hct;", "analogousColors", "getAnalogousColors", "()Ljava/util/List;", "count", "", "divisions", "getRelativeTemperature", "hct", "coldest", "getColdest", "hctsByHue", "getHctsByHue", "hctsByTemp", "getHctsByTemp", "tempsByHct", "getTempsByHct", "()Ljava/util/Map;", "warmest", "getWarmest", "equals", "", "other", "hashCode", "toString", "", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TemperatureCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Hct input;
    private Hct precomputedComplement;
    private List<Hct> precomputedHctsByHue;
    private List<Hct> precomputedHctsByTemp;
    private Map<Hct, Double> precomputedTempsByHct;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TemperatureCache) && Intrinsics.areEqual(this.input, ((TemperatureCache) other).input);
    }

    public int hashCode() {
        return this.input.getArgb();
    }

    public String toString() {
        return "TemperatureCache(input=" + this.input + ")";
    }

    public TemperatureCache(Hct input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.input = input;
    }

    public final Hct getComplement() {
        Hct hct = this.precomputedComplement;
        if (hct != null) {
            Intrinsics.checkNotNull(hct);
            return hct;
        }
        double hue = getColdest().getHue();
        Map<Hct, Double> tempsByHct = getTempsByHct();
        Intrinsics.checkNotNull(tempsByHct);
        Double d = tempsByHct.get(getColdest());
        Intrinsics.checkNotNull(d);
        double dDoubleValue = d.doubleValue();
        double hue2 = getWarmest().getHue();
        Map<Hct, Double> tempsByHct2 = getTempsByHct();
        Intrinsics.checkNotNull(tempsByHct2);
        Double d2 = tempsByHct2.get(getWarmest());
        Intrinsics.checkNotNull(d2);
        double dDoubleValue2 = d2.doubleValue() - dDoubleValue;
        boolean zIsBetween = INSTANCE.isBetween(this.input.getHue(), hue, hue2);
        double d3 = zIsBetween ? hue2 : hue;
        double d4 = zIsBetween ? hue : hue2;
        List<Hct> hctsByHue = getHctsByHue();
        Intrinsics.checkNotNull(hctsByHue);
        Hct hct2 = hctsByHue.get((int) Math.rint(this.input.getHue()));
        double relativeTemperature = 1.0d - getRelativeTemperature(this.input);
        double d5 = 1000.0d;
        for (double d6 = 0.0d; d6 <= 360.0d; d6 += 1.0d) {
            double dSanitizeDegrees = MathUtils.INSTANCE.sanitizeDegrees(d3 + (1.0d * d6));
            if (INSTANCE.isBetween(dSanitizeDegrees, d3, d4)) {
                List<Hct> hctsByHue2 = getHctsByHue();
                Intrinsics.checkNotNull(hctsByHue2);
                Hct hct3 = hctsByHue2.get((int) Math.rint(dSanitizeDegrees));
                Map<Hct, Double> tempsByHct3 = getTempsByHct();
                Intrinsics.checkNotNull(tempsByHct3);
                Double d7 = tempsByHct3.get(hct3);
                Intrinsics.checkNotNull(d7);
                double dAbs = Math.abs(relativeTemperature - ((d7.doubleValue() - dDoubleValue) / dDoubleValue2));
                if (dAbs < d5) {
                    hct2 = hct3;
                    d5 = dAbs;
                }
            }
        }
        this.precomputedComplement = hct2;
        Intrinsics.checkNotNull(hct2);
        return hct2;
    }

    public final List<Hct> getAnalogousColors() {
        return getAnalogousColors(5, 12);
    }

    public final List<Hct> getAnalogousColors(int count, int divisions) {
        int iRint = (int) Math.rint(this.input.getHue());
        List<Hct> hctsByHue = getHctsByHue();
        Intrinsics.checkNotNull(hctsByHue);
        Hct hct = hctsByHue.get(iRint);
        double relativeTemperature = getRelativeTemperature(hct);
        ArrayList arrayList = new ArrayList();
        arrayList.add(hct);
        double dAbs = 0.0d;
        double dAbs2 = 0.0d;
        int i = 0;
        while (i < 360) {
            int iSanitizeDegrees = MathUtils.INSTANCE.sanitizeDegrees(iRint + i);
            List<Hct> hctsByHue2 = getHctsByHue();
            Intrinsics.checkNotNull(hctsByHue2);
            double relativeTemperature2 = getRelativeTemperature(hctsByHue2.get(iSanitizeDegrees));
            dAbs2 += Math.abs(relativeTemperature2 - relativeTemperature);
            i++;
            relativeTemperature = relativeTemperature2;
        }
        double d = dAbs2 / ((double) divisions);
        double relativeTemperature3 = getRelativeTemperature(hct);
        int i2 = 1;
        while (arrayList.size() < divisions) {
            int iSanitizeDegrees2 = MathUtils.INSTANCE.sanitizeDegrees(iRint + i2);
            List<Hct> hctsByHue3 = getHctsByHue();
            Intrinsics.checkNotNull(hctsByHue3);
            Hct hct2 = hctsByHue3.get(iSanitizeDegrees2);
            double relativeTemperature4 = getRelativeTemperature(hct2);
            dAbs += Math.abs(relativeTemperature4 - relativeTemperature3);
            boolean z = dAbs >= ((double) arrayList.size()) * d;
            int i3 = 1;
            while (z && arrayList.size() < divisions) {
                arrayList.add(hct2);
                int i4 = i2;
                z = dAbs >= ((double) (arrayList.size() + i3)) * d;
                i3++;
                i2 = i4;
            }
            i2++;
            if (i2 > 360) {
                while (arrayList.size() < divisions) {
                    arrayList.add(hct2);
                }
                break;
            }
            relativeTemperature3 = relativeTemperature4;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.input);
        int iFloor = (int) Math.floor((((double) count) - 1.0d) / 2.0d);
        int i5 = iFloor + 1;
        for (int i6 = 1; i6 < i5; i6++) {
            int size = 0 - i6;
            while (size < 0) {
                size += arrayList.size();
            }
            if (size >= arrayList.size()) {
                size %= arrayList.size();
            }
            arrayList2.add(0, arrayList.get(size));
        }
        int i7 = count - iFloor;
        for (int i8 = 1; i8 < i7; i8++) {
            int size2 = i8;
            while (size2 < 0) {
                size2 += arrayList.size();
            }
            if (size2 >= arrayList.size()) {
                size2 %= arrayList.size();
            }
            arrayList2.add(arrayList.get(size2));
        }
        return arrayList2;
    }

    public final double getRelativeTemperature(Hct hct) {
        Intrinsics.checkNotNullParameter(hct, "hct");
        Map<Hct, Double> tempsByHct = getTempsByHct();
        Intrinsics.checkNotNull(tempsByHct);
        Double d = tempsByHct.get(getWarmest());
        Intrinsics.checkNotNull(d);
        double dDoubleValue = d.doubleValue();
        Map<Hct, Double> tempsByHct2 = getTempsByHct();
        Intrinsics.checkNotNull(tempsByHct2);
        Double d2 = tempsByHct2.get(getColdest());
        Intrinsics.checkNotNull(d2);
        double dDoubleValue2 = dDoubleValue - d2.doubleValue();
        Map<Hct, Double> tempsByHct3 = getTempsByHct();
        Intrinsics.checkNotNull(tempsByHct3);
        Double d3 = tempsByHct3.get(hct);
        Intrinsics.checkNotNull(d3);
        double dDoubleValue3 = d3.doubleValue();
        Map<Hct, Double> tempsByHct4 = getTempsByHct();
        Intrinsics.checkNotNull(tempsByHct4);
        Double d4 = tempsByHct4.get(getColdest());
        Intrinsics.checkNotNull(d4);
        double dDoubleValue4 = dDoubleValue3 - d4.doubleValue();
        if (dDoubleValue2 == 0.0d) {
            return 0.5d;
        }
        return dDoubleValue4 / dDoubleValue2;
    }

    private final Hct getColdest() {
        List<Hct> hctsByTemp = getHctsByTemp();
        Intrinsics.checkNotNull(hctsByTemp);
        return hctsByTemp.get(0);
    }

    private final List<Hct> getHctsByHue() {
        List<Hct> list = this.precomputedHctsByHue;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            arrayList.add(Hct.INSTANCE.from(d, this.input.getChroma(), this.input.getTone()));
        }
        List<Hct> listFlatten = CollectionsKt.flatten(CollectionsKt.listOf(arrayList));
        this.precomputedHctsByHue = listFlatten;
        return listFlatten;
    }

    private final List<Hct> getHctsByTemp() {
        ArrayList arrayList;
        List<Hct> list = this.precomputedHctsByTemp;
        if (list != null) {
            return list;
        }
        List<Hct> hctsByHue = getHctsByHue();
        if (hctsByHue == null || (arrayList = CollectionsKt.toMutableList((Collection) hctsByHue)) == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(this.input);
        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.materialkolor.temperature.TemperatureCache$special$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Map tempsByHct = this.this$0.getTempsByHct();
                Intrinsics.checkNotNull(tempsByHct);
                Comparable comparable = (Comparable) tempsByHct.get((Hct) t);
                Map tempsByHct2 = this.this$0.getTempsByHct();
                Intrinsics.checkNotNull(tempsByHct2);
                return ComparisonsKt.compareValues(comparable, (Comparable) tempsByHct2.get((Hct) t2));
            }
        });
        this.precomputedHctsByTemp = arrayList;
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<Hct, Double> getTempsByHct() {
        List<Hct> arrayList;
        Map<Hct, Double> map = this.precomputedTempsByHct;
        if (map != null) {
            return map;
        }
        List<Hct> hctsByHue = getHctsByHue();
        if (hctsByHue == null || (arrayList = CollectionsKt.toMutableList((Collection) hctsByHue)) == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(this.input);
        HashMap map2 = new HashMap();
        for (Hct hct : arrayList) {
            map2.put(hct, Double.valueOf(INSTANCE.rawTemperature(hct)));
        }
        this.precomputedTempsByHct = map2;
        return map2;
    }

    private final Hct getWarmest() {
        List<Hct> hctsByTemp = getHctsByTemp();
        Intrinsics.checkNotNull(hctsByTemp);
        List<Hct> hctsByTemp2 = getHctsByTemp();
        Intrinsics.checkNotNull(hctsByTemp2);
        return hctsByTemp.get(hctsByTemp2.size() - 1);
    }

    /* JADX INFO: compiled from: TemperatureCache.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¨\u0006\r"}, d2 = {"Lcom/materialkolor/temperature/TemperatureCache$Companion;", "", "<init>", "()V", "rawTemperature", "", "color", "Lcom/materialkolor/hct/Hct;", "isBetween", "", "angle", "a", "b", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isBetween(double angle, double a, double b) {
            if (a < b) {
                return a <= angle && angle <= b;
            }
            return a <= angle || angle <= b;
        }

        private Companion() {
        }

        public final double rawTemperature(Hct color) {
            Intrinsics.checkNotNullParameter(color, "color");
            double[] dArrLabFromArgb = ColorUtils.INSTANCE.labFromArgb(color.toInt());
            return ((Math.pow(Math.hypot(dArrLabFromArgb[1], dArrLabFromArgb[2]), 1.07d) * 0.02d) * Math.cos(MathUtils.INSTANCE.toRadians(MathUtils.INSTANCE.sanitizeDegrees(MathUtils.INSTANCE.sanitizeDegrees(MathUtils.INSTANCE.toDegrees(Math.atan2(dArrLabFromArgb[2], dArrLabFromArgb[1]))) - 50.0d)))) - 0.5d;
        }
    }
}
