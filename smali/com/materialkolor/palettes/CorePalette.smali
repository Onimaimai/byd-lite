.class public final Lcom/materialkolor/palettes/CorePalette;
.super Ljava/lang/Object;
.source "CorePalette.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/palettes/CorePalette$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u000c\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u000b\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/materialkolor/palettes/CorePalette;",
        "",
        "argb",
        "",
        "isContent",
        "",
        "<init>",
        "(IZ)V",
        "a1",
        "Lcom/materialkolor/palettes/TonalPalette;",
        "getA1",
        "()Lcom/materialkolor/palettes/TonalPalette;",
        "a2",
        "getA2",
        "a3",
        "getA3",
        "n1",
        "getN1",
        "n2",
        "getN2",
        "error",
        "getError",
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
.field public static final Companion:Lcom/materialkolor/palettes/CorePalette$Companion;


# instance fields
.field private final a1:Lcom/materialkolor/palettes/TonalPalette;

.field private final a2:Lcom/materialkolor/palettes/TonalPalette;

.field private final a3:Lcom/materialkolor/palettes/TonalPalette;

.field private final error:Lcom/materialkolor/palettes/TonalPalette;

.field private final n1:Lcom/materialkolor/palettes/TonalPalette;

.field private final n2:Lcom/materialkolor/palettes/TonalPalette;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/materialkolor/palettes/CorePalette$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/materialkolor/palettes/CorePalette$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/materialkolor/palettes/CorePalette;->Companion:Lcom/materialkolor/palettes/CorePalette$Companion;

    return-void
.end method

.method private constructor <init>(IZ)V
    .locals 12

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 42
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {v0, p1}, Lcom/materialkolor/hct/Hct$Companion;->fromInt(I)Lcom/materialkolor/hct/Hct;

    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getHue()D

    move-result-wide v0

    .line 44
    invoke-virtual {p1}, Lcom/materialkolor/hct/Hct;->getChroma()D

    move-result-wide v2

    const-wide/high16 v4, 0x4020000000000000L    # 8.0

    const-wide/high16 v6, 0x4010000000000000L    # 4.0

    const-wide/high16 v8, 0x404e000000000000L    # 60.0

    if-eqz p2, :cond_0

    .line 46
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->a1:Lcom/materialkolor/palettes/TonalPalette;

    .line 47
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    const-wide/high16 v10, 0x4008000000000000L    # 3.0

    div-double v10, v2, v10

    invoke-virtual {p1, v0, v1, v10, v11}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->a2:Lcom/materialkolor/palettes/TonalPalette;

    .line 48
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    add-double/2addr v8, v0

    const-wide/high16 v10, 0x4000000000000000L    # 2.0

    div-double v10, v2, v10

    invoke-virtual {p1, v8, v9, v10, v11}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->a3:Lcom/materialkolor/palettes/TonalPalette;

    .line 49
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    const-wide/high16 v8, 0x4028000000000000L    # 12.0

    div-double v8, v2, v8

    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->min(DD)D

    move-result-wide v6

    invoke-virtual {p1, v0, v1, v6, v7}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->n1:Lcom/materialkolor/palettes/TonalPalette;

    .line 50
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    const-wide/high16 v6, 0x4018000000000000L    # 6.0

    div-double/2addr v2, v6

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(DD)D

    move-result-wide v2

    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->n2:Lcom/materialkolor/palettes/TonalPalette;

    goto :goto_0

    .line 52
    :cond_0
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    const-wide/high16 v10, 0x4048000000000000L    # 48.0

    invoke-static {v10, v11, v2, v3}, Ljava/lang/Math;->max(DD)D

    move-result-wide v2

    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->a1:Lcom/materialkolor/palettes/TonalPalette;

    .line 53
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    const-wide/high16 v2, 0x4030000000000000L    # 16.0

    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->a2:Lcom/materialkolor/palettes/TonalPalette;

    .line 54
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    add-double/2addr v8, v0

    const-wide/high16 v2, 0x4038000000000000L    # 24.0

    invoke-virtual {p1, v8, v9, v2, v3}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->a3:Lcom/materialkolor/palettes/TonalPalette;

    .line 55
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    invoke-virtual {p1, v0, v1, v6, v7}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->n1:Lcom/materialkolor/palettes/TonalPalette;

    .line 56
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    invoke-virtual {p1, v0, v1, v4, v5}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->n2:Lcom/materialkolor/palettes/TonalPalette;

    .line 58
    :goto_0
    sget-object p1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    const-wide/high16 v0, 0x4039000000000000L    # 25.0

    const-wide/high16 v2, 0x4055000000000000L    # 84.0

    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromHueAndChroma(DD)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p1

    iput-object p1, p0, Lcom/materialkolor/palettes/CorePalette;->error:Lcom/materialkolor/palettes/TonalPalette;

    return-void
.end method

.method public synthetic constructor <init>(IZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/materialkolor/palettes/CorePalette;-><init>(IZ)V

    return-void
.end method


# virtual methods
.method public final getA1()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 34
    iget-object p0, p0, Lcom/materialkolor/palettes/CorePalette;->a1:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getA2()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 35
    iget-object p0, p0, Lcom/materialkolor/palettes/CorePalette;->a2:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getA3()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 36
    iget-object p0, p0, Lcom/materialkolor/palettes/CorePalette;->a3:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getError()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 39
    iget-object p0, p0, Lcom/materialkolor/palettes/CorePalette;->error:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getN1()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 37
    iget-object p0, p0, Lcom/materialkolor/palettes/CorePalette;->n1:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method

.method public final getN2()Lcom/materialkolor/palettes/TonalPalette;
    .locals 0

    .line 38
    iget-object p0, p0, Lcom/materialkolor/palettes/CorePalette;->n2:Lcom/materialkolor/palettes/TonalPalette;

    return-object p0
.end method
