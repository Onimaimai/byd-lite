.class public final synthetic Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda8;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic f$0:Lcom/byd/lite/data/VehicleState;

.field public final synthetic f$1:Landroidx/compose/runtime/MutableState;

.field public final synthetic f$2:Landroid/content/Context;

.field public final synthetic f$3:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Lcom/byd/lite/data/VehicleState;Landroidx/compose/runtime/MutableState;Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda8;->f$0:Lcom/byd/lite/data/VehicleState;

    iput-object p2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda8;->f$1:Landroidx/compose/runtime/MutableState;

    iput-object p3, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda8;->f$2:Landroid/content/Context;

    iput-object p4, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda8;->f$3:Lkotlin/jvm/functions/Function0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda8;->f$0:Lcom/byd/lite/data/VehicleState;

    iget-object v1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda8;->f$1:Landroidx/compose/runtime/MutableState;

    iget-object v2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda8;->f$2:Landroid/content/Context;

    iget-object v3, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda8;->f$3:Lkotlin/jvm/functions/Function0;

    move-object v4, p1

    check-cast v4, Landroidx/compose/foundation/layout/ColumnScope;

    move-object v5, p2

    check-cast v5, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static/range {v0 .. v6}, Lcom/byd/lite/ui/home/HomeScreenKt;->AcSettingsCard$lambda$3(Lcom/byd/lite/data/VehicleState;Landroidx/compose/runtime/MutableState;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
