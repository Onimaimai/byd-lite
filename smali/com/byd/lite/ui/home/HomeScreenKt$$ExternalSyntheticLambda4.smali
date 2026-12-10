.class public final synthetic Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda4;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic f$0:I

.field public final synthetic f$1:Lcom/byd/lite/data/ControlCommand;


# direct methods
.method public synthetic constructor <init>(ILcom/byd/lite/data/ControlCommand;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda4;->f$0:I

    iput-object p2, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda4;->f$1:Lcom/byd/lite/data/ControlCommand;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget v0, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda4;->f$0:I

    iget-object p0, p0, Lcom/byd/lite/ui/home/HomeScreenKt$$ExternalSyntheticLambda4;->f$1:Lcom/byd/lite/data/ControlCommand;

    check-cast p1, Landroidx/compose/foundation/layout/ColumnScope;

    check-cast p2, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-static {v0, p0, p1, p2, p3}, Lcom/byd/lite/ui/home/HomeScreenKt;->$r8$lambda$gkO0oS3oV1zzKmM8dSa5RTeXPpA(ILcom/byd/lite/data/ControlCommand;Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
