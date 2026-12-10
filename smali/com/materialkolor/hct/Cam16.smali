.class public final Lcom/materialkolor/hct/Cam16;
.super Ljava/lang/Object;
.source "Cam16.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/hct/Cam16$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0015\n\u0002\u0010\u0013\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u0000 #2\u00020\u0001:\u0001#BQ\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\u0008\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000e\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0000J\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0008\u0010\"\u001a\u0004\u0018\u00010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u000fR\u0011\u0010\u0008\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u000fR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"
    }
    d2 = {
        "Lcom/materialkolor/hct/Cam16;",
        "",
        "hue",
        "",
        "chroma",
        "j",
        "q",
        "m",
        "s",
        "jstar",
        "astar",
        "bstar",
        "<init>",
        "(DDDDDDDDD)V",
        "getHue",
        "()D",
        "getChroma",
        "getJ",
        "getQ",
        "getM",
        "getS",
        "getJstar",
        "getAstar",
        "getBstar",
        "tempArray",
        "",
        "distance",
        "other",
        "toInt",
        "",
        "viewed",
        "viewingConditions",
        "Lcom/materialkolor/hct/ViewingConditions;",
        "xyzInViewingConditions",
        "returnArray",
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
.field private static final CAM16RGB_TO_XYZ:[[D

.field public static final Companion:Lcom/materialkolor/hct/Cam16$Companion;

.field private static final XYZ_TO_CAM16RGB:[[D


# instance fields
.field private final astar:D

.field private final bstar:D

.field private final chroma:D

.field private final hue:D

.field private final j:D

.field private final jstar:D

.field private final m:D

.field private final q:D

.field private final s:D

.field private final tempArray:[D


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/materialkolor/hct/Cam16$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/materialkolor/hct/Cam16$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/materialkolor/hct/Cam16;->Companion:Lcom/materialkolor/hct/Cam16$Companion;

    const/4 v0, 0x3

    .line 168
    new-array v1, v0, [D

    fill-array-data v1, :array_0

    .line 169
    new-array v2, v0, [D

    fill-array-data v2, :array_1

    .line 170
    new-array v3, v0, [D

    fill-array-data v3, :array_2

    filled-new-array {v1, v2, v3}, [[D

    move-result-object v1

    .line 167
    sput-object v1, Lcom/materialkolor/hct/Cam16;->XYZ_TO_CAM16RGB:[[D

    .line 175
    new-array v1, v0, [D

    fill-array-data v1, :array_3

    .line 176
    new-array v2, v0, [D

    fill-array-data v2, :array_4

    .line 177
    new-array v0, v0, [D

    fill-array-data v0, :array_5

    filled-new-array {v1, v2, v0}, [[D

    move-result-object v0

    .line 174
    sput-object v0, Lcom/materialkolor/hct/Cam16;->CAM16RGB_TO_XYZ:[[D

    return-void

    :array_0
    .array-data 8
        0x3fd9aeb3dd11be6eL    # 0.401288
        0x3fe4ce379b77c02bL    # 0.650173
        -0x4055a6e75ff609ddL    # -0.051461
    .end array-data

    :array_1
    .array-data 8
        -0x402ffb9bed30f063L    # -0.250268
        0x3ff345479d4d8341L    # 1.204414
        0x3fa77a2cecc814d7L    # 0.045854
    .end array-data

    :array_2
    .array-data 8
        -0x409ef8055fbb517aL    # -0.002079
        0x3fa9103c8e25c811L    # 0.048952
        0x3fee800431bde82dL    # 0.953127
    .end array-data

    :array_3
    .array-data 8
        0x3ffdcb079afef467L    # 1.8620678
        -0x400fd1e697792de9L    # -1.0112547
        0x3fc3188d6a8c3ae1L    # 0.14918678
    .end array-data

    :array_4
    .array-data 8
        0x3fd8cd3c1de87346L    # 0.38752654
        0x3fe3e2e5bddf7419L    # 0.62144744
        -0x407d9f0ccb1490dcL    # -0.00897398
    .end array-data

    :array_5
    .array-data 8
        -0x406fc73eee525892L    # -0.0158415
        -0x405e8770215031c7L    # -0.03412294
        0x3ff0cca7787f6d9eL    # 1.0499644
    .end array-data
.end method

.method private constructor <init>(DDDDDDDDD)V
    .locals 0

    .line 72
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 74
    iput-wide p1, p0, Lcom/materialkolor/hct/Cam16;->hue:D

    .line 75
    iput-wide p3, p0, Lcom/materialkolor/hct/Cam16;->chroma:D

    .line 76
    iput-wide p5, p0, Lcom/materialkolor/hct/Cam16;->j:D

    .line 77
    iput-wide p7, p0, Lcom/materialkolor/hct/Cam16;->q:D

    .line 78
    iput-wide p9, p0, Lcom/materialkolor/hct/Cam16;->m:D

    .line 79
    iput-wide p11, p0, Lcom/materialkolor/hct/Cam16;->s:D

    .line 80
    iput-wide p13, p0, Lcom/materialkolor/hct/Cam16;->jstar:D

    move-wide p1, p15

    .line 81
    iput-wide p1, p0, Lcom/materialkolor/hct/Cam16;->astar:D

    move-wide/from16 p1, p17

    .line 82
    iput-wide p1, p0, Lcom/materialkolor/hct/Cam16;->bstar:D

    const/4 p1, 0x3

    .line 85
    new-array p1, p1, [D

    fill-array-data p1, :array_0

    iput-object p1, p0, Lcom/materialkolor/hct/Cam16;->tempArray:[D

    return-void

    nop

    :array_0
    .array-data 8
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public synthetic constructor <init>(DDDDDDDDDLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct/range {p0 .. p18}, Lcom/materialkolor/hct/Cam16;-><init>(DDDDDDDDD)V

    return-void
.end method

.method public static final synthetic access$getCAM16RGB_TO_XYZ$cp()[[D
    .locals 1

    .line 72
    sget-object v0, Lcom/materialkolor/hct/Cam16;->CAM16RGB_TO_XYZ:[[D

    return-object v0
.end method

.method public static final synthetic access$getXYZ_TO_CAM16RGB$cp()[[D
    .locals 1

    .line 72
    sget-object v0, Lcom/materialkolor/hct/Cam16;->XYZ_TO_CAM16RGB:[[D

    return-object v0
.end method


# virtual methods
.method public final distance(Lcom/materialkolor/hct/Cam16;)D
    .locals 6

    const-string v0, "other"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    iget-wide v0, p0, Lcom/materialkolor/hct/Cam16;->jstar:D

    iget-wide v2, p1, Lcom/materialkolor/hct/Cam16;->jstar:D

    sub-double/2addr v0, v2

    .line 94
    iget-wide v2, p0, Lcom/materialkolor/hct/Cam16;->astar:D

    iget-wide v4, p1, Lcom/materialkolor/hct/Cam16;->astar:D

    sub-double/2addr v2, v4

    .line 95
    iget-wide v4, p0, Lcom/materialkolor/hct/Cam16;->bstar:D

    iget-wide p0, p1, Lcom/materialkolor/hct/Cam16;->bstar:D

    sub-double/2addr v4, p0

    mul-double/2addr v0, v0

    mul-double/2addr v2, v2

    add-double/2addr v0, v2

    mul-double/2addr v4, v4

    add-double/2addr v0, v4

    .line 96
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide p0

    const-wide v0, 0x3fe428f5c28f5c29L    # 0.63

    .line 97
    invoke-static {p0, p1, v0, v1}, Ljava/lang/Math;->pow(DD)D

    move-result-wide p0

    const-wide v0, 0x3ff68f5c28f5c28fL    # 1.41

    mul-double/2addr p0, v0

    return-wide p0
.end method

.method public final getAstar()D
    .locals 2

    .line 81
    iget-wide v0, p0, Lcom/materialkolor/hct/Cam16;->astar:D

    return-wide v0
.end method

.method public final getBstar()D
    .locals 2

    .line 82
    iget-wide v0, p0, Lcom/materialkolor/hct/Cam16;->bstar:D

    return-wide v0
.end method

.method public final getChroma()D
    .locals 2

    .line 75
    iget-wide v0, p0, Lcom/materialkolor/hct/Cam16;->chroma:D

    return-wide v0
.end method

.method public final getHue()D
    .locals 2

    .line 74
    iget-wide v0, p0, Lcom/materialkolor/hct/Cam16;->hue:D

    return-wide v0
.end method

.method public final getJ()D
    .locals 2

    .line 76
    iget-wide v0, p0, Lcom/materialkolor/hct/Cam16;->j:D

    return-wide v0
.end method

.method public final getJstar()D
    .locals 2

    .line 80
    iget-wide v0, p0, Lcom/materialkolor/hct/Cam16;->jstar:D

    return-wide v0
.end method

.method public final getM()D
    .locals 2

    .line 78
    iget-wide v0, p0, Lcom/materialkolor/hct/Cam16;->m:D

    return-wide v0
.end method

.method public final getQ()D
    .locals 2

    .line 77
    iget-wide v0, p0, Lcom/materialkolor/hct/Cam16;->q:D

    return-wide v0
.end method

.method public final getS()D
    .locals 2

    .line 79
    iget-wide v0, p0, Lcom/materialkolor/hct/Cam16;->s:D

    return-wide v0
.end method

.method public final toInt()I
    .locals 1

    .line 104
    sget-object v0, Lcom/materialkolor/hct/ViewingConditions;->Companion:Lcom/materialkolor/hct/ViewingConditions$Companion;

    invoke-virtual {v0}, Lcom/materialkolor/hct/ViewingConditions$Companion;->getDEFAULT()Lcom/materialkolor/hct/ViewingConditions;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/hct/Cam16;->viewed(Lcom/materialkolor/hct/ViewingConditions;)I

    move-result p0

    return p0
.end method

.method public final viewed(Lcom/materialkolor/hct/ViewingConditions;)I
    .locals 7

    const-string/jumbo v0, "viewingConditions"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    iget-object v0, p0, Lcom/materialkolor/hct/Cam16;->tempArray:[D

    invoke-virtual {p0, p1, v0}, Lcom/materialkolor/hct/Cam16;->xyzInViewingConditions(Lcom/materialkolor/hct/ViewingConditions;[D)[D

    move-result-object p0

    .line 114
    sget-object v0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    const/4 p1, 0x0

    aget-wide v1, p0, p1

    const/4 p1, 0x1

    aget-wide v3, p0, p1

    const/4 p1, 0x2

    aget-wide v5, p0, p1

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/utils/ColorUtils;->argbFromXyz(DDD)I

    move-result p0

    return p0
.end method

.method public final xyzInViewingConditions(Lcom/materialkolor/hct/ViewingConditions;[D)[D
    .locals 21

    move-object/from16 v0, p0

    const-string/jumbo v1, "viewingConditions"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    iget-wide v3, v0, Lcom/materialkolor/hct/Cam16;->chroma:D

    const-wide/16 v5, 0x0

    cmpg-double v1, v3, v5

    const-wide/high16 v7, 0x4059000000000000L    # 100.0

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v9, v0, Lcom/materialkolor/hct/Cam16;->j:D

    cmpg-double v1, v9, v5

    if-nez v1, :cond_1

    :goto_0
    move-wide v3, v5

    goto :goto_1

    :cond_1
    div-double/2addr v9, v7

    invoke-static {v9, v10}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v9

    div-double/2addr v3, v9

    :goto_1
    const-wide v9, 0x3fd28f5c28f5c28fL    # 0.29

    .line 123
    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getN()D

    move-result-wide v11

    invoke-static {v9, v10, v11, v12}, Lcom/materialkolor/utils/PowKt;->pow(DD)D

    move-result-wide v9

    const-wide v11, 0x3ffa3d70a3d70a3dL    # 1.64

    sub-double/2addr v11, v9

    const-wide v9, 0x3fe75c28f5c28f5cL    # 0.73

    invoke-static {v11, v12, v9, v10}, Lcom/materialkolor/utils/PowKt;->pow(DD)D

    move-result-wide v9

    div-double/2addr v3, v9

    const-wide v9, 0x3ff1c71c71c71c72L    # 1.1111111111111112

    .line 122
    invoke-static {v3, v4, v9, v10}, Lcom/materialkolor/utils/PowKt;->pow(DD)D

    move-result-wide v3

    .line 126
    sget-object v1, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    iget-wide v9, v0, Lcom/materialkolor/hct/Cam16;->hue:D

    invoke-virtual {v1, v9, v10}, Lcom/materialkolor/utils/MathUtils;->toRadians(D)D

    move-result-wide v9

    const-wide/high16 v11, 0x4000000000000000L    # 2.0

    add-double/2addr v11, v9

    .line 127
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    move-result-wide v11

    const-wide v13, 0x400e666666666666L    # 3.8

    add-double/2addr v11, v13

    const-wide/high16 v13, 0x3fd0000000000000L    # 0.25

    mul-double/2addr v11, v13

    .line 129
    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getAw()D

    move-result-wide v13

    .line 130
    iget-wide v0, v0, Lcom/materialkolor/hct/Cam16;->j:D

    div-double/2addr v0, v7

    const-wide/high16 v15, 0x3ff0000000000000L    # 1.0

    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getC()D

    move-result-wide v17

    div-double v15, v15, v17

    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getZ()D

    move-result-wide v17

    move-wide/from16 v19, v7

    div-double v7, v15, v17

    invoke-static {v0, v1, v7, v8}, Lcom/materialkolor/utils/PowKt;->pow(DD)D

    move-result-wide v0

    mul-double/2addr v13, v0

    const-wide v0, 0x40ae0c4ec4ec4ec5L    # 3846.153846153846

    mul-double/2addr v11, v0

    .line 132
    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getNc()D

    move-result-wide v0

    mul-double/2addr v11, v0

    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getNcb()D

    move-result-wide v0

    mul-double/2addr v11, v0

    .line 133
    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getNbb()D

    move-result-wide v0

    div-double/2addr v13, v0

    .line 134
    invoke-static {v9, v10}, Ljava/lang/Math;->sin(D)D

    move-result-wide v0

    .line 135
    invoke-static {v9, v10}, Ljava/lang/Math;->cos(D)D

    move-result-wide v7

    const-wide v9, 0x3fd3851eb851eb85L    # 0.305

    add-double/2addr v9, v13

    const-wide/high16 v15, 0x4037000000000000L    # 23.0

    mul-double/2addr v9, v15

    mul-double/2addr v9, v3

    mul-double/2addr v11, v15

    const-wide/high16 v15, 0x4026000000000000L    # 11.0

    mul-double/2addr v15, v3

    mul-double/2addr v15, v7

    add-double/2addr v11, v15

    const-wide/high16 v15, 0x405b000000000000L    # 108.0

    mul-double/2addr v3, v15

    mul-double/2addr v3, v0

    add-double/2addr v11, v3

    div-double/2addr v9, v11

    mul-double/2addr v7, v9

    mul-double/2addr v9, v0

    const-wide v0, 0x407cc00000000000L    # 460.0

    mul-double/2addr v13, v0

    const-wide v0, 0x407c300000000000L    # 451.0

    mul-double/2addr v0, v7

    add-double/2addr v0, v13

    const-wide/high16 v3, 0x4072000000000000L    # 288.0

    mul-double/2addr v3, v9

    add-double/2addr v0, v3

    const-wide v3, 0x4095ec0000000000L    # 1403.0

    div-double/2addr v0, v3

    const-wide v11, 0x408bd80000000000L    # 891.0

    mul-double/2addr v11, v7

    sub-double v11, v13, v11

    const-wide v15, 0x4070500000000000L    # 261.0

    mul-double/2addr v15, v9

    sub-double/2addr v11, v15

    div-double/2addr v11, v3

    const-wide v15, 0x406b800000000000L    # 220.0

    mul-double/2addr v7, v15

    sub-double/2addr v13, v7

    const-wide v7, 0x40b89c0000000000L    # 6300.0

    mul-double/2addr v9, v7

    sub-double/2addr v13, v9

    div-double/2addr v13, v3

    .line 142
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    move-result-wide v3

    const-wide v7, 0x403b2147ae147ae1L    # 27.13

    mul-double/2addr v3, v7

    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    move-result-wide v9

    const-wide/high16 v15, 0x4079000000000000L    # 400.0

    sub-double v9, v15, v9

    div-double/2addr v3, v9

    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(DD)D

    move-result-wide v3

    .line 143
    sget-object v9, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {v9, v0, v1}, Lcom/materialkolor/utils/MathUtils;->signum(D)I

    move-result v0

    int-to-double v0, v0

    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getFl()D

    move-result-wide v9

    div-double v9, v19, v9

    mul-double/2addr v0, v9

    const-wide v9, 0x40030c30c30c30c3L    # 2.380952380952381

    invoke-static {v3, v4, v9, v10}, Lcom/materialkolor/utils/PowKt;->pow(DD)D

    move-result-wide v3

    mul-double/2addr v0, v3

    .line 144
    invoke-static {v11, v12}, Ljava/lang/Math;->abs(D)D

    move-result-wide v3

    mul-double/2addr v3, v7

    invoke-static {v11, v12}, Ljava/lang/Math;->abs(D)D

    move-result-wide v17

    sub-double v17, v15, v17

    div-double v3, v3, v17

    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(DD)D

    move-result-wide v3

    move-wide/from16 v17, v7

    .line 145
    sget-object v7, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {v7, v11, v12}, Lcom/materialkolor/utils/MathUtils;->signum(D)I

    move-result v7

    int-to-double v7, v7

    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getFl()D

    move-result-wide v11

    div-double v11, v19, v11

    mul-double/2addr v7, v11

    invoke-static {v3, v4, v9, v10}, Lcom/materialkolor/utils/PowKt;->pow(DD)D

    move-result-wide v3

    mul-double/2addr v7, v3

    .line 146
    invoke-static {v13, v14}, Ljava/lang/Math;->abs(D)D

    move-result-wide v3

    mul-double v3, v3, v17

    invoke-static {v13, v14}, Ljava/lang/Math;->abs(D)D

    move-result-wide v11

    sub-double/2addr v15, v11

    div-double/2addr v3, v15

    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(DD)D

    move-result-wide v3

    .line 147
    sget-object v5, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    invoke-virtual {v5, v13, v14}, Lcom/materialkolor/utils/MathUtils;->signum(D)I

    move-result v5

    int-to-double v5, v5

    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getFl()D

    move-result-wide v11

    div-double v11, v19, v11

    mul-double/2addr v5, v11

    invoke-static {v3, v4, v9, v10}, Lcom/materialkolor/utils/PowKt;->pow(DD)D

    move-result-wide v3

    mul-double/2addr v5, v3

    .line 148
    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getRgbD()[D

    move-result-object v3

    const/4 v4, 0x0

    aget-wide v9, v3, v4

    div-double/2addr v0, v9

    .line 149
    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getRgbD()[D

    move-result-object v3

    const/4 v9, 0x1

    aget-wide v10, v3, v9

    div-double/2addr v7, v10

    .line 150
    invoke-virtual {v2}, Lcom/materialkolor/hct/ViewingConditions;->getRgbD()[D

    move-result-object v2

    const/4 v3, 0x2

    aget-wide v10, v2, v3

    div-double/2addr v5, v10

    .line 151
    sget-object v2, Lcom/materialkolor/hct/Cam16;->CAM16RGB_TO_XYZ:[[D

    .line 152
    aget-object v10, v2, v4

    aget-wide v11, v10, v4

    mul-double/2addr v11, v0

    aget-wide v13, v10, v9

    mul-double/2addr v13, v7

    add-double/2addr v11, v13

    aget-wide v13, v10, v3

    mul-double/2addr v13, v5

    add-double/2addr v11, v13

    .line 153
    aget-object v10, v2, v9

    aget-wide v13, v10, v4

    mul-double/2addr v13, v0

    aget-wide v15, v10, v9

    mul-double/2addr v15, v7

    add-double/2addr v13, v15

    aget-wide v15, v10, v3

    mul-double/2addr v15, v5

    add-double/2addr v13, v15

    .line 154
    aget-object v2, v2, v3

    aget-wide v15, v2, v4

    mul-double/2addr v0, v15

    aget-wide v15, v2, v9

    mul-double/2addr v7, v15

    add-double/2addr v0, v7

    aget-wide v7, v2, v3

    mul-double/2addr v5, v7

    add-double/2addr v0, v5

    if-eqz p2, :cond_2

    .line 156
    aput-wide v11, p2, v4

    .line 157
    aput-wide v13, p2, v9

    .line 158
    aput-wide v0, p2, v3

    return-object p2

    :cond_2
    const/4 v2, 0x3

    .line 161
    new-array v2, v2, [D

    aput-wide v11, v2, v4

    aput-wide v13, v2, v9

    aput-wide v0, v2, v3

    return-object v2
.end method
