.class public final synthetic Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda11;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Landroidx/compose/runtime/State;

.field public final synthetic f$1:Lkotlinx/coroutines/CoroutineScope;

.field public final synthetic f$2:Lcom/byd/lite/data/VehicleCapabilities;

.field public final synthetic f$3:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/State;Lkotlinx/coroutines/CoroutineScope;Lcom/byd/lite/data/VehicleCapabilities;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda11;->f$0:Landroidx/compose/runtime/State;

    iput-object p2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda11;->f$1:Lkotlinx/coroutines/CoroutineScope;

    iput-object p3, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda11;->f$2:Lcom/byd/lite/data/VehicleCapabilities;

    iput-object p4, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda11;->f$3:Lkotlin/jvm/functions/Function0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda11;->f$0:Landroidx/compose/runtime/State;

    iget-object v1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda11;->f$1:Lkotlinx/coroutines/CoroutineScope;

    iget-object v2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda11;->f$2:Lcom/byd/lite/data/VehicleCapabilities;

    iget-object p0, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda11;->f$3:Lkotlin/jvm/functions/Function0;

    check-cast p1, Landroidx/compose/foundation/lazy/LazyListScope;

    invoke-static {v0, v1, v2, p0, p1}, Lcom/byd/lite/ui/home/HomeScreenKt;->$r8$lambda$bGPLpJOrfl7NCJlbQPsxWNlhfss(Landroidx/compose/runtime/State;Lkotlinx/coroutines/CoroutineScope;Lcom/byd/lite/data/VehicleCapabilities;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListScope;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
