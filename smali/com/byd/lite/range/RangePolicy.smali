.class public final Lcom/byd/lite/range/RangePolicy;
.super Ljava/lang/Object;
.source "RangePolicy.java"


# static fields
.field public static final OBS_MAX:J = 0x1b7740L

.field public static final RESULT_MAX:J = 0x240c8400L


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static estimate(JJIZJD)I
    .registers 16

    const-wide/16 v0, 0x0

    cmp-long p5, p2, v0

    if-lez p5, :cond_49

    cmp-long p5, p2, p0

    if-gtz p5, :cond_49

    sub-long v2, p0, p2

    const-wide/32 v4, 0x1b7740

    cmp-long p5, v2, v4

    if-gtz p5, :cond_49

    cmp-long p5, p6, v0

    if-lez p5, :cond_49

    cmp-long p5, p6, p0

    if-gtz p5, :cond_49

    sub-long/2addr p0, p6

    const-wide/32 v0, 0x240c8400

    cmp-long p0, p0, v0

    if-gtz p0, :cond_49

    cmp-long p0, p2, p6

    if-ltz p0, :cond_49

    if-ltz p4, :cond_49

    const/16 p0, 0x64

    if-gt p4, p0, :cond_49

    .line 7
    invoke-static {p8, p9}, Ljava/lang/Double;->isFinite(D)Z

    move-result p0

    if-eqz p0, :cond_49

    const-wide/high16 p0, 0x3ff0000000000000L    # 1.0

    cmpg-double p0, p8, p0

    if-ltz p0, :cond_49

    const-wide p0, 0x40a7700000000000L    # 3000.0

    cmpl-double p0, p8, p0

    if-lez p0, :cond_43

    goto :goto_49

    .line 8
    :cond_43
    invoke-static {p8, p9}, Ljava/lang/Math;->round(D)J

    move-result-wide p0

    long-to-int p0, p0

    return p0

    :cond_49
    :goto_49
    const/4 p0, -0x1

    return p0
.end method
