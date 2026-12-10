.class public abstract Lcom/byd/lite/qs/BaseCarTileService;
.super Landroid/service/quicksettings/TileService;
.source "BaseCarTileService.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010\u0008\u001a\u00020\tH\u0016J\u0008\u0010\n\u001a\u00020\tH\u0016J\u0008\u0010\u000b\u001a\u00020\tH\u0016J\u0008\u0010\u000c\u001a\u00020\tH$J\u000e\u0010\r\u001a\u00020\tH\u00a4@\u00a2\u0006\u0002\u0010\u000eJ\u0008\u0010\u000f\u001a\u00020\tH$J \u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0004J\u000e\u0010\u0017\u001a\u00020\tH\u0084@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u0018\u001a\u00020\tH\u0084@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u0019\u001a\u00020\tH\u0084@\u00a2\u0006\u0002\u0010\u000eJ\u0008\u0010\u001a\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000c\u0008\u001c\u0012\u0008\u0008\u001d\u0012\u0004\u0008\u0003\u0010\u0000\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/byd/lite/qs/BaseCarTileService;",
        "Landroid/service/quicksettings/TileService;",
        "<init>",
        "()V",
        "job",
        "Lkotlinx/coroutines/CompletableJob;",
        "scope",
        "Lkotlinx/coroutines/CoroutineScope;",
        "onStartListening",
        "",
        "onTileAdded",
        "onClick",
        "onOptimisticToggle",
        "sendCommand",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "updateTile",
        "apply",
        "id",
        "",
        "active",
        "",
        "label",
        "",
        "toggleLock",
        "toggleAc",
        "findCar",
        "onDestroy",
        "app",
        "Landroidx/compose/runtime/internal/StabilityInferred;",
        "parameters"
    }
    k = 0x1
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final job:Lkotlinx/coroutines/CompletableJob;

.field private final scope:Lkotlinx/coroutines/CoroutineScope;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 20
    invoke-direct {p0}, Landroid/service/quicksettings/TileService;-><init>()V

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 22
    invoke-static {v0, v1, v0}, Lkotlinx/coroutines/SupervisorKt;->SupervisorJob$default(Lkotlinx/coroutines/Job;ILjava/lang/Object;)Lkotlinx/coroutines/CompletableJob;

    move-result-object v0

    iput-object v0, p0, Lcom/byd/lite/qs/BaseCarTileService;->job:Lkotlinx/coroutines/CompletableJob;

    .line 23
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getMain()Lkotlinx/coroutines/MainCoroutineDispatcher;

    move-result-object v1

    invoke-virtual {v1}, Lkotlinx/coroutines/MainCoroutineDispatcher;->getImmediate()Lkotlinx/coroutines/MainCoroutineDispatcher;

    move-result-object v1

    check-cast v1, Lkotlin/coroutines/CoroutineContext;

    invoke-interface {v0, v1}, Lkotlinx/coroutines/CompletableJob;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    move-result-object v0

    invoke-static {v0}, Lkotlinx/coroutines/CoroutineScopeKt;->CoroutineScope(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/CoroutineScope;

    move-result-object v0

    iput-object v0, p0, Lcom/byd/lite/qs/BaseCarTileService;->scope:Lkotlinx/coroutines/CoroutineScope;

    return-void
.end method


# virtual methods
.method protected final apply(IZLjava/lang/String;)V
    .locals 1

    const-string v0, "label"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    invoke-virtual {p0}, Lcom/byd/lite/qs/BaseCarTileService;->getQsTile()Landroid/service/quicksettings/Tile;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    if-eqz p2, :cond_1

    const/4 p2, 0x2

    goto :goto_0

    :cond_1
    const/4 p2, 0x1

    .line 62
    :goto_0
    invoke-virtual {v0, p2}, Landroid/service/quicksettings/Tile;->setState(I)V

    .line 63
    check-cast p3, Ljava/lang/CharSequence;

    invoke-virtual {v0, p3}, Landroid/service/quicksettings/Tile;->setLabel(Ljava/lang/CharSequence;)V

    .line 64
    check-cast p0, Landroid/content/Context;

    invoke-static {p0, p1}, Landroid/graphics/drawable/Icon;->createWithResource(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/service/quicksettings/Tile;->setIcon(Landroid/graphics/drawable/Icon;)V

    .line 65
    invoke-virtual {v0}, Landroid/service/quicksettings/Tile;->updateTile()V

    return-void
.end method

.method protected final findCar(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/byd/lite/qs/BaseCarTileService$findCar$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/byd/lite/qs/BaseCarTileService$findCar$1;

    iget v1, v0, Lcom/byd/lite/qs/BaseCarTileService$findCar$1;->label:I

    const/high16 v2, -0x80000000

    and-int/2addr v1, v2

    if-eqz v1, :cond_0

    iget p0, v0, Lcom/byd/lite/qs/BaseCarTileService$findCar$1;->label:I

    sub-int/2addr p0, v2

    iput p0, v0, Lcom/byd/lite/qs/BaseCarTileService$findCar$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/byd/lite/qs/BaseCarTileService$findCar$1;

    invoke-direct {v0, p0, p1}, Lcom/byd/lite/qs/BaseCarTileService$findCar$1;-><init>(Lcom/byd/lite/qs/BaseCarTileService;Lkotlin/coroutines/Continuation;)V

    :goto_0
    move-object v4, v0

    iget-object p0, v4, Lcom/byd/lite/qs/BaseCarTileService$findCar$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object p1

    .line 78
    iget v0, v4, Lcom/byd/lite/qs/BaseCarTileService$findCar$1;->label:I

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    if-ne v0, v1, :cond_1

    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move p0, v1

    .line 79
    sget-object v1, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    sget-object v2, Lcom/byd/lite/data/ControlCommand;->FIND_CAR:Lcom/byd/lite/data/ControlCommand;

    iput p0, v4, Lcom/byd/lite/qs/BaseCarTileService$findCar$1;->label:I

    const/4 v3, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lcom/byd/lite/data/CarController;->send$default(Lcom/byd/lite/data/CarController;Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p1, :cond_3

    return-object p1

    .line 80
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public onClick()V
    .locals 7

    .line 38
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onClick()V

    .line 39
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 41
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v0}, Lcom/byd/lite/data/CarController;->getBusy()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v0

    invoke-interface {v0}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 43
    :cond_0
    invoke-virtual {p0}, Lcom/byd/lite/qs/BaseCarTileService;->onOptimisticToggle()V

    .line 45
    iget-object v1, p0, Lcom/byd/lite/qs/BaseCarTileService;->scope:Lkotlinx/coroutines/CoroutineScope;

    new-instance v0, Lcom/byd/lite/qs/BaseCarTileService$onClick$1;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, Lcom/byd/lite/qs/BaseCarTileService$onClick$1;-><init>(Lcom/byd/lite/qs/BaseCarTileService;Lkotlin/coroutines/Continuation;)V

    move-object v4, v0

    check-cast v4, Lkotlin/jvm/functions/Function2;

    const/4 v5, 0x3

    const/4 v6, 0x0

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    return-void
.end method

.method public onDestroy()V
    .locals 3

    .line 83
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onDestroy()V

    .line 84
    iget-object v0, p0, Lcom/byd/lite/qs/BaseCarTileService;->scope:Lkotlinx/coroutines/CoroutineScope;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/CoroutineScopeKt;->cancel$default(Lkotlinx/coroutines/CoroutineScope;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 85
    iget-object p0, p0, Lcom/byd/lite/qs/BaseCarTileService;->job:Lkotlinx/coroutines/CompletableJob;

    check-cast p0, Lkotlinx/coroutines/Job;

    invoke-static {p0, v1, v2, v1}, Lkotlinx/coroutines/Job$DefaultImpls;->cancel$default(Lkotlinx/coroutines/Job;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    return-void
.end method

.method protected abstract onOptimisticToggle()V
.end method

.method public onStartListening()V
    .locals 2

    .line 26
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onStartListening()V

    .line 27
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 28
    invoke-virtual {p0}, Lcom/byd/lite/qs/BaseCarTileService;->updateTile()V

    return-void
.end method

.method public onTileAdded()V
    .locals 2

    .line 32
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onTileAdded()V

    .line 33
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 34
    invoke-virtual {p0}, Lcom/byd/lite/qs/BaseCarTileService;->updateTile()V

    return-void
.end method

.method protected abstract sendCommand(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method protected final toggleAc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;

    iget v1, v0, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;->label:I

    const/high16 v2, -0x80000000

    and-int/2addr v1, v2

    if-eqz v1, :cond_0

    iget p0, v0, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;->label:I

    sub-int/2addr p0, v2

    iput p0, v0, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;

    invoke-direct {v0, p0, p1}, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;-><init>(Lcom/byd/lite/qs/BaseCarTileService;Lkotlin/coroutines/Continuation;)V

    :goto_0
    move-object v4, v0

    iget-object p0, v4, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object p1

    .line 73
    iget v0, v4, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;->label:I

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    if-ne v0, v1, :cond_1

    iget-boolean p1, v4, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;->Z$0:Z

    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 74
    sget-object p0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {p0}, Lcom/byd/lite/data/CarController;->currentState()Lcom/byd/lite/data/VehicleState;

    move-result-object p0

    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getAcOn()Z

    move-result p0

    move v0, v1

    .line 75
    sget-object v1, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    if-eqz p0, :cond_3

    sget-object v2, Lcom/byd/lite/data/ControlCommand;->AC_OFF:Lcom/byd/lite/data/ControlCommand;

    goto :goto_1

    :cond_3
    sget-object v2, Lcom/byd/lite/data/ControlCommand;->AC_ON:Lcom/byd/lite/data/ControlCommand;

    :goto_1
    iput-boolean p0, v4, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;->Z$0:Z

    iput v0, v4, Lcom/byd/lite/qs/BaseCarTileService$toggleAc$1;->label:I

    const/4 v3, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lcom/byd/lite/data/CarController;->send$default(Lcom/byd/lite/data/CarController;Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p1, :cond_4

    return-object p1

    .line 76
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method protected final toggleLock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;

    iget v1, v0, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;->label:I

    const/high16 v2, -0x80000000

    and-int/2addr v1, v2

    if-eqz v1, :cond_0

    iget p0, v0, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;->label:I

    sub-int/2addr p0, v2

    iput p0, v0, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;

    invoke-direct {v0, p0, p1}, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;-><init>(Lcom/byd/lite/qs/BaseCarTileService;Lkotlin/coroutines/Continuation;)V

    :goto_0
    move-object v4, v0

    iget-object p0, v4, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object p1

    .line 68
    iget v0, v4, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;->label:I

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    if-ne v0, v1, :cond_1

    iget-boolean p1, v4, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;->Z$0:Z

    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 69
    sget-object p0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {p0}, Lcom/byd/lite/data/CarController;->currentState()Lcom/byd/lite/data/VehicleState;

    move-result-object p0

    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getLocked()Z

    move-result p0

    move v0, v1

    .line 70
    sget-object v1, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    if-eqz p0, :cond_3

    sget-object v2, Lcom/byd/lite/data/ControlCommand;->UNLOCK:Lcom/byd/lite/data/ControlCommand;

    goto :goto_1

    :cond_3
    sget-object v2, Lcom/byd/lite/data/ControlCommand;->LOCK:Lcom/byd/lite/data/ControlCommand;

    :goto_1
    iput-boolean p0, v4, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;->Z$0:Z

    iput v0, v4, Lcom/byd/lite/qs/BaseCarTileService$toggleLock$1;->label:I

    const/4 v3, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lcom/byd/lite/data/CarController;->send$default(Lcom/byd/lite/data/CarController;Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p1, :cond_4

    return-object p1

    .line 71
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method protected abstract updateTile()V
.end method
