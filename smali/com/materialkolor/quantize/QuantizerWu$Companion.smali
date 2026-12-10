.class public final Lcom/materialkolor/quantize/QuantizerWu$Companion;
.super Ljava/lang/Object;
.source "QuantizerWu.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/quantize/QuantizerWu;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/quantize/QuantizerWu$Companion$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001e\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0018\u0010\u000c\u001a\u00020\u00052\u0008\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J \u0010\u0011\u001a\u00020\u00052\u0008\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010J(\u0010\u0014\u001a\u00020\u00052\u0008\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/materialkolor/quantize/QuantizerWu$Companion;",
        "",
        "<init>",
        "()V",
        "INDEX_BITS",
        "",
        "INDEX_COUNT",
        "TOTAL_SIZE",
        "getIndex",
        "r",
        "g",
        "b",
        "volume",
        "cube",
        "Lcom/materialkolor/quantize/QuantizerWu$Box;",
        "moment",
        "",
        "bottom",
        "direction",
        "Lcom/materialkolor/quantize/QuantizerWu$Direction;",
        "top",
        "position",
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

    .line 322
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/materialkolor/quantize/QuantizerWu$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final bottom(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;[I)I
    .locals 3

    const-string v0, "direction"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moment"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 362
    sget-object v0, Lcom/materialkolor/quantize/QuantizerWu$Companion$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p2}, Lcom/materialkolor/quantize/QuantizerWu$Direction;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_2

    const/4 v0, 0x2

    if-eq p2, v0, :cond_1

    const/4 v0, 0x3

    if-ne p2, v0, :cond_0

    .line 381
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result p2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v1

    invoke-virtual {p0, p2, v0, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p2

    aget p2, p3, p2

    neg-int p2, p2

    .line 382
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v2

    invoke-virtual {p0, v0, v1, v2}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p3, v0

    add-int/2addr p2, v0

    .line 383
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v2

    invoke-virtual {p0, v0, v1, v2}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p3, v0

    add-int/2addr p2, v0

    .line 385
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result p1

    invoke-virtual {p0, v0, v1, p1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p0

    aget p0, p3, p0

    :goto_0
    sub-int/2addr p2, p0

    return p2

    .line 362
    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    .line 373
    :cond_1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result p2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v1

    invoke-virtual {p0, p2, v0, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p2

    aget p2, p3, p2

    neg-int p2, p2

    .line 374
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v2

    invoke-virtual {p0, v0, v1, v2}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p3, v0

    add-int/2addr p2, v0

    .line 375
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v2

    invoke-virtual {p0, v0, v1, v2}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p3, v0

    add-int/2addr p2, v0

    .line 377
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result p1

    invoke-virtual {p0, v0, v1, p1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p0

    aget p0, p3, p0

    goto :goto_0

    .line 365
    :cond_2
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result p2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v1

    invoke-virtual {p0, p2, v0, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p2

    aget p2, p3, p2

    neg-int p2, p2

    .line 366
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v2

    invoke-virtual {p0, v0, v1, v2}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p3, v0

    add-int/2addr p2, v0

    .line 367
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v2

    invoke-virtual {p0, v0, v1, v2}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p3, v0

    add-int/2addr p2, v0

    .line 369
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result p1

    invoke-virtual {p0, v0, v1, p1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p0

    aget p0, p3, p0

    goto/16 :goto_0
.end method

.method public final getIndex(III)I
    .locals 1

    shl-int/lit8 p0, p1, 0xa

    shl-int/lit8 v0, p1, 0x6

    add-int/2addr p0, v0

    add-int/2addr p0, p1

    shl-int/lit8 p1, p2, 0x5

    add-int/2addr p0, p1

    add-int/2addr p0, p2

    add-int/2addr p0, p3

    return p0
.end method

.method public final top(Lcom/materialkolor/quantize/QuantizerWu$Box;Lcom/materialkolor/quantize/QuantizerWu$Direction;I[I)I
    .locals 2

    const-string v0, "direction"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moment"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 395
    sget-object v0, Lcom/materialkolor/quantize/QuantizerWu$Companion$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p2}, Lcom/materialkolor/quantize/QuantizerWu$Direction;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_2

    const/4 v0, 0x2

    if-eq p2, v0, :cond_1

    const/4 v0, 0x3

    if-ne p2, v0, :cond_0

    .line 414
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result p2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v0

    invoke-virtual {p0, p2, v0, p3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p2

    aget p2, p4, p2

    .line 415
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v1

    invoke-virtual {p0, v0, v1, p3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p4, v0

    sub-int/2addr p2, v0

    .line 416
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v1

    invoke-virtual {p0, v0, v1, p3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p4, v0

    sub-int/2addr p2, v0

    .line 418
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result p1

    invoke-virtual {p0, v0, p1, p3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p0

    aget p0, p4, p0

    :goto_0
    add-int/2addr p2, p0

    return p2

    .line 395
    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    .line 406
    :cond_1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result p2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v0

    invoke-virtual {p0, p2, p3, v0}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p2

    aget p2, p4, p2

    .line 407
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v1

    invoke-virtual {p0, v0, p3, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p4, v0

    sub-int/2addr p2, v0

    .line 408
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v1

    invoke-virtual {p0, v0, p3, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p4, v0

    sub-int/2addr p2, v0

    .line 410
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result p1

    invoke-virtual {p0, v0, p3, p1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p0

    aget p0, p4, p0

    goto :goto_0

    .line 398
    :cond_2
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result p2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v0

    invoke-virtual {p0, p3, p2, v0}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p2

    aget p2, p4, p2

    .line 399
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v1

    invoke-virtual {p0, p3, v0, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p4, v0

    sub-int/2addr p2, v0

    .line 400
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v1

    invoke-virtual {p0, p3, v0, v1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p4, v0

    sub-int/2addr p2, v0

    .line 402
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result p1

    invoke-virtual {p0, p3, v0, p1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p0

    aget p0, p4, p0

    goto/16 :goto_0
.end method

.method public final volume(Lcom/materialkolor/quantize/QuantizerWu$Box;[I)I
    .locals 4

    const-string v0, "moment"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 345
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v0

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v2

    invoke-virtual {p0, v0, v1, v2}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v0

    aget v0, p2, v0

    .line 346
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v3

    invoke-virtual {p0, v1, v2, v3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v1

    aget v1, p2, v1

    sub-int/2addr v0, v1

    .line 347
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v3

    invoke-virtual {p0, v1, v2, v3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v1

    aget v1, p2, v1

    sub-int/2addr v0, v1

    .line 349
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR1()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v3

    invoke-virtual {p0, v1, v2, v3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v1

    aget v1, p2, v1

    add-int/2addr v0, v1

    .line 350
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v3

    invoke-virtual {p0, v1, v2, v3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v1

    aget v1, p2, v1

    sub-int/2addr v0, v1

    .line 351
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG1()I

    move-result v2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result v3

    invoke-virtual {p0, v1, v2, v3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v1

    aget v1, p2, v1

    add-int/2addr v0, v1

    .line 352
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB1()I

    move-result v3

    invoke-virtual {p0, v1, v2, v3}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result v1

    aget v1, p2, v1

    add-int/2addr v0, v1

    .line 354
    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getR0()I

    move-result v1

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getG0()I

    move-result v2

    invoke-virtual {p1}, Lcom/materialkolor/quantize/QuantizerWu$Box;->getB0()I

    move-result p1

    invoke-virtual {p0, v1, v2, p1}, Lcom/materialkolor/quantize/QuantizerWu$Companion;->getIndex(III)I

    move-result p0

    aget p0, p2, p0

    sub-int/2addr v0, p0

    return v0
.end method
