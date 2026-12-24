.class final Lcom/byd/lite/RemoteControlActivity$run;
.super Ljava/lang/Thread;
.source "RemoteControlActivity.smali"


# instance fields
.field final synthetic $activity:Lcom/byd/lite/RemoteControlActivity;

.field final synthetic $command:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/byd/lite/RemoteControlActivity;Ljava/lang/String;)V
    .registers 4

    iput-object p1, p0, Lcom/byd/lite/RemoteControlActivity$run;->$activity:Lcom/byd/lite/RemoteControlActivity;

    iput-object p2, p0, Lcom/byd/lite/RemoteControlActivity$run;->$command:Ljava/lang/String;

    const-string v0, "byd-remote"

    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 12

    :try_start_0
    iget-object v0, p0, Lcom/byd/lite/RemoteControlActivity$run;->$activity:Lcom/byd/lite/RemoteControlActivity;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-nez v1, :cond_ctx

    iget-object v0, p0, Lcom/byd/lite/RemoteControlActivity$run;->$activity:Lcom/byd/lite/RemoteControlActivity;

    move-object v1, v0

    :cond_ctx
    sget-object v2, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v2, v1}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    const/4 v3, 0x0

    :loop
    const/16 v4, 0x1e

    if-ge v3, v4, :done

    sget-object v4, Lcom/byd/lite/data/ControlCommand;->Companion:Lcom/byd/lite/data/ControlCommand$Companion;

    iget-object v5, p0, Lcom/byd/lite/RemoteControlActivity$run;->$command:Ljava/lang/String;

    invoke-virtual {v4, v5}, Lcom/byd/lite/data/ControlCommand$Companion;->fromId(Ljava/lang/String;)Lcom/byd/lite/data/ControlCommand;

    move-result-object v6

    if-nez v6, :done

    new-instance v7, Lcom/byd/lite/RcContinuation;

    invoke-direct {v7}, Lcom/byd/lite/RcContinuation;-><init>()V

    sget-object v2, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    const/4 v9, 0x0

    invoke-virtual {v2, v6, v9, v7}, Lcom/byd/lite/data/CarController;->send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v8

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v9

    if-ne v8, v9, :cond_result

    invoke-virtual {v7}, Lcom/byd/lite/RcContinuation;->await()Ljava/lang/Object;

    move-result-object v8

    :cond_result
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lcom/byd/lite/RcLog;->log(Ljava/lang/String;)V

    const-string v9, "\u63a7\u5236\u5668\u672a\u521d\u59cb\u5316"

    invoke-virtual {v10, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v9

    if-eqz v9, :done

    add-int/lit8 v3, v3, 0x1

    const-wide/16 v9, 0x12c

    invoke-static {v9, v10}, Ljava/lang/Thread;->sleep(J)V

    goto :loop

    :done
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v0, p0, Lcom/byd/lite/RemoteControlActivity$run;->$activity:Lcom/byd/lite/RemoteControlActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->finishAndRemoveTask()V

    return-void

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/byd/lite/RcLog;->log(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/byd/lite/RemoteControlActivity$run;->$activity:Lcom/byd/lite/RemoteControlActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->finishAndRemoveTask()V

    return-void
.end method
