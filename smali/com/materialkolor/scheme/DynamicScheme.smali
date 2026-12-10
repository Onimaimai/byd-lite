.class public Lcom/materialkolor/scheme/DynamicScheme;
.super Ljava/lang/Object;
.source "DynamicScheme.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/scheme/DynamicScheme$Companion;,
        Lcom/materialkolor/scheme/DynamicScheme$Platform;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000O\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0003\u0008\u0080\u0001\u0008\u0016\u0018\u0000 \u00b1\u00012\u00020\u0001:\u0004\u00b0\u0001\u00b1\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0015\u0010\u0016Bo\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u0015\u0010\u0017J\u000e\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020-2\u0006\u00101\u001a\u000202R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u001cR\u0011\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001f\u0010 R\u0011\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008!\u0010 R\u0011\u0010\r\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\"\u0010 R\u0011\u0010\u000e\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008#\u0010 R\u0011\u0010\u000f\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008$\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008%\u0010&R\u0011\u0010\u0014\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\'\u0010 R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008(\u0010)R\u000e\u0010*\u001a\u00020+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010,\u001a\u00020-\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008.\u0010/R\u0011\u00104\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u00085\u0010/R\u0011\u00106\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u00087\u0010/R\u0011\u00108\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u00089\u0010/R\u0011\u0010:\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010/R\u0011\u0010<\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010/R\u0011\u0010>\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008?\u0010/R\u0011\u0010@\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008A\u0010/R\u0011\u0010B\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010/R\u0011\u0010D\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008E\u0010/R\u0011\u0010F\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010/R\u0011\u0010H\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008I\u0010/R\u0011\u0010J\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008K\u0010/R\u0011\u0010L\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008M\u0010/R\u0011\u0010N\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008O\u0010/R\u0011\u0010P\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010/R\u0011\u0010R\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010/R\u0011\u0010T\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010/R\u0011\u0010V\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010/R\u0011\u0010X\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008Y\u0010/R\u0011\u0010Z\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008[\u0010/R\u0011\u0010\\\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008]\u0010/R\u0011\u0010^\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008_\u0010/R\u0011\u0010`\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008a\u0010/R\u0011\u0010b\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010/R\u0011\u0010d\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008e\u0010/R\u0011\u0010f\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010/R\u0011\u0010h\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008i\u0010/R\u0011\u0010j\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010/R\u0011\u0010l\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008m\u0010/R\u0011\u0010n\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008o\u0010/R\u0011\u0010p\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008q\u0010/R\u0011\u0010r\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008s\u0010/R\u0011\u0010t\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008u\u0010/R\u0011\u0010v\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008w\u0010/R\u0011\u0010x\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008y\u0010/R\u0011\u0010z\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008{\u0010/R\u0011\u0010|\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008}\u0010/R\u0011\u0010~\u001a\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008\u007f\u0010/R\u0013\u0010\u0080\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0081\u0001\u0010/R\u0013\u0010\u0082\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0083\u0001\u0010/R\u0013\u0010\u0084\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0085\u0001\u0010/R\u0013\u0010\u0086\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0087\u0001\u0010/R\u0013\u0010\u0088\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0089\u0001\u0010/R\u0013\u0010\u008a\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u008b\u0001\u0010/R\u0013\u0010\u008c\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u008d\u0001\u0010/R\u0013\u0010\u008e\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u008f\u0001\u0010/R\u0013\u0010\u0090\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0091\u0001\u0010/R\u0013\u0010\u0092\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0093\u0001\u0010/R\u0013\u0010\u0094\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0095\u0001\u0010/R\u0013\u0010\u0096\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0097\u0001\u0010/R\u0013\u0010\u0098\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0099\u0001\u0010/R\u0013\u0010\u009a\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u009b\u0001\u0010/R\u0013\u0010\u009c\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u009d\u0001\u0010/R\u0013\u0010\u009e\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u009f\u0001\u0010/R\u0013\u0010\u00a0\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00a1\u0001\u0010/R\u0013\u0010\u00a2\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00a3\u0001\u0010/R\u0013\u0010\u00a4\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00a5\u0001\u0010/R\u0013\u0010\u00a6\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00a7\u0001\u0010/R\u0013\u0010\u00a8\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00a9\u0001\u0010/R\u0013\u0010\u00aa\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00ab\u0001\u0010/R\u0013\u0010\u00ac\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00ad\u0001\u0010/R\u0013\u0010\u00ae\u0001\u001a\u00020-8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00af\u0001\u0010/\u00a8\u0006\u00b2\u0001"
    }
    d2 = {
        "Lcom/materialkolor/scheme/DynamicScheme;",
        "",
        "sourceColorHct",
        "Lcom/materialkolor/hct/Hct;",
        "variant",
        "Lcom/materialkolor/scheme/Variant;",
        "isDark",
        "",
        "contrastLevel",
        "",
        "primaryPalette",
        "Lcom/materialkolor/palettes/TonalPalette;",
        "secondaryPalette",
        "tertiaryPalette",
        "neutralPalette",
        "neutralVariantPalette",
        "platform",
        "Lcom/materialkolor/scheme/DynamicScheme$Platform;",
        "specVersion",
        "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;",
        "errorPalette",
        "<init>",
        "(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;)V",
        "(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;)V",
        "getSourceColorHct",
        "()Lcom/materialkolor/hct/Hct;",
        "getVariant",
        "()Lcom/materialkolor/scheme/Variant;",
        "()Z",
        "getContrastLevel",
        "()D",
        "getPrimaryPalette",
        "()Lcom/materialkolor/palettes/TonalPalette;",
        "getSecondaryPalette",
        "getTertiaryPalette",
        "getNeutralPalette",
        "getNeutralVariantPalette",
        "getPlatform",
        "()Lcom/materialkolor/scheme/DynamicScheme$Platform;",
        "getErrorPalette",
        "getSpecVersion",
        "()Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;",
        "materialColors",
        "Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;",
        "sourceColorArgb",
        "",
        "getSourceColorArgb",
        "()I",
        "getHct",
        "dynamicColor",
        "Lcom/materialkolor/dynamiccolor/DynamicColor;",
        "getArgb",
        "primaryPaletteKeyColor",
        "getPrimaryPaletteKeyColor",
        "secondaryPaletteKeyColor",
        "getSecondaryPaletteKeyColor",
        "tertiaryPaletteKeyColor",
        "getTertiaryPaletteKeyColor",
        "neutralPaletteKeyColor",
        "getNeutralPaletteKeyColor",
        "neutralVariantPaletteKeyColor",
        "getNeutralVariantPaletteKeyColor",
        "background",
        "getBackground",
        "onBackground",
        "getOnBackground",
        "surface",
        "getSurface",
        "surfaceDim",
        "getSurfaceDim",
        "surfaceBright",
        "getSurfaceBright",
        "surfaceContainerLowest",
        "getSurfaceContainerLowest",
        "surfaceContainerLow",
        "getSurfaceContainerLow",
        "surfaceContainer",
        "getSurfaceContainer",
        "surfaceContainerHigh",
        "getSurfaceContainerHigh",
        "surfaceContainerHighest",
        "getSurfaceContainerHighest",
        "onSurface",
        "getOnSurface",
        "surfaceVariant",
        "getSurfaceVariant",
        "onSurfaceVariant",
        "getOnSurfaceVariant",
        "inverseSurface",
        "getInverseSurface",
        "inverseOnSurface",
        "getInverseOnSurface",
        "outline",
        "getOutline",
        "outlineVariant",
        "getOutlineVariant",
        "shadow",
        "getShadow",
        "scrim",
        "getScrim",
        "surfaceTint",
        "getSurfaceTint",
        "primary",
        "getPrimary",
        "onPrimary",
        "getOnPrimary",
        "primaryContainer",
        "getPrimaryContainer",
        "onPrimaryContainer",
        "getOnPrimaryContainer",
        "inversePrimary",
        "getInversePrimary",
        "secondary",
        "getSecondary",
        "onSecondary",
        "getOnSecondary",
        "secondaryContainer",
        "getSecondaryContainer",
        "onSecondaryContainer",
        "getOnSecondaryContainer",
        "tertiary",
        "getTertiary",
        "onTertiary",
        "getOnTertiary",
        "tertiaryContainer",
        "getTertiaryContainer",
        "onTertiaryContainer",
        "getOnTertiaryContainer",
        "error",
        "getError",
        "onError",
        "getOnError",
        "errorContainer",
        "getErrorContainer",
        "onErrorContainer",
        "getOnErrorContainer",
        "primaryFixed",
        "getPrimaryFixed",
        "primaryFixedDim",
        "getPrimaryFixedDim",
        "onPrimaryFixed",
        "getOnPrimaryFixed",
        "onPrimaryFixedVariant",
        "getOnPrimaryFixedVariant",
        "secondaryFixed",
        "getSecondaryFixed",
        "secondaryFixedDim",
        "getSecondaryFixedDim",
        "onSecondaryFixed",
        "getOnSecondaryFixed",
        "onSecondaryFixedVariant",
        "getOnSecondaryFixedVariant",
        "tertiaryFixed",
        "getTertiaryFixed",
        "tertiaryFixedDim",
        "getTertiaryFixedDim",
        "onTertiaryFixed",
        "getOnTertiaryFixed",
        "onTertiaryFixedVariant",
        "getOnTertiaryFixedVariant",
        "controlActivated",
        "getControlActivated",
        "controlNormal",
        "getControlNormal",
        "controlHighlight",
        "getControlHighlight",
        "textPrimaryInverse",
        "getTextPrimaryInverse",
        "textSecondaryAndTertiaryInverse",
        "getTextSecondaryAndTertiaryInverse",
        "textPrimaryInverseDisableOnly",
        "getTextPrimaryInverseDisableOnly",
        "textSecondaryAndTertiaryInverseDisabled",
        "getTextSecondaryAndTertiaryInverseDisabled",
        "textHintInverse",
        "getTextHintInverse",
        "Platform",
        "Companion",
        "material-color-utilities"
    }
    k = 0x1
    mv = {
        0x2,
        0x3,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/materialkolor/scheme/DynamicScheme$Companion;


# instance fields
.field private final contrastLevel:D

.field private final errorPalette:Lcom/materialkolor/palettes/TonalPalette;

.field private final isDark:Z

.field private final materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

.field private final neutralPalette:Lcom/materialkolor/palettes/TonalPalette;

.field private final neutralVariantPalette:Lcom/materialkolor/palettes/TonalPalette;

.field private final platform:Lcom/materialkolor/scheme/DynamicScheme$Platform;

.field private final primaryPalette:Lcom/materialkolor/palettes/TonalPalette;

.field private final secondaryPalette:Lcom/materialkolor/palettes/TonalPalette;

.field private final sourceColorArgb:I

.field private final sourceColorHct:Lcom/materialkolor/hct/Hct;

.field private final specVersion:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

.field private final tertiaryPalette:Lcom/materialkolor/palettes/TonalPalette;

.field private final variant:Lcom/materialkolor/scheme/Variant;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/materialkolor/scheme/DynamicScheme$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/materialkolor/scheme/DynamicScheme$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/materialkolor/scheme/DynamicScheme;->Companion:Lcom/materialkolor/scheme/DynamicScheme$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;)V
    .locals 1

    const-string v0, "sourceColorHct"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "variant"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "primaryPalette"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "secondaryPalette"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tertiaryPalette"

    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "neutralPalette"

    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "neutralVariantPalette"

    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "platform"

    invoke-static {p11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "specVersion"

    invoke-static {p12, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorPalette"

    invoke-static {p13, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    iput-object p1, p0, Lcom/materialkolor/scheme/DynamicScheme;->sourceColorHct:Lcom/materialkolor/hct/Hct;

    .line 48
    iput-object p2, p0, Lcom/materialkolor/scheme/DynamicScheme;->variant:Lcom/materialkolor/scheme/Variant;

    .line 49
    iput-boolean p3, p0, Lcom/materialkolor/scheme/DynamicScheme;->isDark:Z

    .line 50
    iput-wide p4, p0, Lcom/materialkolor/scheme/DynamicScheme;->contrastLevel:D

    .line 51
    iput-object p6, p0, Lcom/materialkolor/scheme/DynamicScheme;->primaryPalette:Lcom/materialkolor/palettes/TonalPalette;

    .line 52
    iput-object p7, p0, Lcom/materialkolor/scheme/DynamicScheme;->secondaryPalette:Lcom/materialkolor/palettes/TonalPalette;

    .line 53
    iput-object p8, p0, Lcom/materialkolor/scheme/DynamicScheme;->tertiaryPalette:Lcom/materialkolor/palettes/TonalPalette;

    .line 54
    iput-object p9, p0, Lcom/materialkolor/scheme/DynamicScheme;->neutralPalette:Lcom/materialkolor/palettes/TonalPalette;

    .line 55
    iput-object p10, p0, Lcom/materialkolor/scheme/DynamicScheme;->neutralVariantPalette:Lcom/materialkolor/palettes/TonalPalette;

    .line 56
    iput-object p11, p0, Lcom/materialkolor/scheme/DynamicScheme;->platform:Lcom/materialkolor/scheme/DynamicScheme$Platform;

    .line 58
    iput-object p13, p0, Lcom/materialkolor/scheme/DynamicScheme;->errorPalette:Lcom/materialkolor/palettes/TonalPalette;

    .line 63
    sget-object p3, Lcom/materialkolor/scheme/DynamicScheme;->Companion:Lcom/materialkolor/scheme/DynamicScheme$Companion;

    invoke-static {p3, p12, p2}, Lcom/materialkolor/scheme/DynamicScheme$Companion;->access$maybeFallbackSpecVersion(Lcom/materialkolor/scheme/DynamicScheme$Companion;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/Variant;)Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    move-result-object p2

    iput-object p2, p0, Lcom/materialkolor/scheme/DynamicScheme;->specVersion:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    .line 106
    new-instance p2, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-direct {p2}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;-><init>()V

    iput-object p2, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    .line 108
    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->toInt()I

    move-result p1

    iput p1, p0, Lcom/materialkolor/scheme/DynamicScheme;->sourceColorArgb:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 16

    move/from16 v0, p14

    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_0

    .line 56
    sget-object v1, Lcom/materialkolor/scheme/DynamicScheme$Platform;->PHONE:Lcom/materialkolor/scheme/DynamicScheme$Platform;

    move-object v13, v1

    goto :goto_0

    :cond_0
    move-object/from16 v13, p11

    :goto_0
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_1

    .line 57
    sget-object v1, Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;->SPEC_2021:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    move-object v14, v1

    goto :goto_1

    :cond_1
    move-object/from16 v14, p12

    :goto_1
    and-int/lit16 v0, v0, 0x800

    if-eqz v0, :cond_2

    .line 58
    sget-object v0, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    const-wide/high16 v1, 0x4039000000000000L    # 25.0

    const-wide/high16 v3, 0x4055000000000000L    # 84.0

    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v0

    move-object v15, v0

    goto :goto_2

    :cond_2
    move-object/from16 v15, p13

    :goto_2
    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move/from16 v5, p3

    move-wide/from16 v6, p4

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    .line 46
    invoke-direct/range {v2 .. v15}, Lcom/materialkolor/scheme/DynamicScheme;-><init>(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;)V

    return-void
.end method

.method public constructor <init>(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;)V
    .locals 16

    const-string v0, "sourceColorHct"

    move-object/from16 v2, p1

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "variant"

    move-object/from16 v3, p2

    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "platform"

    move-object/from16 v12, p6

    invoke-static {v12, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "specVersion"

    move-object/from16 v13, p7

    invoke-static {v13, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "primaryPalette"

    move-object/from16 v7, p8

    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "secondaryPalette"

    move-object/from16 v8, p9

    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tertiaryPalette"

    move-object/from16 v9, p10

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "neutralPalette"

    move-object/from16 v10, p11

    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "neutralVariantPalette"

    move-object/from16 v11, p12

    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p13, :cond_0

    .line 103
    sget-object v0, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    const-wide/high16 v4, 0x4039000000000000L    # 25.0

    const-wide/high16 v14, 0x4055000000000000L    # 84.0

    invoke-virtual {v0, v4, v5, v14, v15}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v0

    move-object v14, v0

    goto :goto_0

    :cond_0
    move-object/from16 v14, p13

    :goto_0
    move-object/from16 v1, p0

    move/from16 v4, p3

    move-wide/from16 v5, p4

    .line 91
    invoke-direct/range {v1 .. v14}, Lcom/materialkolor/scheme/DynamicScheme;-><init>(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 15

    and-int/lit8 v0, p14, 0x10

    if-eqz v0, :cond_0

    .line 83
    sget-object v0, Lcom/materialkolor/scheme/DynamicScheme$Platform;->PHONE:Lcom/materialkolor/scheme/DynamicScheme$Platform;

    move-object v7, v0

    goto :goto_0

    :cond_0
    move-object/from16 v7, p6

    :goto_0
    and-int/lit8 v0, p14, 0x20

    if-eqz v0, :cond_1

    .line 84
    sget-object v0, Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;->SPEC_2021:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    move-object v8, v0

    goto :goto_1

    :cond_1
    move-object/from16 v8, p7

    :goto_1
    move-object v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-wide/from16 v5, p4

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    .line 78
    invoke-direct/range {v1 .. v14}, Lcom/materialkolor/scheme/DynamicScheme;-><init>(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;)V

    return-void
.end method


# virtual methods
.method public final getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I
    .locals 1

    const-string v0, "dynamicColor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    invoke-virtual {p1, p0}, Lcom/materialkolor/dynamiccolor/DynamicColor;->getArgb(Lcom/materialkolor/scheme/DynamicScheme;)I

    move-result p0

    return p0
.end method

.method public final getBackground()I
    .locals 1

    .line 130
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->background()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getContrastLevel()D
    .locals 2

    .line 50
    iget-wide v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->contrastLevel:D

    return-wide v0
.end method

.method public final getControlActivated()I
    .locals 1

    .line 277
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->controlActivated()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getControlHighlight()I
    .locals 1

    .line 283
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->controlHighlight()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getControlNormal()I
    .locals 1

    .line 280
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->controlNormal()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getError()I
    .locals 1

    .line 229
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->error()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getErrorContainer()I
    .locals 1

    .line 235
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->errorContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getErrorPalette()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 58
    iget-object p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->errorPalette:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getHct(Lcom/materialkolor/dynamiccolor/DynamicColor;)Lcom/materialkolor/hct/Hct;
    .locals 1

    const-string v0, "dynamicColor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    invoke-virtual {p1, p0}, Lcom/materialkolor/dynamiccolor/DynamicColor;->getHct(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    return-object p0
.end method

.method public final getInverseOnSurface()I
    .locals 1

    .line 172
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->inverseOnSurface()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getInversePrimary()I
    .locals 1

    .line 202
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->inversePrimary()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getInverseSurface()I
    .locals 1

    .line 169
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->inverseSurface()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getNeutralPalette()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 54
    iget-object p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->neutralPalette:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getNeutralPaletteKeyColor()I
    .locals 1

    .line 124
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->neutralPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getNeutralVariantPalette()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 55
    iget-object p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->neutralVariantPalette:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getNeutralVariantPaletteKeyColor()I
    .locals 1

    .line 127
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->neutralVariantPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnBackground()I
    .locals 1

    .line 133
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onBackground()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnError()I
    .locals 1

    .line 232
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onError()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnErrorContainer()I
    .locals 1

    .line 238
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onErrorContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnPrimary()I
    .locals 1

    .line 193
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onPrimary()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnPrimaryContainer()I
    .locals 1

    .line 199
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onPrimaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnPrimaryFixed()I
    .locals 1

    .line 247
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onPrimaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnPrimaryFixedVariant()I
    .locals 1

    .line 250
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onPrimaryFixedVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnSecondary()I
    .locals 1

    .line 208
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onSecondary()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnSecondaryContainer()I
    .locals 1

    .line 214
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onSecondaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnSecondaryFixed()I
    .locals 1

    .line 259
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onSecondaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnSecondaryFixedVariant()I
    .locals 1

    .line 262
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onSecondaryFixedVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnSurface()I
    .locals 1

    .line 160
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onSurface()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnSurfaceVariant()I
    .locals 1

    .line 166
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onSurfaceVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnTertiary()I
    .locals 1

    .line 220
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onTertiary()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnTertiaryContainer()I
    .locals 1

    .line 226
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onTertiaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnTertiaryFixed()I
    .locals 1

    .line 271
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onTertiaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOnTertiaryFixedVariant()I
    .locals 1

    .line 274
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->onTertiaryFixedVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOutline()I
    .locals 1

    .line 175
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->outline()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getOutlineVariant()I
    .locals 1

    .line 178
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->outlineVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getPlatform()Lcom/materialkolor/scheme/DynamicScheme$Platform;
    .locals 0

    .line 56
    iget-object p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->platform:Lcom/materialkolor/scheme/DynamicScheme$Platform;

    return-object p0
.end method

.method public final getPrimary()I
    .locals 1

    .line 190
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->primary()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getPrimaryContainer()I
    .locals 1

    .line 196
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->primaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getPrimaryFixed()I
    .locals 1

    .line 241
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->primaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getPrimaryFixedDim()I
    .locals 1

    .line 244
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->primaryFixedDim()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getPrimaryPalette()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 51
    iget-object p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->primaryPalette:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getPrimaryPaletteKeyColor()I
    .locals 1

    .line 115
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->primaryPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getScrim()I
    .locals 1

    .line 184
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->scrim()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSecondary()I
    .locals 1

    .line 205
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->secondary()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSecondaryContainer()I
    .locals 1

    .line 211
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->secondaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSecondaryFixed()I
    .locals 1

    .line 253
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->secondaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSecondaryFixedDim()I
    .locals 1

    .line 256
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->secondaryFixedDim()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSecondaryPalette()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 52
    iget-object p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->secondaryPalette:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getSecondaryPaletteKeyColor()I
    .locals 1

    .line 118
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->secondaryPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getShadow()I
    .locals 1

    .line 181
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->shadow()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSourceColorArgb()I
    .locals 0

    .line 108
    iget p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->sourceColorArgb:I

    return p0
.end method

.method public final getSourceColorHct()Lcom/materialkolor/hct/Hct;
    .locals 0

    .line 47
    iget-object p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->sourceColorHct:Lcom/materialkolor/hct/Hct;

    return-object p0
.end method

.method public final getSpecVersion()Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;
    .locals 0

    .line 63
    iget-object p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->specVersion:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    return-object p0
.end method

.method public final getSurface()I
    .locals 1

    .line 136
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->surface()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSurfaceBright()I
    .locals 1

    .line 142
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->surfaceBright()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSurfaceContainer()I
    .locals 1

    .line 151
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->surfaceContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSurfaceContainerHigh()I
    .locals 1

    .line 154
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->surfaceContainerHigh()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSurfaceContainerHighest()I
    .locals 1

    .line 157
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->surfaceContainerHighest()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSurfaceContainerLow()I
    .locals 1

    .line 148
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->surfaceContainerLow()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSurfaceContainerLowest()I
    .locals 1

    .line 145
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->surfaceContainerLowest()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSurfaceDim()I
    .locals 1

    .line 139
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->surfaceDim()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSurfaceTint()I
    .locals 1

    .line 187
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->surfaceTint()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getSurfaceVariant()I
    .locals 1

    .line 163
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->surfaceVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getTertiary()I
    .locals 1

    .line 217
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->tertiary()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getTertiaryContainer()I
    .locals 1

    .line 223
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->tertiaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getTertiaryFixed()I
    .locals 1

    .line 265
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->tertiaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getTertiaryFixedDim()I
    .locals 1

    .line 268
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->tertiaryFixedDim()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getTertiaryPalette()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 53
    iget-object p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->tertiaryPalette:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getTertiaryPaletteKeyColor()I
    .locals 1

    .line 121
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->tertiaryPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getTextHintInverse()I
    .locals 1

    .line 298
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->textHintInverse()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getTextPrimaryInverse()I
    .locals 1

    .line 286
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->textPrimaryInverse()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getTextPrimaryInverseDisableOnly()I
    .locals 1

    .line 292
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->textPrimaryInverseDisableOnly()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getTextSecondaryAndTertiaryInverse()I
    .locals 1

    .line 289
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->textSecondaryAndTertiaryInverse()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getTextSecondaryAndTertiaryInverseDisabled()I
    .locals 1

    .line 295
    iget-object v0, p0, Lcom/materialkolor/scheme/DynamicScheme;->materialColors:Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->textSecondaryAndTertiaryInverseDisabled()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/scheme/DynamicScheme;->getArgb(Lcom/materialkolor/dynamiccolor/DynamicColor;)I

    move-result p0

    return p0
.end method

.method public final getVariant()Lcom/materialkolor/scheme/Variant;
    .locals 0

    .line 48
    iget-object p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->variant:Lcom/materialkolor/scheme/Variant;

    return-object p0
.end method

.method public final isDark()Z
    .locals 0

    .line 49
    iget-boolean p0, p0, Lcom/materialkolor/scheme/DynamicScheme;->isDark:Z

    return p0
.end method
