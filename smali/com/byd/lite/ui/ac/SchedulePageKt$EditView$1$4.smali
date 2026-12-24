.class final Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;
.super Ljava/lang/Object;
.source "SchedulePage.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/ui/ac/SchedulePageKt;->EditView(Lcom/byd/lite/ui/ac/AcItem;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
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
    value = "SMAP\nSchedulePage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchedulePage.kt\ncom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,752:1\n1557#2:753\n1628#2,3:754\n1#3:757\n1225#4,6:758\n1225#4,6:765\n149#5:764\n*S KotlinDebug\n*F\n+ 1 SchedulePage.kt\ncom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4\n*L\n680#1:753\n680#1:754,3\n683#1:758,6\n690#1:765,6\n684#1:764\n*E\n"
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
.field final synthetic $d:Lcom/byd/lite/ui/ac/AcItem;

.field final synthetic $onChange:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/byd/lite/ui/ac/AcItem;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/byd/lite/ui/ac/AcItem;Lkotlin/jvm/functions/Function1;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/ui/ac/AcItem;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/byd/lite/ui/ac/AcItem;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$d:Lcom/byd/lite/ui/ac/AcItem;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static final invoke$lambda$3$lambda$2(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/AcItem;I)Lkotlin/Unit;
    .registers 18

    .line 683
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->DURATIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getDURATIONS$p()Ljava/util/List;

    move-result-object v0

    move/from16 v1, p2

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v9

    const/16 v13, 0x77f

    const/4 v14, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v14}, Lcom/byd/lite/ui/ac/AcItem;->copy$default(Lcom/byd/lite/ui/ac/AcItem;IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILjava/lang/Object;)Lcom/byd/lite/ui/ac/AcItem;

    move-result-object v0

    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method static final invoke$lambda$5$lambda$4(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/AcItem;I)Lkotlin/Unit;
    .registers 18

    if-nez p2, :cond_4

    const/4 v0, 0x1

    goto :goto_5

    :cond_4
    const/4 v0, 0x2

    :goto_5
    move v11, v0

    const/16 v13, 0x5ff

    const/4 v14, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    move-object/from16 v1, p1

    .line 690
    invoke-static/range {v1 .. v14}, Lcom/byd/lite/ui/ac/AcItem;->copy$default(Lcom/byd/lite/ui/ac/AcItem;IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILjava/lang/Object;)Lcom/byd/lite/ui/ac/AcItem;

    move-result-object v0

    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 677
    check-cast p1, Landroidx/compose/foundation/layout/ColumnScope;

    check-cast p2, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V
    .registers 14

    const-string v2, "$this$SectionCard"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p3, 0x11

    const/16 v3, 0x10

    if-ne v2, v3, :cond_16

    .line 678
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v2

    if-nez v2, :cond_12

    goto :goto_16

    .line 690
    :cond_12
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    return-void

    .line 678
    :cond_16
    :goto_16
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v2

    if-eqz v2, :cond_25

    const/4 v2, -0x1

    const-string v3, "com.byd.lite.ui.ac.EditView.<anonymous>.<anonymous> (SchedulePage.kt:677)"

    const v5, -0x63020a44

    invoke-static {v5, p3, v2, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    :cond_25
    const-string v1, "\u5f00\u542f\u65f6\u957f"

    const/4 v7, 0x6

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    invoke-static {v1, p2, v7}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 680
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->DURATIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getDURATIONS$p()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 753
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v2, Ljava/util/Collection;

    .line 754
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_42
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_67

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 755
    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    .line 680
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " \u5206"

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 755
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_42

    .line 756
    :cond_67
    move-object v1, v2

    check-cast v1, Ljava/util/List;

    .line 681
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->DURATIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getDURATIONS$p()Ljava/util/List;

    move-result-object v2

    iget-object v3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$d:Lcom/byd/lite/ui/ac/AcItem;

    invoke-virtual {v3}, Lcom/byd/lite/ui/ac/AcItem;->getDurationMin()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v2

    const/4 v8, 0x0

    if-gez v2, :cond_80

    move v2, v8

    :cond_80
    const v3, -0x3d670656

    .line 682
    invoke-interface {p2, v3}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object v3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v3

    iget-object v5, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$d:Lcom/byd/lite/ui/ac/AcItem;

    invoke-interface {p2, v5}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    .line 683
    iget-object v5, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$d:Lcom/byd/lite/ui/ac/AcItem;

    .line 758
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v9

    if-nez v3, :cond_a5

    .line 759
    sget-object v3, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v3

    if-ne v9, v3, :cond_ad

    .line 683
    :cond_a5
    new-instance v9, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4$0;

    invoke-direct {v9, v5, v6}, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4$0;-><init>(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/AcItem;)V

    .line 761
    invoke-interface {p2, v9}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 683
    :cond_ad
    check-cast v9, Lkotlin/jvm/functions/Function1;

    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/16 v6, 0x180

    const/4 v3, 0x5

    move-object v5, p2

    move-object v4, v9

    .line 679
    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    invoke-static/range {v1 .. v6}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    .line 684
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v1, Landroidx/compose/ui/Modifier;

    const/high16 v2, 0x41600000    # 14.0f

    .line 764
    invoke-static {v2}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v2

    .line 684
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/SizeKt;->height-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    move-result-object v1

    invoke-static {v1, p2, v7}, Landroidx/compose/foundation/layout/SpacerKt;->Spacer(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V

    .line 685
    const-string v1, "\u5faa\u73af\u6a21\u5f0f"

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    invoke-static {v1, p2, v7}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 687
    const-string v1, "\u5916\u5faa\u73af"

    const-string v2, "\u5185\u5faa\u73af"

    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 688
    iget-object v2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$d:Lcom/byd/lite/ui/ac/AcItem;

    invoke-virtual {v2}, Lcom/byd/lite/ui/ac/AcItem;->getCycleMode()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_e6

    goto :goto_e7

    :cond_e6
    move v8, v3

    :goto_e7
    const v2, -0x3d66e090

    .line 689
    invoke-interface {p2, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object v2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$d:Lcom/byd/lite/ui/ac/AcItem;

    invoke-interface {p2, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    .line 690
    iget-object v3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4;->$d:Lcom/byd/lite/ui/ac/AcItem;

    .line 765
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_10c

    .line 766
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v2

    if-ne v5, v2, :cond_114

    .line 690
    :cond_10c
    new-instance v5, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4$1;

    invoke-direct {v5, v3, v0}, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$4$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/AcItem;)V

    .line 768
    invoke-interface {p2, v5}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 690
    :cond_114
    move-object v3, v5

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/16 v5, 0x186

    const/4 v2, 0x2

    move-object v4, p2

    move-object v0, v1

    move v1, v8

    .line 686
    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    invoke-static/range {v0 .. v5}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_12c

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_12c
    return-void
.end method
