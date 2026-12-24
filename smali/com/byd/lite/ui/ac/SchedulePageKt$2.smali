.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Landroidx/compose/runtime/MutableState;

.field public final synthetic f$1:Landroidx/compose/runtime/MutableIntState;

.field public final synthetic f$2:Landroidx/compose/runtime/MutableState;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;)V
    .registers 4

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$2;->f$0:Landroidx/compose/runtime/MutableState;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$2;->f$1:Landroidx/compose/runtime/MutableIntState;

    iput-object p3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$2;->f$2:Landroidx/compose/runtime/MutableState;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .registers 3

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$2;->f$0:Landroidx/compose/runtime/MutableState;

    iget-object v1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$2;->f$1:Landroidx/compose/runtime/MutableIntState;

    iget-object p0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$2;->f$2:Landroidx/compose/runtime/MutableState;

    invoke-static {v0, v1, p0}, Lcom/byd/lite/ui/ac/SchedulePageKt;->SchedulePage$lambda$46$lambda$45(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method
