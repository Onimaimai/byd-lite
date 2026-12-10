.class final Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "HomeScreen.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/ui/home/HomeScreenKt;->QuickControlCard(Lcom/byd/lite/data/VehicleState;Lkotlinx/coroutines/CoroutineScope;Lcom/byd/lite/data/VehicleCapabilities;Landroidx/compose/runtime/Composer;I)V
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
    c = "com.byd.lite.ui.home.HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1"
    f = "HomeScreen.kt"
    i = {}
    l = {
        0x133
    }
    m = "invokeSuspend"
    n = {}
    nl = {
        0x134
    }
    s = {}
    v = 0x2
.end annotation


# instance fields
.field final synthetic $command:Lcom/byd/lite/data/ControlCommand;

.field final synthetic $context:Landroid/content/Context;

.field label:I


# direct methods
.method constructor <init>(Lcom/byd/lite/data/ControlCommand;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/ControlCommand;",
            "Landroid/content/Context;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->$command:Lcom/byd/lite/data/ControlCommand;

    iput-object p2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->$context:Landroid/content/Context;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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

    new-instance p1, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;

    iget-object v0, p0, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->$command:Lcom/byd/lite/data/ControlCommand;

    iget-object p0, p0, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->$context:Landroid/content/Context;

    invoke-direct {p1, v0, p0, p2}, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;-><init>(Lcom/byd/lite/data/ControlCommand;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    check-cast p1, Lkotlin/coroutines/Continuation;

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 306
    iget v1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 307
    sget-object v1, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    move p1, v2

    iget-object v2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->$command:Lcom/byd/lite/data/ControlCommand;

    move-object v4, p0

    check-cast v4, Lkotlin/coroutines/Continuation;

    iput p1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->label:I

    const/4 v3, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lcom/byd/lite/data/CarController;->send$default(Lcom/byd/lite/data/CarController;Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    .line 306
    :cond_2
    :goto_0
    check-cast p1, Lcom/byd/lite/data/ControlResult;

    .line 309
    instance-of v0, p1, Lcom/byd/lite/data/ControlResult$Success;

    if-eqz v0, :cond_3

    check-cast p1, Lcom/byd/lite/data/ControlResult$Success;

    invoke-virtual {p1}, Lcom/byd/lite/data/ControlResult$Success;->getMessage()Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    .line 310
    :cond_3
    instance-of v0, p1, Lcom/byd/lite/data/ControlResult$Failure;

    if-eqz v0, :cond_4

    check-cast p1, Lcom/byd/lite/data/ControlResult$Failure;

    invoke-virtual {p1}, Lcom/byd/lite/data/ControlResult$Failure;->getMessage()Ljava/lang/String;

    move-result-object p1

    .line 312
    :goto_1
    iget-object p0, p0, Lcom/byd/lite/ui/home/HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1;->$context:Landroid/content/Context;

    check-cast p1, Ljava/lang/CharSequence;

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 313
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0

    .line 308
    :cond_4
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method
