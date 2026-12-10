.class public final Lcom/materialkolor/quantize/QuantizerWsmeans;
.super Ljava/lang/Object;
.source "QuantizerWsmeans.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nQuantizerWsmeans.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuantizerWsmeans.kt\ncom/materialkolor/quantize/QuantizerWsmeans\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n6321#2,2:204\n1#3:206\n*S KotlinDebug\n*F\n+ 1 QuantizerWsmeans.kt\ncom/materialkolor/quantize/QuantizerWsmeans\n*L\n119#1:204,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0004\u0008\u00c0\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J*\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/materialkolor/quantize/QuantizerWsmeans;",
        "",
        "<init>",
        "()V",
        "MAX_ITERATIONS",
        "",
        "MIN_MOVEMENT_DISTANCE",
        "",
        "quantize",
        "",
        "inputPixels",
        "",
        "startingClusters",
        "maxColors",
        "Distance",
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
.field public static final INSTANCE:Lcom/materialkolor/quantize/QuantizerWsmeans;

.field private static final MAX_ITERATIONS:I = 0xa

.field private static final MIN_MOVEMENT_DISTANCE:D = 3.0


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/materialkolor/quantize/QuantizerWsmeans;

    invoke-direct {v0}, Lcom/materialkolor/quantize/QuantizerWsmeans;-><init>()V

    sput-object v0, Lcom/materialkolor/quantize/QuantizerWsmeans;->INSTANCE:Lcom/materialkolor/quantize/QuantizerWsmeans;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 35
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final quantize([I[II)Ljava/util/Map;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I[II)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    const-string v2, "inputPixels"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "startingClusters"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const v2, 0x42688

    .line 59
    invoke-static {v2}, Lkotlin/random/RandomKt;->Random(I)Lkotlin/random/Random;

    move-result-object v2

    .line 60
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v3, Ljava/util/Map;

    .line 61
    array-length v4, v0

    new-array v4, v4, [[D

    .line 62
    array-length v5, v0

    new-array v5, v5, [I

    .line 63
    new-instance v6, Lcom/materialkolor/quantize/PointProviderLab;

    invoke-direct {v6}, Lcom/materialkolor/quantize/PointProviderLab;-><init>()V

    check-cast v6, Lcom/materialkolor/quantize/PointProvider;

    .line 65
    array-length v7, v0

    const/4 v9, 0x0

    const/4 v10, 0x0

    :goto_0
    const/4 v11, 0x1

    if-ge v9, v7, :cond_1

    .line 66
    aget v12, v0, v9

    .line 67
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-interface {v3, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Integer;

    if-nez v13, :cond_0

    .line 69
    invoke-interface {v6, v12}, Lcom/materialkolor/quantize/PointProvider;->fromInt(I)[D

    move-result-object v13

    aput-object v13, v4, v10

    .line 70
    aput v12, v5, v10

    add-int/lit8 v10, v10, 0x1

    .line 72
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-interface {v3, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 74
    :cond_0
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    add-int/2addr v13, v11

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-interface {v3, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    add-int/lit8 v9, v9, 0x1

    goto :goto_0

    .line 77
    :cond_1
    new-array v0, v10, [I

    const/4 v7, 0x0

    :goto_2
    if-ge v7, v10, :cond_2

    .line 79
    aget v9, v5, v7

    .line 80
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-interface {v3, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    .line 81
    aput v9, v0, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    :cond_2
    move/from16 v7, p3

    .line 83
    invoke-static {v7, v10}, Ljava/lang/Math;->min(II)I

    move-result v3

    .line 84
    array-length v5, v1

    if-nez v5, :cond_3

    move v5, v11

    goto :goto_3

    :cond_3
    const/4 v5, 0x0

    :goto_3
    if-nez v5, :cond_4

    .line 85
    array-length v5, v1

    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    move-result v3

    .line 87
    :cond_4
    new-array v5, v3, [[D

    .line 88
    array-length v7, v1

    const/4 v9, 0x0

    :goto_4
    if-ge v9, v7, :cond_5

    .line 89
    aget v12, v1, v9

    invoke-interface {v6, v12}, Lcom/materialkolor/quantize/PointProvider;->fromInt(I)[D

    move-result-object v12

    aput-object v12, v5, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    .line 91
    :cond_5
    new-array v1, v10, [I

    const/4 v7, 0x0

    :goto_5
    if-ge v7, v10, :cond_6

    .line 93
    invoke-virtual {v2, v3}, Lkotlin/random/Random;->nextInt(I)I

    move-result v9

    aput v9, v1, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_5

    .line 95
    :cond_6
    new-array v2, v3, [[I

    const/4 v7, 0x0

    :goto_6
    if-ge v7, v3, :cond_7

    .line 97
    new-array v9, v3, [I

    aput-object v9, v2, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_6

    .line 99
    :cond_7
    new-array v7, v3, [[Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;

    const/4 v9, 0x0

    :goto_7
    if-ge v9, v3, :cond_9

    .line 100
    new-array v12, v3, [Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;

    const/4 v13, 0x0

    :goto_8
    if-ge v13, v3, :cond_8

    new-instance v14, Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;

    invoke-direct {v14}, Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;-><init>()V

    aput-object v14, v12, v13

    add-int/lit8 v13, v13, 0x1

    goto :goto_8

    :cond_8
    aput-object v12, v7, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_7

    :cond_9
    const/4 v9, 0x0

    :goto_9
    if-ge v9, v3, :cond_b

    .line 103
    new-array v12, v3, [Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;

    aput-object v12, v7, v9

    const/4 v12, 0x0

    :goto_a
    if-ge v12, v3, :cond_a

    .line 105
    aget-object v13, v7, v9

    new-instance v14, Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;

    invoke-direct {v14}, Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;-><init>()V

    aput-object v14, v13, v12

    add-int/lit8 v12, v12, 0x1

    goto :goto_a

    :cond_a
    add-int/lit8 v9, v9, 0x1

    goto :goto_9

    .line 108
    :cond_b
    new-array v12, v3, [I

    const/4 v9, 0x0

    :goto_b
    const/16 v13, 0xa

    if-ge v9, v13, :cond_1a

    const/4 v13, 0x0

    :goto_c
    if-ge v13, v3, :cond_f

    add-int/lit8 v14, v13, 0x1

    move v15, v14

    :goto_d
    if-ge v15, v3, :cond_c

    const/16 p0, 0x0

    .line 112
    aget-object v8, v5, v13

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    aget-object v11, v5, v15

    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object/from16 p1, v0

    move-object/from16 p2, v1

    invoke-interface {v6, v8, v11}, Lcom/materialkolor/quantize/PointProvider;->distance([D[D)D

    move-result-wide v0

    .line 113
    aget-object v8, v7, v15

    aget-object v8, v8, v13

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v8, v0, v1}, Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;->setDistance(D)V

    .line 114
    aget-object v8, v7, v15

    aget-object v8, v8, v13

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v8, v13}, Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;->setIndex(I)V

    .line 115
    aget-object v8, v7, v13

    aget-object v8, v8, v15

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v8, v0, v1}, Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;->setDistance(D)V

    .line 116
    aget-object v0, v7, v13

    aget-object v0, v0, v15

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v0, v15}, Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;->setIndex(I)V

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    const/4 v11, 0x1

    goto :goto_d

    :cond_c
    move-object/from16 p1, v0

    move-object/from16 p2, v1

    const/16 p0, 0x0

    .line 119
    aget-object v0, v7, v13

    .line 204
    array-length v1, v0

    const/4 v8, 0x1

    if-le v1, v8, :cond_d

    new-instance v1, Lcom/materialkolor/quantize/QuantizerWsmeans$quantize$$inlined$sortBy$1;

    invoke-direct {v1}, Lcom/materialkolor/quantize/QuantizerWsmeans$quantize$$inlined$sortBy$1;-><init>()V

    check-cast v1, Ljava/util/Comparator;

    invoke-static {v0, v1}, Lkotlin/collections/ArraysKt;->sortWith([Ljava/lang/Object;Ljava/util/Comparator;)V

    :cond_d
    move/from16 v0, p0

    :goto_e
    if-ge v0, v3, :cond_e

    .line 121
    aget-object v1, v2, v13

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    aget-object v8, v7, v13

    aget-object v8, v8, v0

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v8}, Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;->getIndex()I

    move-result v8

    aput v8, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_e

    :cond_e
    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move v13, v14

    const/4 v11, 0x1

    goto/16 :goto_c

    :cond_f
    move-object/from16 p1, v0

    move-object/from16 p2, v1

    const/16 p0, 0x0

    move/from16 v0, p0

    move v1, v0

    :goto_f
    if-ge v0, v10, :cond_15

    .line 126
    aget-object v8, v4, v0

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 127
    aget v11, p2, v0

    .line 128
    aget-object v13, v5, v11

    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 129
    invoke-interface {v6, v8, v13}, Lcom/materialkolor/quantize/PointProvider;->distance([D[D)D

    move-result-wide v13

    move/from16 v15, p0

    move/from16 v16, v0

    move-wide/from16 v19, v13

    const/4 v0, -0x1

    :goto_10
    if-ge v15, v3, :cond_13

    .line 133
    aget-object v17, v7, v11

    aget-object v17, v17, v15

    if-nez v17, :cond_10

    :goto_11
    move/from16 v17, v1

    goto :goto_12

    .line 134
    :cond_10
    invoke-virtual/range {v17 .. v17}, Lcom/materialkolor/quantize/QuantizerWsmeans$Distance;->getDistance()D

    move-result-wide v21

    const-wide/high16 v23, 0x4010000000000000L    # 4.0

    mul-double v23, v23, v13

    cmpl-double v17, v21, v23

    if-ltz v17, :cond_11

    goto :goto_11

    :cond_11
    move/from16 v17, v1

    .line 137
    aget-object v1, v5, v15

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {v6, v8, v1}, Lcom/materialkolor/quantize/PointProvider;->distance([D[D)D

    move-result-wide v21

    cmpg-double v1, v21, v19

    if-gez v1, :cond_12

    move v0, v15

    move-wide/from16 v19, v21

    :cond_12
    :goto_12
    add-int/lit8 v15, v15, 0x1

    move/from16 v1, v17

    goto :goto_10

    :cond_13
    move/from16 v17, v1

    const/4 v1, -0x1

    if-eq v0, v1, :cond_14

    .line 144
    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v19

    invoke-static {v13, v14}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v13

    sub-double v19, v19, v13

    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->abs(D)D

    move-result-wide v13

    const-wide/high16 v19, 0x4008000000000000L    # 3.0

    cmpl-double v1, v13, v19

    if-lez v1, :cond_14

    add-int/lit8 v1, v17, 0x1

    .line 147
    aput v0, p2, v16

    goto :goto_13

    :cond_14
    move/from16 v1, v17

    :goto_13
    add-int/lit8 v0, v16, 0x1

    goto :goto_f

    :cond_15
    move/from16 v17, v1

    if-nez v17, :cond_16

    if-eqz v9, :cond_16

    goto/16 :goto_17

    .line 154
    :cond_16
    new-array v0, v3, [D

    .line 155
    new-array v1, v3, [D

    .line 156
    new-array v8, v3, [D

    const/16 v16, 0x6

    const/16 v17, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    .line 157
    invoke-static/range {v12 .. v17}, Lkotlin/collections/ArraysKt;->fill$default([IIIIILjava/lang/Object;)V

    move/from16 v11, p0

    :goto_14
    if-ge v11, v10, :cond_17

    .line 159
    aget v14, p2, v11

    .line 160
    aget-object v15, v4, v11

    const/16 p3, 0x2

    .line 161
    aget v13, p1, v11

    .line 162
    aget v16, v12, v14

    add-int v16, v16, v13

    aput v16, v12, v14

    .line 163
    aget-wide v16, v0, v14

    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    aget-wide v19, v15, p0

    move-object/from16 v21, v0

    move-object/from16 v22, v1

    int-to-double v0, v13

    mul-double v19, v19, v0

    add-double v16, v16, v19

    aput-wide v16, v21, v14

    .line 164
    aget-wide v16, v22, v14

    const/16 v18, 0x1

    aget-wide v19, v15, v18

    mul-double v19, v19, v0

    add-double v16, v16, v19

    aput-wide v16, v22, v14

    .line 165
    aget-wide v16, v8, v14

    aget-wide v19, v15, p3

    mul-double v19, v19, v0

    add-double v16, v16, v19

    aput-wide v16, v8, v14

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v0, v21

    move-object/from16 v1, v22

    goto :goto_14

    :cond_17
    move-object/from16 v21, v0

    move-object/from16 v22, v1

    const/16 p3, 0x2

    move/from16 v0, p0

    :goto_15
    if-ge v0, v3, :cond_19

    .line 168
    aget v1, v12, v0

    if-nez v1, :cond_18

    const/4 v1, 0x3

    .line 170
    new-array v1, v1, [D

    fill-array-data v1, :array_0

    aput-object v1, v5, v0

    move v11, v0

    const/16 v18, 0x1

    goto :goto_16

    .line 173
    :cond_18
    aget-wide v13, v21, v0

    move v11, v0

    int-to-double v0, v1

    div-double/2addr v13, v0

    .line 174
    aget-wide v15, v22, v11

    div-double/2addr v15, v0

    .line 175
    aget-wide v19, v8, v11

    div-double v19, v19, v0

    .line 176
    aget-object v0, v5, v11

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    aput-wide v13, v0, p0

    .line 177
    aget-object v0, v5, v11

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const/16 v18, 0x1

    aput-wide v15, v0, v18

    .line 178
    aget-object v0, v5, v11

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    aput-wide v19, v0, p3

    :goto_16
    add-int/lit8 v0, v11, 0x1

    goto :goto_15

    :cond_19
    const/16 v18, 0x1

    add-int/lit8 v9, v9, 0x1

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move/from16 v11, v18

    goto/16 :goto_b

    :cond_1a
    const/16 p0, 0x0

    .line 181
    :goto_17
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v0, Ljava/util/Map;

    move/from16 v8, p0

    :goto_18
    if-ge v8, v3, :cond_1f

    .line 183
    aget v1, v12, v8

    if-nez v1, :cond_1b

    goto :goto_1a

    .line 187
    :cond_1b
    aget-object v2, v5, v8

    if-eqz v2, :cond_1c

    invoke-interface {v6, v2}, Lcom/materialkolor/quantize/PointProvider;->toInt([D)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_19

    :cond_1c
    const/4 v2, 0x0

    :goto_19
    if-eqz v2, :cond_1e

    .line 188
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1d

    goto :goto_1a

    .line 191
    :cond_1d
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1e
    :goto_1a
    add-int/lit8 v8, v8, 0x1

    goto :goto_18

    :cond_1f
    return-object v0

    :array_0
    .array-data 8
        0x0
        0x0
        0x0
    .end array-data
.end method
