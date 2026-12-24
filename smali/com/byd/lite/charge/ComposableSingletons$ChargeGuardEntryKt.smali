.class public final Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;
.super Ljava/lang/Object;
.source "ChargeGuardEntry.kt"


# annotations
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
.field public static final INSTANCE:Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;

.field public static lambda-1:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/lazy/LazyItemScope;",
            "Landroidx/compose/runtime/Composer;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .registers 3

    new-instance v0, Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;

    invoke-direct {v0}, Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;-><init>()V

    sput-object v0, Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;->INSTANCE:Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;

    const/4 v0, 0x0

    .line 37
    sget-object v1, Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt$lambda-1$1;->INSTANCE:Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt$lambda-1$1;

    const v2, -0x2a51c021

    invoke-static {v2, v0, v1}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->composableLambdaInstance(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function3;

    sput-object v0, Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;->lambda-1:Lkotlin/jvm/functions/Function3;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getLambda-1$main()Lkotlin/jvm/functions/Function3;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/lazy/LazyItemScope;",
            "Landroidx/compose/runtime/Composer;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    sget-object p0, Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;->lambda-1:Lkotlin/jvm/functions/Function3;

    return-object p0
.end method
