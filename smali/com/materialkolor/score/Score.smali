.class public final Lcom/materialkolor/score/Score;
.super Ljava/lang/Object;
.source "Score.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/score/Score$ScoredComparator;,
        Lcom/materialkolor/score/Score$ScoredHCT;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0010\u0008\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JE\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000f2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\r2\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/materialkolor/score/Score;",
        "",
        "<init>",
        "()V",
        "TARGET_CHROMA",
        "",
        "WEIGHT_PROPORTION",
        "WEIGHT_CHROMA_ABOVE",
        "WEIGHT_CHROMA_BELOW",
        "CUTOFF_CHROMA",
        "CUTOFF_EXCITED_PROPORTION",
        "score",
        "",
        "",
        "colorsToPopulation",
        "",
        "desired",
        "fallbackColorArgb",
        "filter",
        "",
        "(Ljava/util/Map;ILjava/lang/Integer;Z)Ljava/util/List;",
        "ScoredHCT",
        "ScoredComparator",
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
.field private static final CUTOFF_CHROMA:D = 5.0

.field private static final CUTOFF_EXCITED_PROPORTION:D = 0.01

.field public static final INSTANCE:Lcom/materialkolor/score/Score;

.field private static final TARGET_CHROMA:D = 48.0

.field private static final WEIGHT_CHROMA_ABOVE:D = 0.3

.field private static final WEIGHT_CHROMA_BELOW:D = 0.1

.field private static final WEIGHT_PROPORTION:D = 0.7


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/materialkolor/score/Score;

    invoke-direct {v0}, Lcom/materialkolor/score/Score;-><init>()V

    sput-object v0, Lcom/materialkolor/score/Score;->INSTANCE:Lcom/materialkolor/score/Score;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic score$default(Lcom/materialkolor/score/Score;Ljava/util/Map;ILjava/lang/Integer;ZILjava/lang/Object;)Ljava/util/List;
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x4

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    const p3, -0xbd7a0c

    .line 57
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x1

    .line 54
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/materialkolor/score/Score;->score(Ljava/util/Map;ILjava/lang/Integer;Z)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final score(Ljava/util/Map;ILjava/lang/Integer;Z)Ljava/util/List;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;I",
            "Ljava/lang/Integer;",
            "Z)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    move/from16 v0, p2

    move-object/from16 v1, p3

    const-string v2, "colorsToPopulation"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    check-cast v2, Ljava/util/List;

    const/16 v4, 0x168

    .line 62
    new-array v5, v4, [I

    .line 64
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const-wide/16 v6, 0x0

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map$Entry;

    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    .line 65
    sget-object v10, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {v10, v9}, Lcom/materialkolor/hct/Hct$Companion;->fromInt(I)Lcom/materialkolor/hct/Hct;

    move-result-object v9

    .line 66
    invoke-interface {v2, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    invoke-virtual {v9}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Math;->floor(D)D

    move-result-wide v9

    double-to-int v9, v9

    .line 68
    aget v10, v5, v9

    add-int/2addr v10, v8

    aput v10, v5, v9

    int-to-double v8, v8

    add-double/2addr v6, v8

    goto :goto_0

    .line 73
    :cond_0
    new-array v3, v4, [D

    const/4 v8, 0x0

    :goto_1
    if-ge v8, v4, :cond_2

    .line 75
    aget v9, v5, v8

    int-to-double v9, v9

    div-double/2addr v9, v6

    add-int/lit8 v11, v8, -0xe

    add-int/lit8 v12, v8, 0x10

    :goto_2
    if-ge v11, v12, :cond_1

    .line 77
    sget-object v13, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {v13, v11}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(I)I

    move-result v13

    .line 78
    aget-wide v14, v3, v13

    add-double/2addr v14, v9

    aput-wide v14, v3, v13

    add-int/lit8 v11, v11, 0x1

    goto :goto_2

    :cond_1
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    .line 84
    :cond_2
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    check-cast v4, Ljava/util/List;

    .line 85
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_3
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/materialkolor/hct/Hct;

    .line 86
    sget-object v6, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {v5}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Math;->rint(D)D

    move-result-wide v7

    double-to-int v7, v7

    invoke-virtual {v6, v7}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(I)I

    move-result v6

    .line 87
    aget-wide v6, v3, v6

    if-eqz p4, :cond_4

    .line 88
    invoke-virtual {v5}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v8

    const-wide/high16 v10, 0x4014000000000000L    # 5.0

    cmpg-double v8, v8, v10

    if-ltz v8, :cond_3

    const-wide v8, 0x3f847ae147ae147bL    # 0.01

    cmpg-double v8, v6, v8

    if-gtz v8, :cond_4

    goto :goto_3

    :cond_4
    const-wide/high16 v8, 0x4059000000000000L    # 100.0

    mul-double/2addr v6, v8

    const-wide v8, 0x3fe6666666666666L    # 0.7

    mul-double/2addr v6, v8

    .line 92
    invoke-virtual {v5}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v8

    const-wide/high16 v10, 0x4048000000000000L    # 48.0

    cmpg-double v8, v8, v10

    if-gez v8, :cond_5

    const-wide v8, 0x3fb999999999999aL    # 0.1

    goto :goto_4

    :cond_5
    const-wide v8, 0x3fd3333333333333L    # 0.3

    .line 99
    :goto_4
    invoke-virtual {v5}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v12

    sub-double/2addr v12, v10

    mul-double/2addr v12, v8

    add-double/2addr v6, v12

    .line 101
    new-instance v8, Lcom/materialkolor/score/Score$ScoredHCT;

    invoke-direct {v8, v5, v6, v7}, Lcom/materialkolor/score/Score$ScoredHCT;-><init>(Lcom/materialkolor/hct/Hct;D)V

    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 104
    :cond_6
    new-instance v2, Lcom/materialkolor/score/Score$ScoredComparator;

    invoke-direct {v2}, Lcom/materialkolor/score/Score$ScoredComparator;-><init>()V

    check-cast v2, Ljava/util/Comparator;

    invoke-static {v4, v2}, Lkotlin/collections/CollectionsKt;->sortWith(Ljava/util/List;Ljava/util/Comparator;)V

    .line 110
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    check-cast v2, Ljava/util/List;

    const/16 v3, 0x5a

    :goto_5
    const/16 v5, 0xe

    if-ge v5, v3, :cond_c

    .line 112
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 113
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/materialkolor/score/Score$ScoredHCT;

    .line 114
    invoke-virtual {v6}, Lcom/materialkolor/score/Score$ScoredHCT;->getHct()Lcom/materialkolor/hct/Hct;

    move-result-object v6

    .line 116
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/materialkolor/hct/Hct;

    .line 117
    sget-object v9, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {v6}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v10

    invoke-virtual {v8}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v12

    invoke-virtual {v9, v10, v11, v12, v13}, Lcom/materialkolor/utils/MathUtils;->differenceDegrees(DD)D

    move-result-wide v8

    int-to-double v10, v3

    cmpg-double v8, v8, v10

    if-gez v8, :cond_8

    goto :goto_6

    .line 123
    :cond_9
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 125
    :goto_6
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    if-lt v6, v0, :cond_7

    .line 129
    :cond_a
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v5

    if-lt v5, v0, :cond_b

    goto :goto_7

    :cond_b
    add-int/lit8 v3, v3, -0x1

    goto :goto_5

    .line 133
    :cond_c
    :goto_7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v0, Ljava/util/List;

    .line 134
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_d

    if-eqz v1, :cond_d

    .line 135
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 137
    :cond_d
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/materialkolor/hct/Hct;

    .line 138
    invoke-virtual {v2}, Lcom/materialkolor/hct/Hct;->toInt()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_e
    return-object v0
.end method
