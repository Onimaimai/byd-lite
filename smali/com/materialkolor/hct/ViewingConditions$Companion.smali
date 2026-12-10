.class public final Lcom/materialkolor/hct/ViewingConditions$Companion;
.super Ljava/lang/Object;
.source "ViewingConditions.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/hct/ViewingConditions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J.\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000cR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/materialkolor/hct/ViewingConditions$Companion;",
        "",
        "<init>",
        "()V",
        "DEFAULT",
        "Lcom/materialkolor/hct/ViewingConditions;",
        "getDEFAULT",
        "()Lcom/materialkolor/hct/ViewingConditions;",
        "make",
        "whitePoint",
        "",
        "adaptingLuminance",
        "",
        "backgroundLstar",
        "surround",
        "discountingIlluminant",
        "",
        "defaultWithBackgroundLstar",
        "lstar",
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

    .line 57
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/materialkolor/hct/ViewingConditions$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final defaultWithBackgroundLstar(D)Lcom/materialkolor/hct/ViewingConditions;
    .locals 10

    .line 151
    sget-object v0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {v0}, Lcom/materialkolor/utils/ColorUtils;->whitePointD65()[D

    move-result-object v2

    .line 152
    sget-object v0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    const-wide/high16 v3, 0x4049000000000000L    # 50.0

    invoke-virtual {v0, v3, v4}, Lcom/materialkolor/utils/ColorUtils;->yFromLstar(D)D

    move-result-wide v0

    const-wide v3, 0x404fd4bbab8b494cL    # 63.66197723675813

    mul-double/2addr v0, v3

    const-wide/high16 v3, 0x4059000000000000L    # 100.0

    div-double v3, v0, v3

    const-wide/high16 v7, 0x4000000000000000L    # 2.0

    const/4 v9, 0x0

    move-object v1, p0

    move-wide v5, p1

    .line 150
    invoke-virtual/range {v1 .. v9}, Lcom/materialkolor/hct/ViewingConditions$Companion;->make([DDDDZ)Lcom/materialkolor/hct/ViewingConditions;

    move-result-object p0

    return-object p0
.end method

.method public final getDEFAULT()Lcom/materialkolor/hct/ViewingConditions;
    .locals 0

    .line 59
    invoke-static {}, Lcom/materialkolor/hct/ViewingConditions;->access$getDEFAULT$cp()Lcom/materialkolor/hct/ViewingConditions;

    move-result-object p0

    return-object p0
.end method

.method public final make([DDDDZ)Lcom/materialkolor/hct/ViewingConditions;
    .locals 45

    move-object/from16 v0, p1

    move-wide/from16 v1, p2

    const-string/jumbo v3, "whitePoint"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-wide v3, 0x3fb999999999999aL    # 0.1

    move-wide/from16 v5, p4

    .line 88
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->max(DD)D

    move-result-wide v5

    .line 90
    sget-object v7, Lcom/materialkolor/hct/Cam16;->Companion:Lcom/materialkolor/hct/Cam16$Companion;

    invoke-virtual {v7}, Lcom/materialkolor/hct/Cam16$Companion;->getXYZ_TO_CAM16RGB$material_color_utilities()[[D

    move-result-object v7

    const/4 v8, 0x0

    .line 92
    aget-wide v9, v0, v8

    aget-object v11, v7, v8

    aget-wide v12, v11, v8

    mul-double/2addr v12, v9

    const/4 v14, 0x1

    aget-wide v15, v0, v14

    aget-wide v17, v11, v14

    mul-double v17, v17, v15

    add-double v12, v12, v17

    const/16 v17, 0x2

    .line 93
    aget-wide v18, v0, v17

    aget-wide v20, v11, v17

    mul-double v20, v20, v18

    add-double v12, v12, v20

    .line 95
    aget-object v11, v7, v14

    aget-wide v20, v11, v8

    mul-double v20, v20, v9

    aget-wide v22, v11, v14

    mul-double v22, v22, v15

    add-double v20, v20, v22

    .line 96
    aget-wide v22, v11, v17

    mul-double v22, v22, v18

    add-double v20, v20, v22

    .line 98
    aget-object v7, v7, v17

    aget-wide v22, v7, v8

    mul-double v9, v9, v22

    aget-wide v22, v7, v14

    mul-double v15, v15, v22

    add-double/2addr v9, v15

    .line 99
    aget-wide v15, v7, v17

    mul-double v18, v18, v15

    add-double v9, v9, v18

    const-wide/high16 v15, 0x4024000000000000L    # 10.0

    div-double v18, p6, v15

    const-wide v22, 0x3fe999999999999aL    # 0.8

    add-double v35, v18, v22

    const-wide v18, 0x3feccccccccccccdL    # 0.9

    cmpl-double v7, v35, v18

    if-ltz v7, :cond_0

    .line 103
    sget-object v24, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    sub-double v18, v35, v18

    mul-double v29, v18, v15

    const-wide v25, 0x3fe2e147ae147ae1L    # 0.59

    const-wide v27, 0x3fe6147ae147ae14L    # 0.69

    invoke-virtual/range {v24 .. v30}, Lcom/materialkolor/utils/MathUtils;->lerp(DDD)D

    move-result-wide v15

    goto :goto_0

    :cond_0
    move-wide/from16 v18, v22

    .line 105
    sget-object v22, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    sub-double v18, v35, v18

    mul-double v27, v18, v15

    const-wide v23, 0x3fe0cccccccccccdL    # 0.525

    const-wide v25, 0x3fe2e147ae147ae1L    # 0.59

    invoke-virtual/range {v22 .. v28}, Lcom/materialkolor/utils/MathUtils;->lerp(DDD)D

    move-result-wide v15

    :goto_0
    move-wide/from16 v33, v15

    const-wide/high16 v15, 0x3ff0000000000000L    # 1.0

    if-eqz p8, :cond_1

    move-wide/from16 v18, v3

    move-wide/from16 v22, v15

    goto :goto_1

    :cond_1
    move-wide/from16 v18, v3

    neg-double v3, v1

    const-wide/high16 v22, 0x4045000000000000L    # 42.0

    sub-double v3, v3, v22

    const-wide/high16 v22, 0x4057000000000000L    # 92.0

    div-double v3, v3, v22

    .line 112
    invoke-static {v3, v4}, Ljava/lang/Math;->exp(D)D

    move-result-wide v3

    const-wide v22, 0x3fd1c71c71c71c72L    # 0.2777777777777778

    mul-double v3, v3, v22

    sub-double v3, v15, v3

    mul-double v3, v3, v35

    move-wide/from16 v22, v3

    :goto_1
    const-wide/16 v24, 0x0

    const-wide/high16 v26, 0x3ff0000000000000L    # 1.0

    .line 114
    invoke-static/range {v22 .. v27}, Lkotlin/ranges/RangesKt;->coerceIn(DDD)D

    move-result-wide v3

    const-wide/high16 v22, 0x4059000000000000L    # 100.0

    div-double v24, v22, v12

    mul-double v24, v24, v3

    add-double v24, v24, v15

    sub-double v24, v24, v3

    div-double v26, v22, v20

    mul-double v26, v26, v3

    add-double v26, v26, v15

    sub-double v26, v26, v3

    div-double v28, v22, v9

    mul-double v28, v28, v3

    add-double v28, v28, v15

    sub-double v28, v28, v3

    const/4 v3, 0x3

    .line 119
    new-array v4, v3, [D

    aput-wide v24, v4, v8

    aput-wide v26, v4, v14

    aput-wide v28, v4, v17

    const-wide/high16 v24, 0x4014000000000000L    # 5.0

    mul-double v24, v24, v1

    add-double v26, v24, v15

    div-double v26, v15, v26

    mul-double v28, v26, v26

    mul-double v28, v28, v26

    mul-double v28, v28, v26

    sub-double v15, v15, v28

    mul-double v28, v28, v1

    mul-double v1, v15, v18

    mul-double/2addr v1, v15

    .line 124
    invoke-static/range {v24 .. v25}, Ljava/lang/Math;->cbrt(D)D

    move-result-wide v15

    mul-double/2addr v1, v15

    add-double v1, v28, v1

    .line 125
    sget-object v7, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {v7, v5, v6}, Lcom/materialkolor/utils/ColorUtils;->yFromLstar(D)D

    move-result-wide v5

    aget-wide v15, v0, v14

    div-double/2addr v5, v15

    const-wide v15, 0x3ff7ae147ae147aeL    # 1.48

    .line 126
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v18

    add-double v42, v18, v15

    move/from16 p0, v8

    move-wide/from16 p4, v9

    const-wide v8, 0x3fc999999999999aL    # 0.2

    .line 127
    invoke-static {v5, v6, v8, v9}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v7

    const-wide v9, 0x3fe7333333333333L    # 0.725

    div-double v29, v9, v7

    .line 129
    aget-wide v7, v4, p0

    mul-double/2addr v7, v1

    mul-double/2addr v7, v12

    div-double v7, v7, v22

    const-wide v9, 0x3fdae147ae147ae1L    # 0.42

    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v7

    .line 130
    aget-wide v11, v4, v14

    mul-double/2addr v11, v1

    mul-double v11, v11, v20

    div-double v11, v11, v22

    invoke-static {v11, v12, v9, v10}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v11

    .line 131
    aget-wide v15, v4, v17

    mul-double/2addr v15, v1

    mul-double v15, v15, p4

    move/from16 p4, v14

    div-double v14, v15, v22

    invoke-static {v14, v15, v9, v10}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v9

    new-array v0, v3, [D

    aput-wide v7, v0, p0

    aput-wide v11, v0, p4

    aput-wide v9, v0, v17

    .line 134
    aget-wide v7, v0, p0

    const-wide/high16 v9, 0x4079000000000000L    # 400.0

    mul-double v11, v7, v9

    const-wide v13, 0x403b2147ae147ae1L    # 27.13

    add-double/2addr v7, v13

    div-double/2addr v11, v7

    .line 135
    aget-wide v7, v0, p4

    mul-double v15, v7, v9

    add-double/2addr v7, v13

    div-double/2addr v15, v7

    .line 136
    aget-wide v7, v0, v17

    mul-double/2addr v9, v7

    add-double/2addr v7, v13

    div-double/2addr v9, v7

    new-array v0, v3, [D

    aput-wide v11, v0, p0

    aput-wide v15, v0, p4

    aput-wide v9, v0, v17

    const-wide/high16 v7, 0x4000000000000000L    # 2.0

    .line 138
    aget-wide v9, v0, p0

    mul-double/2addr v9, v7

    aget-wide v7, v0, p4

    add-double/2addr v9, v7

    const-wide v7, 0x3fa999999999999aL    # 0.05

    aget-wide v11, v0, v17

    mul-double/2addr v11, v7

    add-double/2addr v9, v11

    mul-double v27, v9, v29

    .line 139
    new-instance v24, Lcom/materialkolor/hct/ViewingConditions;

    const-wide/high16 v7, 0x3fd0000000000000L    # 0.25

    invoke-static {v1, v2, v7, v8}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v40

    const/16 v44, 0x0

    move-wide/from16 v31, v29

    move-wide/from16 v38, v1

    move-object/from16 v37, v4

    move-wide/from16 v25, v5

    invoke-direct/range {v24 .. v44}, Lcom/materialkolor/hct/ViewingConditions;-><init>(DDDDDD[DDDDLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v24
.end method
