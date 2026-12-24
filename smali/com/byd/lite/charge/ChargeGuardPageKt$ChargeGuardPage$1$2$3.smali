.class final Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;
.super Ljava/lang/Object;
.source "ChargeGuardPage.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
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
    value = "SMAP\nChargeGuardPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChargeGuardPage.kt\ncom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,322:1\n1225#2,6:323\n1225#2,6:329\n*S KotlinDebug\n*F\n+ 1 ChargeGuardPage.kt\ncom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3\n*L\n197#1:323,6\n210#1:329,6\n*E\n"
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


# instance fields
.field final synthetic $repeatMin$delegate:Landroidx/compose/runtime/MutableIntState;

.field final synthetic $sp:Landroid/content/SharedPreferences;

.field final synthetic $staleMin$delegate:Landroidx/compose/runtime/MutableIntState;


# direct methods
.method constructor <init>(Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableIntState;)V
    .registers 4

    iput-object p1, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$sp:Landroid/content/SharedPreferences;

    iput-object p2, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$staleMin$delegate:Landroidx/compose/runtime/MutableIntState;

    iput-object p3, p0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$repeatMin$delegate:Landroidx/compose/runtime/MutableIntState;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static final invoke$lambda$1$lambda$0(Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableIntState;F)Lkotlin/Unit;
    .registers 5

    const/high16 v0, 0x40a00000    # 5.0f

    div-float/2addr p2, v0

    float-to-int p2, p2

    mul-int/lit8 p2, p2, 0x5

    const/16 v0, 0xf

    const/16 v1, 0xb4

    .line 198
    invoke-static {p2, v0, v1}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p2

    .line 199
    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$17(Landroidx/compose/runtime/MutableIntState;)I
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$17(Landroidx/compose/runtime/MutableIntState;)I

    move-result v0

    if-eq p2, v0, :cond_24

    .line 200
    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$18(Landroidx/compose/runtime/MutableIntState;I)V
    invoke-static {p1, p2}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$18(Landroidx/compose/runtime/MutableIntState;I)V

    .line 201
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p1, "stale_min"

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 203
    :cond_24
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method static final invoke$lambda$3$lambda$2(Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableIntState;F)Lkotlin/Unit;
    .registers 5

    const/high16 v0, 0x40a00000    # 5.0f

    div-float/2addr p2, v0

    float-to-int p2, p2

    const/4 v0, 0x5

    mul-int/2addr p2, v0

    const/16 v1, 0x3c

    .line 211
    invoke-static {p2, v0, v1}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p2

    .line 212
    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$20(Landroidx/compose/runtime/MutableIntState;)I
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$20(Landroidx/compose/runtime/MutableIntState;)I

    move-result v0

    if-eq p2, v0, :cond_22

    .line 213
    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$21(Landroidx/compose/runtime/MutableIntState;I)V
    invoke-static {p1, p2}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$21(Landroidx/compose/runtime/MutableIntState;I)V

    .line 214
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p1, "repeat_min"

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 216
    :cond_22
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 193
    check-cast p1, Landroidx/compose/foundation/layout/ColumnScope;

    check-cast p2, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V
    .registers 24

    move-object/from16 v0, p0

    move/from16 v1, p3

    const-string v2, "$this$SectionCard"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, v1, 0x11

    const/16 v3, 0x10

    if-ne v2, v3, :cond_1c

    .line 194
    invoke-interface/range {p2 .. p2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v2

    if-nez v2, :cond_18

    goto :goto_1c

    .line 219
    :cond_18
    invoke-interface/range {p2 .. p2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    return-void

    .line 194
    :cond_1c
    :goto_1c
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v2

    if-eqz v2, :cond_2b

    const/4 v2, -0x1

    const-string v3, "com.byd.lite.charge.ChargeGuardPage.<anonymous>.<anonymous>.<anonymous> (ChargeGuardPage.kt:193)"

    const v4, 0x33c661bd

    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    :cond_2b
    iget-object v1, v0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$staleMin$delegate:Landroidx/compose/runtime/MutableIntState;

    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$17(Landroidx/compose/runtime/MutableIntState;)I
    invoke-static {v1}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$17(Landroidx/compose/runtime/MutableIntState;)I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v11, " \u5206\u949f"

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "\u7535\u91cf\u591a\u4e45\u672a\u53d8\u5316\u7b97\u5f02\u5e38"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v8, p2

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    .line 196
    iget-object v1, v0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$staleMin$delegate:Landroidx/compose/runtime/MutableIntState;

    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$17(Landroidx/compose/runtime/MutableIntState;)I
    invoke-static {v1}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$17(Landroidx/compose/runtime/MutableIntState;)I

    move-result v1

    int-to-float v1, v1

    const v2, 0x7fc625c7

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object v2, v0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$sp:Landroid/content/SharedPreferences;

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v2

    .line 197
    iget-object v3, v0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$sp:Landroid/content/SharedPreferences;

    iget-object v4, v0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$staleMin$delegate:Landroidx/compose/runtime/MutableIntState;

    .line 323
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_76

    .line 324
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v2

    if-ne v5, v2, :cond_7e

    .line 197
    :cond_76
    new-instance v5, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3$0;

    invoke-direct {v5, v3, v4}, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3$0;-><init>(Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableIntState;)V

    .line 326
    invoke-interface {v8, v5}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 197
    :cond_7e
    move-object v2, v5

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/high16 v3, 0x41700000    # 15.0f

    const/high16 v4, 0x43340000    # 180.0f

    .line 204
    invoke-static {v3, v4}, Lkotlin/ranges/RangesKt;->rangeTo(FF)Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v5

    const/16 v17, 0x0

    const/16 v18, 0x3fcc

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v6, 0x20

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v12, v11

    const/4 v11, 0x0

    move-object v13, v12

    const/4 v12, 0x0

    move-object v14, v13

    const/4 v13, 0x0

    move-object v15, v14

    const/4 v14, 0x0

    const/high16 v16, 0x30000

    move-object/from16 v19, v15

    move-object/from16 v15, p2

    .line 195
    invoke-static/range {v1 .. v18}, Ltop/yukonga/miuix/kmp/basic/SliderKt;->Slider-9UqVb8Q(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;ZFLtop/yukonga/miuix/kmp/basic/SliderColors;Ltop/yukonga/miuix/kmp/basic/SliderDefaults$SliderHapticEffect;ZLjava/util/List;FLandroidx/compose/runtime/Composer;III)V

    .line 207
    iget-object v1, v0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$repeatMin$delegate:Landroidx/compose/runtime/MutableIntState;

    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$20(Landroidx/compose/runtime/MutableIntState;)I
    invoke-static {v1}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$20(Landroidx/compose/runtime/MutableIntState;)I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v12, v19

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v1, "\u91cd\u590d\u63d0\u9192\u95f4\u9694"

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v8, p2

    invoke-static/range {v1 .. v10}, Lcom/byd/lite/ui/components/ComponentsKt;->InfoRow-fWhpE4E(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/text/font/FontWeight;ZLandroidx/compose/runtime/Composer;II)V

    .line 209
    iget-object v1, v0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$repeatMin$delegate:Landroidx/compose/runtime/MutableIntState;

    # invokes: Lcom/byd/lite/charge/ChargeGuardPageKt;->ChargeGuardPage$lambda$20(Landroidx/compose/runtime/MutableIntState;)I
    invoke-static {v1}, Lcom/byd/lite/charge/ChargeGuardPageKt;->access$ChargeGuardPage$lambda$20(Landroidx/compose/runtime/MutableIntState;)I

    move-result v1

    int-to-float v1, v1

    const v2, 0x7fc66be8

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    iget-object v2, v0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$sp:Landroid/content/SharedPreferences;

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v2

    .line 210
    iget-object v3, v0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$sp:Landroid/content/SharedPreferences;

    iget-object v0, v0, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3;->$repeatMin$delegate:Landroidx/compose/runtime/MutableIntState;

    .line 329
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_f3

    .line 330
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v2

    if-ne v4, v2, :cond_fb

    .line 210
    :cond_f3
    new-instance v4, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3$1;

    invoke-direct {v4, v3, v0}, Lcom/byd/lite/charge/ChargeGuardPageKt$ChargeGuardPage$1$2$3$1;-><init>(Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableIntState;)V

    .line 332
    invoke-interface {v8, v4}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 210
    :cond_fb
    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    const/high16 v0, 0x40a00000    # 5.0f

    const/high16 v2, 0x42700000    # 60.0f

    .line 217
    invoke-static {v0, v2}, Lkotlin/ranges/RangesKt;->rangeTo(FF)Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v0

    const/16 v16, 0x0

    const/16 v17, 0x3fcc

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/16 v5, 0xa

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/high16 v15, 0x30000

    move-object v14, v4

    move-object v4, v0

    move v0, v1

    move-object v1, v14

    move-object/from16 v14, p2

    .line 208
    invoke-static/range {v0 .. v17}, Ltop/yukonga/miuix/kmp/basic/SliderKt;->Slider-9UqVb8Q(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;ZFLtop/yukonga/miuix/kmp/basic/SliderColors;Ltop/yukonga/miuix/kmp/basic/SliderDefaults$SliderHapticEffect;ZLjava/util/List;FLandroidx/compose/runtime/Composer;III)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_12c

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    :cond_12c
    return-void
.end method
