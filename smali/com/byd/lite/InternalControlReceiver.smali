.class public final Lcom/byd/lite/InternalControlReceiver;
.super Lcom/byd/lite/widget/BaseVehicleWidgetProvider;
.source "InternalControlReceiver.smali"


# direct methods
.method public constructor <init>()V
    .registers 1

    invoke-direct {p0}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .registers 6

    const-string v0, "receiver onReceive"

    invoke-static {v0}, Lcom/byd/lite/RcLog;->log(Ljava/lang/String;)V

    const-string v0, "com.byd.lite.widget.extra.COMMAND"

    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Landroid/content/Intent;

    const-string v2, "com.byd.lite.widget.ACTION_CONTROL"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v2, "com.byd.lite.widget.extra.COMMAND"

    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-super {p0, p1, v1}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V

    return-void
.end method
