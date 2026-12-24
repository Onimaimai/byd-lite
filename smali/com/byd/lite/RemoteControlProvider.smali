.class public final Lcom/byd/lite/RemoteControlProvider;
.super Landroid/content/ContentProvider;
.source "RemoteControlProvider.smali"


# direct methods
.method public constructor <init>()V
    .registers 1

    invoke-direct {p0}, Landroid/content/ContentProvider;-><init>()V

    return-void
.end method


# virtual methods
.method public call(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
    .registers 14

    :try_start_0
    invoke-virtual {p0}, Lcom/byd/lite/RemoteControlProvider;->getContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_ctx

    const/4 v1, 0x0

    return-object v1

    :cond_ctx
    sget-object v2, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v2, v0}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    sget-object v3, Lcom/byd/lite/data/ControlCommand;->Companion:Lcom/byd/lite/data/ControlCommand$Companion;

    invoke-virtual {v3, p2}, Lcom/byd/lite/data/ControlCommand$Companion;->fromId(Ljava/lang/String;)Lcom/byd/lite/data/ControlCommand;

    move-result-object v4

    if-nez v4, :cond_cmd

    const-string v1, "unknown command"

    goto :result

    :cond_cmd
    new-instance v5, Lcom/byd/lite/RcContinuation;

    invoke-direct {v5}, Lcom/byd/lite/RcContinuation;-><init>()V

    sget-object v6, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    const/4 v7, 0x0

    invoke-virtual {v6, v4, v7, v5}, Lcom/byd/lite/data/CarController;->send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v8

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v9

    if-ne v8, v9, :cond_res

    invoke-virtual {v5}, Lcom/byd/lite/RcContinuation;->await()Ljava/lang/Object;

    move-result-object v8

    :cond_res
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    :result
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v2, "result"

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "result"

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method

.method public delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .registers 5

    const/4 v0, 0x0

    return v0
.end method

.method public getType(Landroid/net/Uri;)Ljava/lang/String;
    .registers 2

    const/4 v0, 0x0

    return-object v0
.end method

.method public insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;
    .registers 3

    const/4 v0, 0x0

    return-object v0
.end method

.method public onCreate()Z
    .registers 2

    const/4 v0, 0x1

    return v0
.end method

.method public query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
    .registers 6

    const/4 v0, 0x0

    return-object v0
.end method

.method public update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .registers 6

    const/4 v0, 0x0

    return v0
.end method
