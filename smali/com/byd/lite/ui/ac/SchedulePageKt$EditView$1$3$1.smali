.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Z

.field public final synthetic f$1:Lcom/byd/lite/ui/ac/AcItem;

.field public final synthetic f$2:I

.field public final synthetic f$3:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(ZLcom/byd/lite/ui/ac/AcItem;ILkotlin/jvm/functions/Function1;)V
    .registers 5

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$1;->f$0:Z

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$1;->f$1:Lcom/byd/lite/ui/ac/AcItem;

    iput p3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$1;->f$2:I

    iput-object p4, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$1;->f$3:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .registers 4

    .line 0
    iget-boolean v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$1;->f$0:Z

    iget-object v1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$1;->f$1:Lcom/byd/lite/ui/ac/AcItem;

    iget v2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$1;->f$2:I

    iget-object p0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$1;->f$3:Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v1, v2, p0}, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3;->invoke$lambda$6$lambda$5$lambda$4$lambda$3(ZLcom/byd/lite/ui/ac/AcItem;ILkotlin/jvm/functions/Function1;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
