.class final Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "VehicleWidgetProvider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/widget/BaseVehicleWidgetProvider;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function1<",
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
        "\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        ""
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
    c = "com.byd.lite.widget.BaseVehicleWidgetProvider$onReceive$1"
    f = "VehicleWidgetProvider.kt"
    i = {}
    l = {
        0x20
    }
    m = "invokeSuspend"
    n = {}
    nl = {
        -0x1
    }
    s = {}
    v = 0x2
.end annotation


# instance fields
.field final synthetic $command:Lcom/byd/lite/data/ControlCommand;

.field label:I


# direct methods
.method constructor <init>(Lcom/byd/lite/data/ControlCommand;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/ControlCommand;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;->$command:Lcom/byd/lite/data/ControlCommand;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    new-instance v0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;

    iget-object p0, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;->$command:Lcom/byd/lite/data/ControlCommand;

    invoke-direct {v0, p0, p1}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;-><init>(Lcom/byd/lite/data/ControlCommand;Lkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;->invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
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

    invoke-virtual {p0, p1}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 32
    iget v1, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;->label:I

    if-eqz v1, :cond_first

    const/4 v2, 0x1

    if-ne v1, v2, :cond_after_send

    const/4 v2, 0x2

    if-ne v1, v2, :cond_after_refresh

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_after_send
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    sget-object v1, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    move-object v4, p0

    check-cast v4, Lkotlin/coroutines/Continuation;

    const/4 v7, 0x2

    iput v7, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;->label:I

    invoke-virtual {v1, v4}, Lcom/byd/lite/data/CarController;->refresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_after_refresh

    return-object v0

    :cond_after_refresh
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0

    :cond_first
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    sget-object v1, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    iget-object v2, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;->$command:Lcom/byd/lite/data/ControlCommand;

    const/4 v3, 0x0

    move-object v4, p0

    check-cast v4, Lkotlin/coroutines/Continuation;

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v7, 0x1

    iput v7, p0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;->label:I

    invoke-static/range {v1 .. v6}, Lcom/byd/lite/data/CarController;->send$default(Lcom/byd/lite/data/CarController;Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_after_send

    return-object v0
.end method
