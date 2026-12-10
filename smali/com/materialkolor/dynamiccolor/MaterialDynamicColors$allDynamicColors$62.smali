.class final synthetic Lcom/materialkolor/dynamiccolor/MaterialDynamicColors$allDynamicColors$62;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "MaterialDynamicColors.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->allDynamicColors()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1018
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/FunctionReferenceImpl;",
        "Lkotlin/jvm/functions/Function0<",
        "Lcom/materialkolor/dynamiccolor/DynamicColor;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x3,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/Object;)V
    .locals 7

    const-class v3, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    const-string v5, "textSecondaryAndTertiaryInverseDisabled()Lcom/materialkolor/dynamiccolor/DynamicColor;"

    const/4 v6, 0x0

    const/4 v1, 0x0

    const-string v4, "textSecondaryAndTertiaryInverseDisabled"

    move-object v0, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/FunctionReferenceImpl;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/materialkolor/dynamiccolor/DynamicColor;
    .locals 0

    .line 268
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors$allDynamicColors$62;->receiver:Ljava/lang/Object;

    check-cast p0, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;

    invoke-virtual {p0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;->textSecondaryAndTertiaryInverseDisabled()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 268
    invoke-virtual {p0}, Lcom/materialkolor/dynamiccolor/MaterialDynamicColors$allDynamicColors$62;->invoke()Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object p0

    return-object p0
.end method
