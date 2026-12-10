package com.materialkolor.dynamiccolor;

import androidx.autofill.HintConstants;
import com.materialkolor.contrast.Contrast;
import com.materialkolor.hct.Hct;
import com.materialkolor.palettes.TonalPalette;
import com.materialkolor.scheme.DynamicScheme;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DynamicColor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 02\u00020\u0001:\u00010BÛ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0006J\u000e\u0010)\u001a\u00020$2\u0006\u0010(\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0006J\u0006\u0010*\u001a\u00020+J\u0013\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010.\u001a\u00020'H\u0016J\b\u0010/\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001bR!\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R!\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R!\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R!\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R!\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R*\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020$0#j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020$`%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/materialkolor/dynamiccolor/DynamicColor;", "", HintConstants.AUTOFILL_HINT_NAME, "", "palette", "Lkotlin/Function1;", "Lcom/materialkolor/scheme/DynamicScheme;", "Lcom/materialkolor/palettes/TonalPalette;", "tone", "", "isBackground", "", "chromaMultiplier", "background", "secondBackground", "contrastCurve", "Lcom/materialkolor/dynamiccolor/ContrastCurve;", "toneDeltaPair", "Lcom/materialkolor/dynamiccolor/ToneDeltaPair;", "opacity", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getName", "()Ljava/lang/String;", "getPalette", "()Lkotlin/jvm/functions/Function1;", "getTone", "()Z", "getChromaMultiplier", "getBackground", "getSecondBackground", "getContrastCurve", "getToneDeltaPair", "getOpacity", "hctCache", "Ljava/util/HashMap;", "Lcom/materialkolor/hct/Hct;", "Lkotlin/collections/HashMap;", "getArgb", "", "scheme", "getHct", "toBuilder", "Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;", "equals", "other", "hashCode", "toString", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DynamicColor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function1<DynamicScheme, DynamicColor> background;
    private final Function1<DynamicScheme, Double> chromaMultiplier;
    private final Function1<DynamicScheme, ContrastCurve> contrastCurve;
    private final HashMap<DynamicScheme, Hct> hctCache;
    private final boolean isBackground;
    private final String name;
    private final Function1<DynamicScheme, Double> opacity;
    private final Function1<DynamicScheme, TonalPalette> palette;
    private final Function1<DynamicScheme, DynamicColor> secondBackground;
    private final Function1<DynamicScheme, Double> tone;
    private final Function1<DynamicScheme, ToneDeltaPair> toneDeltaPair;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicColor)) {
            return false;
        }
        DynamicColor dynamicColor = (DynamicColor) other;
        return Intrinsics.areEqual(this.name, dynamicColor.name) && Intrinsics.areEqual(this.palette, dynamicColor.palette) && Intrinsics.areEqual(this.tone, dynamicColor.tone) && this.isBackground == dynamicColor.isBackground && Intrinsics.areEqual(this.chromaMultiplier, dynamicColor.chromaMultiplier) && Intrinsics.areEqual(this.background, dynamicColor.background) && Intrinsics.areEqual(this.secondBackground, dynamicColor.secondBackground) && Intrinsics.areEqual(this.contrastCurve, dynamicColor.contrastCurve) && Intrinsics.areEqual(this.toneDeltaPair, dynamicColor.toneDeltaPair) && Intrinsics.areEqual(this.opacity, dynamicColor.opacity);
    }

    public int hashCode() {
        int iHashCode = ((((((this.name.hashCode() * 31) + this.palette.hashCode()) * 31) + this.tone.hashCode()) * 31) + Boolean.hashCode(this.isBackground)) * 31;
        Function1<DynamicScheme, Double> function1 = this.chromaMultiplier;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<DynamicScheme, DynamicColor> function2 = this.background;
        int iHashCode3 = (iHashCode2 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1<DynamicScheme, DynamicColor> function3 = this.secondBackground;
        int iHashCode4 = (iHashCode3 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function1<DynamicScheme, ContrastCurve> function4 = this.contrastCurve;
        int iHashCode5 = (iHashCode4 + (function4 == null ? 0 : function4.hashCode())) * 31;
        Function1<DynamicScheme, ToneDeltaPair> function5 = this.toneDeltaPair;
        int iHashCode6 = (iHashCode5 + (function5 == null ? 0 : function5.hashCode())) * 31;
        Function1<DynamicScheme, Double> function6 = this.opacity;
        return iHashCode6 + (function6 != null ? function6.hashCode() : 0);
    }

    public String toString() {
        return "DynamicColor(name=" + this.name + ", palette=" + this.palette + ", tone=" + this.tone + ", isBackground=" + this.isBackground + ", chromaMultiplier=" + this.chromaMultiplier + ", background=" + this.background + ", secondBackground=" + this.secondBackground + ", contrastCurve=" + this.contrastCurve + ", toneDeltaPair=" + this.toneDeltaPair + ", opacity=" + this.opacity + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicColor(String name, Function1<? super DynamicScheme, TonalPalette> palette, Function1<? super DynamicScheme, Double> tone, boolean z, Function1<? super DynamicScheme, Double> function1, Function1<? super DynamicScheme, DynamicColor> function2, Function1<? super DynamicScheme, DynamicColor> function3, Function1<? super DynamicScheme, ContrastCurve> function4, Function1<? super DynamicScheme, ToneDeltaPair> function5, Function1<? super DynamicScheme, Double> function6) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(tone, "tone");
        this.name = name;
        this.palette = palette;
        this.tone = tone;
        this.isBackground = z;
        this.chromaMultiplier = function1;
        this.background = function2;
        this.secondBackground = function3;
        this.contrastCurve = function4;
        this.toneDeltaPair = function5;
        this.opacity = function6;
        this.hctCache = new HashMap<>();
    }

    public /* synthetic */ DynamicColor(String str, Function1 function1, Function1 function2, boolean z, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, Function1 function8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1, function2, z, (i & 16) != 0 ? null : function3, (i & 32) != 0 ? null : function4, (i & 64) != 0 ? null : function5, (i & 128) != 0 ? null : function6, (i & 256) != 0 ? null : function7, (i & 512) != 0 ? null : function8);
    }

    public final String getName() {
        return this.name;
    }

    public final Function1<DynamicScheme, TonalPalette> getPalette() {
        return this.palette;
    }

    public final Function1<DynamicScheme, Double> getTone() {
        return this.tone;
    }

    /* JADX INFO: renamed from: isBackground, reason: from getter */
    public final boolean getIsBackground() {
        return this.isBackground;
    }

    public final Function1<DynamicScheme, Double> getChromaMultiplier() {
        return this.chromaMultiplier;
    }

    public final Function1<DynamicScheme, DynamicColor> getBackground() {
        return this.background;
    }

    public final Function1<DynamicScheme, DynamicColor> getSecondBackground() {
        return this.secondBackground;
    }

    public final Function1<DynamicScheme, ContrastCurve> getContrastCurve() {
        return this.contrastCurve;
    }

    public final Function1<DynamicScheme, ToneDeltaPair> getToneDeltaPair() {
        return this.toneDeltaPair;
    }

    public final Function1<DynamicScheme, Double> getOpacity() {
        return this.opacity;
    }

    public final int getArgb(DynamicScheme scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        int i = getHct(scheme).toInt();
        Function1<DynamicScheme, Double> function1 = this.opacity;
        Double dInvoke = function1 != null ? function1.invoke(scheme) : null;
        if (this.opacity == null || dInvoke == null) {
            return i;
        }
        return (RangesKt.coerceIn((int) Math.rint(dInvoke.doubleValue() * 255.0d), 0, 255) << 24) | (16777215 & i);
    }

    public final Hct getHct(DynamicScheme scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Hct hct = this.hctCache.get(scheme);
        if (hct != null) {
            return hct;
        }
        Hct hct2 = ColorSpecs.INSTANCE.get(scheme.getSpecVersion()).getHct(scheme, this);
        if (this.hctCache.size() > 4) {
            this.hctCache.clear();
        }
        this.hctCache.put(scheme, hct2);
        return hct2;
    }

    public final double getTone(DynamicScheme scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        return ColorSpecs.INSTANCE.get(scheme.getSpecVersion()).getTone(scheme, this);
    }

    public final Companion.Builder toBuilder() {
        return new Companion.Builder().setName(this.name).setPalette(this.palette).setTone(this.tone).setIsBackground(this.isBackground).setChromaMultiplier(this.chromaMultiplier).setBackground(this.background).setSecondBackground(this.secondBackground).setContrastCurve(this.contrastCurve).setToneDeltaPair(this.toneDeltaPair).setOpacity(this.opacity);
    }

    /* JADX INFO: compiled from: DynamicColor.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\tJ>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ,\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\t2\u0018\b\u0002\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\t¨\u0006\u001c"}, d2 = {"Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;", "", "<init>", "()V", "fromPalette", "Lcom/materialkolor/dynamiccolor/DynamicColor;", HintConstants.AUTOFILL_HINT_NAME, "", "palette", "Lkotlin/Function1;", "Lcom/materialkolor/scheme/DynamicScheme;", "Lcom/materialkolor/palettes/TonalPalette;", "tone", "", "isBackground", "", "fromArgb", "argb", "", "foregroundTone", "bgTone", "ratio", "enableLightForeground", "tonePrefersLightForeground", "toneAllowsLightForeground", "getInitialToneFromBackground", "background", "Builder", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        static final TonalPalette fromArgb$lambda$0(TonalPalette tonalPalette, DynamicScheme it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return tonalPalette;
        }

        static final double getInitialToneFromBackground$lambda$0(DynamicScheme scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            return 50.0d;
        }

        private Companion() {
        }

        public final DynamicColor fromPalette(String name, Function1<? super DynamicScheme, TonalPalette> palette, Function1<? super DynamicScheme, Double> tone) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(palette, "palette");
            Intrinsics.checkNotNullParameter(tone, "tone");
            return new DynamicColor(name, palette, tone, false, null, null, null, null, null, null, 528, null);
        }

        public final DynamicColor fromPalette(String name, Function1<? super DynamicScheme, TonalPalette> palette, Function1<? super DynamicScheme, Double> tone, boolean isBackground) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(palette, "palette");
            Intrinsics.checkNotNullParameter(tone, "tone");
            return new DynamicColor(name, palette, tone, isBackground, null, null, null, null, null, null, 528, null);
        }

        public final DynamicColor fromArgb(String name, int argb) {
            Intrinsics.checkNotNullParameter(name, "name");
            final Hct hctFromInt = Hct.INSTANCE.fromInt(argb);
            final TonalPalette tonalPaletteFromInt = TonalPalette.INSTANCE.fromInt(argb);
            return fromPalette(name, new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DynamicColor.Companion.fromArgb$lambda$0(tonalPaletteFromInt, (DynamicScheme) obj);
                }
            }, new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Double.valueOf(DynamicColor.Companion.fromArgb$lambda$1(hctFromInt, (DynamicScheme) obj));
                }
            });
        }

        static final double fromArgb$lambda$1(Hct hct, DynamicScheme it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return hct.getTone();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x004c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x004d A[RETURN] */
        public final double foregroundTone(double bgTone, double ratio) {
            double dLighterUnsafe = Contrast.INSTANCE.lighterUnsafe(bgTone, ratio);
            double dDarkerUnsafe = Contrast.INSTANCE.darkerUnsafe(bgTone, ratio);
            double dRatioOfTones = Contrast.INSTANCE.ratioOfTones(dLighterUnsafe, bgTone);
            double dRatioOfTones2 = Contrast.INSTANCE.ratioOfTones(dDarkerUnsafe, bgTone);
            if (!tonePrefersLightForeground(bgTone)) {
                if (dRatioOfTones2 >= ratio || dRatioOfTones2 >= dRatioOfTones) {
                    return dDarkerUnsafe;
                }
                return dLighterUnsafe;
            }
            boolean z = Math.abs(dRatioOfTones - dRatioOfTones2) < 0.1d && dRatioOfTones < ratio && dRatioOfTones2 < ratio;
            if (dRatioOfTones >= ratio || dRatioOfTones >= dRatioOfTones2 || z) {
                return dLighterUnsafe;
            }
            return dDarkerUnsafe;
        }

        public final double enableLightForeground(double tone) {
            if (!tonePrefersLightForeground(tone) || toneAllowsLightForeground(tone)) {
                return tone;
            }
            return 49.0d;
        }

        public final boolean tonePrefersLightForeground(double tone) {
            return Math.rint(tone) < 60.0d;
        }

        public final boolean toneAllowsLightForeground(double tone) {
            return Math.rint(tone) <= 49.0d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Function1 getInitialToneFromBackground$default(Companion companion, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                function1 = null;
            }
            return companion.getInitialToneFromBackground(function1);
        }

        public final Function1<DynamicScheme, Double> getInitialToneFromBackground(final Function1<? super DynamicScheme, DynamicColor> background) {
            if (background == null) {
                return new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Double.valueOf(DynamicColor.Companion.getInitialToneFromBackground$lambda$0((DynamicScheme) obj));
                    }
                };
            }
            return new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Double.valueOf(DynamicColor.Companion.getInitialToneFromBackground$lambda$1(background, (DynamicScheme) obj));
                }
            };
        }

        static final double getInitialToneFromBackground$lambda$1(Function1 function1, DynamicScheme dynamicScheme) {
            DynamicColor dynamicColor;
            if (dynamicScheme == null || (dynamicColor = (DynamicColor) function1.invoke(dynamicScheme)) == null) {
                return 50.0d;
            }
            return dynamicColor.getTone(dynamicScheme);
        }

        /* JADX INFO: compiled from: DynamicColor.kt */
        @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u001a\u0010\u0018\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007J\u001a\u0010\u0019\u001a\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u001b\u001a\u00020\u00002\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0007J\u001e\u0010\u001c\u001a\u00020\u00002\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0007J\u001e\u0010\u001d\u001a\u00020\u00002\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0007J\u001e\u0010\u001e\u001a\u00020\u00002\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0007J\u001e\u0010\u001f\u001a\u00020\u00002\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0007J\u001e\u0010 \u001a\u00020\u00002\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0007J\u0016\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0010J\u0006\u0010%\u001a\u00020\u0010J\u001a\u0010&\u001a\u00020'2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u0010H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;", "", "<init>", "()V", HintConstants.AUTOFILL_HINT_NAME, "", "palette", "Lkotlin/Function1;", "Lcom/materialkolor/scheme/DynamicScheme;", "Lcom/materialkolor/palettes/TonalPalette;", "tone", "", "isBackground", "", "chromaMultiplier", "background", "Lcom/materialkolor/dynamiccolor/DynamicColor;", "secondBackground", "contrastCurve", "Lcom/materialkolor/dynamiccolor/ContrastCurve;", "toneDeltaPair", "Lcom/materialkolor/dynamiccolor/ToneDeltaPair;", "opacity", "setName", "setPalette", "setTone", "setIsBackground", "setChromaMultiplier", "setBackground", "setSecondBackground", "setContrastCurve", "setToneDeltaPair", "setOpacity", "extendSpecVersion", "specVersion", "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "extendedColor", "build", "validateExtendedColor", "", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Builder {
            private Function1<? super DynamicScheme, DynamicColor> background;
            private Function1<? super DynamicScheme, Double> chromaMultiplier;
            private Function1<? super DynamicScheme, ContrastCurve> contrastCurve;
            private boolean isBackground;
            private String name;
            private Function1<? super DynamicScheme, Double> opacity;
            private Function1<? super DynamicScheme, TonalPalette> palette;
            private Function1<? super DynamicScheme, DynamicColor> secondBackground;
            private Function1<? super DynamicScheme, Double> tone;
            private Function1<? super DynamicScheme, ToneDeltaPair> toneDeltaPair;

            public final Builder setName(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
                return this;
            }

            public final Builder setPalette(Function1<? super DynamicScheme, TonalPalette> palette) {
                Intrinsics.checkNotNullParameter(palette, "palette");
                this.palette = palette;
                return this;
            }

            public final Builder setTone(Function1<? super DynamicScheme, Double> tone) {
                Intrinsics.checkNotNullParameter(tone, "tone");
                this.tone = tone;
                return this;
            }

            public final Builder setIsBackground(boolean isBackground) {
                this.isBackground = isBackground;
                return this;
            }

            public final Builder setChromaMultiplier(Function1<? super DynamicScheme, Double> chromaMultiplier) {
                this.chromaMultiplier = chromaMultiplier;
                return this;
            }

            public final Builder setBackground(Function1<? super DynamicScheme, DynamicColor> background) {
                this.background = background;
                return this;
            }

            public final Builder setSecondBackground(Function1<? super DynamicScheme, DynamicColor> secondBackground) {
                this.secondBackground = secondBackground;
                return this;
            }

            public final Builder setContrastCurve(Function1<? super DynamicScheme, ContrastCurve> contrastCurve) {
                this.contrastCurve = contrastCurve;
                return this;
            }

            public final Builder setToneDeltaPair(Function1<? super DynamicScheme, ToneDeltaPair> toneDeltaPair) {
                this.toneDeltaPair = toneDeltaPair;
                return this;
            }

            public final Builder setOpacity(Function1<? super DynamicScheme, Double> opacity) {
                this.opacity = opacity;
                return this;
            }

            public final Builder extendSpecVersion(final ColorSpec.SpecVersion specVersion, final DynamicColor extendedColor) {
                Intrinsics.checkNotNullParameter(specVersion, "specVersion");
                Intrinsics.checkNotNullParameter(extendedColor, "extendedColor");
                validateExtendedColor(specVersion, extendedColor);
                Builder builder = new Builder();
                String str = this.name;
                Intrinsics.checkNotNull(str);
                return builder.setName(str).setIsBackground(this.isBackground).setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$Builder$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DynamicColor.Companion.Builder.extendSpecVersion$lambda$0(specVersion, extendedColor, this, (DynamicScheme) obj);
                    }
                }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$Builder$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Double.valueOf(DynamicColor.Companion.Builder.extendSpecVersion$lambda$1(specVersion, extendedColor, this, (DynamicScheme) obj));
                    }
                }).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$Builder$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DynamicColor.Companion.Builder.extendSpecVersion$lambda$2(specVersion, extendedColor, this, (DynamicScheme) obj);
                    }
                }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$Builder$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DynamicColor.Companion.Builder.extendSpecVersion$lambda$3(specVersion, extendedColor, this, (DynamicScheme) obj);
                    }
                }).setSecondBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$Builder$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DynamicColor.Companion.Builder.extendSpecVersion$lambda$4(specVersion, extendedColor, this, (DynamicScheme) obj);
                    }
                }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$Builder$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DynamicColor.Companion.Builder.extendSpecVersion$lambda$5(specVersion, extendedColor, this, (DynamicScheme) obj);
                    }
                }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$Builder$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DynamicColor.Companion.Builder.extendSpecVersion$lambda$6(specVersion, extendedColor, this, (DynamicScheme) obj);
                    }
                }).setOpacity(new Function1() { // from class: com.materialkolor.dynamiccolor.DynamicColor$Companion$Builder$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DynamicColor.Companion.Builder.extendSpecVersion$lambda$7(specVersion, extendedColor, this, (DynamicScheme) obj);
                    }
                });
            }

            static final TonalPalette extendSpecVersion$lambda$0(ColorSpec.SpecVersion specVersion, DynamicColor dynamicColor, Builder builder, DynamicScheme s) {
                Function1 palette;
                TonalPalette tonalPalette;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.getSpecVersion() == specVersion) {
                    palette = dynamicColor.getPalette();
                } else {
                    palette = builder.palette;
                }
                return (palette == null || (tonalPalette = (TonalPalette) palette.invoke(s)) == null) ? dynamicColor.getPalette().invoke(s) : tonalPalette;
            }

            static final double extendSpecVersion$lambda$1(ColorSpec.SpecVersion specVersion, DynamicColor dynamicColor, Builder builder, DynamicScheme s) {
                Function1 tone;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.getSpecVersion() == specVersion) {
                    tone = dynamicColor.getTone();
                } else {
                    tone = builder.tone;
                }
                if (tone == null) {
                    tone = dynamicColor.getTone();
                }
                return ((Number) tone.invoke(s)).doubleValue();
            }

            static final Double extendSpecVersion$lambda$2(ColorSpec.SpecVersion specVersion, DynamicColor dynamicColor, Builder builder, DynamicScheme s) {
                Function1 chromaMultiplier;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.getSpecVersion() == specVersion) {
                    chromaMultiplier = dynamicColor.getChromaMultiplier();
                } else {
                    chromaMultiplier = builder.chromaMultiplier;
                }
                return chromaMultiplier != null ? (Double) chromaMultiplier.invoke(s) : Double.valueOf(1.0d);
            }

            static final DynamicColor extendSpecVersion$lambda$3(ColorSpec.SpecVersion specVersion, DynamicColor dynamicColor, Builder builder, DynamicScheme s) {
                Function1 background;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.getSpecVersion() == specVersion) {
                    background = dynamicColor.getBackground();
                } else {
                    background = builder.background;
                }
                if (background != null) {
                    return (DynamicColor) background.invoke(s);
                }
                return null;
            }

            static final DynamicColor extendSpecVersion$lambda$4(ColorSpec.SpecVersion specVersion, DynamicColor dynamicColor, Builder builder, DynamicScheme s) {
                Function1 secondBackground;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.getSpecVersion() == specVersion) {
                    secondBackground = dynamicColor.getSecondBackground();
                } else {
                    secondBackground = builder.secondBackground;
                }
                if (secondBackground != null) {
                    return (DynamicColor) secondBackground.invoke(s);
                }
                return null;
            }

            static final ContrastCurve extendSpecVersion$lambda$5(ColorSpec.SpecVersion specVersion, DynamicColor dynamicColor, Builder builder, DynamicScheme s) {
                Function1 contrastCurve;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.getSpecVersion() == specVersion) {
                    contrastCurve = dynamicColor.getContrastCurve();
                } else {
                    contrastCurve = builder.contrastCurve;
                }
                if (contrastCurve != null) {
                    return (ContrastCurve) contrastCurve.invoke(s);
                }
                return null;
            }

            static final ToneDeltaPair extendSpecVersion$lambda$6(ColorSpec.SpecVersion specVersion, DynamicColor dynamicColor, Builder builder, DynamicScheme s) {
                Function1 toneDeltaPair;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.getSpecVersion() == specVersion) {
                    toneDeltaPair = dynamicColor.getToneDeltaPair();
                } else {
                    toneDeltaPair = builder.toneDeltaPair;
                }
                if (toneDeltaPair != null) {
                    return (ToneDeltaPair) toneDeltaPair.invoke(s);
                }
                return null;
            }

            static final Double extendSpecVersion$lambda$7(ColorSpec.SpecVersion specVersion, DynamicColor dynamicColor, Builder builder, DynamicScheme s) {
                Function1 opacity;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.getSpecVersion() == specVersion) {
                    opacity = dynamicColor.getOpacity();
                } else {
                    opacity = builder.opacity;
                }
                if (opacity != null) {
                    return (Double) opacity.invoke(s);
                }
                return null;
            }

            public final DynamicColor build() {
                Function1<? super DynamicScheme, DynamicColor> function1 = this.background;
                if (function1 == null && this.secondBackground != null) {
                    throw new IllegalArgumentException(("Color " + this.name + " has secondBackground defined, but background is not defined.").toString());
                }
                if (function1 == null && this.contrastCurve != null) {
                    throw new IllegalArgumentException(("Color " + this.name + " has contrastCurve defined, but background is not defined.").toString());
                }
                if (function1 != null && this.contrastCurve == null) {
                    throw new IllegalArgumentException(("Color " + this.name + " has background defined, but contrastCurve is not defined.").toString());
                }
                Function1 initialToneFromBackground = this.tone;
                if (initialToneFromBackground == null) {
                    initialToneFromBackground = DynamicColor.INSTANCE.getInitialToneFromBackground(this.background);
                }
                String str = this.name;
                Intrinsics.checkNotNull(str);
                Function1<? super DynamicScheme, TonalPalette> function2 = this.palette;
                Intrinsics.checkNotNull(function2);
                return new DynamicColor(str, function2, initialToneFromBackground, this.isBackground, this.chromaMultiplier, this.background, this.secondBackground, this.contrastCurve, this.toneDeltaPair, this.opacity);
            }

            private final void validateExtendedColor(ColorSpec.SpecVersion specVersion, DynamicColor extendedColor) {
                if (!Intrinsics.areEqual(this.name, extendedColor.getName())) {
                    throw new IllegalArgumentException(("Attempting to extend color " + this.name + " with color " + extendedColor.getName() + " of different name for spec version " + specVersion + ".").toString());
                }
                if (this.isBackground == extendedColor.getIsBackground()) {
                    return;
                }
                throw new IllegalArgumentException(("Attempting to extend color " + this.name + " as a " + (this.isBackground ? "background" : "foreground") + " with color " + extendedColor.getName() + " as a " + (extendedColor.getIsBackground() ? "background" : "foreground") + " for spec version " + specVersion + ".").toString());
            }
        }
    }
}
