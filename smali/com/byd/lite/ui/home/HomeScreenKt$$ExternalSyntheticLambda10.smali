.class public final synthetic Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda10;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic f$0:F

.field public final synthetic f$1:F

.field public final synthetic f$2:Lcom/byd/lite/data/VehicleState;


# direct methods
.method public synthetic constructor <init>(FFLcom/byd/lite/data/VehicleState;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda10;->f$0:F

    iput p2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda10;->f$1:F

    iput-object p3, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda10;->f$2:Lcom/byd/lite/data/VehicleState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 0
    iget v0, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda10;->f$0:F

    iget v1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda10;->f$1:F

    iget-object v2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda10;->f$2:Lcom/byd/lite/data/VehicleState;

    move-object v3, p1

    check-cast v3, Landroidx/compose/foundation/layout/ColumnScope;

    move-object v4, p2

    check-cast v4, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-static/range {v0 .. v5}, Lcom/byd/lite/ui/home/HomeScreenKt;->VehicleHeader$lambda$0(FFLcom/byd/lite/data/VehicleState;Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
