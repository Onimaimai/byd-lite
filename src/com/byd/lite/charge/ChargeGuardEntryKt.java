package com.byd.lite.charge;

import androidx.compose.foundation.lazy.LazyListScope;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChargeGuardEntry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003"}, d2 = {"registerChargeGuardItem", "", "scope", "Landroidx/compose/foundation/lazy/LazyListScope;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ChargeGuardEntryKt {
    public static final void registerChargeGuardItem(LazyListScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        LazyListScope.item$default(scope, "charge_guard_entry", null, ComposableSingletons$ChargeGuardEntryKt.INSTANCE.m8586getLambda1$main(), 2, null);
    }
}
