.class public final synthetic Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$2$0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Landroid/content/SharedPreferences;

.field public final synthetic f$1:Landroid/content/Context;

.field public final synthetic f$2:Landroidx/compose/runtime/MutableState;

.field public final synthetic f$3:Landroidx/compose/runtime/MutableState;


# direct methods
.method public synthetic constructor <init>(Landroid/content/SharedPreferences;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V
    .registers 5

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$2$0;->f$0:Landroid/content/SharedPreferences;

    iput-object p2, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$2$0;->f$1:Landroid/content/Context;

    iput-object p3, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$2$0;->f$2:Landroidx/compose/runtime/MutableState;

    iput-object p4, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$2$0;->f$3:Landroidx/compose/runtime/MutableState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 0
    iget-object v0, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$2$0;->f$0:Landroid/content/SharedPreferences;

    iget-object v1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$2$0;->f$1:Landroid/content/Context;

    iget-object v2, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$2$0;->f$2:Landroidx/compose/runtime/MutableState;

    iget-object p0, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$2$0;->f$3:Landroidx/compose/runtime/MutableState;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-static {v0, v1, v2, p0, p1}, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$2;->invoke$lambda$1$lambda$0(Landroid/content/SharedPreferences;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Z)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
