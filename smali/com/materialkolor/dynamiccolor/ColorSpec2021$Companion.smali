.class public final Lcom/materialkolor/dynamiccolor/ColorSpec2021$Companion;
.super Ljava/lang/Object;
.source "ColorSpec2021.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/dynamiccolor/ColorSpec2021;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J(\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/materialkolor/dynamiccolor/ColorSpec2021$Companion;",
        "",
        "<init>",
        "()V",
        "isMonochrome",
        "",
        "scheme",
        "Lcom/materialkolor/scheme/DynamicScheme;",
        "findDesiredChromaByTone",
        "",
        "hue",
        "chroma",
        "tone",
        "byDecreasingTone",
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

    .line 1402
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/materialkolor/dynamiccolor/ColorSpec2021$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$findDesiredChromaByTone(Lcom/materialkolor/dynamiccolor/ColorSpec2021$Companion;DDDZ)D
    .locals 0

    .line 1402
    invoke-direct/range {p0 .. p7}, Lcom/materialkolor/dynamiccolor/ColorSpec2021$Companion;->findDesiredChromaByTone(DDDZ)D

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$isMonochrome(Lcom/materialkolor/dynamiccolor/ColorSpec2021$Companion;Lcom/materialkolor/scheme/DynamicScheme;)Z
    .locals 0

    .line 1402
    invoke-direct {p0, p1}, Lcom/materialkolor/dynamiccolor/ColorSpec2021$Companion;->isMonochrome(Lcom/materialkolor/scheme/DynamicScheme;)Z

    move-result p0

    return p0
.end method

.method private final findDesiredChromaByTone(DDDZ)D
    .locals 9

    .line 1413
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    move-wide v1, p1

    move-wide v3, p3

    move-wide v5, p5

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    .line 1414
    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v0

    cmpg-double v0, v0, p3

    if-gez v0, :cond_5

    .line 1415
    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v0

    move-wide v7, v0

    move-wide v0, p5

    .line 1416
    :goto_0
    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v2

    cmpg-double v2, v2, p3

    if-gez v2, :cond_4

    if-eqz p7, :cond_0

    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    goto :goto_1

    :cond_0
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    :goto_1
    add-double v5, v0, v2

    .line 1418
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    move-wide v1, p1

    move-wide v3, p3

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object v0

    .line 1419
    invoke-virtual {v0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v1

    cmpl-double v1, v7, v1

    if-lez v1, :cond_1

    goto :goto_2

    .line 1422
    :cond_1
    invoke-virtual {v0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v1

    sub-double/2addr v1, p3

    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    move-result-wide v1

    const-wide v3, 0x3fd999999999999aL    # 0.4

    cmpg-double v1, v1, v3

    if-gez v1, :cond_2

    :goto_2
    return-wide v5

    .line 1426
    :cond_2
    invoke-virtual {v0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v1

    sub-double/2addr v1, p3

    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    move-result-wide v1

    .line 1427
    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v3

    sub-double/2addr v3, p3

    invoke-static {v3, v4}, Ljava/lang/Math;->abs(D)D

    move-result-wide v3

    cmpg-double v1, v1, v3

    if-gez v1, :cond_3

    move-object p0, v0

    .line 1431
    :cond_3
    invoke-virtual {v0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v0

    invoke-static {v7, v8, v0, v1}, Ljava/lang/Math;->max(DD)D

    move-result-wide v7

    move-wide v0, v5

    goto :goto_0

    :cond_4
    return-wide v0

    :cond_5
    return-wide p5
.end method

.method private final isMonochrome(Lcom/materialkolor/scheme/DynamicScheme;)Z
    .locals 0

    .line 1403
    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getVariant()Lcom/materialkolor/scheme/Variant;

    move-result-object p0

    sget-object p1, Lcom/materialkolor/scheme/Variant;->MONOCHROME:Lcom/materialkolor/scheme/Variant;

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method
