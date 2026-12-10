.class public final Lcom/materialkolor/hct/Hct$Companion;
.super Ljava/lang/Object;
.source "Hct.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/hct/Hct;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/materialkolor/hct/Hct$Companion;",
        "",
        "<init>",
        "()V",
        "from",
        "Lcom/materialkolor/hct/Hct;",
        "hue",
        "",
        "chroma",
        "tone",
        "fromInt",
        "argb",
        "",
        "isBlue",
        "",
        "isYellow",
        "isCyan",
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

    .line 119
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/materialkolor/hct/Hct$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final from(DDD)Lcom/materialkolor/hct/Hct;
    .locals 7

    .line 133
    new-instance p0, Lcom/materialkolor/hct/Hct;

    sget-object v0, Lcom/materialkolor/hct/HctSolver;->INSTANCE:Lcom/materialkolor/hct/HctSolver;

    move-wide v1, p1

    move-wide v3, p3

    move-wide v5, p5

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/hct/HctSolver;->solveToInt(DDD)I

    move-result p1

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lcom/materialkolor/hct/Hct;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object p0
.end method

.method public final fromInt(I)Lcom/materialkolor/hct/Hct;
    .locals 1

    .line 141
    new-instance p0, Lcom/materialkolor/hct/Hct;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/materialkolor/hct/Hct;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object p0
.end method

.method public final isBlue(D)Z
    .locals 2

    const-wide v0, 0x406f400000000000L    # 250.0

    cmpl-double p0, p1, v0

    if-ltz p0, :cond_0

    const-wide v0, 0x4070e00000000000L    # 270.0

    cmpg-double p0, p1, v0

    if-gez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public final isCyan(D)Z
    .locals 2

    const-wide v0, 0x4065400000000000L    # 170.0

    cmpl-double p0, p1, v0

    if-ltz p0, :cond_0

    const-wide v0, 0x4069e00000000000L    # 207.0

    cmpg-double p0, p1, v0

    if-gez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public final isYellow(D)Z
    .locals 2

    const-wide v0, 0x405a400000000000L    # 105.0

    cmpl-double p0, p1, v0

    if-ltz p0, :cond_0

    const-wide v0, 0x405f400000000000L    # 125.0

    cmpg-double p0, p1, v0

    if-gez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method
