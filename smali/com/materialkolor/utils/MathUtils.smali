.class public final Lcom/materialkolor/utils/MathUtils;
.super Ljava/lang/Object;
.source "MathUtils.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\r\n\u0002\u0010\u0013\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0006\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\u000c\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000c\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007J\u0016\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J!\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u0018\u00a2\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/materialkolor/utils/MathUtils;",
        "",
        "<init>",
        "()V",
        "signum",
        "",
        "num",
        "",
        "lerp",
        "start",
        "stop",
        "amount",
        "sanitizeDegrees",
        "degrees",
        "rotationDirection",
        "from",
        "to",
        "differenceDegrees",
        "a",
        "b",
        "matrixMultiply",
        "",
        "row",
        "matrix",
        "",
        "([D[[D)[D",
        "toDegrees",
        "angrad",
        "toRadians",
        "angdeg",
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
.field public static final INSTANCE:Lcom/materialkolor/utils/MathUtils;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/materialkolor/utils/MathUtils;

    invoke-direct {v0}, Lcom/materialkolor/utils/MathUtils;-><init>()V

    sput-object v0, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final differenceDegrees(DD)D
    .locals 0

    sub-double/2addr p1, p3

    .line 109
    invoke-static {p1, p2}, Ljava/lang/Math;->abs(D)D

    move-result-wide p0

    const-wide p2, 0x4066800000000000L    # 180.0

    sub-double/2addr p0, p2

    invoke-static {p0, p1}, Ljava/lang/Math;->abs(D)D

    move-result-wide p0

    sub-double/2addr p2, p0

    return-wide p2
.end method

.method public final lerp(DDD)D
    .locals 2

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    sub-double/2addr v0, p5

    mul-double/2addr v0, p1

    mul-double/2addr p5, p3

    add-double/2addr v0, p5

    return-wide v0
.end method

.method public final matrixMultiply([D[[D)[D
    .locals 18

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    const-string v2, "row"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "matrix"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x0

    .line 122
    aget-wide v3, v0, v2

    aget-object v5, v1, v2

    aget-wide v6, v5, v2

    mul-double/2addr v6, v3

    const/4 v8, 0x1

    aget-wide v9, v0, v8

    aget-wide v11, v5, v8

    mul-double/2addr v11, v9

    add-double/2addr v6, v11

    const/4 v11, 0x2

    aget-wide v12, v0, v11

    aget-wide v14, v5, v11

    mul-double/2addr v14, v12

    add-double/2addr v6, v14

    .line 123
    aget-object v0, v1, v8

    aget-wide v14, v0, v2

    mul-double/2addr v14, v3

    aget-wide v16, v0, v8

    mul-double v16, v16, v9

    add-double v14, v14, v16

    aget-wide v16, v0, v11

    mul-double v16, v16, v12

    add-double v14, v14, v16

    .line 124
    aget-object v0, v1, v11

    aget-wide v16, v0, v2

    mul-double v3, v3, v16

    aget-wide v16, v0, v8

    mul-double v9, v9, v16

    add-double/2addr v3, v9

    aget-wide v0, v0, v11

    mul-double/2addr v12, v0

    add-double/2addr v3, v12

    const/4 v0, 0x3

    .line 125
    new-array v0, v0, [D

    aput-wide v6, v0, v2

    aput-wide v14, v0, v8

    aput-wide v3, v0, v11

    return-object v0
.end method

.method public final rotationDirection(DD)D
    .locals 0

    sub-double/2addr p3, p1

    .line 95
    invoke-virtual {p0, p3, p4}, Lcom/materialkolor/utils/MathUtils;->sanitizeDegrees(D)D

    move-result-wide p0

    const-wide p2, 0x4066800000000000L    # 180.0

    cmpg-double p0, p0, p2

    if-gtz p0, :cond_0

    const-wide/high16 p0, 0x3ff0000000000000L    # 1.0

    return-wide p0

    :cond_0
    const-wide/high16 p0, -0x4010000000000000L    # -1.0

    return-wide p0
.end method

.method public final sanitizeDegrees(D)D
    .locals 4

    const-wide v0, 0x4076800000000000L    # 360.0

    rem-double/2addr p1, v0

    const-wide/16 v2, 0x0

    cmpg-double p0, p1, v2

    if-gez p0, :cond_0

    add-double/2addr p1, v0

    :cond_0
    return-wide p1
.end method

.method public final sanitizeDegrees(I)I
    .locals 0

    .line 58
    rem-int/lit16 p1, p1, 0x168

    if-gez p1, :cond_0

    add-int/lit16 p1, p1, 0x168

    :cond_0
    return p1
.end method

.method public final signum(D)I
    .locals 2

    const-wide/16 v0, 0x0

    cmpg-double p0, p1, v0

    if-gez p0, :cond_0

    const/4 p0, -0x1

    return p0

    :cond_0
    if-nez p0, :cond_1

    const/4 p0, 0x0

    return p0

    :cond_1
    const/4 p0, 0x1

    return p0
.end method

.method public final toDegrees(D)D
    .locals 2

    const-wide v0, 0x404ca5dc1a63c1f8L    # 57.29577951308232

    mul-double/2addr p1, v0

    return-wide p1
.end method

.method public final toRadians(D)D
    .locals 2

    const-wide v0, 0x3f91df46a2529d39L    # 0.017453292519943295

    mul-double/2addr p1, v0

    return-wide p1
.end method
