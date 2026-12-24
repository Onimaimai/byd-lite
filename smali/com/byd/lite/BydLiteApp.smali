.class public final Lcom/byd/lite/BydLiteApp;
.super Landroid/app/Application;
.source "BydLiteApp.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000c\u0008\t\u0012\u0008\u0008\n\u0012\u0004\u0008\u0003\u0010\u0000\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/byd/lite/BydLiteApp;",
        "Landroid/app/Application;",
        "<init>",
        "()V",
        "startedActivities",
        "",
        "onCreate",
        "",
        "app",
        "Landroidx/compose/runtime/internal/StabilityInferred;",
        "parameters"
    }
    k = 0x1
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private startedActivities:I


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 10
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    return-void
.end method

.method public static final synthetic access$getStartedActivities$p(Lcom/byd/lite/BydLiteApp;)I
    .registers 1

    .line 10
    iget p0, p0, Lcom/byd/lite/BydLiteApp;->startedActivities:I

    return p0
.end method

.method public static final synthetic access$setStartedActivities$p(Lcom/byd/lite/BydLiteApp;I)V
    .registers 2

    .line 10
    iput p1, p0, Lcom/byd/lite/BydLiteApp;->startedActivities:I

    return-void
.end method

.method static final onCreate$lambda$0(Landroid/content/Context;Lcom/byd/lite/data/VehicleState;)Lkotlin/Unit;
    .registers 4

    const-string v0, "context"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "<unused var>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    invoke-static {p0, p1}, Lcom/byd/lite/charge/ChargeGuard;->onState(Landroid/content/Context;Lcom/byd/lite/data/VehicleState;)V

    sget-object p1, Lcom/byd/lite/widget/WidgetRenderer;->INSTANCE:Lcom/byd/lite/widget/WidgetRenderer;

    const/4 v0, 0x0

    const/4 v1, 0x2

    invoke-static {p1, p0, v0, v1, v0}, Lcom/byd/lite/widget/WidgetRenderer;->updateAll$default(Lcom/byd/lite/widget/WidgetRenderer;Landroid/content/Context;Lcom/byd/lite/data/VehicleState;ILjava/lang/Object;)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method


# virtual methods
.method public onCreate()V
    .registers 4

    .line 15
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    invoke-static {p0}, Lcom/byd/lite/range/RangeDisplay;->init(Landroid/content/Context;)V

    .line 16
    const-string v0, "BYDLite"

    const-string v1, "app onCreate"

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 18
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    new-instance v1, Lcom/byd/lite/BydLiteApp$$ExternalSyntheticLambda0;

    invoke-direct {v1}, Lcom/byd/lite/BydLiteApp$$ExternalSyntheticLambda0;-><init>()V

    invoke-virtual {v0, v1}, Lcom/byd/lite/data/CarController;->setOnStateChanged(Lkotlin/jvm/functions/Function2;)V

    .line 20
    new-instance v0, Lcom/byd/lite/BydLiteApp$onCreate$2;

    invoke-direct {v0, p0}, Lcom/byd/lite/BydLiteApp$onCreate$2;-><init>(Lcom/byd/lite/BydLiteApp;)V

    check-cast v0, Landroid/app/Application$ActivityLifecycleCallbacks;

    invoke-virtual {p0, v0}, Lcom/byd/lite/BydLiteApp;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 22
    new-instance v0, Lcom/byd/lite/InternalControlReceiver;

    invoke-direct {v0}, Lcom/byd/lite/InternalControlReceiver;-><init>()V

    new-instance v1, Landroid/content/IntentFilter;

    const-string v2, "com.byd.lite.action.INTERNAL_CONTROL"

    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    const/4 v2, 0x4

    invoke-virtual {p0, v0, v1, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    return-void
.end method
