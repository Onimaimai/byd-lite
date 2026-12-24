.class public final Lcom/byd/lite/trip/RoutePreviewKt;
.super Ljava/lang/Object;
.source "RoutePreview.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRoutePreview.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoutePreview.kt\ncom/byd/lite/trip/RoutePreviewKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n77#2:67\n1225#3,6:68\n1225#3,6:74\n1225#3,6:81\n149#4:80\n149#4:95\n149#4:96\n149#4:97\n149#4:98\n81#5:87\n107#5,2:88\n1#6:90\n1557#7:91\n1628#7,3:92\n*S KotlinDebug\n*F\n+ 1 RoutePreview.kt\ncom/byd/lite/trip/RoutePreviewKt\n*L\n32#1:67\n33#1:68,6\n34#1:74,6\n44#1:81,6\n44#1:80\n53#1:95\n59#1:96\n60#1:97\n61#1:98\n33#1:87\n33#1:88,2\n49#1:91\n49#1:92,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u00a2\u0006\u0002\u0010\u0008\u00b2\u0006\n\u0010\t\u001a\u00020\nX\u008a\u008e\u0002"
    }
    d2 = {
        "RoutePreview",
        "",
        "source",
        "Lcom/byd/lite/trip/RecentTripProvider;",
        "revision",
        "",
        "id",
        "",
        "(Lcom/byd/lite/trip/RecentTripProvider;ILjava/lang/String;Landroidx/compose/runtime/Composer;I)V",
        "state",
        "Lcom/byd/lite/trip/RouteState;"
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
.method public static final RoutePreview(Lcom/byd/lite/trip/RecentTripProvider;ILjava/lang/String;Landroidx/compose/runtime/Composer;I)V
    .registers 23

    move-object/from16 v0, p0

    move/from16 v6, p1

    move-object/from16 v2, p2

    move/from16 v7, p4

    const-string v1, "source"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "id"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const v1, -0x72416d0

    move-object/from16 v3, p3

    .line 31
    invoke-interface {v3, v1}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    move-result-object v15

    and-int/lit8 v3, v7, 0x6

    const/4 v4, 0x4

    const/4 v8, 0x2

    if-nez v3, :cond_35

    and-int/lit8 v3, v7, 0x8

    if-nez v3, :cond_2a

    invoke-interface {v15, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v3

    goto :goto_2e

    :cond_2a
    invoke-interface {v15, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v3

    :goto_2e
    if-eqz v3, :cond_32

    move v3, v4

    goto :goto_33

    :cond_32
    move v3, v8

    :goto_33
    or-int/2addr v3, v7

    goto :goto_36

    :cond_35
    move v3, v7

    :goto_36
    and-int/lit8 v5, v7, 0x30

    const/16 v9, 0x20

    if-nez v5, :cond_47

    invoke-interface {v15, v6}, Landroidx/compose/runtime/Composer;->changed(I)Z

    move-result v5

    if-eqz v5, :cond_44

    move v5, v9

    goto :goto_46

    :cond_44
    const/16 v5, 0x10

    :goto_46
    or-int/2addr v3, v5

    :cond_47
    and-int/lit16 v5, v7, 0x180

    const/16 v10, 0x100

    if-nez v5, :cond_58

    invoke-interface {v15, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_55

    move v5, v10

    goto :goto_57

    :cond_55
    const/16 v5, 0x80

    :goto_57
    or-int/2addr v3, v5

    :cond_58
    move v11, v3

    and-int/lit16 v3, v11, 0x93

    const/16 v5, 0x92

    if-ne v3, v5, :cond_6b

    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v3

    if-nez v3, :cond_66

    goto :goto_6b

    .line 65
    :cond_66
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    goto/16 :goto_1fb

    .line 31
    :cond_6b
    :goto_6b
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v3

    if-eqz v3, :cond_77

    const/4 v3, -0x1

    const-string v5, "com.byd.lite.trip.RoutePreview (RoutePreview.kt:30)"

    invoke-static {v1, v11, v3, v5}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 32
    :cond_77
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalContext()Landroidx/compose/runtime/ProvidableCompositionLocal;

    move-result-object v1

    check-cast v1, Landroidx/compose/runtime/CompositionLocal;

    const v3, 0x789c5f52

    const-string v5, "CC:CompositionLocal.kt#9igjgp"

    .line 67
    invoke-static {v15, v3, v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    invoke-interface {v15, v1}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v15}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    check-cast v1, Landroid/content/Context;

    .line 32
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const v3, -0x770da139

    invoke-interface {v15, v3}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    and-int/lit8 v3, v11, 0xe

    if-eq v3, v4, :cond_a9

    and-int/lit8 v13, v11, 0x8

    if-eqz v13, :cond_a7

    .line 33
    invoke-interface {v15, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_a7

    goto :goto_a9

    :cond_a7
    const/4 v13, 0x0

    goto :goto_aa

    :cond_a9
    :goto_a9
    const/4 v13, 0x1

    :goto_aa
    and-int/lit8 v14, v11, 0x70

    if-ne v14, v9, :cond_b0

    const/4 v9, 0x1

    goto :goto_b1

    :cond_b0
    const/4 v9, 0x0

    :goto_b1
    or-int/2addr v9, v13

    and-int/lit16 v13, v11, 0x380

    if-ne v13, v10, :cond_b8

    const/4 v14, 0x1

    goto :goto_b9

    :cond_b8
    const/4 v14, 0x0

    :goto_b9
    or-int/2addr v9, v14

    .line 68
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v14

    const/4 v12, 0x0

    if-nez v9, :cond_c9

    .line 69
    sget-object v9, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v9}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v9

    if-ne v14, v9, :cond_d2

    .line 33
    :cond_c9
    sget-object v9, Lcom/byd/lite/trip/RouteState$Loading;->INSTANCE:Lcom/byd/lite/trip/RouteState$Loading;

    invoke-static {v9, v12, v8, v12}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v14

    .line 71
    invoke-interface {v15, v14}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 33
    :cond_d2
    check-cast v14, Landroidx/compose/runtime/MutableState;

    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 34
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const v5, -0x770d90f0

    invoke-interface {v15, v5}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {v15, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v5

    if-eq v3, v4, :cond_f4

    and-int/lit8 v3, v11, 0x8

    if-eqz v3, :cond_f2

    invoke-interface {v15, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_f2

    goto :goto_f4

    :cond_f2
    const/4 v3, 0x0

    goto :goto_f5

    :cond_f4
    :goto_f4
    const/4 v3, 0x1

    :goto_f5
    or-int/2addr v3, v5

    invoke-interface {v15, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    if-ne v13, v10, :cond_ff

    const/4 v5, 0x1

    goto :goto_100

    :cond_ff
    const/4 v5, 0x0

    :goto_100
    or-int/2addr v3, v5

    .line 74
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_10f

    .line 75
    sget-object v3, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v3

    if-ne v4, v3, :cond_11f

    .line 34
    :cond_10f
    new-instance v0, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;

    const/4 v5, 0x0

    move-object v3, v2

    move-object v4, v14

    move-object/from16 v2, p0

    invoke-direct/range {v0 .. v5}, Lcom/byd/lite/trip/RoutePreviewKt$RoutePreview$1$1;-><init>(Landroid/content/Context;Lcom/byd/lite/trip/RecentTripProvider;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    move-object v4, v0

    check-cast v4, Lkotlin/jvm/functions/Function2;

    .line 77
    invoke-interface {v15, v4}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 34
    :cond_11f
    move-object v3, v4

    check-cast v3, Lkotlin/jvm/functions/Function2;

    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    and-int/lit16 v5, v11, 0x3fe

    move-object/from16 v0, p0

    move-object/from16 v2, p2

    move-object v1, v9

    move-object v4, v15

    invoke-static/range {v0 .. v5}, Landroidx/compose/runtime/EffectsKt;->LaunchedEffect(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V

    .line 40
    invoke-static {v14}, Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview$lambda$1(Landroidx/compose/runtime/MutableState;)Lcom/byd/lite/trip/RouteState;

    move-result-object v1

    .line 41
    sget-object v3, Lcom/byd/lite/trip/RouteState$Loading;->INSTANCE:Lcom/byd/lite/trip/RouteState$Loading;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_157

    const v1, -0x770d6396

    invoke-interface {v15, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v16, 0x36

    const/16 v17, 0x3c

    const-string v8, "\u8f68\u8ff9"

    const-string v9, "\u52a0\u8f7d\u4e2d"

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v8 .. v17}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto/16 :goto_1f2

    .line 42
    :cond_157
    sget-object v3, Lcom/byd/lite/trip/RouteState$Failed;->INSTANCE:Lcom/byd/lite/trip/RouteState$Failed;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_17a

    const v1, -0x770d5d4d

    invoke-interface {v15, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v16, 0x36

    const/16 v17, 0x3c

    const-string v8, "\u8f68\u8ff9"

    const-string v9, "\u52a0\u8f7d\u5931\u8d25\uff0c\u8bf7\u5237\u65b0\u884c\u7a0b\u91cd\u8bd5"

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v8 .. v17}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto/16 :goto_1f2

    .line 43
    :cond_17a
    instance-of v3, v1, Lcom/byd/lite/trip/RouteState$Ready;

    if-eqz v3, :cond_20a

    const v3, -0x770d4f7b

    invoke-interface {v15, v3}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    move-object v3, v1

    check-cast v3, Lcom/byd/lite/trip/RouteState$Ready;

    invoke-virtual {v3}, Lcom/byd/lite/trip/RouteState$Ready;->getPoints()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v3, v8, :cond_1ab

    const v1, -0x770d52d2

    invoke-interface {v15, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v16, 0x36

    const/16 v17, 0x3c

    const-string v8, "\u8f68\u8ff9"

    const-string v9, "\u6709\u6548\u8f68\u8ff9\u70b9\u4e0d\u8db3"

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v8 .. v17}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    :goto_1a7
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto :goto_1ef

    :cond_1ab
    const v3, -0x6a9bd8ee

    invoke-interface {v15, v3}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 44
    sget-object v3, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v3, Landroidx/compose/ui/Modifier;

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-static {v3, v4, v5, v12}, Landroidx/compose/foundation/layout/SizeKt;->fillMaxWidth$default(Landroidx/compose/ui/Modifier;FILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    move-result-object v3

    const/high16 v4, 0x43200000    # 160.0f

    .line 80
    invoke-static {v4}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v4

    .line 44
    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/SizeKt;->height-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    move-result-object v3

    const v4, -0x770d41b7

    invoke-interface {v15, v4}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {v15, v1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v4

    .line 81
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_1dd

    .line 82
    sget-object v4, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v4}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v4

    if-ne v5, v4, :cond_1e5

    .line 44
    :cond_1dd
    new-instance v5, Lcom/byd/lite/trip/RoutePreviewKt$0;

    invoke-direct {v5, v1}, Lcom/byd/lite/trip/RoutePreviewKt$0;-><init>(Lcom/byd/lite/trip/RouteState;)V

    .line 84
    invoke-interface {v15, v5}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 44
    :cond_1e5
    check-cast v5, Lkotlin/jvm/functions/Function1;

    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/4 v1, 0x6

    invoke-static {v3, v5, v15, v1}, Landroidx/compose/foundation/CanvasKt;->Canvas(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    goto :goto_1a7

    .line 43
    :goto_1ef
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 40
    :goto_1f2
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v1

    if-eqz v1, :cond_1fb

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 65
    :cond_1fb
    :goto_1fb
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    move-result-object v1

    if-eqz v1, :cond_209

    new-instance v3, Lcom/byd/lite/trip/RoutePreviewKt$1;

    invoke-direct {v3, v0, v6, v2, v7}, Lcom/byd/lite/trip/RoutePreviewKt$1;-><init>(Lcom/byd/lite/trip/RecentTripProvider;ILjava/lang/String;I)V

    invoke-interface {v1, v3}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Lkotlin/jvm/functions/Function2;)V

    :cond_209
    return-void

    :cond_20a
    const v0, -0x770d6351

    .line 40
    invoke-interface {v15, v0}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method private static final RoutePreview$lambda$1(Landroidx/compose/runtime/MutableState;)Lcom/byd/lite/trip/RouteState;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/byd/lite/trip/RouteState;",
            ">;)",
            "Lcom/byd/lite/trip/RouteState;"
        }
    .end annotation

    .line 33
    check-cast p0, Landroidx/compose/runtime/State;

    .line 87
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/trip/RouteState;

    return-object p0
.end method

.method static final RoutePreview$lambda$10(Lcom/byd/lite/trip/RecentTripProvider;ILjava/lang/String;ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;
    .registers 6

    or-int/lit8 p3, p3, 0x1

    invoke-static {p3}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    move-result p3

    invoke-static {p0, p1, p2, p4, p3}, Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview(Lcom/byd/lite/trip/RecentTripProvider;ILjava/lang/String;Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method private static final RoutePreview$lambda$2(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/RouteState;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/byd/lite/trip/RouteState;",
            ">;",
            "Lcom/byd/lite/trip/RouteState;",
            ")V"
        }
    .end annotation

    .line 88
    invoke-interface {p0, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method static final RoutePreview$lambda$9$lambda$8(Lcom/byd/lite/trip/RouteState;Landroidx/compose/ui/graphics/drawscope/DrawScope;)Lkotlin/Unit;
    .registers 37

    move-object/from16 v0, p1

    const-string v1, "$this$Canvas"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    move-object/from16 v1, p0

    check-cast v1, Lcom/byd/lite/trip/RouteState$Ready;

    invoke-virtual {v1}, Lcom/byd/lite/trip/RouteState$Ready;->getPoints()Ljava/util/List;

    move-result-object v13

    .line 46
    move-object v1, v13

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_246

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/byd/lite/trip/RoutePoint;

    invoke-virtual {v3}, Lcom/byd/lite/trip/RoutePoint;->getLat()D

    move-result-wide v3

    :goto_26
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/byd/lite/trip/RoutePoint;

    invoke-virtual {v5}, Lcom/byd/lite/trip/RoutePoint;->getLat()D

    move-result-wide v5

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(DD)D

    move-result-wide v3

    goto :goto_26

    :cond_3b
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_240

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/byd/lite/trip/RoutePoint;

    invoke-virtual {v5}, Lcom/byd/lite/trip/RoutePoint;->getLat()D

    move-result-wide v5

    move-wide v11, v5

    :goto_50
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_65

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/byd/lite/trip/RoutePoint;

    invoke-virtual {v5}, Lcom/byd/lite/trip/RoutePoint;->getLat()D

    move-result-wide v5

    invoke-static {v11, v12, v5, v6}, Ljava/lang/Math;->max(DD)D

    move-result-wide v11

    goto :goto_50

    .line 48
    :cond_65
    invoke-static {v13}, Lkotlin/collections/CollectionsKt;->first(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/byd/lite/trip/RoutePoint;

    invoke-virtual {v2}, Lcom/byd/lite/trip/RoutePoint;->getLng()D

    move-result-wide v5

    .line 91
    new-instance v2, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v1, v7}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v2, Ljava/util/Collection;

    .line 92
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_80
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const-wide v8, 0x4076800000000000L    # 360.0

    if-eqz v7, :cond_b2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 93
    check-cast v7, Lcom/byd/lite/trip/RoutePoint;

    .line 49
    invoke-virtual {v7}, Lcom/byd/lite/trip/RoutePoint;->getLng()D

    move-result-wide v14

    sub-double/2addr v14, v5

    const-wide v16, 0x4066800000000000L    # 180.0

    cmpl-double v7, v14, v16

    if-lez v7, :cond_a0

    sub-double/2addr v14, v8

    :cond_a0
    const-wide v16, -0x3f99800000000000L    # -180.0

    cmpg-double v7, v14, v16

    if-gez v7, :cond_aa

    add-double/2addr v14, v8

    :cond_aa
    invoke-static {v14, v15}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v7

    .line 93
    invoke-interface {v2, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_80

    .line 94
    :cond_b2
    check-cast v2, Ljava/util/List;

    add-double v5, v3, v11

    const-wide v14, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v5, v14

    div-double/2addr v5, v8

    .line 50
    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    move-result-wide v5

    const-wide v7, 0x3eb0c6f7a0b5ed8dL    # 1.0E-6

    invoke-static {v7, v8, v5, v6}, Ljava/lang/Math;->max(DD)D

    move-result-wide v5

    .line 51
    move-object v1, v2

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->minOrNull(Ljava/lang/Iterable;)Ljava/lang/Double;

    move-result-object v9

    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->maxOrNull(Ljava/lang/Iterable;)Ljava/lang/Double;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v14

    sub-double/2addr v14, v9

    mul-double/2addr v14, v5

    .line 52
    invoke-static {v14, v15, v7, v8}, Ljava/lang/Math;->max(DD)D

    move-result-wide v14

    sub-double v3, v11, v3

    invoke-static {v3, v4, v7, v8}, Ljava/lang/Math;->max(DD)D

    move-result-wide v3

    const/high16 v1, 0x41400000    # 12.0f

    .line 95
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v1

    .line 53
    invoke-interface {v0, v1}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->toPx-0680j_4(F)F

    move-result v1

    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->getSize-NH-jbRc()J

    move-result-wide v7

    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Size;->getWidth-impl(J)F

    move-result v7

    const/high16 v8, 0x40000000    # 2.0f

    mul-float/2addr v1, v8

    sub-float/2addr v7, v1

    move/from16 p0, v8

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v8, v7}, Ljava/lang/Math;->max(FF)F

    move-result v7

    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->getSize-NH-jbRc()J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Landroidx/compose/ui/geometry/Size;->getHeight-impl(J)F

    move-result v16

    sub-float v1, v16, v1

    invoke-static {v8, v1}, Ljava/lang/Math;->max(FF)F

    move-result v1

    float-to-double v7, v7

    div-double/2addr v7, v14

    move-object/from16 v16, v2

    float-to-double v1, v1

    div-double/2addr v1, v3

    .line 54
    invoke-static {v7, v8, v1, v2}, Ljava/lang/Math;->min(DD)D

    move-result-wide v1

    .line 55
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->getSize-NH-jbRc()J

    move-result-wide v7

    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Size;->getWidth-impl(J)F

    move-result v7

    mul-double/2addr v14, v1

    double-to-float v8, v14

    sub-float/2addr v7, v8

    div-float v7, v7, p0

    .line 56
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->getSize-NH-jbRc()J

    move-result-wide v14

    invoke-static {v14, v15}, Landroidx/compose/ui/geometry/Size;->getHeight-impl(J)F

    move-result v8

    mul-double/2addr v3, v1

    double-to-float v3, v3

    sub-float/2addr v8, v3

    div-float v8, v8, p0

    move-wide/from16 v33, v1

    move v2, v7

    move-wide v6, v5

    move-wide v4, v9

    move v10, v8

    move-wide/from16 v8, v33

    .line 58
    invoke-static {}, Landroidx/compose/ui/graphics/AndroidPath_androidKt;->Path()Landroidx/compose/ui/graphics/Path;

    move-result-object v1

    const/4 v14, 0x0

    move-object/from16 v3, v16

    invoke-static/range {v2 .. v14}, Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview$lambda$9$lambda$8$at(FLjava/util/List;DDDFDLjava/util/List;I)J

    move-result-wide v14

    move/from16 p0, v2

    invoke-static {v14, v15}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    move-result v2

    invoke-static {v14, v15}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    move-result v14

    invoke-interface {v1, v2, v14}, Landroidx/compose/ui/graphics/Path;->moveTo(FF)V

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v15

    const/4 v2, 0x1

    :goto_164
    move v14, v2

    if-ge v14, v15, :cond_190

    move/from16 v2, p0

    invoke-static/range {v2 .. v14}, Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview$lambda$9$lambda$8$at(FLjava/util/List;DDDFDLjava/util/List;I)J

    move-result-wide v16

    move/from16 v18, v14

    move v14, v2

    move/from16 v2, v18

    move-wide/from16 v20, v4

    move-wide/from16 v18, v6

    move-wide/from16 v22, v8

    move/from16 v24, v10

    move-object v10, v3

    invoke-static/range {v16 .. v17}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    move-result v3

    invoke-static/range {v16 .. v17}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    move-result v4

    invoke-interface {v1, v3, v4}, Landroidx/compose/ui/graphics/Path;->lineTo(FF)V

    add-int/lit8 v2, v2, 0x1

    move-object v3, v10

    move/from16 p0, v14

    move-wide/from16 v4, v20

    move/from16 v10, v24

    goto :goto_164

    :cond_190
    move/from16 v14, p0

    move-wide/from16 v20, v4

    move-wide/from16 v18, v6

    move-wide/from16 v22, v8

    move/from16 v24, v10

    move-object v10, v3

    const-wide v2, 0xff4285f4L

    .line 59
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/ColorKt;->Color(J)J

    move-result-wide v2

    new-instance v25, Landroidx/compose/ui/graphics/drawscope/Stroke;

    const/high16 v4, 0x40400000    # 3.0f

    .line 96
    invoke-static {v4}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v4

    .line 59
    invoke-interface {v0, v4}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->toPx-0680j_4(F)F

    move-result v26

    sget-object v4, Landroidx/compose/ui/graphics/StrokeCap;->Companion:Landroidx/compose/ui/graphics/StrokeCap$Companion;

    invoke-virtual {v4}, Landroidx/compose/ui/graphics/StrokeCap$Companion;->getRound-KaPHkGw()I

    move-result v28

    const/16 v31, 0x1a

    const/16 v32, 0x0

    const/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    invoke-direct/range {v25 .. v32}, Landroidx/compose/ui/graphics/drawscope/Stroke;-><init>(FFIILandroidx/compose/ui/graphics/PathEffect;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v5, v25

    check-cast v5, Landroidx/compose/ui/graphics/drawscope/DrawStyle;

    const/16 v8, 0x34

    const/4 v9, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v9}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->drawPath-LG529CI$default(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V

    const-wide v1, 0xff16a34aL

    .line 60
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/ColorKt;->Color(J)J

    move-result-wide v15

    const/high16 v17, 0x40a00000    # 5.0f

    .line 97
    invoke-static/range {v17 .. v17}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v1

    .line 60
    invoke-interface {v0, v1}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->toPx-0680j_4(F)F

    move-result v1

    move v2, v14

    const/4 v14, 0x0

    move-object v3, v10

    move-wide/from16 v6, v18

    move-wide/from16 v4, v20

    move-wide/from16 v8, v22

    move/from16 v10, v24

    invoke-static/range {v2 .. v14}, Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview$lambda$9$lambda$8$at(FLjava/util/List;DDDFDLjava/util/List;I)J

    move-result-wide v18

    move v14, v2

    move-wide/from16 v24, v4

    move-wide/from16 v22, v6

    move-wide/from16 v26, v8

    move/from16 v28, v10

    move-wide/from16 v20, v11

    move-object v12, v3

    const/16 v10, 0x78

    const/4 v11, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move v3, v1

    move-wide v1, v15

    move-wide/from16 v4, v18

    invoke-static/range {v0 .. v11}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->drawCircle-VaOC9Bg$default(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V

    const-wide v1, 0xffdc2626L

    .line 61
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/ColorKt;->Color(J)J

    move-result-wide v15

    .line 98
    invoke-static/range {v17 .. v17}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v1

    .line 61
    invoke-interface {v0, v1}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->toPx-0680j_4(F)F

    move-result v1

    move v2, v14

    invoke-static {v13}, Lkotlin/collections/CollectionsKt;->getLastIndex(Ljava/util/List;)I

    move-result v14

    move-object v3, v12

    move-wide/from16 v11, v20

    move-wide/from16 v6, v22

    move-wide/from16 v4, v24

    move-wide/from16 v8, v26

    move/from16 v10, v28

    invoke-static/range {v2 .. v14}, Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview$lambda$9$lambda$8$at(FLjava/util/List;DDDFDLjava/util/List;I)J

    move-result-wide v4

    const/16 v10, 0x78

    const/4 v11, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move v3, v1

    move-wide v1, v15

    invoke-static/range {v0 .. v11}, Landroidx/compose/ui/graphics/drawscope/DrawScope;->drawCircle-VaOC9Bg$default(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V

    .line 62
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    .line 46
    :cond_240
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_246
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method private static final RoutePreview$lambda$9$lambda$8$at(FLjava/util/List;DDDFDLjava/util/List;I)J
    .registers 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;DDDFD",
            "Ljava/util/List<",
            "Lcom/byd/lite/trip/RoutePoint;",
            ">;I)J"
        }
    .end annotation

    .line 57
    invoke-interface {p1, p12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    sub-double/2addr v0, p2

    mul-double/2addr v0, p4

    mul-double/2addr v0, p6

    double-to-float p1, v0

    add-float/2addr p0, p1

    invoke-interface {p11, p12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/byd/lite/trip/RoutePoint;

    invoke-virtual {p1}, Lcom/byd/lite/trip/RoutePoint;->getLat()D

    move-result-wide p1

    sub-double/2addr p9, p1

    mul-double/2addr p9, p6

    double-to-float p1, p9

    add-float/2addr p8, p1

    invoke-static {p0, p8}, Landroidx/compose/ui/geometry/OffsetKt;->Offset(FF)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic access$RoutePreview$lambda$2(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/RouteState;)V
    .registers 2

    .line 1
    invoke-static {p0, p1}, Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview$lambda$2(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/trip/RouteState;)V

    return-void
.end method
