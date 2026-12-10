.class final Lcom/materialkolor/palettes/TonalPalette$KeyColor;
.super Ljava/lang/Object;
.source "TonalPalette.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/palettes/TonalPalette;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "KeyColor"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/palettes/TonalPalette$KeyColor$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTonalPalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TonalPalette.kt\ncom/materialkolor/palettes/TonalPalette$KeyColor\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,189:1\n383#2,7:190\n*S KotlinDebug\n*F\n+ 1 TonalPalette.kt\ncom/materialkolor/palettes/TonalPalette$KeyColor\n*L\n130#1:190,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\u000cJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u0008j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0003`\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/materialkolor/palettes/TonalPalette$KeyColor;",
        "",
        "hue",
        "",
        "requestedChroma",
        "<init>",
        "(DD)V",
        "chromaCache",
        "Ljava/util/HashMap;",
        "",
        "Lkotlin/collections/HashMap;",
        "create",
        "Lcom/materialkolor/hct/Hct;",
        "maxChroma",
        "tone",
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
.field public static final Companion:Lcom/materialkolor/palettes/TonalPalette$KeyColor$Companion;

.field private static final MAX_CHROMA_VALUE:D = 200.0


# instance fields
.field private final chromaCache:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field private final hue:D

.field private final requestedChroma:D


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/materialkolor/palettes/TonalPalette$KeyColor$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/materialkolor/palettes/TonalPalette$KeyColor$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->Companion:Lcom/materialkolor/palettes/TonalPalette$KeyColor$Companion;

    return-void
.end method

.method public constructor <init>(DD)V
    .locals 0

    .line 69
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 70
    iput-wide p1, p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->hue:D

    .line 71
    iput-wide p3, p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->requestedChroma:D

    .line 76
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->chromaCache:Ljava/util/HashMap;

    return-void
.end method

.method private final maxChroma(I)D
    .locals 10

    .line 130
    iget-object v0, p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->chromaCache:Ljava/util/HashMap;

    check-cast v0, Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 190
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    .line 131
    sget-object v3, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    iget-wide v4, p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->hue:D

    const-wide/high16 v6, 0x4069000000000000L    # 200.0

    int-to-double v8, p1

    invoke-virtual/range {v3 .. v9}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    .line 193
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    :cond_0
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p0

    return-wide p0
.end method


# virtual methods
.method public final create()Lcom/materialkolor/hct/Hct;
    .locals 13

    const/4 v0, 0x0

    const/16 v1, 0x64

    move v2, v0

    :goto_0
    if-ge v2, v1, :cond_5

    add-int v3, v2, v1

    .line 98
    div-int/lit8 v3, v3, 0x2

    .line 99
    invoke-direct {p0, v3}, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->maxChroma(I)D

    move-result-wide v4

    add-int/lit8 v6, v3, 0x1

    invoke-direct {p0, v6}, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->maxChroma(I)D

    move-result-wide v7

    cmpg-double v4, v4, v7

    if-gez v4, :cond_0

    const/4 v4, 0x1

    goto :goto_1

    :cond_0
    move v4, v0

    .line 100
    :goto_1
    invoke-direct {p0, v3}, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->maxChroma(I)D

    move-result-wide v7

    iget-wide v9, p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->requestedChroma:D

    const-wide v11, 0x3f847ae147ae147bL    # 0.01

    sub-double/2addr v9, v11

    cmpl-double v5, v7, v9

    if-ltz v5, :cond_3

    add-int/lit8 v4, v2, -0x32

    .line 105
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    move-result v4

    add-int/lit8 v5, v1, -0x32

    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    move-result v5

    if-ge v4, v5, :cond_1

    goto :goto_2

    :cond_1
    if-ne v2, v3, :cond_2

    .line 109
    sget-object v6, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    iget-wide v7, p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->hue:D

    iget-wide v9, p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->requestedChroma:D

    int-to-double v11, v2

    invoke-virtual/range {v6 .. v12}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    return-object p0

    :cond_2
    move v2, v3

    goto :goto_0

    :cond_3
    if-eqz v4, :cond_4

    move v2, v6

    goto :goto_0

    :cond_4
    :goto_2
    move v1, v3

    goto :goto_0

    .line 125
    :cond_5
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    move v3, v2

    iget-wide v1, p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->hue:D

    iget-wide v4, p0, Lcom/materialkolor/palettes/TonalPalette$KeyColor;->requestedChroma:D

    int-to-double v6, v3

    move-wide v3, v4

    move-wide v5, v6

    invoke-virtual/range {v0 .. v6}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    return-object p0
.end method
