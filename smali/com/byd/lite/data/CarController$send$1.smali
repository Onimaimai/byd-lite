.class final Lcom/byd/lite/data/CarController$send$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "CarController.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/data/CarController;->send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x230
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.byd.lite.data.CarController"
    f = "CarController.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x1,
        0x1,
        0x1,
        0x1,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3,
        0x3
    }
    l = {
        0x7c,
        0x86,
        0x8c,
        0x8d
    }
    m = "send"
    n = {
        "command",
        "params",
        "src",
        "command",
        "params",
        "src",
        "result",
        "successMessage",
        "expect",
        "$this$send_u24lambda_u240",
        "command",
        "params",
        "src",
        "result",
        "successMessage",
        "expect",
        "matched",
        "attempt",
        "command",
        "params",
        "src",
        "result",
        "successMessage",
        "expect",
        "$this$send_u24lambda_u241",
        "matched",
        "attempt"
    }
    nl = {
        0x7d,
        0x86,
        0x8d,
        0x8d
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "L$6",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "Z$0",
        "I$0",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "L$6",
        "Z$0",
        "I$0"
    }
    v = 0x2
.end annotation


# instance fields
.field I$0:I

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field L$5:Ljava/lang/Object;

.field L$6:Ljava/lang/Object;

.field Z$0:Z

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/byd/lite/data/CarController;


# direct methods
.method constructor <init>(Lcom/byd/lite/data/CarController;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/CarController;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/data/CarController$send$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/data/CarController$send$1;->this$0:Lcom/byd/lite/data/CarController;

    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lcom/byd/lite/data/CarController$send$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/byd/lite/data/CarController$send$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/byd/lite/data/CarController$send$1;->label:I

    iget-object p1, p0, Lcom/byd/lite/data/CarController$send$1;->this$0:Lcom/byd/lite/data/CarController;

    const/4 v0, 0x0

    check-cast p0, Lkotlin/coroutines/Continuation;

    invoke-virtual {p1, v0, v0, p0}, Lcom/byd/lite/data/CarController;->send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
