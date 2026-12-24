.class public final Lcom/byd/lite/trip/RecentTripKt;
.super Ljava/lang/Object;
.source "RecentTrip.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRecentTrip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentTrip.kt\ncom/byd/lite/trip/RecentTripKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,200:1\n77#2:201\n481#3:202\n480#3,4:203\n484#3,2:210\n488#3:216\n1225#4,3:207\n1228#4,3:213\n1225#4,6:217\n1225#4,6:223\n1225#4,6:229\n480#5:212\n81#6:235\n107#6,2:236\n*S KotlinDebug\n*F\n+ 1 RecentTrip.kt\ncom/byd/lite/trip/RecentTripKt\n*L\n94#1:201\n96#1:202\n96#1:203,4\n96#1:210,2\n96#1:216\n96#1:207,3\n96#1:213,3\n97#1:217,6\n101#1:223,6\n104#1:229,6\n96#1:212\n101#1:235\n101#1:236,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\r\u0010\u0004\u001a\u00020\u0001H\u0003\u00a2\u0006\u0002\u0010\u0005\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\tH\u0002\u00b2\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u000c\u001a\u00020\tX\u008a\u008e\u0002"
    }
    d2 = {
        "registerRecentTripItem",
        "",
        "scope",
        "Landroidx/compose/foundation/lazy/LazyListScope;",
        "RecentTripCard",
        "(Landroidx/compose/runtime/Composer;I)V",
        "time",
        "",
        "ms",
        "",
        "ui",
        "Lcom/byd/lite/trip/TripUi;",
        "now"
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
.method private static final RecentTripCard(Landroidx/compose/runtime/Composer;I)V
    .registers 12

    const v0, 0x46e4ff2b

    .line 93
    invoke-interface {p0, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    move-result-object p0

    if-nez p1, :cond_15

    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v1

    if-nez v1, :cond_10

    goto :goto_15

    .line 197
    :cond_10
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    goto/16 :goto_13e

    .line 93
    :cond_15
    :goto_15
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v1

    if-eqz v1, :cond_21

    const/4 v1, -0x1

    const-string v2, "com.byd.lite.trip.RecentTripCard (RecentTrip.kt:92)"

    invoke-static {v0, p1, v1, v2}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 94
    :cond_21
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalContext()Landroidx/compose/runtime/ProvidableCompositionLocal;

    move-result-object v0

    check-cast v0, Landroidx/compose/runtime/CompositionLocal;

    const v1, 0x789c5f52

    const-string v2, "CC:CompositionLocal.kt#9igjgp"

    .line 201
    invoke-static {p0, v1, v2}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    invoke-interface {p0, v0}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {p0}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 94
    move-object v5, v0

    check-cast v5, Landroid/content/Context;

    .line 95
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v7

    const v0, 0x2e20b340

    .line 96
    const-string v1, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"

    .line 202
    invoke-static {p0, v0, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    const v0, -0x38e27f50

    .line 205
    const-string v1, "CC(remember):Effects.kt#9igjgp"

    .line 206
    invoke-static {p0, v0, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    .line 207
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v0

    .line 208
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_6a

    .line 212
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->INSTANCE:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 211
    check-cast v0, Lkotlin/coroutines/CoroutineContext;

    invoke-static {v0, p0}, Landroidx/compose/runtime/EffectsKt;->createCompositionCoroutineScope(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;)Lkotlinx/coroutines/CoroutineScope;

    move-result-object v0

    .line 210
    new-instance v1, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;

    invoke-direct {v1, v0}, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;-><init>(Lkotlinx/coroutines/CoroutineScope;)V

    .line 213
    invoke-interface {p0, v1}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    move-object v0, v1

    .line 206
    :cond_6a
    check-cast v0, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;

    invoke-static {p0}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 216
    invoke-virtual {v0}, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;->getCoroutineScope()Lkotlinx/coroutines/CoroutineScope;

    move-result-object v6

    .line 202
    invoke-static {p0}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 97
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    const v1, -0x3d0fc23b

    invoke-interface {p0, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {p0, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v1

    .line 217
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    const/4 v8, 0x0

    if-nez v1, :cond_91

    .line 218
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v1

    if-ne v2, v1, :cond_9c

    .line 97
    :cond_91
    new-instance v1, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$1$1;

    invoke-direct {v1, v7, v8}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$1$1;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    move-object v2, v1

    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 220
    invoke-interface {p0, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 97
    :cond_9c
    check-cast v2, Lkotlin/jvm/functions/Function2;

    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/4 v1, 0x6

    invoke-static {v0, v2, p0, v1}, Landroidx/compose/runtime/EffectsKt;->LaunchedEffect(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V

    .line 98
    sget-object v0, Lcom/byd/lite/trip/RecentTripSource;->INSTANCE:Lcom/byd/lite/trip/RecentTripSource;

    invoke-virtual {v0}, Lcom/byd/lite/trip/RecentTripSource;->getProvider$main()Lcom/byd/lite/trip/RecentTripProvider;

    move-result-object v2

    .line 99
    sget-object v0, Lcom/byd/lite/trip/RecentTripSource;->INSTANCE:Lcom/byd/lite/trip/RecentTripSource;

    invoke-virtual {v0}, Lcom/byd/lite/trip/RecentTripSource;->getRevision$main()I

    move-result v3

    const v0, -0x3d0fa55c

    invoke-interface {p0, v0}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 101
    invoke-interface {p0, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v0

    invoke-interface {p0, v3}, Landroidx/compose/runtime/Composer;->changed(I)Z

    move-result v1

    or-int/2addr v0, v1

    .line 223
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_ce

    .line 224
    sget-object v0, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v0}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v0

    if-ne v1, v0, :cond_df

    :cond_ce
    if-nez v2, :cond_d3

    .line 102
    sget-object v0, Lcom/byd/lite/trip/TripUi$Unavailable;->INSTANCE:Lcom/byd/lite/trip/TripUi$Unavailable;

    goto :goto_d5

    :cond_d3
    sget-object v0, Lcom/byd/lite/trip/TripUi$Loading;->INSTANCE:Lcom/byd/lite/trip/TripUi$Loading;

    :goto_d5
    check-cast v0, Lcom/byd/lite/trip/TripUi;

    const/4 v1, 0x2

    invoke-static {v0, v8, v1, v8}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v1

    .line 226
    invoke-interface {p0, v1}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 101
    :cond_df
    move-object v4, v1

    check-cast v4, Landroidx/compose/runtime/MutableState;

    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 104
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const v1, -0x3d0f8f55

    invoke-interface {p0, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {p0, v2}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v1

    invoke-interface {p0, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v1, v9

    invoke-interface {p0, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v1, v9

    .line 229
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v9

    if-nez v1, :cond_10b

    .line 230
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v1

    if-ne v9, v1, :cond_116

    .line 104
    :cond_10b
    new-instance v1, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;

    invoke-direct {v1, v2, v7, v4, v8}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$2$1;-><init>(Lcom/byd/lite/trip/RecentTripProvider;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    move-object v9, v1

    check-cast v9, Lkotlin/jvm/functions/Function2;

    .line 232
    invoke-interface {p0, v9}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 104
    :cond_116
    check-cast v9, Lkotlin/jvm/functions/Function2;

    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/4 v1, 0x0

    invoke-static {v2, v0, v9, p0, v1}, Landroidx/compose/runtime/EffectsKt;->LaunchedEffect(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V

    .line 120
    new-instance v1, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;

    invoke-direct/range {v1 .. v7}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;-><init>(Lcom/byd/lite/trip/RecentTripProvider;ILandroidx/compose/runtime/MutableState;Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Landroid/content/Context;)V

    const/16 v0, 0x36

    const v2, 0x4c4b2fe4    # 5.326427E7f

    const/4 v3, 0x1

    invoke-static {v2, v3, v1, p0, v0}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function3;

    const/16 v1, 0x30

    invoke-static {v8, v0, p0, v1, v3}, Lcom/byd/lite/ui/components/ComponentsKt;->SectionCard(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_13e

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 197
    :cond_13e
    :goto_13e
    invoke-interface {p0}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    move-result-object p0

    if-eqz p0, :cond_14c

    new-instance v0, Lcom/byd/lite/trip/RecentTripKt$0;

    invoke-direct {v0, p1}, Lcom/byd/lite/trip/RecentTripKt$0;-><init>(I)V

    invoke-interface {p0, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Lkotlin/jvm/functions/Function2;)V

    :cond_14c
    return-void
.end method

.method private static final RecentTripCard$lambda$2(Landroidx/compose/runtime/MutableState;)Lcom/byd/lite/trip/TripUi;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/byd/lite/trip/TripUi;",
            ">;)",
            "Lcom/byd/lite/trip/TripUi;"
        }
    .end annotation

    .line 101
    check-cast p0, Landroidx/compose/runtime/State;

    .line 235
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/trip/TripUi;

    return-object p0
.end method

.method private static final RecentTripCard$lambda$3(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/TripUi;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/byd/lite/trip/TripUi;",
            ">;",
            "Lcom/byd/lite/trip/TripUi;",
            ")V"
        }
    .end annotation

    .line 236
    invoke-interface {p0, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method static final RecentTripCard$lambda$5(ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;
    .registers 3

    or-int/lit8 p0, p0, 0x1

    invoke-static {p0}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    move-result p0

    invoke-static {p1, p0}, Lcom/byd/lite/trip/RecentTripKt;->RecentTripCard(Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public static final synthetic access$RecentTripCard(Landroidx/compose/runtime/Composer;I)V
    .registers 2

    .line 1
    invoke-static {p0, p1}, Lcom/byd/lite/trip/RecentTripKt;->RecentTripCard(Landroidx/compose/runtime/Composer;I)V

    return-void
.end method

.method public static final synthetic access$RecentTripCard$lambda$2(Landroidx/compose/runtime/MutableState;)Lcom/byd/lite/trip/TripUi;
    .registers 1

    .line 1
    invoke-static {p0}, Lcom/byd/lite/trip/RecentTripKt;->RecentTripCard$lambda$2(Landroidx/compose/runtime/MutableState;)Lcom/byd/lite/trip/TripUi;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$RecentTripCard$lambda$3(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/TripUi;)V
    .registers 2

    .line 1
    invoke-static {p0, p1}, Lcom/byd/lite/trip/RecentTripKt;->RecentTripCard$lambda$3(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/TripUi;)V

    return-void
.end method

.method public static final synthetic access$time(J)Ljava/lang/String;
    .registers 2

    .line 1
    invoke-static {p0, p1}, Lcom/byd/lite/trip/RecentTripKt;->time(J)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final registerRecentTripItem(Landroidx/compose/foundation/lazy/LazyListScope;)V
    .registers 8

    const-string v0, "scope"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    sget-object v0, Lcom/byd/lite/trip/ComposableSingletons$RecentTripKt;->INSTANCE:Lcom/byd/lite/trip/ComposableSingletons$RecentTripKt;

    invoke-virtual {v0}, Lcom/byd/lite/trip/ComposableSingletons$RecentTripKt;->getLambda-1$main()Lkotlin/jvm/functions/Function3;

    move-result-object v4

    const/4 v5, 0x2

    const/4 v6, 0x0

    const-string v2, "recent_trip_card"

    const/4 v3, 0x0

    move-object v1, p0

    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/lazy/LazyListScope;->item$default(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V

    return-void
.end method

.method private static final time(J)Ljava/lang/String;
    .registers 5

    .line 199
    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "yyyy-MM-dd HH:mm"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v1, Ljava/util/Date;

    invoke-direct {v1, p0, p1}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v0, v1}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "format(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method
