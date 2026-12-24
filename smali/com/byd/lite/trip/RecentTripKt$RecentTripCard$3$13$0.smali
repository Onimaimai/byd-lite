.class public final synthetic Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3$13$0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Landroid/content/Context;

.field public final synthetic f$1:Lkotlinx/coroutines/CoroutineScope;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)V
    .registers 3

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3$13$0;->f$0:Landroid/content/Context;

    iput-object p2, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3$13$0;->f$1:Lkotlinx/coroutines/CoroutineScope;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .registers 2

    .line 0
    iget-object v0, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3$13$0;->f$0:Landroid/content/Context;

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3$13$0;->f$1:Lkotlinx/coroutines/CoroutineScope;

    invoke-static {v0, p0}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3$13;->invoke$lambda$1$lambda$0(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
