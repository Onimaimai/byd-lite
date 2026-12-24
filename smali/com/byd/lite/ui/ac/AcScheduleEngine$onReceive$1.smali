.class final Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AcScheduleEngine.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/ui/ac/AcScheduleEngine;->onReceive(Landroid/content/BroadcastReceiver;Landroid/content/Context;Landroid/content/Intent;)V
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
    c = "com.byd.lite.ui.ac.AcScheduleEngine$onReceive$1"
    f = "AcScheduleEngine.kt"
    i = {}
    l = {
        0x1b3
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field final synthetic $context:Landroid/content/Context;

.field final synthetic $dryRun:Z

.field final synthetic $pending:Landroid/content/BroadcastReceiver$PendingResult;

.field final synthetic $wantId:I

.field label:I


# direct methods
.method constructor <init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/BroadcastReceiver$PendingResult;",
            "ZI",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$context:Landroid/content/Context;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

    iput-boolean p3, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$dryRun:Z

    iput p4, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$wantId:I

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

    new-instance v0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;

    iget-object v1, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$context:Landroid/content/Context;

    iget-object v2, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

    iget-boolean v3, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$dryRun:Z

    iget v4, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$wantId:I

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;-><init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 9

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 434
    iget v1, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_17

    if-ne v1, v2, :cond_f

    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_31

    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_17
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 435
    sget-object v1, Lcom/byd/lite/ui/ac/AcScheduleEngine;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    move p1, v2

    iget-object v2, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$context:Landroid/content/Context;

    iget-object v3, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$pending:Landroid/content/BroadcastReceiver$PendingResult;

    iget-boolean v4, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$dryRun:Z

    iget v5, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->$wantId:I

    move-object v6, p0

    check-cast v6, Lkotlin/coroutines/Continuation;

    iput p1, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;->label:I

    # invokes: Lcom/byd/lite/ui/ac/AcScheduleEngine;->runItem(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    invoke-static/range {v1 .. v6}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->access$runItem(Lcom/byd/lite/ui/ac/AcScheduleEngine;Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v0, :cond_31

    return-object v0

    .line 436
    :cond_31
    :goto_31
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method
