.class public final Lcom/byd/lite/RcContinuation;
.super Ljava/lang/Object;
.source "RcContinuation.smali"

# interfaces
.implements Lkotlin/coroutines/Continuation;


# instance fields
.field private final latch:Ljava/util/concurrent/CountDownLatch;

.field private volatile result:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    iput-object v0, p0, Lcom/byd/lite/RcContinuation;->latch:Ljava/util/concurrent/CountDownLatch;

    return-void
.end method


# virtual methods
.method public await()Ljava/lang/Object;
    .registers 2

    iget-object v0, p0, Lcom/byd/lite/RcContinuation;->latch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V

    iget-object v0, p0, Lcom/byd/lite/RcContinuation;->result:Ljava/lang/Object;

    return-object v0
.end method

.method public getContext()Lkotlin/coroutines/CoroutineContext;
    .registers 2

    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->INSTANCE:Lkotlin/coroutines/EmptyCoroutineContext;

    check-cast v0, Lkotlin/coroutines/CoroutineContext;

    return-object v0
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .registers 3

    iput-object p1, p0, Lcom/byd/lite/RcContinuation;->result:Ljava/lang/Object;

    iget-object v0, p0, Lcom/byd/lite/RcContinuation;->latch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method
