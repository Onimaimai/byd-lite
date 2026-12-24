.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$4;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Ljava/util/List;

.field public final synthetic f$1:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$2:Lcom/byd/lite/ui/ac/AcItem;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/AcItem;)V
    .registers 4

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$4;->f$0:Ljava/util/List;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$4;->f$1:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$4;->f$2:Lcom/byd/lite/ui/ac/AcItem;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$4;->f$0:Ljava/util/List;

    iget-object v1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$4;->f$1:Lkotlin/jvm/functions/Function1;

    iget-object p0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2$4;->f$2:Lcom/byd/lite/ui/ac/AcItem;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-static {v0, v1, p0, p1, p2}, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$2;->invoke$lambda$12$lambda$11$lambda$10(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/AcItem;II)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
