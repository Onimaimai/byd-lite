.class public final Lcom/materialkolor/dynamiccolor/DynamicColor;
.super Ljava/lang/Object;
.source "DynamicColor.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 02\u00020\u0001:\u00010B\u00db\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0018\u0008\u0002\u0010\u000c\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0005\u0012\u0018\u0008\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0005\u0012\u0018\u0008\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0005\u0012\u0018\u0008\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0005\u0012\u0018\u0008\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0005\u0012\u0018\u0008\u0002\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000e\u0010&\u001a\u00020\'2\u0006\u0010(\u001a\u00020\u0006J\u000e\u0010)\u001a\u00020$2\u0006\u0010(\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0006J\u0006\u0010*\u001a\u00020+J\u0013\u0010,\u001a\u00020\u000b2\u0008\u0010-\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010.\u001a\u00020\'H\u0016J\u0008\u0010/\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019R\u001d\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u001bR!\u0010\u000c\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u0019R!\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u0019R!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u0019R!\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001f\u0010\u0019R!\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010\u0019R!\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008!\u0010\u0019R*\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020$0#j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020$`%X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061"
    }
    d2 = {
        "Lcom/materialkolor/dynamiccolor/DynamicColor;",
        "",
        "name",
        "",
        "palette",
        "Lkotlin/Function1;",
        "Lcom/materialkolor/scheme/DynamicScheme;",
        "Lcom/materialkolor/palettes/TonalPalette;",
        "tone",
        "",
        "isBackground",
        "",
        "chromaMultiplier",
        "background",
        "secondBackground",
        "contrastCurve",
        "Lcom/materialkolor/dynamiccolor/ContrastCurve;",
        "toneDeltaPair",
        "Lcom/materialkolor/dynamiccolor/ToneDeltaPair;",
        "opacity",
        "<init>",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "getName",
        "()Ljava/lang/String;",
        "getPalette",
        "()Lkotlin/jvm/functions/Function1;",
        "getTone",
        "()Z",
        "getChromaMultiplier",
        "getBackground",
        "getSecondBackground",
        "getContrastCurve",
        "getToneDeltaPair",
        "getOpacity",
        "hctCache",
        "Ljava/util/HashMap;",
        "Lcom/materialkolor/hct/Hct;",
        "Lkotlin/collections/HashMap;",
        "getArgb",
        "",
        "scheme",
        "getHct",
        "toBuilder",
        "Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;",
        "equals",
        "other",
        "hashCode",
        "toString",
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
.field public static final Companion:Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;


# instance fields
.field private final background:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/DynamicColor;",
            ">;"
        }
    .end annotation
.end field

.field private final chromaMultiplier:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field private final contrastCurve:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/ContrastCurve;",
            ">;"
        }
    .end annotation
.end field

.field private final hctCache:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/hct/Hct;",
            ">;"
        }
    .end annotation
.end field

.field private final isBackground:Z

.field private final name:Ljava/lang/String;

.field private final opacity:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field private final palette:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/palettes/TonalPalette;",
            ">;"
        }
    .end annotation
.end field

.field private final secondBackground:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/DynamicColor;",
            ">;"
        }
    .end annotation
.end field

.field private final tone:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field private final toneDeltaPair:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/ToneDeltaPair;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/materialkolor/dynamiccolor/DynamicColor;->Companion:Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/palettes/TonalPalette;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/DynamicColor;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/DynamicColor;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/ContrastCurve;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/ToneDeltaPair;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;)V"
        }
    .end annotation

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "palette"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tone"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 75
    iput-object p1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->name:Ljava/lang/String;

    .line 76
    iput-object p2, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->palette:Lkotlin/jvm/functions/Function1;

    .line 77
    iput-object p3, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->tone:Lkotlin/jvm/functions/Function1;

    .line 78
    iput-boolean p4, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->isBackground:Z

    .line 79
    iput-object p5, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->chromaMultiplier:Lkotlin/jvm/functions/Function1;

    .line 80
    iput-object p6, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->background:Lkotlin/jvm/functions/Function1;

    .line 81
    iput-object p7, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->secondBackground:Lkotlin/jvm/functions/Function1;

    .line 82
    iput-object p8, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->contrastCurve:Lkotlin/jvm/functions/Function1;

    .line 83
    iput-object p9, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->toneDeltaPair:Lkotlin/jvm/functions/Function1;

    .line 84
    iput-object p10, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->opacity:Lkotlin/jvm/functions/Function1;

    .line 86
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->hctCache:Ljava/util/HashMap;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p12, p11, 0x10

    const/4 v0, 0x0

    if-eqz p12, :cond_0

    move-object p5, v0

    :cond_0
    and-int/lit8 p12, p11, 0x20

    if-eqz p12, :cond_1

    move-object p6, v0

    :cond_1
    and-int/lit8 p12, p11, 0x40

    if-eqz p12, :cond_2

    move-object p7, v0

    :cond_2
    and-int/lit16 p12, p11, 0x80

    if-eqz p12, :cond_3

    move-object p8, v0

    :cond_3
    and-int/lit16 p12, p11, 0x100

    if-eqz p12, :cond_4

    move-object p9, v0

    :cond_4
    and-int/lit16 p11, p11, 0x200

    if-eqz p11, :cond_5

    move-object p10, v0

    .line 74
    :cond_5
    invoke-direct/range {p0 .. p10}, Lcom/materialkolor/dynamiccolor/DynamicColor;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/materialkolor/dynamiccolor/DynamicColor;

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->name:Ljava/lang/String;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;->name:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->palette:Lkotlin/jvm/functions/Function1;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;->palette:Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->tone:Lkotlin/jvm/functions/Function1;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;->tone:Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-boolean v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->isBackground:Z

    iget-boolean v3, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;->isBackground:Z

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->chromaMultiplier:Lkotlin/jvm/functions/Function1;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;->chromaMultiplier:Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->background:Lkotlin/jvm/functions/Function1;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;->background:Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->secondBackground:Lkotlin/jvm/functions/Function1;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;->secondBackground:Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->contrastCurve:Lkotlin/jvm/functions/Function1;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;->contrastCurve:Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->toneDeltaPair:Lkotlin/jvm/functions/Function1;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;->toneDeltaPair:Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->opacity:Lkotlin/jvm/functions/Function1;

    iget-object p1, p1, Lcom/materialkolor/dynamiccolor/DynamicColor;->opacity:Lkotlin/jvm/functions/Function1;

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    return v2

    :cond_b
    return v0
.end method

.method public final getArgb(Lcom/materialkolor/scheme/DynamicScheme;)I
    .locals 3

    const-string v0, "scheme"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    invoke-virtual {p0, p1}, Lcom/materialkolor/dynamiccolor/DynamicColor;->getHct(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/hct/Hct;

    move-result-object v0

    invoke-virtual {v0}, Lcom/materialkolor/hct/Hct;->toInt()I

    move-result v0

    .line 96
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->opacity:Lkotlin/jvm/functions/Function1;

    if-eqz v1, :cond_0

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Double;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 97
    :goto_0
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->opacity:Lkotlin/jvm/functions/Function1;

    if-eqz p0, :cond_2

    if-nez p1, :cond_1

    goto :goto_1

    .line 101
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p0

    const-wide v1, 0x406fe00000000000L    # 255.0

    mul-double/2addr p0, v1

    invoke-static {p0, p1}, Ljava/lang/Math;->rint(D)D

    move-result-wide p0

    double-to-int p0, p0

    const/4 p1, 0x0

    const/16 v1, 0xff

    invoke-static {p0, p1, v1}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p0

    const p1, 0xffffff

    and-int/2addr p1, v0

    shl-int/lit8 p0, p0, 0x18

    or-int/2addr p0, p1

    return p0

    :cond_2
    :goto_1
    return v0
.end method

.method public final getBackground()Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/DynamicColor;",
            ">;"
        }
    .end annotation

    .line 80
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->background:Lkotlin/jvm/functions/Function1;

    return-object p0
.end method

.method public final getChromaMultiplier()Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 79
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->chromaMultiplier:Lkotlin/jvm/functions/Function1;

    return-object p0
.end method

.method public final getContrastCurve()Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/ContrastCurve;",
            ">;"
        }
    .end annotation

    .line 82
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->contrastCurve:Lkotlin/jvm/functions/Function1;

    return-object p0
.end method

.method public final getHct(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/hct/Hct;
    .locals 3

    const-string v0, "scheme"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    iget-object v0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->hctCache:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/materialkolor/hct/Hct;

    if-eqz v0, :cond_0

    return-object v0

    .line 122
    :cond_0
    sget-object v0, Lcom/materialkolor/dynamiccolor/ColorSpecs;->INSTANCE:Lcom/materialkolor/dynamiccolor/ColorSpecs;

    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getSpecVersion()Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/ColorSpecs;->get(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;)Lcom/materialkolor/dynamiccolor/ColorSpec;

    move-result-object v0

    invoke-interface {v0, p1, p0}, Lcom/materialkolor/dynamiccolor/ColorSpec;->getHct(Lcom/materialkolor/scheme/DynamicScheme;Lcom/materialkolor/dynamiccolor/DynamicColor;)Lcom/materialkolor/hct/Hct;

    move-result-object v0

    .line 124
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->hctCache:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    move-result v1

    const/4 v2, 0x4

    if-le v1, v2, :cond_1

    .line 125
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->hctCache:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 128
    :cond_1
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->hctCache:Ljava/util/HashMap;

    check-cast p0, Ljava/util/Map;

    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 75
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->name:Ljava/lang/String;

    return-object p0
.end method

.method public final getOpacity()Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 84
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->opacity:Lkotlin/jvm/functions/Function1;

    return-object p0
.end method

.method public final getPalette()Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/palettes/TonalPalette;",
            ">;"
        }
    .end annotation

    .line 76
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->palette:Lkotlin/jvm/functions/Function1;

    return-object p0
.end method

.method public final getSecondBackground()Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/DynamicColor;",
            ">;"
        }
    .end annotation

    .line 81
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->secondBackground:Lkotlin/jvm/functions/Function1;

    return-object p0
.end method

.method public final getTone(Lcom/materialkolor/scheme/DynamicScheme;)D
    .locals 2

    const-string v0, "scheme"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    sget-object v0, Lcom/materialkolor/dynamiccolor/ColorSpecs;->INSTANCE:Lcom/materialkolor/dynamiccolor/ColorSpecs;

    invoke-virtual {p1}, Lcom/materialkolor/scheme/DynamicScheme;->getSpecVersion()Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/ColorSpecs;->get(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;)Lcom/materialkolor/dynamiccolor/ColorSpec;

    move-result-object v0

    invoke-interface {v0, p1, p0}, Lcom/materialkolor/dynamiccolor/ColorSpec;->getTone(Lcom/materialkolor/scheme/DynamicScheme;Lcom/materialkolor/dynamiccolor/DynamicColor;)D

    move-result-wide p0

    return-wide p0
.end method

.method public final getTone()Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 77
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->tone:Lkotlin/jvm/functions/Function1;

    return-object p0
.end method

.method public final getToneDeltaPair()Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/ToneDeltaPair;",
            ">;"
        }
    .end annotation

    .line 83
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->toneDeltaPair:Lkotlin/jvm/functions/Function1;

    return-object p0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->name:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->palette:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->tone:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->isBackground:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->chromaMultiplier:Lkotlin/jvm/functions/Function1;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->background:Lkotlin/jvm/functions/Function1;

    if-nez v1, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_1
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->secondBackground:Lkotlin/jvm/functions/Function1;

    if-nez v1, :cond_2

    move v1, v2

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_2
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->contrastCurve:Lkotlin/jvm/functions/Function1;

    if-nez v1, :cond_3

    move v1, v2

    goto :goto_3

    :cond_3
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_3
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->toneDeltaPair:Lkotlin/jvm/functions/Function1;

    if-nez v1, :cond_4

    move v1, v2

    goto :goto_4

    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_4
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->opacity:Lkotlin/jvm/functions/Function1;

    if-nez p0, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_5
    add-int/2addr v0, v2

    return v0
.end method

.method public final isBackground()Z
    .locals 0

    .line 78
    iget-boolean p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->isBackground:Z

    return p0
.end method

.method public final toBuilder()Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;
    .locals 2

    .line 138
    new-instance v0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    invoke-direct {v0}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;-><init>()V

    .line 139
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->setName(Ljava/lang/String;)Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    move-result-object v0

    .line 140
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->palette:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->setPalette(Lkotlin/jvm/functions/Function1;)Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    move-result-object v0

    .line 141
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->tone:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->setTone(Lkotlin/jvm/functions/Function1;)Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    move-result-object v0

    .line 142
    iget-boolean v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->isBackground:Z

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->setIsBackground(Z)Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    move-result-object v0

    .line 143
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->chromaMultiplier:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->setChromaMultiplier(Lkotlin/jvm/functions/Function1;)Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    move-result-object v0

    .line 144
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->background:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->setBackground(Lkotlin/jvm/functions/Function1;)Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    move-result-object v0

    .line 145
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->secondBackground:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->setSecondBackground(Lkotlin/jvm/functions/Function1;)Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    move-result-object v0

    .line 146
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->contrastCurve:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->setContrastCurve(Lkotlin/jvm/functions/Function1;)Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    move-result-object v0

    .line 147
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->toneDeltaPair:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->setToneDeltaPair(Lkotlin/jvm/functions/Function1;)Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    move-result-object v0

    .line 148
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->opacity:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, p0}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->setOpacity(Lkotlin/jvm/functions/Function1;)Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    move-result-object p0

    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 11

    iget-object v0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->name:Ljava/lang/String;

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->palette:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->tone:Lkotlin/jvm/functions/Function1;

    iget-boolean v3, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->isBackground:Z

    iget-object v4, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->chromaMultiplier:Lkotlin/jvm/functions/Function1;

    iget-object v5, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->background:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->secondBackground:Lkotlin/jvm/functions/Function1;

    iget-object v7, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->contrastCurve:Lkotlin/jvm/functions/Function1;

    iget-object v8, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->toneDeltaPair:Lkotlin/jvm/functions/Function1;

    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor;->opacity:Lkotlin/jvm/functions/Function1;

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "DynamicColor(name="

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v9, ", palette="

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", tone="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", isBackground="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", chromaMultiplier="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", background="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", secondBackground="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", contrastCurve="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", toneDeltaPair="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", opacity="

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
