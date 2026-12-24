.class final Lcom/byd/lite/RemoteControlService$1;
.super Ljava/lang/Object;
.source "RemoteControlService.smali"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic this$0:Lcom/byd/lite/RemoteControlService;


# direct methods
.method constructor <init>(Lcom/byd/lite/RemoteControlService;)V
    .registers 2

    iput-object p1, p0, Lcom/byd/lite/RemoteControlService$1;->this$0:Lcom/byd/lite/RemoteControlService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    iget-object v0, p0, Lcom/byd/lite/RemoteControlService$1;->this$0:Lcom/byd/lite/RemoteControlService;

    invoke-virtual {v0}, Lcom/byd/lite/RemoteControlService;->stopSelf()V

    return-void
.end method
