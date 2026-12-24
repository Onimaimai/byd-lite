.class final Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "AcScheduleEngine.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/ui/ac/AcScheduleEngine;->runItem(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "com.byd.lite.ui.ac.AcScheduleEngine"
    f = "AcScheduleEngine.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0
    }
    l = {
        0x204
    }
    m = "runItem"
    n = {
        "this",
        "context",
        "pending",
        "wl",
        "wantId",
        "completed",
        "t0"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "I$0",
        "I$1",
        "J$0"
    }
.end annotation


# instance fields
.field I$0:I

.field I$1:I

.field J$0:J

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/byd/lite/ui/ac/AcScheduleEngine;


# direct methods
.method constructor <init>(Lcom/byd/lite/ui/ac/AcScheduleEngine;Lkotlin/coroutines/Continuation;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/ui/ac/AcScheduleEngine;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->this$0:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 8

    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->label:I

    iget-object v0, p0, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->this$0:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    const/4 v4, 0x0

    move-object v5, p0

    check-cast v5, Lkotlin/coroutines/Continuation;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    # invokes: Lcom/byd/lite/ui/ac/AcScheduleEngine;->runItem(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    invoke-static/range {v0 .. v5}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->access$runItem(Lcom/byd/lite/ui/ac/AcScheduleEngine;Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
