.class public final Lcom/byd/lite/RemoteControlActivity;
.super Landroid/app/Activity;
.source "RemoteControlActivity.smali"


# direct methods
.method public constructor <init>()V
    .registers 1

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .registers 5

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "com.byd.lite.widget.extra.COMMAND"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_end

    new-instance v1, Lcom/byd/lite/RemoteControlActivity$run;

    invoke-direct {v1, p0, v0}, Lcom/byd/lite/RemoteControlActivity$run;-><init>(Lcom/byd/lite/RemoteControlActivity;Ljava/lang/String;)V

    invoke-virtual {v1}, Lcom/byd/lite/RemoteControlActivity$run;->start()V

    :cond_end
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lcom/byd/lite/RemoteControlActivity$1;

    invoke-direct {v1, p0}, Lcom/byd/lite/RemoteControlActivity$1;-><init>(Lcom/byd/lite/RemoteControlActivity;)V

    const-wide/16 v2, 0x61a8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
