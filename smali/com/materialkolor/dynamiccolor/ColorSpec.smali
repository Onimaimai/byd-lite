.class public interface abstract Lcom/materialkolor/dynamiccolor/ColorSpec;
.super Ljava/lang/Object;
.source "ColorSpec.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008f\u0018\u00002\u00020\u0001:\u0001^J\u0008\u0010\u0002\u001a\u00020\u0003H&J\u0008\u0010\u0004\u001a\u00020\u0003H&J\u0008\u0010\u0005\u001a\u00020\u0003H&J\u0008\u0010\u0006\u001a\u00020\u0003H&J\u0008\u0010\u0007\u001a\u00020\u0003H&J\u0008\u0010\u0008\u001a\u00020\u0003H&J\u0008\u0010\t\u001a\u00020\u0003H&J\u0008\u0010\n\u001a\u00020\u0003H&J\u0008\u0010\u000b\u001a\u00020\u0003H&J\u0008\u0010\u000c\u001a\u00020\u0003H&J\u0008\u0010\r\u001a\u00020\u0003H&J\u0008\u0010\u000e\u001a\u00020\u0003H&J\u0008\u0010\u000f\u001a\u00020\u0003H&J\u0008\u0010\u0010\u001a\u00020\u0003H&J\u0008\u0010\u0011\u001a\u00020\u0003H&J\u0008\u0010\u0012\u001a\u00020\u0003H&J\u0008\u0010\u0013\u001a\u00020\u0003H&J\u0008\u0010\u0014\u001a\u00020\u0003H&J\u0008\u0010\u0015\u001a\u00020\u0003H&J\u0008\u0010\u0016\u001a\u00020\u0003H&J\u0008\u0010\u0017\u001a\u00020\u0003H&J\u0008\u0010\u0018\u001a\u00020\u0003H&J\u0008\u0010\u0019\u001a\u00020\u0003H&J\u0008\u0010\u001a\u001a\u00020\u0003H&J\u0008\u0010\u001b\u001a\u00020\u0003H&J\u0008\u0010\u001c\u001a\u00020\u0003H&J\u0008\u0010\u001d\u001a\u00020\u0003H&J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0003H&J\u0008\u0010\u001f\u001a\u00020\u0003H&J\u0008\u0010 \u001a\u00020\u0003H&J\u0008\u0010!\u001a\u00020\u0003H&J\u0008\u0010\"\u001a\u00020\u0003H&J\u0008\u0010#\u001a\u00020\u0003H&J\n\u0010$\u001a\u0004\u0018\u00010\u0003H&J\u0008\u0010%\u001a\u00020\u0003H&J\u0008\u0010&\u001a\u00020\u0003H&J\u0008\u0010\'\u001a\u00020\u0003H&J\u0008\u0010(\u001a\u00020\u0003H&J\n\u0010)\u001a\u0004\u0018\u00010\u0003H&J\u0008\u0010*\u001a\u00020\u0003H&J\u0008\u0010+\u001a\u00020\u0003H&J\u0008\u0010,\u001a\u00020\u0003H&J\u0008\u0010-\u001a\u00020\u0003H&J\n\u0010.\u001a\u0004\u0018\u00010\u0003H&J\u0008\u0010/\u001a\u00020\u0003H&J\u0008\u00100\u001a\u00020\u0003H&J\u0008\u00101\u001a\u00020\u0003H&J\u0008\u00102\u001a\u00020\u0003H&J\u0008\u00103\u001a\u00020\u0003H&J\u0008\u00104\u001a\u00020\u0003H&J\u0008\u00105\u001a\u00020\u0003H&J\u0008\u00106\u001a\u00020\u0003H&J\u0008\u00107\u001a\u00020\u0003H&J\u0008\u00108\u001a\u00020\u0003H&J\u0008\u00109\u001a\u00020\u0003H&J\u0008\u0010:\u001a\u00020\u0003H&J\u0008\u0010;\u001a\u00020\u0003H&J\u0008\u0010<\u001a\u00020\u0003H&J\u0008\u0010=\u001a\u00020\u0003H&J\u0008\u0010>\u001a\u00020\u0003H&J\u0008\u0010?\u001a\u00020\u0003H&J\u0008\u0010@\u001a\u00020\u0003H&J\u0008\u0010A\u001a\u00020\u0003H&J\u0008\u0010B\u001a\u00020\u0003H&J\u0008\u0010C\u001a\u00020\u0003H&J\u0008\u0010D\u001a\u00020\u0003H&J\u0008\u0010E\u001a\u00020\u0003H&J\u0010\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020HH&J\u0018\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020\u0003H&J\u0018\u0010M\u001a\u00020N2\u0006\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020\u0003H&J0\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&J0\u0010Y\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&J0\u0010Z\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&J0\u0010[\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&J0\u0010\\\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&J2\u0010]\u001a\u0004\u0018\u00010P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&\u00a8\u0006_\u00c0\u0006\u0003"
    }
    d2 = {
        "Lcom/materialkolor/dynamiccolor/ColorSpec;",
        "",
        "primaryPaletteKeyColor",
        "Lcom/materialkolor/dynamiccolor/DynamicColor;",
        "secondaryPaletteKeyColor",
        "tertiaryPaletteKeyColor",
        "neutralPaletteKeyColor",
        "neutralVariantPaletteKeyColor",
        "errorPaletteKeyColor",
        "background",
        "onBackground",
        "surface",
        "surfaceDim",
        "surfaceBright",
        "surfaceContainerLowest",
        "surfaceContainerLow",
        "surfaceContainer",
        "surfaceContainerHigh",
        "surfaceContainerHighest",
        "onSurface",
        "surfaceVariant",
        "onSurfaceVariant",
        "inverseSurface",
        "inverseOnSurface",
        "outline",
        "outlineVariant",
        "shadow",
        "scrim",
        "surfaceTint",
        "primary",
        "primaryDim",
        "onPrimary",
        "primaryContainer",
        "onPrimaryContainer",
        "inversePrimary",
        "secondary",
        "secondaryDim",
        "onSecondary",
        "secondaryContainer",
        "onSecondaryContainer",
        "tertiary",
        "tertiaryDim",
        "onTertiary",
        "tertiaryContainer",
        "onTertiaryContainer",
        "error",
        "errorDim",
        "onError",
        "errorContainer",
        "onErrorContainer",
        "primaryFixed",
        "primaryFixedDim",
        "onPrimaryFixed",
        "onPrimaryFixedVariant",
        "secondaryFixed",
        "secondaryFixedDim",
        "onSecondaryFixed",
        "onSecondaryFixedVariant",
        "tertiaryFixed",
        "tertiaryFixedDim",
        "onTertiaryFixed",
        "onTertiaryFixedVariant",
        "controlActivated",
        "controlNormal",
        "controlHighlight",
        "textPrimaryInverse",
        "textSecondaryAndTertiaryInverse",
        "textPrimaryInverseDisableOnly",
        "textSecondaryAndTertiaryInverseDisabled",
        "textHintInverse",
        "highestSurface",
        "s",
        "Lcom/materialkolor/scheme/DynamicScheme;",
        "getHct",
        "Lcom/materialkolor/hct/Hct;",
        "scheme",
        "color",
        "getTone",
        "",
        "getPrimaryPalette",
        "Lcom/materialkolor/palettes/TonalPalette;",
        "variant",
        "Lcom/materialkolor/scheme/Variant;",
        "sourceColorHct",
        "isDark",
        "",
        "platform",
        "Lcom/materialkolor/scheme/DynamicScheme$Platform;",
        "contrastLevel",
        "getSecondaryPalette",
        "getTertiaryPalette",
        "getNeutralPalette",
        "getNeutralVariantPalette",
        "getErrorPalette",
        "SpecVersion",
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


# virtual methods
.method public abstract background()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract controlActivated()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract controlHighlight()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract controlNormal()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract error()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract errorContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract errorDim()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract errorPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract getErrorPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;
.end method

.method public abstract getHct(Lcom/materialkolor/scheme/DynamicScheme;Lcom/materialkolor/dynamiccolor/DynamicColor;)Lcom/materialkolor/hct/Hct;
.end method

.method public abstract getNeutralPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;
.end method

.method public abstract getNeutralVariantPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;
.end method

.method public abstract getPrimaryPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;
.end method

.method public abstract getSecondaryPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;
.end method

.method public abstract getTertiaryPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;
.end method

.method public abstract getTone(Lcom/materialkolor/scheme/DynamicScheme;Lcom/materialkolor/dynamiccolor/DynamicColor;)D
.end method

.method public abstract highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract inverseOnSurface()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract inversePrimary()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract inverseSurface()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract neutralPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract neutralVariantPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onBackground()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onError()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onErrorContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onPrimary()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onPrimaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onPrimaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onPrimaryFixedVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onSecondary()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onSecondaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onSecondaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onSecondaryFixedVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onSurface()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onSurfaceVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onTertiary()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onTertiaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onTertiaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract onTertiaryFixedVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract outline()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract outlineVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract primary()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract primaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract primaryDim()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract primaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract primaryFixedDim()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract primaryPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract scrim()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract secondary()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract secondaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract secondaryDim()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract secondaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract secondaryFixedDim()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract secondaryPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract shadow()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract surface()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract surfaceBright()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract surfaceContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract surfaceContainerHigh()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract surfaceContainerHighest()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract surfaceContainerLow()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract surfaceContainerLowest()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract surfaceDim()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract surfaceTint()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract surfaceVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract tertiary()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract tertiaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract tertiaryDim()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract tertiaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract tertiaryFixedDim()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract tertiaryPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract textHintInverse()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract textPrimaryInverse()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract textPrimaryInverseDisableOnly()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract textSecondaryAndTertiaryInverse()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method

.method public abstract textSecondaryAndTertiaryInverseDisabled()Lcom/materialkolor/dynamiccolor/DynamicColor;
.end method
