.class final Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "RoutePreview.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview(Lcom/byd/lite/trip/RecentTripProvider;ILjava/lang/String;Landroidx/compose/runtime/Composer;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/CoroutineScope;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlinx/coroutines/CoroutineScope;"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.byd.lite.trip.RoutePreviewKt$RoutePreview$1$1"
    f = "RoutePreview.kt"
    i = {}
    l = {
        0x23
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field final synthetic $context:Landroid/content/Context;

.field final synthetic $id:Ljava/lang/String;

.field final synthetic $source:Lcom/byd/lite/trip/RecentTripProvider;

.field final synthetic $state$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/byd/lite/trip/RouteState;",
            ">;"
        }
    .end annotation
.end field

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/byd/lite/trip/RecentTripProvider;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/byd/lite/trip/RecentTripProvider;",
            "Ljava/lang/String;",
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/byd/lite/trip/RouteState;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$context:Landroid/content/Context;

    iput-object p2, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iput-object p3, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$id:Ljava/lang/String;

    iput-object p4, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    new-instance v0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;

    iget-object v1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$context:Landroid/content/Context;

    iget-object v2, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iget-object v3, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$id:Ljava/lang/String;

    iget-object v4, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;-><init>(Landroid/content/Context;Lcom/byd/lite/trip/RecentTripProvider;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/CoroutineScope;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 10

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 34
    iget v1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1f

    if-ne v1, v2, :cond_17

    iget-object v0, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->L$1:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/runtime/MutableState;

    iget-object v1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->L$0:Ljava/lang/Object;

    check-cast v1, Landroidx/compose/runtime/MutableState;

    :try_start_13
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_16
    .catch Ljava/util/concurrent/CancellationException; {:try_start_13 .. :try_end_16} :catch_75
    .catch Lcom/byd/lite/trip/TripCloud$AuthExpired; {:try_start_13 .. :try_end_16} :catch_5d
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_16} :catch_56

    goto :goto_4b

    :cond_17
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1f
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 35
    iget-object p1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$state$delegate:Landroidx/compose/runtime/MutableState;

    :try_start_24
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object v1

    check-cast v1, Lkotlin/coroutines/CoroutineContext;

    new-instance v3, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;

    iget-object v4, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iget-object v5, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$context:Landroid/content/Context;

    iget-object v6, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$id:Ljava/lang/String;

    const/4 v7, 0x0

    invoke-direct {v3, v4, v5, v6, v7}, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;-><init>(Lcom/byd/lite/trip/RecentTripProvider;Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    check-cast v3, Lkotlin/jvm/functions/Function2;

    move-object v4, p0

    check-cast v4, Lkotlin/coroutines/Continuation;

    iput-object p1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->L$0:Ljava/lang/Object;

    iput-object p1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->L$1:Ljava/lang/Object;

    iput v2, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->label:I

    invoke-static {v1, v3, v4}, Lkotlinx/coroutines/BuildersKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1
    :try_end_45
    .catch Ljava/util/concurrent/CancellationException; {:try_start_24 .. :try_end_45} :catch_75
    .catch Lcom/byd/lite/trip/TripCloud$AuthExpired; {:try_start_24 .. :try_end_45} :catch_5c
    .catch Ljava/lang/Exception; {:try_start_24 .. :try_end_45} :catch_55

    if-ne v1, v0, :cond_48

    return-object v0

    :cond_48
    move-object v0, p1

    move-object p1, v1

    move-object v1, v0

    :goto_4b
    :try_start_4b
    check-cast p1, Ljava/util/List;

    new-instance v2, Lcom/byd/lite/trip/RouteState$Ready;

    invoke-direct {v2, p1}, Lcom/byd/lite/trip/RouteState$Ready;-><init>(Ljava/util/List;)V

    check-cast v2, Lcom/byd/lite/trip/RouteState;
    :try_end_54
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4b .. :try_end_54} :catch_75
    .catch Lcom/byd/lite/trip/TripCloud$AuthExpired; {:try_start_4b .. :try_end_54} :catch_5d
    .catch Ljava/lang/Exception; {:try_start_4b .. :try_end_54} :catch_56

    goto :goto_6f

    :catch_55
    move-object v1, p1

    .line 38
    :catch_56
    sget-object p0, Lcom/byd/lite/trip/RouteState$Failed;->INSTANCE:Lcom/byd/lite/trip/RouteState$Failed;

    move-object v2, p0

    check-cast v2, Lcom/byd/lite/trip/RouteState;

    goto :goto_6e

    :catch_5c
    move-object v1, p1

    .line 37
    :catch_5d
    sget-object p1, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    iget-object v0, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$context:Landroid/content/Context;

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    invoke-virtual {p1, v0, p0}, Lcom/byd/lite/trip/TripCloud;->expired(Landroid/content/Context;Lcom/byd/lite/trip/RecentTripProvider;)V

    sget-object p0, Lcom/byd/lite/trip/RouteState$Failed;->INSTANCE:Lcom/byd/lite/trip/RouteState$Failed;

    move-object v2, p0

    check-cast v2, Lcom/byd/lite/trip/RouteState;

    :goto_6e
    move-object v0, v1

    .line 35
    :goto_6f
    # invokes: Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview$lambda$2(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/RouteState;)V
    invoke-static {v0, v2}, Lcom/byd/lite/trip/RoutePreviewKt;->access$RoutePreview$lambda$2(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/RouteState;)V

    .line 39
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0

    :catch_75
    move-exception p0

    .line 36
    throw p0
.end method
