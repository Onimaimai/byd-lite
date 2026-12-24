.class public final Lcom/byd/lite/RemoteControlService;
.super Landroid/app/Service;
.source "RemoteControlService.smali"


# direct methods
.method public constructor <init>()V
    .registers 1

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    return-void
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .registers 3

    const/4 v0, 0x0

    return-object v0
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .registers 8

    const-string v0, "svc onStartCommand"

    invoke-static {v0}, Lcom/byd/lite/RcLog;->log(Ljava/lang/String;)V

    const-string v0, "com.byd.lite.widget.extra.COMMAND"

    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_null

    new-instance v1, Lcom/byd/lite/RemoteControlService$run;

    invoke-direct {v1, v0}, Lcom/byd/lite/RemoteControlService$run;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Lcom/byd/lite/RemoteControlService$run;->start()V

    :cond_null

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v2, Lcom/byd/lite/RemoteControlService$1;

    invoke-direct {v2, p0}, Lcom/byd/lite/RemoteControlService$1;-><init>(Lcom/byd/lite/RemoteControlService;)V

    const-wide/16 v3, 0x3a98

    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    const/4 v0, 0x2

    return v0
.end method
