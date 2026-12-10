.class public final synthetic Lcom/materialkolor/dynamiccolor/ColorSpec2025$$ExternalSyntheticLambda52;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lcom/materialkolor/dynamiccolor/ColorSpec2025;


# direct methods
.method public synthetic constructor <init>(Lcom/materialkolor/dynamiccolor/ColorSpec2025;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/materialkolor/dynamiccolor/ColorSpec2025$$ExternalSyntheticLambda52;->f$0:Lcom/materialkolor/dynamiccolor/ColorSpec2025;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 0
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/ColorSpec2025$$ExternalSyntheticLambda52;->f$0:Lcom/materialkolor/dynamiccolor/ColorSpec2025;

    check-cast p1, Lcom/materialkolor/scheme/DynamicScheme;

    invoke-static {p0, p1}, Lcom/materialkolor/dynamiccolor/ColorSpec2025;->secondaryFixedDim$lambda$1(Lcom/materialkolor/dynamiccolor/ColorSpec2025;Lcom/materialkolor/scheme/DynamicScheme;)D

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    return-object p0
.end method
