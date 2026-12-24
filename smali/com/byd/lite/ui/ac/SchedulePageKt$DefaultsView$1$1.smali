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
    value = "SMAP\nSchedulePage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchedulePage.kt\ncom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,752:1\n149#2:753\n149#2:765\n1557#3:754\n1628#3,3:755\n1#4:758\n1225#5,6:759\n1225#5,6:766\n*S KotlinDebug\n*F\n+ 1 SchedulePage.kt\ncom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1\n*L\n735#1:753\n742#1:765\n738#1:754\n738#1:755,3\n741#1:759,6\n748#1:766,6\n*E\n"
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

.method static final invoke$lambda$3$lambda$2(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;I)Lkotlin/Unit;
    .registers 9

    .line 741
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

.method static final invoke$lambda$5$lambda$4(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;I)Lkotlin/Unit;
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

    .line 748
    invoke-static/range {v0 .. v5}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->copy$default(Lcom/byd/lite/ui/ac/RemoteAcDefaults;IIIILjava/lang/Object;)Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    move-result-object p1

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 729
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
    .registers 15

    const-string v2, "$this$SectionCard"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p3, 0x11

    const/16 v3, 0x10

    if-ne v2, v3, :cond_16

    .line 730
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v2

    if-nez v2, :cond_12

    goto :goto_16

    .line 748
    :cond_12
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    return-void

    .line 730
    :cond_16
    :goto_16
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v2

    if-eqz v2, :cond_25

    const/4 v2, -0x1

    const-string v3, "com.byd.lite.ui.ac.DefaultsView.<anonymous>.<anonymous> (SchedulePage.kt:729)"

    const v5, 0x4b587969    # 1.4186857E7f

    invoke-static {v5, p3, v2, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 732
    :cond_25
    sget-object v1, Ltop/yukonga/miuix/kmp/theme/MiuixTheme;->INSTANCE:Ltop/yukonga/miuix/kmp/theme/MiuixTheme;

    const/4 v10, 0x0

    invoke-virtual {v1, p2, v10}, Ltop/yukonga/miuix/kmp/theme/MiuixTheme;->getColorScheme(Landroidx/compose/runtime/Composer;I)Ltop/yukonga/miuix/kmp/theme/Colors;

    move-result-object v1

    invoke-virtual {v1}, Ltop/yukonga/miuix/kmp/theme/Colors;->getOnBackgroundVariant-0d7_KjU()J

    move-result-wide v2

    const/16 v8, 0x186

    const/16 v9, 0x18

    .line 730
    const-string v1, "\u5728 App \u5185\u76f4\u63a5\u70b9\u300c\u8fdc\u7a0b\u5f00\u7a7a\u8c03\u300d\u65f6\u4f7f\u7528\u7684\u53c2\u6570\uff1b\u4fee\u6539\u540e\u7acb\u5373\u751f\u6548\u3002"

    const/16 v4, 0xd

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v7, p2

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->Label-8V94_ZQ(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
    invoke-static/range {v1 .. v9}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$Label-8V94_ZQ(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    .line 735
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v1, Landroidx/compose/ui/Modifier;

    const/high16 v2, 0x41400000    # 12.0f

    .line 753
    invoke-static {v2}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v2

    .line 735
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/SizeKt;->height-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    move-result-object v1

    const/4 v7, 0x6

    invoke-static {v1, p2, v7}, Landroidx/compose/foundation/layout/SpacerKt;->Spacer(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V

    .line 736
    const-string v1, "\u5f00\u542f\u65f6\u957f"

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    invoke-static {v1, p2, v7}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 738
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->DURATIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getDURATIONS$p()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 754
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v2, Ljava/util/Collection;

    .line 755
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_6c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_91

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 756
    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    .line 738
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " \u5206"

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 756
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_6c

    .line 757
    :cond_91
    move-object v1, v2

    check-cast v1, Ljava/util/List;

    .line 739
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->DURATIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getDURATIONS$p()Ljava/util/List;

    move-result-object v2

    iget-object v3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    invoke-virtual {v3}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getDurationMin()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v2

    if-gez v2, :cond_a9

    move v2, v10

    :cond_a9
    const v3, 0x74cead9

    .line 740
    invoke-interface {p2, v3}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object v3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v3

    iget-object v5, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    invoke-interface {p2, v5}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    .line 741
    iget-object v5, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    .line 759
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v8

    if-nez v3, :cond_ce

    .line 760
    sget-object v3, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v3

    if-ne v8, v3, :cond_d6

    .line 741
    :cond_ce
    new-instance v8, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$0;

    invoke-direct {v8, v5, v6}, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$0;-><init>(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)V

    .line 762
    invoke-interface {p2, v8}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 741
    :cond_d6
    check-cast v8, Lkotlin/jvm/functions/Function1;

    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/16 v6, 0x180

    const/4 v3, 0x5

    move-object v5, p2

    move-object v4, v8

    .line 737
    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    invoke-static/range {v1 .. v6}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    .line 742
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v1, Landroidx/compose/ui/Modifier;

    const/high16 v2, 0x41600000    # 14.0f

    .line 765
    invoke-static {v2}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v2

    .line 742
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/SizeKt;->height-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    move-result-object v1

    invoke-static {v1, p2, v7}, Landroidx/compose/foundation/layout/SpacerKt;->Spacer(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V

    .line 743
    const-string v1, "\u5faa\u73af\u6a21\u5f0f"

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    invoke-static {v1, p2, v7}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 745
    const-string v1, "\u5916\u5faa\u73af"

    const-string v2, "\u5185\u5faa\u73af"

    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 746
    iget-object v2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    invoke-virtual {v2}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getCycleMode()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_10f

    goto :goto_110

    :cond_10f
    move v10, v3

    :goto_110
    const v2, 0x74d0edf

    .line 747
    invoke-interface {p2, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object v2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    invoke-interface {p2, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    .line 748
    iget-object v3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->$defaults:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    .line 766
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_135

    .line 767
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v2

    if-ne v5, v2, :cond_13d

    .line 748
    :cond_135
    new-instance v5, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$1;

    invoke-direct {v5, v3, v0}, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)V

    .line 769
    invoke-interface {p2, v5}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 748
    :cond_13d
    move-object v3, v5

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/16 v5, 0x186

    const/4 v2, 0x2

    move-object v4, p2

    move-object v0, v1

    move v1, v10

    .line 744
    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    invoke-static/range {v0 .. v5}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_155

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_155
    return-void
.end method
