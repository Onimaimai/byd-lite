.class final Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1;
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
    value = "SMAP\nSchedulePage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchedulePage.kt\ncom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,780:1\n1557#2:781\n1628#2,3:782\n1225#3,6:785\n*S KotlinDebug\n*F\n+ 1 SchedulePage.kt\ncom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1\n*L\n578#1:781\n578#1:782,3\n581#1:785,6\n*E\n"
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

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1;->$d:Lcom/byd/lite/ui/ac/AcItem;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static final invoke$lambda$2$lambda$1(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/AcItem;I)Lkotlin/Unit;
    .registers 18

    .line 581
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->ACTIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getACTIONS$p()Ljava/util/List;

    move-result-object v0

    move/from16 v1, p2

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Ljava/lang/String;

    const/16 v13, 0x7bf

    const/4 v14, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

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


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 575
    check-cast p1, Landroidx/compose/foundation/layout/ColumnScope;

    check-cast p2, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1;->invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V
    .registers 11

    const-string v0, "$this$SectionCard"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 p1, p3, 0x11

    const/16 v0, 0x10

    if-ne p1, v0, :cond_16

    .line 576
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result p1

    if-nez p1, :cond_12

    goto :goto_16

    .line 581
    :cond_12
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    return-void

    .line 576
    :cond_16
    :goto_16
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result p1

    if-eqz p1, :cond_25

    const/4 p1, -0x1

    const-string v0, "com.byd.lite.ui.ac.EditView.<anonymous>.<anonymous> (SchedulePage.kt:575)"

    const v1, 0x77ddfcf7

    invoke-static {v1, p3, p1, v0}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    :cond_25
    const-string p1, "\u52a8\u4f5c"

    const/4 p3, 0x6

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    invoke-static {p1, p2, p3}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$FieldTitle(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 578
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->ACTIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getACTIONS$p()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    .line 781
    new-instance p3, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p1, v0}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {p3, v0}, Ljava/util/ArrayList;-><init>(I)V

    check-cast p3, Ljava/util/Collection;

    .line 782
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_42
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_58

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 783
    check-cast v0, Ljava/lang/String;

    .line 578
    sget-object v1, Lcom/byd/lite/ui/ac/AcScheduleEngine;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    invoke-virtual {v1, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->actionLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 783
    invoke-interface {p3, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_42

    .line 784
    :cond_58
    move-object v1, p3

    check-cast v1, Ljava/util/List;

    .line 579
    # getter for: Lcom/byd/lite/ui/ac/SchedulePageKt;->ACTIONS:Ljava/util/List;
    invoke-static {}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$getACTIONS$p()Ljava/util/List;

    move-result-object p1

    iget-object p3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1;->$d:Lcom/byd/lite/ui/ac/AcItem;

    invoke-virtual {p3}, Lcom/byd/lite/ui/ac/AcItem;->getAction()Ljava/lang/String;

    move-result-object p3

    invoke-interface {p1, p3}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result p1

    const/4 p3, 0x0

    invoke-static {p1, p3}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v2

    const p1, -0x3d691b5d

    .line 580
    invoke-interface {p2, p1}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, p1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result p1

    iget-object p3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1;->$d:Lcom/byd/lite/ui/ac/AcItem;

    invoke-interface {p2, p3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result p3

    or-int/2addr p1, p3

    .line 581
    iget-object p3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-object p0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1;->$d:Lcom/byd/lite/ui/ac/AcItem;

    .line 785
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v0

    if-nez p1, :cond_93

    .line 786
    sget-object p1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {p1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object p1

    if-ne v0, p1, :cond_9b

    .line 581
    :cond_93
    new-instance v0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1$0;

    invoke-direct {v0, p3, p0}, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$1$0;-><init>(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/AcItem;)V

    .line 788
    invoke-interface {p2, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 581
    :cond_9b
    move-object v4, v0

    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/16 v6, 0x180

    const/4 v3, 0x3

    move-object v5, p2

    .line 577
    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    invoke-static/range {v1 .. v6}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$ChoiceGrid(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result p0

    if-eqz p0, :cond_b1

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_b1
    return-void
.end method
