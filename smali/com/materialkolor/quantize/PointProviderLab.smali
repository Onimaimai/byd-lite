.class public final Lcom/materialkolor/quantize/PointProviderLab;
.super Ljava/lang/Object;
.source "PointProviderLab.kt"

# interfaces
.implements Lcom/materialkolor/quantize/PointProvider;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0016\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/materialkolor/quantize/PointProviderLab;",
        "Lcom/materialkolor/quantize/PointProvider;",
        "<init>",
        "()V",
        "fromInt",
        "",
        "argb",
        "",
        "toInt",
        "point",
        "distance",
        "",
        "a",
        "b",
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
.method public constructor <init>()V
    .locals 0

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public distance([D[D)D
    .locals 6

    const-string p0, "a"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "b"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p0, 0x0

    .line 51
    aget-wide v0, p1, p0

    aget-wide v2, p2, p0

    sub-double/2addr v0, v2

    const/4 p0, 0x1

    .line 52
    aget-wide v2, p1, p0

    aget-wide v4, p2, p0

    sub-double/2addr v2, v4

    const/4 p0, 0x2

    .line 53
    aget-wide v4, p1, p0

    aget-wide p0, p2, p0

    sub-double/2addr v4, p0

    mul-double/2addr v0, v0

    mul-double/2addr v2, v2

    add-double/2addr v0, v2

    mul-double/2addr v4, v4

    add-double/2addr v0, v4

    return-wide v0
.end method

.method public fromInt(I)[D
    .locals 8

    .line 30
    sget-object p0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {p0, p1}, Lcom/materialkolor/utils/ColorUtils;->labFromArgb(I)[D

    move-result-object p0

    const/4 p1, 0x0

    .line 31
    aget-wide v0, p0, p1

    const/4 v2, 0x1

    aget-wide v3, p0, v2

    const/4 v5, 0x2

    aget-wide v6, p0, v5

    const/4 p0, 0x3

    new-array p0, p0, [D

    aput-wide v0, p0, p1

    aput-wide v3, p0, v2

    aput-wide v6, p0, v5

    return-object p0
.end method

.method public toInt([D)I
    .locals 7

    const-string p0, "point"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    sget-object v0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    const/4 p0, 0x0

    aget-wide v1, p1, p0

    const/4 p0, 0x1

    aget-wide v3, p1, p0

    const/4 p0, 0x2

    aget-wide v5, p1, p0

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/utils/ColorUtils;->argbFromLab(DDD)I

    move-result p0

    return p0
.end method
