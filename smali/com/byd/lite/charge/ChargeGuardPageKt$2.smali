.class public final synthetic Lcom/byd/lite/charge/ChargeGuardPageKt$2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/app/TimePickerDialog$OnTimeSetListener;


# instance fields
.field public final synthetic f$0:Z

.field public final synthetic f$1:Landroid/content/SharedPreferences;

.field public final synthetic f$2:Landroid/content/Context;

.field public final synthetic f$3:Landroidx/compose/runtime/MutableIntState;

.field public final synthetic f$4:Landroidx/compose/runtime/MutableIntState;

.field public final synthetic f$5:Landroidx/compose/runtime/MutableState;


# direct methods
.method public synthetic constructor <init>(ZLandroid/content/SharedPreferences;Landroid/content/Context;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;)V
    .registers 7

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$0:Z

    iput-object p2, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$1:Landroid/content/SharedPreferences;

    iput-object p3, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$2:Landroid/content/Context;

    iput-object p4, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$3:Landroidx/compose/runtime/MutableIntState;

    iput-object p5, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$4:Landroidx/compose/runtime/MutableIntState;

    iput-object p6, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$5:Landroidx/compose/runtime/MutableState;

    return-void
.end method


# virtual methods
.method public final onTimeSet(Landroid/widget/TimePicker;II)V
    .registers 13

    .line 0
    iget-boolean v0, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$0:Z

    iget-object v1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$1:Landroid/content/SharedPreferences;

    iget-object v2, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$2:Landroid/content/Context;

    iget-object v3, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$3:Landroidx/compose/runtime/MutableIntState;

    iget-object v4, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$4:Landroidx/compose/runtime/MutableIntState;

    iget-object v5, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$2;->f$5:Landroidx/compose/runtime/MutableState;

    move-object v6, p1

    move v7, p2

    move v8, p3

    invoke-static/range {v0 .. v8}, Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$openPicker$lambda$22(ZLandroid/content/SharedPreferences;Landroid/content/Context;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;Landroid/widget/TimePicker;II)V

    return-void
.end method
