.class public final Lcom/materialkolor/blend/Blend;
.super Ljava/lang/Object;
.source "Blend.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0006\n\u0002\u0008\u0002\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0016\u0010\u0004\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0008J\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\r\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/materialkolor/blend/Blend;",
        "",
        "<init>",
        "()V",
        "harmonize",
        "",
        "designColor",
        "sourceColor",
        "Lcom/materialkolor/hct/Hct;",
        "hctHue",
        "from",
        "to",
        "amount",
        "",
        "cam16Ucs",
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
.field public static final INSTANCE:Lcom/materialkolor/blend/Blend;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/materialkolor/blend/Blend;

    invoke-direct {v0}, Lcom/materialkolor/blend/Blend;-><init>()V

    sput-object v0, Lcom/materialkolor/blend/Blend;->INSTANCE:Lcom/materialkolor/blend/Blend;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final cam16Ucs(IID)I
    .locals 12

    .line 104
    sget-object p0, Lcom/materialkolor/hct/Cam16;->Companion:Lcom/materialkolor/hct/Cam16$Companion;

    invoke-virtual {p0, p1}, Lcom/materialkolor/hct/Cam16$Companion;->fromInt(I)Lcom/materialkolor/hct/Cam16;

    move-result-object p0

    .line 105
    sget-object p1, Lcom/materialkolor/hct/Cam16;->Companion:Lcom/materialkolor/hct/Cam16$Companion;

    invoke-virtual {p1, p2}, Lcom/materialkolor/hct/Cam16$Companion;->fromInt(I)Lcom/materialkolor/hct/Cam16;

    move-result-object p1

    .line 106
    sget-object v0, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {p0}, Lcom/materialkolor/hct/Cam16;->getJstar()D

    move-result-wide v1

    invoke-virtual {p1}, Lcom/materialkolor/hct/Cam16;->getJstar()D

    move-result-wide v3

    move-wide v5, p3

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/utils/MathUtils;->lerp(DDD)D

    move-result-wide v0

    .line 107
    sget-object v2, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {p0}, Lcom/materialkolor/hct/Cam16;->getAstar()D

    move-result-wide v3

    invoke-virtual {p1}, Lcom/materialkolor/hct/Cam16;->getAstar()D

    move-result-wide v5

    move-wide v7, p3

    invoke-virtual/range {v2 .. v8}, Lcom/materialkolor/utils/MathUtils;->lerp(DDD)D

    move-result-wide v9

    .line 108
    sget-object v2, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {p0}, Lcom/materialkolor/hct/Cam16;->getBstar()D

    move-result-wide v3

    invoke-virtual {p1}, Lcom/materialkolor/hct/Cam16;->getBstar()D

    move-result-wide v5

    invoke-virtual/range {v2 .. v8}, Lcom/materialkolor/utils/MathUtils;->lerp(DDD)D

    move-result-wide p0

    .line 109
    sget-object v5, Lcom/materialkolor/hct/Cam16;->Companion:Lcom/materialkolor/hct/Cam16$Companion;

    move-wide v6, v0

    move-wide v8, v9

    move-wide v10, p0

    invoke-virtual/range {v5 .. v11}, Lcom/materialkolor/hct/Cam16$Companion;->fromUcs(DDD)Lcom/materialkolor/hct/Cam16;

    move-result-object p0

    invoke-virtual {p0}, Lcom/materialkolor/hct/Cam16;->toInt()I

    move-result p0

    return p0
.end method

.method public final harmonize(II)I
    .locals 1

    .line 45
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {v0, p1}, Lcom/materialkolor/hct/Hct$Companion;->fromInt(I)Lcom/materialkolor/hct/Hct;

    move-result-object p1

    .line 46
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {v0, p2}, Lcom/materialkolor/hct/Hct$Companion;->fromInt(I)Lcom/materialkolor/hct/Hct;

    move-result-object p2

    .line 47
    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/blend/Blend;->harmonize(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/hct/Hct;)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->toInt()I

    move-result p0

    return p0
.end method

.method public final harmonize(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/hct/Hct;)Lcom/materialkolor/hct/Hct;
    .locals 13

    const-string p0, "designColor"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "sourceColor"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    sget-object p0, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v0

    invoke-virtual {p2}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v2

    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/materialkolor/utils/MathUtils;->differenceDegrees(DD)D

    move-result-wide v0

    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    mul-double/2addr v0, v2

    const-wide/high16 v2, 0x402e000000000000L    # 15.0

    .line 64
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(DD)D

    move-result-wide v0

    .line 65
    sget-object p0, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v2

    invoke-virtual {p2}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v4

    invoke-virtual {p0, v2, v3, v4, v5}, Lcom/materialkolor/utils/MathUtils;->rotationDirection(DD)D

    move-result-wide v2

    .line 66
    sget-object p0, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v4

    mul-double/2addr v0, v2

    add-double/2addr v4, v0

    invoke-virtual {p0, v4, v5}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(D)D

    move-result-wide v7

    .line 67
    sget-object v6, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v9

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getTone()D

    move-result-wide v11

    invoke-virtual/range {v6 .. v12}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    return-object p0
.end method

.method public final hctHue(IID)I
    .locals 7

    .line 84
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/materialkolor/blend/Blend;->cam16Ucs(IID)I

    move-result p0

    .line 85
    sget-object p2, Lcom/materialkolor/hct/Cam16;->Companion:Lcom/materialkolor/hct/Cam16$Companion;

    invoke-virtual {p2, p0}, Lcom/materialkolor/hct/Cam16$Companion;->fromInt(I)Lcom/materialkolor/hct/Cam16;

    move-result-object p0

    .line 86
    sget-object p2, Lcom/materialkolor/hct/Cam16;->Companion:Lcom/materialkolor/hct/Cam16$Companion;

    invoke-virtual {p2, p1}, Lcom/materialkolor/hct/Cam16$Companion;->fromInt(I)Lcom/materialkolor/hct/Cam16;

    move-result-object p2

    .line 87
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {p0}, Lcom/materialkolor/hct/Cam16;->getHue()D

    move-result-wide v1

    invoke-virtual {p2}, Lcom/materialkolor/hct/Cam16;->getChroma()D

    move-result-wide v3

    sget-object p0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {p0, p1}, Lcom/materialkolor/utils/ColorUtils;->lstarFromArgb(I)D

    move-result-wide v5

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    .line 88
    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->toInt()I

    move-result p0

    return p0
.end method
