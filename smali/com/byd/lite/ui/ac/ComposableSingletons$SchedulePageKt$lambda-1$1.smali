.class final Lcom/byd/lite/ui/ac/ComposableSingletons$SchedulePageKt$lambda-1$1;
.super Ljava/lang/Object;
.source "SchedulePage.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/byd/lite/ui/ac/ComposableSingletons$SchedulePageKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/foundation/layout/ColumnScope;",
        "Landroidx/compose/runtime/Composer;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSchedulePage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchedulePage.kt\ncom/byd/lite/ui/ac/ComposableSingletons$SchedulePageKt$lambda-1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,780:1\n149#2:781\n*S KotlinDebug\n*F\n+ 1 SchedulePage.kt\ncom/byd/lite/ui/ac/ComposableSingletons$SchedulePageKt$lambda-1$1\n*L\n384#1:781\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/byd/lite/ui/ac/ComposableSingletons$SchedulePageKt$lambda-1$1;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/byd/lite/ui/ac/ComposableSingletons$SchedulePageKt$lambda-1$1;

    invoke-direct {v0}, Lcom/byd/lite/ui/ac/ComposableSingletons$SchedulePageKt$lambda-1$1;-><init>()V

    sput-object v0, Lcom/byd/lite/ui/ac/ComposableSingletons$SchedulePageKt$lambda-1$1;->INSTANCE:Lcom/byd/lite/ui/ac/ComposableSingletons$SchedulePageKt$lambda-1$1;

    return-void
.end method

.method constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 382
    check-cast p1, Landroidx/compose/foundation/layout/ColumnScope;

    check-cast p2, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/byd/lite/ui/ac/ComposableSingletons$SchedulePageKt$lambda-1$1;->invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V
    .registers 14

    const-string v1, "$this$SectionCard"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v1, p3, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_16

    .line 383
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v1

    if-nez v1, :cond_12

    goto :goto_16

    .line 389
    :cond_12
    invoke-interface {p2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    return-void

    .line 383
    :cond_16
    :goto_16
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v1

    if-eqz v1, :cond_25

    const/4 v1, -0x1

    const-string v2, "com.byd.lite.ui.ac.ComposableSingletons$SchedulePageKt.lambda-1.<anonymous> (SchedulePage.kt:382)"

    const v3, -0x63d9ac1c

    invoke-static {v3, p3, v1, v2}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    :cond_25
    sget-object v0, Ltop/yukonga/miuix/kmp/theme/MiuixTheme;->INSTANCE:Ltop/yukonga/miuix/kmp/theme/MiuixTheme;

    const/4 v9, 0x0

    invoke-virtual {v0, p2, v9}, Ltop/yukonga/miuix/kmp/theme/MiuixTheme;->getColorScheme(Landroidx/compose/runtime/Composer;I)Ltop/yukonga/miuix/kmp/theme/Colors;

    move-result-object v0

    invoke-virtual {v0}, Ltop/yukonga/miuix/kmp/theme/Colors;->getOnBackground-0d7_KjU()J

    move-result-wide v1

    const/16 v7, 0xd86

    const/16 v8, 0x10

    const-string v0, "\u6682\u65e0\u9884\u7ea6"

    const/16 v3, 0xf

    const/4 v4, 0x1

    const/4 v5, 0x0

    move-object v6, p2

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->Label-8V94_ZQ(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
    invoke-static/range {v0 .. v8}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$Label-8V94_ZQ(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    .line 384
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v0, Landroidx/compose/ui/Modifier;

    const/high16 v1, 0x40800000    # 4.0f

    .line 781
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    move-result v1

    .line 384
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/SizeKt;->height-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    move-result-object v0

    const/4 v1, 0x6

    invoke-static {v0, p2, v1}, Landroidx/compose/foundation/layout/SpacerKt;->Spacer(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V

    .line 387
    sget-object v0, Ltop/yukonga/miuix/kmp/theme/MiuixTheme;->INSTANCE:Ltop/yukonga/miuix/kmp/theme/MiuixTheme;

    invoke-virtual {v0, p2, v9}, Ltop/yukonga/miuix/kmp/theme/MiuixTheme;->getColorScheme(Landroidx/compose/runtime/Composer;I)Ltop/yukonga/miuix/kmp/theme/Colors;

    move-result-object v0

    invoke-virtual {v0}, Ltop/yukonga/miuix/kmp/theme/Colors;->getOnBackgroundVariant-0d7_KjU()J

    move-result-wide v1

    const/16 v7, 0x186

    const/16 v8, 0x18

    .line 385
    const-string v0, "\u53ef\u4ee5\u8bbe\u7f6e\u6bcf\u5929\u56fa\u5b9a\u65f6\u95f4\u81ea\u52a8\u5f00\u7a7a\u8c03\u3001\u89e3\u9501\u6216\u4e0a\u9501\u3002"

    const/16 v3, 0xd

    const/4 v4, 0x0

    # invokes: Lcom/byd/lite/ui/ac/SchedulePageKt;->Label-8V94_ZQ(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
    invoke-static/range {v0 .. v8}, Lcom/byd/lite/ui/ac/SchedulePageKt;->access$Label-8V94_ZQ(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_6f

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_6f
    return-void
.end method
