.class final Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "BydGeekApi.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Lorg/json/JSONObject;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBydGeekApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BydGeekApi.kt\ncom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,519:1\n1#2:520\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "Lorg/json/JSONObject;",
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
    c = "com.byd.lite.data.cloud.BydGeekApi$getFullStatus$2$rt$1"
    f = "BydGeekApi.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x1a9
    }
    m = "invokeSuspend"
    n = {
        "$this$async",
        "$this$invokeSuspend_u24lambda_u240"
    }
    nl = {
        0x1a9
    }
    s = {
        "L$0",
        "L$1"
    }
    v = 0x2
.end annotation


# instance fields
.field final synthetic $idType:I

.field final synthetic $session:Lcom/byd/lite/data/cloud/BydSession;

.field final synthetic $vin:Ljava/lang/String;

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/byd/lite/data/cloud/BydGeekApi;


# direct methods
.method constructor <init>(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/cloud/BydGeekApi;",
            "Ljava/lang/String;",
            "Lcom/byd/lite/data/cloud/BydSession;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iput-object p2, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->$vin:Ljava/lang/String;

    iput-object p3, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->$session:Lcom/byd/lite/data/cloud/BydSession;

    iput p4, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->$idType:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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

    new-instance v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;

    iget-object v1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object v2, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->$vin:Ljava/lang/String;

    iget-object v3, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->$session:Lcom/byd/lite/data/cloud/BydSession;

    iget v4, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->$idType:I

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)V

    iput-object p1, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/CoroutineScope;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v1

    .line 425
    iget v2, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v3, :cond_0

    iget-object p0, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->L$1:Ljava/lang/Object;

    check-cast p0, Lkotlinx/coroutines/CoroutineScope;

    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    iget-object v2, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    move p1, v3

    iget-object v3, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->$vin:Ljava/lang/String;

    iget-object v4, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->$session:Lcom/byd/lite/data/cloud/BydSession;

    iget v5, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->$idType:I

    :try_start_1
    sget-object v6, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->L$0:Ljava/lang/Object;

    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->L$1:Ljava/lang/Object;

    iput p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;->label:I

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/16 v10, 0x18

    const/4 v11, 0x0

    move-object v9, p0

    invoke-static/range {v2 .. v11}, Lcom/byd/lite/data/cloud/BydGeekApi;->getRealtime$default(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;IJILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_2

    return-object v1

    :cond_2
    :goto_0
    check-cast p1, Lorg/json/JSONObject;

    invoke-static {p1}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object p0, v0

    sget-object p1, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    :goto_1
    new-instance p1, Lorg/json/JSONObject;

    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    invoke-static {p0}, Lkotlin/Result;->isFailure-impl(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    move-object p0, p1

    :cond_3
    return-object p0
.end method
