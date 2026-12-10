.class public final Lcom/materialkolor/temperature/TemperatureCache$Companion;
.super Ljava/lang/Object;
.source "TemperatureCache.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/temperature/TemperatureCache;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\u0005H\u0002\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/materialkolor/temperature/TemperatureCache$Companion;",
        "",
        "<init>",
        "()V",
        "rawTemperature",
        "",
        "color",
        "Lcom/materialkolor/hct/Hct;",
        "isBetween",
        "",
        "angle",
        "a",
        "b",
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

    .line 289
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$isBetween(Lcom/materialkolor/temperature/TemperatureCache$Companion;DDD)Z
    .locals 0

    .line 289
    invoke-direct/range {p0 .. p6}, Lcom/materialkolor/temperature/TemperatureCache$Companion;->isBetween(DDD)Z

    move-result p0

    return p0
.end method

.method private final isBetween(DDD)Z
    .locals 2

    cmpg-double p0, p3, p5

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-gez p0, :cond_1

    cmpg-double p0, p3, p1

    if-gtz p0, :cond_0

    cmpg-double p0, p1, p5

    if-gtz p0, :cond_0

    return v0

    :cond_0
    return v1

    :cond_1
    cmpg-double p0, p3, p1

    if-lez p0, :cond_3

    cmpg-double p0, p1, p5

    if-gtz p0, :cond_2

    goto :goto_0

    :cond_2
    return v1

    :cond_3
    :goto_0
    return v0
.end method


# virtual methods
.method public final rawTemperature(Lcom/materialkolor/hct/Hct;)D
    .locals 7

    const-string p0, "color"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 305
    sget-object p0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->toInt()I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/materialkolor/utils/ColorUtils;->labFromArgb(I)[D

    move-result-object p0

    .line 306
    sget-object p1, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    sget-object v0, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    const/4 v1, 0x2

    aget-wide v2, p0, v1

    const/4 v4, 0x1

    aget-wide v5, p0, v4

    invoke-static {v2, v3, v5, v6}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lcom/materialkolor/utils/MathUtils;->toDegrees(D)D

    move-result-wide v2

    invoke-virtual {p1, v2, v3}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(D)D

    move-result-wide v2

    .line 307
    aget-wide v4, p0, v4

    aget-wide p0, p0, v1

    invoke-static {v4, v5, p0, p1}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide p0

    const-wide v0, 0x3ff11eb851eb851fL    # 1.07

    .line 312
    invoke-static {p0, p1, v0, v1}, Ljava/lang/Math;->pow(DD)D

    move-result-wide p0

    const-wide v0, 0x3f947ae147ae147bL    # 0.02

    mul-double/2addr p0, v0

    .line 313
    sget-object v0, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    sget-object v1, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    const-wide/high16 v4, 0x4049000000000000L    # 50.0

    sub-double/2addr v2, v4

    invoke-virtual {v1, v2, v3}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(D)D

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/materialkolor/utils/MathUtils;->toRadians(D)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    move-result-wide v0

    mul-double/2addr p0, v0

    const-wide/high16 v0, -0x4020000000000000L    # -0.5

    add-double/2addr p0, v0

    return-wide p0
.end method
