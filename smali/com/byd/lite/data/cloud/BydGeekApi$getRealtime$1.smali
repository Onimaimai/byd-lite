.class final Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "BydGeekApi.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/data/cloud/BydGeekApi;->getRealtime(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;IJILkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        0x1,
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
        0x2,
        0x2
    }
    l = {
        0x181,
        0x187,
        0x18a
    }
    m = "getRealtime"
    n = {
        "vin",
        "session",
        "data",
        "idType",
        "pollMs",
        "attempts",
        "vin",
        "session",
        "data",
        "serial",
        "idType",
        "pollMs",
        "attempts",
        "i",
        "vin",
        "session",
        "data",
        "serial",
        "$this$getRealtime_u24lambda_u242",
        "current",
        "idType",
        "pollMs",
        "attempts",
        "i"
    }
    nl = {
        0x184,
        0x188,
        0x18e
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "I$0",
        "J$0",
        "I$1",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "I$0",
        "J$0",
        "I$1",
        "I$2",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "I$0",
        "J$0",
        "I$1",
        "I$2"
    }
    v = 0x2
.end annotation


# instance fields
.field I$0:I

.field I$1:I

.field I$2:I

.field J$0:J

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field L$5:Ljava/lang/Object;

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
            "Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->label:I

    iget-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    const/4 v6, 0x0

    move-object v7, p0

    check-cast v7, Lkotlin/coroutines/Continuation;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    invoke-virtual/range {v0 .. v7}, Lcom/byd/lite/data/cloud/BydGeekApi;->getRealtime(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;IJILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
