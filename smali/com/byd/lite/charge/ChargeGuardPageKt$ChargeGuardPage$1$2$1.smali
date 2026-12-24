.class final Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;
.super Ljava/lang/Object;
.source "ChargeGuardPage.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/foundation/layout/ColumnScope;",
        "Landroidx/compose/runtime/Composer;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nChargeGuardPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChargeGuardPage.kt\ncom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,322:1\n1225#2,6:323\n1225#2,6:329\n*S KotlinDebug\n*F\n+ 1 ChargeGuardPage.kt\ncom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1\n*L\n123#1:323,6\n136#1:329,6\n*E\n"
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
.field final synthetic $alertNotCharging$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $ctx:Landroid/content/Context;

.field final synthetic $enabled$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $sp:Landroid/content/SharedPreferences;


# direct methods
.method constructor <init>(Landroid/content/SharedPreferences;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/SharedPreferences;",
            "Landroid/content/Context;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$sp:Landroid/content/SharedPreferences;

    iput-object p2, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$ctx:Landroid/content/Context;

    iput-object p3, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$enabled$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p4, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$alertNotCharging$delegate:Landroidx/compose/runtime/MutableState;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static final invoke$lambda$1$lambda$0(Landroid/content/SharedPreferences;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Z)Lkotlin/Unit;
    .registers 5

    .line 124
    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$3(Landroidx/compose/runtime/MutableState;Z)V
    invoke-static {p2, p3}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$3(Landroidx/compose/runtime/MutableState;Z)V

    .line 125
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string v0, "enabled"

    invoke-interface {p2, v0, p3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    if-eqz p3, :cond_16

    .line 127
    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$resetSession(Landroid/content/SharedPreferences;)V
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$resetSession(Landroid/content/SharedPreferences;)V

    .line 128
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuardReceiver;->schedule(Landroid/content/Context;)V

    goto :goto_1f

    .line 130
    :cond_16
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuardReceiver;->cancel(Landroid/content/Context;)V

    .line 131
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuard;->stopRing(Landroid/content/Context;)V

    .line 132
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuard;->cancelNotif(Landroid/content/Context;)V

    .line 134
    :goto_1f
    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 135
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method static final invoke$lambda$3$lambda$2(Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableState;Z)Lkotlin/Unit;
    .registers 3

    .line 137
    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$6(Landroidx/compose/runtime/MutableState;Z)V
    invoke-static {p1, p2}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$6(Landroidx/compose/runtime/MutableState;Z)V

    .line 138
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p1, "alert_not_charging"

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 139
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 122
    check-cast p1, Landroidx/compose/foundation/layout/ColumnScope;

    check-cast p2, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V
    .registers 8

    const-string v0, "$this$SectionCard"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 p1, p3, 0x11

    const/16 v0, 0x10

    if-ne p1, v0, :cond_16

    .line 123
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result p1

    if-nez p1, :cond_12

    goto :goto_16

    .line 139
    :cond_12
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    return-void

    .line 123
    :cond_16
    :goto_16
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result p1

    if-eqz p1, :cond_25

    const/4 p1, -0x1

    const-string v0, "com.byd.lite.charge.ChargeGuardPage.<anonymous>.<anonymous>.<anonymous> (ChargeGuardPage.kt:122)"

    const v1, 0x2bf869f5

    invoke-static {v1, p3, p1, v0}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    :cond_25
    iget-object p1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$enabled$delegate:Landroidx/compose/runtime/MutableState;

    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$2(Landroidx/compose/runtime/MutableState;)Z
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$2(Landroidx/compose/runtime/MutableState;)Z

    move-result p1

    const p3, 0x7fc47efe

    invoke-interface {p2, p3}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object p3, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$sp:Landroid/content/SharedPreferences;

    invoke-interface {p2, p3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result p3

    iget-object v0, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$ctx:Landroid/content/Context;

    invoke-interface {p2, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr p3, v0

    iget-object v0, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$sp:Landroid/content/SharedPreferences;

    iget-object v1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$ctx:Landroid/content/Context;

    iget-object v2, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$enabled$delegate:Landroidx/compose/runtime/MutableState;

    .line 323
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v3

    if-nez p3, :cond_52

    .line 324
    sget-object p3, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {p3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object p3

    if-ne v3, p3, :cond_5a

    .line 123
    :cond_52
    new-instance v3, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1$0;

    invoke-direct {v3, v0, v1, v2}, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1$0;-><init>(Landroid/content/SharedPreferences;Landroid/content/Context;Landroidx/compose/runtime/MutableState;)V

    .line 326
    invoke-interface {p2, v3}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 123
    :cond_5a
    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const-string p3, "\u7535\u91cf\u957f\u65f6\u95f4\u4e0d\u6da8\u65f6\u54cd\u94c3\u63d0\u9192"

    const/4 v0, 0x6

    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ToggleRow(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    invoke-static {p3, p1, v3, p2, v0}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ToggleRow(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    .line 136
    iget-object p1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$alertNotCharging$delegate:Landroidx/compose/runtime/MutableState;

    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$5(Landroidx/compose/runtime/MutableState;)Z
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$5(Landroidx/compose/runtime/MutableState;)Z

    move-result p1

    const p3, 0x7fc4c263

    invoke-interface {p2, p3}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object p3, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$sp:Landroid/content/SharedPreferences;

    invoke-interface {p2, p3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result p3

    iget-object v1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$sp:Landroid/content/SharedPreferences;

    iget-object p0, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1;->$alertNotCharging$delegate:Landroidx/compose/runtime/MutableState;

    .line 329
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    if-nez p3, :cond_89

    .line 330
    sget-object p3, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {p3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object p3

    if-ne v2, p3, :cond_91

    .line 136
    :cond_89
    new-instance v2, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1$1;

    invoke-direct {v2, v1, p0}, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$1$1;-><init>(Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableState;)V

    .line 332
    invoke-interface {p2, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 136
    :cond_91
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const-string p0, "\u8f66\u7aef\u663e\u793a\u672a\u5728\u5145\u7535\u65f6\u4e5f\u63d0\u9192"

    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ToggleRow(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    invoke-static {p0, p1, v2, p2, v0}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ToggleRow(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result p0

    if-eqz p0, :cond_a4

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_a4
    return-void
.end method
