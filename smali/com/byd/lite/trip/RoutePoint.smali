.class public final Lcom/byd/lite/trip/RoutePoint;
.super Ljava/lang/Object;
.source "RoutePreview.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000c\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\u0008"
    }
    d2 = {
        "Lcom/byd/lite/trip/RoutePoint;",
        "",
        "lat",
        "",
        "lng",
        "<init>",
        "(DD)V",
        "getLat",
        "()D",
        "getLng",
        "component1",
        "component2",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        ""
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final lat:D

.field private final lng:D


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method public constructor <init>(DD)V
    .registers 5

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/byd/lite/trip/RoutePoint;->lat:D

    iput-wide p3, p0, Lcom/byd/lite/trip/RoutePoint;->lng:D

    return-void
.end method

.method public static synthetic copy$default(Lcom/byd/lite/trip/RoutePoint;DDILjava/lang/Object;)Lcom/byd/lite/trip/RoutePoint;
    .registers 7

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_6

    iget-wide p1, p0, Lcom/byd/lite/trip/RoutePoint;->lat:D

    :cond_6
    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_c

    iget-wide p3, p0, Lcom/byd/lite/trip/RoutePoint;->lng:D

    :cond_c
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/byd/lite/trip/RoutePoint;->copy(DD)Lcom/byd/lite/trip/RoutePoint;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()D
    .registers 3

    iget-wide v0, p0, Lcom/byd/lite/trip/RoutePoint;->lat:D

    return-wide v0
.end method

.method public final component2()D
    .registers 3

    iget-wide v0, p0, Lcom/byd/lite/trip/RoutePoint;->lng:D

    return-wide v0
.end method

.method public final copy(DD)Lcom/byd/lite/trip/RoutePoint;
    .registers 5

    new-instance p0, Lcom/byd/lite/trip/RoutePoint;

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/byd/lite/trip/RoutePoint;-><init>(DD)V

    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 9

    const/4 v0, 0x1

    if-ne p0, p1, :cond_4

    return v0

    :cond_4
    instance-of v1, p1, Lcom/byd/lite/trip/RoutePoint;

    const/4 v2, 0x0

    if-nez v1, :cond_a

    return v2

    :cond_a
    check-cast p1, Lcom/byd/lite/trip/RoutePoint;

    iget-wide v3, p0, Lcom/byd/lite/trip/RoutePoint;->lat:D

    iget-wide v5, p1, Lcom/byd/lite/trip/RoutePoint;->lat:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_17

    return v2

    :cond_17
    iget-wide v3, p0, Lcom/byd/lite/trip/RoutePoint;->lng:D

    iget-wide p0, p1, Lcom/byd/lite/trip/RoutePoint;->lng:D

    invoke-static {v3, v4, p0, p1}, Ljava/lang/Double;->compare(DD)I

    move-result p0

    if-eqz p0, :cond_22

    return v2

    :cond_22
    return v0
.end method

.method public final getLat()D
    .registers 3

    .line 23
    iget-wide v0, p0, Lcom/byd/lite/trip/RoutePoint;->lat:D

    return-wide v0
.end method

.method public final getLng()D
    .registers 3

    .line 23
    iget-wide v0, p0, Lcom/byd/lite/trip/RoutePoint;->lng:D

    return-wide v0
.end method

.method public hashCode()I
    .registers 4

    iget-wide v0, p0, Lcom/byd/lite/trip/RoutePoint;->lat:D

    invoke-static {v0, v1}, Ljava/lang/Double;->hashCode(D)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lcom/byd/lite/trip/RoutePoint;->lng:D

    invoke-static {v1, v2}, Ljava/lang/Double;->hashCode(D)I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 6

    iget-wide v0, p0, Lcom/byd/lite/trip/RoutePoint;->lat:D

    iget-wide v2, p0, Lcom/byd/lite/trip/RoutePoint;->lng:D

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v4, "RoutePoint(lat="

    invoke-direct {p0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v0, ", lng="

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
