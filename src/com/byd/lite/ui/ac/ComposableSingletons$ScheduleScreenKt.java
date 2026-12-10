package com.byd.lite.ui.ac;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import top.yukonga.miuix.kmp.basic.TextKt;

/* JADX INFO: compiled from: ScheduleScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
public final class ComposableSingletons$ScheduleScreenKt {
    public static final ComposableSingletons$ScheduleScreenKt INSTANCE = new ComposableSingletons$ScheduleScreenKt();

    /* JADX INFO: renamed from: lambda$-207015500, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f52lambda$207015500 = ComposableLambdaKt.composableLambdaInstance(-207015500, false, new Function3() { // from class: com.byd.lite.ui.ac.ComposableSingletons$ScheduleScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$ScheduleScreenKt.lambda__207015500$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-207015500$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8601getLambda$207015500$app() {
        return f52lambda$207015500;
    }

    static final Unit lambda__207015500$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C163@6434L12:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-207015500, i, -1, "com.byd.lite.ui.ac.ComposableSingletons$ScheduleScreenKt.lambda$-207015500.<anonymous> (ScheduleScreen.kt:163)");
            }
            TextKt.m10784TextNvy7gAk("保存预约", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
