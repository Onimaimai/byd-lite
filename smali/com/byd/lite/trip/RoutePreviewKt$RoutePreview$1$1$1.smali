.class final Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "RoutePreview.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Ljava/util/List<",
        "+",
        "Lcom/byd/lite/trip/RoutePoint;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lcom/byd/lite/trip/RoutePoint;",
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
    c = "com.byd.lite.trip.RoutePreviewKt$RoutePreview$1$1$1"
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

.field label:I


# direct methods
.method constructor <init>(Lcom/byd/lite/trip/RecentTripProvider;Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/trip/RecentTripProvider;",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iput-object p2, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->$context:Landroid/content/Context;

    iput-object p3, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->$id:Ljava/lang/String;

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

    new-instance p1, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;

    iget-object v0, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iget-object v1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->$context:Landroid/content/Context;

    iget-object p0, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->$id:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p0, p2}, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;-><init>(Lcom/byd/lite/trip/RecentTripProvider;Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    check-cast p1, Lkotlin/coroutines/Continuation;

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
            "Ljava/util/List<",
            "Lcom/byd/lite/trip/RoutePoint;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 7

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 35
    iget v1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_17

    if-ne v1, v2, :cond_f

    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    return-object p1

    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_17
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iget-object v1, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->$context:Landroid/content/Context;

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-object v3, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->$id:Ljava/lang/String;

    move-object v4, p0

    check-cast v4, Lkotlin/coroutines/Continuation;

    iput v2, p0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1$1;->label:I

    invoke-interface {p1, v1, v3, v4}, Lcom/byd/lite/trip/RecentTripProvider;->loadRoute(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v0, :cond_2f

    return-object v0

    :cond_2f
    return-object p0
.end method
