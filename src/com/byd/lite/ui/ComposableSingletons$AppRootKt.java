package com.byd.lite.ui;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.VectorResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.byd.lite.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import top.yukonga.miuix.kmp.basic.IconKt;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
public final class ComposableSingletons$AppRootKt {
    public static final ComposableSingletons$AppRootKt INSTANCE = new ComposableSingletons$AppRootKt();

    /* JADX INFO: renamed from: lambda$-1541677766, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f51lambda$1541677766 = ComposableLambdaKt.composableLambdaInstance(-1541677766, false, new Function2() { // from class: com.byd.lite.ui.ComposableSingletons$AppRootKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AppRootKt.lambda__1541677766$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1541677766$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8596getLambda$1541677766$app() {
        return f51lambda$1541677766;
    }

    static final Unit lambda__1541677766$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@2157L42,56@2093L261:AppRoot.kt#ksmn8a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1541677766, i, -1, "com.byd.lite.ui.ComposableSingletons$AppRootKt.lambda$-1541677766.<anonymous> (AppRoot.kt:56)");
            }
            IconKt.m10499Iconww6aTOc(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, R.drawable.ic_nav_settings, composer, 6), "设置", SizeKt.m1115size3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(24.0f)), 0L, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
