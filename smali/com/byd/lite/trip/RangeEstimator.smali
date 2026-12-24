.class public final Lcom/byd/lite/trip/RangeEstimator;
.super Ljava/lang/Object;
.source "RangeEstimator.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/byd/lite/trip/RangeEstimator$Sample;,
        Lcom/byd/lite/trip/RangeEstimator$Result;
    }
.end annotation


# static fields
.field public static final MAX_EDGE_MS:J = 0x493e0L

.field public static final MAX_GAP_MS:J = 0xdbba0L

.field public static final TRIP_MAX_GAP_MS:J = 0x2932e0L


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static compute(JJDLjava/util/List;IIZ)Lcom/byd/lite/trip/RangeEstimator$Result;
    .registers 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJD",
            "Ljava/util/List<",
            "Lcom/byd/lite/trip/RangeEstimator$Sample;",
            ">;IIZ)",
            "Lcom/byd/lite/trip/RangeEstimator$Result;"
        }
    .end annotation

    move-object/from16 v0, p6

    move/from16 v1, p8

    .line 74
    invoke-interface/range {p6 .. p7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/byd/lite/trip/RangeEstimator$Sample;

    const/4 v3, 0x0

    move/from16 v4, p7

    move-object v5, v3

    :goto_e
    if-gt v4, v1, :cond_55

    .line 76
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/byd/lite/trip/RangeEstimator$Sample;

    if-eqz p9, :cond_21

    .line 77
    iget-boolean v7, v6, Lcom/byd/lite/trip/RangeEstimator$Sample;->trusted:Z

    if-eqz v7, :cond_20

    iget-boolean v7, v6, Lcom/byd/lite/trip/RangeEstimator$Sample;->charging:Z

    if-eqz v7, :cond_21

    :cond_20
    return-object v3

    .line 78
    :cond_21
    iget v7, v6, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    if-ltz v7, :cond_54

    iget v7, v6, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    const/16 v8, 0x64

    if-le v7, v8, :cond_2c

    goto :goto_54

    :cond_2c
    if-eqz v5, :cond_50

    .line 80
    iget-wide v7, v6, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    iget-wide v9, v5, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    sub-long/2addr v7, v9

    const-wide/32 v9, 0x2932e0

    cmp-long v7, v7, v9

    if-lez v7, :cond_3b

    return-object v3

    .line 81
    :cond_3b
    iget v7, v6, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    iget v8, v5, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    if-le v7, v8, :cond_50

    .line 86
    iget v7, v6, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    iget v5, v5, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    sub-int/2addr v7, v5

    const/4 v5, 0x1

    if-gt v7, v5, :cond_4f

    iget v5, v6, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    iget v7, v2, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    if-le v5, v7, :cond_50

    :cond_4f
    return-object v3

    :cond_50
    add-int/lit8 v4, v4, 0x1

    move-object v5, v6

    goto :goto_e

    :cond_54
    :goto_54
    return-object v3

    .line 91
    :cond_55
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/byd/lite/trip/RangeEstimator$Sample;

    .line 92
    iget v1, v2, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    iget v4, v0, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    sub-int/2addr v1, v4

    const/4 v4, 0x2

    if-ge v1, v4, :cond_64

    return-object v3

    :cond_64
    int-to-double v3, v1

    const-wide/high16 v5, 0x4059000000000000L    # 100.0

    mul-double v7, v3, v5

    div-double v7, v7, p4

    .line 95
    new-instance v9, Lcom/byd/lite/trip/RangeEstimator$Result;

    mul-double v5, v5, p4

    div-double/2addr v5, v3

    iget v10, v0, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    int-to-double v10, v10

    mul-double v10, v10, p4

    div-double/2addr v10, v3

    iget v2, v2, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    iget v0, v0, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    move/from16 p9, v0

    move/from16 p7, v1

    move/from16 p8, v2

    move-wide p3, v5

    move-wide p1, v7

    move-object p0, v9

    move-wide/from16 p5, v10

    invoke-direct/range {p0 .. p9}, Lcom/byd/lite/trip/RangeEstimator$Result;-><init>(DDDIII)V

    move-object v0, p0

    return-object v0
.end method

.method public static estimate(JJDLjava/util/List;)Lcom/byd/lite/trip/RangeEstimator$Result;
    .registers 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJD",
            "Ljava/util/List<",
            "Lcom/byd/lite/trip/RangeEstimator$Sample;",
            ">;)",
            "Lcom/byd/lite/trip/RangeEstimator$Result;"
        }
    .end annotation

    move-object/from16 v6, p6

    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    const/4 v1, 0x0

    if-lez v0, :cond_12d

    cmp-long v0, p2, p0

    if-lez v0, :cond_12d

    .line 28
    invoke-static/range {p4 .. p5}, Ljava/lang/Double;->isFinite(D)Z

    move-result v0

    if-eqz v0, :cond_12d

    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    cmpg-double v0, p4, v2

    if-ltz v0, :cond_12d

    if-eqz v6, :cond_12d

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x2

    if-ge v0, v2, :cond_24

    goto/16 :goto_12d

    :cond_24
    const/4 v0, 0x0

    move v2, v0

    .line 30
    :goto_26
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_4b

    .line 31
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/byd/lite/trip/RangeEstimator$Sample;

    if-eqz v3, :cond_4a

    if-lez v2, :cond_47

    .line 32
    iget-wide v3, v3, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    add-int/lit8 v5, v2, -0x1

    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/byd/lite/trip/RangeEstimator$Sample;

    iget-wide v7, v5, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    cmp-long v3, v3, v7

    if-gtz v3, :cond_47

    goto :goto_4a

    :cond_47
    add-int/lit8 v2, v2, 0x1

    goto :goto_26

    :cond_4a
    :goto_4a
    return-object v1

    :cond_4b
    const/4 v2, -0x1

    move v3, v0

    move v4, v2

    .line 37
    :goto_4e
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v5

    if-ge v3, v5, :cond_64

    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/byd/lite/trip/RangeEstimator$Sample;

    iget-wide v7, v5, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    cmp-long v5, v7, p0

    if-gtz v5, :cond_61

    move v4, v3

    :cond_61
    add-int/lit8 v3, v3, 0x1

    goto :goto_4e

    :cond_64
    const-wide/32 v7, 0x493e0

    if-gez v4, :cond_87

    .line 39
    :goto_69
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_87

    .line 40
    invoke-interface {v6, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/byd/lite/trip/RangeEstimator$Sample;

    .line 41
    iget-wide v9, v3, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    cmp-long v5, v9, p0

    if-lez v5, :cond_84

    iget-wide v9, v3, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    sub-long/2addr v9, p0

    cmp-long v3, v9, v7

    if-gtz v3, :cond_87

    move v4, v0

    goto :goto_87

    :cond_84
    add-int/lit8 v0, v0, 0x1

    goto :goto_69

    :cond_87
    :goto_87
    if-gez v4, :cond_8a

    return-object v1

    :cond_8a
    add-int/lit8 v0, v4, 0x1

    move v3, v0

    .line 45
    :goto_8d
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v5

    if-ge v3, v5, :cond_a4

    .line 46
    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/byd/lite/trip/RangeEstimator$Sample;

    iget-wide v9, v5, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    cmp-long v5, v9, p2

    if-ltz v5, :cond_a1

    move v2, v3

    goto :goto_a4

    :cond_a1
    add-int/lit8 v3, v3, 0x1

    goto :goto_8d

    :cond_a4
    :goto_a4
    if-gez v2, :cond_d4

    move v3, v2

    move v2, v0

    .line 49
    :goto_a8
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v5

    if-ge v2, v5, :cond_c0

    .line 50
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/byd/lite/trip/RangeEstimator$Sample;

    .line 51
    iget-wide v9, v5, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    cmp-long v5, v9, p2

    if-gez v5, :cond_c0

    add-int/lit8 v3, v2, 0x1

    move v11, v3

    move v3, v2

    move v2, v11

    goto :goto_a8

    :cond_c0
    if-ltz v3, :cond_d3

    .line 53
    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/byd/lite/trip/RangeEstimator$Sample;

    iget-wide v9, v2, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    sub-long v9, p2, v9

    cmp-long v2, v9, v7

    if-lez v2, :cond_d1

    goto :goto_d3

    :cond_d1
    move v2, v3

    goto :goto_d4

    :cond_d3
    :goto_d3
    return-object v1

    :cond_d4
    :goto_d4
    if-le v2, v0, :cond_f4

    .line 55
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/byd/lite/trip/RangeEstimator$Sample;

    iget-wide v9, v0, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    sub-long/2addr v9, p2

    cmp-long v0, v9, v7

    if-lez v0, :cond_f4

    add-int/lit8 v0, v2, -0x1

    .line 58
    invoke-interface {v6, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/byd/lite/trip/RangeEstimator$Sample;

    .line 59
    iget-wide v9, v3, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    sub-long v9, p2, v9

    cmp-long v3, v9, v7

    if-gtz v3, :cond_f4

    move v2, v0

    :cond_f4
    if-gt v2, v4, :cond_f7

    return-object v1

    .line 62
    :cond_f7
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/byd/lite/trip/RangeEstimator$Sample;

    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/byd/lite/trip/RangeEstimator$Sample;

    .line 63
    iget-wide v9, v0, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    sub-long v9, p0, v9

    cmp-long v0, v9, v7

    if-gtz v0, :cond_12d

    iget-wide v9, v3, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    sub-long/2addr v9, p2

    cmp-long v0, v9, v7

    if-lez v0, :cond_113

    goto :goto_12d

    :cond_113
    const/4 v9, 0x1

    move-wide v0, p0

    move v8, v2

    move v7, v4

    move-wide v2, p2

    move-wide/from16 v4, p4

    .line 65
    invoke-static/range {v0 .. v9}, Lcom/byd/lite/trip/RangeEstimator;->compute(JJDLjava/util/List;IIZ)Lcom/byd/lite/trip/RangeEstimator$Result;

    move-result-object v9

    if-eqz v9, :cond_121

    return-object v9

    :cond_121
    const/4 v9, 0x0

    move-wide v0, p0

    move-wide v2, p2

    move-wide/from16 v4, p4

    move-object/from16 v6, p6

    .line 70
    invoke-static/range {v0 .. v9}, Lcom/byd/lite/trip/RangeEstimator;->compute(JJDLjava/util/List;IIZ)Lcom/byd/lite/trip/RangeEstimator$Result;

    move-result-object p0

    return-object p0

    :cond_12d
    :goto_12d
    return-object v1
.end method
