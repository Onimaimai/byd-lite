package com.materialkolor.dynamiccolor;

import com.materialkolor.contrast.Contrast;
import com.materialkolor.dislike.DislikeAnalyzer;
import com.materialkolor.hct.Hct;
import com.materialkolor.palettes.TonalPalette;
import com.materialkolor.scheme.DynamicScheme;
import com.materialkolor.scheme.Variant;
import com.materialkolor.temperature.TemperatureCache;
import com.materialkolor.utils.MathUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ColorSpec2021.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 a2\u00020\u0001:\u0001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\n\u0010 \u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010!\u001a\u00020\u0005H\u0016J\b\u0010\"\u001a\u00020\u0005H\u0016J\b\u0010#\u001a\u00020\u0005H\u0016J\b\u0010$\u001a\u00020\u0005H\u0016J\b\u0010%\u001a\u00020\u0005H\u0016J\n\u0010&\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010'\u001a\u00020\u0005H\u0016J\b\u0010(\u001a\u00020\u0005H\u0016J\b\u0010)\u001a\u00020\u0005H\u0016J\b\u0010*\u001a\u00020\u0005H\u0016J\n\u0010+\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010,\u001a\u00020\u0005H\u0016J\b\u0010-\u001a\u00020\u0005H\u0016J\b\u0010.\u001a\u00020\u0005H\u0016J\b\u0010/\u001a\u00020\u0005H\u0016J\n\u00100\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u00101\u001a\u00020\u0005H\u0016J\b\u00102\u001a\u00020\u0005H\u0016J\b\u00103\u001a\u00020\u0005H\u0016J\b\u00104\u001a\u00020\u0005H\u0016J\b\u00105\u001a\u00020\u0005H\u0016J\b\u00106\u001a\u00020\u0005H\u0016J\b\u00107\u001a\u00020\u0005H\u0016J\b\u00108\u001a\u00020\u0005H\u0016J\b\u00109\u001a\u00020\u0005H\u0016J\b\u0010:\u001a\u00020\u0005H\u0016J\b\u0010;\u001a\u00020\u0005H\u0016J\b\u0010<\u001a\u00020\u0005H\u0016J\b\u0010=\u001a\u00020\u0005H\u0016J\b\u0010>\u001a\u00020\u0005H\u0016J\b\u0010?\u001a\u00020\u0005H\u0016J\b\u0010@\u001a\u00020\u0005H\u0016J\b\u0010A\u001a\u00020\u0005H\u0016J\b\u0010B\u001a\u00020\u0005H\u0016J\b\u0010C\u001a\u00020\u0005H\u0016J\b\u0010D\u001a\u00020\u0005H\u0016J\b\u0010E\u001a\u00020\u0005H\u0016J\b\u0010F\u001a\u00020\u0005H\u0016J\b\u0010G\u001a\u00020\u0005H\u0016J\u0010\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020JH\u0002J\u0018\u0010N\u001a\u00020O2\u0006\u0010M\u001a\u00020J2\u0006\u0010P\u001a\u00020\u0005H\u0016J\u0018\u0010Q\u001a\u00020R2\u0006\u0010M\u001a\u00020J2\u0006\u0010P\u001a\u00020\u0005H\u0016J0\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020O2\u0006\u0010X\u001a\u00020L2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020RH\u0016J0\u0010\\\u001a\u00020T2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020O2\u0006\u0010X\u001a\u00020L2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020RH\u0016J0\u0010]\u001a\u00020T2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020O2\u0006\u0010X\u001a\u00020L2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020RH\u0016J0\u0010^\u001a\u00020T2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020O2\u0006\u0010X\u001a\u00020L2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020RH\u0016J0\u0010_\u001a\u00020T2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020O2\u0006\u0010X\u001a\u00020L2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020RH\u0016J2\u0010`\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020O2\u0006\u0010X\u001a\u00020L2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020RH\u0016¨\u0006b"}, d2 = {"Lcom/materialkolor/dynamiccolor/ColorSpec2021;", "Lcom/materialkolor/dynamiccolor/ColorSpec;", "<init>", "()V", "primaryPaletteKeyColor", "Lcom/materialkolor/dynamiccolor/DynamicColor;", "secondaryPaletteKeyColor", "tertiaryPaletteKeyColor", "neutralPaletteKeyColor", "neutralVariantPaletteKeyColor", "errorPaletteKeyColor", "background", "onBackground", "surface", "surfaceDim", "surfaceBright", "surfaceContainerLowest", "surfaceContainerLow", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "onSurface", "surfaceVariant", "onSurfaceVariant", "inverseSurface", "inverseOnSurface", "outline", "outlineVariant", "shadow", "scrim", "surfaceTint", "primary", "primaryDim", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "secondaryDim", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "tertiaryDim", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "error", "errorDim", "onError", "errorContainer", "onErrorContainer", "primaryFixed", "primaryFixedDim", "onPrimaryFixed", "onPrimaryFixedVariant", "secondaryFixed", "secondaryFixedDim", "onSecondaryFixed", "onSecondaryFixedVariant", "tertiaryFixed", "tertiaryFixedDim", "onTertiaryFixed", "onTertiaryFixedVariant", "controlActivated", "controlNormal", "controlHighlight", "textPrimaryInverse", "textSecondaryAndTertiaryInverse", "textPrimaryInverseDisableOnly", "textSecondaryAndTertiaryInverseDisabled", "textHintInverse", "highestSurface", "s", "Lcom/materialkolor/scheme/DynamicScheme;", "isFidelity", "", "scheme", "getHct", "Lcom/materialkolor/hct/Hct;", "color", "getTone", "", "getPrimaryPalette", "Lcom/materialkolor/palettes/TonalPalette;", "variant", "Lcom/materialkolor/scheme/Variant;", "sourceColorHct", "isDark", "platform", "Lcom/materialkolor/scheme/DynamicScheme$Platform;", "contrastLevel", "getSecondaryPalette", "getTertiaryPalette", "getNeutralPalette", "getNeutralVariantPalette", "getErrorPalette", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ColorSpec2021 implements ColorSpec {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Variant.values().length];
            try {
                iArr[Variant.CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variant.FIDELITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variant.FRUIT_SALAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Variant.MONOCHROME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Variant.NEUTRAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Variant.RAINBOW.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Variant.TONAL_SPOT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Variant.EXPRESSIVE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Variant.VIBRANT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final double onSecondaryFixed$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return 10.0d;
    }

    static final double scrim$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return 0.0d;
    }

    static final double shadow$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return 0.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor errorDim() {
        return null;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primaryDim() {
        return null;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondaryDim() {
        return null;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiaryDim() {
        return null;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primaryPaletteKeyColor() {
        return new DynamicColor.Companion.Builder().setName("primary_palette_key_color").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda169
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primaryPaletteKeyColor$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda170
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.primaryPaletteKeyColor$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette primaryPaletteKeyColor$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double primaryPaletteKeyColor$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette().getKeyColor().getTone();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondaryPaletteKeyColor() {
        return new DynamicColor.Companion.Builder().setName("secondary_palette_key_color").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda119
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondaryPaletteKeyColor$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda120
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.secondaryPaletteKeyColor$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette secondaryPaletteKeyColor$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double secondaryPaletteKeyColor$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette().getKeyColor().getTone();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiaryPaletteKeyColor() {
        return new DynamicColor.Companion.Builder().setName("tertiary_palette_key_color").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda90
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiaryPaletteKeyColor$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda91
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.tertiaryPaletteKeyColor$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette tertiaryPaletteKeyColor$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double tertiaryPaletteKeyColor$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette().getKeyColor().getTone();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor neutralPaletteKeyColor() {
        return new DynamicColor.Companion.Builder().setName("neutral_palette_key_color").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda151
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.neutralPaletteKeyColor$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda152
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.neutralPaletteKeyColor$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette neutralPaletteKeyColor$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double neutralPaletteKeyColor$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette().getKeyColor().getTone();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor neutralVariantPaletteKeyColor() {
        return new DynamicColor.Companion.Builder().setName("neutral_variant_palette_key_color").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda103
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.neutralVariantPaletteKeyColor$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda104
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.neutralVariantPaletteKeyColor$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette neutralVariantPaletteKeyColor$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralVariantPalette();
    }

    static final double neutralVariantPaletteKeyColor$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralVariantPalette().getKeyColor().getTone();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor errorPaletteKeyColor() {
        return new DynamicColor.Companion.Builder().setName("error_palette_key_color").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.errorPaletteKeyColor$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda58
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.errorPaletteKeyColor$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette errorPaletteKeyColor$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette();
    }

    static final double errorPaletteKeyColor$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette().getKeyColor().getTone();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor background() {
        return new DynamicColor.Companion.Builder().setName("background").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda142
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.background$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda144
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.background$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette background$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double background$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 6.0d : 98.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onBackground() {
        return new DynamicColor.Companion.Builder().setName("on_background").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda147
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onBackground$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda148
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onBackground$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda149
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onBackground$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda150
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onBackground$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onBackground$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double onBackground$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 90.0d : 10.0d;
    }

    static final DynamicColor onBackground$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.background();
    }

    static final ContrastCurve onBackground$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 3.0d, 4.5d, 7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surface() {
        return new DynamicColor.Companion.Builder().setName("surface").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda48
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.surface$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.surface$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette surface$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surface$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 6.0d : 98.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceDim() {
        return new DynamicColor.Companion.Builder().setName("surface_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda109
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.surfaceDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda111
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.surfaceDim$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette surfaceDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceDim$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            return 6.0d;
        }
        return new ContrastCurve(87.0d, 87.0d, 80.0d, 75.0d).get(s.getContrastLevel());
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceBright() {
        return new DynamicColor.Companion.Builder().setName("surface_bright").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda73
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.surfaceBright$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda74
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.surfaceBright$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette surfaceBright$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceBright$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            return new ContrastCurve(24.0d, 24.0d, 29.0d, 34.0d).get(s.getContrastLevel());
        }
        return 98.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceContainerLowest() {
        return new DynamicColor.Companion.Builder().setName("surface_container_lowest").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda88
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.surfaceContainerLowest$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda99
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.surfaceContainerLowest$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette surfaceContainerLowest$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceContainerLowest$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            return new ContrastCurve(4.0d, 4.0d, 2.0d, 0.0d).get(s.getContrastLevel());
        }
        return 100.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceContainerLow() {
        return new DynamicColor.Companion.Builder().setName("surface_container_low").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda46
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.surfaceContainerLow$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda47
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.surfaceContainerLow$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette surfaceContainerLow$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceContainerLow$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            return new ContrastCurve(10.0d, 10.0d, 11.0d, 12.0d).get(s.getContrastLevel());
        }
        return new ContrastCurve(96.0d, 96.0d, 96.0d, 95.0d).get(s.getContrastLevel());
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceContainer() {
        return new DynamicColor.Companion.Builder().setName("surface_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda175
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.surfaceContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda177
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.surfaceContainer$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette surfaceContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceContainer$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            return new ContrastCurve(12.0d, 12.0d, 16.0d, 20.0d).get(s.getContrastLevel());
        }
        return new ContrastCurve(94.0d, 94.0d, 92.0d, 90.0d).get(s.getContrastLevel());
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceContainerHigh() {
        return new DynamicColor.Companion.Builder().setName("surface_container_high").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda158
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.surfaceContainerHigh$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda159
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.surfaceContainerHigh$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette surfaceContainerHigh$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceContainerHigh$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            return new ContrastCurve(17.0d, 17.0d, 21.0d, 25.0d).get(s.getContrastLevel());
        }
        return new ContrastCurve(92.0d, 92.0d, 88.0d, 85.0d).get(s.getContrastLevel());
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceContainerHighest() {
        return new DynamicColor.Companion.Builder().setName("surface_container_highest").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.surfaceContainerHighest$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.surfaceContainerHighest$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette surfaceContainerHighest$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceContainerHighest$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            return new ContrastCurve(22.0d, 22.0d, 26.0d, 30.0d).get(s.getContrastLevel());
        }
        return new ContrastCurve(90.0d, 90.0d, 84.0d, 80.0d).get(s.getContrastLevel());
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSurface() {
        return new DynamicColor.Companion.Builder().setName("on_surface").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSurface$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onSurface$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new C03473(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSurface$lambda$2((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onSurface$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$onSurface$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03473 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03473(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final double onSurface$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 90.0d : 10.0d;
    }

    static final ContrastCurve onSurface$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceVariant() {
        return new DynamicColor.Companion.Builder().setName("surface_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda145
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.surfaceVariant$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda146
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.surfaceVariant$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette surfaceVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralVariantPalette();
    }

    static final double surfaceVariant$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 30.0d : 90.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSurfaceVariant() {
        return new DynamicColor.Companion.Builder().setName("on_surface_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda92
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSurfaceVariant$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda93
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onSurfaceVariant$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new C03483(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda94
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSurfaceVariant$lambda$2((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onSurfaceVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralVariantPalette();
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$onSurfaceVariant$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03483 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03483(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final double onSurfaceVariant$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 80.0d : 30.0d;
    }

    static final ContrastCurve onSurfaceVariant$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor inverseSurface() {
        return new DynamicColor.Companion.Builder().setName("inverse_surface").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda121
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.inverseSurface$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda132
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.inverseSurface$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette inverseSurface$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double inverseSurface$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 90.0d : 20.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor inverseOnSurface() {
        return new DynamicColor.Companion.Builder().setName("inverse_on_surface").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda160
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.inverseOnSurface$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda161
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.inverseOnSurface$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda162
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.inverseOnSurface$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda163
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.inverseOnSurface$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette inverseOnSurface$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double inverseOnSurface$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 20.0d : 95.0d;
    }

    static final DynamicColor inverseOnSurface$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.inverseSurface();
    }

    static final ContrastCurve inverseOnSurface$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor outline() {
        return new DynamicColor.Companion.Builder().setName("outline").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda178
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.outline$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda179
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.outline$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new C03493(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda180
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.outline$lambda$2((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette outline$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralVariantPalette();
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$outline$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03493 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03493(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final double outline$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 60.0d : 50.0d;
    }

    static final ContrastCurve outline$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.5d, 3.0d, 4.5d, 7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor outlineVariant() {
        return new DynamicColor.Companion.Builder().setName("outline_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda55
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.outlineVariant$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda66
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.outlineVariant$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new C03503(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda77
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.outlineVariant$lambda$2((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette outlineVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralVariantPalette();
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$outlineVariant$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03503 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03503(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final double outlineVariant$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 30.0d : 80.0d;
    }

    static final ContrastCurve outlineVariant$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor shadow() {
        return new DynamicColor.Companion.Builder().setName("shadow").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda143
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.shadow$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda154
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.shadow$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette shadow$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor scrim() {
        return new DynamicColor.Companion.Builder().setName("scrim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.scrim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda110
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.scrim$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette scrim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceTint() {
        return new DynamicColor.Companion.Builder().setName("surface_tint").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.surfaceTint$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.surfaceTint$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette surfaceTint$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double surfaceTint$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 80.0d : 40.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primary() {
        return new DynamicColor.Companion.Builder().setName("primary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda42
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.primary$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03513(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primary$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda45
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primary$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette primary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double primary$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 100.0d : 0.0d;
        }
        return s.getIsDark() ? 80.0d : 40.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$primary$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03513 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03513(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve primary$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
    }

    static final ToneDeltaPair primary$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.primaryContainer(), colorSpec2021.primary(), 10.0d, TonePolarity.NEARER, false, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onPrimary() {
        return new DynamicColor.Companion.Builder().setName("on_primary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda171
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda172
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onPrimary$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda173
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimary$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda174
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimary$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onPrimary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double onPrimary$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 10.0d : 90.0d;
        }
        return s.getIsDark() ? 20.0d : 100.0d;
    }

    static final DynamicColor onPrimary$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.primary();
    }

    static final ContrastCurve onPrimary$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primaryContainer() {
        return new DynamicColor.Companion.Builder().setName("primary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda165
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda176
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.primaryContainer$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03523(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda187
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primaryContainer$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda198
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primaryContainer$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette primaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double primaryContainer$lambda$1(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (colorSpec2021.isFidelity(s)) {
            return s.getSourceColorHct().getTone();
        }
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 85.0d : 25.0d;
        }
        return s.getIsDark() ? 30.0d : 90.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$primaryContainer$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03523 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03523(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve primaryContainer$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    static final ToneDeltaPair primaryContainer$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.primaryContainer(), colorSpec2021.primary(), 10.0d, TonePolarity.NEARER, false, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onPrimaryContainer() {
        return new DynamicColor.Companion.Builder().setName("on_primary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda153
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda155
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onPrimaryContainer$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda156
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryContainer$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda157
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryContainer$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onPrimaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double onPrimaryContainer$lambda$1(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (colorSpec2021.isFidelity(s)) {
            return DynamicColor.INSTANCE.foregroundTone(colorSpec2021.primaryContainer().getTone().invoke(s).doubleValue(), 4.5d);
        }
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 0.0d : 100.0d;
        }
        return s.getIsDark() ? 90.0d : 30.0d;
    }

    static final DynamicColor onPrimaryContainer$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.primaryContainer();
    }

    static final ContrastCurve onPrimaryContainer$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor inversePrimary() {
        return new DynamicColor.Companion.Builder().setName("inverse_primary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda196
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.inversePrimary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda197
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.inversePrimary$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.inversePrimary$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.inversePrimary$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette inversePrimary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double inversePrimary$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 40.0d : 80.0d;
    }

    static final DynamicColor inversePrimary$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.inverseSurface();
    }

    static final ContrastCurve inversePrimary$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondary() {
        return new DynamicColor.Companion.Builder().setName("secondary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.secondary$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03553(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondary$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondary$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette secondary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double secondary$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 80.0d : 40.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$secondary$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03553 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03553(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve secondary$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
    }

    static final ToneDeltaPair secondary$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.secondaryContainer(), colorSpec2021.secondary(), 10.0d, TonePolarity.NEARER, false, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSecondary() {
        return new DynamicColor.Companion.Builder().setName("on_secondary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onSecondary$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondary$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondary$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onSecondary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double onSecondary$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 10.0d : 100.0d;
        }
        return s.getIsDark() ? 20.0d : 100.0d;
    }

    static final DynamicColor onSecondary$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.secondary();
    }

    static final ContrastCurve onSecondary$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondaryContainer() {
        return new DynamicColor.Companion.Builder().setName("secondary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.secondaryContainer$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03563(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondaryContainer$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondaryContainer$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette secondaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double secondaryContainer$lambda$1(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        double d = s.getIsDark() ? 30.0d : 90.0d;
        Companion companion = INSTANCE;
        if (companion.isMonochrome(s)) {
            return s.getIsDark() ? 30.0d : 85.0d;
        }
        return !colorSpec2021.isFidelity(s) ? d : companion.findDesiredChromaByTone(s.getSecondaryPalette().getHue(), s.getSecondaryPalette().getChroma(), d, !s.getIsDark());
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$secondaryContainer$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03563 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03563(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve secondaryContainer$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    static final ToneDeltaPair secondaryContainer$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.secondaryContainer(), colorSpec2021.secondary(), 10.0d, TonePolarity.NEARER, false, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSecondaryContainer() {
        return new DynamicColor.Companion.Builder().setName("on_secondary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda190
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda191
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onSecondaryContainer$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda192
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryContainer$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda193
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryContainer$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onSecondaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double onSecondaryContainer$lambda$1(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 90.0d : 10.0d;
        }
        if (colorSpec2021.isFidelity(s)) {
            return DynamicColor.INSTANCE.foregroundTone(colorSpec2021.secondaryContainer().getTone().invoke(s).doubleValue(), 4.5d);
        }
        return s.getIsDark() ? 90.0d : 30.0d;
    }

    static final DynamicColor onSecondaryContainer$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.secondaryContainer();
    }

    static final ContrastCurve onSecondaryContainer$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiary() {
        return new DynamicColor.Companion.Builder().setName("tertiary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda131
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda133
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.tertiary$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03593(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda134
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiary$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda135
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiary$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette tertiary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double tertiary$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 90.0d : 25.0d;
        }
        return s.getIsDark() ? 80.0d : 40.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$tertiary$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03593 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03593(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve tertiary$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
    }

    static final ToneDeltaPair tertiary$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.tertiaryContainer(), colorSpec2021.tertiary(), 10.0d, TonePolarity.NEARER, false, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onTertiary() {
        return new DynamicColor.Companion.Builder().setName("on_tertiary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda81
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda82
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onTertiary$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiary$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda84
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiary$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onTertiary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double onTertiary$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 10.0d : 90.0d;
        }
        return s.getIsDark() ? 20.0d : 100.0d;
    }

    static final DynamicColor onTertiary$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.tertiary();
    }

    static final ContrastCurve onTertiary$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiaryContainer() {
        return new DynamicColor.Companion.Builder().setName("tertiary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda105
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda106
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.tertiaryContainer$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03603(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda107
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiaryContainer$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda108
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiaryContainer$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette tertiaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double tertiaryContainer$lambda$1(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 60.0d : 49.0d;
        }
        if (colorSpec2021.isFidelity(s)) {
            return DislikeAnalyzer.INSTANCE.fixIfDisliked(s.getTertiaryPalette().getHct(s.getSourceColorHct().getTone())).getTone();
        }
        return s.getIsDark() ? 30.0d : 90.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$tertiaryContainer$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03603 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03603(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve tertiaryContainer$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    static final ToneDeltaPair tertiaryContainer$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.tertiaryContainer(), colorSpec2021.tertiary(), 10.0d, TonePolarity.NEARER, false, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onTertiaryContainer() {
        return new DynamicColor.Companion.Builder().setName("on_tertiary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda64
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda65
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onTertiaryContainer$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda67
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryContainer$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda68
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryContainer$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onTertiaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double onTertiaryContainer$lambda$1(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 0.0d : 100.0d;
        }
        if (colorSpec2021.isFidelity(s)) {
            return DynamicColor.INSTANCE.foregroundTone(colorSpec2021.tertiaryContainer().getTone().invoke(s).doubleValue(), 4.5d);
        }
        return s.getIsDark() ? 90.0d : 30.0d;
    }

    static final DynamicColor onTertiaryContainer$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.tertiaryContainer();
    }

    static final ContrastCurve onTertiaryContainer$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor error() {
        return new DynamicColor.Companion.Builder().setName("error").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda112
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.error$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda113
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.error$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new AnonymousClass3(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda114
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.error$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda115
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.error$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette error$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette();
    }

    static final double error$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 80.0d : 40.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$error$3, reason: invalid class name */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        AnonymousClass3(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve error$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
    }

    static final ToneDeltaPair error$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.errorContainer(), colorSpec2021.error(), 10.0d, TonePolarity.NEARER, false, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onError() {
        return new DynamicColor.Companion.Builder().setName("on_error").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda127
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onError$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda128
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onError$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda129
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onError$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda130
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onError$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onError$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette();
    }

    static final double onError$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 20.0d : 100.0d;
    }

    static final DynamicColor onError$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.error();
    }

    static final ContrastCurve onError$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor errorContainer() {
        return new DynamicColor.Companion.Builder().setName("error_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda138
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.errorContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda139
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.errorContainer$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03463(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda140
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.errorContainer$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda141
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.errorContainer$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette errorContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette();
    }

    static final double errorContainer$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 30.0d : 90.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$errorContainer$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03463 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03463(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve errorContainer$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    static final ToneDeltaPair errorContainer$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.errorContainer(), colorSpec2021.error(), 10.0d, TonePolarity.NEARER, false, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onErrorContainer() {
        return new DynamicColor.Companion.Builder().setName("on_error_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda69
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onErrorContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda70
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onErrorContainer$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda71
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onErrorContainer$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onErrorContainer$lambda$3((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onErrorContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette();
    }

    static final double onErrorContainer$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (INSTANCE.isMonochrome(s)) {
            return s.getIsDark() ? 90.0d : 10.0d;
        }
        return s.getIsDark() ? 90.0d : 30.0d;
    }

    static final DynamicColor onErrorContainer$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.errorContainer();
    }

    static final ContrastCurve onErrorContainer$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primaryFixed() {
        return new DynamicColor.Companion.Builder().setName("primary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda50
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda51
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.primaryFixed$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03533(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda52
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primaryFixed$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda53
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primaryFixed$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette primaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double primaryFixed$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 40.0d : 90.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$primaryFixed$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03533 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03533(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve primaryFixed$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    static final ToneDeltaPair primaryFixed$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.primaryFixed(), colorSpec2021.primaryFixedDim(), 10.0d, TonePolarity.LIGHTER, true, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primaryFixedDim() {
        return new DynamicColor.Companion.Builder().setName("primary_fixed_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda181
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primaryFixedDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda182
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.primaryFixedDim$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03543(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda183
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primaryFixedDim$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda184
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.primaryFixedDim$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette primaryFixedDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double primaryFixedDim$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 30.0d : 80.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$primaryFixedDim$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03543 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03543(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve primaryFixedDim$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    static final ToneDeltaPair primaryFixedDim$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.primaryFixed(), colorSpec2021.primaryFixedDim(), 10.0d, TonePolarity.LIGHTER, true, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onPrimaryFixed() {
        return new DynamicColor.Companion.Builder().setName("on_primary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda98
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onPrimaryFixed$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda100
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryFixed$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setSecondBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda101
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryFixed$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda102
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryFixed$lambda$4((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onPrimaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double onPrimaryFixed$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 100.0d : 10.0d;
    }

    static final DynamicColor onPrimaryFixed$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.primaryFixedDim();
    }

    static final DynamicColor onPrimaryFixed$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.primaryFixed();
    }

    static final ContrastCurve onPrimaryFixed$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onPrimaryFixedVariant() {
        return new DynamicColor.Companion.Builder().setName("on_primary_fixed_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryFixedVariant$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onPrimaryFixedVariant$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryFixedVariant$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setSecondBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryFixedVariant$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onPrimaryFixedVariant$lambda$4((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onPrimaryFixedVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double onPrimaryFixedVariant$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 90.0d : 30.0d;
    }

    static final DynamicColor onPrimaryFixedVariant$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.primaryFixedDim();
    }

    static final DynamicColor onPrimaryFixedVariant$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.primaryFixed();
    }

    static final ContrastCurve onPrimaryFixedVariant$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondaryFixed() {
        return new DynamicColor.Companion.Builder().setName("secondary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda164
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda166
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.secondaryFixed$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03573(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda167
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondaryFixed$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda168
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondaryFixed$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette secondaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double secondaryFixed$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 80.0d : 90.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$secondaryFixed$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03573 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03573(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve secondaryFixed$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    static final ToneDeltaPair secondaryFixed$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.secondaryFixed(), colorSpec2021.secondaryFixedDim(), 10.0d, TonePolarity.LIGHTER, true, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondaryFixedDim() {
        return new DynamicColor.Companion.Builder().setName("secondary_fixed_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda185
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondaryFixedDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda186
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.secondaryFixedDim$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03583(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda188
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondaryFixedDim$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda189
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.secondaryFixedDim$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette secondaryFixedDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double secondaryFixedDim$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 70.0d : 80.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$secondaryFixedDim$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03583 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03583(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve secondaryFixedDim$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    static final ToneDeltaPair secondaryFixedDim$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.secondaryFixed(), colorSpec2021.secondaryFixedDim(), 10.0d, TonePolarity.LIGHTER, true, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSecondaryFixed() {
        return new DynamicColor.Companion.Builder().setName("on_secondary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda122
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda123
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onSecondaryFixed$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda124
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryFixed$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setSecondBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda125
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryFixed$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda126
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryFixed$lambda$4((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onSecondaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final DynamicColor onSecondaryFixed$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.secondaryFixedDim();
    }

    static final DynamicColor onSecondaryFixed$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.secondaryFixed();
    }

    static final ContrastCurve onSecondaryFixed$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSecondaryFixedVariant() {
        return new DynamicColor.Companion.Builder().setName("on_secondary_fixed_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryFixedVariant$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onSecondaryFixedVariant$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryFixedVariant$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setSecondBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryFixedVariant$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onSecondaryFixedVariant$lambda$4((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onSecondaryFixedVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double onSecondaryFixedVariant$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 25.0d : 30.0d;
    }

    static final DynamicColor onSecondaryFixedVariant$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.secondaryFixedDim();
    }

    static final DynamicColor onSecondaryFixedVariant$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.secondaryFixed();
    }

    static final ContrastCurve onSecondaryFixedVariant$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiaryFixed() {
        return new DynamicColor.Companion.Builder().setName("tertiary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda36
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.tertiaryFixed$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03613(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiaryFixed$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiaryFixed$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette tertiaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double tertiaryFixed$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 40.0d : 90.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$tertiaryFixed$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03613 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03613(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve tertiaryFixed$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    static final ToneDeltaPair tertiaryFixed$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.tertiaryFixed(), colorSpec2021.tertiaryFixedDim(), 10.0d, TonePolarity.LIGHTER, true, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiaryFixedDim() {
        return new DynamicColor.Companion.Builder().setName("tertiary_fixed_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiaryFixedDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.tertiaryFixedDim$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new C03623(this)).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiaryFixedDim$lambda$2((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.tertiaryFixedDim$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette tertiaryFixedDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double tertiaryFixedDim$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 30.0d : 80.0d;
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.ColorSpec2021$tertiaryFixedDim$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C03623 extends FunctionReferenceImpl implements Function1<DynamicScheme, DynamicColor> {
        C03623(Object obj) {
            super(1, obj, ColorSpec2021.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final DynamicColor invoke(DynamicScheme p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ColorSpec2021) this.receiver).highestSurface(p0);
        }
    }

    static final ContrastCurve tertiaryFixedDim$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
    }

    static final ToneDeltaPair tertiaryFixedDim$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ToneDeltaPair(colorSpec2021.tertiaryFixed(), colorSpec2021.tertiaryFixedDim(), 10.0d, TonePolarity.LIGHTER, true, null, 32, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onTertiaryFixed() {
        return new DynamicColor.Companion.Builder().setName("on_tertiary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda75
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda76
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onTertiaryFixed$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda78
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryFixed$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setSecondBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda79
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryFixed$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda80
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryFixed$lambda$4((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onTertiaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double onTertiaryFixed$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 100.0d : 10.0d;
    }

    static final DynamicColor onTertiaryFixed$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.tertiaryFixedDim();
    }

    static final DynamicColor onTertiaryFixed$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.tertiaryFixed();
    }

    static final ContrastCurve onTertiaryFixed$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onTertiaryFixedVariant() {
        return new DynamicColor.Companion.Builder().setName("on_tertiary_fixed_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda59
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryFixedVariant$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda60
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.onTertiaryFixedVariant$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda61
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryFixedVariant$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setSecondBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryFixedVariant$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda63
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.onTertiaryFixedVariant$lambda$4((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette onTertiaryFixedVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double onTertiaryFixedVariant$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.isMonochrome(s) ? 90.0d : 30.0d;
    }

    static final DynamicColor onTertiaryFixedVariant$lambda$2(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.tertiaryFixedDim();
    }

    static final DynamicColor onTertiaryFixedVariant$lambda$3(ColorSpec2021 colorSpec2021, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2021.tertiaryFixed();
    }

    static final ContrastCurve onTertiaryFixedVariant$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor controlActivated() {
        return new DynamicColor.Companion.Builder().setName("control_activated").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda136
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.controlActivated$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda137
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.controlActivated$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build();
    }

    static final TonalPalette controlActivated$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double controlActivated$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 30.0d : 90.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor controlNormal() {
        return new DynamicColor.Companion.Builder().setName("control_normal").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda194
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.controlNormal$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda195
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.controlNormal$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette controlNormal$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralVariantPalette();
    }

    static final double controlNormal$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 80.0d : 30.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor controlHighlight() {
        return new DynamicColor.Companion.Builder().setName("control_highlight").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda116
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.controlHighlight$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda117
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.controlHighlight$lambda$1((DynamicScheme) obj));
            }
        }).setOpacity(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda118
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.controlHighlight$lambda$2((DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette controlHighlight$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double controlHighlight$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 100.0d : 0.0d;
    }

    static final Double controlHighlight$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return Double.valueOf(s.getIsDark() ? 0.2d : 0.12d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor textPrimaryInverse() {
        return new DynamicColor.Companion.Builder().setName("text_primary_inverse").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda54
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.textPrimaryInverse$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda56
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.textPrimaryInverse$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette textPrimaryInverse$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double textPrimaryInverse$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 10.0d : 90.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor textSecondaryAndTertiaryInverse() {
        return new DynamicColor.Companion.Builder().setName("text_secondary_and_tertiary_inverse").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda87
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.textSecondaryAndTertiaryInverse$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.textSecondaryAndTertiaryInverse$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette textSecondaryAndTertiaryInverse$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralVariantPalette();
    }

    static final double textSecondaryAndTertiaryInverse$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 30.0d : 80.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor textPrimaryInverseDisableOnly() {
        return new DynamicColor.Companion.Builder().setName("text_primary_inverse_disable_only").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.textPrimaryInverseDisableOnly$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.textPrimaryInverseDisableOnly$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette textPrimaryInverseDisableOnly$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double textPrimaryInverseDisableOnly$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 10.0d : 90.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor textSecondaryAndTertiaryInverseDisabled() {
        return new DynamicColor.Companion.Builder().setName("text_secondary_and_tertiary_inverse_disabled").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda85
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.textSecondaryAndTertiaryInverseDisabled$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda86
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.textSecondaryAndTertiaryInverseDisabled$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette textSecondaryAndTertiaryInverseDisabled$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double textSecondaryAndTertiaryInverseDisabled$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 10.0d : 90.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor textHintInverse() {
        return new DynamicColor.Companion.Builder().setName("text_hint_inverse").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda95
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2021.textHintInverse$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2021$$ExternalSyntheticLambda96
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2021.textHintInverse$lambda$1((DynamicScheme) obj));
            }
        }).build();
    }

    static final TonalPalette textHintInverse$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double textHintInverse$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 10.0d : 90.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor highestSurface(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? surfaceBright() : surfaceDim();
    }

    private final boolean isFidelity(DynamicScheme scheme) {
        return scheme.getVariant() == Variant.FIDELITY || scheme.getVariant() == Variant.CONTENT;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public Hct getHct(DynamicScheme scheme, DynamicColor color) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(color, "color");
        return color.getPalette().invoke(scheme).getHct(getTone(scheme, color));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public double getTone(DynamicScheme scheme, DynamicColor color) {
        DynamicColor dynamicColorInvoke;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(color, "color");
        boolean z3 = scheme.getContrastLevel() < 0.0d;
        Double dValueOf = null;
        ToneDeltaPair toneDeltaPairInvoke = color.getToneDeltaPair() == null ? null : color.getToneDeltaPair().invoke(scheme);
        if (toneDeltaPairInvoke != null) {
            DynamicColor roleA = toneDeltaPairInvoke.getRoleA();
            DynamicColor roleB = toneDeltaPairInvoke.getRoleB();
            double delta = toneDeltaPairInvoke.getDelta();
            TonePolarity polarity = toneDeltaPairInvoke.getPolarity();
            boolean stayTogether = toneDeltaPairInvoke.getStayTogether();
            boolean z4 = polarity == TonePolarity.NEARER || (polarity == TonePolarity.LIGHTER && !scheme.getIsDark()) || (polarity == TonePolarity.DARKER && !scheme.getIsDark());
            DynamicColor dynamicColor = z4 ? roleA : roleB;
            if (z4) {
                roleA = roleB;
            }
            boolean zAreEqual = Intrinsics.areEqual(color.getName(), dynamicColor.getName());
            double d = scheme.getIsDark() ? 1 : -1;
            double dDoubleValue = dynamicColor.getTone().invoke(scheme).doubleValue();
            double dDoubleValue2 = roleA.getTone().invoke(scheme).doubleValue();
            if (color.getBackground() == null || dynamicColor.getContrastCurve() == null || roleA.getContrastCurve() == null) {
                z = zAreEqual;
                z2 = stayTogether;
            } else {
                DynamicColor dynamicColorInvoke2 = color.getBackground().invoke(scheme);
                ContrastCurve contrastCurveInvoke = dynamicColor.getContrastCurve().invoke(scheme);
                ContrastCurve contrastCurveInvoke2 = roleA.getContrastCurve().invoke(scheme);
                if (dynamicColorInvoke2 == null || contrastCurveInvoke == null || contrastCurveInvoke2 == null) {
                    z = zAreEqual;
                    z2 = stayTogether;
                } else {
                    z2 = stayTogether;
                    double d2 = contrastCurveInvoke.get(scheme.getContrastLevel());
                    z = zAreEqual;
                    double d3 = contrastCurveInvoke2.get(scheme.getContrastLevel());
                    boolean z5 = z3;
                    double tone = dynamicColorInvoke2.getTone(scheme);
                    if (Contrast.INSTANCE.ratioOfTones(tone, dDoubleValue) < d2) {
                        dDoubleValue = DynamicColor.INSTANCE.foregroundTone(tone, d2);
                    }
                    if (Contrast.INSTANCE.ratioOfTones(tone, dDoubleValue2) < d3) {
                        dDoubleValue2 = DynamicColor.INSTANCE.foregroundTone(tone, d3);
                    }
                    if (z5) {
                        dDoubleValue = DynamicColor.INSTANCE.foregroundTone(tone, d2);
                        dDoubleValue2 = DynamicColor.INSTANCE.foregroundTone(tone, d3);
                    }
                }
            }
            if ((dDoubleValue2 - dDoubleValue) * d < delta) {
                double d4 = delta * d;
                dDoubleValue2 = RangesKt.coerceIn(dDoubleValue + d4, 0.0d, 100.0d);
                if ((dDoubleValue2 - dDoubleValue) * d < delta) {
                    dDoubleValue = RangesKt.coerceIn(dDoubleValue2 - d4, 0.0d, 100.0d);
                }
            }
            if (50.0d > dDoubleValue || dDoubleValue >= 60.0d) {
                if (50.0d <= dDoubleValue2 && dDoubleValue2 < 60.0d) {
                    if (!z2) {
                        dDoubleValue2 = d > 0.0d ? 60.0d : 49.0d;
                    } else if (d > 0.0d) {
                        dDoubleValue2 = Math.max(dDoubleValue2, (delta * d) + 60.0d);
                        dDoubleValue = 60.0d;
                    } else {
                        dDoubleValue2 = Math.min(dDoubleValue2, (delta * d) + 49.0d);
                        dDoubleValue = 49.0d;
                    }
                }
            } else if (d > 0.0d) {
                dDoubleValue2 = Math.max(dDoubleValue2, (delta * d) + 60.0d);
                dDoubleValue = 60.0d;
            } else {
                dDoubleValue2 = Math.min(dDoubleValue2, (delta * d) + 49.0d);
                dDoubleValue = 49.0d;
            }
            return z ? dDoubleValue : dDoubleValue2;
        }
        boolean z6 = z3;
        double dDoubleValue3 = color.getTone().invoke(scheme).doubleValue();
        if (color.getBackground() == null || color.getContrastCurve() == null) {
            return dDoubleValue3;
        }
        DynamicColor dynamicColorInvoke3 = color.getBackground().invoke(scheme);
        double tone2 = dynamicColorInvoke3 != null ? dynamicColorInvoke3.getTone(scheme) : 0.0d;
        ContrastCurve contrastCurveInvoke3 = color.getContrastCurve().invoke(scheme);
        double d5 = contrastCurveInvoke3 != null ? contrastCurveInvoke3.get(scheme.getContrastLevel()) : 0.0d;
        if (Contrast.INSTANCE.ratioOfTones(tone2, dDoubleValue3) < d5) {
            dDoubleValue3 = DynamicColor.INSTANCE.foregroundTone(tone2, d5);
        }
        if (z6) {
            dDoubleValue3 = DynamicColor.INSTANCE.foregroundTone(tone2, d5);
        }
        if (color.getIsBackground() && 50.0d <= dDoubleValue3 && dDoubleValue3 < 60.0d) {
            double d6 = 49.0d;
            if (Contrast.INSTANCE.ratioOfTones(49.0d, tone2) < d5) {
                d6 = 60.0d;
            }
            dDoubleValue3 = d6;
        }
        Function1<DynamicScheme, DynamicColor> secondBackground = color.getSecondBackground();
        if (secondBackground != null && (dynamicColorInvoke = secondBackground.invoke(scheme)) != null) {
            dValueOf = Double.valueOf(dynamicColorInvoke.getTone(scheme));
        }
        if (dValueOf != null) {
            DynamicColor dynamicColorInvoke4 = color.getBackground().invoke(scheme);
            double tone3 = dynamicColorInvoke4 != null ? dynamicColorInvoke4.getTone(scheme) : 0.0d;
            double dMax = Math.max(tone3, dValueOf.doubleValue());
            double dMin = Math.min(tone3, dValueOf.doubleValue());
            if (Contrast.INSTANCE.ratioOfTones(dMax, dDoubleValue3) < d5 || Contrast.INSTANCE.ratioOfTones(dMin, dDoubleValue3) < d5) {
                double dLighter = Contrast.INSTANCE.lighter(dMax, d5);
                double dDarker = Contrast.INSTANCE.darker(dMin, d5);
                ArrayList arrayList = new ArrayList();
                if (dLighter != -1.0d) {
                    arrayList.add(Double.valueOf(dLighter));
                }
                if (dDarker != -1.0d) {
                    arrayList.add(Double.valueOf(dDarker));
                }
                if (DynamicColor.INSTANCE.tonePrefersLightForeground(tone3) || DynamicColor.INSTANCE.tonePrefersLightForeground(dValueOf.doubleValue())) {
                    if (dLighter == -1.0d) {
                        return 100.0d;
                    }
                    return dLighter;
                }
                if (arrayList.size() == 1) {
                    return ((Number) CollectionsKt.first((List) arrayList)).doubleValue();
                }
                if (dDarker == -1.0d) {
                    return 0.0d;
                }
                return dDarker;
            }
        }
        return dDoubleValue3;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getPrimaryPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        switch (WhenMappings.$EnumSwitchMapping$0[variant.ordinal()]) {
            case 1:
            case 2:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), sourceColorHct.getChroma());
            case 3:
                return TonalPalette.INSTANCE.fromHueAndChroma(MathUtils.INSTANCE.sanitizeDegrees(sourceColorHct.getHue() - 50.0d), 48.0d);
            case 4:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 0.0d);
            case 5:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 12.0d);
            case 6:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 48.0d);
            case 7:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 36.0d);
            case 8:
                return TonalPalette.INSTANCE.fromHueAndChroma(MathUtils.INSTANCE.sanitizeDegrees(sourceColorHct.getHue() + 240.0d), 40.0d);
            case 9:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 200.0d);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getSecondaryPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        switch (WhenMappings.$EnumSwitchMapping$0[variant.ordinal()]) {
            case 1:
            case 2:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), Math.max(sourceColorHct.getChroma() - 32.0d, sourceColorHct.getChroma() * 0.5d));
            case 3:
                return TonalPalette.INSTANCE.fromHueAndChroma(MathUtils.INSTANCE.sanitizeDegrees(sourceColorHct.getHue() - 50.0d), 36.0d);
            case 4:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 0.0d);
            case 5:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 8.0d);
            case 6:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 16.0d);
            case 7:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 16.0d);
            case 8:
                return TonalPalette.INSTANCE.fromHueAndChroma(DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{45.0d, 95.0d, 45.0d, 20.0d, 45.0d, 90.0d, 45.0d, 45.0d, 45.0d}), 24.0d);
            case 9:
                return TonalPalette.INSTANCE.fromHueAndChroma(DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{18.0d, 15.0d, 10.0d, 12.0d, 15.0d, 18.0d, 15.0d, 12.0d, 12.0d}), 24.0d);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getTertiaryPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        switch (WhenMappings.$EnumSwitchMapping$0[variant.ordinal()]) {
            case 1:
                return TonalPalette.INSTANCE.fromHct(DislikeAnalyzer.INSTANCE.fixIfDisliked(new TemperatureCache(sourceColorHct).getAnalogousColors(3, 6).get(2)));
            case 2:
                return TonalPalette.INSTANCE.fromHct(DislikeAnalyzer.INSTANCE.fixIfDisliked(new TemperatureCache(sourceColorHct).getComplement()));
            case 3:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 36.0d);
            case 4:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 0.0d);
            case 5:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 16.0d);
            case 6:
            case 7:
                return TonalPalette.INSTANCE.fromHueAndChroma(MathUtils.INSTANCE.sanitizeDegrees(sourceColorHct.getHue() + 60.0d), 24.0d);
            case 8:
                return TonalPalette.INSTANCE.fromHueAndChroma(DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{120.0d, 120.0d, 20.0d, 45.0d, 20.0d, 15.0d, 20.0d, 120.0d, 120.0d}), 32.0d);
            case 9:
                return TonalPalette.INSTANCE.fromHueAndChroma(DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{35.0d, 30.0d, 20.0d, 25.0d, 30.0d, 35.0d, 30.0d, 25.0d, 25.0d}), 32.0d);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getNeutralPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        switch (WhenMappings.$EnumSwitchMapping$0[variant.ordinal()]) {
            case 1:
            case 2:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), sourceColorHct.getChroma() / 8.0d);
            case 3:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 10.0d);
            case 4:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 0.0d);
            case 5:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 2.0d);
            case 6:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 0.0d);
            case 7:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 6.0d);
            case 8:
                return TonalPalette.INSTANCE.fromHueAndChroma(MathUtils.INSTANCE.sanitizeDegrees(sourceColorHct.getHue() + 15.0d), 8.0d);
            case 9:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 10.0d);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getNeutralVariantPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        switch (WhenMappings.$EnumSwitchMapping$0[variant.ordinal()]) {
            case 1:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), (sourceColorHct.getChroma() / 8.0d) + 4.0d);
            case 2:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), (sourceColorHct.getChroma() / 8.0d) + 4.0d);
            case 3:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 16.0d);
            case 4:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 0.0d);
            case 5:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 2.0d);
            case 6:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 0.0d);
            case 7:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 8.0d);
            case 8:
                return TonalPalette.INSTANCE.fromHueAndChroma(MathUtils.INSTANCE.sanitizeDegrees(sourceColorHct.getHue() + 15.0d), 12.0d);
            case 9:
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 12.0d);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getErrorPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        switch (WhenMappings.$EnumSwitchMapping$0[variant.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: ColorSpec2021.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¨\u0006\u000e"}, d2 = {"Lcom/materialkolor/dynamiccolor/ColorSpec2021$Companion;", "", "<init>", "()V", "isMonochrome", "", "scheme", "Lcom/materialkolor/scheme/DynamicScheme;", "findDesiredChromaByTone", "", "hue", "chroma", "tone", "byDecreasingTone", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isMonochrome(DynamicScheme scheme) {
            return scheme.getVariant() == Variant.MONOCHROME;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double findDesiredChromaByTone(double hue, double chroma, double tone, boolean byDecreasingTone) {
            Hct hctFrom = Hct.INSTANCE.from(hue, chroma, tone);
            if (hctFrom.getChroma() >= chroma) {
                return tone;
            }
            double chroma2 = hctFrom.getChroma();
            double d = tone;
            while (hctFrom.getChroma() < chroma) {
                double d2 = d + (byDecreasingTone ? -1.0d : 1.0d);
                Hct hctFrom2 = Hct.INSTANCE.from(hue, chroma, d2);
                if (chroma2 > hctFrom2.getChroma() || Math.abs(hctFrom2.getChroma() - chroma) < 0.4d) {
                    return d2;
                }
                if (Math.abs(hctFrom2.getChroma() - chroma) < Math.abs(hctFrom.getChroma() - chroma)) {
                    hctFrom = hctFrom2;
                }
                chroma2 = Math.max(chroma2, hctFrom2.getChroma());
                d = d2;
            }
            return d;
        }
    }
}
