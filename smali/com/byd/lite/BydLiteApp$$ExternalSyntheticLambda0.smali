.class public final synthetic Lcom/byd/lite/BydLiteApp$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>()V
    .registers 1

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    .line 0
    check-cast p1, Landroid/content/Context;

    check-cast p2, Lcom/byd/lite/data/VehicleState;

    invoke-static {p1, p2}, Lcom/byd/lite/BydLiteApp;->onCreate$lambda$0(Landroid/content/Context;Lcom/byd/lite/data/VehicleState;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
