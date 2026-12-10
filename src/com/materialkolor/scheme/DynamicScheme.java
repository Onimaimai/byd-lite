package com.materialkolor.scheme;

import com.materialkolor.dynamiccolor.ColorSpec;
import com.materialkolor.dynamiccolor.DynamicColor;
import com.materialkolor.dynamiccolor.MaterialDynamicColors;
import com.materialkolor.hct.Hct;
import com.materialkolor.palettes.TonalPalette;
import com.materialkolor.utils.MathUtils;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicScheme.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0003\b\u0080\u0001\b\u0016\u0018\u0000 ±\u00012\u00020\u0001:\u0004°\u0001±\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016Bo\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0017J\u000e\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020-2\u0006\u00101\u001a\u000202R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010,\u001a\u00020-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u00104\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b5\u0010/R\u0011\u00106\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b7\u0010/R\u0011\u00108\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b9\u0010/R\u0011\u0010:\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b;\u0010/R\u0011\u0010<\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b=\u0010/R\u0011\u0010>\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b?\u0010/R\u0011\u0010@\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bA\u0010/R\u0011\u0010B\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bC\u0010/R\u0011\u0010D\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bE\u0010/R\u0011\u0010F\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bG\u0010/R\u0011\u0010H\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bI\u0010/R\u0011\u0010J\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bK\u0010/R\u0011\u0010L\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bM\u0010/R\u0011\u0010N\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bO\u0010/R\u0011\u0010P\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bQ\u0010/R\u0011\u0010R\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bS\u0010/R\u0011\u0010T\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bU\u0010/R\u0011\u0010V\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bW\u0010/R\u0011\u0010X\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bY\u0010/R\u0011\u0010Z\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b[\u0010/R\u0011\u0010\\\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b]\u0010/R\u0011\u0010^\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b_\u0010/R\u0011\u0010`\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\ba\u0010/R\u0011\u0010b\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bc\u0010/R\u0011\u0010d\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\be\u0010/R\u0011\u0010f\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bg\u0010/R\u0011\u0010h\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bi\u0010/R\u0011\u0010j\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bk\u0010/R\u0011\u0010l\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bm\u0010/R\u0011\u0010n\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bo\u0010/R\u0011\u0010p\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bq\u0010/R\u0011\u0010r\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bs\u0010/R\u0011\u0010t\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bu\u0010/R\u0011\u0010v\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\bw\u0010/R\u0011\u0010x\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\by\u0010/R\u0011\u0010z\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b{\u0010/R\u0011\u0010|\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b}\u0010/R\u0011\u0010~\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b\u007f\u0010/R\u0013\u0010\u0080\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010/R\u0013\u0010\u0082\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010/R\u0013\u0010\u0084\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010/R\u0013\u0010\u0086\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010/R\u0013\u0010\u0088\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010/R\u0013\u0010\u008a\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010/R\u0013\u0010\u008c\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010/R\u0013\u0010\u008e\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010/R\u0013\u0010\u0090\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010/R\u0013\u0010\u0092\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010/R\u0013\u0010\u0094\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010/R\u0013\u0010\u0096\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010/R\u0013\u0010\u0098\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010/R\u0013\u0010\u009a\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010/R\u0013\u0010\u009c\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010/R\u0013\u0010\u009e\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010/R\u0013\u0010 \u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010/R\u0013\u0010¢\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b£\u0001\u0010/R\u0013\u0010¤\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010/R\u0013\u0010¦\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b§\u0001\u0010/R\u0013\u0010¨\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b©\u0001\u0010/R\u0013\u0010ª\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b«\u0001\u0010/R\u0013\u0010¬\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010/R\u0013\u0010®\u0001\u001a\u00020-8F¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010/¨\u0006²\u0001"}, d2 = {"Lcom/materialkolor/scheme/DynamicScheme;", "", "sourceColorHct", "Lcom/materialkolor/hct/Hct;", "variant", "Lcom/materialkolor/scheme/Variant;", "isDark", "", "contrastLevel", "", "primaryPalette", "Lcom/materialkolor/palettes/TonalPalette;", "secondaryPalette", "tertiaryPalette", "neutralPalette", "neutralVariantPalette", "platform", "Lcom/materialkolor/scheme/DynamicScheme$Platform;", "specVersion", "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "errorPalette", "<init>", "(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;)V", "(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;)V", "getSourceColorHct", "()Lcom/materialkolor/hct/Hct;", "getVariant", "()Lcom/materialkolor/scheme/Variant;", "()Z", "getContrastLevel", "()D", "getPrimaryPalette", "()Lcom/materialkolor/palettes/TonalPalette;", "getSecondaryPalette", "getTertiaryPalette", "getNeutralPalette", "getNeutralVariantPalette", "getPlatform", "()Lcom/materialkolor/scheme/DynamicScheme$Platform;", "getErrorPalette", "getSpecVersion", "()Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "materialColors", "Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;", "sourceColorArgb", "", "getSourceColorArgb", "()I", "getHct", "dynamicColor", "Lcom/materialkolor/dynamiccolor/DynamicColor;", "getArgb", "primaryPaletteKeyColor", "getPrimaryPaletteKeyColor", "secondaryPaletteKeyColor", "getSecondaryPaletteKeyColor", "tertiaryPaletteKeyColor", "getTertiaryPaletteKeyColor", "neutralPaletteKeyColor", "getNeutralPaletteKeyColor", "neutralVariantPaletteKeyColor", "getNeutralVariantPaletteKeyColor", "background", "getBackground", "onBackground", "getOnBackground", "surface", "getSurface", "surfaceDim", "getSurfaceDim", "surfaceBright", "getSurfaceBright", "surfaceContainerLowest", "getSurfaceContainerLowest", "surfaceContainerLow", "getSurfaceContainerLow", "surfaceContainer", "getSurfaceContainer", "surfaceContainerHigh", "getSurfaceContainerHigh", "surfaceContainerHighest", "getSurfaceContainerHighest", "onSurface", "getOnSurface", "surfaceVariant", "getSurfaceVariant", "onSurfaceVariant", "getOnSurfaceVariant", "inverseSurface", "getInverseSurface", "inverseOnSurface", "getInverseOnSurface", "outline", "getOutline", "outlineVariant", "getOutlineVariant", "shadow", "getShadow", "scrim", "getScrim", "surfaceTint", "getSurfaceTint", "primary", "getPrimary", "onPrimary", "getOnPrimary", "primaryContainer", "getPrimaryContainer", "onPrimaryContainer", "getOnPrimaryContainer", "inversePrimary", "getInversePrimary", "secondary", "getSecondary", "onSecondary", "getOnSecondary", "secondaryContainer", "getSecondaryContainer", "onSecondaryContainer", "getOnSecondaryContainer", "tertiary", "getTertiary", "onTertiary", "getOnTertiary", "tertiaryContainer", "getTertiaryContainer", "onTertiaryContainer", "getOnTertiaryContainer", "error", "getError", "onError", "getOnError", "errorContainer", "getErrorContainer", "onErrorContainer", "getOnErrorContainer", "primaryFixed", "getPrimaryFixed", "primaryFixedDim", "getPrimaryFixedDim", "onPrimaryFixed", "getOnPrimaryFixed", "onPrimaryFixedVariant", "getOnPrimaryFixedVariant", "secondaryFixed", "getSecondaryFixed", "secondaryFixedDim", "getSecondaryFixedDim", "onSecondaryFixed", "getOnSecondaryFixed", "onSecondaryFixedVariant", "getOnSecondaryFixedVariant", "tertiaryFixed", "getTertiaryFixed", "tertiaryFixedDim", "getTertiaryFixedDim", "onTertiaryFixed", "getOnTertiaryFixed", "onTertiaryFixedVariant", "getOnTertiaryFixedVariant", "controlActivated", "getControlActivated", "controlNormal", "getControlNormal", "controlHighlight", "getControlHighlight", "textPrimaryInverse", "getTextPrimaryInverse", "textSecondaryAndTertiaryInverse", "getTextSecondaryAndTertiaryInverse", "textPrimaryInverseDisableOnly", "getTextPrimaryInverseDisableOnly", "textSecondaryAndTertiaryInverseDisabled", "getTextSecondaryAndTertiaryInverseDisabled", "textHintInverse", "getTextHintInverse", "Platform", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DynamicScheme {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double contrastLevel;
    private final TonalPalette errorPalette;
    private final boolean isDark;
    private final MaterialDynamicColors materialColors;
    private final TonalPalette neutralPalette;
    private final TonalPalette neutralVariantPalette;
    private final Platform platform;
    private final TonalPalette primaryPalette;
    private final TonalPalette secondaryPalette;
    private final int sourceColorArgb;
    private final Hct sourceColorHct;
    private final ColorSpec.SpecVersion specVersion;
    private final TonalPalette tertiaryPalette;
    private final Variant variant;

    public DynamicScheme(Hct sourceColorHct, Variant variant, boolean z, double d, TonalPalette primaryPalette, TonalPalette secondaryPalette, TonalPalette tertiaryPalette, TonalPalette neutralPalette, TonalPalette neutralVariantPalette, Platform platform, ColorSpec.SpecVersion specVersion, TonalPalette errorPalette) {
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(primaryPalette, "primaryPalette");
        Intrinsics.checkNotNullParameter(secondaryPalette, "secondaryPalette");
        Intrinsics.checkNotNullParameter(tertiaryPalette, "tertiaryPalette");
        Intrinsics.checkNotNullParameter(neutralPalette, "neutralPalette");
        Intrinsics.checkNotNullParameter(neutralVariantPalette, "neutralVariantPalette");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(specVersion, "specVersion");
        Intrinsics.checkNotNullParameter(errorPalette, "errorPalette");
        this.sourceColorHct = sourceColorHct;
        this.variant = variant;
        this.isDark = z;
        this.contrastLevel = d;
        this.primaryPalette = primaryPalette;
        this.secondaryPalette = secondaryPalette;
        this.tertiaryPalette = tertiaryPalette;
        this.neutralPalette = neutralPalette;
        this.neutralVariantPalette = neutralVariantPalette;
        this.platform = platform;
        this.errorPalette = errorPalette;
        this.specVersion = INSTANCE.maybeFallbackSpecVersion(specVersion, variant);
        this.materialColors = new MaterialDynamicColors();
        this.sourceColorArgb = sourceColorHct.toInt();
    }

    public final Hct getSourceColorHct() {
        return this.sourceColorHct;
    }

    public final Variant getVariant() {
        return this.variant;
    }

    /* JADX INFO: renamed from: isDark, reason: from getter */
    public final boolean getIsDark() {
        return this.isDark;
    }

    public final double getContrastLevel() {
        return this.contrastLevel;
    }

    public final TonalPalette getPrimaryPalette() {
        return this.primaryPalette;
    }

    public final TonalPalette getSecondaryPalette() {
        return this.secondaryPalette;
    }

    public final TonalPalette getTertiaryPalette() {
        return this.tertiaryPalette;
    }

    public final TonalPalette getNeutralPalette() {
        return this.neutralPalette;
    }

    public final TonalPalette getNeutralVariantPalette() {
        return this.neutralVariantPalette;
    }

    public /* synthetic */ DynamicScheme(Hct hct, Variant variant, boolean z, double d, TonalPalette tonalPalette, TonalPalette tonalPalette2, TonalPalette tonalPalette3, TonalPalette tonalPalette4, TonalPalette tonalPalette5, Platform platform, ColorSpec.SpecVersion specVersion, TonalPalette tonalPalette6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(hct, variant, z, d, tonalPalette, tonalPalette2, tonalPalette3, tonalPalette4, tonalPalette5, (i & 512) != 0 ? Platform.PHONE : platform, (i & 1024) != 0 ? ColorSpec.SpecVersion.SPEC_2021 : specVersion, (i & 2048) != 0 ? TonalPalette.INSTANCE.fromHueAndChroma(25.0d, 84.0d) : tonalPalette6);
    }

    public final Platform getPlatform() {
        return this.platform;
    }

    public final TonalPalette getErrorPalette() {
        return this.errorPalette;
    }

    public final ColorSpec.SpecVersion getSpecVersion() {
        return this.specVersion;
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.materialkolor.scheme.DynamicScheme$Platform, still in use, count: 1, list:
      (r0v0 com.materialkolor.scheme.DynamicScheme$Platform) from 0x002a: SPUT (r0v0 com.materialkolor.scheme.DynamicScheme$Platform) (LINE:74) com.materialkolor.scheme.DynamicScheme.Platform.Default com.materialkolor.scheme.DynamicScheme$Platform
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: DynamicScheme.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/materialkolor/scheme/DynamicScheme$Platform;", "", "<init>", "(Ljava/lang/String;I)V", "PHONE", "WATCH", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Platform {
        PHONE,
        WATCH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Platform Default = new Platform();

        public static EnumEntries<Platform> getEntries() {
            return $ENTRIES;
        }

        public static Platform valueOf(String str) {
            return (Platform) Enum.valueOf(Platform.class, str);
        }

        public static Platform[] values() {
            return (Platform[]) $VALUES.clone();
        }

        private Platform() {
            super(str, i);
        }

        static {
        }

        /* JADX INFO: compiled from: DynamicScheme.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/materialkolor/scheme/DynamicScheme$Platform$Companion;", "", "<init>", "()V", "Default", "Lcom/materialkolor/scheme/DynamicScheme$Platform;", "getDefault", "()Lcom/materialkolor/scheme/DynamicScheme$Platform;", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Platform getDefault() {
                return Platform.Default;
            }
        }
    }

    public /* synthetic */ DynamicScheme(Hct hct, Variant variant, boolean z, double d, Platform platform, ColorSpec.SpecVersion specVersion, TonalPalette tonalPalette, TonalPalette tonalPalette2, TonalPalette tonalPalette3, TonalPalette tonalPalette4, TonalPalette tonalPalette5, TonalPalette tonalPalette6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(hct, variant, z, d, (i & 16) != 0 ? Platform.PHONE : platform, (i & 32) != 0 ? ColorSpec.SpecVersion.SPEC_2021 : specVersion, tonalPalette, tonalPalette2, tonalPalette3, tonalPalette4, tonalPalette5, tonalPalette6);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DynamicScheme(Hct sourceColorHct, Variant variant, boolean z, double d, Platform platform, ColorSpec.SpecVersion specVersion, TonalPalette primaryPalette, TonalPalette secondaryPalette, TonalPalette tertiaryPalette, TonalPalette neutralPalette, TonalPalette neutralVariantPalette, TonalPalette tonalPalette) {
        this(sourceColorHct, variant, z, d, primaryPalette, secondaryPalette, tertiaryPalette, neutralPalette, neutralVariantPalette, platform, specVersion, tonalPalette == null ? TonalPalette.INSTANCE.fromHueAndChroma(25.0d, 84.0d) : tonalPalette);
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(specVersion, "specVersion");
        Intrinsics.checkNotNullParameter(primaryPalette, "primaryPalette");
        Intrinsics.checkNotNullParameter(secondaryPalette, "secondaryPalette");
        Intrinsics.checkNotNullParameter(tertiaryPalette, "tertiaryPalette");
        Intrinsics.checkNotNullParameter(neutralPalette, "neutralPalette");
        Intrinsics.checkNotNullParameter(neutralVariantPalette, "neutralVariantPalette");
    }

    public final int getSourceColorArgb() {
        return this.sourceColorArgb;
    }

    public final Hct getHct(DynamicColor dynamicColor) {
        Intrinsics.checkNotNullParameter(dynamicColor, "dynamicColor");
        return dynamicColor.getHct(this);
    }

    public final int getArgb(DynamicColor dynamicColor) {
        Intrinsics.checkNotNullParameter(dynamicColor, "dynamicColor");
        return dynamicColor.getArgb(this);
    }

    public final int getPrimaryPaletteKeyColor() {
        return getArgb(this.materialColors.primaryPaletteKeyColor());
    }

    public final int getSecondaryPaletteKeyColor() {
        return getArgb(this.materialColors.secondaryPaletteKeyColor());
    }

    public final int getTertiaryPaletteKeyColor() {
        return getArgb(this.materialColors.tertiaryPaletteKeyColor());
    }

    public final int getNeutralPaletteKeyColor() {
        return getArgb(this.materialColors.neutralPaletteKeyColor());
    }

    public final int getNeutralVariantPaletteKeyColor() {
        return getArgb(this.materialColors.neutralVariantPaletteKeyColor());
    }

    public final int getBackground() {
        return getArgb(this.materialColors.background());
    }

    public final int getOnBackground() {
        return getArgb(this.materialColors.onBackground());
    }

    public final int getSurface() {
        return getArgb(this.materialColors.surface());
    }

    public final int getSurfaceDim() {
        return getArgb(this.materialColors.surfaceDim());
    }

    public final int getSurfaceBright() {
        return getArgb(this.materialColors.surfaceBright());
    }

    public final int getSurfaceContainerLowest() {
        return getArgb(this.materialColors.surfaceContainerLowest());
    }

    public final int getSurfaceContainerLow() {
        return getArgb(this.materialColors.surfaceContainerLow());
    }

    public final int getSurfaceContainer() {
        return getArgb(this.materialColors.surfaceContainer());
    }

    public final int getSurfaceContainerHigh() {
        return getArgb(this.materialColors.surfaceContainerHigh());
    }

    public final int getSurfaceContainerHighest() {
        return getArgb(this.materialColors.surfaceContainerHighest());
    }

    public final int getOnSurface() {
        return getArgb(this.materialColors.onSurface());
    }

    public final int getSurfaceVariant() {
        return getArgb(this.materialColors.surfaceVariant());
    }

    public final int getOnSurfaceVariant() {
        return getArgb(this.materialColors.onSurfaceVariant());
    }

    public final int getInverseSurface() {
        return getArgb(this.materialColors.inverseSurface());
    }

    public final int getInverseOnSurface() {
        return getArgb(this.materialColors.inverseOnSurface());
    }

    public final int getOutline() {
        return getArgb(this.materialColors.outline());
    }

    public final int getOutlineVariant() {
        return getArgb(this.materialColors.outlineVariant());
    }

    public final int getShadow() {
        return getArgb(this.materialColors.shadow());
    }

    public final int getScrim() {
        return getArgb(this.materialColors.scrim());
    }

    public final int getSurfaceTint() {
        return getArgb(this.materialColors.surfaceTint());
    }

    public final int getPrimary() {
        return getArgb(this.materialColors.primary());
    }

    public final int getOnPrimary() {
        return getArgb(this.materialColors.onPrimary());
    }

    public final int getPrimaryContainer() {
        return getArgb(this.materialColors.primaryContainer());
    }

    public final int getOnPrimaryContainer() {
        return getArgb(this.materialColors.onPrimaryContainer());
    }

    public final int getInversePrimary() {
        return getArgb(this.materialColors.inversePrimary());
    }

    public final int getSecondary() {
        return getArgb(this.materialColors.secondary());
    }

    public final int getOnSecondary() {
        return getArgb(this.materialColors.onSecondary());
    }

    public final int getSecondaryContainer() {
        return getArgb(this.materialColors.secondaryContainer());
    }

    public final int getOnSecondaryContainer() {
        return getArgb(this.materialColors.onSecondaryContainer());
    }

    public final int getTertiary() {
        return getArgb(this.materialColors.tertiary());
    }

    public final int getOnTertiary() {
        return getArgb(this.materialColors.onTertiary());
    }

    public final int getTertiaryContainer() {
        return getArgb(this.materialColors.tertiaryContainer());
    }

    public final int getOnTertiaryContainer() {
        return getArgb(this.materialColors.onTertiaryContainer());
    }

    public final int getError() {
        return getArgb(this.materialColors.error());
    }

    public final int getOnError() {
        return getArgb(this.materialColors.onError());
    }

    public final int getErrorContainer() {
        return getArgb(this.materialColors.errorContainer());
    }

    public final int getOnErrorContainer() {
        return getArgb(this.materialColors.onErrorContainer());
    }

    public final int getPrimaryFixed() {
        return getArgb(this.materialColors.primaryFixed());
    }

    public final int getPrimaryFixedDim() {
        return getArgb(this.materialColors.primaryFixedDim());
    }

    public final int getOnPrimaryFixed() {
        return getArgb(this.materialColors.onPrimaryFixed());
    }

    public final int getOnPrimaryFixedVariant() {
        return getArgb(this.materialColors.onPrimaryFixedVariant());
    }

    public final int getSecondaryFixed() {
        return getArgb(this.materialColors.secondaryFixed());
    }

    public final int getSecondaryFixedDim() {
        return getArgb(this.materialColors.secondaryFixedDim());
    }

    public final int getOnSecondaryFixed() {
        return getArgb(this.materialColors.onSecondaryFixed());
    }

    public final int getOnSecondaryFixedVariant() {
        return getArgb(this.materialColors.onSecondaryFixedVariant());
    }

    public final int getTertiaryFixed() {
        return getArgb(this.materialColors.tertiaryFixed());
    }

    public final int getTertiaryFixedDim() {
        return getArgb(this.materialColors.tertiaryFixedDim());
    }

    public final int getOnTertiaryFixed() {
        return getArgb(this.materialColors.onTertiaryFixed());
    }

    public final int getOnTertiaryFixedVariant() {
        return getArgb(this.materialColors.onTertiaryFixedVariant());
    }

    public final int getControlActivated() {
        return getArgb(this.materialColors.controlActivated());
    }

    public final int getControlNormal() {
        return getArgb(this.materialColors.controlNormal());
    }

    public final int getControlHighlight() {
        return getArgb(this.materialColors.controlHighlight());
    }

    public final int getTextPrimaryInverse() {
        return getArgb(this.materialColors.textPrimaryInverse());
    }

    public final int getTextSecondaryAndTertiaryInverse() {
        return getArgb(this.materialColors.textSecondaryAndTertiaryInverse());
    }

    public final int getTextPrimaryInverseDisableOnly() {
        return getArgb(this.materialColors.textPrimaryInverseDisableOnly());
    }

    public final int getTextSecondaryAndTertiaryInverseDisabled() {
        return getArgb(this.materialColors.textSecondaryAndTertiaryInverseDisabled());
    }

    public final int getTextHintInverse() {
        return getArgb(this.materialColors.textHintInverse());
    }

    /* JADX INFO: compiled from: DynamicScheme.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u001e\u0010\u0011\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¨\u0006\u0018"}, d2 = {"Lcom/materialkolor/scheme/DynamicScheme$Companion;", "", "<init>", "()V", "from", "Lcom/materialkolor/scheme/DynamicScheme;", "other", "isDark", "", "contrastLevel", "", "getPiecewiseValue", "sourceColorHct", "Lcom/materialkolor/hct/Hct;", "hueBreakpoints", "", "hues", "getRotatedHue", "rotations", "maybeFallbackSpecVersion", "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "specVersion", "variant", "Lcom/materialkolor/scheme/Variant;", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: DynamicScheme.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Variant.values().length];
                try {
                    iArr[Variant.EXPRESSIVE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Variant.VIBRANT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Variant.TONAL_SPOT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Variant.NEUTRAL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Variant.MONOCHROME.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Variant.FIDELITY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Variant.CONTENT.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Variant.RAINBOW.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Variant.FRUIT_SALAD.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ DynamicScheme from$default(Companion companion, DynamicScheme dynamicScheme, boolean z, double d, int i, Object obj) {
            if ((i & 4) != 0) {
                d = dynamicScheme.getContrastLevel();
            }
            return companion.from(dynamicScheme, z, d);
        }

        public final DynamicScheme from(DynamicScheme other, boolean isDark, double contrastLevel) {
            Intrinsics.checkNotNullParameter(other, "other");
            return new DynamicScheme(other.getSourceColorHct(), other.getVariant(), isDark, contrastLevel, other.getPrimaryPalette(), other.getSecondaryPalette(), other.getTertiaryPalette(), other.getNeutralPalette(), other.getNeutralVariantPalette(), other.getPlatform(), other.getSpecVersion(), other.getErrorPalette());
        }

        public final double getPiecewiseValue(Hct sourceColorHct, double[] hueBreakpoints, double[] hues) {
            Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
            Intrinsics.checkNotNullParameter(hueBreakpoints, "hueBreakpoints");
            Intrinsics.checkNotNullParameter(hues, "hues");
            int iMin = Math.min(hueBreakpoints.length - 1, hues.length);
            double hue = sourceColorHct.getHue();
            for (int i = 0; i < iMin; i++) {
                if (hue >= hueBreakpoints[i] && hue < hueBreakpoints[i + 1]) {
                    return MathUtils.INSTANCE.sanitizeDegrees(hues[i]);
                }
            }
            return hue;
        }

        public final double getRotatedHue(Hct sourceColorHct, double[] hueBreakpoints, double[] rotations) {
            Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
            Intrinsics.checkNotNullParameter(hueBreakpoints, "hueBreakpoints");
            Intrinsics.checkNotNullParameter(rotations, "rotations");
            double piecewiseValue = getPiecewiseValue(sourceColorHct, hueBreakpoints, rotations);
            if (Math.min(hueBreakpoints.length - 1, rotations.length) <= 0) {
                piecewiseValue = 0.0d;
            }
            return MathUtils.INSTANCE.sanitizeDegrees(sourceColorHct.getHue() + piecewiseValue);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ColorSpec.SpecVersion maybeFallbackSpecVersion(ColorSpec.SpecVersion specVersion, Variant variant) {
            switch (WhenMappings.$EnumSwitchMapping$0[variant.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return specVersion;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return ColorSpec.SpecVersion.SPEC_2021;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}
