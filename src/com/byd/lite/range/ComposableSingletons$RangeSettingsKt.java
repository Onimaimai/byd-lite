package com.byd.lite.range;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RangeSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class ComposableSingletons$RangeSettingsKt {
    public static final ComposableSingletons$RangeSettingsKt INSTANCE = new ComposableSingletons$RangeSettingsKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static Function3<LazyItemScope, Composer, Integer, Unit> f51lambda1 = ComposableLambdaKt.composableLambdaInstance(-287448431, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.byd.lite.range.ComposableSingletons$RangeSettingsKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-287448431, i, -1, "com.byd.lite.range.ComposableSingletons$RangeSettingsKt.lambda-1.<anonymous> (RangeSettings.kt:78)");
            }
            RangeSettingsKt.RangeSwitchCard(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$main, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8594getLambda1$main() {
        return f51lambda1;
    }
}
