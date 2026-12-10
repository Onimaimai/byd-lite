.class final Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "VehicleWidgetProvider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/widget/BaseVehicleWidgetProvider;->runAsync(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V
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
        0x4,
        0x0
    }
    xi = 0x530
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.byd.lite.widget.BaseVehicleWidgetProvider$runAsync$1"
    f = "VehicleWidgetProvider.kt"
    i = {}
    l = {
        0x2b
    }
    m = "invokeSuspend"
    n = {}
    nl = {
        0x2d
    }
    s = {}
    v = 0x2
.end annotation


# instance fields
.field final synthetic $block:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $context:Landroid/content/Context;

.field final synthetic $pending:Landroid/content/BroadcastReceiver$PendingResult;

.field label:I


# direct methods
.method constructor <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroid/content/BroadcastReceiver$PendingResult;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Landroid/content/BroadcastReceiver$PendingResult;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$context:Landroid/content/Context;

    iput-object p2, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$block:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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

    new-instance p1, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;

    iget-object v0, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$context:Landroid/content/Context;

    iget-object v1, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$block:Lkotlin/jvm/functions/Function1;

    iget-object p0, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

    invoke-direct {p1, v0, v1, p0, p2}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;-><init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroid/content/BroadcastReceiver$PendingResult;Lkotlin/coroutines/Continuation;)V

    check-cast p1, Lkotlin/coroutines/Continuation;

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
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

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 40
    iget v1, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->label:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 42
    :try_start_1
    sget-object p1, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    iget-object v1, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$context:Landroid/content/Context;

    invoke-virtual {p1, v1}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 43
    iget-object p1, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$block:Lkotlin/jvm/functions/Function1;

    iput v3, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->label:I

    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    .line 45
    :cond_2
    :goto_0
    sget-object p1, Lcom/byd/lite/widget/WidgetRenderer;->INSTANCE:Lcom/byd/lite/widget/WidgetRenderer;

    iget-object v0, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$context:Landroid/content/Context;

    invoke-static {p1, v0, v4, v2, v4}, Lcom/byd/lite/widget/WidgetRenderer;->updateAll$default(Lcom/byd/lite/widget/WidgetRenderer;Landroid/content/Context;Lcom/byd/lite/data/VehicleState;ILjava/lang/Object;)V

    .line 46
    iget-object p0, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

    invoke-virtual {p0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 48
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0

    .line 45
    :goto_1
    sget-object v0, Lcom/byd/lite/widget/WidgetRenderer;->INSTANCE:Lcom/byd/lite/widget/WidgetRenderer;

    iget-object v1, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$context:Landroid/content/Context;

    invoke-static {v0, v1, v4, v2, v4}, Lcom/byd/lite/widget/WidgetRenderer;->updateAll$default(Lcom/byd/lite/widget/WidgetRenderer;Landroid/content/Context;Lcom/byd/lite/data/VehicleState;ILjava/lang/Object;)V

    .line 46
    iget-object p0, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

    invoke-virtual {p0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    throw p1
.end method
