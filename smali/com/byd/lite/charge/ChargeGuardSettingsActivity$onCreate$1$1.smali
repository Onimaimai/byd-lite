.class final Lcom/byd/lite/charge/ChargeGuardSettingsActivity$onCreate$1$1;
.super Ljava/lang/Object;
.source "ChargeGuardSettingsActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/charge/ChargeGuardSettingsActivity$onCreate$1;->invoke(Landroidx/compose/runtime/Composer;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/Composer;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nChargeGuardSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChargeGuardSettingsActivity.kt\ncom/byd/lite/charge/ChargeGuardSettingsActivity$onCreate$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,20:1\n1225#2,6:21\n*S KotlinDebug\n*F\n+ 1 ChargeGuardSettingsActivity.kt\ncom/byd/lite/charge/ChargeGuardSettingsActivity$onCreate$1$1\n*L\n15#1:21,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/byd/lite/charge/ChargeGuardSettingsActivity;


# direct methods
.method constructor <init>(Lcom/byd/lite/charge/ChargeGuardSettingsActivity;)V
    .registers 2

    iput-object p1, p0, Lcom/byd/lite/charge/ChargeGuardSettingsActivity$onCreate$1$1;->this$0:Lcom/byd/lite/charge/ChargeGuardSettingsActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static final invoke$lambda$1$lambda$0(Lcom/byd/lite/charge/ChargeGuardSettingsActivity;)Lkotlin/Unit;
    .registers 1

    .line 15
    invoke-virtual {p0}, Lcom/byd/lite/charge/ChargeGuardSettingsActivity;->finish()V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    .line 14
    check-cast p1, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/charge/ChargeGuardSettingsActivity$onCreate$1$1;->invoke(Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Landroidx/compose/runtime/Composer;I)V
    .registers 6

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_10

    .line 15
    invoke-interface {p1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_10

    :cond_c
    invoke-interface {p1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    return-void

    :cond_10
    :goto_10
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_1f

    const/4 v0, -0x1

    const-string v1, "com.byd.lite.charge.ChargeGuardSettingsActivity.onCreate.<anonymous>.<anonymous> (ChargeGuardSettingsActivity.kt:14)"

    const v2, -0x509ca16a

    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    :cond_1f
    const p2, 0x7e36cb78

    invoke-interface {p1, p2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object p2, p0, Lcom/byd/lite/charge/ChargeGuardSettingsActivity$onCreate$1$1;->this$0:Lcom/byd/lite/charge/ChargeGuardSettingsActivity;

    invoke-interface {p1, p2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result p2

    iget-object p0, p0, Lcom/byd/lite/charge/ChargeGuardSettingsActivity$onCreate$1$1;->this$0:Lcom/byd/lite/charge/ChargeGuardSettingsActivity;

    .line 21
    invoke-interface {p1}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_3b

    .line 22
    sget-object p2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {p2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object p2

    if-ne v0, p2, :cond_43

    .line 15
    :cond_3b
    new-instance v0, Lcom/byd/lite/charge/ChargeGuardSettingsActivity$onCreate$1$1$0;

    invoke-direct {v0, p0}, Lcom/byd/lite/charge/ChargeGuardSettingsActivity$onCreate$1$1$0;-><init>(Lcom/byd/lite/charge/ChargeGuardSettingsActivity;)V

    .line 24
    invoke-interface {p1, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 15
    :cond_43
    check-cast v0, Lkotlin/jvm/functions/Function0;

    invoke-interface {p1}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/4 p0, 0x0

    invoke-static {v0, p1, p0}, Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result p0

    if-eqz p0, :cond_55

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_55
    return-void
.end method
