.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Ljava/util/List;

.field public final synthetic f$1:I

.field public final synthetic f$2:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$3:Lcom/byd/lite/ui/ac/AcItem;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/AcItem;)V
    .registers 5

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$0;->f$0:Ljava/util/List;

    iput p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$0;->f$1:I

    iput-object p3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$0;->f$2:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$0;->f$3:Lcom/byd/lite/ui/ac/AcItem;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 9

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$0;->f$0:Ljava/util/List;

    iget v1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$0;->f$1:I

    iget-object v2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$0;->f$2:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$0;->f$3:Lcom/byd/lite/ui/ac/AcItem;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v4

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-static/range {v0 .. v5}, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2;->invoke$lambda$9$lambda$8$lambda$2$lambda$1$lambda$0(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/AcItem;II)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
