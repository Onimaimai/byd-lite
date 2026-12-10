.class public final Lcom/materialkolor/palettes/TonalPalette$Companion;
.super Ljava/lang/Object;
.source "TonalPalette.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/palettes/TonalPalette;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0002\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/materialkolor/palettes/TonalPalette$Companion;",
        "",
        "<init>",
        "()V",
        "fromInt",
        "Lcom/materialkolor/palettes/TonalPalette;",
        "argb",
        "",
        "fromHct",
        "hct",
        "Lcom/materialkolor/hct/Hct;",
        "fromHueAndChroma",
        "hue",
        "",
        "chroma",
        "averageArgb",
        "argb1",
        "argb2",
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

    .line 139
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/materialkolor/palettes/TonalPalette$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$averageArgb(Lcom/materialkolor/palettes/TonalPalette$Companion;II)I
    .locals 0

    .line 139
    invoke-direct {p0, p1, p2}, Lcom/materialkolor/palettes/TonalPalette$Companion;->averageArgb(II)I

    move-result p0

    return p0
.end method

.method private final averageArgb(II)I
    .locals 3

    ushr-int/lit8 p0, p1, 0x10

    and-int/lit16 p0, p0, 0xff

    ushr-int/lit8 v0, p1, 0x8

    and-int/lit16 v0, v0, 0xff

    and-int/lit16 p1, p1, 0xff

    ushr-int/lit8 v1, p2, 0x10

    and-int/lit16 v1, v1, 0xff

    ushr-int/lit8 v2, p2, 0x8

    and-int/lit16 v2, v2, 0xff

    and-int/lit16 p2, p2, 0xff

    add-int/2addr p0, v1

    int-to-float p0, p0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr p0, v1

    .line 181
    invoke-static {p0}, Lkotlin/math/MathKt;->roundToInt(F)I

    move-result p0

    add-int/2addr v0, v2

    int-to-float v0, v0

    div-float/2addr v0, v1

    .line 182
    invoke-static {v0}, Lkotlin/math/MathKt;->roundToInt(F)I

    move-result v0

    add-int/2addr p1, p2

    int-to-float p1, p1

    div-float/2addr p1, v1

    .line 183
    invoke-static {p1}, Lkotlin/math/MathKt;->roundToInt(F)I

    move-result p1

    and-int/lit16 p0, p0, 0xff

    shl-int/lit8 p0, p0, 0x10

    const/high16 p2, -0x1000000

    or-int/2addr p0, p2

    and-int/lit16 p2, v0, 0xff

    shl-int/lit8 p2, p2, 0x8

    or-int/2addr p0, p2

    and-int/lit16 p1, p1, 0xff

    or-int/2addr p0, p1

    return p0
.end method


# virtual methods
.method public final fromHct(Lcom/materialkolor/hct/Hct;)Lcom/materialkolor/palettes/TonalPalette;
    .locals 7

    const-string p0, "hct"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    new-instance v0, Lcom/materialkolor/palettes/TonalPalette;

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v1

    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v3

    const/4 v6, 0x0

    move-object v5, p1

    invoke-direct/range {v0 .. v6}, Lcom/materialkolor/palettes/TonalPalette;-><init>(DDLcom/materialkolor/hct/Hct;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public final fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;
    .locals 7

    .line 167
    new-instance p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/materialkolor/palettes/TonalPalette$KeyColor;-><init>(DD)V

    invoke-virtual {p0}, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->create()Lcom/materialkolor/hct/Hct;

    move-result-object v5

    .line 168
    new-instance v0, Lcom/materialkolor/palettes/TonalPalette;

    const/4 v6, 0x0

    move-wide v1, p1

    move-wide v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/materialkolor/palettes/TonalPalette;-><init>(DDLcom/materialkolor/hct/Hct;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public final fromInt(I)Lcom/materialkolor/palettes/TonalPalette;
    .locals 1

    .line 146
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {v0, p1}, Lcom/materialkolor/hct/Hct$Companion;->fromInt(I)Lcom/materialkolor/hct/Hct;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHct(Lcom/materialkolor/hct/Hct;)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p0

    return-object p0
.end method
