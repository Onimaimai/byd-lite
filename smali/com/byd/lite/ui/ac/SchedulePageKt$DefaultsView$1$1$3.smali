.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$3;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$1:Lcom/byd/lite/ui/ac/RemoteAcDefaults;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)V
    .registers 3

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$3;->f$0:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$3;->f$1:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$3;->f$0:Lkotlin/jvm/functions/Function1;

    iget-object p0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1$3;->f$1:Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {v0, p0, p1}, Lcom/byd/lite/ui/ac/SchedulePageKt$DefaultsView$1$1;->invoke$lambda$11$lambda$10(Lkotlin/jvm/functions/Function1;Lcom/byd/lite/ui/ac/RemoteAcDefaults;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
