.class final Lcom/byd/lite/RemoteControlActivity$1;
.super Ljava/lang/Object;
.source "RemoteControlActivity.smali"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic this$0:Lcom/byd/lite/RemoteControlActivity;


# direct methods
.method constructor <init>(Lcom/byd/lite/RemoteControlActivity;)V
    .registers 2

    iput-object p1, p0, Lcom/byd/lite/RemoteControlActivity$1;->this$0:Lcom/byd/lite/RemoteControlActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    iget-object v0, p0, Lcom/byd/lite/RemoteControlActivity$1;->this$0:Lcom/byd/lite/RemoteControlActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->finishAndRemoveTask()V

    return-void
.end method
