package com.materialkolor.dynamiccolor;

import com.materialkolor.contrast.Contrast;
import com.materialkolor.hct.Hct;
import com.materialkolor.palettes.TonalPalette;
import com.materialkolor.scheme.DynamicScheme;
import com.materialkolor.scheme.Variant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ColorSpec2025.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\b\u0010 \u001a\u00020\u0005H\u0016J\b\u0010!\u001a\u00020\u0005H\u0016J\b\u0010\"\u001a\u00020\u0005H\u0016J\b\u0010#\u001a\u00020\u0005H\u0016J\b\u0010$\u001a\u00020\u0005H\u0016J\b\u0010%\u001a\u00020\u0005H\u0016J\b\u0010&\u001a\u00020\u0005H\u0016J\b\u0010'\u001a\u00020\u0005H\u0016J\b\u0010(\u001a\u00020\u0005H\u0016J\b\u0010)\u001a\u00020\u0005H\u0016J\b\u0010*\u001a\u00020\u0005H\u0016J\b\u0010+\u001a\u00020\u0005H\u0016J\b\u0010,\u001a\u00020\u0005H\u0016J\b\u0010-\u001a\u00020\u0005H\u0016J\b\u0010.\u001a\u00020\u0005H\u0016J\b\u0010/\u001a\u00020\u0005H\u0016J\b\u00100\u001a\u00020\u0005H\u0016J\b\u00101\u001a\u00020\u0005H\u0016J\b\u00102\u001a\u00020\u0005H\u0016J\b\u00103\u001a\u00020\u0005H\u0016J\b\u00104\u001a\u00020\u0005H\u0016J\b\u00105\u001a\u00020\u0005H\u0016J\b\u00106\u001a\u00020\u0005H\u0016J\b\u00107\u001a\u00020\u0005H\u0016J\b\u00108\u001a\u00020\u0005H\u0016J\b\u00109\u001a\u00020\u0005H\u0016J\b\u0010:\u001a\u00020\u0005H\u0016J\u0018\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0005H\u0016J\u0018\u0010@\u001a\u00020A2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0005H\u0016J0\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020AH\u0016J0\u0010L\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020AH\u0016J0\u0010M\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020AH\u0016J0\u0010N\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020AH\u0016J0\u0010O\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020AH\u0016J2\u0010P\u001a\u0004\u0018\u00010C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020AH\u0016¨\u0006R"}, d2 = {"Lcom/materialkolor/dynamiccolor/ColorSpec2025;", "Lcom/materialkolor/dynamiccolor/ColorSpec2021;", "<init>", "()V", "background", "Lcom/materialkolor/dynamiccolor/DynamicColor;", "onBackground", "surface", "surfaceDim", "surfaceBright", "surfaceContainerLowest", "surfaceContainerLow", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "onSurface", "surfaceVariant", "onSurfaceVariant", "inverseSurface", "inverseOnSurface", "outline", "outlineVariant", "surfaceTint", "primary", "primaryDim", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "secondaryDim", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "tertiaryDim", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "error", "errorDim", "onError", "errorContainer", "onErrorContainer", "primaryFixed", "primaryFixedDim", "onPrimaryFixed", "onPrimaryFixedVariant", "secondaryFixed", "secondaryFixedDim", "onSecondaryFixed", "onSecondaryFixedVariant", "tertiaryFixed", "tertiaryFixedDim", "onTertiaryFixed", "onTertiaryFixedVariant", "controlActivated", "controlNormal", "textPrimaryInverse", "getHct", "Lcom/materialkolor/hct/Hct;", "scheme", "Lcom/materialkolor/scheme/DynamicScheme;", "color", "getTone", "", "getPrimaryPalette", "Lcom/materialkolor/palettes/TonalPalette;", "variant", "Lcom/materialkolor/scheme/Variant;", "sourceColorHct", "isDark", "", "platform", "Lcom/materialkolor/scheme/DynamicScheme$Platform;", "contrastLevel", "getSecondaryPalette", "getTertiaryPalette", "getNeutralPalette", "getNeutralVariantPalette", "getErrorPalette", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ColorSpec2025 extends ColorSpec2021 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ColorSpec2025.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ToneDeltaPair.DeltaConstraint.values().length];
            try {
                iArr[ToneDeltaPair.DeltaConstraint.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ToneDeltaPair.DeltaConstraint.NEARER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ToneDeltaPair.DeltaConstraint.FARTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Variant.values().length];
            try {
                iArr2[Variant.NEUTRAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Variant.TONAL_SPOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Variant.EXPRESSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Variant.VIBRANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor background() {
        return super.background().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, surface().toBuilder().setName("background").build()).build();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onBackground() {
        return super.onBackground().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, onSurface().toBuilder().setName("on_background").setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda45
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.onBackground$lambda$0(this.f$0, (DynamicScheme) obj));
            }
        }).build()).build();
    }

    static final double onBackground$lambda$0(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            return 100.0d;
        }
        return colorSpec2025.onSurface().getTone(s);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surface() {
        return super.surface().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("surface").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda91
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surface$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda92
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.surface$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build()).build();
    }

    static final TonalPalette surface$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surface$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE) {
            return 0.0d;
        }
        if (s.getIsDark()) {
            return 4.0d;
        }
        if (s.getNeutralPalette().getKeyColor().isYellow()) {
            return 99.0d;
        }
        return s.getVariant() == Variant.VIBRANT ? 97.0d : 98.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceDim() {
        return super.surfaceDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("surface_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda141
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda142
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.surfaceDim$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda143
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceDim$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette surfaceDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceDim$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            return 4.0d;
        }
        if (s.getNeutralPalette().getKeyColor().isYellow()) {
            return 90.0d;
        }
        return s.getVariant() == Variant.VIBRANT ? 85.0d : 87.0d;
    }

    static final Double surfaceDim$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (!s.getIsDark()) {
            if (s.getVariant() == Variant.NEUTRAL) {
                return Double.valueOf(2.5d);
            }
            if (s.getVariant() == Variant.TONAL_SPOT) {
                return Double.valueOf(1.7d);
            }
            if (s.getVariant() == Variant.EXPRESSIVE) {
                if (s.getNeutralPalette().getKeyColor().isYellow()) {
                    return Double.valueOf(2.7d);
                }
                return Double.valueOf(1.75d);
            }
            if (s.getVariant() == Variant.VIBRANT) {
                return Double.valueOf(1.36d);
            }
        }
        return Double.valueOf(1.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceBright() {
        return super.surfaceBright().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("surface_bright").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda70
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceBright$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda71
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.surfaceBright$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceBright$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette surfaceBright$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceBright$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            return 18.0d;
        }
        if (s.getNeutralPalette().getKeyColor().isYellow()) {
            return 99.0d;
        }
        return s.getVariant() == Variant.VIBRANT ? 97.0d : 98.0d;
    }

    static final Double surfaceBright$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            if (s.getVariant() == Variant.NEUTRAL) {
                return Double.valueOf(2.5d);
            }
            if (s.getVariant() == Variant.TONAL_SPOT) {
                return Double.valueOf(1.7d);
            }
            if (s.getVariant() == Variant.EXPRESSIVE) {
                if (s.getNeutralPalette().getKeyColor().isYellow()) {
                    return Double.valueOf(2.7d);
                }
                return Double.valueOf(1.75d);
            }
            if (s.getVariant() == Variant.VIBRANT) {
                return Double.valueOf(1.36d);
            }
        }
        return Double.valueOf(1.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceContainerLowest() {
        return super.surfaceContainerLowest().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("surface_container_lowest").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda113
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceContainerLowest$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda114
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.surfaceContainerLowest$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build()).build();
    }

    static final TonalPalette surfaceContainerLowest$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceContainerLowest$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 0.0d : 100.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceContainerLow() {
        return super.surfaceContainerLow().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("surface_container_low").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda154
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceContainerLow$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda155
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.surfaceContainerLow$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda156
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceContainerLow$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette surfaceContainerLow$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceContainerLow$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE) {
            return 15.0d;
        }
        if (s.getIsDark()) {
            return 6.0d;
        }
        if (s.getNeutralPalette().getKeyColor().isYellow()) {
            return 98.0d;
        }
        return s.getVariant() == Variant.VIBRANT ? 95.0d : 96.0d;
    }

    static final Double surfaceContainerLow$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            if (s.getVariant() == Variant.NEUTRAL) {
                return Double.valueOf(1.3d);
            }
            if (s.getVariant() == Variant.TONAL_SPOT) {
                return Double.valueOf(1.25d);
            }
            if (s.getVariant() == Variant.EXPRESSIVE) {
                if (s.getNeutralPalette().getKeyColor().isYellow()) {
                    return Double.valueOf(1.3d);
                }
                return Double.valueOf(1.15d);
            }
            if (s.getVariant() == Variant.VIBRANT) {
                return Double.valueOf(1.08d);
            }
        }
        return Double.valueOf(1.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceContainer() {
        return super.surfaceContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("surface_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda144
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda145
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.surfaceContainer$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda146
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceContainer$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette surfaceContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceContainer$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE) {
            return 20.0d;
        }
        if (s.getIsDark()) {
            return 9.0d;
        }
        if (s.getNeutralPalette().getKeyColor().isYellow()) {
            return 96.0d;
        }
        return s.getVariant() == Variant.VIBRANT ? 92.0d : 94.0d;
    }

    static final Double surfaceContainer$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            if (s.getVariant() == Variant.NEUTRAL) {
                return Double.valueOf(1.6d);
            }
            if (s.getVariant() == Variant.TONAL_SPOT) {
                return Double.valueOf(1.4d);
            }
            if (s.getVariant() == Variant.EXPRESSIVE) {
                if (s.getNeutralPalette().getKeyColor().isYellow()) {
                    return Double.valueOf(1.6d);
                }
                return Double.valueOf(1.3d);
            }
            if (s.getVariant() == Variant.VIBRANT) {
                return Double.valueOf(1.15d);
            }
        }
        return Double.valueOf(1.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceContainerHigh() {
        return super.surfaceContainerHigh().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("surface_container_high").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda165
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceContainerHigh$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda166
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.surfaceContainerHigh$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda167
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceContainerHigh$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette surfaceContainerHigh$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceContainerHigh$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE) {
            return 25.0d;
        }
        if (s.getIsDark()) {
            return 12.0d;
        }
        if (s.getNeutralPalette().getKeyColor().isYellow()) {
            return 94.0d;
        }
        return s.getVariant() == Variant.VIBRANT ? 90.0d : 92.0d;
    }

    static final Double surfaceContainerHigh$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            if (s.getVariant() == Variant.NEUTRAL) {
                return Double.valueOf(1.9d);
            }
            if (s.getVariant() == Variant.TONAL_SPOT) {
                return Double.valueOf(1.5d);
            }
            if (s.getVariant() == Variant.EXPRESSIVE) {
                if (s.getNeutralPalette().getKeyColor().isYellow()) {
                    return Double.valueOf(1.95d);
                }
                return Double.valueOf(1.45d);
            }
            if (s.getVariant() == Variant.VIBRANT) {
                return Double.valueOf(1.22d);
            }
        }
        return Double.valueOf(1.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceContainerHighest() {
        return super.surfaceContainerHighest().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("surface_container_highest").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda147
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceContainerHighest$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda148
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.surfaceContainerHighest$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda149
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.surfaceContainerHighest$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette surfaceContainerHighest$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double surfaceContainerHighest$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getIsDark()) {
            return 15.0d;
        }
        if (s.getNeutralPalette().getKeyColor().isYellow()) {
            return 92.0d;
        }
        return s.getVariant() == Variant.VIBRANT ? 88.0d : 90.0d;
    }

    static final Double surfaceContainerHighest$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getVariant() == Variant.NEUTRAL) {
            return Double.valueOf(2.2d);
        }
        if (s.getVariant() == Variant.TONAL_SPOT) {
            return Double.valueOf(1.7d);
        }
        if (s.getVariant() == Variant.EXPRESSIVE) {
            if (s.getNeutralPalette().getKeyColor().isYellow()) {
                return Double.valueOf(2.3d);
            }
            return Double.valueOf(1.6d);
        }
        if (s.getVariant() == Variant.VIBRANT) {
            return Double.valueOf(1.29d);
        }
        return Double.valueOf(1.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSurface() {
        return super.onSurface().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_surface").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda108
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSurface$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda109
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.onSurface$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda110
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSurface$lambda$2((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda111
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSurface$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda112
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSurface$lambda$4((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onSurface$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double onSurface$lambda$1(final ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getVariant() != Variant.VIBRANT) {
            return DynamicColor.INSTANCE.getInitialToneFromBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda73
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ColorSpec2025.onSurface$lambda$1$0(this.f$0, (DynamicScheme) obj);
                }
            }).invoke(s).doubleValue();
        }
        return INSTANCE.tMaxC(s.getNeutralPalette(), 0.0d, 100.0d, 1.1d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DynamicColor onSurface$lambda$1$0(ColorSpec2025 colorSpec2025, DynamicScheme scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        if (scheme.getPlatform() == DynamicScheme.Platform.PHONE) {
            if (scheme.getIsDark()) {
                return colorSpec2025.surfaceBright();
            }
            return colorSpec2025.surfaceDim();
        }
        return colorSpec2025.surfaceContainerHigh();
    }

    static final Double onSurface$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        double d = 1.0d;
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            if (s.getVariant() == Variant.NEUTRAL) {
                d = 2.2d;
            } else if (s.getVariant() == Variant.TONAL_SPOT) {
                d = 1.7d;
            } else if (s.getVariant() == Variant.EXPRESSIVE) {
                if (s.getNeutralPalette().getKeyColor().isYellow()) {
                    d = s.getIsDark() ? 3.0d : 2.3d;
                } else {
                    d = 1.6d;
                }
            }
            return Double.valueOf(d);
        }
        return Double.valueOf(1.0d);
    }

    static final DynamicColor onSurface$lambda$3(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve onSurface$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return (s.getIsDark() && s.getPlatform() == DynamicScheme.Platform.PHONE) ? INSTANCE.getContrastCurve(11.0d) : INSTANCE.getContrastCurve(9.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceVariant() {
        return super.surfaceVariant().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, surfaceContainerHighest().toBuilder().setName("surface_variant").build()).build();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSurfaceVariant() {
        return super.onSurfaceVariant().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_surface_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSurfaceVariant$lambda$0((DynamicScheme) obj);
            }
        }).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSurfaceVariant$lambda$1((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda36
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSurfaceVariant$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSurfaceVariant$lambda$3((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onSurfaceVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final Double onSurfaceVariant$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        double d = 1.0d;
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            if (s.getVariant() == Variant.NEUTRAL) {
                d = 2.2d;
            } else if (s.getVariant() == Variant.TONAL_SPOT) {
                d = 1.7d;
            } else if (s.getVariant() == Variant.EXPRESSIVE) {
                if (s.getNeutralPalette().getKeyColor().isYellow()) {
                    d = s.getIsDark() ? 3.0d : 2.3d;
                } else {
                    d = 1.6d;
                }
            }
            return Double.valueOf(d);
        }
        return Double.valueOf(1.0d);
    }

    static final DynamicColor onSurfaceVariant$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve onSurfaceVariant$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? INSTANCE.getContrastCurve(6.0d) : INSTANCE.getContrastCurve(4.5d);
        }
        return INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor inverseSurface() {
        return super.inverseSurface().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("inverse_surface").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda163
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.inverseSurface$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda164
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.inverseSurface$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).build()).build();
    }

    static final TonalPalette inverseSurface$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final double inverseSurface$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getIsDark() ? 98.0d : 4.0d;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor inverseOnSurface() {
        return super.inverseOnSurface().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("inverse_on_surface").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda115
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.inverseOnSurface$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda116
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.inverseOnSurface$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda118
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.inverseOnSurface$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette inverseOnSurface$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final DynamicColor inverseOnSurface$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.inverseSurface();
    }

    static final ContrastCurve inverseOnSurface$lambda$2(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor outline() {
        return super.outline().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("outline").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.outline$lambda$0((DynamicScheme) obj);
            }
        }).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.outline$lambda$1((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.outline$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.outline$lambda$3((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette outline$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final Double outline$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        double d = 1.0d;
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            if (s.getVariant() == Variant.NEUTRAL) {
                d = 2.2d;
            } else if (s.getVariant() == Variant.TONAL_SPOT) {
                d = 1.7d;
            } else if (s.getVariant() == Variant.EXPRESSIVE) {
                if (s.getNeutralPalette().getKeyColor().isYellow()) {
                    d = s.getIsDark() ? 3.0d : 2.3d;
                } else {
                    d = 1.6d;
                }
            }
            return Double.valueOf(d);
        }
        return Double.valueOf(1.0d);
    }

    static final DynamicColor outline$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve outline$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(3.0d) : INSTANCE.getContrastCurve(4.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor outlineVariant() {
        return super.outlineVariant().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("outline_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda65
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.outlineVariant$lambda$0((DynamicScheme) obj);
            }
        }).setChromaMultiplier(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda67
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.outlineVariant$lambda$1((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda68
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.outlineVariant$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda69
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.outlineVariant$lambda$3((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette outlineVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getNeutralPalette();
    }

    static final Double outlineVariant$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        double d = 1.0d;
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            if (s.getVariant() == Variant.NEUTRAL) {
                d = 2.2d;
            } else if (s.getVariant() == Variant.TONAL_SPOT) {
                d = 1.7d;
            } else if (s.getVariant() == Variant.EXPRESSIVE) {
                if (s.getNeutralPalette().getKeyColor().isYellow()) {
                    d = s.getIsDark() ? 3.0d : 2.3d;
                } else {
                    d = 1.6d;
                }
            } else if (s.getVariant() == Variant.VIBRANT) {
                d = 1.29d;
            }
            return Double.valueOf(d);
        }
        return Double.valueOf(1.0d);
    }

    static final DynamicColor outlineVariant$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve outlineVariant$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(1.5d) : INSTANCE.getContrastCurve(3.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor surfaceTint() {
        return super.surfaceTint().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, primary().toBuilder().setName("surface_tint").build()).build();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primary() {
        return super.primary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("primary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda86
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda87
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.primary$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda88
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primary$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primary$lambda$3((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda90
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primary$lambda$4(this.f$0, (DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette primary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double primary$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getVariant() == Variant.NEUTRAL) {
            if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
                return s.getIsDark() ? 80.0d : 40.0d;
            }
            return 90.0d;
        }
        if (s.getVariant() == Variant.TONAL_SPOT) {
            if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
                if (s.getIsDark()) {
                    return 80.0d;
                }
                return INSTANCE.tMaxC(s.getPrimaryPalette());
            }
            return Companion.tMaxC$default(INSTANCE, s.getPrimaryPalette(), 0.0d, 90.0d, 0.0d, 8, null);
        }
        int i = 88;
        if (s.getVariant() == Variant.EXPRESSIVE) {
            if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
                Companion companion = INSTANCE;
                TonalPalette primaryPalette = s.getPrimaryPalette();
                if (s.getPrimaryPalette().getKeyColor().isYellow()) {
                    i = 25;
                } else if (!s.getPrimaryPalette().getKeyColor().isCyan()) {
                    i = 98;
                }
                return Companion.tMaxC$default(companion, primaryPalette, 0.0d, i, 0.0d, 8, null);
            }
            return INSTANCE.tMaxC(s.getPrimaryPalette());
        }
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return Companion.tMaxC$default(INSTANCE, s.getPrimaryPalette(), 0.0d, s.getPrimaryPalette().getKeyColor().isCyan() ? 88 : 98, 0.0d, 8, null);
        }
        return INSTANCE.tMaxC(s.getPrimaryPalette());
    }

    static final DynamicColor primary$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve primary$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(4.5d) : INSTANCE.getContrastCurve(7.0d);
    }

    static final ToneDeltaPair primary$lambda$4(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return new ToneDeltaPair(colorSpec2025.primaryContainer(), colorSpec2025.primary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
        }
        return null;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primaryDim() {
        return new DynamicColor.Companion.Builder().setName("primary_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda157
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda158
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.primaryDim$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda159
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryDim$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda160
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryDim$lambda$3((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda162
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryDim$lambda$4(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette primaryDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double primaryDim$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getVariant() == Variant.NEUTRAL) {
            return 85.0d;
        }
        return s.getVariant() == Variant.TONAL_SPOT ? Companion.tMaxC$default(INSTANCE, s.getPrimaryPalette(), 0.0d, 90.0d, 0.0d, 8, null) : INSTANCE.tMaxC(s.getPrimaryPalette());
    }

    static final DynamicColor primaryDim$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve primaryDim$lambda$3(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(4.5d);
    }

    static final ToneDeltaPair primaryDim$lambda$4(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ToneDeltaPair(colorSpec2025.primaryDim(), colorSpec2025.primary(), 5.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onPrimary() {
        return super.onPrimary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_primary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimary$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda42
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimary$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimary$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onPrimary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final DynamicColor onPrimary$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return colorSpec2025.primary();
        }
        return colorSpec2025.primaryDim();
    }

    static final ContrastCurve onPrimary$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(6.0d) : INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primaryContainer() {
        return super.primaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("primary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda135
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda136
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.primaryContainer$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda137
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryContainer$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda138
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryContainer$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda140
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryContainer$lambda$4((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette primaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double primaryContainer$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            return 30.0d;
        }
        if (s.getVariant() == Variant.NEUTRAL) {
            return s.getIsDark() ? 30.0d : 90.0d;
        }
        if (s.getVariant() == Variant.TONAL_SPOT) {
            if (!s.getIsDark()) {
                return Companion.tMaxC$default(INSTANCE, s.getPrimaryPalette(), 0.0d, 90.0d, 0.0d, 8, null);
            }
            return INSTANCE.tMinC(s.getPrimaryPalette(), 35.0d, 93.0d);
        }
        if (s.getVariant() == Variant.EXPRESSIVE) {
            if (s.getIsDark()) {
                return Companion.tMaxC$default(INSTANCE, s.getPrimaryPalette(), 30.0d, 93.0d, 0.0d, 8, null);
            }
            return Companion.tMaxC$default(INSTANCE, s.getPrimaryPalette(), 78.0d, s.getPrimaryPalette().getKeyColor().isCyan() ? 88 : 90, 0.0d, 8, null);
        }
        if (!s.getIsDark()) {
            return Companion.tMaxC$default(INSTANCE, s.getPrimaryPalette(), 66.0d, s.getPrimaryPalette().getKeyColor().isCyan() ? 88 : 93, 0.0d, 8, null);
        }
        return INSTANCE.tMinC(s.getPrimaryPalette(), 66.0d, 93.0d);
    }

    static final DynamicColor primaryContainer$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return null;
    }

    static final ToneDeltaPair primaryContainer$lambda$3(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            return new ToneDeltaPair(colorSpec2025.primaryContainer(), colorSpec2025.primaryDim(), 10.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
        }
        return null;
    }

    static final ContrastCurve primaryContainer$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE || s.getContrastLevel() <= 0.0d) {
            return null;
        }
        return INSTANCE.getContrastCurve(1.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onPrimaryContainer() {
        return super.onPrimaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_primary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimaryContainer$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimaryContainer$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onPrimaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final DynamicColor onPrimaryContainer$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.primaryContainer();
    }

    static final ContrastCurve onPrimaryContainer$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(6.0d) : INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor inversePrimary() {
        return super.inversePrimary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("inverse_primary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda99
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.inversePrimary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda100
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.inversePrimary$lambda$1((DynamicScheme) obj));
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda101
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.inversePrimary$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda102
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.inversePrimary$lambda$3((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette inversePrimary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double inversePrimary$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.tMaxC(s.getPrimaryPalette());
    }

    static final DynamicColor inversePrimary$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.inverseSurface();
    }

    static final ContrastCurve inversePrimary$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(6.0d) : INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondary() {
        return super.secondary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("secondary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda128
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda139
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.secondary$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda150
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondary$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda161
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondary$lambda$3((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda172
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondary$lambda$4(this.f$0, (DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette secondary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double secondary$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            if (s.getVariant() == Variant.NEUTRAL) {
                return 90.0d;
            }
            return Companion.tMaxC$default(INSTANCE, s.getSecondaryPalette(), 0.0d, 90.0d, 0.0d, 8, null);
        }
        if (s.getVariant() == Variant.NEUTRAL) {
            return s.getIsDark() ? INSTANCE.tMinC(s.getSecondaryPalette(), 0.0d, 98.0d) : INSTANCE.tMaxC(s.getSecondaryPalette());
        }
        if (s.getVariant() == Variant.VIBRANT) {
            return Companion.tMaxC$default(INSTANCE, s.getSecondaryPalette(), 0.0d, s.getIsDark() ? 90 : 98, 0.0d, 8, null);
        }
        if (s.getIsDark()) {
            return 80.0d;
        }
        return INSTANCE.tMaxC(s.getSecondaryPalette());
    }

    static final DynamicColor secondary$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve secondary$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(4.5d) : INSTANCE.getContrastCurve(7.0d);
    }

    static final ToneDeltaPair secondary$lambda$4(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return new ToneDeltaPair(colorSpec2025.secondaryContainer(), colorSpec2025.secondary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
        }
        return null;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondaryDim() {
        return new DynamicColor.Companion.Builder().setName("secondary_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda55
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.secondaryDim$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda66
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryDim$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda77
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryDim$lambda$3((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda81
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryDim$lambda$4(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette secondaryDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double secondaryDim$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getVariant() == Variant.NEUTRAL) {
            return 85.0d;
        }
        return Companion.tMaxC$default(INSTANCE, s.getSecondaryPalette(), 0.0d, 90.0d, 0.0d, 8, null);
    }

    static final DynamicColor secondaryDim$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve secondaryDim$lambda$3(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(4.5d);
    }

    static final ToneDeltaPair secondaryDim$lambda$4(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ToneDeltaPair(colorSpec2025.secondaryDim(), colorSpec2025.secondary(), 5.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSecondary() {
        return super.onSecondary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_secondary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda82
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondary$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondary$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda85
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondary$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onSecondary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final DynamicColor onSecondary$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? colorSpec2025.secondary() : colorSpec2025.secondaryDim();
    }

    static final ContrastCurve onSecondary$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(6.0d) : INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondaryContainer() {
        return super.secondaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("secondary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.secondaryContainer$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryContainer$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryContainer$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryContainer$lambda$4((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette secondaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double secondaryContainer$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            return 30.0d;
        }
        if (s.getVariant() == Variant.VIBRANT) {
            if (!s.getIsDark()) {
                return Companion.tMaxC$default(INSTANCE, s.getSecondaryPalette(), 84.0d, 90.0d, 0.0d, 8, null);
            }
            return INSTANCE.tMinC(s.getSecondaryPalette(), 30.0d, 40.0d);
        }
        if (s.getVariant() != Variant.EXPRESSIVE) {
            return s.getIsDark() ? 25.0d : 90.0d;
        }
        if (s.getIsDark()) {
            return 15.0d;
        }
        return Companion.tMaxC$default(INSTANCE, s.getSecondaryPalette(), 90.0d, 95.0d, 0.0d, 8, null);
    }

    static final DynamicColor secondaryContainer$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return null;
    }

    static final ToneDeltaPair secondaryContainer$lambda$3(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            return new ToneDeltaPair(colorSpec2025.secondaryContainer(), colorSpec2025.secondaryDim(), 10.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
        }
        return null;
    }

    static final ContrastCurve secondaryContainer$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE || s.getContrastLevel() <= 0.0d) {
            return null;
        }
        return INSTANCE.getContrastCurve(1.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSecondaryContainer() {
        return super.onSecondaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_secondary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda119
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda120
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondaryContainer$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda121
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondaryContainer$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onSecondaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final DynamicColor onSecondaryContainer$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.secondaryContainer();
    }

    static final ContrastCurve onSecondaryContainer$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(6.0d) : INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiary() {
        return super.tertiary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("tertiary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda46
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiary$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda47
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.tertiary$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda48
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiary$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiary$lambda$3((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda50
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiary$lambda$4(this.f$0, (DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette tertiary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double tertiary$lambda$1(DynamicScheme s) {
        int i;
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            if (s.getVariant() == Variant.TONAL_SPOT) {
                return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 0.0d, 90.0d, 0.0d, 8, null);
            }
            return INSTANCE.tMaxC(s.getTertiaryPalette());
        }
        if (s.getVariant() == Variant.EXPRESSIVE || s.getVariant() == Variant.VIBRANT) {
            if (s.getTertiaryPalette().getKeyColor().isCyan()) {
                i = 88;
            } else {
                i = s.getIsDark() ? 98 : 100;
            }
            return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 0.0d, i, 0.0d, 8, null);
        }
        if (s.getIsDark()) {
            return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 0.0d, 98.0d, 0.0d, 8, null);
        }
        return INSTANCE.tMaxC(s.getTertiaryPalette());
    }

    static final DynamicColor tertiary$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve tertiary$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(4.5d) : INSTANCE.getContrastCurve(7.0d);
    }

    static final ToneDeltaPair tertiary$lambda$4(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return new ToneDeltaPair(colorSpec2025.tertiaryContainer(), colorSpec2025.tertiary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
        }
        return null;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiaryDim() {
        return new DynamicColor.Companion.Builder().setName("tertiary_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda130
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda131
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.tertiaryDim$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda132
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryDim$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda133
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryDim$lambda$3((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda134
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryDim$lambda$4(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette tertiaryDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double tertiaryDim$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getVariant() == Variant.TONAL_SPOT) {
            return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 0.0d, 90.0d, 0.0d, 8, null);
        }
        return INSTANCE.tMaxC(s.getTertiaryPalette());
    }

    static final DynamicColor tertiaryDim$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve tertiaryDim$lambda$3(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(4.5d);
    }

    static final ToneDeltaPair tertiaryDim$lambda$4(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ToneDeltaPair(colorSpec2025.tertiaryDim(), colorSpec2025.tertiary(), 5.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onTertiary() {
        return super.onTertiary().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_tertiary").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiary$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiary$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiary$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onTertiary$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final DynamicColor onTertiary$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? colorSpec2025.tertiary() : colorSpec2025.tertiaryDim();
    }

    static final ContrastCurve onTertiary$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(6.0d) : INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiaryContainer() {
        return super.tertiaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("tertiary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.tertiaryContainer$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryContainer$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryContainer$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryContainer$lambda$4((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette tertiaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double tertiaryContainer$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            if (s.getVariant() == Variant.TONAL_SPOT) {
                return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 0.0d, 90.0d, 0.0d, 8, null);
            }
            return INSTANCE.tMaxC(s.getTertiaryPalette());
        }
        if (s.getVariant() == Variant.NEUTRAL) {
            if (s.getIsDark()) {
                return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 0.0d, 93.0d, 0.0d, 8, null);
            }
            return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 0.0d, 96.0d, 0.0d, 8, null);
        }
        int i = 93;
        if (s.getVariant() == Variant.TONAL_SPOT) {
            return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 0.0d, s.getIsDark() ? 93 : 100, 0.0d, 8, null);
        }
        if (s.getVariant() == Variant.EXPRESSIVE) {
            if (s.getTertiaryPalette().getKeyColor().isCyan()) {
                i = 88;
            } else if (!s.getIsDark()) {
                i = 100;
            }
            return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 75.0d, i, 0.0d, 8, null);
        }
        if (s.getIsDark()) {
            return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 0.0d, 93.0d, 0.0d, 8, null);
        }
        return Companion.tMaxC$default(INSTANCE, s.getTertiaryPalette(), 72.0d, 100.0d, 0.0d, 8, null);
    }

    static final DynamicColor tertiaryContainer$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return null;
    }

    static final ToneDeltaPair tertiaryContainer$lambda$3(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            return new ToneDeltaPair(colorSpec2025.tertiaryContainer(), colorSpec2025.tertiaryDim(), 10.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
        }
        return null;
    }

    static final ContrastCurve tertiaryContainer$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE || s.getContrastLevel() <= 0.0d) {
            return null;
        }
        return INSTANCE.getContrastCurve(1.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onTertiaryContainer() {
        return super.onTertiaryContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_tertiary_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda126
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiaryContainer$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda127
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiaryContainer$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda129
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiaryContainer$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onTertiaryContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final DynamicColor onTertiaryContainer$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.tertiaryContainer();
    }

    static final ContrastCurve onTertiaryContainer$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(6.0d) : INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor error() {
        return super.error().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("error").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda93
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.error$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda94
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.error$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda96
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.error$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.error$lambda$3((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda98
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.error$lambda$4(this.f$0, (DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette error$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette();
    }

    static final double error$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? INSTANCE.tMinC(s.getErrorPalette(), 0.0d, 98.0d) : INSTANCE.tMaxC(s.getErrorPalette());
        }
        return INSTANCE.tMinC(s.getErrorPalette());
    }

    static final DynamicColor error$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve error$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(4.5d) : INSTANCE.getContrastCurve(7.0d);
    }

    static final ToneDeltaPair error$lambda$4(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return new ToneDeltaPair(colorSpec2025.errorContainer(), colorSpec2025.error(), 5.0d, TonePolarity.RELATIVE_LIGHTER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
        }
        return null;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor errorDim() {
        return new DynamicColor.Companion.Builder().setName("error_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.errorDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.errorDim$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.errorDim$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.errorDim$lambda$3((DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.errorDim$lambda$4(this.f$0, (DynamicScheme) obj);
            }
        }).build();
    }

    static final TonalPalette errorDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette();
    }

    static final double errorDim$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return INSTANCE.tMinC(s.getErrorPalette());
    }

    static final DynamicColor errorDim$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.surfaceContainerHigh();
    }

    static final ContrastCurve errorDim$lambda$3(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(4.5d);
    }

    static final ToneDeltaPair errorDim$lambda$4(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ToneDeltaPair(colorSpec2025.errorDim(), colorSpec2025.error(), 5.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onError() {
        return super.onError().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_error").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda62
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onError$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda63
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onError$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda64
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onError$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onError$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette();
    }

    static final DynamicColor onError$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? colorSpec2025.error() : colorSpec2025.errorDim();
    }

    static final ContrastCurve onError$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(6.0d) : INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor errorContainer() {
        return super.errorContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("error_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.errorContainer$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda84
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.errorContainer$lambda$1((DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda95
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.errorContainer$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda106
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.errorContainer$lambda$3(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda117
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.errorContainer$lambda$4((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette errorContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette();
    }

    static final double errorContainer$lambda$1(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            return 30.0d;
        }
        if (!s.getIsDark()) {
            return Companion.tMaxC$default(INSTANCE, s.getErrorPalette(), 0.0d, 90.0d, 0.0d, 8, null);
        }
        return INSTANCE.tMinC(s.getErrorPalette(), 30.0d, 93.0d);
    }

    static final DynamicColor errorContainer$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return null;
    }

    static final ToneDeltaPair errorContainer$lambda$3(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.WATCH) {
            return new ToneDeltaPair(colorSpec2025.errorContainer(), colorSpec2025.errorDim(), 10.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.FARTHER, 16, null);
        }
        return null;
    }

    static final ContrastCurve errorContainer$lambda$4(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE || s.getContrastLevel() <= 0.0d) {
            return null;
        }
        return INSTANCE.getContrastCurve(1.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onErrorContainer() {
        return super.onErrorContainer().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_error_container").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda171
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onErrorContainer$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onErrorContainer$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onErrorContainer$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onErrorContainer$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getErrorPalette();
    }

    static final DynamicColor onErrorContainer$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.errorContainer();
    }

    static final ContrastCurve onErrorContainer$lambda$2(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPlatform() == DynamicScheme.Platform.PHONE ? INSTANCE.getContrastCurve(4.5d) : INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primaryFixed() {
        return super.primaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("primary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda103
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda104
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.primaryFixed$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda105
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryFixed$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda107
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryFixed$lambda$3((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette primaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double primaryFixed$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2025.primaryContainer().getTone(DynamicScheme.INSTANCE.from(s, false, 0.0d));
    }

    static final DynamicColor primaryFixed$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return null;
    }

    static final ContrastCurve primaryFixed$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE || s.getContrastLevel() <= 0.0d) {
            return null;
        }
        return INSTANCE.getContrastCurve(1.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor primaryFixedDim() {
        return super.primaryFixedDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("primary_fixed_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda54
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryFixedDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda56
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.primaryFixedDim$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setIsBackground(true).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.primaryFixedDim$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette primaryFixedDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final double primaryFixedDim$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2025.primaryFixed().getTone(s);
    }

    static final ToneDeltaPair primaryFixedDim$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ToneDeltaPair(colorSpec2025.primaryFixedDim(), colorSpec2025.primaryFixed(), 5.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.EXACT, 16, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onPrimaryFixed() {
        return super.onPrimaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_primary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda151
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda152
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimaryFixed$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda153
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimaryFixed$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onPrimaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final DynamicColor onPrimaryFixed$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.primaryFixedDim();
    }

    static final ContrastCurve onPrimaryFixed$lambda$2(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onPrimaryFixedVariant() {
        return super.onPrimaryFixedVariant().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_primary_fixed_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimaryFixedVariant$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimaryFixedVariant$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onPrimaryFixedVariant$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onPrimaryFixedVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getPrimaryPalette();
    }

    static final DynamicColor onPrimaryFixedVariant$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.primaryFixedDim();
    }

    static final ContrastCurve onPrimaryFixedVariant$lambda$2(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(4.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondaryFixed() {
        return super.secondaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("secondary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda58
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda59
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.secondaryFixed$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda60
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryFixed$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda61
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryFixed$lambda$3((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette secondaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double secondaryFixed$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2025.secondaryContainer().getTone(DynamicScheme.INSTANCE.from(s, false, 0.0d));
    }

    static final DynamicColor secondaryFixed$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return null;
    }

    static final ContrastCurve secondaryFixed$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE || s.getContrastLevel() <= 0.0d) {
            return null;
        }
        return INSTANCE.getContrastCurve(1.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor secondaryFixedDim() {
        return super.secondaryFixedDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("secondary_fixed_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda51
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryFixedDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda52
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.secondaryFixedDim$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setIsBackground(true).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda53
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.secondaryFixedDim$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette secondaryFixedDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final double secondaryFixedDim$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2025.secondaryFixed().getTone(s);
    }

    static final ToneDeltaPair secondaryFixedDim$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ToneDeltaPair(colorSpec2025.secondaryFixedDim(), colorSpec2025.secondaryFixed(), 5.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.EXACT, 16, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSecondaryFixed() {
        return super.onSecondaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_secondary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda78
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda79
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondaryFixed$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda80
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondaryFixed$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onSecondaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final DynamicColor onSecondaryFixed$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.secondaryFixedDim();
    }

    static final ContrastCurve onSecondaryFixed$lambda$2(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onSecondaryFixedVariant() {
        return super.onSecondaryFixedVariant().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_secondary_fixed_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda168
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondaryFixedVariant$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda169
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondaryFixedVariant$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda170
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onSecondaryFixedVariant$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onSecondaryFixedVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSecondaryPalette();
    }

    static final DynamicColor onSecondaryFixedVariant$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.secondaryFixedDim();
    }

    static final ContrastCurve onSecondaryFixedVariant$lambda$2(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(4.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiaryFixed() {
        return super.tertiaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("tertiary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda122
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda123
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.tertiaryFixed$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setIsBackground(true).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda124
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryFixed$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda125
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryFixed$lambda$3((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette tertiaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double tertiaryFixed$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2025.tertiaryContainer().getTone(DynamicScheme.INSTANCE.from(s, false, 0.0d));
    }

    static final DynamicColor tertiaryFixed$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() == DynamicScheme.Platform.PHONE) {
            return s.getIsDark() ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
        }
        return null;
    }

    static final ContrastCurve tertiaryFixed$lambda$3(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getPlatform() != DynamicScheme.Platform.PHONE || s.getContrastLevel() <= 0.0d) {
            return null;
        }
        return INSTANCE.getContrastCurve(1.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor tertiaryFixedDim() {
        return super.tertiaryFixedDim().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("tertiary_fixed_dim").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryFixedDim$lambda$0((DynamicScheme) obj);
            }
        }).setTone(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Double.valueOf(ColorSpec2025.tertiaryFixedDim$lambda$1(this.f$0, (DynamicScheme) obj));
            }
        }).setIsBackground(true).setToneDeltaPair(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.tertiaryFixedDim$lambda$2(this.f$0, (DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette tertiaryFixedDim$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final double tertiaryFixedDim$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return colorSpec2025.tertiaryFixed().getTone(s);
    }

    static final ToneDeltaPair tertiaryFixedDim$lambda$2(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ToneDeltaPair(colorSpec2025.tertiaryFixedDim(), colorSpec2025.tertiaryFixed(), 5.0d, TonePolarity.DARKER, false, ToneDeltaPair.DeltaConstraint.EXACT, 16, null);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onTertiaryFixed() {
        return super.onTertiaryFixed().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_tertiary_fixed").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiaryFixed$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiaryFixed$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiaryFixed$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onTertiaryFixed$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final DynamicColor onTertiaryFixed$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.tertiaryFixedDim();
    }

    static final ContrastCurve onTertiaryFixed$lambda$2(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(7.0d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor onTertiaryFixedVariant() {
        return super.onTertiaryFixedVariant().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, new DynamicColor.Companion.Builder().setName("on_tertiary_fixed_variant").setPalette(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda74
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiaryFixedVariant$lambda$0((DynamicScheme) obj);
            }
        }).setBackground(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda75
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiaryFixedVariant$lambda$1(this.f$0, (DynamicScheme) obj);
            }
        }).setContrastCurve(new Function1() { // from class: com.materialkolor.dynamiccolor.ColorSpec2025$$ExternalSyntheticLambda76
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorSpec2025.onTertiaryFixedVariant$lambda$2((DynamicScheme) obj);
            }
        }).build()).build();
    }

    static final TonalPalette onTertiaryFixedVariant$lambda$0(DynamicScheme s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTertiaryPalette();
    }

    static final DynamicColor onTertiaryFixedVariant$lambda$1(ColorSpec2025 colorSpec2025, DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return colorSpec2025.tertiaryFixedDim();
    }

    static final ContrastCurve onTertiaryFixedVariant$lambda$2(DynamicScheme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getContrastCurve(4.5d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor controlActivated() {
        return super.controlActivated().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, primaryContainer().toBuilder().setName("control_activated").build()).build();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor controlNormal() {
        return super.controlNormal().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, onSurfaceVariant().toBuilder().setName("control_normal").build()).build();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public DynamicColor textPrimaryInverse() {
        return super.textPrimaryInverse().toBuilder().extendSpecVersion(ColorSpec.SpecVersion.SPEC_2025, inverseOnSurface().toBuilder().setName("text_primary_inverse").build()).build();
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public Hct getHct(DynamicScheme scheme, DynamicColor color) {
        Double dInvoke;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(color, "color");
        TonalPalette tonalPaletteInvoke = color.getPalette().invoke(scheme);
        double tone = getTone(scheme, color);
        double hue = tonalPaletteInvoke.getHue();
        Function1<DynamicScheme, Double> chromaMultiplier = color.getChromaMultiplier();
        if (chromaMultiplier == null || (dInvoke = chromaMultiplier.invoke(scheme)) == null) {
            dInvoke = 1;
        }
        return Hct.INSTANCE.from(hue, tonalPaletteInvoke.getChroma() * dInvoke.doubleValue(), tone);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public double getTone(DynamicScheme scheme, DynamicColor color) {
        DynamicColor dynamicColorInvoke;
        double dCoerceIn;
        ContrastCurve contrastCurveInvoke;
        DynamicColor dynamicColorInvoke2;
        double delta;
        double dCoerceIn2;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(color, "color");
        Function1<DynamicScheme, ToneDeltaPair> toneDeltaPair = color.getToneDeltaPair();
        ToneDeltaPair toneDeltaPairInvoke = toneDeltaPair != null ? toneDeltaPair.invoke(scheme) : null;
        if (toneDeltaPairInvoke != null) {
            DynamicColor roleA = toneDeltaPairInvoke.getRoleA();
            DynamicColor roleB = toneDeltaPairInvoke.getRoleB();
            TonePolarity polarity = toneDeltaPairInvoke.getPolarity();
            ToneDeltaPair.DeltaConstraint deltaConstraint = toneDeltaPairInvoke.getDeltaConstraint();
            if (polarity == TonePolarity.DARKER || ((polarity == TonePolarity.RELATIVE_LIGHTER && scheme.getIsDark()) || (polarity == TonePolarity.RELATIVE_DARKER && !scheme.getIsDark()))) {
                delta = -toneDeltaPairInvoke.getDelta();
            } else {
                delta = toneDeltaPairInvoke.getDelta();
            }
            boolean zAreEqual = Intrinsics.areEqual(color.getName(), roleA.getName());
            DynamicColor dynamicColor = zAreEqual ? roleA : roleB;
            if (zAreEqual) {
                roleA = roleB;
            }
            double dDoubleValue = dynamicColor.getTone().invoke(scheme).doubleValue();
            double tone = roleA.getTone(scheme);
            double d = delta * ((double) (zAreEqual ? 1 : -1));
            int i = WhenMappings.$EnumSwitchMapping$0[deltaConstraint.ordinal()];
            if (i == 1) {
                dCoerceIn2 = RangesKt.coerceIn(tone + d, 0.0d, 100.0d);
            } else if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (d > 0.0d) {
                    dCoerceIn2 = RangesKt.coerceIn(dDoubleValue, tone + d, 100.0d);
                } else {
                    dCoerceIn2 = RangesKt.coerceIn(dDoubleValue, 0.0d, tone + d);
                }
            } else if (d > 0.0d) {
                dCoerceIn2 = RangesKt.coerceIn(RangesKt.coerceIn(dDoubleValue, tone, tone + d), 0.0d, 100.0d);
            } else {
                dCoerceIn2 = RangesKt.coerceIn(RangesKt.coerceIn(dDoubleValue, tone + d, tone), 0.0d, 100.0d);
            }
            if (color.getBackground() != null && color.getContrastCurve() != null) {
                DynamicColor dynamicColorInvoke3 = color.getBackground().invoke(scheme);
                ContrastCurve contrastCurveInvoke2 = color.getContrastCurve().invoke(scheme);
                if (dynamicColorInvoke3 != null && contrastCurveInvoke2 != null) {
                    double tone2 = dynamicColorInvoke3.getTone(scheme);
                    double d2 = contrastCurveInvoke2.get(scheme.getContrastLevel());
                    if (Contrast.INSTANCE.ratioOfTones(tone2, dCoerceIn2) < d2 || scheme.getContrastLevel() < 0.0d) {
                        dCoerceIn2 = DynamicColor.INSTANCE.foregroundTone(tone2, d2);
                    }
                }
            }
            double d3 = dCoerceIn2;
            if (!color.getIsBackground() || StringsKt.endsWith$default(color.getName(), "_fixed_dim", false, 2, (Object) null)) {
                return d3;
            }
            if (d3 >= 57.0d) {
                return RangesKt.coerceIn(d3, 65.0d, 100.0d);
            }
            return RangesKt.coerceIn(d3, 0.0d, 49.0d);
        }
        double dDoubleValue2 = color.getTone().invoke(scheme).doubleValue();
        Function1<DynamicScheme, DynamicColor> background = color.getBackground();
        Double dValueOf = (background == null || (dynamicColorInvoke2 = background.invoke(scheme)) == null) ? null : Double.valueOf(dynamicColorInvoke2.getTone(scheme));
        Function1<DynamicScheme, ContrastCurve> contrastCurve = color.getContrastCurve();
        Double dValueOf2 = (contrastCurve == null || (contrastCurveInvoke = contrastCurve.invoke(scheme)) == null) ? null : Double.valueOf(contrastCurveInvoke.get(scheme.getContrastLevel()));
        if (dValueOf == null || dValueOf2 == null) {
            return dDoubleValue2;
        }
        if (Contrast.INSTANCE.ratioOfTones(dValueOf.doubleValue(), dDoubleValue2) < dValueOf2.doubleValue() || scheme.getContrastLevel() < 0.0d) {
            dDoubleValue2 = DynamicColor.INSTANCE.foregroundTone(dValueOf.doubleValue(), dValueOf2.doubleValue());
        }
        double d4 = dDoubleValue2;
        if (color.getIsBackground() && !StringsKt.endsWith$default(color.getName(), "_fixed_dim", false, 2, (Object) null)) {
            if (d4 >= 57.0d) {
                dCoerceIn = RangesKt.coerceIn(d4, 65.0d, 100.0d);
            } else {
                dCoerceIn = RangesKt.coerceIn(d4, 0.0d, 49.0d);
            }
            d4 = dCoerceIn;
        }
        double d5 = d4;
        Function1<DynamicScheme, DynamicColor> secondBackground = color.getSecondBackground();
        if (secondBackground != null && (dynamicColorInvoke = secondBackground.invoke(scheme)) != null) {
            double tone3 = dynamicColorInvoke.getTone(scheme);
            double dMax = Math.max(dValueOf.doubleValue(), tone3);
            double dMin = Math.min(dValueOf.doubleValue(), tone3);
            if (Contrast.INSTANCE.ratioOfTones(dMax, d5) < dValueOf2.doubleValue() || Contrast.INSTANCE.ratioOfTones(dMin, d5) < dValueOf2.doubleValue()) {
                double dLighter = Contrast.INSTANCE.lighter(dMax, dValueOf2.doubleValue());
                double dDarker = Contrast.INSTANCE.darker(dMin, dValueOf2.doubleValue());
                ArrayList arrayList = new ArrayList();
                if (dLighter != -1.0d) {
                    arrayList.add(Double.valueOf(dLighter));
                }
                if (dDarker != -1.0d) {
                    arrayList.add(Double.valueOf(dDarker));
                }
                if (DynamicColor.INSTANCE.tonePrefersLightForeground(dValueOf.doubleValue()) || DynamicColor.INSTANCE.tonePrefersLightForeground(tone3)) {
                    if (dLighter < r10) {
                        return 100.0d;
                    }
                    return dLighter;
                }
                if (arrayList.size() == 1) {
                    return ((Number) CollectionsKt.first((List) arrayList)).doubleValue();
                }
                if (dDarker < r10) {
                    return 0;
                }
                return dDarker;
            }
        }
        return d5;
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getPrimaryPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        double d;
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$1[variant.ordinal()];
        if (i == 1) {
            TonalPalette.Companion companion = TonalPalette.INSTANCE;
            double hue = sourceColorHct.getHue();
            double d2 = 12.0d;
            if (platform == DynamicScheme.Platform.PHONE) {
                if (!sourceColorHct.isBlue()) {
                    d2 = 8.0d;
                }
            } else if (sourceColorHct.isBlue()) {
                d2 = 16.0d;
            }
            return companion.fromHueAndChroma(hue, d2);
        }
        if (i == 2) {
            return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), (platform == DynamicScheme.Platform.PHONE && isDark) ? 26.0d : 32.0d);
        }
        if (i != 3) {
            if (i == 4) {
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), platform == DynamicScheme.Platform.PHONE ? 74.0d : 56.0d);
            }
            return super.getPrimaryPalette(variant, sourceColorHct, isDark, platform, contrastLevel);
        }
        TonalPalette.Companion companion2 = TonalPalette.INSTANCE;
        double hue2 = sourceColorHct.getHue();
        if (platform == DynamicScheme.Platform.PHONE) {
            d = isDark ? 36.0d : 48.0d;
        } else {
            d = 40.0d;
        }
        return companion2.fromHueAndChroma(hue2, d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getSecondaryPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$1[variant.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), 16.0d);
            }
            if (i == 3) {
                return TonalPalette.INSTANCE.fromHueAndChroma(DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 105.0d, 140.0d, 204.0d, 253.0d, 278.0d, 300.0d, 333.0d, 360.0d}, new double[]{-160.0d, 155.0d, -100.0d, 96.0d, -96.0d, -156.0d, -165.0d, -160.0d}), (platform == DynamicScheme.Platform.PHONE && isDark) ? 16.0d : 24.0d);
            }
            if (i == 4) {
                return TonalPalette.INSTANCE.fromHueAndChroma(DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d}), platform == DynamicScheme.Platform.PHONE ? 56.0d : 36.0d);
            }
            return super.getSecondaryPalette(variant, sourceColorHct, isDark, platform, contrastLevel);
        }
        TonalPalette.Companion companion = TonalPalette.INSTANCE;
        double hue = sourceColorHct.getHue();
        double d = 6.0d;
        if (platform == DynamicScheme.Platform.PHONE) {
            if (!sourceColorHct.isBlue()) {
                d = 4.0d;
            }
        } else if (sourceColorHct.isBlue()) {
            d = 10.0d;
        }
        return companion.fromHueAndChroma(hue, d);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getTertiaryPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$1[variant.ordinal()];
        if (i == 1) {
            return TonalPalette.INSTANCE.fromHueAndChroma(DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 38.0d, 105.0d, 161.0d, 204.0d, 278.0d, 333.0d, 360.0d}, new double[]{-32.0d, 26.0d, 10.0d, -39.0d, 24.0d, -15.0d, -32.0d}), platform == DynamicScheme.Platform.PHONE ? 20.0d : 36.0d);
        }
        if (i == 2) {
            return TonalPalette.INSTANCE.fromHueAndChroma(DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 20.0d, 71.0d, 161.0d, 333.0d, 360.0d}, new double[]{-40.0d, 48.0d, -32.0d, 40.0d, -32.0d}), platform == DynamicScheme.Platform.PHONE ? 28.0d : 32.0d);
        }
        if (i == 3) {
            return TonalPalette.INSTANCE.fromHueAndChroma(DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 105.0d, 140.0d, 204.0d, 253.0d, 278.0d, 300.0d, 333.0d, 360.0d}, new double[]{-165.0d, 160.0d, -105.0d, 101.0d, -101.0d, -160.0d, -170.0d, -165.0d}), 48.0d);
        }
        if (i == 4) {
            return TonalPalette.INSTANCE.fromHueAndChroma(DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 38.0d, 71.0d, 105.0d, 140.0d, 161.0d, 253.0d, 333.0d, 360.0d}, new double[]{-72.0d, 35.0d, 24.0d, -24.0d, 62.0d, 50.0d, 62.0d, -72.0d}), 56.0d);
        }
        return super.getTertiaryPalette(variant, sourceColorHct, isDark, platform, contrastLevel);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getNeutralPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$1[variant.ordinal()];
        if (i == 1) {
            return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), platform == DynamicScheme.Platform.PHONE ? 1.4d : 6.0d);
        }
        if (i == 2) {
            return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), platform == DynamicScheme.Platform.PHONE ? 5.0d : 10.0d);
        }
        if (i == 3) {
            TonalPalette.Companion companion = TonalPalette.INSTANCE;
            Companion companion2 = INSTANCE;
            return companion.fromHueAndChroma(companion2.getExpressiveNeutralHue(sourceColorHct), companion2.getExpressiveNeutralChroma(sourceColorHct, isDark, platform));
        }
        if (i == 4) {
            TonalPalette.Companion companion3 = TonalPalette.INSTANCE;
            Companion companion4 = INSTANCE;
            return companion3.fromHueAndChroma(companion4.getVibrantNeutralHue(sourceColorHct), companion4.getVibrantNeutralChroma(sourceColorHct, platform));
        }
        return super.getNeutralPalette(variant, sourceColorHct, isDark, platform, contrastLevel);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getNeutralVariantPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$1[variant.ordinal()];
        if (i == 1) {
            return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), (platform == DynamicScheme.Platform.PHONE ? 1.4d : 6.0d) * 2.2d);
        }
        if (i == 2) {
            return TonalPalette.INSTANCE.fromHueAndChroma(sourceColorHct.getHue(), (platform == DynamicScheme.Platform.PHONE ? 5.0d : 10.0d) * 1.7d);
        }
        if (i == 3) {
            Companion companion = INSTANCE;
            double expressiveNeutralHue = companion.getExpressiveNeutralHue(sourceColorHct);
            return TonalPalette.INSTANCE.fromHueAndChroma(expressiveNeutralHue, companion.getExpressiveNeutralChroma(sourceColorHct, isDark, platform) * (RangesKt.rangeUntil(105.0d, 125.0d).contains(Double.valueOf(expressiveNeutralHue)) ? 1.6d : 2.3d));
        }
        if (i == 4) {
            Companion companion2 = INSTANCE;
            return TonalPalette.INSTANCE.fromHueAndChroma(companion2.getVibrantNeutralHue(sourceColorHct), companion2.getVibrantNeutralChroma(sourceColorHct, platform) * 1.29d);
        }
        return super.getNeutralVariantPalette(variant, sourceColorHct, isDark, platform, contrastLevel);
    }

    @Override // com.materialkolor.dynamiccolor.ColorSpec2021, com.materialkolor.dynamiccolor.ColorSpec
    public TonalPalette getErrorPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(platform, "platform");
        double piecewiseValue = DynamicScheme.INSTANCE.getPiecewiseValue(sourceColorHct, new double[]{0.0d, 3.0d, 13.0d, 23.0d, 33.0d, 43.0d, 153.0d, 273.0d, 360.0d}, new double[]{12.0d, 22.0d, 32.0d, 12.0d, 22.0d, 32.0d, 22.0d, 12.0d});
        int i = WhenMappings.$EnumSwitchMapping$1[variant.ordinal()];
        if (i == 1) {
            return TonalPalette.INSTANCE.fromHueAndChroma(piecewiseValue, platform == DynamicScheme.Platform.PHONE ? 50.0d : 40.0d);
        }
        if (i == 2) {
            return TonalPalette.INSTANCE.fromHueAndChroma(piecewiseValue, platform != DynamicScheme.Platform.PHONE ? 48.0d : 60.0d);
        }
        if (i == 3) {
            return TonalPalette.INSTANCE.fromHueAndChroma(piecewiseValue, platform == DynamicScheme.Platform.PHONE ? 64.0d : 48.0d);
        }
        if (i == 4) {
            return TonalPalette.INSTANCE.fromHueAndChroma(piecewiseValue, platform == DynamicScheme.Platform.PHONE ? 80.0d : 60.0d);
        }
        return super.getErrorPalette(variant, sourceColorHct, isDark, platform, contrastLevel);
    }

    /* JADX INFO: compiled from: ColorSpec2025.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0002J*\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002¨\u0006\u001e"}, d2 = {"Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;", "", "<init>", "()V", "findBestToneForChroma", "", "hue", "chroma", "tone", "byDecreasingTone", "", "tMaxC", "palette", "Lcom/materialkolor/palettes/TonalPalette;", "lowerBound", "upperBound", "chromaMultiplier", "tMinC", "getContrastCurve", "Lcom/materialkolor/dynamiccolor/ContrastCurve;", "defaultContrast", "getExpressiveNeutralHue", "sourceColorHct", "Lcom/materialkolor/hct/Hct;", "getExpressiveNeutralChroma", "isDark", "platform", "Lcom/materialkolor/scheme/DynamicScheme$Platform;", "getVibrantNeutralHue", "getVibrantNeutralChroma", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final double findBestToneForChroma(double hue, double chroma, double tone, boolean byDecreasingTone) {
            double d;
            Hct hctFrom = Hct.INSTANCE.from(hue, chroma, tone);
            double d2 = tone;
            loop0: while (true) {
                d = d2;
                while (hctFrom.getChroma() < chroma && 0.0d <= d2 && d2 <= 100.0d) {
                    double d3 = d2 + (byDecreasingTone ? -1.0d : 1.0d);
                    Hct hctFrom2 = Hct.INSTANCE.from(hue, chroma, d3);
                    if (hctFrom.getChroma() < hctFrom2.getChroma()) {
                        hctFrom = hctFrom2;
                        d2 = d3;
                    } else {
                        d2 = d3;
                    }
                }
                break loop0;
            }
            return d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double tMaxC(TonalPalette palette) {
            return tMaxC$default(this, palette, 0.0d, 100.0d, 0.0d, 8, null);
        }

        static /* synthetic */ double tMaxC$default(Companion companion, TonalPalette tonalPalette, double d, double d2, double d3, int i, Object obj) {
            return companion.tMaxC(tonalPalette, d, d2, (i & 8) != 0 ? 1.0d : d3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double tMaxC(TonalPalette palette, double lowerBound, double upperBound, double chromaMultiplier) {
            return RangesKt.coerceIn(findBestToneForChroma(palette.getHue(), palette.getChroma() * chromaMultiplier, 100.0d, true), lowerBound, upperBound);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double tMinC(TonalPalette palette) {
            return tMinC(palette, 0.0d, 100.0d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double tMinC(TonalPalette palette, double lowerBound, double upperBound) {
            return RangesKt.coerceIn(findBestToneForChroma(palette.getHue(), palette.getChroma(), 0.0d, false), lowerBound, upperBound);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ContrastCurve getContrastCurve(double defaultContrast) {
            if (defaultContrast == 1.5d) {
                return new ContrastCurve(1.5d, 1.5d, 3.0d, 5.5d);
            }
            if (defaultContrast == 3.0d) {
                return new ContrastCurve(3.0d, 3.0d, 4.5d, 7.0d);
            }
            if (defaultContrast == 4.5d) {
                return new ContrastCurve(4.5d, 4.5d, 7.0d, 11.0d);
            }
            if (defaultContrast == 6.0d) {
                return new ContrastCurve(6.0d, 6.0d, 7.0d, 11.0d);
            }
            if (defaultContrast == 7.0d) {
                return new ContrastCurve(7.0d, 7.0d, 11.0d, 21.0d);
            }
            if (defaultContrast == 9.0d) {
                return new ContrastCurve(9.0d, 9.0d, 11.0d, 21.0d);
            }
            if (defaultContrast == 11.0d) {
                return new ContrastCurve(11.0d, 11.0d, 21.0d, 21.0d);
            }
            if (defaultContrast == 21.0d) {
                return new ContrastCurve(21.0d, 21.0d, 21.0d, 21.0d);
            }
            return new ContrastCurve(defaultContrast, defaultContrast, 7.0d, 21.0d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double getExpressiveNeutralHue(Hct sourceColorHct) {
            return DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 71.0d, 124.0d, 253.0d, 278.0d, 300.0d, 360.0d}, new double[]{10.0d, 0.0d, 10.0d, 0.0d, 10.0d, 0.0d});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double getExpressiveNeutralChroma(Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform) {
            int i;
            double expressiveNeutralHue = getExpressiveNeutralHue(sourceColorHct);
            if (platform != DynamicScheme.Platform.PHONE) {
                i = 12;
            } else if (isDark) {
                i = Hct.INSTANCE.isYellow(expressiveNeutralHue) ? 6 : 14;
            } else {
                i = 18;
            }
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double getVibrantNeutralHue(Hct sourceColorHct) {
            return DynamicScheme.INSTANCE.getRotatedHue(sourceColorHct, new double[]{0.0d, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double getVibrantNeutralChroma(Hct sourceColorHct, DynamicScheme.Platform platform) {
            double vibrantNeutralHue = getVibrantNeutralHue(sourceColorHct);
            int i = 28;
            if (platform != DynamicScheme.Platform.PHONE && !Hct.INSTANCE.isBlue(vibrantNeutralHue)) {
                i = 20;
            }
            return i;
        }
    }
}
