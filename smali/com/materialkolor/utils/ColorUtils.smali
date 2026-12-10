.class public final Lcom/materialkolor/utils/ColorUtils;
.super Ljava/lang/Object;
.source "ColorUtils.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0013\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0010\u0006\n\u0002\u0008\u0017\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bJ\u001e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000bJ\u001e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0017J\u000e\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0017J\u000e\u0010\"\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010#\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0017J\u000e\u0010$\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u000bJ\u000e\u0010\'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0017J\u0006\u0010(\u001a\u00020\u0006J\u000e\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017J\u000e\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0017J\u000e\u0010-\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u000bR\u0016\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006."
    }
    d2 = {
        "Lcom/materialkolor/utils/ColorUtils;",
        "",
        "<init>",
        "()V",
        "SRGB_TO_XYZ",
        "",
        "",
        "[[D",
        "XYZ_TO_SRGB",
        "WHITE_POINT_D65",
        "argbFromRgb",
        "",
        "red",
        "green",
        "blue",
        "argbFromLinrgb",
        "linrgb",
        "redFromArgb",
        "argb",
        "greenFromArgb",
        "blueFromArgb",
        "argbFromXyz",
        "x",
        "",
        "y",
        "z",
        "xyzFromArgb",
        "argbFromLab",
        "l",
        "a",
        "b",
        "labFromArgb",
        "argbFromLstar",
        "lstar",
        "lstarFromArgb",
        "yFromLstar",
        "lstarFromY",
        "linearized",
        "rgbComponent",
        "delinearized",
        "whitePointD65",
        "labF",
        "t",
        "labInvf",
        "ft",
        "calculateLuminance",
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
.field public static final INSTANCE:Lcom/materialkolor/utils/ColorUtils;

.field private static final SRGB_TO_XYZ:[[D

.field private static final WHITE_POINT_D65:[D

.field private static final XYZ_TO_SRGB:[[D


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/materialkolor/utils/ColorUtils;

    invoke-direct {v0}, Lcom/materialkolor/utils/ColorUtils;-><init>()V

    sput-object v0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    const/4 v0, 0x3

    .line 31
    new-array v1, v0, [D

    fill-array-data v1, :array_0

    .line 32
    new-array v2, v0, [D

    fill-array-data v2, :array_1

    .line 33
    new-array v3, v0, [D

    fill-array-data v3, :array_2

    filled-new-array {v1, v2, v3}, [[D

    move-result-object v1

    .line 30
    sput-object v1, Lcom/materialkolor/utils/ColorUtils;->SRGB_TO_XYZ:[[D

    .line 37
    new-array v1, v0, [D

    fill-array-data v1, :array_3

    .line 38
    new-array v2, v0, [D

    fill-array-data v2, :array_4

    .line 39
    new-array v3, v0, [D

    fill-array-data v3, :array_5

    filled-new-array {v1, v2, v3}, [[D

    move-result-object v1

    .line 36
    sput-object v1, Lcom/materialkolor/utils/ColorUtils;->XYZ_TO_SRGB:[[D

    .line 42
    new-array v0, v0, [D

    fill-array-data v0, :array_6

    sput-object v0, Lcom/materialkolor/utils/ColorUtils;->WHITE_POINT_D65:[D

    return-void

    :array_0
    .array-data 8
        0x3fda63c2e8477c96L    # 0.41233895
        0x3fd6e341ae4b2c79L    # 0.35762064
        0x3fc71af7273e5d5eL    # 0.18051042
    .end array-data

    :array_1
    .array-data 8
        0x3fcb367a0f9096bcL    # 0.2126
        0x3fe6e2eb1c432ca5L    # 0.7152
        0x3fb27bb2fec56d5dL    # 0.0722
    .end array-data

    :array_2
    .array-data 8
        0x3f93c8fde0401c25L    # 0.01932141
        0x3fbe818525c434ceL    # 0.11916382
        0x3fee693974c0c730L    # 0.95034478
    .end array-data

    :array_3
    .array-data 8
        0x4009ee5750da932bL    # 3.2413774792388685
        -0x400765b9220c7764L    # -1.5376652402851851
        -0x402012c8101da46cL    # -0.49885366846268053
    .end array-data

    :array_4
    .array-data 8
        -0x4010fcc31912e57cL    # -0.9691452513005321
        0x3ffe03a05a04781dL    # 1.8758853451067872
        0x3fa5481eb1c0d367L    # 0.04156585616912061
    .end array-data

    :array_5
    .array-data 8
        0x3fac7a58f1e3e6efL    # 0.05562093689691305
        -0x4035e4cb650c5ffeL    # -0.20395524564742123
        0x3ff0ea357b841dfcL    # 1.0571799111220335
    .end array-data

    :array_6
    .array-data 8
        0x4057c3020c49ba5eL    # 95.047
        0x4059000000000000L    # 100.0
        0x405b3883126e978dL    # 108.883
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final argbFromLab(DDD)I
    .locals 12

    .line 144
    sget-object v1, Lcom/materialkolor/utils/ColorUtils;->WHITE_POINT_D65:[D

    const-wide/high16 v2, 0x4030000000000000L    # 16.0

    add-double/2addr v2, p1

    const-wide/high16 v4, 0x405d000000000000L    # 116.0

    div-double/2addr v2, v4

    const-wide v4, 0x407f400000000000L    # 500.0

    div-double v4, p3, v4

    add-double/2addr v4, v2

    const-wide/high16 v6, 0x4069000000000000L    # 200.0

    div-double v6, p5, v6

    sub-double v6, v2, v6

    .line 148
    invoke-virtual {p0, v4, v5}, Lcom/materialkolor/utils/ColorUtils;->labInvf(D)D

    move-result-wide v4

    .line 149
    invoke-virtual {p0, v2, v3}, Lcom/materialkolor/utils/ColorUtils;->labInvf(D)D

    move-result-wide v2

    .line 150
    invoke-virtual {p0, v6, v7}, Lcom/materialkolor/utils/ColorUtils;->labInvf(D)D

    move-result-wide v6

    const/4 v8, 0x0

    .line 151
    aget-wide v8, v1, v8

    mul-double/2addr v4, v8

    const/4 v8, 0x1

    .line 152
    aget-wide v8, v1, v8

    mul-double/2addr v2, v8

    const/4 v8, 0x2

    .line 153
    aget-wide v8, v1, v8

    mul-double/2addr v6, v8

    move-wide v10, v4

    move-wide v3, v2

    move-wide v1, v10

    move-object v0, p0

    move-wide v5, v6

    .line 154
    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/utils/ColorUtils;->argbFromXyz(DDD)I

    move-result v0

    return v0
.end method

.method public final argbFromLinrgb([D)I
    .locals 4

    const-string v0, "linrgb"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 65
    aget-wide v0, p1, v0

    invoke-virtual {p0, v0, v1}, Lcom/materialkolor/utils/ColorUtils;->delinearized(D)I

    move-result v0

    const/4 v1, 0x1

    .line 66
    aget-wide v1, p1, v1

    invoke-virtual {p0, v1, v2}, Lcom/materialkolor/utils/ColorUtils;->delinearized(D)I

    move-result v1

    const/4 v2, 0x2

    .line 67
    aget-wide v2, p1, v2

    invoke-virtual {p0, v2, v3}, Lcom/materialkolor/utils/ColorUtils;->delinearized(D)I

    move-result p1

    .line 68
    invoke-virtual {p0, v0, v1, p1}, Lcom/materialkolor/utils/ColorUtils;->argbFromRgb(III)I

    move-result p0

    return p0
.end method

.method public final argbFromLstar(D)I
    .locals 0

    .line 191
    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/utils/ColorUtils;->yFromLstar(D)D

    move-result-wide p1

    .line 192
    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/utils/ColorUtils;->delinearized(D)I

    move-result p1

    .line 193
    invoke-virtual {p0, p1, p1, p1}, Lcom/materialkolor/utils/ColorUtils;->argbFromRgb(III)I

    move-result p0

    return p0
.end method

.method public final argbFromRgb(III)I
    .locals 0

    and-int/lit16 p0, p1, 0xff

    shl-int/lit8 p0, p0, 0x10

    const/high16 p1, -0x1000000

    or-int/2addr p0, p1

    and-int/lit16 p1, p2, 0xff

    shl-int/lit8 p1, p1, 0x8

    or-int/2addr p0, p1

    and-int/lit16 p1, p3, 0xff

    or-int/2addr p0, p1

    return p0
.end method

.method public final argbFromXyz(DDD)I
    .locals 11

    .line 108
    sget-object v0, Lcom/materialkolor/utils/ColorUtils;->XYZ_TO_SRGB:[[D

    const/4 v1, 0x0

    .line 109
    aget-object v2, v0, v1

    aget-wide v3, v2, v1

    mul-double/2addr v3, p1

    const/4 v5, 0x1

    aget-wide v6, v2, v5

    mul-double/2addr v6, p3

    add-double/2addr v3, v6

    const/4 v6, 0x2

    aget-wide v7, v2, v6

    mul-double v7, v7, p5

    add-double/2addr v3, v7

    .line 110
    aget-object v2, v0, v5

    aget-wide v7, v2, v1

    mul-double/2addr v7, p1

    aget-wide v9, v2, v5

    mul-double/2addr v9, p3

    add-double/2addr v7, v9

    aget-wide v9, v2, v6

    mul-double v9, v9, p5

    add-double/2addr v7, v9

    .line 111
    aget-object v0, v0, v6

    aget-wide v1, v0, v1

    mul-double/2addr v1, p1

    aget-wide p1, v0, v5

    mul-double/2addr p1, p3

    add-double/2addr v1, p1

    aget-wide p1, v0, v6

    mul-double p1, p1, p5

    add-double/2addr v1, p1

    .line 112
    invoke-virtual {p0, v3, v4}, Lcom/materialkolor/utils/ColorUtils;->delinearized(D)I

    move-result p1

    .line 113
    invoke-virtual {p0, v7, v8}, Lcom/materialkolor/utils/ColorUtils;->delinearized(D)I

    move-result p2

    .line 114
    invoke-virtual {p0, v1, v2}, Lcom/materialkolor/utils/ColorUtils;->delinearized(D)I

    move-result v0

    .line 115
    invoke-virtual {p0, p1, p2, v0}, Lcom/materialkolor/utils/ColorUtils;->argbFromRgb(III)I

    move-result p0

    return p0
.end method

.method public final blueFromArgb(I)I
    .locals 0

    and-int/lit16 p0, p1, 0xff

    return p0
.end method

.method public final calculateLuminance(I)D
    .locals 2

    .line 305
    invoke-virtual {p0, p1}, Lcom/materialkolor/utils/ColorUtils;->xyzFromArgb(I)[D

    move-result-object p0

    const/4 p1, 0x1

    .line 307
    aget-wide p0, p0, p1

    const-wide/high16 v0, 0x4059000000000000L    # 100.0

    div-double/2addr p0, v0

    return-wide p0
.end method

.method public final delinearized(D)I
    .locals 6

    const-wide/high16 v0, 0x4059000000000000L    # 100.0

    div-double/2addr p1, v0

    const-wide v0, 0x3f69a5c37387b719L    # 0.0031308

    cmpg-double p0, p1, v0

    if-gtz p0, :cond_0

    const-wide v0, 0x4029d70a3d70a3d7L    # 12.92

    mul-double/2addr p1, v0

    goto :goto_0

    :cond_0
    const-wide v0, 0x3fdaaaaaaaaaaaabL    # 0.4166666666666667

    .line 261
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->pow(DD)D

    move-result-wide p0

    const-wide v0, 0x3ff0e147ae147ae1L    # 1.055

    mul-double/2addr p0, v0

    const-wide v0, 0x3fac28f5c28f5c29L    # 0.055

    sub-double p1, p0, v0

    :goto_0
    const-wide v0, 0x406fe00000000000L    # 255.0

    mul-double/2addr p1, v0

    .line 264
    invoke-static {p1, p2}, Ljava/lang/Math;->rint(D)D

    move-result-wide v0

    const-wide/16 v2, 0x0

    const-wide v4, 0x406fe00000000000L    # 255.0

    invoke-static/range {v0 .. v5}, Lkotlin/ranges/RangesKt;->coerceIn(DDD)D

    move-result-wide p0

    double-to-int p0, p0

    return p0
.end method

.method public final greenFromArgb(I)I
    .locals 0

    shr-int/lit8 p0, p1, 0x8

    and-int/lit16 p0, p0, 0xff

    return p0
.end method

.method public final labF(D)D
    .locals 2

    const-wide v0, 0x3f822354d28f7cd6L    # 0.008856451679035631

    cmpl-double p0, p1, v0

    if-lez p0, :cond_0

    const-wide v0, 0x3fd5555555555555L    # 0.3333333333333333

    .line 283
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->pow(DD)D

    move-result-wide p0

    return-wide p0

    :cond_0
    const-wide v0, 0x408c3a5ed097b426L    # 903.2962962962963

    mul-double/2addr p1, v0

    const-wide/high16 v0, 0x4030000000000000L    # 16.0

    add-double/2addr p1, v0

    const-wide/high16 v0, 0x405d000000000000L    # 116.0

    div-double/2addr p1, v0

    return-wide p1
.end method

.method public final labFromArgb(I)[D
    .locals 18

    move-object/from16 v0, p0

    .line 164
    invoke-virtual/range {p0 .. p1}, Lcom/materialkolor/utils/ColorUtils;->redFromArgb(I)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/materialkolor/utils/ColorUtils;->linearized(I)D

    move-result-wide v1

    .line 165
    invoke-virtual/range {p0 .. p1}, Lcom/materialkolor/utils/ColorUtils;->greenFromArgb(I)I

    move-result v3

    invoke-virtual {v0, v3}, Lcom/materialkolor/utils/ColorUtils;->linearized(I)D

    move-result-wide v3

    .line 166
    invoke-virtual/range {p0 .. p1}, Lcom/materialkolor/utils/ColorUtils;->blueFromArgb(I)I

    move-result v5

    invoke-virtual {v0, v5}, Lcom/materialkolor/utils/ColorUtils;->linearized(I)D

    move-result-wide v5

    .line 167
    sget-object v7, Lcom/materialkolor/utils/ColorUtils;->SRGB_TO_XYZ:[[D

    const/4 v8, 0x0

    .line 168
    aget-object v9, v7, v8

    aget-wide v10, v9, v8

    mul-double/2addr v10, v1

    const/4 v12, 0x1

    aget-wide v13, v9, v12

    mul-double/2addr v13, v3

    add-double/2addr v10, v13

    const/4 v13, 0x2

    aget-wide v14, v9, v13

    mul-double/2addr v14, v5

    add-double/2addr v10, v14

    .line 169
    aget-object v9, v7, v12

    aget-wide v14, v9, v8

    mul-double/2addr v14, v1

    aget-wide v16, v9, v12

    mul-double v16, v16, v3

    add-double v14, v14, v16

    aget-wide v16, v9, v13

    mul-double v16, v16, v5

    add-double v14, v14, v16

    .line 170
    aget-object v7, v7, v13

    aget-wide v16, v7, v8

    mul-double v16, v16, v1

    aget-wide v1, v7, v12

    mul-double/2addr v1, v3

    add-double v16, v16, v1

    aget-wide v1, v7, v13

    mul-double/2addr v1, v5

    add-double v16, v16, v1

    .line 171
    sget-object v1, Lcom/materialkolor/utils/ColorUtils;->WHITE_POINT_D65:[D

    .line 172
    aget-wide v2, v1, v8

    div-double/2addr v10, v2

    .line 173
    aget-wide v2, v1, v12

    div-double/2addr v14, v2

    .line 174
    aget-wide v1, v1, v13

    div-double v1, v16, v1

    .line 175
    invoke-virtual {v0, v10, v11}, Lcom/materialkolor/utils/ColorUtils;->labF(D)D

    move-result-wide v3

    .line 176
    invoke-virtual {v0, v14, v15}, Lcom/materialkolor/utils/ColorUtils;->labF(D)D

    move-result-wide v5

    .line 177
    invoke-virtual {v0, v1, v2}, Lcom/materialkolor/utils/ColorUtils;->labF(D)D

    move-result-wide v0

    const-wide/high16 v9, 0x405d000000000000L    # 116.0

    mul-double/2addr v9, v5

    const-wide/high16 v14, 0x4030000000000000L    # 16.0

    sub-double/2addr v9, v14

    const-wide v14, 0x407f400000000000L    # 500.0

    sub-double/2addr v3, v5

    mul-double/2addr v3, v14

    const-wide/high16 v14, 0x4069000000000000L    # 200.0

    sub-double/2addr v5, v0

    mul-double/2addr v5, v14

    const/4 v0, 0x3

    .line 181
    new-array v0, v0, [D

    aput-wide v9, v0, v8

    aput-wide v3, v0, v12

    aput-wide v5, v0, v13

    return-object v0
.end method

.method public final labInvf(D)D
    .locals 4

    mul-double v0, p1, p1

    mul-double/2addr v0, p1

    const-wide v2, 0x3f822354d28f7cd6L    # 0.008856451679035631

    cmpl-double p0, v0, v2

    if-lez p0, :cond_0

    return-wide v0

    :cond_0
    const-wide/high16 v0, 0x405d000000000000L    # 116.0

    mul-double/2addr v0, p1

    const-wide/high16 p0, 0x4030000000000000L    # 16.0

    sub-double/2addr v0, p0

    const-wide p0, 0x408c3a5ed097b426L    # 903.2962962962963

    div-double/2addr v0, p0

    return-wide v0
.end method

.method public final linearized(I)D
    .locals 5

    int-to-double p0, p1

    const-wide v0, 0x406fe00000000000L    # 255.0

    div-double/2addr p0, v0

    const-wide v0, 0x3fa4b5daa07d970dL    # 0.040449936

    cmpg-double v0, p0, v0

    const-wide/high16 v1, 0x4059000000000000L    # 100.0

    if-gtz v0, :cond_0

    const-wide v3, 0x4029d70a3d70a3d7L    # 12.92

    div-double/2addr p0, v3

    :goto_0
    mul-double/2addr p0, v1

    return-wide p0

    :cond_0
    const-wide v3, 0x3fac28f5c28f5c29L    # 0.055

    add-double/2addr p0, v3

    const-wide v3, 0x3ff0e147ae147ae1L    # 1.055

    div-double/2addr p0, v3

    const-wide v3, 0x4003333333333333L    # 2.4

    .line 245
    invoke-static {p0, p1, v3, v4}, Ljava/lang/Math;->pow(DD)D

    move-result-wide p0

    goto :goto_0
.end method

.method public final lstarFromArgb(I)D
    .locals 4

    .line 203
    invoke-virtual {p0, p1}, Lcom/materialkolor/utils/ColorUtils;->xyzFromArgb(I)[D

    move-result-object p1

    const/4 v0, 0x1

    aget-wide v0, p1, v0

    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    div-double/2addr v0, v2

    .line 204
    invoke-virtual {p0, v0, v1}, Lcom/materialkolor/utils/ColorUtils;->labF(D)D

    move-result-wide p0

    const-wide/high16 v0, 0x405d000000000000L    # 116.0

    mul-double/2addr p0, v0

    const-wide/high16 v0, 0x4030000000000000L    # 16.0

    sub-double/2addr p0, v0

    return-wide p0
.end method

.method public final lstarFromY(D)D
    .locals 2

    const-wide/high16 v0, 0x4059000000000000L    # 100.0

    div-double/2addr p1, v0

    .line 232
    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/utils/ColorUtils;->labF(D)D

    move-result-wide p0

    const-wide/high16 v0, 0x405d000000000000L    # 116.0

    mul-double/2addr p0, v0

    const-wide/high16 v0, 0x4030000000000000L    # 16.0

    sub-double/2addr p0, v0

    return-wide p0
.end method

.method public final redFromArgb(I)I
    .locals 0

    shr-int/lit8 p0, p1, 0x10

    and-int/lit16 p0, p0, 0xff

    return p0
.end method

.method public final whitePointD65()[D
    .locals 0

    .line 272
    sget-object p0, Lcom/materialkolor/utils/ColorUtils;->WHITE_POINT_D65:[D

    return-object p0
.end method

.method public final xyzFromArgb(I)[D
    .locals 7

    .line 125
    invoke-virtual {p0, p1}, Lcom/materialkolor/utils/ColorUtils;->redFromArgb(I)I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/materialkolor/utils/ColorUtils;->linearized(I)D

    move-result-wide v0

    .line 126
    invoke-virtual {p0, p1}, Lcom/materialkolor/utils/ColorUtils;->greenFromArgb(I)I

    move-result v2

    invoke-virtual {p0, v2}, Lcom/materialkolor/utils/ColorUtils;->linearized(I)D

    move-result-wide v2

    .line 127
    invoke-virtual {p0, p1}, Lcom/materialkolor/utils/ColorUtils;->blueFromArgb(I)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/materialkolor/utils/ColorUtils;->linearized(I)D

    move-result-wide p0

    .line 128
    sget-object v4, Lcom/materialkolor/utils/MathUtils;->INSTANCE:Lcom/materialkolor/utils/MathUtils;

    const/4 v5, 0x3

    new-array v5, v5, [D

    const/4 v6, 0x0

    aput-wide v0, v5, v6

    const/4 v0, 0x1

    aput-wide v2, v5, v0

    const/4 v0, 0x2

    aput-wide p0, v5, v0

    sget-object p0, Lcom/materialkolor/utils/ColorUtils;->SRGB_TO_XYZ:[[D

    invoke-virtual {v4, v5, p0}, Lcom/materialkolor/utils/MathUtils;->matrixMultiply([D[[D)[D

    move-result-object p0

    return-object p0
.end method

.method public final yFromLstar(D)D
    .locals 2

    const-wide/high16 v0, 0x4030000000000000L    # 16.0

    add-double/2addr p1, v0

    const-wide/high16 v0, 0x405d000000000000L    # 116.0

    div-double/2addr p1, v0

    .line 219
    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/utils/ColorUtils;->labInvf(D)D

    move-result-wide p0

    const-wide/high16 v0, 0x4059000000000000L    # 100.0

    mul-double/2addr p0, v0

    return-wide p0
.end method
