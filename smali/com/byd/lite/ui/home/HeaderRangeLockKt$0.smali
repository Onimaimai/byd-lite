.class public final synthetic Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:I

.field public final synthetic f$1:Ljava/lang/String;

.field public final synthetic f$2:Z

.field public final synthetic f$3:Ljava/lang/Integer;

.field public final synthetic f$4:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/String;ZLjava/lang/Integer;I)V
    .registers 6

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;->f$0:I

    iput-object p2, p0, Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;->f$1:Ljava/lang/String;

    iput-boolean p3, p0, Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;->f$2:Z

    iput-object p4, p0, Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;->f$3:Ljava/lang/Integer;

    iput p5, p0, Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;->f$4:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 10

    .line 0
    iget v0, p0, Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;->f$0:I

    iget-object v1, p0, Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;->f$1:Ljava/lang/String;

    iget-boolean v2, p0, Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;->f$2:Z

    iget-object v3, p0, Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;->f$3:Ljava/lang/Integer;

    iget v4, p0, Lcom/byd/lite/ui/home/HeaderRangeLockKt$0;->f$4:I

    move-object v5, p1

    check-cast v5, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static/range {v0 .. v6}, Lcom/byd/lite/ui/home/HeaderRangeLockKt;->HeaderRangeMetric$lambda$0(ILjava/lang/String;ZLjava/lang/Integer;ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
