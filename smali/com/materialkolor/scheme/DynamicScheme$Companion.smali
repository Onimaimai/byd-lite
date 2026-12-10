.class public final Lcom/materialkolor/scheme/DynamicScheme$Companion;
.super Ljava/lang/Object;
.source "DynamicScheme.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/scheme/DynamicScheme;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/scheme/DynamicScheme$Companion$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0008\u0008\u0002\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u001e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/materialkolor/scheme/DynamicScheme$Companion;",
        "",
        "<init>",
        "()V",
        "from",
        "Lcom/materialkolor/scheme/DynamicScheme;",
        "other",
        "isDark",
        "",
        "contrastLevel",
        "",
        "getPiecewiseValue",
        "sourceColorHct",
        "Lcom/materialkolor/hct/Hct;",
        "hueBreakpoints",
        "",
        "hues",
        "getRotatedHue",
        "rotations",
        "maybeFallbackSpecVersion",
        "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;",
        "specVersion",
        "variant",
        "Lcom/materialkolor/scheme/Variant;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 300
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/materialkolor/scheme/DynamicScheme$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$maybeFallbackSpecVersion(Lcom/materialkolor/scheme/DynamicScheme$Companion;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/Variant;)Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;
    .locals 0

    .line 300
    invoke-direct {p0, p1, p2}, Lcom/materialkolor/scheme/DynamicScheme$Companion;->maybeFallbackSpecVersion(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/Variant;)Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic from$default(Lcom/materialkolor/scheme/DynamicScheme$Companion;Lcom/materialkolor/scheme/DynamicScheme;ZDILjava/lang/Object;)Lcom/materialkolor/scheme/DynamicScheme;
    .locals 0

    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_0

    .line 308
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getContrastLevel()D

    move-result-wide p3

    .line 305
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/materialkolor/scheme/DynamicScheme$Companion;->from(Lcom/materialkolor/scheme/DynamicScheme;ZD)Lcom/materialkolor/scheme/DynamicScheme;

    move-result-object p0

    return-object p0
.end method

.method private final maybeFallbackSpecVersion(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/Variant;)Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;
    .locals 0

    .line 417
    sget-object p0, Lcom/materialkolor/scheme/DynamicScheme$Companion$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p2}, Lcom/materialkolor/scheme/Variant;->ordinal()I

    move-result p2

    aget p0, p0, p2

    packed-switch p0, :pswitch_data_0

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    .line 426
    :pswitch_0
    sget-object p0, Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;->SPEC_2021:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    return-object p0

    :pswitch_1
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final from(Lcom/materialkolor/scheme/DynamicScheme;ZD)Lcom/materialkolor/scheme/DynamicScheme;
    .locals 14

    const-string p0, "other"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 310
    new-instance v0, Lcom/materialkolor/scheme/DynamicScheme;

    .line 311
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getSourceColorHct()Lcom/materialkolor/hct/Hct;

    move-result-object v1

    .line 312
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getVariant()Lcom/materialkolor/scheme/Variant;

    move-result-object v2

    .line 315
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getPrimaryPalette()Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v6

    .line 316
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getSecondaryPalette()Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v7

    .line 317
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getTertiaryPalette()Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v8

    .line 318
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getNeutralPalette()Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v9

    .line 319
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getNeutralVariantPalette()Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v10

    .line 320
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getPlatform()Lcom/materialkolor/scheme/DynamicScheme$Platform;

    move-result-object v11

    .line 321
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getSpecVersion()Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    move-result-object v12

    .line 322
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getErrorPalette()Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v13

    move/from16 v3, p2

    move-wide/from16 v4, p3

    .line 310
    invoke-direct/range {v0 .. v13}, Lcom/materialkolor/scheme/DynamicScheme;-><init>(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;)V

    return-object v0
.end method

.method public final getPiecewiseValue(Lcom/materialkolor/hct/Hct;[D[D)D
    .locals 4

    const-string p0, "sourceColorHct"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "hueBreakpoints"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "hues"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 356
    array-length p0, p2

    add-int/lit8 p0, p0, -0x1

    array-length v0, p3

    invoke-static {p0, v0}, Ljava/lang/Math;->min(II)I

    move-result p0

    .line 357
    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v0

    const/4 p1, 0x0

    :goto_0
    if-ge p1, p0, :cond_1

    .line 359
    aget-wide v2, p2, p1

    cmpl-double v2, v0, v2

    if-ltz v2, :cond_0

    add-int/lit8 v2, p1, 0x1

    aget-wide v2, p2, v2

    cmpg-double v2, v0, v2

    if-gez v2, :cond_0

    .line 360
    sget-object p0, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    aget-wide p1, p3, p1

    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(D)D

    move-result-wide p0

    return-wide p0

    :cond_0
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_1
    return-wide v0
.end method

.method public final getRotatedHue(Lcom/materialkolor/hct/Hct;[D[D)D
    .locals 2

    const-string v0, "sourceColorHct"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hueBreakpoints"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "rotations"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 400
    invoke-virtual {p0, p1, p2, p3}, Lcom/materialkolor/scheme/DynamicScheme$Companion;->getPiecewiseValue(Lcom/materialkolor/hct/Hct;[D[D)D

    move-result-wide v0

    .line 401
    array-length p0, p2

    add-int/lit8 p0, p0, -0x1

    array-length p2, p3

    invoke-static {p0, p2}, Ljava/lang/Math;->min(II)I

    move-result p0

    if-gtz p0, :cond_0

    const-wide/16 v0, 0x0

    .line 406
    :cond_0
    sget-object p0, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide p1

    add-double/2addr p1, v0

    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(D)D

    move-result-wide p0

    return-wide p0
.end method
