.class public final synthetic Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3$1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Landroid/content/SharedPreferences;

.field public final synthetic f$1:Landroidx/compose/runtime/MutableIntState;


# direct methods
.method public synthetic constructor <init>(Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableIntState;)V
    .registers 3

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3$1;->f$0:Landroid/content/SharedPreferences;

    iput-object p2, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3$1;->f$1:Landroidx/compose/runtime/MutableIntState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    .line 0
    iget-object v0, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3$1;->f$0:Landroid/content/SharedPreferences;

    iget-object p0, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3$1;->f$1:Landroidx/compose/runtime/MutableIntState;

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-static {v0, p0, p1}, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->invoke$lambda$3$lambda$2(Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableIntState;F)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
