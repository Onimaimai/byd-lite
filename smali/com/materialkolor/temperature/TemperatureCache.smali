.class public final Lcom/materialkolor/temperature/TemperatureCache;
.super Ljava/lang/Object;
.source "TemperatureCache.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/temperature/TemperatureCache$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u0006\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u000f\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00082\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u000c2\u0006\u0010\u0017\u001a\u00020\u0003J\u0013\u0010#\u001a\u00020$2\u0008\u0010%\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010&\u001a\u00020\u0014H\u0016J\u0008\u0010\'\u001a\u00020(H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u000fR\u001c\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00088BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010\u0012R\u001c\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00088BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u0012R\"\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010\u000f\u00a8\u0006*"
    }
    d2 = {
        "Lcom/materialkolor/temperature/TemperatureCache;",
        "",
        "input",
        "Lcom/materialkolor/hct/Hct;",
        "<init>",
        "(Lcom/materialkolor/hct/Hct;)V",
        "precomputedComplement",
        "precomputedHctsByTemp",
        "",
        "precomputedHctsByHue",
        "precomputedTempsByHct",
        "",
        "",
        "complement",
        "getComplement",
        "()Lcom/materialkolor/hct/Hct;",
        "analogousColors",
        "getAnalogousColors",
        "()Ljava/util/List;",
        "count",
        "",
        "divisions",
        "getRelativeTemperature",
        "hct",
        "coldest",
        "getColdest",
        "hctsByHue",
        "getHctsByHue",
        "hctsByTemp",
        "getHctsByTemp",
        "tempsByHct",
        "getTempsByHct",
        "()Ljava/util/Map;",
        "warmest",
        "getWarmest",
        "equals",
        "",
        "other",
        "hashCode",
        "toString",
        "",
        "Companion",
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
.field public static final Companion:Lcom/materialkolor/temperature/TemperatureCache$Companion;


# instance fields
.field private final input:Lcom/materialkolor/hct/Hct;

.field private precomputedComplement:Lcom/materialkolor/hct/Hct;

.field private precomputedHctsByHue:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/materialkolor/hct/Hct;",
            ">;"
        }
    .end annotation
.end field

.field private precomputedHctsByTemp:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/materialkolor/hct/Hct;",
            ">;"
        }
    .end annotation
.end field

.field private precomputedTempsByHct:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/materialkolor/hct/Hct;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/materialkolor/temperature/TemperatureCache$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/materialkolor/temperature/TemperatureCache$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/materialkolor/temperature/TemperatureCache;->Companion:Lcom/materialkolor/temperature/TemperatureCache$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/materialkolor/hct/Hct;)V
    .locals 1

    const-string v0, "input"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    iput-object p1, p0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    return-void
.end method

.method public static final synthetic access$getTempsByHct(Lcom/materialkolor/temperature/TemperatureCache;)Ljava/util/Map;
    .locals 0

    .line 42
    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getTempsByHct()Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method private final getColdest()Lcom/materialkolor/hct/Hct;
    .locals 1

    .line 222
    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getHctsByTemp()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/materialkolor/hct/Hct;

    return-object p0
.end method

.method private final getHctsByHue()Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/materialkolor/hct/Hct;",
            ">;"
        }
    .end annotation

    .line 231
    iget-object v0, p0, Lcom/materialkolor/temperature/TemperatureCache;->precomputedHctsByHue:Ljava/util/List;

    if-eqz v0, :cond_0

    return-object v0

    .line 234
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v0, Ljava/util/List;

    const-wide/16 v1, 0x0

    move-wide v4, v1

    :goto_0
    const-wide v1, 0x4076800000000000L    # 360.0

    cmpg-double v1, v4, v1

    if-gtz v1, :cond_1

    .line 237
    sget-object v3, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    iget-object v1, p0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-virtual {v1}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v6

    iget-object v1, p0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-virtual {v1}, Lcom/materialkolor/hct/Hct;->getTone()D

    move-result-wide v8

    invoke-virtual/range {v3 .. v9}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object v1

    .line 238
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const-wide/high16 v1, 0x3ff0000000000000L    # 1.0

    add-double/2addr v4, v1

    goto :goto_0

    .line 241
    :cond_1
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->flatten(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/materialkolor/temperature/TemperatureCache;->precomputedHctsByHue:Ljava/util/List;

    return-object v0
.end method

.method private final getHctsByTemp()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/materialkolor/hct/Hct;",
            ">;"
        }
    .end annotation

    .line 252
    iget-object v0, p0, Lcom/materialkolor/temperature/TemperatureCache;->precomputedHctsByTemp:Ljava/util/List;

    if-eqz v0, :cond_0

    return-object v0

    .line 255
    :cond_0
    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getHctsByHue()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_1

    check-cast v0, Ljava/util/Collection;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->toMutableList(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    if-nez v0, :cond_2

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v0, Ljava/util/List;

    .line 256
    :cond_2
    iget-object v1, p0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 259
    new-instance v1, Lcom/materialkolor/temperature/TemperatureCache$special$$inlined$compareBy$1;

    invoke-direct {v1, p0}, Lcom/materialkolor/temperature/TemperatureCache$special$$inlined$compareBy$1;-><init>(Lcom/materialkolor/temperature/TemperatureCache;)V

    check-cast v1, Ljava/util/Comparator;

    .line 260
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->sortWith(Ljava/util/List;Ljava/util/Comparator;)V

    .line 261
    iput-object v0, p0, Lcom/materialkolor/temperature/TemperatureCache;->precomputedHctsByTemp:Ljava/util/List;

    return-object v0
.end method

.method private final getTempsByHct()Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/materialkolor/hct/Hct;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 270
    iget-object v0, p0, Lcom/materialkolor/temperature/TemperatureCache;->precomputedTempsByHct:Ljava/util/Map;

    if-eqz v0, :cond_0

    return-object v0

    .line 273
    :cond_0
    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getHctsByHue()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_1

    check-cast v0, Ljava/util/Collection;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->toMutableList(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    if-nez v0, :cond_2

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v0, Ljava/util/List;

    .line 274
    :cond_2
    iget-object v1, p0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 275
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    check-cast v1, Ljava/util/Map;

    .line 276
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/materialkolor/hct/Hct;

    .line 277
    sget-object v3, Lcom/materialkolor/temperature/TemperatureCache;->Companion:Lcom/materialkolor/temperature/TemperatureCache$Companion;

    invoke-virtual {v3, v2}, Lcom/materialkolor/temperature/TemperatureCache$Companion;->rawTemperature(Lcom/materialkolor/hct/Hct;)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 279
    :cond_3
    iput-object v1, p0, Lcom/materialkolor/temperature/TemperatureCache;->precomputedTempsByHct:Ljava/util/Map;

    return-object v1
.end method

.method private final getWarmest()Lcom/materialkolor/hct/Hct;
    .locals 1

    .line 287
    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getHctsByTemp()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getHctsByTemp()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    add-int/lit8 p0, p0, -0x1

    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/materialkolor/hct/Hct;

    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/materialkolor/temperature/TemperatureCache;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/materialkolor/temperature/TemperatureCache;

    iget-object p0, p0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    iget-object p1, p1, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final getAnalogousColors()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/materialkolor/hct/Hct;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x5

    const/16 v1, 0xc

    .line 105
    invoke-virtual {p0, v0, v1}, Lcom/materialkolor/temperature/TemperatureCache;->getAnalogousColors(II)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public final getAnalogousColors(II)Ljava/util/List;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/materialkolor/hct/Hct;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    .line 123
    iget-object v3, v0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-virtual {v3}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Math;->rint(D)D

    move-result-wide v3

    double-to-int v3, v3

    .line 124
    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getHctsByHue()Ljava/util/List;

    move-result-object v4

    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/materialkolor/hct/Hct;

    .line 125
    invoke-virtual {v0, v4}, Lcom/materialkolor/temperature/TemperatureCache;->getRelativeTemperature(Lcom/materialkolor/hct/Hct;)D

    move-result-wide v5

    .line 126
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    check-cast v7, Ljava/util/List;

    .line 127
    invoke-interface {v7, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const-wide/16 v8, 0x0

    move-wide v12, v8

    const/4 v11, 0x0

    :goto_0
    const/16 v14, 0x168

    if-ge v11, v14, :cond_0

    .line 130
    sget-object v14, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    add-int v15, v3, v11

    invoke-virtual {v14, v15}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(I)I

    move-result v14

    .line 131
    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getHctsByHue()Ljava/util/List;

    move-result-object v15

    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {v15, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lcom/materialkolor/hct/Hct;

    .line 132
    invoke-virtual {v0, v14}, Lcom/materialkolor/temperature/TemperatureCache;->getRelativeTemperature(Lcom/materialkolor/hct/Hct;)D

    move-result-wide v14

    sub-double v5, v14, v5

    .line 133
    invoke-static {v5, v6}, Ljava/lang/Math;->abs(D)D

    move-result-wide v5

    add-double/2addr v12, v5

    add-int/lit8 v11, v11, 0x1

    move-wide v5, v14

    goto :goto_0

    :cond_0
    int-to-double v5, v2

    div-double/2addr v12, v5

    .line 140
    invoke-virtual {v0, v4}, Lcom/materialkolor/temperature/TemperatureCache;->getRelativeTemperature(Lcom/materialkolor/hct/Hct;)D

    move-result-wide v4

    const/4 v11, 0x1

    .line 141
    :goto_1
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v15

    if-ge v15, v2, :cond_5

    .line 142
    sget-object v15, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    add-int v6, v3, v11

    invoke-virtual {v15, v6}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(I)I

    move-result v6

    .line 143
    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getHctsByHue()Ljava/util/List;

    move-result-object v15

    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {v15, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/materialkolor/hct/Hct;

    .line 144
    invoke-virtual {v0, v6}, Lcom/materialkolor/temperature/TemperatureCache;->getRelativeTemperature(Lcom/materialkolor/hct/Hct;)D

    move-result-wide v16

    sub-double v4, v16, v4

    .line 145
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    move-result-wide v4

    add-double/2addr v8, v4

    .line 147
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v4

    int-to-double v4, v4

    mul-double/2addr v4, v12

    cmpl-double v4, v8, v4

    if-ltz v4, :cond_1

    const/4 v4, 0x1

    goto :goto_2

    :cond_1
    const/4 v4, 0x0

    :goto_2
    const/4 v5, 0x1

    :goto_3
    if-eqz v4, :cond_3

    .line 158
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v4

    if-ge v4, v2, :cond_3

    .line 159
    invoke-interface {v7, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 160
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v4

    add-int/2addr v4, v5

    move/from16 v18, v11

    int-to-double v10, v4

    mul-double/2addr v10, v12

    cmpl-double v4, v8, v10

    if-ltz v4, :cond_2

    const/4 v4, 0x1

    goto :goto_4

    :cond_2
    const/4 v4, 0x0

    :goto_4
    add-int/lit8 v5, v5, 0x1

    move/from16 v11, v18

    goto :goto_3

    :cond_3
    move/from16 v18, v11

    add-int/lit8 v11, v18, 0x1

    if-le v11, v14, :cond_4

    .line 167
    :goto_5
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v3

    if-ge v3, v2, :cond_5

    .line 168
    invoke-interface {v7, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_4
    move-wide/from16 v4, v16

    goto :goto_1

    .line 173
    :cond_5
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    check-cast v2, Ljava/util/List;

    .line 174
    iget-object v0, v0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    int-to-double v3, v1

    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    sub-double/2addr v3, v5

    const-wide/high16 v5, 0x4000000000000000L    # 2.0

    div-double/2addr v3, v5

    .line 175
    invoke-static {v3, v4}, Ljava/lang/Math;->floor(D)D

    move-result-wide v3

    double-to-int v0, v3

    add-int/lit8 v3, v0, 0x1

    const/4 v4, 0x1

    :goto_6
    if-ge v4, v3, :cond_8

    rsub-int/lit8 v5, v4, 0x0

    :goto_7
    if-gez v5, :cond_6

    .line 179
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v6

    add-int/2addr v5, v6

    goto :goto_7

    .line 181
    :cond_6
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v6

    if-lt v5, v6, :cond_7

    .line 182
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v6

    rem-int/2addr v5, v6

    .line 184
    :cond_7
    invoke-interface {v7, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    const/4 v15, 0x0

    invoke-interface {v2, v15, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_6

    :cond_8
    sub-int v0, v1, v0

    const/4 v6, 0x1

    :goto_8
    if-ge v6, v0, :cond_b

    move v1, v6

    :goto_9
    if-gez v1, :cond_9

    .line 190
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v3

    add-int/2addr v1, v3

    goto :goto_9

    .line 192
    :cond_9
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v3

    if-lt v1, v3, :cond_a

    .line 193
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v3

    rem-int/2addr v1, v3

    .line 195
    :cond_a
    invoke-interface {v7, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_8

    :cond_b
    return-object v2
.end method

.method public final getComplement()Lcom/materialkolor/hct/Hct;
    .locals 22

    move-object/from16 v0, p0

    .line 60
    iget-object v1, v0, Lcom/materialkolor/temperature/TemperatureCache;->precomputedComplement:Lcom/materialkolor/hct/Hct;

    if-eqz v1, :cond_0

    .line 61
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    return-object v1

    .line 63
    :cond_0
    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getColdest()Lcom/materialkolor/hct/Hct;

    move-result-object v1

    invoke-virtual {v1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v5

    .line 64
    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getTempsByHct()Ljava/util/Map;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getColdest()Lcom/materialkolor/hct/Hct;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v9

    .line 65
    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getWarmest()Lcom/materialkolor/hct/Hct;

    move-result-object v1

    invoke-virtual {v1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v7

    .line 66
    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getTempsByHct()Ljava/util/Map;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getWarmest()Lcom/materialkolor/hct/Hct;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v1

    sub-double v11, v1, v9

    .line 68
    sget-object v2, Lcom/materialkolor/temperature/TemperatureCache;->Companion:Lcom/materialkolor/temperature/TemperatureCache$Companion;

    iget-object v1, v0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-virtual {v1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v3

    invoke-static/range {v2 .. v8}, Lcom/materialkolor/temperature/TemperatureCache$Companion;->access$isBetween(Lcom/materialkolor/temperature/TemperatureCache$Companion;DDD)Z

    move-result v1

    if-eqz v1, :cond_1

    move-wide/from16 v16, v7

    goto :goto_0

    :cond_1
    move-wide/from16 v16, v5

    :goto_0
    if-eqz v1, :cond_2

    move-wide/from16 v18, v5

    goto :goto_1

    :cond_2
    move-wide/from16 v18, v7

    .line 73
    :goto_1
    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getHctsByHue()Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-object v2, v0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-virtual {v2}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Math;->rint(D)D

    move-result-wide v2

    double-to-int v2, v2

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/materialkolor/hct/Hct;

    .line 74
    iget-object v2, v0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-virtual {v0, v2}, Lcom/materialkolor/temperature/TemperatureCache;->getRelativeTemperature(Lcom/materialkolor/hct/Hct;)D

    move-result-wide v2

    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    sub-double v2, v4, v2

    const-wide v6, 0x408f400000000000L    # 1000.0

    const-wide/16 v13, 0x0

    move-wide/from16 v20, v13

    :goto_2
    const-wide v13, 0x4076800000000000L    # 360.0

    cmpg-double v8, v20, v13

    if-gtz v8, :cond_5

    .line 79
    sget-object v8, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    mul-double v13, v4, v20

    add-double v13, v16, v13

    invoke-virtual {v8, v13, v14}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(D)D

    move-result-wide v14

    .line 82
    sget-object v13, Lcom/materialkolor/temperature/TemperatureCache;->Companion:Lcom/materialkolor/temperature/TemperatureCache$Companion;

    invoke-static/range {v13 .. v19}, Lcom/materialkolor/temperature/TemperatureCache$Companion;->access$isBetween(Lcom/materialkolor/temperature/TemperatureCache$Companion;DDD)Z

    move-result v8

    if-nez v8, :cond_4

    :cond_3
    :goto_3
    add-double v20, v20, v4

    goto :goto_2

    .line 86
    :cond_4
    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getHctsByHue()Ljava/util/List;

    move-result-object v8

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-static {v14, v15}, Ljava/lang/Math;->rint(D)D

    move-result-wide v13

    double-to-int v13, v13

    invoke-interface {v8, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/materialkolor/hct/Hct;

    .line 87
    invoke-direct {v0}, Lcom/materialkolor/temperature/TemperatureCache;->getTempsByHct()Ljava/util/Map;

    move-result-object v13

    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {v13, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast v13, Ljava/lang/Number;

    invoke-virtual {v13}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v13

    sub-double/2addr v13, v9

    div-double/2addr v13, v11

    sub-double v13, v2, v13

    .line 88
    invoke-static {v13, v14}, Ljava/lang/Math;->abs(D)D

    move-result-wide v13

    cmpg-double v15, v13, v6

    if-gez v15, :cond_3

    move-object v1, v8

    move-wide v6, v13

    goto :goto_3

    .line 95
    :cond_5
    iput-object v1, v0, Lcom/materialkolor/temperature/TemperatureCache;->precomputedComplement:Lcom/materialkolor/hct/Hct;

    .line 96
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    return-object v1
.end method

.method public final getRelativeTemperature(Lcom/materialkolor/hct/Hct;)D
    .locals 4

    const-string v0, "hct"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 207
    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getTempsByHct()Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getWarmest()Lcom/materialkolor/hct/Hct;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getTempsByHct()Ljava/util/Map;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getColdest()Lcom/materialkolor/hct/Hct;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v2

    sub-double/2addr v0, v2

    .line 208
    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getTempsByHct()Ljava/util/Map;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v2

    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getTempsByHct()Ljava/util/Map;

    move-result-object p1

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {p0}, Lcom/materialkolor/temperature/TemperatureCache;->getColdest()Lcom/materialkolor/hct/Hct;

    move-result-object p0

    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p0

    sub-double/2addr v2, p0

    const-wide/16 p0, 0x0

    cmpg-double p0, v0, p0

    if-nez p0, :cond_0

    const-wide/high16 p0, 0x3fe0000000000000L    # 0.5

    return-wide p0

    :cond_0
    div-double/2addr v2, v0

    return-wide v2
.end method

.method public hashCode()I
    .locals 0

    iget-object p0, p0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->hashCode()I

    move-result p0

    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget-object p0, p0, Lcom/materialkolor/temperature/TemperatureCache;->input:Lcom/materialkolor/hct/Hct;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "TemperatureCache(input="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ")"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
