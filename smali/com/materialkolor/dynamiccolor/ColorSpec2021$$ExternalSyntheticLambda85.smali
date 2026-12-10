.class public final synthetic Lcom/materialkolor/dynamiccolor/ColorSpec2021$$ExternalSyntheticLambda85;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 0
    check-cast p1, Lcom/materialkolor/scheme/DynamicScheme;

    invoke-static {p1}, Lcom/materialkolor/dynamiccolor/ColorSpec2021;->textSecondaryAndTertiaryInverseDisabled$lambda$0(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p0

    return-object p0
.end method
