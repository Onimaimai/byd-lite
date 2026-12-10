.class public final Lcom/materialkolor/palettes/TonalPalette;
.super Ljava/lang/Object;
.source "TonalPalette.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/palettes/TonalPalette$Companion;,
        Lcom/materialkolor/palettes/TonalPalette$KeyColor;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010%\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB!\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0003J\u0013\u0010\u0013\u001a\u00020\u00142\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010\u0016\u001a\u00020\u0010H\u0016J\u0008\u0010\u0017\u001a\u00020\u0018H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/materialkolor/palettes/TonalPalette;",
        "",
        "hue",
        "",
        "chroma",
        "keyColor",
        "Lcom/materialkolor/hct/Hct;",
        "<init>",
        "(DDLcom/materialkolor/hct/Hct;)V",
        "getHue",
        "()D",
        "getChroma",
        "getKeyColor",
        "()Lcom/materialkolor/hct/Hct;",
        "cache",
        "",
        "",
        "tone",
        "getHct",
        "equals",
        "",
        "other",
        "hashCode",
        "toString",
        "",
        "KeyColor",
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
.field public static final Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;


# instance fields
.field private cache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final chroma:D

.field private final hue:D

.field private final keyColor:Lcom/materialkolor/hct/Hct;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/materialkolor/palettes/TonalPalette$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/materialkolor/palettes/TonalPalette$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    return-void
.end method

.method private constructor <init>(DDLcom/materialkolor/hct/Hct;)V
    .locals 0

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    iput-wide p1, p0, Lcom/materialkolor/palettes/TonalPalette;->hue:D

    .line 33
    iput-wide p3, p0, Lcom/materialkolor/palettes/TonalPalette;->chroma:D

    .line 34
    iput-object p5, p0, Lcom/materialkolor/palettes/TonalPalette;->keyColor:Lcom/materialkolor/hct/Hct;

    .line 36
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    check-cast p1, Ljava/util/Map;

    iput-object p1, p0, Lcom/materialkolor/palettes/TonalPalette;->cache:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(DDLcom/materialkolor/hct/Hct;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Lcom/materialkolor/palettes/TonalPalette;-><init>(DDLcom/materialkolor/hct/Hct;)V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/materialkolor/palettes/TonalPalette;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/materialkolor/palettes/TonalPalette;

    iget-wide v3, p0, Lcom/materialkolor/palettes/TonalPalette;->hue:D

    iget-wide v5, p1, Lcom/materialkolor/palettes/TonalPalette;->hue:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget-wide v3, p0, Lcom/materialkolor/palettes/TonalPalette;->chroma:D

    iget-wide v5, p1, Lcom/materialkolor/palettes/TonalPalette;->chroma:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_3

    return v2

    :cond_3
    iget-object p0, p0, Lcom/materialkolor/palettes/TonalPalette;->keyColor:Lcom/materialkolor/hct/Hct;

    iget-object p1, p1, Lcom/materialkolor/palettes/TonalPalette;->keyColor:Lcom/materialkolor/hct/Hct;

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getChroma()D
    .locals 2

    .line 33
    iget-wide v0, p0, Lcom/materialkolor/palettes/TonalPalette;->chroma:D

    return-wide v0
.end method

.method public final getHct(D)Lcom/materialkolor/hct/Hct;
    .locals 7

    .line 64
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    iget-wide v1, p0, Lcom/materialkolor/palettes/TonalPalette;->hue:D

    iget-wide v3, p0, Lcom/materialkolor/palettes/TonalPalette;->chroma:D

    move-wide v5, p1

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    return-object p0
.end method

.method public final getHue()D
    .locals 2

    .line 32
    iget-wide v0, p0, Lcom/materialkolor/palettes/TonalPalette;->hue:D

    return-wide v0
.end method

.method public final getKeyColor()Lcom/materialkolor/hct/Hct;
    .locals 0

    .line 34
    iget-object p0, p0, Lcom/materialkolor/palettes/TonalPalette;->keyColor:Lcom/materialkolor/hct/Hct;

    return-object p0
.end method

.method public hashCode()I
    .locals 3

    iget-wide v0, p0, Lcom/materialkolor/palettes/TonalPalette;->hue:D

    invoke-static {v0, v1}, Ljava/lang/Double;->hashCode(D)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lcom/materialkolor/palettes/TonalPalette;->chroma:D

    invoke-static {v1, v2}, Ljava/lang/Double;->hashCode(D)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object p0, p0, Lcom/materialkolor/palettes/TonalPalette;->keyColor:Lcom/materialkolor/hct/Hct;

    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->hashCode()I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-wide v0, p0, Lcom/materialkolor/palettes/TonalPalette;->hue:D

    iget-wide v2, p0, Lcom/materialkolor/palettes/TonalPalette;->chroma:D

    iget-object p0, p0, Lcom/materialkolor/palettes/TonalPalette;->keyColor:Lcom/materialkolor/hct/Hct;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "TonalPalette(hue="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", chroma="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", keyColor="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ")"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public final tone(I)I
    .locals 8

    .line 45
    iget-object v0, p0, Lcom/materialkolor/palettes/TonalPalette;->cache:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_0

    .line 46
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0

    :cond_0
    const/16 v0, 0x63

    if-ne p1, v0, :cond_1

    .line 48
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    iget-wide v1, p0, Lcom/materialkolor/palettes/TonalPalette;->hue:D

    invoke-virtual {v0, v1, v2}, Lcom/materialkolor/hct/Hct$Companion;->isYellow(D)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 49
    sget-object v0, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    const/16 v1, 0x62

    invoke-virtual {p0, v1}, Lcom/materialkolor/palettes/TonalPalette;->tone(I)I

    move-result v1

    const/16 v2, 0x64

    invoke-virtual {p0, v2}, Lcom/materialkolor/palettes/TonalPalette;->tone(I)I

    move-result v2

    invoke-static {v0, v1, v2}, Lcom/materialkolor/palettes/TonalPalette$Companion;->access$averageArgb(Lcom/materialkolor/palettes/TonalPalette$Companion;II)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0

    .line 51
    :cond_1
    sget-object v1, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    iget-wide v2, p0, Lcom/materialkolor/palettes/TonalPalette;->hue:D

    iget-wide v4, p0, Lcom/materialkolor/palettes/TonalPalette;->chroma:D

    int-to-double v6, p1

    invoke-virtual/range {v1 .. v7}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object v0

    invoke-virtual {v0}, Lcom/materialkolor/hct/Hct;->toInt()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 54
    :goto_0
    iget-object p0, p0, Lcom/materialkolor/palettes/TonalPalette;->cache:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0
.end method
