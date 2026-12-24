.class public final Lcom/byd/lite/trip/RecentTripSource;
.super Ljava/lang/Object;
.source "RecentTrip.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRecentTrip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentTrip.kt\ncom/byd/lite/trip/RecentTripSource\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,200:1\n81#2:201\n107#2,2:202\n81#2:204\n107#2,2:205\n*S KotlinDebug\n*F\n+ 1 RecentTrip.kt\ncom/byd/lite/trip/RecentTripSource\n*L\n67#1:201\n67#1:202,2\n69#1:204\n69#1:205,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010\u0002\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J\u0008\u0010\u0016\u001a\u00020\u0015H\u0007R/\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00058@@BX\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8@@BX\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u000c\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012"
    }
    d2 = {
        "Lcom/byd/lite/trip/RecentTripSource;",
        "",
        "<init>",
        "()V",
        "<set-?>",
        "Lcom/byd/lite/trip/RecentTripProvider;",
        "provider",
        "getProvider$main",
        "()Lcom/byd/lite/trip/RecentTripProvider;",
        "setProvider",
        "(Lcom/byd/lite/trip/RecentTripProvider;)V",
        "provider$delegate",
        "Landroidx/compose/runtime/MutableState;",
        "",
        "revision",
        "getRevision$main",
        "()I",
        "setRevision",
        "(I)V",
        "revision$delegate",
        "install",
        "",
        "refresh"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/byd/lite/trip/RecentTripSource;

.field private static final provider$delegate:Landroidx/compose/runtime/MutableState;

.field private static final revision$delegate:Landroidx/compose/runtime/MutableState;


# direct methods
.method static constructor <clinit>()V
    .registers 3

    new-instance v0, Lcom/byd/lite/trip/RecentTripSource;

    invoke-direct {v0}, Lcom/byd/lite/trip/RecentTripSource;-><init>()V

    sput-object v0, Lcom/byd/lite/trip/RecentTripSource;->INSTANCE:Lcom/byd/lite/trip/RecentTripSource;

    const/4 v0, 0x0

    const/4 v1, 0x2

    .line 67
    invoke-static {v0, v0, v1, v0}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v2

    sput-object v2, Lcom/byd/lite/trip/RecentTripSource;->provider$delegate:Landroidx/compose/runtime/MutableState;

    const/4 v2, 0x0

    .line 69
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v2, v0, v1, v0}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/trip/RecentTripSource;->revision$delegate:Landroidx/compose/runtime/MutableState;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 66
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final install(Lcom/byd/lite/trip/RecentTripProvider;)V
    .registers 2
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .line 73
    sget-object v0, Lcom/byd/lite/trip/RecentTripSource;->INSTANCE:Lcom/byd/lite/trip/RecentTripSource;

    invoke-direct {v0, p0}, Lcom/byd/lite/trip/RecentTripSource;->setProvider(Lcom/byd/lite/trip/RecentTripProvider;)V

    .line 74
    invoke-virtual {v0}, Lcom/byd/lite/trip/RecentTripSource;->getRevision$main()I

    move-result p0

    add-int/lit8 p0, p0, 0x1

    invoke-direct {v0, p0}, Lcom/byd/lite/trip/RecentTripSource;->setRevision(I)V

    return-void
.end method

.method public static final refresh()V
    .registers 2
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .line 77
    sget-object v0, Lcom/byd/lite/trip/RecentTripSource;->INSTANCE:Lcom/byd/lite/trip/RecentTripSource;

    invoke-virtual {v0}, Lcom/byd/lite/trip/RecentTripSource;->getRevision$main()I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    invoke-direct {v0, v1}, Lcom/byd/lite/trip/RecentTripSource;->setRevision(I)V

    return-void
.end method

.method private final setProvider(Lcom/byd/lite/trip/RecentTripProvider;)V
    .registers 2

    .line 67
    sget-object p0, Lcom/byd/lite/trip/RecentTripSource;->provider$delegate:Landroidx/compose/runtime/MutableState;

    .line 202
    invoke-interface {p0, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private final setRevision(I)V
    .registers 2

    .line 69
    sget-object p0, Lcom/byd/lite/trip/RecentTripSource;->revision$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 205
    invoke-interface {p0, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final getProvider$main()Lcom/byd/lite/trip/RecentTripProvider;
    .registers 1

    .line 67
    sget-object p0, Lcom/byd/lite/trip/RecentTripSource;->provider$delegate:Landroidx/compose/runtime/MutableState;

    check-cast p0, Landroidx/compose/runtime/State;

    .line 201
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/trip/RecentTripProvider;

    return-object p0
.end method

.method public final getRevision$main()I
    .registers 1

    .line 69
    sget-object p0, Lcom/byd/lite/trip/RecentTripSource;->revision$delegate:Landroidx/compose/runtime/MutableState;

    check-cast p0, Landroidx/compose/runtime/State;

    .line 204
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    return p0
.end method
