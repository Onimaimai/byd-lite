.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$10;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Landroidx/compose/runtime/MutableState;

.field public final synthetic f$1:Landroidx/compose/runtime/MutableIntState;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;)V
    .registers 3

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$10;->f$0:Landroidx/compose/runtime/MutableState;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$10;->f$1:Landroidx/compose/runtime/MutableIntState;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .registers 2

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$10;->f$0:Landroidx/compose/runtime/MutableState;

    iget-object p0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$10;->f$1:Landroidx/compose/runtime/MutableIntState;

    invoke-static {v0, p0}, Lcom/byd/lite/ui/ac/SchedulePageKt;->SchedulePage$lambda$54$lambda$53(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
