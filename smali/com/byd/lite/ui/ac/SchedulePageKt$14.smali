.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$14;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Landroid/content/Context;

.field public final synthetic f$1:Landroidx/compose/runtime/MutableState;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroidx/compose/runtime/MutableState;)V
    .registers 3

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$14;->f$0:Landroid/content/Context;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$14;->f$1:Landroidx/compose/runtime/MutableState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$14;->f$0:Landroid/content/Context;

    iget-object p0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$14;->f$1:Landroidx/compose/runtime/MutableState;

    check-cast p1, Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    invoke-static {v0, p0, p1}, Lcom/byd/lite/ui/ac/SchedulePageKt;->SchedulePage$lambda$64$lambda$63(Landroid/content/Context;Landroidx/compose/runtime/MutableState;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
