package com.byd.lite.trip;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import top.yukonga.miuix.kmp.basic.TextKt;

/* JADX INFO: compiled from: RecentTrip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class ComposableSingletons$RecentTripKt {
    public static final ComposableSingletons$RecentTripKt INSTANCE = new ComposableSingletons$RecentTripKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static Function3<LazyItemScope, Composer, Integer, Unit> f52lambda1 = ComposableLambdaKt.composableLambdaInstance(35235294, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.byd.lite.trip.ComposableSingletons$RecentTripKt$lambda-1$1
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
                ComposerKt.traceEventStart(35235294, i, -1, "com.byd.lite.trip.ComposableSingletons$RecentTripKt.lambda-1.<anonymous> (RecentTrip.kt:88)");
            }
            RecentTripKt.RecentTripCard(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f53lambda2 = ComposableLambdaKt.composableLambdaInstance(1442955557, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.byd.lite.trip.ComposableSingletons$RecentTripKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1442955557, i, -1, "com.byd.lite.trip.ComposableSingletons$RecentTripKt.lambda-2.<anonymous> (RecentTrip.kt:176)");
            }
            TextKt.m10796TextNvy7gAk("登录行程云端", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f54lambda3 = ComposableLambdaKt.composableLambdaInstance(113703736, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.byd.lite.trip.ComposableSingletons$RecentTripKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(113703736, i, -1, "com.byd.lite.trip.ComposableSingletons$RecentTripKt.lambda-3.<anonymous> (RecentTrip.kt:182)");
            }
            TextKt.m10796TextNvy7gAk("刷新行程", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f55lambda4 = ComposableLambdaKt.composableLambdaInstance(1008016929, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.byd.lite.trip.ComposableSingletons$RecentTripKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1008016929, i, -1, "com.byd.lite.trip.ComposableSingletons$RecentTripKt.lambda-4.<anonymous> (RecentTrip.kt:183)");
            }
            TextKt.m10796TextNvy7gAk("退出行程云端", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f56lambda5 = ComposableLambdaKt.composableLambdaInstance(1209842630, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.byd.lite.trip.ComposableSingletons$RecentTripKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1209842630, i, -1, "com.byd.lite.trip.ComposableSingletons$RecentTripKt.lambda-5.<anonymous> (RecentTrip.kt:190)");
            }
            TextKt.m10796TextNvy7gAk("刷新行程", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f57lambda6 = ComposableLambdaKt.composableLambdaInstance(1651361903, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.byd.lite.trip.ComposableSingletons$RecentTripKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1651361903, i, -1, "com.byd.lite.trip.ComposableSingletons$RecentTripKt.lambda-6.<anonymous> (RecentTrip.kt:191)");
            }
            TextKt.m10796TextNvy7gAk("退出行程云端", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$main, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8595getLambda1$main() {
        return f52lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$main, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8596getLambda2$main() {
        return f53lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$main, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8597getLambda3$main() {
        return f54lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$main, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8598getLambda4$main() {
        return f55lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$main, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8599getLambda5$main() {
        return f56lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$main, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8600getLambda6$main() {
        return f57lambda6;
    }
}
