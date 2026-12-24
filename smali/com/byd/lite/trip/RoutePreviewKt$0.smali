.class public final synthetic Lcom/byd/lite/trip/RoutePreviewKt$0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lcom/byd/lite/trip/RouteState;


# direct methods
.method public synthetic constructor <init>(Lcom/byd/lite/trip/RouteState;)V
    .registers 2

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/trip/RoutePreviewKt$0;->f$0:Lcom/byd/lite/trip/RouteState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    .line 0
    iget-object p0, p0, Lcom/byd/lite/trip/RoutePreviewKt$0;->f$0:Lcom/byd/lite/trip/RouteState;

    check-cast p1, Landroidx/compose/ui/graphics/drawscope/DrawScope;

    invoke-static {p0, p1}, Lcom/byd/lite/trip/RoutePreviewKt;->RoutePreview$lambda$9$lambda$8(Lcom/byd/lite/trip/RouteState;Landroidx/compose/ui/graphics/drawscope/DrawScope;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
