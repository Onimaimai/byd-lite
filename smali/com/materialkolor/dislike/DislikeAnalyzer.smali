.class public final Lcom/materialkolor/dislike/DislikeAnalyzer;
.super Ljava/lang/Object;
.source "DislikeAnalyzer.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/materialkolor/dislike/DislikeAnalyzer;",
        "",
        "<init>",
        "()V",
        "isDisliked",
        "",
        "hct",
        "Lcom/materialkolor/hct/Hct;",
        "fixIfDisliked",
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
.field public static final INSTANCE:Lcom/materialkolor/dislike/DislikeAnalyzer;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/materialkolor/dislike/DislikeAnalyzer;

    invoke-direct {v0}, Lcom/materialkolor/dislike/DislikeAnalyzer;-><init>()V

    sput-object v0, Lcom/materialkolor/dislike/DislikeAnalyzer;->INSTANCE:Lcom/materialkolor/dislike/DislikeAnalyzer;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final fixIfDisliked(Lcom/materialkolor/hct/Hct;)Lcom/materialkolor/hct/Hct;
    .locals 7

    const-string v0, "hct"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    invoke-virtual {p0, p1}, Lcom/materialkolor/dislike/DislikeAnalyzer;->isDisliked(Lcom/materialkolor/hct/Hct;)Z

    move-result p0

    if-eqz p0, :cond_0

    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v1

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v3

    const-wide v5, 0x4051800000000000L    # 70.0

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    return-object p0

    :cond_0
    return-object p1
.end method

.method public final isDisliked(Lcom/materialkolor/hct/Hct;)Z
    .locals 8

    const-string p0, "hct"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->rint(D)D

    move-result-wide v0

    const-wide v2, 0x4056800000000000L    # 90.0

    cmpg-double p0, v2, v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-gtz p0, :cond_0

    const-wide v4, 0x405bc00000000000L    # 111.0

    cmpg-double p0, v0, v4

    if-gtz p0, :cond_0

    move p0, v2

    goto :goto_0

    :cond_0
    move p0, v3

    .line 42
    :goto_0
    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->rint(D)D

    move-result-wide v0

    const-wide/high16 v4, 0x4030000000000000L    # 16.0

    cmpl-double v0, v0, v4

    if-lez v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    move v0, v3

    .line 43
    :goto_1
    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getTone()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Math;->rint(D)D

    move-result-wide v4

    const-wide v6, 0x4050400000000000L    # 65.0

    cmpg-double p1, v4, v6

    if-gez p1, :cond_2

    move p1, v2

    goto :goto_2

    :cond_2
    move p1, v3

    :goto_2
    if-eqz p0, :cond_3

    if-eqz v0, :cond_3

    if-eqz p1, :cond_3

    return v2

    :cond_3
    return v3
.end method
