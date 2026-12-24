.class final Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "RecentTrip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/trip/RecentTripKt;->RecentTripCard(Landroidx/compose/runtime/Composer;I)V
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
    c = "com.byd.lite.trip.RecentTripKt$RecentTripCard$2$1"
    f = "RecentTrip.kt"
    i = {}
    l = {
        0x6c
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field final synthetic $context:Landroid/content/Context;

.field final synthetic $source:Lcom/byd/lite/trip/RecentTripProvider;

.field final synthetic $ui$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/byd/lite/trip/TripUi;",
            ">;"
        }
    .end annotation
.end field

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I


# direct methods
.method constructor <init>(Lcom/byd/lite/trip/RecentTripProvider;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/trip/RecentTripProvider;",
            "Landroid/content/Context;",
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/byd/lite/trip/TripUi;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iput-object p2, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$context:Landroid/content/Context;

    iput-object p3, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$ui$delegate:Landroidx/compose/runtime/MutableState;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 5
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

    new-instance p1, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;

    iget-object v0, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iget-object v1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$context:Landroid/content/Context;

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$ui$delegate:Landroidx/compose/runtime/MutableState;

    invoke-direct {p1, v0, v1, p0, p2}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;-><init>(Lcom/byd/lite/trip/RecentTripProvider;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    check-cast p1, Lkotlin/coroutines/Continuation;

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 9

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 104
    iget v1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1f

    if-ne v1, v2, :cond_17

    iget-object v0, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->L$1:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/runtime/MutableState;

    iget-object v1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->L$0:Ljava/lang/Object;

    check-cast v1, Landroidx/compose/runtime/MutableState;

    :try_start_13
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_16
    .catch Ljava/util/concurrent/CancellationException; {:try_start_13 .. :try_end_16} :catch_86
    .catch Lcom/byd/lite/trip/TripCloud$AuthExpired; {:try_start_13 .. :try_end_16} :catch_70
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_16} :catch_69

    goto :goto_56

    :cond_17
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1f
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 105
    iget-object p1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    if-eqz p1, :cond_88

    .line 106
    iget-object p1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$ui$delegate:Landroidx/compose/runtime/MutableState;

    sget-object v1, Lcom/byd/lite/trip/TripUi$Loading;->INSTANCE:Lcom/byd/lite/trip/TripUi$Loading;

    check-cast v1, Lcom/byd/lite/trip/TripUi;

    # invokes: Lcom/byd/lite/trip/RecentTripKt;->RecentTripCard$lambda$3(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/TripUi;)V
    invoke-static {p1, v1}, Lcom/byd/lite/trip/RecentTripKt;->access$RecentTripCard$lambda$3(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/TripUi;)V

    .line 107
    iget-object p1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$ui$delegate:Landroidx/compose/runtime/MutableState;

    .line 108
    :try_start_31
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object v1

    check-cast v1, Lkotlin/coroutines/CoroutineContext;

    new-instance v3, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1$trip$1;

    iget-object v4, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iget-object v5, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$context:Landroid/content/Context;

    const/4 v6, 0x0

    invoke-direct {v3, v4, v5, v6}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1$trip$1;-><init>(Lcom/byd/lite/trip/RecentTripProvider;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    check-cast v3, Lkotlin/jvm/functions/Function2;

    move-object v4, p0

    check-cast v4, Lkotlin/coroutines/Continuation;

    iput-object p1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->L$0:Ljava/lang/Object;

    iput-object p1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->L$1:Ljava/lang/Object;

    iput v2, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->label:I

    invoke-static {v1, v3, v4}, Lkotlinx/coroutines/BuildersKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1
    :try_end_50
    .catch Ljava/util/concurrent/CancellationException; {:try_start_31 .. :try_end_50} :catch_86
    .catch Lcom/byd/lite/trip/TripCloud$AuthExpired; {:try_start_31 .. :try_end_50} :catch_6f
    .catch Ljava/lang/Exception; {:try_start_31 .. :try_end_50} :catch_68

    if-ne v1, v0, :cond_53

    return-object v0

    :cond_53
    move-object v0, p1

    move-object p1, v1

    move-object v1, v0

    .line 104
    :goto_56
    :try_start_56
    check-cast p1, Lcom/byd/lite/trip/RecentTrip;

    if-nez p1, :cond_5f

    .line 109
    sget-object p1, Lcom/byd/lite/trip/TripUi$Empty;->INSTANCE:Lcom/byd/lite/trip/TripUi$Empty;

    check-cast p1, Lcom/byd/lite/trip/TripUi;

    goto :goto_82

    :cond_5f
    new-instance v2, Lcom/byd/lite/trip/TripUi$Ready;

    invoke-direct {v2, p1}, Lcom/byd/lite/trip/TripUi$Ready;-><init>(Lcom/byd/lite/trip/RecentTrip;)V

    move-object p1, v2

    check-cast p1, Lcom/byd/lite/trip/TripUi;
    :try_end_67
    .catch Ljava/util/concurrent/CancellationException; {:try_start_56 .. :try_end_67} :catch_86
    .catch Lcom/byd/lite/trip/TripCloud$AuthExpired; {:try_start_56 .. :try_end_67} :catch_70
    .catch Ljava/lang/Exception; {:try_start_56 .. :try_end_67} :catch_69

    goto :goto_82

    :catch_68
    move-object v1, p1

    .line 116
    :catch_69
    sget-object p0, Lcom/byd/lite/trip/TripUi$Failed;->INSTANCE:Lcom/byd/lite/trip/TripUi$Failed;

    move-object p1, p0

    check-cast p1, Lcom/byd/lite/trip/TripUi;

    goto :goto_81

    :catch_6f
    move-object v1, p1

    .line 113
    :catch_70
    sget-object p1, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    iget-object v0, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$context:Landroid/content/Context;

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    invoke-virtual {p1, v0, p0}, Lcom/byd/lite/trip/TripCloud;->expired(Landroid/content/Context;Lcom/byd/lite/trip/RecentTripProvider;)V

    .line 114
    sget-object p0, Lcom/byd/lite/trip/TripUi$Unavailable;->INSTANCE:Lcom/byd/lite/trip/TripUi$Unavailable;

    move-object p1, p0

    check-cast p1, Lcom/byd/lite/trip/TripUi;

    :goto_81
    move-object v0, v1

    .line 107
    :goto_82
    # invokes: Lcom/byd/lite/trip/RecentTripKt;->RecentTripCard$lambda$3(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/TripUi;)V
    invoke-static {v0, p1}, Lcom/byd/lite/trip/RecentTripKt;->access$RecentTripCard$lambda$3(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/TripUi;)V

    goto :goto_88

    :catch_86
    move-exception p0

    .line 111
    throw p0

    .line 119
    :cond_88
    :goto_88
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method
