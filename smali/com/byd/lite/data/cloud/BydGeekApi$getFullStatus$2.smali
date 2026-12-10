.class final Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "BydGeekApi.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/data/cloud/BydGeekApi;->getFullStatus(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nBydGeekApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BydGeekApi.kt\ncom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,519:1\n2199#2,2:520\n1#3:522\n*S KotlinDebug\n*F\n+ 1 BydGeekApi.kt\ncom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2\n*L\n429#1:520,2\n*E\n"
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
    c = "com.byd.lite.data.cloud.BydGeekApi$getFullStatus$2"
    f = "BydGeekApi.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x1,
        0x1,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2
    }
    l = {
        0x1ad,
        0x1ad,
        0x1b0
    }
    m = "invokeSuspend"
    n = {
        "$this$coroutineScope",
        "rt",
        "st",
        "gps",
        "out",
        "$this$coroutineScope",
        "rt",
        "st",
        "gps",
        "out",
        "$this$coroutineScope",
        "rt",
        "st",
        "gps",
        "out"
    }
    nl = {
        0x1ad,
        0x208,
        0x1b1
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4"
    }
    v = 0x2
.end annotation


# instance fields
.field final synthetic $idType:I

.field final synthetic $session:Lcom/byd/lite/data/cloud/BydSession;

.field final synthetic $vin:Ljava/lang/String;

.field I$0:I

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field L$5:Ljava/lang/Object;

.field L$6:Ljava/lang/Object;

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
            "Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iput-object p2, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$vin:Ljava/lang/String;

    iput-object p3, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$session:Lcom/byd/lite/data/cloud/BydSession;

    iput p4, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$idType:I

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

    new-instance v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;

    iget-object v1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object v2, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$vin:Ljava/lang/String;

    iget-object v3, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$session:Lcom/byd/lite/data/cloud/BydSession;

    iget v4, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$idType:I

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)V

    iput-object p1, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$0:Ljava/lang/Object;

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$0:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Lkotlinx/coroutines/CoroutineScope;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v1

    .line 424
    iget v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->label:I

    const/4 v8, 0x3

    const/4 v9, 0x2

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eqz v3, :cond_3

    if-eq v3, v10, :cond_2

    if-eq v3, v9, :cond_1

    if-ne v3, v8, :cond_0

    iget-object v1, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$4:Ljava/lang/Object;

    check-cast v1, Lorg/json/JSONObject;

    iget-object v2, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$3:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/Deferred;

    iget-object v2, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$2:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/Deferred;

    iget-object v0, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$1:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/Deferred;

    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_4

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget v10, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->I$0:I

    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$6:Ljava/lang/Object;

    check-cast v3, [Lorg/json/JSONObject;

    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$5:Ljava/lang/Object;

    check-cast v4, [Lorg/json/JSONObject;

    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$4:Ljava/lang/Object;

    check-cast v5, Lorg/json/JSONObject;

    iget-object v6, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$3:Ljava/lang/Object;

    check-cast v6, Lkotlinx/coroutines/Deferred;

    iget-object v7, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$2:Ljava/lang/Object;

    check-cast v7, Lkotlinx/coroutines/Deferred;

    iget-object v9, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$1:Ljava/lang/Object;

    check-cast v9, Lkotlinx/coroutines/Deferred;

    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object v13, v7

    move-object v7, v6

    move-object v6, v4

    move-object v4, v3

    move-object/from16 v3, p1

    goto/16 :goto_1

    :cond_2
    iget v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->I$0:I

    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$6:Ljava/lang/Object;

    check-cast v4, [Lorg/json/JSONObject;

    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$5:Ljava/lang/Object;

    check-cast v5, [Lorg/json/JSONObject;

    iget-object v6, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$4:Ljava/lang/Object;

    check-cast v6, Lorg/json/JSONObject;

    iget-object v7, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$3:Ljava/lang/Object;

    check-cast v7, Lkotlinx/coroutines/Deferred;

    iget-object v12, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$2:Ljava/lang/Object;

    check-cast v12, Lkotlinx/coroutines/Deferred;

    iget-object v13, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$1:Ljava/lang/Object;

    check-cast v13, Lkotlinx/coroutines/Deferred;

    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object v14, v13

    move-object v13, v12

    move-object v12, v6

    move-object v6, v4

    move-object v4, v5

    move-object/from16 v5, p1

    goto/16 :goto_0

    :cond_3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 425
    new-instance v14, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;

    iget-object v15, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$vin:Ljava/lang/String;

    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$session:Lcom/byd/lite/data/cloud/BydSession;

    iget v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$idType:I

    const/16 v19, 0x0

    move-object/from16 v16, v3

    move-object/from16 v17, v4

    move/from16 v18, v5

    invoke-direct/range {v14 .. v19}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$rt$1;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)V

    move-object v5, v14

    check-cast v5, Lkotlin/jvm/functions/Function2;

    const/4 v6, 0x3

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/BuildersKt;->async$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Deferred;

    move-result-object v12

    .line 426
    new-instance v13, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$st$1;

    iget-object v14, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object v15, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$session:Lcom/byd/lite/data/cloud/BydSession;

    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$vin:Ljava/lang/String;

    iget v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$idType:I

    const/16 v18, 0x0

    move-object/from16 v16, v3

    move/from16 v17, v4

    invoke-direct/range {v13 .. v18}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$st$1;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/coroutines/Continuation;)V

    move-object v5, v13

    check-cast v5, Lkotlin/jvm/functions/Function2;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/BuildersKt;->async$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Deferred;

    move-result-object v13

    .line 427
    new-instance v14, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$gps$1;

    iget-object v15, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$vin:Ljava/lang/String;

    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$session:Lcom/byd/lite/data/cloud/BydSession;

    iget v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->$idType:I

    move-object/from16 v16, v3

    move-object/from16 v17, v4

    move/from16 v18, v5

    invoke-direct/range {v14 .. v19}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2$gps$1;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)V

    move-object v5, v14

    check-cast v5, Lkotlin/jvm/functions/Function2;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/BuildersKt;->async$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Deferred;

    move-result-object v3

    .line 428
    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    .line 429
    new-array v4, v9, [Lorg/json/JSONObject;

    move-object v5, v0

    check-cast v5, Lkotlin/coroutines/Continuation;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    iput-object v7, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$0:Ljava/lang/Object;

    invoke-static {v12}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    iput-object v7, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$1:Ljava/lang/Object;

    iput-object v13, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$2:Ljava/lang/Object;

    iput-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$3:Ljava/lang/Object;

    iput-object v6, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$4:Ljava/lang/Object;

    iput-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$5:Ljava/lang/Object;

    iput-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$6:Ljava/lang/Object;

    const/4 v7, 0x0

    iput v7, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->I$0:I

    iput v10, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->label:I

    invoke-interface {v12, v5}, Lkotlinx/coroutines/Deferred;->await(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_4

    goto/16 :goto_3

    :cond_4
    move v14, v7

    move-object v7, v3

    move v3, v14

    move-object v14, v12

    move-object v12, v6

    move-object v6, v4

    .line 424
    :goto_0
    aput-object v5, v6, v3

    move-object v3, v0

    check-cast v3, Lkotlin/coroutines/Continuation;

    .line 429
    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$0:Ljava/lang/Object;

    invoke-static {v14}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$1:Ljava/lang/Object;

    invoke-static {v13}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$2:Ljava/lang/Object;

    iput-object v7, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$3:Ljava/lang/Object;

    iput-object v12, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$4:Ljava/lang/Object;

    iput-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$5:Ljava/lang/Object;

    iput-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$6:Ljava/lang/Object;

    iput v10, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->I$0:I

    iput v9, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->label:I

    invoke-interface {v13, v3}, Lkotlinx/coroutines/Deferred;->await(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_5

    goto :goto_3

    :cond_5
    move-object v6, v4

    move-object v5, v12

    move-object v9, v14

    :goto_1
    aput-object v3, v4, v10

    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 520
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lorg/json/JSONObject;

    .line 430
    invoke-virtual {v4}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v6

    const-string v10, "keys(...)"

    invoke-static {v6, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_6

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v4, v10}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v12

    invoke-virtual {v5, v10, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_2

    .line 432
    :cond_7
    move-object v3, v0

    check-cast v3, Lkotlin/coroutines/Continuation;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$0:Ljava/lang/Object;

    invoke-static {v9}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$1:Ljava/lang/Object;

    invoke-static {v13}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$2:Ljava/lang/Object;

    invoke-static {v7}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$3:Ljava/lang/Object;

    iput-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$4:Ljava/lang/Object;

    iput-object v11, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$5:Ljava/lang/Object;

    iput-object v11, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->L$6:Ljava/lang/Object;

    iput v8, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;->label:I

    invoke-interface {v7, v3}, Lkotlinx/coroutines/Deferred;->await(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_8

    :goto_3
    return-object v1

    :cond_8
    move-object v1, v5

    .line 424
    :goto_4
    check-cast v0, Lorg/json/JSONObject;

    .line 433
    invoke-virtual {v0}, Lorg/json/JSONObject;->length()I

    move-result v2

    if-lez v2, :cond_10

    .line 434
    const-string v2, "latitude"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_9

    goto :goto_5

    :cond_9
    move-object v2, v11

    :goto_5
    if-eqz v2, :cond_a

    const-string v3, "gpsLatitude"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 435
    :cond_a
    const-string v2, "longitude"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_b

    goto :goto_6

    :cond_b
    move-object v2, v11

    :goto_6
    if-eqz v2, :cond_c

    const-string v3, "gpsLongitude"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 436
    :cond_c
    const-string v2, "gpsTimeStamp"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v4, v3

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_d

    goto :goto_7

    :cond_d
    move-object v3, v11

    :goto_7
    if-eqz v3, :cond_e

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 437
    :cond_e
    const-string v2, "onlineStatus"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v2, v0

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_f

    move-object v11, v0

    :cond_f
    if-eqz v11, :cond_10

    const-string v0, "gpsOnlineStatus"

    invoke-virtual {v1, v0, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_10
    return-object v1
.end method
