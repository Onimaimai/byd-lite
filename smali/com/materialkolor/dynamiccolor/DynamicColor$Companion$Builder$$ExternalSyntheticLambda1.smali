.class public final synthetic Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

.field public final synthetic f$1:Lcom/materialkolor/dynamiccolor/DynamicColor;

.field public final synthetic f$2:Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;


# direct methods
.method public synthetic constructor <init>(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/dynamiccolor/DynamicColor;Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder$$ExternalSyntheticLambda1;->f$0:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    iput-object p2, p0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder$$ExternalSyntheticLambda1;->f$1:Lcom/materialkolor/dynamiccolor/DynamicColor;

    iput-object p3, p0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder$$ExternalSyntheticLambda1;->f$2:Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder$$ExternalSyntheticLambda1;->f$0:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder$$ExternalSyntheticLambda1;->f$1:Lcom/materialkolor/dynamiccolor/DynamicColor;

    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder$$ExternalSyntheticLambda1;->f$2:Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;

    check-cast p1, Lcom/materialkolor/scheme/DynamicScheme;

    invoke-static {v0, v1, p0, p1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;->extendSpecVersion$lambda$1(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/dynamiccolor/DynamicColor;Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;Lcom/materialkolor/scheme/DynamicScheme;)D

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    return-object p0
.end method
