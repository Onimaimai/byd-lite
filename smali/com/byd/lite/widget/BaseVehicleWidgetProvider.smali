.class public abstract Lcom/byd/lite/widget/BaseVehicleWidgetProvider;
.super Landroid/appwidget/AppWidgetProvider;
.source "VehicleWidgetProvider.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u000c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0016J3\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u001c\u0010\u0010\u001a\u0018\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011H\u0002\u00a2\u0006\u0002\u0010\u0014\u00ca\u0001\u000c\u0008\u0016\u0012\u0008\u0008\u0017\u0012\u0004\u0008\u0003\u0010\u0000\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/byd/lite/widget/BaseVehicleWidgetProvider;",
        "Landroid/appwidget/AppWidgetProvider;",
        "<init>",
        "()V",
        "onUpdate",
        "",
        "context",
        "Landroid/content/Context;",
        "appWidgetManager",
        "Landroid/appwidget/AppWidgetManager;",
        "appWidgetIds",
        "",
        "onReceive",
        "intent",
        "Landroid/content/Intent;",
        "runAsync",
        "block",
        "Lkotlin/Function1;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V",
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


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 14
    invoke-direct {p0}, Landroid/appwidget/AppWidgetProvider;-><init>()V

    return-void
.end method

.method private final runAsync(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 39
    invoke-virtual {p0}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object p0

    .line 40
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object v0

    check-cast v0, Lkotlin/coroutines/CoroutineContext;

    invoke-static {v0}, Lkotlinx/coroutines/CoroutineScopeKt;->CoroutineScope(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/CoroutineScope;

    move-result-object v1

    new-instance v0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;

    const/4 v2, 0x0

    invoke-direct {v0, p1, p2, p0, v2}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$runAsync$1;-><init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroid/content/BroadcastReceiver$PendingResult;Lkotlin/coroutines/Continuation;)V

    move-object v4, v0

    check-cast v4, Lkotlin/jvm/functions/Function2;

    const/4 v5, 0x3

    const/4 v6, 0x0

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 4

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "intent"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-super {p0, p1, p2}, Landroid/appwidget/AppWidgetProvider;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V

    invoke-static {p1}, Lcom/byd/lite/widget/BgRefresh;->schedule(Landroid/content/Context;)V

    .line 27
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.byd.lite.widget.BG_REFRESH"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_bg

    invoke-static {p1}, Lcom/byd/lite/trip/TripCloud;->refreshInBackground(Landroid/content/Context;)V

    invoke-static {p1}, Lcom/byd/lite/widget/BgRefresh;->refresh(Landroid/content/Context;)V

    return-void

    :cond_bg

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, 0x740b658c

    const/4 v3, 0x0

    if-eq v1, v2, :cond_2

    const p2, 0x7c06930a    # 2.7950003E36f

    if-eq v1, p2, :cond_0

    goto :goto_0

    :cond_0
    const-string p2, "com.byd.lite.widget.ACTION_REFRESH"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_0

    .line 34
    :cond_1
    invoke-static {p1}, Lcom/byd/lite/trip/TripCloud;->refreshInBackground(Landroid/content/Context;)V

    new-instance p2, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$2;

    invoke-direct {p2, v3}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$2;-><init>(Lkotlin/coroutines/Continuation;)V

    check-cast p2, Lkotlin/jvm/functions/Function1;

    invoke-direct {p0, p1, p2}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider;->runAsync(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V

    return-void

    .line 27
    :cond_2
    const-string v1, "com.byd.lite.widget.ACTION_CONTROL"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    .line 29
    :cond_3
    sget-object v0, Lcom/byd/lite/data/ControlCommand;->Companion:Lcom/byd/lite/data/ControlCommand$Companion;

    .line 30
    const-string v1, "com.byd.lite.widget.extra.COMMAND"

    invoke-virtual {p2, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 29
    invoke-virtual {v0, p2}, Lcom/byd/lite/data/ControlCommand$Companion;->fromId(Ljava/lang/String;)Lcom/byd/lite/data/ControlCommand;

    move-result-object p2

    if-nez p2, :cond_4

    goto :goto_0

    .line 32
    :cond_4
    new-instance v0, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;

    invoke-direct {v0, p2, v3}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider$onReceive$1;-><init>(Lcom/byd/lite/data/ControlCommand;Lkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-direct {p0, p1, v0}, Lcom/byd/lite/widget/BaseVehicleWidgetProvider;->runAsync(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V

    :cond_5
    :goto_0
    return-void
.end method

.method public onEnabled(Landroid/content/Context;)V
    .locals 0

    invoke-static {p1}, Lcom/byd/lite/widget/BgRefresh;->schedule(Landroid/content/Context;)V

    return-void
.end method

.method public onDisabled(Landroid/content/Context;)V
    .locals 0

    invoke-static {p1}, Lcom/byd/lite/widget/BgRefresh;->cancel(Landroid/content/Context;)V

    return-void
.end method

.method public onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 0

    const-string p0, "context"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "appWidgetManager"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "appWidgetIds"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    sget-object p0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {p0, p1}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 22
    sget-object p0, Lcom/byd/lite/widget/WidgetRenderer;->INSTANCE:Lcom/byd/lite/widget/WidgetRenderer;

    const/4 p2, 0x0

    const/4 p3, 0x2

    invoke-static {p0, p1, p2, p3, p2}, Lcom/byd/lite/widget/WidgetRenderer;->updateAll$default(Lcom/byd/lite/widget/WidgetRenderer;Landroid/content/Context;Lcom/byd/lite/data/VehicleState;ILjava/lang/Object;)V

    invoke-static {p1}, Lcom/byd/lite/widget/BgRefresh;->schedule(Landroid/content/Context;)V

    return-void
.end method
