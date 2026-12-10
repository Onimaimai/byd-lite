.class public final Lcom/byd/lite/charge/ChargeGuardEntryKt;
.super Ljava/lang/Object;
.source "ChargeGuardEntry.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003"
    }
    d2 = {
        "registerChargeGuardItem",
        "",
        "scope",
        "Landroidx/compose/foundation/lazy/LazyListScope;"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final registerChargeGuardItem(Landroidx/compose/foundation/lazy/LazyListScope;)V
    .locals 7

    const-string v0, "scope"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    sget-object v0, Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;->INSTANCE:Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;

    invoke-virtual {v0}, Lcom/byd/lite/charge/ComposableSingletons$ChargeGuardEntryKt;->getLambda-1$main()Lkotlin/jvm/functions/Function3;

    move-result-object v4

    const/4 v5, 0x2

    const/4 v6, 0x0

    const-string v2, "charge_guard_entry"

    const/4 v3, 0x0

    move-object v1, p0

    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/lazy/LazyListScope;->item$default(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V

    return-void
.end method
