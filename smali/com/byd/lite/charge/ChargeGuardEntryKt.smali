.class public final Lcom/byd/lite/charge/ChargeGuardEntryKt;
.super Ljava/lang/Object;
.source "ChargeGuardEntry.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nChargeGuardEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChargeGuardEntry.kt\ncom/byd/lite/charge/ChargeGuardEntryKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,98:1\n77#2:99\n77#2:106\n1225#3,6:100\n1225#3,6:107\n81#4:113\n107#4,2:114\n64#5,5:116\n*S KotlinDebug\n*F\n+ 1 ChargeGuardEntry.kt\ncom/byd/lite/charge/ChargeGuardEntryKt\n*L\n42#1:99\n44#1:106\n43#1:100,6\n45#1:107,6\n43#1:113\n43#1:114,2\n50#1:116,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\r\u0010\u0004\u001a\u00020\u0001H\u0003\u00a2\u0006\u0002\u0010\u0005\u00b2\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002"
    }
    d2 = {
        "registerChargeGuardItem",
        "",
        "scope",
        "Landroidx/compose/foundation/lazy/LazyListScope;",
        "ChargeGuardEntryCard",
        "(Landroidx/compose/runtime/Composer;I)V",
        "summary",
        ""
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private static final ChargeGuardEntryCard(Landroidx/compose/runtime/Composer;I)V
    .registers 8

    const v0, 0x6ec7e4fa

    .line 41
    invoke-interface {p0, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    move-result-object p0

    if-nez p1, :cond_15

    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v1

    if-nez v1, :cond_10

    goto :goto_15

    .line 77
    :cond_10
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    goto/16 :goto_bd

    .line 41
    :cond_15
    :goto_15
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v1

    if-eqz v1, :cond_21

    const/4 v1, -0x1

    const-string v2, "com.byd.lite.charge.ChargeGuardEntryCard (ChargeGuardEntry.kt:40)"

    invoke-static {v0, p1, v1, v2}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 42
    :cond_21
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalContext()Landroidx/compose/runtime/ProvidableCompositionLocal;

    move-result-object v0

    check-cast v0, Landroidx/compose/runtime/CompositionLocal;

    const v1, 0x789c5f52

    .line 99
    const-string v2, "CC:CompositionLocal.kt#9igjgp"

    invoke-static {p0, v1, v2}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    invoke-interface {p0, v0}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {p0}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 42
    check-cast v0, Landroid/content/Context;

    const v3, 0x48b973d6

    invoke-interface {p0, v3}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 100
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v3

    .line 101
    sget-object v4, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v4}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v4

    const/4 v5, 0x0

    if-ne v3, v4, :cond_59

    .line 43
    sget-object v3, Lcom/byd/lite/charge/ChargeGuardRowView;->INSTANCE:Lcom/byd/lite/charge/ChargeGuardRowView;

    invoke-virtual {v3, v0}, Lcom/byd/lite/charge/ChargeGuardRowView;->describe(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x2

    invoke-static {v3, v5, v4, v5}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v3

    .line 103
    invoke-interface {p0, v3}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 43
    :cond_59
    check-cast v3, Landroidx/compose/runtime/MutableState;

    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 44
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalLifecycleOwner()Landroidx/compose/runtime/ProvidableCompositionLocal;

    move-result-object v4

    check-cast v4, Landroidx/compose/runtime/CompositionLocal;

    .line 106
    invoke-static {p0, v1, v2}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    invoke-interface {p0, v4}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {p0}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 44
    check-cast v1, Landroidx/lifecycle/LifecycleOwner;

    const v2, 0x48b987c4    # 379966.12f

    .line 45
    invoke-interface {p0, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {p0, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v2

    invoke-interface {p0, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    .line 107
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_8d

    .line 108
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v2

    if-ne v4, v2, :cond_95

    .line 45
    :cond_8d
    new-instance v4, Lcom/byd/lite/charge/ChargeGuardEntryKt$0;

    invoke-direct {v4, v1, v0, v3}, Lcom/byd/lite/charge/ChargeGuardEntryKt$0;-><init>(Landroidx/lifecycle/LifecycleOwner;Landroid/content/Context;Landroidx/compose/runtime/MutableState;)V

    .line 110
    invoke-interface {p0, v4}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 45
    :cond_95
    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/4 v2, 0x0

    invoke-static {v1, v4, p0, v2}, Landroidx/compose/runtime/EffectsKt;->DisposableEffect(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    .line 52
    new-instance v1, Lcom/byd/lite/charge/ChargeGuardEntryKt$ChargeGuardEntryCard$2;

    invoke-direct {v1, v0, v3}, Lcom/byd/lite/charge/ChargeGuardEntryKt$ChargeGuardEntryCard$2;-><init>(Landroid/content/Context;Landroidx/compose/runtime/MutableState;)V

    const/16 v0, 0x36

    const v2, 0x1d29ddf3

    const/4 v3, 0x1

    invoke-static {v2, v3, v1, p0, v0}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function3;

    const/16 v1, 0x30

    invoke-static {v5, v0, p0, v1, v3}, Lcom/byd/lite/ui/components/ComponentsKt;->SectionCard(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_bd

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 77
    :cond_bd
    :goto_bd
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    move-result-object p0

    if-eqz p0, :cond_cb

    new-instance v0, Lcom/byd/lite/charge/ChargeGuardEntryKt$1;

    invoke-direct {v0, p1}, Lcom/byd/lite/charge/ChargeGuardEntryKt$1;-><init>(I)V

    invoke-interface {p0, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Lkotlin/jvm/functions/Function2;)V

    :cond_cb
    return-void
.end method

.method private static final ChargeGuardEntryCard$lambda$1(Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 43
    check-cast p0, Landroidx/compose/runtime/State;

    .line 113
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    return-object p0
.end method

.method private static final ChargeGuardEntryCard$lambda$2(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 114
    invoke-interface {p0, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method static final ChargeGuardEntryCard$lambda$6$lambda$5(Landroidx/lifecycle/LifecycleOwner;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;
    .registers 5

    const-string v0, "$this$DisposableEffect"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    new-instance p3, Lcom/byd/lite/charge/ChargeGuardEntryKt$2;

    invoke-direct {p3, p1, p2}, Lcom/byd/lite/charge/ChargeGuardEntryKt$2;-><init>(Landroid/content/Context;Landroidx/compose/runtime/MutableState;)V

    .line 49
    invoke-interface {p0}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    move-result-object p1

    move-object p2, p3

    check-cast p2, Landroidx/lifecycle/LifecycleObserver;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/Lifecycle;->addObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 116
    new-instance p1, Lcom/byd/lite/charge/ChargeGuardEntryKt$ChargeGuardEntryCard$lambda$6$lambda$5$$inlined$onDispose$1;

    invoke-direct {p1, p0, p3}, Lcom/byd/lite/charge/ChargeGuardEntryKt$ChargeGuardEntryCard$lambda$6$lambda$5$$inlined$onDispose$1;-><init>(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/LifecycleEventObserver;)V

    check-cast p1, Landroidx/compose/runtime/DisposableEffectResult;

    return-object p1
.end method

.method static final ChargeGuardEntryCard$lambda$6$lambda$5$lambda$3(Landroid/content/Context;Landroidx/compose/runtime/MutableState;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V
    .registers 5

    const-string v0, "<unused var>"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "event"

    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    sget-object p2, Landroidx/lifecycle/Lifecycle$Event;->ON_RESUME:Landroidx/lifecycle/Lifecycle$Event;

    if-ne p3, p2, :cond_17

    sget-object p2, Lcom/byd/lite/charge/ChargeGuardRowView;->INSTANCE:Lcom/byd/lite/charge/ChargeGuardRowView;

    invoke-virtual {p2, p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->describe(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p1, p0}, Lcom/byd/lite/charge/ChargeGuardEntryKt;->ChargeGuardEntryCard$lambda$2(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V

    :cond_17
    return-void
.end method

.method static final ChargeGuardEntryCard$lambda$7(ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;
    .registers 3

    or-int/lit8 p0, p0, 0x1

    invoke-static {p0}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    move-result p0

    invoke-static {p1, p0}, Lcom/byd/lite/charge/ChargeGuardEntryKt;->ChargeGuardEntryCard(Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public static final synthetic access$ChargeGuardEntryCard(Landroidx/compose/runtime/Composer;I)V
    .registers 2

    .line 1
    invoke-static {p0, p1}, Lcom/byd/lite/charge/ChargeGuardEntryKt;->ChargeGuardEntryCard(Landroidx/compose/runtime/Composer;I)V

    return-void
.end method

.method public static final synthetic access$ChargeGuardEntryCard$lambda$1(Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    .registers 1

    .line 1
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuardEntryKt;->ChargeGuardEntryCard$lambda$1(Landroidx/compose/runtime/MutableState;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final registerChargeGuardItem(Landroidx/compose/foundation/lazy/LazyListScope;)V
    .registers 8

    const-string v0, "scope"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    sget-object v0, Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;->INSTANCE:Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;

    invoke-virtual {v0}, Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;->getLambda-1$main()Lkotlin/jvm/functions/Function3;

    move-result-object v4

    const/4 v5, 0x2

    const/4 v6, 0x0

    const-string v2, "charge_guard_entry"

    const/4 v3, 0x0

    move-object v1, p0

    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/lazy/LazyListScope;->item$default(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V

    return-void
.end method
