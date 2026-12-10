.class public final synthetic Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lcom/materialkolor/palettes/TonalPalette;


# direct methods
.method public synthetic constructor <init>(Lcom/materialkolor/palettes/TonalPalette;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda0;->f$0:Lcom/materialkolor/palettes/TonalPalette;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 0
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda0;->f$0:Lcom/materialkolor/palettes/TonalPalette;

    check-cast p1, Lcom/materialkolor/scheme/DynamicScheme;

    invoke-static {p0, p1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;->fromArgb$lambda$0(Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p0

    return-object p0
.end method
