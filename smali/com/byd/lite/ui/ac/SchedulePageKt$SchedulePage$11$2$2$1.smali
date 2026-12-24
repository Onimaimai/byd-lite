.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$SchedulePage$11$2$2$1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Landroidx/compose/runtime/MutableState;

.field public final synthetic f$1:Lcom/byd/lite/ui/ac/AcItem;

.field public final synthetic f$2:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/ui/ac/AcItem;Landroid/content/Context;)V
    .registers 4

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$SchedulePage$11$2$2$1;->f$0:Landroidx/compose/runtime/MutableState;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$SchedulePage$11$2$2$1;->f$1:Lcom/byd/lite/ui/ac/AcItem;

    iput-object p3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$SchedulePage$11$2$2$1;->f$2:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$SchedulePage$11$2$2$1;->f$0:Landroidx/compose/runtime/MutableState;

    iget-object v1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$SchedulePage$11$2$2$1;->f$1:Lcom/byd/lite/ui/ac/AcItem;

    iget-object p0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$SchedulePage$11$2$2$1;->f$2:Landroid/content/Context;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-static {v0, v1, p0, p1}, Lcom/byd/lite/ui/ac/SchedulePageKt$SchedulePage$11$2$2;->invoke$lambda$7$lambda$6$lambda$5(Landroidx/compose/runtime/MutableState;Lcom/byd/lite/ui/ac/AcItem;Landroid/content/Context;Z)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
