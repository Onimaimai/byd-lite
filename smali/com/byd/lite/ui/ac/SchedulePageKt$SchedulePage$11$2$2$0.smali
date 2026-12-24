.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$SchedulePage$11$2$2$0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>()V
    .registers 1

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    .line 0
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p0

    invoke-static {p0}, Lcom/byd/lite/ui/ac/SchedulePageKt$SchedulePage$11$2$2;->invoke$lambda$7$lambda$3$lambda$2$lambda$1$lambda$0(I)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method
