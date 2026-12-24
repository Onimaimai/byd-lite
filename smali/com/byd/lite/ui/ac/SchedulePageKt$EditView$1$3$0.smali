.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lcom/byd/lite/ui/ac/AcItem;

.field public final synthetic f$1:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lcom/byd/lite/ui/ac/AcItem;Lkotlin/jvm/functions/Function1;)V
    .registers 3

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$0;->f$0:Lcom/byd/lite/ui/ac/AcItem;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$0;->f$1:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$0;->f$0:Lcom/byd/lite/ui/ac/AcItem;

    iget-object p0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3$0;->f$1:Lkotlin/jvm/functions/Function1;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {v0, p0, p1}, Lcom/byd/lite/ui/ac/SchedulePageKt$EditView$1$3;->invoke$lambda$2$lambda$1(Lcom/byd/lite/ui/ac/AcItem;Lkotlin/jvm/functions/Function1;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
