.class final Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TripCloud.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/trip/TripCloud;->loginDialog(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)V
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
    c = "com.byd.lite.trip.TripCloud$loginDialog$2$1$1"
    f = "TripCloud.kt"
    i = {}
    l = {
        0x72
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field final synthetic $context:Landroid/content/Context;

.field final synthetic $p:Ljava/lang/String;

.field final synthetic $ticket:I

.field final synthetic $u:Ljava/lang/String;

.field label:I


# direct methods
.method constructor <init>(ILandroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;",
            ">;)V"
        }
    .end annotation

    iput p1, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$ticket:I

    iput-object p2, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$context:Landroid/content/Context;

    iput-object p3, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$u:Ljava/lang/String;

    iput-object p4, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$p:Ljava/lang/String;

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

    new-instance v0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;

    iget v1, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$ticket:I

    iget-object v2, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$context:Landroid/content/Context;

    iget-object v3, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$u:Ljava/lang/String;

    iget-object v4, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$p:Ljava/lang/String;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;-><init>(ILandroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 10

    const-string v0, "getApplicationContext(...)"

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v1

    .line 112
    iget v2, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->label:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_1e

    if-ne v2, v4, :cond_16

    :try_start_f
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_12} :catch_b1
    .catchall {:try_start_f .. :try_end_12} :catchall_13

    goto :goto_3e

    :catchall_13
    move-exception p1

    goto/16 :goto_d2

    :cond_16
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1e
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 114
    :try_start_21
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object p1

    check-cast p1, Lkotlin/coroutines/CoroutineContext;

    new-instance v2, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1$session$1;

    iget-object v6, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$u:Ljava/lang/String;

    iget-object v7, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$p:Ljava/lang/String;

    invoke-direct {v2, v6, v7, v3}, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1$session$1;-><init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    check-cast v2, Lkotlin/jvm/functions/Function2;

    move-object v6, p0

    check-cast v6, Lkotlin/coroutines/Continuation;

    iput v4, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->label:I

    invoke-static {p1, v2, v6}, Lkotlinx/coroutines/BuildersKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3e

    return-object v1

    .line 112
    :cond_3e
    :goto_3e
    check-cast p1, Ljava/lang/String;

    .line 115
    iget v1, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$ticket:I

    # getter for: Lcom/byd/lite/trip/TripCloud;->generation:I
    invoke-static {}, Lcom/byd/lite/trip/TripCloud;->access$getGeneration$p()I

    move-result v2

    if-eq v1, v2, :cond_58

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_4a
    .catch Ljava/lang/Exception; {:try_start_21 .. :try_end_4a} :catch_b1
    .catchall {:try_start_21 .. :try_end_4a} :catchall_13

    .line 129
    iget p0, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$ticket:I

    # getter for: Lcom/byd/lite/trip/TripCloud;->generation:I
    invoke-static {}, Lcom/byd/lite/trip/TripCloud;->access$getGeneration$p()I

    move-result v0

    if-ne p0, v0, :cond_57

    sget-object p0, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-static {v5}, Lcom/byd/lite/trip/TripCloud;->access$setBusy$p(Z)V

    :cond_57
    return-object p1

    .line 117
    :cond_58
    :try_start_58
    new-instance v1, Lcom/byd/lite/trip/SessionVault;

    iget-object v2, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$context:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lcom/byd/lite/trip/SessionVault;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, p1}, Lcom/byd/lite/trip/SessionVault;->save(Ljava/lang/String;)V

    .line 118
    sget-object v1, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    # invokes: Lcom/byd/lite/trip/TripCloud;->setSessionMessage(Ljava/lang/String;)V
    invoke-static {v1, v3}, Lcom/byd/lite/trip/TripCloud;->access$setSessionMessage(Lcom/byd/lite/trip/TripCloud;Ljava/lang/String;)V
    :try_end_6e
    .catch Ljava/lang/Exception; {:try_start_58 .. :try_end_6e} :catch_6f
    .catchall {:try_start_58 .. :try_end_6e} :catchall_13

    goto :goto_87

    .line 120
    :catch_6f
    :try_start_6f
    new-instance v1, Lcom/byd/lite/trip/SessionVault;

    iget-object v2, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$context:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lcom/byd/lite/trip/SessionVault;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1}, Lcom/byd/lite/trip/SessionVault;->clear()V

    .line 121
    sget-object v0, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    const-string v1, "\u4f1a\u8bdd\u65e0\u6cd5\u5b89\u5168\u4fdd\u5b58\uff0c\u672c\u6b21\u767b\u5f55\u4ec5\u5728\u5f53\u524d\u8fdb\u7a0b\u6709\u6548"

    # invokes: Lcom/byd/lite/trip/TripCloud;->setSessionMessage(Ljava/lang/String;)V
    invoke-static {v0, v1}, Lcom/byd/lite/trip/TripCloud;->access$setSessionMessage(Lcom/byd/lite/trip/TripCloud;Ljava/lang/String;)V

    .line 123
    :goto_87
    sget-object v0, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-static {p1}, Lcom/byd/lite/trip/TripCloud;->access$setCookie$p(Ljava/lang/String;)V

    .line 124
    new-instance v0, Lcom/byd/lite/trip/TripCloud$CloudProvider;

    invoke-direct {v0, p1}, Lcom/byd/lite/trip/TripCloud$CloudProvider;-><init>(Ljava/lang/String;)V

    check-cast v0, Lcom/byd/lite/trip/RecentTripProvider;

    invoke-static {v0}, Lcom/byd/lite/trip/RecentTripSource;->install(Lcom/byd/lite/trip/RecentTripProvider;)V

    .line 125
    iget-object p1, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$context:Landroid/content/Context;

    const-string v0, "\u884c\u7a0b\u4e91\u7aef\u767b\u5f55\u6210\u529f"

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {p1, v0, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_a3
    .catch Ljava/lang/Exception; {:try_start_6f .. :try_end_a3} :catch_b1
    .catchall {:try_start_6f .. :try_end_a3} :catchall_13

    .line 129
    iget p0, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$ticket:I

    # getter for: Lcom/byd/lite/trip/TripCloud;->generation:I
    invoke-static {}, Lcom/byd/lite/trip/TripCloud;->access$getGeneration$p()I

    move-result p1

    if-ne p0, p1, :cond_cf

    :goto_ab
    sget-object p0, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-static {v5}, Lcom/byd/lite/trip/TripCloud;->access$setBusy$p(Z)V

    goto :goto_cf

    .line 127
    :catch_b1
    :try_start_b1
    iget p1, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$ticket:I

    # getter for: Lcom/byd/lite/trip/TripCloud;->generation:I
    invoke-static {}, Lcom/byd/lite/trip/TripCloud;->access$getGeneration$p()I

    move-result v0

    if-ne p1, v0, :cond_c6

    iget-object p1, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$context:Landroid/content/Context;

    const-string v0, "\u767b\u5f55\u5931\u8d25\uff0c\u8bf7\u68c0\u67e5\u8d26\u53f7\u3001\u5bc6\u7801\u6216\u7f51\u7edc"

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {p1, v0, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_c6
    .catchall {:try_start_b1 .. :try_end_c6} :catchall_13

    .line 129
    :cond_c6
    iget p0, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$ticket:I

    # getter for: Lcom/byd/lite/trip/TripCloud;->generation:I
    invoke-static {}, Lcom/byd/lite/trip/TripCloud;->access$getGeneration$p()I

    move-result p1

    if-ne p0, p1, :cond_cf

    goto :goto_ab

    .line 131
    :cond_cf
    :goto_cf
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0

    .line 129
    :goto_d2
    iget p0, p0, Lcom/byd/lite/trip/TripCloud$loginDialog$2$1$1;->$ticket:I

    # getter for: Lcom/byd/lite/trip/TripCloud;->generation:I
    invoke-static {}, Lcom/byd/lite/trip/TripCloud;->access$getGeneration$p()I

    move-result v0

    if-ne p0, v0, :cond_df

    sget-object p0, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-static {v5}, Lcom/byd/lite/trip/TripCloud;->access$setBusy$p(Z)V

    :cond_df
    throw p1
.end method
