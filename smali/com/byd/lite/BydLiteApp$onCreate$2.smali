.class public final Lcom/byd/lite/BydLiteApp$onCreate$2;
.super Ljava/lang/Object;
.source "BydLiteApp.kt"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/BydLiteApp;->onCreate()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u000f"
    }
    d2 = {
        "com/byd/lite/BydLiteApp$onCreate$2",
        "Landroid/app/Application$ActivityLifecycleCallbacks;",
        "onActivityStarted",
        "",
        "activity",
        "Landroid/app/Activity;",
        "onActivityStopped",
        "onActivityCreated",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "onActivityResumed",
        "onActivityPaused",
        "onActivitySaveInstanceState",
        "outState",
        "onActivityDestroyed",
        "app"
    }
    k = 0x1
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/byd/lite/BydLiteApp;


# direct methods
.method constructor <init>(Lcom/byd/lite/BydLiteApp;)V
    .registers 2

    iput-object p1, p0, Lcom/byd/lite/BydLiteApp$onCreate$2;->this$0:Lcom/byd/lite/BydLiteApp;

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .registers 3

    const-string p0, "activity"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onActivityDestroyed(Landroid/app/Activity;)V
    .registers 2

    const-string p0, "activity"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .registers 2

    const-string p0, "activity"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onActivityResumed(Landroid/app/Activity;)V
    .registers 2

    const-string p0, "activity"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .registers 3

    const-string p0, "activity"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "outState"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onActivityStarted(Landroid/app/Activity;)V
    .registers 4

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    iget-object p1, p0, Lcom/byd/lite/BydLiteApp$onCreate$2;->this$0:Lcom/byd/lite/BydLiteApp;

    # getter for: Lcom/byd/lite/BydLiteApp;->startedActivities:I
    invoke-static {p1}, Lcom/byd/lite/BydLiteApp;->access$getStartedActivities$p(Lcom/byd/lite/BydLiteApp;)I

    move-result p1

    iget-object v0, p0, Lcom/byd/lite/BydLiteApp$onCreate$2;->this$0:Lcom/byd/lite/BydLiteApp;

    const/4 v1, 0x1

    add-int/2addr p1, v1

    invoke-static {v0, p1}, Lcom/byd/lite/BydLiteApp;->access$setStartedActivities$p(Lcom/byd/lite/BydLiteApp;I)V

    .line 23
    iget-object p0, p0, Lcom/byd/lite/BydLiteApp$onCreate$2;->this$0:Lcom/byd/lite/BydLiteApp;

    # getter for: Lcom/byd/lite/BydLiteApp;->startedActivities:I
    invoke-static {p0}, Lcom/byd/lite/BydLiteApp;->access$getStartedActivities$p(Lcom/byd/lite/BydLiteApp;)I

    move-result p0

    if-ne p0, v1, :cond_1f

    sget-object p0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {p0, v1}, Lcom/byd/lite/data/CarController;->setForeground(Z)V

    :cond_1f
    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .registers 4

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    iget-object p1, p0, Lcom/byd/lite/BydLiteApp$onCreate$2;->this$0:Lcom/byd/lite/BydLiteApp;

    # getter for: Lcom/byd/lite/BydLiteApp;->startedActivities:I
    invoke-static {p1}, Lcom/byd/lite/BydLiteApp;->access$getStartedActivities$p(Lcom/byd/lite/BydLiteApp;)I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v0

    invoke-static {p1, v0}, Lcom/byd/lite/BydLiteApp;->access$setStartedActivities$p(Lcom/byd/lite/BydLiteApp;I)V

    .line 28
    iget-object p0, p0, Lcom/byd/lite/BydLiteApp$onCreate$2;->this$0:Lcom/byd/lite/BydLiteApp;

    # getter for: Lcom/byd/lite/BydLiteApp;->startedActivities:I
    invoke-static {p0}, Lcom/byd/lite/BydLiteApp;->access$getStartedActivities$p(Lcom/byd/lite/BydLiteApp;)I

    move-result p0

    if-nez p0, :cond_22

    sget-object p0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {p0, v1}, Lcom/byd/lite/data/CarController;->setForeground(Z)V

    :cond_22
    return-void
.end method
