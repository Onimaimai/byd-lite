.class public final synthetic Lcom/byd/lite/ui/ac/SchedulePageKt$22;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Ljava/lang/String;

.field public final synthetic f$1:J

.field public final synthetic f$2:I

.field public final synthetic f$3:Z

.field public final synthetic f$4:Landroidx/compose/ui/Modifier;

.field public final synthetic f$5:I

.field public final synthetic f$6:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;II)V
    .registers 9

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$0:Ljava/lang/String;

    iput-wide p2, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$1:J

    iput p4, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$2:I

    iput-boolean p5, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$3:Z

    iput-object p6, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$4:Landroidx/compose/ui/Modifier;

    iput p7, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$5:I

    iput p8, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$6:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 13

    .line 0
    iget-object v0, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$0:Ljava/lang/String;

    iget-wide v1, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$1:J

    iget v3, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$2:I

    iget-boolean v4, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$3:Z

    iget-object v5, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$4:Landroidx/compose/ui/Modifier;

    iget v6, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$5:I

    iget v7, p0, Lcom/byd/lite/ui/ac/SchedulePageKt$22;->f$6:I

    move-object v8, p1

    check-cast v8, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v9

    invoke-static/range {v0 .. v9}, Lcom/byd/lite/ui/ac/SchedulePageKt;->Label_8V94_ZQ$lambda$1(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;IILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method
