.class public final Lcom/materialkolor/contrast/Contrast;
.super Ljava/lang/Object;
.source "Contrast.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u000f\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u000c\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0016\u0010\u0012\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0016\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0016\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/materialkolor/contrast/Contrast;",
        "",
        "<init>",
        "()V",
        "RATIO_MIN",
        "",
        "RATIO_MAX",
        "RATIO_30",
        "RATIO_45",
        "RATIO_70",
        "CONTRAST_RATIO_EPSILON",
        "LUMINANCE_GAMUT_MAP_TOLERANCE",
        "ratioOfYs",
        "y1",
        "y2",
        "ratioOfTones",
        "tone1",
        "tone2",
        "lighter",
        "tone",
        "ratio",
        "",
        "lighterUnsafe",
        "darker",
        "darkerUnsafe",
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
.field private static final CONTRAST_RATIO_EPSILON:D = 0.04

.field public static final INSTANCE:Lcom/materialkolor/contrast/Contrast;

.field private static final LUMINANCE_GAMUT_MAP_TOLERANCE:D = 0.4

.field private static final RATIO_30:D = 3.0

.field private static final RATIO_45:D = 4.5

.field private static final RATIO_70:D = 7.0

.field private static final RATIO_MAX:D = 21.0

.field private static final RATIO_MIN:D = 1.0


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/materialkolor/contrast/Contrast;

    invoke-direct {v0}, Lcom/materialkolor/contrast/Contrast;-><init>()V

    sput-object v0, Lcom/materialkolor/contrast/Contrast;->INSTANCE:Lcom/materialkolor/contrast/Contrast;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final darker(DD)D
    .locals 11

    const-wide/16 v0, 0x0

    cmpg-double v2, p1, v0

    const-wide/high16 v3, -0x4010000000000000L    # -1.0

    if-ltz v2, :cond_4

    const-wide/high16 v5, 0x4059000000000000L    # 100.0

    cmpl-double v2, p1, v5

    if-lez v2, :cond_0

    goto :goto_0

    .line 226
    :cond_0
    sget-object v2, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {v2, p1, p2}, Lcom/materialkolor/utils/ColorUtils;->yFromLstar(D)D

    move-result-wide p1

    const-wide/high16 v7, 0x4014000000000000L    # 5.0

    add-double v9, p1, v7

    div-double/2addr v9, p3

    sub-double/2addr v9, v7

    cmpg-double v2, v9, v0

    if-ltz v2, :cond_4

    cmpl-double v2, v9, v5

    if-lez v2, :cond_1

    goto :goto_0

    .line 231
    :cond_1
    invoke-virtual {p0, p1, p2, v9, v10}, Lcom/materialkolor/contrast/Contrast;->ratioOfYs(DD)D

    move-result-wide p0

    sub-double v7, p0, p3

    .line 232
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(D)D

    move-result-wide v7

    cmpg-double p0, p0, p3

    if-gez p0, :cond_2

    const-wide p0, 0x3fa47ae147ae147bL    # 0.04

    cmpl-double p0, v7, p0

    if-lez p0, :cond_2

    return-wide v3

    .line 238
    :cond_2
    sget-object p0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {p0, v9, v10}, Lcom/materialkolor/utils/ColorUtils;->lstarFromY(D)D

    move-result-wide p0

    const-wide p2, 0x3fd999999999999aL    # 0.4

    sub-double/2addr p0, p2

    cmpg-double p2, p0, v0

    if-ltz p2, :cond_4

    cmpl-double p2, p0, v5

    if-lez p2, :cond_3

    goto :goto_0

    :cond_3
    return-wide p0

    :cond_4
    :goto_0
    return-wide v3
.end method

.method public final darker(DF)F
    .locals 2

    float-to-double v0, p3

    .line 258
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/materialkolor/contrast/Contrast;->darker(DD)D

    move-result-wide p0

    double-to-float p0, p0

    return p0
.end method

.method public final darkerUnsafe(DD)D
    .locals 0

    .line 273
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/materialkolor/contrast/Contrast;->darker(DD)D

    move-result-wide p0

    const-wide/16 p2, 0x0

    .line 274
    invoke-static {p2, p3, p0, p1}, Ljava/lang/Math;->max(DD)D

    move-result-wide p0

    return-wide p0
.end method

.method public final darkerUnsafe(DF)F
    .locals 2

    float-to-double v0, p3

    .line 289
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/materialkolor/contrast/Contrast;->darkerUnsafe(DD)D

    move-result-wide p0

    double-to-float p0, p0

    return p0
.end method

.method public final lighter(DD)D
    .locals 11

    const-wide/16 v0, 0x0

    cmpg-double v2, p1, v0

    const-wide/high16 v3, -0x4010000000000000L    # -1.0

    if-ltz v2, :cond_4

    const-wide/high16 v5, 0x4059000000000000L    # 100.0

    cmpl-double v2, p1, v5

    if-lez v2, :cond_0

    goto :goto_0

    .line 147
    :cond_0
    sget-object v2, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {v2, p1, p2}, Lcom/materialkolor/utils/ColorUtils;->yFromLstar(D)D

    move-result-wide p1

    const-wide/high16 v7, 0x4014000000000000L    # 5.0

    add-double v9, p1, v7

    mul-double/2addr v9, p3

    sub-double/2addr v9, v7

    cmpg-double v2, v9, v0

    if-ltz v2, :cond_4

    cmpl-double v2, v9, v5

    if-lez v2, :cond_1

    goto :goto_0

    .line 152
    :cond_1
    invoke-virtual {p0, v9, v10, p1, p2}, Lcom/materialkolor/contrast/Contrast;->ratioOfYs(DD)D

    move-result-wide p0

    sub-double v7, p0, p3

    .line 153
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(D)D

    move-result-wide v7

    cmpg-double p0, p0, p3

    if-gez p0, :cond_2

    const-wide p0, 0x3fa47ae147ae147bL    # 0.04

    cmpl-double p0, v7, p0

    if-lez p0, :cond_2

    return-wide v3

    .line 157
    :cond_2
    sget-object p0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {p0, v9, v10}, Lcom/materialkolor/utils/ColorUtils;->lstarFromY(D)D

    move-result-wide p0

    const-wide p2, 0x3fd999999999999aL    # 0.4

    add-double/2addr p0, p2

    cmpg-double p2, p0, v0

    if-ltz p2, :cond_4

    cmpl-double p2, p0, v5

    if-lez p2, :cond_3

    goto :goto_0

    :cond_3
    return-wide p0

    :cond_4
    :goto_0
    return-wide v3
.end method

.method public final lighter(DF)F
    .locals 2

    float-to-double v0, p3

    .line 177
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/materialkolor/contrast/Contrast;->lighter(DD)D

    move-result-wide p0

    double-to-float p0, p0

    return p0
.end method

.method public final lighterUnsafe(DD)D
    .locals 0

    .line 192
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/materialkolor/contrast/Contrast;->lighter(DD)D

    move-result-wide p0

    const-wide/16 p2, 0x0

    cmpg-double p2, p0, p2

    if-gez p2, :cond_0

    const-wide/high16 p0, 0x4059000000000000L    # 100.0

    :cond_0
    return-wide p0
.end method

.method public final lighterUnsafe(DF)F
    .locals 2

    float-to-double v0, p3

    .line 208
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/materialkolor/contrast/Contrast;->lighterUnsafe(DD)D

    move-result-wide p0

    double-to-float p0, p0

    return p0
.end method

.method public final ratioOfTones(DD)D
    .locals 1

    .line 129
    sget-object v0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {v0, p1, p2}, Lcom/materialkolor/utils/ColorUtils;->yFromLstar(D)D

    move-result-wide p1

    sget-object v0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {v0, p3, p4}, Lcom/materialkolor/utils/ColorUtils;->yFromLstar(D)D

    move-result-wide p3

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/materialkolor/contrast/Contrast;->ratioOfYs(DD)D

    move-result-wide p0

    return-wide p0
.end method

.method public final ratioOfYs(DD)D
    .locals 2

    .line 102
    invoke-static {p1, p2, p3, p4}, Ljava/lang/Math;->max(DD)D

    move-result-wide v0

    cmpg-double p0, v0, p3

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    move-wide p1, p3

    :goto_0
    const-wide/high16 p3, 0x4014000000000000L    # 5.0

    add-double/2addr v0, p3

    add-double/2addr p1, p3

    div-double/2addr v0, p1

    return-wide v0
.end method
