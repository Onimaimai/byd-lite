.class final Lcom/byd/lite/ui/ac/AcDiag$run$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "AcDiag.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/ui/ac/AcDiag;->run(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.byd.lite.ui.ac.AcDiag"
    f = "AcDiag.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0
    }
    l = {
        0x99
    }
    m = "run"
    n = {
        "this",
        "context",
        "pending",
        "wl",
        "completed",
        "t0"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "I$0",
        "J$0"
    }
.end annotation


# instance fields
.field I$0:I

.field J$0:J

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/byd/lite/ui/ac/AcDiag;


# direct methods
.method constructor <init>(Lcom/byd/lite/ui/ac/AcDiag;Lkotlin/coroutines/Continuation;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/ui/ac/AcDiag;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/ui/ac/AcDiag$run$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcDiag$run$1;->this$0:Lcom/byd/lite/ui/ac/AcDiag;

    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcDiag$run$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/byd/lite/ui/ac/AcDiag$run$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/byd/lite/ui/ac/AcDiag$run$1;->label:I

    iget-object p1, p0, Lcom/byd/lite/ui/ac/AcDiag$run$1;->this$0:Lcom/byd/lite/ui/ac/AcDiag;

    const/4 v0, 0x0

    check-cast p0, Lkotlin/coroutines/Continuation;

    const/4 v1, 0x0

    # invokes: Lcom/byd/lite/ui/ac/AcDiag;->run(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    invoke-static {p1, v1, v1, v0, p0}, Lcom/byd/lite/ui/ac/AcDiag;->access$run(Lcom/byd/lite/ui/ac/AcDiag;Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
