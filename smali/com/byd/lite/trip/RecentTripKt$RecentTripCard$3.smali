.class final Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;
.super Ljava/lang/Object;
.source "RecentTrip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/trip/RecentTripKt;->RecentTripCard(Landroidx/compose/runtime/Composer;I)V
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
    value = "SMAP\nRecentTrip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentTrip.kt\ncom/byd/lite/trip/RecentTripKt$RecentTripCard$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,200:1\n1#2:201\n1225#3,6:202\n1225#3,6:208\n81#4:214\n107#4,2:215\n*S KotlinDebug\n*F\n+ 1 RecentTrip.kt\ncom/byd/lite/trip/RecentTripKt$RecentTripCard$3\n*L\n130#1:202,6\n131#1:208,6\n130#1:214\n130#1:215,2\n*E\n"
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
.field final synthetic $activityContext:Landroid/content/Context;

.field final synthetic $context:Landroid/content/Context;

.field final synthetic $revision:I

.field final synthetic $scope:Lkotlinx/coroutines/CoroutineScope;

.field final synthetic $source:Lcom/byd/lite/trip/RecentTripProvider;

.field final synthetic $ui$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/byd/lite/trip/TripUi;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/byd/lite/trip/RecentTripProvider;ILandroidx/compose/runtime/MutableState;Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Landroid/content/Context;)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/trip/RecentTripProvider;",
            "I",
            "Landroidx/compose/runtime/MutableState<",
            "Lcom/byd/lite/trip/TripUi;",
            ">;",
            "Landroid/content/Context;",
            "Lkotlinx/coroutines/CoroutineScope;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iput p2, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$revision:I

    iput-object p3, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$ui$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p4, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$activityContext:Landroid/content/Context;

    iput-object p5, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$scope:Lkotlinx/coroutines/CoroutineScope;

    iput-object p6, p0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$context:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$3(Landroidx/compose/runtime/MutableState;J)V
    .registers 3

    .line 120
    invoke-static {p0, p1, p2}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->invoke$lambda$3(Landroidx/compose/runtime/MutableState;J)V

    return-void
.end method

.method private static final invoke$lambda$2(Landroidx/compose/runtime/MutableState;)J
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Long;",
            ">;)J"
        }
    .end annotation

    .line 130
    check-cast p0, Landroidx/compose/runtime/State;

    .line 214
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    return-wide v0
.end method

.method private static final invoke$lambda$3(Landroidx/compose/runtime/MutableState;J)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Long;",
            ">;J)V"
        }
    .end annotation

    .line 130
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    .line 215
    invoke-interface {p0, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 120
    check-cast p1, Landroidx/compose/foundation/layout/ColumnScope;

    check-cast p2, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V
    .registers 23

    move-object/from16 v0, p0

    move-object/from16 v8, p2

    move/from16 v1, p3

    const-string v2, "$this$SectionCard"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, v1, 0x11

    const/16 v3, 0x10

    if-ne v2, v3, :cond_1e

    .line 121
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v2

    if-nez v2, :cond_1a

    goto :goto_1e

    .line 195
    :cond_1a
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    return-void

    .line 121
    :cond_1e
    :goto_1e
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v2

    if-eqz v2, :cond_2d

    const/4 v2, -0x1

    const-string v3, "com.byd.lite.trip.RecentTripCard.<anonymous> (RecentTrip.kt:120)"

    const v4, 0x4c4b2fe4    # 5.326427E7f

    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    :cond_2d
    const-string v1, "\u6700\u8fd1\u884c\u7a0b"

    const/4 v2, 0x6

    const/4 v11, 0x0

    const/4 v12, 0x2

    invoke-static {v1, v11, v8, v2, v12}, Lcom/byd/lite/ui/components/ComponentsKt;->CardTitle(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    .line 122
    sget-object v1, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-virtual {v1}, Lcom/byd/lite/trip/TripCloud;->getSessionMessage$main()Ljava/lang/String;

    move-result-object v2

    const v1, -0x10ee1381

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    if-nez v2, :cond_44

    goto :goto_53

    :cond_44
    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "\u63d0\u793a"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :goto_53
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 123
    iget-object v1, v0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$ui$delegate:Landroidx/compose/runtime/MutableState;

    # invokes: Lcom/byd/lite/trip/RecentTripKt;->RecentTripCard$lambda$2(Landroidx/compose/runtime/MutableState;)Lcom/byd/lite/trip/TripUi;
    invoke-static {v1}, Lcom/byd/lite/trip/RecentTripKt;->access$RecentTripCard$lambda$2(Landroidx/compose/runtime/MutableState;)Lcom/byd/lite/trip/TripUi;

    move-result-object v1

    .line 124
    sget-object v2, Lcom/byd/lite/trip/TripUi$Unavailable;->INSTANCE:Lcom/byd/lite/trip/TripUi$Unavailable;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v13, 0x1

    if-eqz v2, :cond_80

    const v1, -0x10ee0802

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v9, 0x36

    const/16 v10, 0x3c

    const-string v1, "\u72b6\u6001"

    const-string v2, "\u8bf7\u767b\u5f55\u884c\u7a0b\u4e91\u7aef"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto/16 :goto_4b6

    .line 125
    :cond_80
    sget-object v2, Lcom/byd/lite/trip/TripUi$Loading;->INSTANCE:Lcom/byd/lite/trip/TripUi$Loading;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a3

    const v1, -0x10ee0125

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v9, 0x36

    const/16 v10, 0x3c

    const-string v1, "\u72b6\u6001"

    const-string v2, "\u6b63\u5728\u52a0\u8f7d"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto/16 :goto_4b6

    .line 126
    :cond_a3
    sget-object v2, Lcom/byd/lite/trip/TripUi$Empty;->INSTANCE:Lcom/byd/lite/trip/TripUi$Empty;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c6

    const v1, -0x10edfae5

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v9, 0x36

    const/16 v10, 0x3c

    const-string v1, "\u72b6\u6001"

    const-string v2, "\u6682\u65e0\u884c\u7a0b"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto/16 :goto_4b6

    .line 127
    :cond_c6
    sget-object v2, Lcom/byd/lite/trip/TripUi$Failed;->INSTANCE:Lcom/byd/lite/trip/TripUi$Failed;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_e9

    const v1, -0x10edf47c

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v9, 0x36

    const/16 v10, 0x3c

    const-string v1, "\u72b6\u6001"

    const-string v2, "\u52a0\u8f7d\u5931\u8d25\uff0c\u8bf7\u5237\u65b0\u6216\u91cd\u65b0\u767b\u5f55"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto/16 :goto_4b6

    .line 128
    :cond_e9
    instance-of v2, v1, Lcom/byd/lite/trip/TripUi$Ready;

    if-eqz v2, :cond_4ec

    const v2, -0xcce870b

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 129
    check-cast v1, Lcom/byd/lite/trip/TripUi$Ready;

    invoke-virtual {v1}, Lcom/byd/lite/trip/TripUi$Ready;->getTrip()Lcom/byd/lite/trip/RecentTrip;

    move-result-object v14

    const v1, -0x10ede4a0

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 130
    invoke-interface {v8, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v1

    .line 202
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_111

    .line 203
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v1

    if-ne v2, v1, :cond_120

    .line 130
    :cond_111
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-static {v1, v11, v12, v11}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v2

    .line 205
    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 130
    :cond_120
    move-object v12, v2

    check-cast v12, Landroidx/compose/runtime/MutableState;

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const v1, -0x10edd8cd

    .line 131
    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {v8, v14}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v1

    invoke-interface {v8, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    .line 208
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_143

    .line 209
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v1

    if-ne v2, v1, :cond_14e

    .line 131
    :cond_143
    new-instance v1, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3$2$1;

    invoke-direct {v1, v14, v12, v11}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3$2$1;-><init>(Lcom/byd/lite/trip/RecentTrip;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    move-object v2, v1

    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 211
    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 131
    :cond_14e
    check-cast v2, Lkotlin/jvm/functions/Function2;

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/4 v15, 0x0

    invoke-static {v14, v2, v8, v15}, Landroidx/compose/runtime/EffectsKt;->LaunchedEffect(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V

    .line 134
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getStartedAtMs()Ljava/lang/Long;

    move-result-object v1

    const-wide/16 v16, 0x0

    if-eqz v1, :cond_16b

    move-object v2, v1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    cmp-long v2, v2, v16

    if-lez v2, :cond_16b

    goto :goto_16c

    :cond_16b
    move-object v1, v11

    :goto_16c
    const v2, -0x10edc519    # -4.525602E28f

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    if-nez v1, :cond_175

    goto :goto_18e

    :cond_175
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    # invokes: Lcom/byd/lite/trip/RecentTripKt;->time(J)Ljava/lang/String;
    invoke-static {v1, v2}, Lcom/byd/lite/trip/RecentTripKt;->access$time(J)Ljava/lang/String;

    move-result-object v2

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "\u51fa\u53d1\u65f6\u95f4"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :goto_18e
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 135
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getOngoing()Z

    move-result v1

    if-eqz v1, :cond_1b2

    const v1, -0x10edbd04

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v9, 0x36

    const/16 v10, 0x3c

    const-string v1, "\u884c\u7a0b\u72b6\u6001"

    const-string v2, "\u8fdb\u884c\u4e2d"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto/16 :goto_244

    :cond_1b2
    const v1, -0xcc91902

    .line 136
    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 137
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getEndedAtMs()Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_1ca

    move-object v2, v1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    cmp-long v2, v2, v16

    if-lez v2, :cond_1ca

    goto :goto_1cb

    :cond_1ca
    move-object v1, v11

    :goto_1cb
    const v2, -0x10edb0b9

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    if-nez v1, :cond_1d4

    goto :goto_1ed

    :cond_1d4
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    # invokes: Lcom/byd/lite/trip/RecentTripKt;->time(J)Ljava/lang/String;
    invoke-static {v1, v2}, Lcom/byd/lite/trip/RecentTripKt;->access$time(J)Ljava/lang/String;

    move-result-object v2

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "\u7ed3\u675f\u65f6\u95f4"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :goto_1ed
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 138
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getEndReason()Ljava/lang/String;

    move-result-object v1

    .line 139
    const-string v2, "lock"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_216

    const v1, -0x10eda324

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v9, 0x36

    const/16 v10, 0x3c

    const-string v1, "\u7ed3\u675f\u72b6\u6001"

    const-string v2, "\u5df2\u9501\u8f66"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto :goto_241

    .line 140
    :cond_216
    const-string v2, "timeout"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_238

    const v1, -0x10ed9ba3

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v9, 0x36

    const/16 v10, 0x3c

    const-string v1, "\u7ed3\u675f\u72b6\u6001"

    const-string v2, "\u8d85\u65f6\u7ed3\u675f"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto :goto_241

    :cond_238
    const v1, -0xcc52d24

    .line 141
    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 136
    :goto_241
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 143
    :goto_244
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getOngoing()Z

    move-result v1

    if-eqz v1, :cond_27e

    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getStartedAtMs()Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_27e

    invoke-static {v12}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->invoke$lambda$2(Landroidx/compose/runtime/MutableState;)J

    move-result-wide v1

    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getStartedAtMs()Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    cmp-long v1, v1, v3

    if-ltz v1, :cond_27e

    .line 144
    invoke-static {v12}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->invoke$lambda$2(Landroidx/compose/runtime/MutableState;)J

    move-result-wide v1

    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getStartedAtMs()Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    sub-long/2addr v1, v3

    const-wide/32 v3, 0xea60

    div-long/2addr v1, v3

    const-wide/32 v3, 0x7fffffff

    invoke-static {v1, v2, v3, v4}, Lkotlin/ranges/RangesKt;->coerceAtMost(JJ)J

    move-result-wide v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_282

    .line 145
    :cond_27e
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getDurationMinutes()Ljava/lang/Integer;

    move-result-object v1

    :goto_282
    if-eqz v1, :cond_28e

    .line 146
    move-object v2, v1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    if-ltz v2, :cond_28e

    goto :goto_28f

    :cond_28e
    move-object v1, v11

    :goto_28f
    const v2, -0x10ed7026

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    if-nez v1, :cond_298

    goto :goto_2d9

    :cond_298
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    const/16 v2, 0x3c

    if-ge v1, v2, :cond_2ad

    .line 147
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " \u5206\u949f"

    goto :goto_2c2

    :cond_2ad
    div-int/lit8 v3, v1, 0x3c

    rem-int/2addr v1, v2

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " \u5c0f\u65f6 "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " \u5206"

    :goto_2c2
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    move-object v2, v1

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "\u65f6\u957f"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    .line 146
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :goto_2d9
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 149
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getDistanceKm()Ljava/lang/Double;

    move-result-object v1

    const-wide/16 v16, 0x0

    if-eqz v1, :cond_2fc

    move-object v2, v1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v4

    if-nez v4, :cond_2fc

    invoke-static {v2, v3}, Ljava/lang/Double;->isNaN(D)Z

    move-result v4

    if-nez v4, :cond_2fc

    cmpl-double v2, v2, v16

    if-ltz v2, :cond_2fc

    goto :goto_2fd

    :cond_2fc
    move-object v1, v11

    :goto_2fd
    const v2, -0x10ed5952

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const-string v12, "format(...)"

    if-nez v1, :cond_308

    goto :goto_338

    :cond_308
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v1

    sget-object v3, Lkotlin/jvm/internal/StringCompanionObject;->INSTANCE:Lkotlin/jvm/internal/StringCompanionObject;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v3

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    const-string v2, "%.2f km"

    invoke-static {v3, v2, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "\u91cc\u7a0b"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :goto_338
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 150
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getEstimate()Lcom/byd/lite/trip/RangeEstimator$Result;

    move-result-object v1

    .line 151
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getAvgKwhPer100Km()Ljava/lang/Double;

    move-result-object v18

    if-eqz v1, :cond_3ca

    const v2, -0xcbae053

    .line 152
    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 153
    iget v1, v1, Lcom/byd/lite/trip/RangeEstimator$Result;->socDropPercentPoints:I

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "%"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "\u8017\u7535\u767e\u5206\u6bd4"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    .line 154
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getEstimatedRemainingKm()Ljava/lang/Double;

    move-result-object v1

    .line 155
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getCurrentSoc()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v1, :cond_3ad

    .line 156
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    cmpl-double v3, v3, v16

    if-lez v3, :cond_3ad

    if-eqz v2, :cond_3ad

    const v2, -0xcb7503f    # -1.5900026E31f

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 157
    sget-object v2, Lkotlin/jvm/internal/StringCompanionObject;->INSTANCE:Lkotlin/jvm/internal/StringCompanionObject;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    const-string v3, "%.0f km"

    invoke-static {v2, v3, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "\u9884\u8ba1\u5269\u4f59\u91cc\u7a0b"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    .line 156
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto :goto_3c6

    :cond_3ad
    const v1, -0xcb562ca

    .line 158
    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v9, 0x36

    const/16 v10, 0x3c

    .line 159
    const-string v1, "\u9884\u8ba1\u5269\u4f59\u91cc\u7a0b"

    const-string v2, "\u2014"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    .line 158
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 152
    :goto_3c6
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto :goto_3ec

    :cond_3ca
    const v1, -0xcb3f26c

    .line 161
    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const/16 v9, 0x36

    const/16 v10, 0x3c

    .line 162
    const-string v1, "\u8017\u7535\u767e\u5206\u6bd4"

    const-string v2, "\u2014"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    .line 163
    const-string v1, "\u9884\u8ba1\u5269\u4f59\u91cc\u7a0b"

    const-string v2, "\u2014"

    move-object/from16 v8, p2

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    .line 161
    invoke-interface/range {p2 .. p2}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    :goto_3ec
    if-eqz v18, :cond_406

    .line 165
    sget-object v1, Lkotlin/jvm/internal/StringCompanionObject;->INSTANCE:Lkotlin/jvm/internal/StringCompanionObject;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v1

    filled-new-array/range {v18 .. v18}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    const-string v3, "%.1f kWh/100km"

    invoke-static {v1, v3, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_408

    :cond_406
    const-string v1, "\u2014"

    :goto_408
    move-object v2, v1

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "50km\u5e73\u5747\u7535\u8017"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v8, p2

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    .line 166
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getMaxSpeed()Ljava/lang/Double;

    move-result-object v1

    if-eqz v1, :cond_436

    move-object v2, v1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v4

    if-nez v4, :cond_436

    invoke-static {v2, v3}, Ljava/lang/Double;->isNaN(D)Z

    move-result v4

    if-nez v4, :cond_436

    cmpl-double v2, v2, v16

    if-ltz v2, :cond_436

    goto :goto_437

    :cond_436
    move-object v1, v11

    :goto_437
    const v2, -0x10ece3a9

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    if-nez v1, :cond_440

    goto :goto_46a

    :cond_440
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Math;->round(D)J

    move-result-wide v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, " km/h"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "\u6700\u9ad8\u901f\u5ea6"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :goto_46a
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const v1, -0x10ecdb0c

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 167
    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getStartedAtMs()Ljava/lang/Long;

    move-result-object v1

    if-nez v1, :cond_49b

    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getEndedAtMs()Ljava/lang/Long;

    move-result-object v1

    if-nez v1, :cond_49b

    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getDistanceKm()Ljava/lang/Double;

    move-result-object v1

    if-nez v1, :cond_49b

    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getPointCount()Ljava/lang/Integer;

    move-result-object v1

    if-nez v1, :cond_49b

    const/16 v9, 0x36

    const/16 v10, 0x3c

    .line 168
    const-string v1, "\u72b6\u6001"

    const-string v2, "\u884c\u7a0b\u8be6\u60c5\u4e0d\u53ef\u7528"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    :cond_49b
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 169
    iget-object v1, v0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    if-eqz v1, :cond_4b3

    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getTripId()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_4b3

    iget-object v1, v0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iget v2, v0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$revision:I

    invoke-virtual {v14}, Lcom/byd/lite/trip/RecentTrip;->getTripId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v2, v3, v8, v15}, Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview(Lcom/byd/lite/trip/RecentTripProvider;ILjava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 128
    :cond_4b3
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 174
    :goto_4b6
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v1, Landroidx/compose/ui/Modifier;

    const/4 v2, 0x0

    invoke-static {v1, v2, v13, v11}, Landroidx/compose/foundation/layout/SizeKt;->fillMaxWidth$default(Landroidx/compose/ui/Modifier;FILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    move-result-object v1

    new-instance v2, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3$13;

    iget-object v3, v0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$source:Lcom/byd/lite/trip/RecentTripProvider;

    iget-object v4, v0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$activityContext:Landroid/content/Context;

    iget-object v5, v0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$scope:Lkotlinx/coroutines/CoroutineScope;

    iget-object v0, v0, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3;->$context:Landroid/content/Context;

    invoke-direct {v2, v3, v4, v5, v0}, Lcom/byd/lite/trip/RecentTripKt$RecentTripCard$3$13;-><init>(Lcom/byd/lite/trip/RecentTripProvider;Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Landroid/content/Context;)V

    const/16 v0, 0x36

    const v3, -0x379d5cb2

    invoke-static {v3, v13, v2, v8, v0}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lkotlin/jvm/functions/Function3;

    const/16 v5, 0xc06

    const/4 v6, 0x6

    move-object v0, v1

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v4, v8

    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/layout/BoxWithConstraintsKt;->BoxWithConstraints(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_4eb

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_4eb
    return-void

    :cond_4ec
    const v0, -0x10ee04b5

    .line 123
    invoke-interface {v8, v0}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method
