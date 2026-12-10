.class public final Lcom/materialkolor/quantize/QuantizerWu;
.super Ljava/lang/Object;
.source "QuantizerWu.kt"

# interfaces
.implements Lcom/materialkolor/quantize/Quantizer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/quantize/QuantizerWu$Box;,
        Lcom/materialkolor/quantize/QuantizerWu$Companion;,
        Lcom/materialkolor/quantize/QuantizerWu$CreateBoxesResult;,
        Lcom/materialkolor/quantize/QuantizerWu$Direction;,
        Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;,
        Lcom/materialkolor/quantize/QuantizerWu$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0004\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0010$\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0000\u0018\u0000 52\u00020\u0001:\u000512345B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\u000f\u001a\u00020\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0018H\u0002J\u0008\u0010\u0019\u001a\u00020\u0017H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0016\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u001f\u001a\u00020\u0013H\u0002J\u0012\u0010 \u001a\u00020!2\u0008\u0010\"\u001a\u0004\u0018\u00010\rH\u0002J\u001c\u0010#\u001a\u00020$2\u0008\u0010%\u001a\u0004\u0018\u00010\r2\u0008\u0010&\u001a\u0004\u0018\u00010\rH\u0002JJ\u0010\'\u001a\u00020(2\u0008\u0010\"\u001a\u0004\u0018\u00010\r2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000cX\u0082.\u00a2\u0006\u0004\n\u0002\u0010\u000e\u00a8\u00066"
    }
    d2 = {
        "Lcom/materialkolor/quantize/QuantizerWu;",
        "Lcom/materialkolor/quantize/Quantizer;",
        "<init>",
        "()V",
        "weights",
        "",
        "momentsR",
        "momentsG",
        "momentsB",
        "moments",
        "",
        "cubes",
        "",
        "Lcom/materialkolor/quantize/QuantizerWu$Box;",
        "[Lcom/materialkolor/quantize/QuantizerWu$Box;",
        "quantize",
        "Lcom/materialkolor/quantize/QuantizerResult;",
        "pixels",
        "maxColors",
        "",
        "quantize-2cFl40w",
        "([II)Ljava/util/Map;",
        "constructHistogram",
        "",
        "",
        "createMoments",
        "createBoxes",
        "Lcom/materialkolor/quantize/QuantizerWu$CreateBoxesResult;",
        "maxColorCount",
        "createResult",
        "",
        "colorCount",
        "variance",
        "",
        "cube",
        "cut",
        "",
        "one",
        "two",
        "maximize",
        "Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;",
        "direction",
        "Lcom/materialkolor/quantize/QuantizerWu$Direction;",
        "first",
        "last",
        "wholeR",
        "wholeG",
        "wholeB",
        "wholeW",
        "Direction",
        "MaximizeResult",
        "CreateBoxesResult",
        "Box",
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
.field public static final Companion:Lcom/materialkolor/quantize/QuantizerWu$Companion;

.field private static final INDEX_BITS:I = 0x5

.field private static final INDEX_COUNT:I = 0x21

.field private static final TOTAL_SIZE:I = 0x8c61


# instance fields
.field private cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

.field private moments:[D

.field private momentsB:[I

.field private momentsG:[I

.field private momentsR:[I

.field private weights:[I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/materialkolor/quantize/QuantizerWu$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/materialkolor/quantize/QuantizerWu;->Companion:Lcom/materialkolor/quantize/QuantizerWu$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final constructHistogram(Ljava/util/Map;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    const v0, 0x8c61

    .line 54
    new-array v1, v0, [I

    iput-object v1, p0, Lcom/materialkolor/quantize/QuantizerWu;->weights:[I

    .line 55
    new-array v1, v0, [I

    iput-object v1, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsR:[I

    .line 56
    new-array v1, v0, [I

    iput-object v1, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsG:[I

    .line 57
    new-array v1, v0, [I

    iput-object v1, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsB:[I

    .line 58
    new-array v0, v0, [D

    iput-object v0, p0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    .line 59
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    .line 60
    sget-object v2, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {v2, v1}, Lcom/materialkolor/utils/ColorUtils;->redFromArgb(I)I

    move-result v2

    .line 61
    sget-object v3, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {v3, v1}, Lcom/materialkolor/utils/ColorUtils;->greenFromArgb(I)I

    move-result v3

    .line 62
    sget-object v4, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {v4, v1}, Lcom/materialkolor/utils/ColorUtils;->blueFromArgb(I)I

    move-result v1

    shr-int/lit8 v4, v2, 0x3

    add-int/lit8 v4, v4, 0x1

    shr-int/lit8 v5, v3, 0x3

    add-int/lit8 v5, v5, 0x1

    shr-int/lit8 v6, v1, 0x3

    add-int/lit8 v6, v6, 0x1

    .line 67
    sget-object v7, Lcom/materialkolor/quantize/QuantizerWu;->Companion:Lcom/materialkolor/quantize/QuantizerWu$Companion;

    invoke-virtual {v7, v4, v5, v6}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v4

    .line 68
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->weights:[I

    const/4 v6, 0x0

    if-nez v5, :cond_0

    const-string/jumbo v5, "weights"

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v6

    :cond_0
    aget v7, v5, v4

    add-int/2addr v7, v0

    aput v7, v5, v4

    .line 69
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsR:[I

    if-nez v5, :cond_1

    const-string v5, "momentsR"

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v6

    :cond_1
    aget v7, v5, v4

    mul-int v8, v2, v0

    add-int/2addr v7, v8

    aput v7, v5, v4

    .line 70
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsG:[I

    if-nez v5, :cond_2

    const-string v5, "momentsG"

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v6

    :cond_2
    aget v7, v5, v4

    mul-int v8, v3, v0

    add-int/2addr v7, v8

    aput v7, v5, v4

    .line 71
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsB:[I

    if-nez v5, :cond_3

    const-string v5, "momentsB"

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v6

    :cond_3
    aget v7, v5, v4

    mul-int v8, v1, v0

    add-int/2addr v7, v8

    aput v7, v5, v4

    .line 72
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    if-nez v5, :cond_4

    const-string v5, "moments"

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    move-object v6, v5

    :goto_1
    aget-wide v7, v6, v4

    mul-int/2addr v2, v2

    mul-int/2addr v3, v3

    add-int/2addr v2, v3

    mul-int/2addr v1, v1

    add-int/2addr v2, v1

    mul-int/2addr v0, v2

    int-to-double v0, v0

    add-double/2addr v7, v0

    aput-wide v7, v6, v4

    goto/16 :goto_0

    :cond_5
    return-void
.end method

.method private final createBoxes(I)Lcom/materialkolor/quantize/QuantizerWu$CreateBoxesResult;
    .locals 17

    move-object/from16 v0, p0

    move/from16 v1, p1

    .line 113
    new-array v2, v1, [Lcom/materialkolor/quantize/QuantizerWu$Box;

    iput-object v2, v0, Lcom/materialkolor/quantize/QuantizerWu;->cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, 0x0

    .line 114
    const-string v5, "cubes"

    if-ge v3, v1, :cond_1

    .line 115
    iget-object v6, v0, Lcom/materialkolor/quantize/QuantizerWu;->cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

    if-nez v6, :cond_0

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_1

    :cond_0
    move-object v4, v6

    :goto_1
    new-instance v5, Lcom/materialkolor/quantize/QuantizerWu$Box;

    invoke-direct {v5}, Lcom/materialkolor/quantize/QuantizerWu$Box;-><init>()V

    aput-object v5, v4, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 117
    :cond_1
    new-array v3, v1, [D

    .line 118
    iget-object v6, v0, Lcom/materialkolor/quantize/QuantizerWu;->cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

    if-nez v6, :cond_2

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v4

    :cond_2
    aget-object v6, v6, v2

    .line 119
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const/16 v7, 0x20

    invoke-virtual {v6, v7}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setR1(I)V

    .line 120
    invoke-virtual {v6, v7}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setG1(I)V

    .line 121
    invoke-virtual {v6, v7}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setB1(I)V

    const/4 v6, 0x1

    move v8, v2

    move v7, v6

    :goto_2
    if-ge v7, v1, :cond_f

    .line 126
    iget-object v9, v0, Lcom/materialkolor/quantize/QuantizerWu;->cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

    if-nez v9, :cond_3

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v9, v4

    :cond_3
    aget-object v9, v9, v8

    iget-object v10, v0, Lcom/materialkolor/quantize/QuantizerWu;->cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

    if-nez v10, :cond_4

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v10, v4

    :cond_4
    aget-object v10, v10, v7

    invoke-direct {v0, v9, v10}, Lcom/materialkolor/quantize/QuantizerWu;->cut(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Box;)Z

    move-result v9

    const-wide/16 v10, 0x0

    if-eqz v9, :cond_b

    .line 127
    iget-object v9, v0, Lcom/materialkolor/quantize/QuantizerWu;->cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

    if-nez v9, :cond_5

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v9, v4

    :cond_5
    aget-object v9, v9, v8

    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v9}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getVol()I

    move-result v9

    if-le v9, v6, :cond_7

    iget-object v9, v0, Lcom/materialkolor/quantize/QuantizerWu;->cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

    if-nez v9, :cond_6

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v9, v4

    :cond_6
    aget-object v9, v9, v8

    invoke-direct {v0, v9}, Lcom/materialkolor/quantize/QuantizerWu;->variance(Lcom/materialkolor/quantize/QuantizerWu$Box;)D

    move-result-wide v12

    goto :goto_3

    :cond_7
    move-wide v12, v10

    :goto_3
    aput-wide v12, v3, v8

    .line 128
    iget-object v8, v0, Lcom/materialkolor/quantize/QuantizerWu;->cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

    if-nez v8, :cond_8

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v8, v4

    :cond_8
    aget-object v8, v8, v7

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v8}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getVol()I

    move-result v8

    if-le v8, v6, :cond_a

    iget-object v8, v0, Lcom/materialkolor/quantize/QuantizerWu;->cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

    if-nez v8, :cond_9

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v8, v4

    :cond_9
    aget-object v8, v8, v7

    invoke-direct {v0, v8}, Lcom/materialkolor/quantize/QuantizerWu;->variance(Lcom/materialkolor/quantize/QuantizerWu$Box;)D

    move-result-wide v8

    goto :goto_4

    :cond_a
    move-wide v8, v10

    :goto_4
    aput-wide v8, v3, v7

    goto :goto_5

    .line 130
    :cond_b
    aput-wide v10, v3, v8

    add-int/lit8 v7, v7, -0x1

    .line 134
    :goto_5
    aget-wide v8, v3, v2

    move v13, v2

    if-gt v6, v7, :cond_d

    move v12, v6

    .line 136
    :goto_6
    aget-wide v14, v3, v12

    cmpl-double v16, v14, v8

    if-lez v16, :cond_c

    move v13, v12

    move-wide v8, v14

    :cond_c
    if-eq v12, v7, :cond_d

    add-int/lit8 v12, v12, 0x1

    goto :goto_6

    :cond_d
    cmpg-double v8, v8, v10

    if-gtz v8, :cond_e

    add-int/lit8 v0, v7, 0x1

    goto :goto_7

    :cond_e
    add-int/lit8 v7, v7, 0x1

    move v8, v13

    goto/16 :goto_2

    :cond_f
    move v0, v1

    .line 147
    :goto_7
    new-instance v1, Lcom/materialkolor/quantize/QuantizerWu$CreateBoxesResult;

    invoke-direct {v1, v0}, Lcom/materialkolor/quantize/QuantizerWu$CreateBoxesResult;-><init>(I)V

    return-object v1
.end method

.method private final createMoments()V
    .locals 26

    move-object/from16 v0, p0

    const/4 v2, 0x1

    :goto_0
    const/16 v3, 0x21

    if-ge v2, v3, :cond_11

    .line 78
    new-array v4, v3, [I

    .line 79
    new-array v5, v3, [I

    .line 80
    new-array v6, v3, [I

    .line 81
    new-array v7, v3, [I

    .line 82
    new-array v8, v3, [D

    const/4 v9, 0x1

    :goto_1
    if-ge v9, v3, :cond_10

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    move v13, v10

    move-wide v14, v11

    const/4 v1, 0x1

    move v11, v13

    move v12, v11

    :goto_2
    if-ge v1, v3, :cond_f

    .line 90
    sget-object v3, Lcom/materialkolor/quantize/QuantizerWu;->Companion:Lcom/materialkolor/quantize/QuantizerWu$Companion;

    invoke-virtual {v3, v2, v9, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v16

    move/from16 v17, v2

    .line 91
    iget-object v2, v0, Lcom/materialkolor/quantize/QuantizerWu;->weights:[I

    const-string/jumbo v18, "weights"

    const/16 v19, 0x0

    if-nez v2, :cond_0

    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v2, v19

    :cond_0
    aget v2, v2, v16

    add-int/2addr v10, v2

    .line 92
    iget-object v2, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsR:[I

    const-string v20, "momentsR"

    if-nez v2, :cond_1

    invoke-static/range {v20 .. v20}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v2, v19

    :cond_1
    aget v2, v2, v16

    add-int/2addr v11, v2

    .line 93
    iget-object v2, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsG:[I

    const-string v21, "momentsG"

    if-nez v2, :cond_2

    invoke-static/range {v21 .. v21}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v2, v19

    :cond_2
    aget v2, v2, v16

    add-int/2addr v12, v2

    .line 94
    iget-object v2, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsB:[I

    const-string v22, "momentsB"

    if-nez v2, :cond_3

    invoke-static/range {v22 .. v22}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v2, v19

    :cond_3
    aget v2, v2, v16

    add-int/2addr v13, v2

    .line 95
    iget-object v2, v0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    const-string v23, "moments"

    if-nez v2, :cond_4

    invoke-static/range {v23 .. v23}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v2, v19

    :cond_4
    aget-wide v24, v2, v16

    add-double v14, v14, v24

    .line 96
    aget v2, v4, v1

    add-int/2addr v2, v10

    aput v2, v4, v1

    .line 97
    aget v2, v5, v1

    add-int/2addr v2, v11

    aput v2, v5, v1

    .line 98
    aget v2, v6, v1

    add-int/2addr v2, v12

    aput v2, v6, v1

    .line 99
    aget v2, v7, v1

    add-int/2addr v2, v13

    aput v2, v7, v1

    .line 100
    aget-wide v24, v8, v1

    add-double v24, v24, v14

    aput-wide v24, v8, v1

    add-int/lit8 v2, v17, -0x1

    .line 101
    invoke-virtual {v3, v2, v9, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v2

    .line 102
    iget-object v3, v0, Lcom/materialkolor/quantize/QuantizerWu;->weights:[I

    if-nez v3, :cond_5

    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v3, v19

    :cond_5
    move/from16 v24, v1

    iget-object v1, v0, Lcom/materialkolor/quantize/QuantizerWu;->weights:[I

    if-nez v1, :cond_6

    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v1, v19

    :cond_6
    aget v1, v1, v2

    aget v18, v4, v24

    add-int v1, v1, v18

    aput v1, v3, v16

    .line 103
    iget-object v1, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsR:[I

    if-nez v1, :cond_7

    invoke-static/range {v20 .. v20}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v1, v19

    :cond_7
    iget-object v3, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsR:[I

    if-nez v3, :cond_8

    invoke-static/range {v20 .. v20}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v3, v19

    :cond_8
    aget v3, v3, v2

    aget v18, v5, v24

    add-int v3, v3, v18

    aput v3, v1, v16

    .line 104
    iget-object v1, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsG:[I

    if-nez v1, :cond_9

    invoke-static/range {v21 .. v21}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v1, v19

    :cond_9
    iget-object v3, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsG:[I

    if-nez v3, :cond_a

    invoke-static/range {v21 .. v21}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v3, v19

    :cond_a
    aget v3, v3, v2

    aget v18, v6, v24

    add-int v3, v3, v18

    aput v3, v1, v16

    .line 105
    iget-object v1, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsB:[I

    if-nez v1, :cond_b

    invoke-static/range {v22 .. v22}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v1, v19

    :cond_b
    iget-object v3, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsB:[I

    if-nez v3, :cond_c

    invoke-static/range {v22 .. v22}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v3, v19

    :cond_c
    aget v3, v3, v2

    aget v18, v7, v24

    add-int v3, v3, v18

    aput v3, v1, v16

    .line 106
    iget-object v1, v0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    if-nez v1, :cond_d

    invoke-static/range {v23 .. v23}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object/from16 v1, v19

    :cond_d
    iget-object v3, v0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    if-nez v3, :cond_e

    invoke-static/range {v23 .. v23}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_3

    :cond_e
    move-object/from16 v19, v3

    :goto_3
    aget-wide v2, v19, v2

    aget-wide v18, v8, v24

    add-double v2, v2, v18

    aput-wide v2, v1, v16

    add-int/lit8 v1, v24, 0x1

    move/from16 v2, v17

    const/16 v3, 0x21

    goto/16 :goto_2

    :cond_f
    move/from16 v17, v2

    add-int/lit8 v9, v9, 0x1

    const/16 v3, 0x21

    goto/16 :goto_1

    :cond_10
    move/from16 v17, v2

    add-int/lit8 v2, v17, 0x1

    goto/16 :goto_0

    :cond_11
    return-void
.end method

.method private final createResult(I)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 151
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v0, Ljava/util/List;

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p1, :cond_6

    .line 153
    iget-object v2, p0, Lcom/materialkolor/quantize/QuantizerWu;->cubes:[Lcom/materialkolor/quantize/QuantizerWu$Box;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    const-string v2, "cubes"

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v2, v3

    :cond_0
    aget-object v2, v2, v1

    .line 154
    sget-object v4, Lcom/materialkolor/quantize/QuantizerWu;->Companion:Lcom/materialkolor/quantize/QuantizerWu$Companion;

    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->weights:[I

    if-nez v5, :cond_1

    const-string/jumbo v5, "weights"

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v3

    :cond_1
    invoke-virtual {v4, v2, v5}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v5

    if-lez v5, :cond_5

    .line 156
    iget-object v6, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsR:[I

    if-nez v6, :cond_2

    const-string v6, "momentsR"

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v6, v3

    :cond_2
    invoke-virtual {v4, v2, v6}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v6

    div-int/2addr v6, v5

    .line 157
    iget-object v7, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsG:[I

    if-nez v7, :cond_3

    const-string v7, "momentsG"

    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v7, v3

    :cond_3
    invoke-virtual {v4, v2, v7}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v7

    div-int/2addr v7, v5

    .line 158
    iget-object v8, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsB:[I

    if-nez v8, :cond_4

    const-string v8, "momentsB"

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    move-object v3, v8

    :goto_1
    invoke-virtual {v4, v2, v3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v2

    div-int/2addr v2, v5

    and-int/lit16 v3, v6, 0xff

    shl-int/lit8 v3, v3, 0x10

    const/high16 v4, -0x1000000

    or-int/2addr v3, v4

    and-int/lit16 v4, v7, 0xff

    shl-int/lit8 v4, v4, 0x8

    or-int/2addr v3, v4

    and-int/lit16 v2, v2, 0xff

    or-int/2addr v2, v3

    .line 161
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_5
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_6
    return-object v0
.end method

.method private final cut(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Box;)Z
    .locals 12

    .line 195
    sget-object v0, Lcom/materialkolor/quantize/QuantizerWu;->Companion:Lcom/materialkolor/quantize/QuantizerWu$Companion;

    iget-object v1, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsR:[I

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const-string v1, "momentsR"

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v1, v2

    :cond_0
    invoke-virtual {v0, p1, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v8

    .line 196
    iget-object v1, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsG:[I

    if-nez v1, :cond_1

    const-string v1, "momentsG"

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v1, v2

    :cond_1
    invoke-virtual {v0, p1, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v9

    .line 197
    iget-object v1, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsB:[I

    if-nez v1, :cond_2

    const-string v1, "momentsB"

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v1, v2

    :cond_2
    invoke-virtual {v0, p1, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v10

    .line 198
    iget-object v1, p0, Lcom/materialkolor/quantize/QuantizerWu;->weights:[I

    if-nez v1, :cond_3

    const-string/jumbo v1, "weights"

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    move-object v2, v1

    :goto_0
    invoke-virtual {v0, p1, v2}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v11

    .line 200
    sget-object v5, Lcom/materialkolor/quantize/QuantizerWu$Direction;->RED:Lcom/materialkolor/quantize/QuantizerWu$Direction;

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    const/4 v1, 0x1

    add-int/lit8 v6, v0, 0x1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v7

    move-object v3, p0

    move-object v4, p1

    invoke-direct/range {v3 .. v11}, Lcom/materialkolor/quantize/QuantizerWu;->maximize(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;IIIIII)Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;

    move-result-object p0

    .line 202
    sget-object v5, Lcom/materialkolor/quantize/QuantizerWu$Direction;->GREEN:Lcom/materialkolor/quantize/QuantizerWu$Direction;

    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result p1

    add-int/lit8 v6, p1, 0x1

    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v7

    invoke-direct/range {v3 .. v11}, Lcom/materialkolor/quantize/QuantizerWu;->maximize(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;IIIIII)Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;

    move-result-object p1

    .line 204
    sget-object v5, Lcom/materialkolor/quantize/QuantizerWu$Direction;->BLUE:Lcom/materialkolor/quantize/QuantizerWu$Direction;

    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v0

    add-int/lit8 v6, v0, 0x1

    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v7

    invoke-direct/range {v3 .. v11}, Lcom/materialkolor/quantize/QuantizerWu;->maximize(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;IIIIII)Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;

    move-result-object v0

    .line 206
    invoke-virtual {p0}, Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;->getMaximum()D

    move-result-wide v2

    .line 207
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;->getMaximum()D

    move-result-wide v5

    .line 208
    invoke-virtual {v0}, Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;->getMaximum()D

    move-result-wide v7

    cmpl-double v9, v2, v5

    if-ltz v9, :cond_5

    cmpl-double v9, v2, v7

    if-ltz v9, :cond_5

    .line 210
    invoke-virtual {p0}, Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;->getCutLocation()I

    move-result v2

    if-gez v2, :cond_4

    const/4 p0, 0x0

    return p0

    .line 213
    :cond_4
    sget-object v2, Lcom/materialkolor/quantize/QuantizerWu$Direction;->RED:Lcom/materialkolor/quantize/QuantizerWu$Direction;

    goto :goto_1

    :cond_5
    cmpl-double v2, v5, v2

    if-ltz v2, :cond_6

    cmpl-double v2, v5, v7

    if-ltz v2, :cond_6

    .line 215
    sget-object v2, Lcom/materialkolor/quantize/QuantizerWu$Direction;->GREEN:Lcom/materialkolor/quantize/QuantizerWu$Direction;

    goto :goto_1

    .line 217
    :cond_6
    sget-object v2, Lcom/materialkolor/quantize/QuantizerWu$Direction;->BLUE:Lcom/materialkolor/quantize/QuantizerWu$Direction;

    .line 219
    :goto_1
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v3

    invoke-virtual {p2, v3}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setR1(I)V

    .line 220
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v3

    invoke-virtual {p2, v3}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setG1(I)V

    .line 221
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v3

    invoke-virtual {p2, v3}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setB1(I)V

    .line 222
    sget-object v3, Lcom/materialkolor/quantize/QuantizerWu$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v2}, Lcom/materialkolor/quantize/QuantizerWu$Direction;->ordinal()I

    move-result v2

    aget v2, v3, v2

    if-eq v2, v1, :cond_9

    const/4 p0, 0x2

    if-eq v2, p0, :cond_8

    const/4 p0, 0x3

    if-ne v2, p0, :cond_7

    .line 236
    invoke-virtual {v0}, Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;->getCutLocation()I

    move-result p0

    invoke-virtual {v4, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setB1(I)V

    .line 237
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result p0

    invoke-virtual {p2, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setR0(I)V

    .line 238
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result p0

    invoke-virtual {p2, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setG0(I)V

    .line 239
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result p0

    invoke-virtual {p2, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setB0(I)V

    goto :goto_2

    .line 222
    :cond_7
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    .line 230
    :cond_8
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;->getCutLocation()I

    move-result p0

    invoke-virtual {v4, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setG1(I)V

    .line 231
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result p0

    invoke-virtual {p2, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setR0(I)V

    .line 232
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result p0

    invoke-virtual {p2, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setG0(I)V

    .line 233
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result p0

    invoke-virtual {p2, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setB0(I)V

    goto :goto_2

    .line 224
    :cond_9
    invoke-virtual {p0}, Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;->getCutLocation()I

    move-result p0

    invoke-virtual {v4, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setR1(I)V

    .line 225
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result p0

    invoke-virtual {p2, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setR0(I)V

    .line 226
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result p0

    invoke-virtual {p2, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setG0(I)V

    .line 227
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result p0

    invoke-virtual {p2, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setB0(I)V

    .line 242
    :goto_2
    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result p0

    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result p1

    sub-int/2addr p0, p1

    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result p1

    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v0

    sub-int/2addr p1, v0

    mul-int/2addr p0, p1

    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result p1

    invoke-virtual {v4}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v0

    sub-int/2addr p1, v0

    mul-int/2addr p0, p1

    invoke-virtual {v4, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setVol(I)V

    .line 243
    invoke-virtual {p2}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result p0

    invoke-virtual {p2}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result p1

    sub-int/2addr p0, p1

    invoke-virtual {p2}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result p1

    invoke-virtual {p2}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v0

    sub-int/2addr p1, v0

    mul-int/2addr p0, p1

    invoke-virtual {p2}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result p1

    invoke-virtual {p2}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v0

    sub-int/2addr p1, v0

    mul-int/2addr p0, p1

    invoke-virtual {p2, p0}, Lcom/materialkolor/quantize/QuantizerWu$Box;->setVol(I)V

    return v1
.end method

.method private final maximize(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;IIIIII)Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    .line 257
    sget-object v3, Lcom/materialkolor/quantize/QuantizerWu;->Companion:Lcom/materialkolor/quantize/QuantizerWu$Companion;

    iget-object v4, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsR:[I

    const-string v5, "momentsR"

    if-nez v4, :cond_0

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v4, 0x0

    :cond_0
    invoke-virtual {v3, v1, v2, v4}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->bottom(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;[I)I

    move-result v4

    .line 258
    iget-object v7, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsG:[I

    const-string v8, "momentsG"

    if-nez v7, :cond_1

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v7, 0x0

    :cond_1
    invoke-virtual {v3, v1, v2, v7}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->bottom(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;[I)I

    move-result v7

    .line 259
    iget-object v9, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsB:[I

    const-string v10, "momentsB"

    if-nez v9, :cond_2

    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v9, 0x0

    :cond_2
    invoke-virtual {v3, v1, v2, v9}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->bottom(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;[I)I

    move-result v9

    .line 260
    iget-object v11, v0, Lcom/materialkolor/quantize/QuantizerWu;->weights:[I

    const-string/jumbo v12, "weights"

    if-nez v11, :cond_3

    invoke-static {v12}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v11, 0x0

    :cond_3
    invoke-virtual {v3, v1, v2, v11}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->bottom(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;[I)I

    move-result v3

    const-wide/16 v13, 0x0

    const/4 v11, -0x1

    move/from16 v6, p4

    move-wide v14, v13

    move v13, v11

    move/from16 v11, p3

    :goto_0
    if-ge v11, v6, :cond_b

    move/from16 v16, v3

    .line 268
    sget-object v3, Lcom/materialkolor/quantize/QuantizerWu;->Companion:Lcom/materialkolor/quantize/QuantizerWu$Companion;

    move/from16 v17, v4

    iget-object v4, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsR:[I

    if-nez v4, :cond_4

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v4, 0x0

    :cond_4
    invoke-virtual {v3, v1, v2, v11, v4}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->top(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;I[I)I

    move-result v4

    add-int v4, v17, v4

    move/from16 p3, v4

    .line 269
    iget-object v4, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsG:[I

    if-nez v4, :cond_5

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v4, 0x0

    :cond_5
    invoke-virtual {v3, v1, v2, v11, v4}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->top(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;I[I)I

    move-result v4

    add-int/2addr v4, v7

    move/from16 v18, v4

    .line 270
    iget-object v4, v0, Lcom/materialkolor/quantize/QuantizerWu;->momentsB:[I

    if-nez v4, :cond_6

    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v4, 0x0

    :cond_6
    invoke-virtual {v3, v1, v2, v11, v4}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->top(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;I[I)I

    move-result v4

    add-int/2addr v4, v9

    move/from16 v19, v4

    .line 271
    iget-object v4, v0, Lcom/materialkolor/quantize/QuantizerWu;->weights:[I

    if-nez v4, :cond_7

    invoke-static {v12}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v4, 0x0

    :cond_7
    invoke-virtual {v3, v1, v2, v11, v4}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->top(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;I[I)I

    move-result v3

    add-int v3, v16, v3

    if-nez v3, :cond_8

    goto :goto_1

    :cond_8
    mul-int v4, p3, p3

    mul-int v20, v18, v18

    add-int v4, v4, v20

    mul-int v20, v19, v19

    add-int v4, v4, v20

    int-to-double v0, v4

    move-wide/from16 v20, v0

    int-to-double v0, v3

    div-double v0, v20, v0

    sub-int v4, p5, p3

    sub-int v18, p6, v18

    sub-int v19, p7, v19

    sub-int v3, p8, v3

    if-nez v3, :cond_9

    goto :goto_1

    :cond_9
    mul-int/2addr v4, v4

    mul-int v18, v18, v18

    add-int v4, v4, v18

    mul-int v19, v19, v19

    add-int v4, v4, v19

    move-wide/from16 v18, v0

    int-to-double v0, v4

    int-to-double v3, v3

    div-double/2addr v0, v3

    add-double v0, v18, v0

    cmpl-double v3, v0, v14

    if-lez v3, :cond_a

    move-wide v14, v0

    move v13, v11

    :cond_a
    :goto_1
    add-int/lit8 v11, v11, 0x1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v3, v16

    move/from16 v4, v17

    goto/16 :goto_0

    .line 293
    :cond_b
    new-instance v0, Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;

    invoke-direct {v0, v13, v14, v15}, Lcom/materialkolor/quantize/QuantizerWu$MaximizeResult;-><init>(ID)V

    return-object v0
.end method

.method private final variance(Lcom/materialkolor/quantize/QuantizerWu$Box;)D
    .locals 12

    .line 168
    sget-object v0, Lcom/materialkolor/quantize/QuantizerWu;->Companion:Lcom/materialkolor/quantize/QuantizerWu$Companion;

    iget-object v1, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsR:[I

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const-string v1, "momentsR"

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v1, v2

    :cond_0
    invoke-virtual {v0, p1, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v1

    .line 169
    iget-object v3, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsG:[I

    if-nez v3, :cond_1

    const-string v3, "momentsG"

    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v2

    :cond_1
    invoke-virtual {v0, p1, v3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v3

    .line 170
    iget-object v4, p0, Lcom/materialkolor/quantize/QuantizerWu;->momentsB:[I

    if-nez v4, :cond_2

    const-string v4, "momentsB"

    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v4, v2

    :cond_2
    invoke-virtual {v0, p1, v4}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result v4

    .line 175
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    const-string v6, "moments"

    if-nez v5, :cond_3

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_3
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v7

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v8

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v9

    invoke-virtual {v0, v7, v8, v9}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v7

    aget-wide v7, v5, v7

    .line 176
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    if-nez v5, :cond_4

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_4
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v9

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v10

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v11

    invoke-virtual {v0, v9, v10, v11}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v9

    aget-wide v9, v5, v9

    sub-double/2addr v7, v9

    .line 177
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    if-nez v5, :cond_5

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_5
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v9

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v10

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v11

    invoke-virtual {v0, v9, v10, v11}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v9

    aget-wide v9, v5, v9

    sub-double/2addr v7, v9

    .line 179
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    if-nez v5, :cond_6

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_6
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v9

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v10

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v11

    invoke-virtual {v0, v9, v10, v11}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v9

    aget-wide v9, v5, v9

    add-double/2addr v7, v9

    .line 180
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    if-nez v5, :cond_7

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_7
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v9

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v10

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v11

    invoke-virtual {v0, v9, v10, v11}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v9

    aget-wide v9, v5, v9

    sub-double/2addr v7, v9

    .line 181
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    if-nez v5, :cond_8

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_8
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v9

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v10

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v11

    invoke-virtual {v0, v9, v10, v11}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v9

    aget-wide v9, v5, v9

    add-double/2addr v7, v9

    .line 182
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    if-nez v5, :cond_9

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_9
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v9

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v10

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v11

    invoke-virtual {v0, v9, v10, v11}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v9

    aget-wide v9, v5, v9

    add-double/2addr v7, v9

    .line 184
    iget-object v5, p0, Lcom/materialkolor/quantize/QuantizerWu;->moments:[D

    if-nez v5, :cond_a

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v5, v2

    :cond_a
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v6

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v9

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v10

    invoke-virtual {v0, v6, v9, v10}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v6

    aget-wide v5, v5, v6

    sub-double/2addr v7, v5

    mul-int/2addr v1, v1

    mul-int/2addr v3, v3

    add-int/2addr v1, v3

    mul-int/2addr v4, v4

    add-int/2addr v1, v4

    .line 187
    iget-object p0, p0, Lcom/materialkolor/quantize/QuantizerWu;->weights:[I

    if-nez p0, :cond_b

    const-string/jumbo p0, "weights"

    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_b
    move-object v2, p0

    :goto_0
    invoke-virtual {v0, p1, v2}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I

    move-result p0

    int-to-double v0, v1

    int-to-double p0, p0

    div-double/2addr v0, p0

    sub-double/2addr v7, v0

    return-wide v7
.end method


# virtual methods
.method public quantize-2cFl40w([II)Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 41
    new-instance v0, Lcom/materialkolor/quantize/QuantizerMap;

    invoke-direct {v0}, Lcom/materialkolor/quantize/QuantizerMap;-><init>()V

    invoke-virtual {v0, p1, p2}, Lcom/materialkolor/quantize/QuantizerMap;->quantize-2cFl40w([II)Ljava/util/Map;

    move-result-object p1

    .line 42
    invoke-direct {p0, p1}, Lcom/materialkolor/quantize/QuantizerWu;->constructHistogram(Ljava/util/Map;)V

    .line 43
    invoke-direct {p0}, Lcom/materialkolor/quantize/QuantizerWu;->createMoments()V

    .line 44
    invoke-direct {p0, p2}, Lcom/materialkolor/quantize/QuantizerWu;->createBoxes(I)Lcom/materialkolor/quantize/QuantizerWu$CreateBoxesResult;

    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$CreateBoxesResult;->getResultCount()I

    move-result p1

    invoke-direct {p0, p1}, Lcom/materialkolor/quantize/QuantizerWu;->createResult(I)Ljava/util/List;

    move-result-object p0

    .line 46
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast p1, Ljava/util/Map;

    .line 47
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    .line 48
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 50
    :cond_0
    invoke-static {p1}, Lcom/materialkolor/quantize/QuantizerResult;->constructor-impl(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic quantize-fcB6XJs([II)Ljava/util/Map;
    .locals 0

    .line 29
    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/quantize/QuantizerWu;->quantize-2cFl40w([II)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method
