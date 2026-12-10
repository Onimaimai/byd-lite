.class public final Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;
.super Ljava/lang/Object;
.source "ColorSpec2025.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/dynamiccolor/ColorSpec2025;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\rH\u0002J*\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\rH\u0002J \u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;",
        "",
        "<init>",
        "()V",
        "findBestToneForChroma",
        "",
        "hue",
        "chroma",
        "tone",
        "byDecreasingTone",
        "",
        "tMaxC",
        "palette",
        "Lcom/materialkolor/palettes/TonalPalette;",
        "lowerBound",
        "upperBound",
        "chromaMultiplier",
        "tMinC",
        "getContrastCurve",
        "Lcom/materialkolor/dynamiccolor/ContrastCurve;",
        "defaultContrast",
        "getExpressiveNeutralHue",
        "sourceColorHct",
        "Lcom/materialkolor/hct/Hct;",
        "getExpressiveNeutralChroma",
        "isDark",
        "platform",
        "Lcom/materialkolor/scheme/DynamicScheme$Platform;",
        "getVibrantNeutralHue",
        "getVibrantNeutralChroma",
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

    .line 2269
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$getContrastCurve(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;D)Lcom/materialkolor/dynamiccolor/ContrastCurve;
    .locals 0

    .line 2269
    invoke-direct {p0, p1, p2}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->getContrastCurve(D)Lcom/materialkolor/dynamiccolor/ContrastCurve;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getExpressiveNeutralChroma(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;)D
    .locals 0

    .line 2269
    invoke-direct {p0, p1, p2, p3}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->getExpressiveNeutralChroma(Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;)D

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$getExpressiveNeutralHue(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;Lcom/materialkolor/hct/Hct;)D
    .locals 0

    .line 2269
    invoke-direct {p0, p1}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->getExpressiveNeutralHue(Lcom/materialkolor/hct/Hct;)D

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$getVibrantNeutralChroma(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/DynamicScheme$Platform;)D
    .locals 0

    .line 2269
    invoke-direct {p0, p1, p2}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->getVibrantNeutralChroma(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/DynamicScheme$Platform;)D

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$getVibrantNeutralHue(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;Lcom/materialkolor/hct/Hct;)D
    .locals 0

    .line 2269
    invoke-direct {p0, p1}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->getVibrantNeutralHue(Lcom/materialkolor/hct/Hct;)D

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$tMaxC(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;Lcom/materialkolor/palettes/TonalPalette;)D
    .locals 0

    .line 2269
    invoke-direct {p0, p1}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->tMaxC(Lcom/materialkolor/palettes/TonalPalette;)D

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$tMaxC(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;Lcom/materialkolor/palettes/TonalPalette;DDD)D
    .locals 0

    .line 2269
    invoke-direct/range {p0 .. p7}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->tMaxC(Lcom/materialkolor/palettes/TonalPalette;DDD)D

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$tMinC(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;Lcom/materialkolor/palettes/TonalPalette;)D
    .locals 0

    .line 2269
    invoke-direct {p0, p1}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->tMinC(Lcom/materialkolor/palettes/TonalPalette;)D

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$tMinC(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;Lcom/materialkolor/palettes/TonalPalette;DD)D
    .locals 0

    .line 2269
    invoke-direct/range {p0 .. p5}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->tMinC(Lcom/materialkolor/palettes/TonalPalette;DD)D

    move-result-wide p0

    return-wide p0
.end method

.method private final findBestToneForChroma(DDDZ)D
    .locals 9

    .line 2278
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    move-wide v1, p1

    move-wide v3, p3

    move-wide v5, p5

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    move-wide v0, p5

    :goto_0
    move-wide v7, v0

    .line 2279
    :goto_1
    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v2

    cmpg-double v2, v2, p3

    if-gez v2, :cond_2

    const-wide/16 v2, 0x0

    cmpg-double v2, v2, v0

    if-gtz v2, :cond_2

    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    cmpg-double v2, v0, v2

    if-gtz v2, :cond_2

    if-eqz p7, :cond_0

    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    goto :goto_2

    :cond_0
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    :goto_2
    add-double v5, v0, v2

    .line 2284
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    move-wide v1, p1

    move-wide v3, p3

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object v0

    .line 2285
    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v1

    invoke-virtual {v0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v3

    cmpg-double v1, v1, v3

    if-gez v1, :cond_1

    move-object p0, v0

    move-wide v0, v5

    goto :goto_0

    :cond_1
    move-wide v0, v5

    goto :goto_1

    :cond_2
    return-wide v7
.end method

.method private final getContrastCurve(D)Lcom/materialkolor/dynamiccolor/ContrastCurve;
    .locals 10

    const-wide/high16 v0, 0x3ff8000000000000L    # 1.5

    cmpg-double p0, p1, v0

    if-nez p0, :cond_0

    .line 2320
    new-instance v0, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    const-wide/high16 v5, 0x4008000000000000L    # 3.0

    const-wide/high16 v7, 0x4016000000000000L    # 5.5

    const-wide/high16 v1, 0x3ff8000000000000L    # 1.5

    const-wide/high16 v3, 0x3ff8000000000000L    # 1.5

    invoke-direct/range {v0 .. v8}, Lcom/materialkolor/dynamiccolor/ContrastCurve;-><init>(DDDD)V

    return-object v0

    :cond_0
    const-wide/high16 v0, 0x4008000000000000L    # 3.0

    cmpg-double p0, p1, v0

    if-nez p0, :cond_1

    .line 2321
    new-instance v0, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    const-wide/high16 v5, 0x4012000000000000L    # 4.5

    const-wide/high16 v7, 0x401c000000000000L    # 7.0

    const-wide/high16 v1, 0x4008000000000000L    # 3.0

    const-wide/high16 v3, 0x4008000000000000L    # 3.0

    invoke-direct/range {v0 .. v8}, Lcom/materialkolor/dynamiccolor/ContrastCurve;-><init>(DDDD)V

    return-object v0

    :cond_1
    const-wide/high16 v0, 0x4012000000000000L    # 4.5

    cmpg-double p0, p1, v0

    if-nez p0, :cond_2

    .line 2322
    new-instance v0, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    const-wide/high16 v5, 0x401c000000000000L    # 7.0

    const-wide/high16 v7, 0x4026000000000000L    # 11.0

    const-wide/high16 v1, 0x4012000000000000L    # 4.5

    const-wide/high16 v3, 0x4012000000000000L    # 4.5

    invoke-direct/range {v0 .. v8}, Lcom/materialkolor/dynamiccolor/ContrastCurve;-><init>(DDDD)V

    return-object v0

    :cond_2
    const-wide/high16 v0, 0x4018000000000000L    # 6.0

    cmpg-double p0, p1, v0

    if-nez p0, :cond_3

    .line 2323
    new-instance v0, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    const-wide/high16 v5, 0x401c000000000000L    # 7.0

    const-wide/high16 v7, 0x4026000000000000L    # 11.0

    const-wide/high16 v1, 0x4018000000000000L    # 6.0

    const-wide/high16 v3, 0x4018000000000000L    # 6.0

    invoke-direct/range {v0 .. v8}, Lcom/materialkolor/dynamiccolor/ContrastCurve;-><init>(DDDD)V

    return-object v0

    :cond_3
    const-wide/high16 v0, 0x401c000000000000L    # 7.0

    cmpg-double p0, p1, v0

    if-nez p0, :cond_4

    .line 2324
    new-instance v0, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    const-wide/high16 v5, 0x4026000000000000L    # 11.0

    const-wide/high16 v7, 0x4035000000000000L    # 21.0

    const-wide/high16 v1, 0x401c000000000000L    # 7.0

    const-wide/high16 v3, 0x401c000000000000L    # 7.0

    invoke-direct/range {v0 .. v8}, Lcom/materialkolor/dynamiccolor/ContrastCurve;-><init>(DDDD)V

    return-object v0

    :cond_4
    const-wide/high16 v0, 0x4022000000000000L    # 9.0

    cmpg-double p0, p1, v0

    if-nez p0, :cond_5

    .line 2325
    new-instance v0, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    const-wide/high16 v5, 0x4026000000000000L    # 11.0

    const-wide/high16 v7, 0x4035000000000000L    # 21.0

    const-wide/high16 v1, 0x4022000000000000L    # 9.0

    const-wide/high16 v3, 0x4022000000000000L    # 9.0

    invoke-direct/range {v0 .. v8}, Lcom/materialkolor/dynamiccolor/ContrastCurve;-><init>(DDDD)V

    return-object v0

    :cond_5
    const-wide/high16 v0, 0x4026000000000000L    # 11.0

    cmpg-double p0, p1, v0

    if-nez p0, :cond_6

    .line 2326
    new-instance v0, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    const-wide/high16 v5, 0x4035000000000000L    # 21.0

    const-wide/high16 v7, 0x4035000000000000L    # 21.0

    const-wide/high16 v1, 0x4026000000000000L    # 11.0

    const-wide/high16 v3, 0x4026000000000000L    # 11.0

    invoke-direct/range {v0 .. v8}, Lcom/materialkolor/dynamiccolor/ContrastCurve;-><init>(DDDD)V

    return-object v0

    :cond_6
    const-wide/high16 v0, 0x4035000000000000L    # 21.0

    cmpg-double p0, p1, v0

    if-nez p0, :cond_7

    .line 2327
    new-instance v0, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    const-wide/high16 v5, 0x4035000000000000L    # 21.0

    const-wide/high16 v7, 0x4035000000000000L    # 21.0

    const-wide/high16 v1, 0x4035000000000000L    # 21.0

    const-wide/high16 v3, 0x4035000000000000L    # 21.0

    invoke-direct/range {v0 .. v8}, Lcom/materialkolor/dynamiccolor/ContrastCurve;-><init>(DDDD)V

    return-object v0

    .line 2328
    :cond_7
    new-instance v1, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    const-wide/high16 v6, 0x401c000000000000L    # 7.0

    const-wide/high16 v8, 0x4035000000000000L    # 21.0

    move-wide v4, p1

    move-wide v2, p1

    invoke-direct/range {v1 .. v9}, Lcom/materialkolor/dynamiccolor/ContrastCurve;-><init>(DDDD)V

    return-object v1
.end method

.method private final getExpressiveNeutralChroma(Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;)D
    .locals 1

    .line 2343
    invoke-direct {p0, p1}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->getExpressiveNeutralHue(Lcom/materialkolor/hct/Hct;)D

    move-result-wide p0

    .line 2346
    sget-object v0, Lcom/materialkolor/scheme/DynamicScheme$Platform;->PHONE:Lcom/materialkolor/scheme/DynamicScheme$Platform;

    if-ne p3, v0, :cond_2

    if-eqz p2, :cond_1

    .line 2348
    sget-object p2, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {p2, p0, p1}, Lcom/materialkolor/hct/Hct$Companion;->isYellow(D)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x6

    goto :goto_0

    :cond_0
    const/16 p0, 0xe

    goto :goto_0

    :cond_1
    const/16 p0, 0x12

    goto :goto_0

    :cond_2
    const/16 p0, 0xc

    :goto_0
    int-to-double p0, p0

    return-wide p0
.end method

.method private final getExpressiveNeutralHue(Lcom/materialkolor/hct/Hct;)D
    .locals 2

    .line 2332
    sget-object p0, Lcom/materialkolor/scheme/DynamicScheme;->Companion:Lcom/materialkolor/scheme/DynamicScheme$Companion;

    const/4 v0, 0x7

    .line 2334
    new-array v0, v0, [D

    fill-array-data v0, :array_0

    const/4 v1, 0x6

    .line 2335
    new-array v1, v1, [D

    fill-array-data v1, :array_1

    .line 2332
    invoke-virtual {p0, p1, v0, v1}, Lcom/materialkolor/scheme/DynamicScheme$Companion;->getRotatedHue(Lcom/materialkolor/hct/Hct;[D[D)D

    move-result-wide p0

    return-wide p0

    nop

    :array_0
    .array-data 8
        0x0
        0x4051c00000000000L    # 71.0
        0x405f000000000000L    # 124.0
        0x406fa00000000000L    # 253.0
        0x4071600000000000L    # 278.0
        0x4072c00000000000L    # 300.0
        0x4076800000000000L    # 360.0
    .end array-data

    :array_1
    .array-data 8
        0x4024000000000000L    # 10.0
        0x0
        0x4024000000000000L    # 10.0
        0x0
        0x4024000000000000L    # 10.0
        0x0
    .end array-data
.end method

.method private final getVibrantNeutralChroma(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/DynamicScheme$Platform;)D
    .locals 2

    .line 2369
    invoke-direct {p0, p1}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->getVibrantNeutralHue(Lcom/materialkolor/hct/Hct;)D

    move-result-wide p0

    .line 2370
    sget-object v0, Lcom/materialkolor/scheme/DynamicScheme$Platform;->PHONE:Lcom/materialkolor/scheme/DynamicScheme$Platform;

    const/16 v1, 0x1c

    if-ne p2, v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object p2, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {p2, p0, p1}, Lcom/materialkolor/hct/Hct$Companion;->isBlue(D)Z

    move-result p0

    if-eqz p0, :cond_1

    goto :goto_0

    :cond_1
    const/16 v1, 0x14

    :goto_0
    int-to-double p0, v1

    return-wide p0
.end method

.method private final getVibrantNeutralHue(Lcom/materialkolor/hct/Hct;)D
    .locals 2

    .line 2359
    sget-object p0, Lcom/materialkolor/scheme/DynamicScheme;->Companion:Lcom/materialkolor/scheme/DynamicScheme$Companion;

    const/4 v0, 0x6

    .line 2361
    new-array v0, v0, [D

    fill-array-data v0, :array_0

    const/4 v1, 0x5

    .line 2362
    new-array v1, v1, [D

    fill-array-data v1, :array_1

    .line 2359
    invoke-virtual {p0, p1, v0, v1}, Lcom/materialkolor/scheme/DynamicScheme$Companion;->getRotatedHue(Lcom/materialkolor/hct/Hct;[D[D)D

    move-result-wide p0

    return-wide p0

    nop

    :array_0
    .array-data 8
        0x0
        0x4043000000000000L    # 38.0
        0x405a400000000000L    # 105.0
        0x4061800000000000L    # 140.0
        0x4074d00000000000L    # 333.0
        0x4076800000000000L    # 360.0
    .end array-data

    :array_1
    .array-data 8
        -0x3fd4000000000000L    # -14.0
        0x4024000000000000L    # 10.0
        -0x3fd4000000000000L    # -14.0
        0x4024000000000000L    # 10.0
        -0x3fd4000000000000L    # -14.0
    .end array-data
.end method

.method private final tMaxC(Lcom/materialkolor/palettes/TonalPalette;)D
    .locals 10

    const/16 v8, 0x8

    const/4 v9, 0x0

    const-wide/16 v2, 0x0

    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    const-wide/16 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    .line 2293
    invoke-static/range {v0 .. v9}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->tMaxC$default(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;Lcom/materialkolor/palettes/TonalPalette;DDDILjava/lang/Object;)D

    move-result-wide p0

    return-wide p0
.end method

.method private final tMaxC(Lcom/materialkolor/palettes/TonalPalette;DDD)D
    .locals 8

    .line 2302
    invoke-virtual {p1}, Lcom/materialkolor/palettes/TonalPalette;->getHue()D

    move-result-wide v1

    invoke-virtual {p1}, Lcom/materialkolor/palettes/TonalPalette;->getChroma()D

    move-result-wide v3

    mul-double/2addr v3, p6

    const-wide/high16 v5, 0x4059000000000000L    # 100.0

    const/4 v7, 0x1

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->findBestToneForChroma(DDDZ)D

    move-result-wide p0

    .line 2304
    invoke-static/range {p0 .. p5}, Lkotlin/ranges/RangesKt;->coerceIn(DDD)D

    move-result-wide p0

    return-wide p0
.end method

.method static synthetic tMaxC$default(Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;Lcom/materialkolor/palettes/TonalPalette;DDDILjava/lang/Object;)D
    .locals 10

    and-int/lit8 v0, p8, 0x8

    if-eqz v0, :cond_0

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    move-wide v8, v0

    goto :goto_0

    :cond_0
    move-wide/from16 v8, p6

    :goto_0
    move-object v2, p0

    move-object v3, p1

    move-wide v4, p2

    move-wide v6, p4

    .line 2295
    invoke-direct/range {v2 .. v9}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->tMaxC(Lcom/materialkolor/palettes/TonalPalette;DDD)D

    move-result-wide p0

    return-wide p0
.end method

.method private final tMinC(Lcom/materialkolor/palettes/TonalPalette;)D
    .locals 6

    const-wide/16 v2, 0x0

    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    move-object v0, p0

    move-object v1, p1

    .line 2307
    invoke-direct/range {v0 .. v5}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->tMinC(Lcom/materialkolor/palettes/TonalPalette;DD)D

    move-result-wide p0

    return-wide p0
.end method

.method private final tMinC(Lcom/materialkolor/palettes/TonalPalette;DD)D
    .locals 8

    .line 2314
    invoke-virtual {p1}, Lcom/materialkolor/palettes/TonalPalette;->getHue()D

    move-result-wide v1

    invoke-virtual {p1}, Lcom/materialkolor/palettes/TonalPalette;->getChroma()D

    move-result-wide v3

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lcom/materialkolor/dynamiccolor/ColorSpec2025$Companion;->findBestToneForChroma(DDDZ)D

    move-result-wide p0

    .line 2315
    invoke-static/range {p0 .. p5}, Lkotlin/ranges/RangesKt;->coerceIn(DDD)D

    move-result-wide p0

    return-wide p0
.end method
