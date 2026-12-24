.class public final synthetic Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$4$1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Landroid/content/Context;

.field public final synthetic f$1:Landroid/content/SharedPreferences;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroid/content/SharedPreferences;)V
    .registers 3

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$4$1;->f$0:Landroid/content/Context;

    iput-object p2, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$4$1;->f$1:Landroid/content/SharedPreferences;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .registers 2

    .line 0
    iget-object v0, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$4$1;->f$0:Landroid/content/Context;

    iget-object p0, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$4$1;->f$1:Landroid/content/SharedPreferences;

    invoke-static {v0, p0}, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$4;->invoke$lambda$9$lambda$5$lambda$4$lambda$3(Landroid/content/Context;Landroid/content/SharedPreferences;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
