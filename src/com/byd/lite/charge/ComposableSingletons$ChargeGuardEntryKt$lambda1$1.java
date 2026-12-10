package com.byd.lite.charge;

import android.content.Context;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.byd.lite.charge.ComposableSingletons$ChargeGuardEntryKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: compiled from: ChargeGuardEntry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ComposableSingletons$ChargeGuardEntryKt$lambda1$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    public static final ComposableSingletons$ChargeGuardEntryKt$lambda1$1 INSTANCE = new ComposableSingletons$ChargeGuardEntryKt$lambda1$1();

    ComposableSingletons$ChargeGuardEntryKt$lambda1$1() {
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    static final ChargeGuardRowView invoke$lambda$1$lambda$0(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return new ChargeGuardRowView(ctx);
    }

    public final void invoke(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-710000673, i, -1, "com.byd.lite.charge.ComposableSingletons$ChargeGuardEntryKt.lambda-1.<anonymous> (ChargeGuardEntry.kt:25)");
        }
        composer.startReplaceGroup(775304041);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.byd.lite.charge.ComposableSingletons$ChargeGuardEntryKt$lambda-1$1.0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComposableSingletons$ChargeGuardEntryKt$lambda1$1.invoke$lambda$1$lambda$0((Context) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        AndroidView_androidKt.AndroidView((Function1) objRememberedValue, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, composer, 54, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
