.class public final synthetic Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda16;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Lcom/byd/lite/data/VehicleState;

.field public final synthetic f$1:Lkotlinx/coroutines/CoroutineScope;

.field public final synthetic f$2:Lcom/byd/lite/data/VehicleCapabilities;

.field public final synthetic f$3:I


# direct methods
.method public synthetic constructor <init>(Lcom/byd/lite/data/VehicleState;Lkotlinx/coroutines/CoroutineScope;Lcom/byd/lite/data/VehicleCapabilities;I)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda16;->f$0:Lcom/byd/lite/data/VehicleState;

    iput-object p2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda16;->f$1:Lkotlinx/coroutines/CoroutineScope;

    iput-object p3, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda16;->f$2:Lcom/byd/lite/data/VehicleCapabilities;

    iput p4, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda16;->f$3:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda16;->f$0:Lcom/byd/lite/data/VehicleState;

    iget-object v1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda16;->f$1:Lkotlinx/coroutines/CoroutineScope;

    iget-object v2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda16;->f$2:Lcom/byd/lite/data/VehicleCapabilities;

    iget v3, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda16;->f$3:I

    move-object v4, p1

    check-cast v4, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-static/range {v0 .. v5}, Lcom/byd/lite/ui/home/HomeScreenKt;->QuickControlCard$lambda$4(Lcom/byd/lite/data/VehicleState;Lkotlinx/coroutines/CoroutineScope;Lcom/byd/lite/data/VehicleCapabilities;ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
