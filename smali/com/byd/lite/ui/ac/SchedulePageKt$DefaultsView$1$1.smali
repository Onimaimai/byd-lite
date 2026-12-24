.class final Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;
.super Ljava/lang/Object;
.source "SchedulePage.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/ui/ac/SchedulePageKt;->DefaultsView(Lcom/byd/lite/ui/ac/RemoteAcDefaults;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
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
    value = "SMAP\nSchedulePage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchedulePage.kt\ncom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,780:1\n149#2:781\n149#2:782\n149#2:870\n149#2:882\n99#3,3:783\n102#3:814\n106#3:869\n79#4,6:786\n86#4,4:801\n90#4,2:811\n79#4,6:827\n86#4,4:842\n90#4,2:852\n94#4:858\n94#4:868\n368#5,9:792\n377#5:813\n368#5,9:833\n377#5:854\n378#5,2:856\n378#5,2:866\n4034#6,6:805\n4034#6,6:846\n1225#7,6:815\n1225#7,6:860\n1225#7,6:876\n1225#7,6:883\n71#8:821\n69#8,5:822\n74#8:855\n78#8:859\n1557#9:871\n1628#9,3:872\n1#10:875\n*S KotlinDebug\n*F\n+ 1 SchedulePage.kt\ncom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1\n*L\n750#1:781\n754#1:782\n763#1:870\n770#1:882\n752#1:783,3\n752#1:814\n752#1:869\n752#1:786,6\n752#1:801,4\n752#1:811,2\n758#1:827,6\n758#1:842,4\n758#1:852,2\n758#1:858\n752#1:868\n752#1:792,9\n752#1:813\n758#1:833,9\n758#1:854\n758#1:856,2\n752#1:866,2\n752#1:805,6\n758#1:846,6\n757#1:815,6\n761#1:860,6\n769#1:876,6\n776#1:883,6\n758#1:821\n758#1:822,5\n758#1:855\n758#1:859\n766#1:871\n766#1:872,3\n*E\n"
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
.field final synthetic $defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

.field final synthetic $onChange:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/byd/lite/ui/ac/RemoteAcDefaults;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/byd/lite/ui/ac/RemoteAcDefaults;Lkotlin/jvm/functions/Function1;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/ui/ac/RemoteAcDefaults;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/byd/lite/ui/ac/RemoteAcDefaults;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static final invoke$lambda$11$lambda$10(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;I)Lkotlin/Unit;
    .registers 9

    if-nez p2, :cond_4

    const/4 p2, 0x1

    goto :goto_5

    :cond_4
    const/4 p2, 0x2

    :goto_5
    move v3, p2

    const/4 v4, 0x3

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, p1

    .line 776
    invoke-static/range {v0 .. v5}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->copy$default(Lcom/byd/lite/ui/ac/RemoteAcDefaults;IIIILjava/lang/Object;)Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    move-result-object p1

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method static final invoke$lambda$5$lambda$1$lambda$0(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)Lkotlin/Unit;
    .registers 11

    .line 757
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getTempC()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/16 v1, 0x10

    const/16 v2, 0x20

    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v4

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v3, p1

    invoke-static/range {v3 .. v8}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->copy$default(Lcom/byd/lite/ui/ac/RemoteAcDefaults;IIIILjava/lang/Object;)Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    move-result-object p1

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method static final invoke$lambda$5$lambda$4$lambda$3(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)Lkotlin/Unit;
    .registers 11

    .line 761
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getTempC()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    const/16 v1, 0x10

    const/16 v2, 0x20

    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v4

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v3, p1

    invoke-static/range {v3 .. v8}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->copy$default(Lcom/byd/lite/ui/ac/RemoteAcDefaults;IIIILjava/lang/Object;)Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    move-result-object p1

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method static final invoke$lambda$9$lambda$8(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;I)Lkotlin/Unit;
    .registers 9

    .line 769
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->DURATIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getDURATIONS$p()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const/4 v4, 0x5

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x0

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->copy$default(Lcom/byd/lite/ui/ac/RemoteAcDefaults;IIIILjava/lang/Object;)Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    move-result-object p1

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 744
    check-cast p1, Landroidx/compose/foundation/layout/ColumnScope;

    check-cast p2, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V
    .registers 26

    move-object/from16 v0, p0

    move-object/from16 v5, p2

    move/from16 v1, p3

    const-string v2, "$this$SectionCard"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, v1, 0x11

    const/16 v3, 0x10

    if-ne v2, v3, :cond_1e

    .line 745
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v2

    if-nez v2, :cond_1a

    goto :goto_1e

    .line 776
    :cond_1a
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    return-void

    .line 745
    :cond_1e
    :goto_1e
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v2

    if-eqz v2, :cond_2d

    const/4 v2, -0x1

    const-string v3, "com.byd.lite.ui.ac.DefaultsView.<anonymous>.<anonymous> (SchedulePage.kt:744)"

    const v4, 0x4b587969    # 1.4186857E7f

    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 747
    :cond_2d
    sget-object v1, Ltop/yukonga/miuix/kmp/theme/MiuixTheme;->INSTANCE:Ltop/yukonga/miuix/kmp/theme/MiuixTheme;

    const/4 v10, 0x0

    invoke-virtual {v1, v5, v10}, Ltop/yukonga/miuix/kmp/theme/MiuixTheme;->getColorScheme(Landroidx/compose/runtime/Composer;I)Ltop/yukonga/miuix/kmp/theme/Colors;

    move-result-object v1

    invoke-virtual {v1}, Ltop/yukonga/miuix/kmp/theme/Colors;->getOnBackgroundVariant-0d7_KjU()J

    move-result-wide v2

    const/16 v8, 0x186

    const/16 v9, 0x18

    .line 745
    const-string v1, "\u5728 App \u5185\u76f4\u63a5\u70b9\u300c\u8fdc\u7a0b\u5f00\u7a7a\u8c03\u300d\u65f6\u4f7f\u7528\u7684\u53c2\u6570\uff1b\u4fee\u6539\u540e\u7acb\u5373\u751f\u6548\u3002"

    const/16 v4, 0xd

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 v7, p2

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->Label-8V94_ZQ(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
    invoke-static/range {v1 .. v9}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$Label-8V94_ZQ(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    move-object v5, v7

    .line 750
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v1, Landroidx/compose/ui/Modifier;

    const/high16 v2, 0x41400000    # 12.0f

    .line 781
    invoke-static {v2}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v2

    .line 750
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/SizeKt;->height-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    move-result-object v1

    const/4 v11, 0x6

    invoke-static {v1, v5, v11}, Landroidx/compose/foundation/layout/SpacerKt;->Spacer(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V

    .line 751
    const-string v1, "\u7a7a\u8c03\u6e29\u5ea6"

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    invoke-static {v1, v5, v11}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 753
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v1, Landroidx/compose/ui/Modifier;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v12, 0x1

    invoke-static {v1, v2, v12, v3}, Landroidx/compose/foundation/layout/SizeKt;->fillMaxWidth$default(Landroidx/compose/ui/Modifier;FILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    move-result-object v1

    .line 754
    sget-object v2, Landroidx/compose/foundation/layout/Arrangement;->INSTANCE:Landroidx/compose/foundation/layout/Arrangement;

    const/high16 v3, 0x41000000    # 8.0f

    .line 782
    invoke-static {v3}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v3

    .line 754
    invoke-virtual {v2, v3}, Landroidx/compose/foundation/layout/Arrangement;->spacedBy-0680j_4(F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;

    move-result-object v2

    check-cast v2, Landroidx/compose/foundation/layout/Arrangement$Horizontal;

    .line 755
    sget-object v3, Landroidx/compose/ui/Alignment;->Companion:Landroidx/compose/ui/Alignment$Companion;

    invoke-virtual {v3}, Landroidx/compose/ui/Alignment$Companion;->getCenterVertically()Landroidx/compose/ui/Alignment$Vertical;

    move-result-object v3

    .line 752
    iget-object v13, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-object v14, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    const v4, 0x2952b718

    const-string v6, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo"

    .line 783
    invoke-static {v5, v4, v6}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    const/16 v4, 0x36

    .line 784
    invoke-static {v2, v3, v5, v4}, Landroidx/compose/foundation/layout/RowKt;->rowMeasurePolicy(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;

    move-result-object v2

    const v8, -0x4ee9b9da

    .line 786
    const-string v9, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"

    invoke-static {v5, v8, v9}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    .line 787
    invoke-static {v5, v10}, Landroidx/compose/runtime/ComposablesKt;->getCurrentCompositeKeyHash(Landroidx/compose/runtime/Composer;I)I

    move-result v3

    .line 788
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->getCurrentCompositionLocalMap()Landroidx/compose/runtime/CompositionLocalMap;

    move-result-object v4

    .line 789
    invoke-static {v5, v1}, Landroidx/compose/ui/ComposedModifierKt;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    move-result-object v1

    .line 791
    sget-object v6, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v6}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getConstructor()Lkotlin/jvm/functions/Function0;

    move-result-object v6

    const v15, -0x2942ffcf

    .line 792
    const-string v7, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"

    invoke-static {v5, v15, v7}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    .line 793
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->getApplier()Landroidx/compose/runtime/Applier;

    move-result-object v12

    instance-of v12, v12, Landroidx/compose/runtime/Applier;

    if-nez v12, :cond_bd

    invoke-static {}, Landroidx/compose/runtime/ComposablesKt;->invalidApplier()V

    .line 794
    :cond_bd
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->startReusableNode()V

    .line 795
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->getInserting()Z

    move-result v12

    if-eqz v12, :cond_ca

    .line 796
    invoke-interface {v5, v6}, Landroidx/compose/runtime/Composer;->createNode(Lkotlin/jvm/functions/Function0;)V

    goto :goto_cd

    .line 798
    :cond_ca
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->useNode()V

    .line 800
    :goto_cd
    invoke-static {v5}, Landroidx/compose/runtime/Updater;->constructor-impl(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;

    move-result-object v6

    .line 801
    sget-object v12, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v12}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetMeasurePolicy()Lkotlin/jvm/functions/Function2;

    move-result-object v12

    invoke-static {v6, v2, v12}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 802
    sget-object v2, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v2}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetResolvedCompositionLocals()Lkotlin/jvm/functions/Function2;

    move-result-object v2

    invoke-static {v6, v4, v2}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 804
    sget-object v2, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v2}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetCompositeKeyHash()Lkotlin/jvm/functions/Function2;

    move-result-object v2

    .line 806
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->getInserting()Z

    move-result v4

    if-nez v4, :cond_fd

    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v4, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_10b

    .line 807
    :cond_fd
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v6, v4}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 808
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v6, v3, v2}, Landroidx/compose/runtime/Composer;->apply(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 811
    :cond_10b
    sget-object v2, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v2}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetModifier()Lkotlin/jvm/functions/Function2;

    move-result-object v2

    invoke-static {v6, v1, v2}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v1, -0x184f2606

    .line 813
    const-string v2, "C101@5126L9:Row.kt#2w3rfo"

    .line 814
    invoke-static {v5, v1, v2}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    sget-object v1, Landroidx/compose/foundation/layout/RowScopeInstance;->INSTANCE:Landroidx/compose/foundation/layout/RowScopeInstance;

    move-object/from16 v16, v1

    check-cast v16, Landroidx/compose/foundation/layout/RowScope;

    const v1, 0x10e8fa2

    .line 757
    invoke-interface {v5, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {v5, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v1

    invoke-interface {v5, v14}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    .line 815
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_13f

    .line 816
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v1

    if-ne v2, v1, :cond_147

    .line 757
    :cond_13f
    new-instance v2, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$0;

    invoke-direct {v2, v13, v14}, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$0;-><init>(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)V

    .line 818
    invoke-interface {v5, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 757
    :cond_147
    move-object v4, v2

    check-cast v4, Lkotlin/jvm/functions/Function0;

    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/16 v6, 0x36

    move-object v1, v7

    const/4 v7, 0x4

    move-object v2, v1

    const-string v1, "\uff0d"

    move-object v3, v2

    const/4 v2, 0x0

    move-object v12, v3

    const/4 v3, 0x0

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->Chip(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V
    invoke-static/range {v1 .. v7}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$Chip(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V

    .line 758
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    move-object/from16 v17, v1

    check-cast v17, Landroidx/compose/ui/Modifier;

    const/16 v20, 0x2

    const/16 v21, 0x0

    const/high16 v18, 0x3f800000    # 1.0f

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/layout/RowScope;->weight$default(Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/Alignment;->Companion:Landroidx/compose/ui/Alignment$Companion;

    invoke-virtual {v2}, Landroidx/compose/ui/Alignment$Companion;->getCenter()Landroidx/compose/ui/Alignment;

    move-result-object v2

    const v3, 0x2bb5b5d7

    const-string v4, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"

    .line 821
    invoke-static {v5, v3, v4}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    .line 825
    invoke-static {v2, v10}, Landroidx/compose/foundation/layout/BoxKt;->maybeCachedBoxMeasurePolicy(Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;

    move-result-object v2

    .line 827
    invoke-static {v5, v8, v9}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    .line 828
    invoke-static {v5, v10}, Landroidx/compose/runtime/ComposablesKt;->getCurrentCompositeKeyHash(Landroidx/compose/runtime/Composer;I)I

    move-result v3

    .line 829
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->getCurrentCompositionLocalMap()Landroidx/compose/runtime/CompositionLocalMap;

    move-result-object v4

    .line 830
    invoke-static {v5, v1}, Landroidx/compose/ui/ComposedModifierKt;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    move-result-object v1

    .line 832
    sget-object v6, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v6}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getConstructor()Lkotlin/jvm/functions/Function0;

    move-result-object v6

    .line 833
    invoke-static {v5, v15, v12}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    .line 834
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->getApplier()Landroidx/compose/runtime/Applier;

    move-result-object v7

    instance-of v7, v7, Landroidx/compose/runtime/Applier;

    if-nez v7, :cond_1a2

    invoke-static {}, Landroidx/compose/runtime/ComposablesKt;->invalidApplier()V

    .line 835
    :cond_1a2
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->startReusableNode()V

    .line 836
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->getInserting()Z

    move-result v7

    if-eqz v7, :cond_1af

    .line 837
    invoke-interface {v5, v6}, Landroidx/compose/runtime/Composer;->createNode(Lkotlin/jvm/functions/Function0;)V

    goto :goto_1b2

    .line 839
    :cond_1af
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->useNode()V

    .line 841
    :goto_1b2
    invoke-static {v5}, Landroidx/compose/runtime/Updater;->constructor-impl(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;

    move-result-object v6

    .line 842
    sget-object v7, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v7}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetMeasurePolicy()Lkotlin/jvm/functions/Function2;

    move-result-object v7

    invoke-static {v6, v2, v7}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 843
    sget-object v2, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v2}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetResolvedCompositionLocals()Lkotlin/jvm/functions/Function2;

    move-result-object v2

    invoke-static {v6, v4, v2}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 845
    sget-object v2, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v2}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetCompositeKeyHash()Lkotlin/jvm/functions/Function2;

    move-result-object v2

    .line 847
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->getInserting()Z

    move-result v4

    if-nez v4, :cond_1e2

    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1f0

    .line 848
    :cond_1e2
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v6, v4}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 849
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v6, v3, v2}, Landroidx/compose/runtime/Composer;->apply(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 852
    :cond_1f0
    sget-object v2, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v2}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetModifier()Lkotlin/jvm/functions/Function2;

    move-result-object v2

    invoke-static {v6, v1, v2}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v1, -0x7ff519f7    # -1.000876E-39f

    .line 854
    const-string v2, "C73@3429L9:Box.kt#2w3rfo"

    .line 855
    invoke-static {v5, v1, v2}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    sget-object v1, Landroidx/compose/foundation/layout/BoxScopeInstance;->INSTANCE:Landroidx/compose/foundation/layout/BoxScopeInstance;

    check-cast v1, Landroidx/compose/foundation/layout/BoxScope;

    .line 759
    invoke-virtual {v14}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getTempC()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " \u00b0C"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Ltop/yukonga/miuix/kmp/theme/MiuixTheme;->INSTANCE:Ltop/yukonga/miuix/kmp/theme/MiuixTheme;

    invoke-virtual {v2, v5, v10}, Ltop/yukonga/miuix/kmp/theme/MiuixTheme;->getColorScheme(Landroidx/compose/runtime/Composer;I)Ltop/yukonga/miuix/kmp/theme/Colors;

    move-result-object v2

    invoke-virtual {v2}, Ltop/yukonga/miuix/kmp/theme/Colors;->getOnBackground-0d7_KjU()J

    move-result-wide v2

    const/16 v8, 0xd80

    const/16 v9, 0x10

    const/16 v4, 0x14

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object/from16 v7, p2

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->Label-8V94_ZQ(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
    invoke-static/range {v1 .. v9}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$Label-8V94_ZQ(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    move-object v5, v7

    .line 855
    invoke-static {v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 856
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->endNode()V

    .line 833
    invoke-static {v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 827
    invoke-static {v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 821
    invoke-static {v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    const v1, 0x10eb6e2

    .line 761
    invoke-interface {v5, v1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    invoke-interface {v5, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v1

    invoke-interface {v5, v14}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    .line 860
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_25e

    .line 861
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v1

    if-ne v2, v1, :cond_266

    .line 761
    :cond_25e
    new-instance v2, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$1;

    invoke-direct {v2, v13, v14}, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)V

    .line 863
    invoke-interface {v5, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 761
    :cond_266
    move-object v4, v2

    check-cast v4, Lkotlin/jvm/functions/Function0;

    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/16 v6, 0x36

    const/4 v7, 0x4

    const-string v1, "\uff0b"

    const/4 v2, 0x0

    const/4 v3, 0x0

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->Chip(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V
    invoke-static/range {v1 .. v7}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$Chip(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V

    .line 814
    invoke-static {v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 866
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->endNode()V

    .line 792
    invoke-static {v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 786
    invoke-static {v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 783
    invoke-static {v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 763
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v1, Landroidx/compose/ui/Modifier;

    const/high16 v7, 0x41600000    # 14.0f

    .line 870
    invoke-static {v7}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v2

    .line 763
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/SizeKt;->height-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    move-result-object v1

    invoke-static {v1, v5, v11}, Landroidx/compose/foundation/layout/SpacerKt;->Spacer(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V

    .line 764
    const-string v1, "\u5f00\u542f\u65f6\u957f"

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    invoke-static {v1, v5, v11}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 766
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->DURATIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getDURATIONS$p()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 871
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v2, Ljava/util/Collection;

    .line 872
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2b2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2d7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 873
    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    .line 766
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " \u5206"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 873
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2b2

    .line 874
    :cond_2d7
    move-object v1, v2

    check-cast v1, Ljava/util/List;

    .line 767
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->DURATIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getDURATIONS$p()Ljava/util/List;

    move-result-object v2

    iget-object v3, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    invoke-virtual {v3}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getDurationMin()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v2

    if-gez v2, :cond_2ef

    move v2, v10

    :cond_2ef
    const v3, 0x74dadf9

    .line 768
    invoke-interface {v5, v3}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object v3, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-interface {v5, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v3

    iget-object v4, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    invoke-interface {v5, v4}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    .line 769
    iget-object v4, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-object v6, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    .line 876
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v8

    if-nez v3, :cond_314

    .line 877
    sget-object v3, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v3

    if-ne v8, v3, :cond_31c

    .line 769
    :cond_314
    new-instance v8, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$2;

    invoke-direct {v8, v4, v6}, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$2;-><init>(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)V

    .line 879
    invoke-interface {v5, v8}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 769
    :cond_31c
    move-object v4, v8

    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/16 v6, 0x180

    const/4 v3, 0x5

    .line 765
    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    invoke-static/range {v1 .. v6}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    .line 770
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v1, Landroidx/compose/ui/Modifier;

    .line 882
    invoke-static {v7}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v2

    .line 770
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/SizeKt;->height-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    move-result-object v1

    invoke-static {v1, v5, v11}, Landroidx/compose/foundation/layout/SpacerKt;->Spacer(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V

    .line 771
    const-string v1, "\u5faa\u73af\u6a21\u5f0f"

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    invoke-static {v1, v5, v11}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 773
    const-string v1, "\u5916\u5faa\u73af"

    const-string v2, "\u5185\u5faa\u73af"

    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 774
    iget-object v2, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    invoke-virtual {v2}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getCycleMode()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_352

    goto :goto_353

    :cond_352
    move v10, v3

    :goto_353
    const v2, 0x74dd1ff

    .line 775
    invoke-interface {v5, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object v2, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-interface {v5, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    invoke-interface {v5, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    .line 776
    iget-object v3, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-object v0, v0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    .line 883
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_378

    .line 884
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v2

    if-ne v4, v2, :cond_380

    .line 776
    :cond_378
    new-instance v4, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$3;

    invoke-direct {v4, v3, v0}, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$3;-><init>(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)V

    .line 886
    invoke-interface {v5, v4}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 776
    :cond_380
    move-object v3, v4

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/16 v5, 0x186

    const/4 v2, 0x2

    move-object/from16 v4, p2

    move-object v0, v1

    move v1, v10

    .line 772
    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    invoke-static/range {v0 .. v5}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_399

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_399
    return-void
.end method
