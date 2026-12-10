.class final Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "BydGeekApi.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/data/cloud/BydGeekApi;->postInner(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "com.byd.lite.data.cloud.BydGeekApi"
    f = "BydGeekApi.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0
    }
    l = {
        0x173
    }
    m = "postInner"
    n = {
        "path",
        "session",
        "vin",
        "extra",
        "encKey",
        "signKey",
        "ts",
        "inner",
        "encryData",
        "s",
        "sign",
        "body",
        "idType"
    }
    nl = {
        0x174
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "L$6",
        "L$7",
        "L$8",
        "L$9",
        "L$10",
        "L$11",
        "I$0"
    }
    v = 0x2
.end annotation


# instance fields
.field I$0:I

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$10:Ljava/lang/Object;

.field L$11:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field L$5:Ljava/lang/Object;

.field L$6:Ljava/lang/Object;

.field L$7:Ljava/lang/Object;

.field L$8:Ljava/lang/Object;

.field L$9:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/byd/lite/data/cloud/BydGeekApi;


# direct methods
.method constructor <init>(Lcom/byd/lite/data/cloud/BydGeekApi;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/cloud/BydGeekApi;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->label:I

    iget-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    const/4 v5, 0x0

    move-object v6, p0

    check-cast v6, Lkotlin/coroutines/Continuation;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v0 .. v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$postInner(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
