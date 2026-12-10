.class final Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AcScheduleReceiver.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/ui/ac/AcScheduleReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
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
    c = "com.byd.lite.ui.ac.AcScheduleReceiver$onReceive$1"
    f = "AcScheduleReceiver.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x1e
    }
    m = "invokeSuspend"
    n = {
        "s",
        "params"
    }
    nl = {
        0x20
    }
    s = {
        "L$0",
        "L$1"
    }
    v = 0x2
.end annotation


# instance fields
.field final synthetic $context:Landroid/content/Context;

.field final synthetic $pending:Landroid/content/BroadcastReceiver$PendingResult;

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I


# direct methods
.method constructor <init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/BroadcastReceiver$PendingResult;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$context:Landroid/content/Context;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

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

    new-instance p1, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;

    iget-object v0, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$context:Landroid/content/Context;

    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

    invoke-direct {p1, v0, p0, p2}, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;-><init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;Lkotlin/coroutines/Continuation;)V

    check-cast p1, Lkotlin/coroutines/Continuation;

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 17
    iget v1, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->L$1:Ljava/lang/Object;

    check-cast v0, Lorg/json/JSONObject;

    iget-object v0, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/ui/ac/AcSchedule;

    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v2, v0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 19
    :try_start_1
    sget-object p1, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    iget-object v1, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$context:Landroid/content/Context;

    invoke-virtual {p1, v1}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 20
    sget-object p1, Lcom/byd/lite/ui/ac/AcScheduleStore;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleStore;

    iget-object v1, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$context:Landroid/content/Context;

    invoke-virtual {p1, v1}, Lcom/byd/lite/ui/ac/AcScheduleStore;->load(Landroid/content/Context;)Lcom/byd/lite/ui/ac/AcSchedule;

    move-result-object p1

    .line 21
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 22
    const-string v3, "mainSettingTemp"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcSchedule;->getTempC()I

    move-result v4

    add-int/lit8 v4, v4, -0x10

    const/16 v5, 0x11

    invoke-static {v4, v2, v5}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v4

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 23
    const-string v3, "cycleMode"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcSchedule;->getCycleMode()I

    move-result v4

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 24
    const-string v3, "remoteMode"

    const/4 v4, 0x4

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 25
    const-string v3, "copilotSettingTemp"

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 26
    const-string v3, "timeSpan"

    sget-object v4, Lcom/byd/lite/ui/ac/AcScheduleStore;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleStore;

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcSchedule;->getDurationMin()I

    move-result v5

    invoke-virtual {v4, v5}, Lcom/byd/lite/ui/ac/AcScheduleStore;->durationToSpan(I)I

    move-result v4

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 28
    const-string/jumbo v3, "ventilateStatus"

    const/4 v4, 0x2

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 30
    sget-object v3, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    sget-object v4, Lcom/byd/lite/data/ControlCommand;->AC_ON:Lcom/byd/lite/data/ControlCommand;

    move-object v5, p0

    check-cast v5, Lkotlin/coroutines/Continuation;

    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->L$0:Ljava/lang/Object;

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->L$1:Ljava/lang/Object;

    iput v2, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->label:I

    invoke-virtual {v3, v4, v1, v5}, Lcom/byd/lite/data/CarController;->send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v2, p1

    .line 32
    :goto_0
    invoke-virtual {v2}, Lcom/byd/lite/ui/ac/AcSchedule;->getRepeat()Lcom/byd/lite/ui/ac/AcRepeat;

    move-result-object p1

    sget-object v0, Lcom/byd/lite/ui/ac/AcRepeat;->ONCE:Lcom/byd/lite/ui/ac/AcRepeat;

    if-ne p1, v0, :cond_3

    .line 33
    sget-object p1, Lcom/byd/lite/ui/ac/AcScheduleStore;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleStore;

    iget-object v0, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$context:Landroid/content/Context;

    const/16 v11, 0xfe

    const/4 v12, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v2 .. v12}, Lcom/byd/lite/ui/ac/AcSchedule;->copy$default(Lcom/byd/lite/ui/ac/AcSchedule;ZLcom/byd/lite/ui/ac/AcRepeat;Ljava/util/Set;IIIIIILjava/lang/Object;)Lcom/byd/lite/ui/ac/AcSchedule;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lcom/byd/lite/ui/ac/AcScheduleStore;->save(Landroid/content/Context;Lcom/byd/lite/ui/ac/AcSchedule;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :cond_3
    sget-object p1, Lcom/byd/lite/ui/ac/AcScheduler;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduler;

    iget-object v0, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$context:Landroid/content/Context;

    invoke-virtual {p1, v0}, Lcom/byd/lite/ui/ac/AcScheduler;->apply(Landroid/content/Context;)V

    .line 37
    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

    invoke-virtual {p0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 39
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0

    :catchall_0
    move-exception v0

    move-object p1, v0

    .line 36
    sget-object v0, Lcom/byd/lite/ui/ac/AcScheduler;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduler;

    iget-object v1, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/byd/lite/ui/ac/AcScheduler;->apply(Landroid/content/Context;)V

    .line 37
    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcScheduleReceiver$onReceive$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

    invoke-virtual {p0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    throw p1
.end method
