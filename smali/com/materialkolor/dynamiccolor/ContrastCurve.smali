.class public final Lcom/materialkolor/dynamiccolor/ContrastCurve;
.super Ljava/lang/Object;
.source "ContrastCurve.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000e\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\u000c2\u0008\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010\u000e\u001a\u00020\u000fH\u0016J\u0008\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/materialkolor/dynamiccolor/ContrastCurve;",
        "",
        "low",
        "",
        "normal",
        "medium",
        "high",
        "<init>",
        "(DDDD)V",
        "get",
        "contrastLevel",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "",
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


# instance fields
.field private final high:D

.field private final low:D

.field private final medium:D

.field private final normal:D


# direct methods
.method public constructor <init>(DDDD)V
    .locals 0

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 36
    iput-wide p1, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->low:D

    .line 37
    iput-wide p3, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->normal:D

    .line 38
    iput-wide p5, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->medium:D

    .line 39
    iput-wide p7, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->high:D

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/materialkolor/dynamiccolor/ContrastCurve;

    iget-wide v3, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->low:D

    iget-wide v5, p1, Lcom/materialkolor/dynamiccolor/ContrastCurve;->low:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget-wide v3, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->normal:D

    iget-wide v5, p1, Lcom/materialkolor/dynamiccolor/ContrastCurve;->normal:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->medium:D

    iget-wide v5, p1, Lcom/materialkolor/dynamiccolor/ContrastCurve;->medium:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget-wide v3, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->high:D

    iget-wide p0, p1, Lcom/materialkolor/dynamiccolor/ContrastCurve;->high:D

    invoke-static {v3, v4, p0, p1}, Ljava/lang/Double;->compare(DD)I

    move-result p0

    if-eqz p0, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final get(D)D
    .locals 14

    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    cmpg-double v2, p1, v0

    if-gtz v2, :cond_0

    .line 50
    iget-wide v0, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->low:D

    return-wide v0

    :cond_0
    const-wide/16 v2, 0x0

    cmpg-double v4, p1, v2

    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    if-gez v4, :cond_1

    .line 51
    sget-object v7, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    iget-wide v8, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->low:D

    iget-wide v10, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->normal:D

    sub-double v0, p1, v0

    div-double v12, v0, v5

    invoke-virtual/range {v7 .. v13}, Lcom/materialkolor/utils/MathUtils;->lerp(DDD)D

    move-result-wide v0

    return-wide v0

    :cond_1
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    cmpg-double v4, p1, v0

    if-gez v4, :cond_2

    .line 52
    sget-object v7, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    iget-wide v8, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->normal:D

    iget-wide v10, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->medium:D

    sub-double v2, p1, v2

    div-double v12, v2, v0

    invoke-virtual/range {v7 .. v13}, Lcom/materialkolor/utils/MathUtils;->lerp(DDD)D

    move-result-wide v0

    return-wide v0

    :cond_2
    cmpg-double v2, p1, v5

    if-gez v2, :cond_3

    .line 53
    sget-object v3, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    iget-wide v4, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->medium:D

    iget-wide v6, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->high:D

    sub-double v8, p1, v0

    div-double/2addr v8, v0

    invoke-virtual/range {v3 .. v9}, Lcom/materialkolor/utils/MathUtils;->lerp(DDD)D

    move-result-wide v0

    return-wide v0

    .line 54
    :cond_3
    iget-wide v0, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->high:D

    return-wide v0
.end method

.method public hashCode()I
    .locals 3

    iget-wide v0, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->low:D

    invoke-static {v0, v1}, Ljava/lang/Double;->hashCode(D)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->normal:D

    invoke-static {v1, v2}, Ljava/lang/Double;->hashCode(D)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->medium:D

    invoke-static {v1, v2}, Ljava/lang/Double;->hashCode(D)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->high:D

    invoke-static {v1, v2}, Ljava/lang/Double;->hashCode(D)I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    iget-wide v0, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->low:D

    iget-wide v2, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->normal:D

    iget-wide v4, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->medium:D

    iget-wide v6, p0, Lcom/materialkolor/dynamiccolor/ContrastCurve;->high:D

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v8, "ContrastCurve(low="

    invoke-direct {p0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ", normal="

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ", medium="

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ", high="

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ")"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
