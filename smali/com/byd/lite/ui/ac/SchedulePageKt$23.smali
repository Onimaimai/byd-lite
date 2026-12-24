.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$23;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/app/TimePickerDialog$OnTimeSetListener;


# instance fields
.field public final synthetic f$0:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;)V
    .registers 2

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$23;->f$0:Lkotlin/jvm/functions/Function2;

    return-void
.end method


# virtual methods
.method public final onTimeSet(Landroid/widget/TimePicker;II)V
    .registers 4

    .line 0
    iget-object p0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$23;->f$0:Lkotlin/jvm/functions/Function2;

    invoke-static {p0, p1, p2, p3}, Lcom/byd/lite/ui/ac/SchedulePageKt;->SchedulePage$openTimePicker$lambda$44(Lkotlin/jvm/functions/Function2;Landroid/widget/TimePicker;II)V

    return-void
.end method
