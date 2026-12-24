.class final Lcom/byd/lite/RemoteControlService$run;
.super Ljava/lang/Thread;
.source "RemoteControlService.smali"


# instance fields
.field final synthetic $command:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .registers 3

    iput-object p1, p0, Lcom/byd/lite/RemoteControlService$run;->$command:Ljava/lang/String;

    const-string v0, "byd-remote"

    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 10

    :try_start_0
    iget-object v1, p0, Lcom/byd/lite/RemoteControlService$run;->$command:Ljava/lang/String;

    sget-object v2, Lcom/byd/lite/data/ControlCommand;->Companion:Lcom/byd/lite/data/ControlCommand$Companion;

    invoke-virtual {v2, v1}, Lcom/byd/lite/data/ControlCommand$Companion;->fromId(Ljava/lang/String;)Lcom/byd/lite/data/ControlCommand;

    move-result-object v3

    if-nez v3, :cond_ok

    const-string v0, "unknown command"

    invoke-static {v0}, Lcom/byd/lite/RcLog;->log(Ljava/lang/String;)V

    goto :goto_end

    :cond_ok
    new-instance v0, Lcom/byd/lite/RcContinuation;

    invoke-direct {v0}, Lcom/byd/lite/RcContinuation;-><init>()V

    sget-object v2, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    const/4 v4, 0x0

    move-object v5, v0

    const/4 v6, 0x2

    const/4 v7, 0x0

    invoke-static/range {v2 .. v7}, Lcom/byd/lite/data/CarController;->send$default(Lcom/byd/lite/data/CarController;Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v9

    if-ne v8, v9, :cond_done

    invoke-virtual {v0}, Lcom/byd/lite/RcContinuation;->await()Ljava/lang/Object;

    move-result-object v8

    :cond_done
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "send result: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/byd/lite/RcLog;->log(Ljava/lang/String;)V

    :goto_end
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/byd/lite/RcLog;->log(Ljava/lang/String;)V

    return-void
.end method
