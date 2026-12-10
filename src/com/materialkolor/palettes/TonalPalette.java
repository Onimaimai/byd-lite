package com.materialkolor.palettes;

import com.materialkolor.hct.Hct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: TonalPalette.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0003J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/materialkolor/palettes/TonalPalette;", "", "hue", "", "chroma", "keyColor", "Lcom/materialkolor/hct/Hct;", "<init>", "(DDLcom/materialkolor/hct/Hct;)V", "getHue", "()D", "getChroma", "getKeyColor", "()Lcom/materialkolor/hct/Hct;", "cache", "", "", "tone", "getHct", "equals", "", "other", "hashCode", "toString", "", "KeyColor", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TonalPalette {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Map<Integer, Integer> cache;
    private final double chroma;
    private final double hue;
    private final Hct keyColor;

    public /* synthetic */ TonalPalette(double d, double d2, Hct hct, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, hct);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TonalPalette)) {
            return false;
        }
        TonalPalette tonalPalette = (TonalPalette) other;
        return Double.compare(this.hue, tonalPalette.hue) == 0 && Double.compare(this.chroma, tonalPalette.chroma) == 0 && Intrinsics.areEqual(this.keyColor, tonalPalette.keyColor);
    }

    public int hashCode() {
        return (((Double.hashCode(this.hue) * 31) + Double.hashCode(this.chroma)) * 31) + this.keyColor.getArgb();
    }

    public String toString() {
        return "TonalPalette(hue=" + this.hue + ", chroma=" + this.chroma + ", keyColor=" + this.keyColor + ")";
    }

    private TonalPalette(double d, double d2, Hct hct) {
        this.hue = d;
        this.chroma = d2;
        this.keyColor = hct;
        this.cache = new HashMap();
    }

    public final double getHue() {
        return this.hue;
    }

    public final double getChroma() {
        return this.chroma;
    }

    public final Hct getKeyColor() {
        return this.keyColor;
    }

    public final int tone(int tone) {
        Integer numValueOf;
        Integer num = this.cache.get(Integer.valueOf(tone));
        if (num != null) {
            return num.intValue();
        }
        if (tone != 99 || !Hct.INSTANCE.isYellow(this.hue)) {
            numValueOf = Integer.valueOf(Hct.INSTANCE.from(this.hue, this.chroma, tone).toInt());
        } else {
            numValueOf = Integer.valueOf(INSTANCE.averageArgb(tone(98), tone(100)));
        }
        this.cache.put(Integer.valueOf(tone), numValueOf);
        return numValueOf.intValue();
    }

    public final Hct getHct(double tone) {
        return Hct.INSTANCE.from(this.hue, this.chroma, tone);
    }

    /* JADX INFO: compiled from: TonalPalette.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0003`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/materialkolor/palettes/TonalPalette$KeyColor;", "", "hue", "", "requestedChroma", "<init>", "(DD)V", "chromaCache", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "create", "Lcom/materialkolor/hct/Hct;", "maxChroma", "tone", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class KeyColor {
        private static final double MAX_CHROMA_VALUE = 200.0d;
        private final HashMap<Integer, Double> chromaCache = new HashMap<>();
        private final double hue;
        private final double requestedChroma;

        public KeyColor(double d, double d2) {
            this.hue = d;
            this.requestedChroma = d2;
        }

        public final Hct create() {
            int i = 100;
            int i2 = 0;
            while (i2 < i) {
                int i3 = (i2 + i) / 2;
                int i4 = i3 + 1;
                boolean z = maxChroma(i3) < maxChroma(i4);
                if (maxChroma(i3) >= this.requestedChroma - 0.01d) {
                    if (Math.abs(i2 - 50) < Math.abs(i - 50)) {
                        i = i3;
                    } else {
                        if (i2 == i3) {
                            return Hct.INSTANCE.from(this.hue, this.requestedChroma, i2);
                        }
                        i2 = i3;
                    }
                } else if (z) {
                    i2 = i4;
                } else {
                    i = i3;
                }
            }
            return Hct.INSTANCE.from(this.hue, this.requestedChroma, i2);
        }

        private final double maxChroma(int tone) {
            HashMap<Integer, Double> map = this.chromaCache;
            Integer numValueOf = Integer.valueOf(tone);
            Double dValueOf = map.get(numValueOf);
            if (dValueOf == null) {
                dValueOf = Double.valueOf(Hct.INSTANCE.from(this.hue, 200.0d, tone).getChroma());
                map.put(numValueOf, dValueOf);
            }
            return dValueOf.doubleValue();
        }
    }

    /* JADX INFO: compiled from: TonalPalette.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¨\u0006\u0012"}, d2 = {"Lcom/materialkolor/palettes/TonalPalette$Companion;", "", "<init>", "()V", "fromInt", "Lcom/materialkolor/palettes/TonalPalette;", "argb", "", "fromHct", "hct", "Lcom/materialkolor/hct/Hct;", "fromHueAndChroma", "hue", "", "chroma", "averageArgb", "argb1", "argb2", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TonalPalette fromInt(int argb) {
            return fromHct(Hct.INSTANCE.fromInt(argb));
        }

        public final TonalPalette fromHct(Hct hct) {
            Intrinsics.checkNotNullParameter(hct, "hct");
            return new TonalPalette(hct.getHue(), hct.getChroma(), hct, null);
        }

        public final TonalPalette fromHueAndChroma(double hue, double chroma) {
            return new TonalPalette(hue, chroma, new KeyColor(hue, chroma).create(), null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int averageArgb(int argb1, int argb2) {
            return ((MathKt.roundToInt((((argb1 >>> 16) & 255) + ((argb2 >>> 16) & 255)) / 2.0f) & 255) << 16) | (-16777216) | ((MathKt.roundToInt((((argb1 >>> 8) & 255) + ((argb2 >>> 8) & 255)) / 2.0f) & 255) << 8) | (MathKt.roundToInt(((argb1 & 255) + (argb2 & 255)) / 2.0f) & 255);
        }
    }
}
