package com.byd.lite.ui.home;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import top.yukonga.miuix.kmp.basic.TextKt;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
public final class ComposableSingletons$HomeScreenKt {
    public static final ComposableSingletons$HomeScreenKt INSTANCE = new ComposableSingletons$HomeScreenKt();

    /* JADX INFO: renamed from: lambda$-2133812102, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f53lambda$2133812102 = ComposableLambdaKt.composableLambdaInstance(-2133812102, false, new Function3() { // from class: com.byd.lite.ui.home.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HomeScreenKt.lambda__2133812102$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-358589199, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f54lambda$358589199 = ComposableLambdaKt.composableLambdaInstance(-358589199, false, new Function3() { // from class: com.byd.lite.ui.home.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HomeScreenKt.lambda__358589199$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-2133812102$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8613getLambda$2133812102$app() {
        return f53lambda$2133812102;
    }

    /* JADX INFO: renamed from: getLambda$-358589199$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8614getLambda$358589199$app() {
        return f54lambda$358589199;
    }

    static final Unit lambda__2133812102$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C406@15555L12:HomeScreen.kt#6jejvd");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2133812102, i, -1, "com.byd.lite.ui.home.ComposableSingletons$HomeScreenKt.lambda$-2133812102.<anonymous> (HomeScreen.kt:406)");
            }
            TextKt.m10784TextNvy7gAk("循环模式", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__358589199$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C412@15724L12:HomeScreen.kt#6jejvd");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-358589199, i, -1, "com.byd.lite.ui.home.ComposableSingletons$HomeScreenKt.lambda$-358589199.<anonymous> (HomeScreen.kt:412)");
            }
            TextKt.m10784TextNvy7gAk("预约设置", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
