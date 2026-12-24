package com.byd.lite.ui.ac;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import top.yukonga.miuix.kmp.basic.TextKt;
import top.yukonga.miuix.kmp.theme.MiuixTheme;

/* JADX INFO: compiled from: SchedulePage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class ComposableSingletons$SchedulePageKt {
    public static final ComposableSingletons$SchedulePageKt INSTANCE = new ComposableSingletons$SchedulePageKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static Function3<ColumnScope, Composer, Integer, Unit> f59lambda1 = ComposableLambdaKt.composableLambdaInstance(-1675209756, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.byd.lite.ui.ac.ComposableSingletons$SchedulePageKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SectionCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
            if ((i & 17) != 16 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1675209756, i, -1, "com.byd.lite.ui.ac.ComposableSingletons$SchedulePageKt.lambda-1.<anonymous> (SchedulePage.kt:382)");
                }
                SchedulePageKt.m8612Label8V94_ZQ("暂无预约", MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11031getOnBackground0d7_KjU(), 15, true, null, composer, 3462, 16);
                SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(4.0f)), composer, 6);
                SchedulePageKt.m8612Label8V94_ZQ("可以设置每天固定时间自动开空调、解锁或上锁。", MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11032getOnBackgroundVariant0d7_KjU(), 13, false, null, composer, 390, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f60lambda2 = ComposableLambdaKt.composableLambdaInstance(1799701514, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.byd.lite.ui.ac.ComposableSingletons$SchedulePageKt$lambda-2$1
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
                ComposerKt.traceEventStart(1799701514, i, -1, "com.byd.lite.ui.ac.ComposableSingletons$SchedulePageKt.lambda-2.<anonymous> (SchedulePage.kt:474)");
            }
            TextKt.m10796TextNvy7gAk("＋ 新建预约", null, 0L, null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 1, false, 0, 0, null, null, composer, 24582, 3456, 249838);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f61lambda3 = ComposableLambdaKt.composableLambdaInstance(-1358251806, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.byd.lite.ui.ac.ComposableSingletons$SchedulePageKt$lambda-3$1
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
                ComposerKt.traceEventStart(-1358251806, i, -1, "com.byd.lite.ui.ac.ComposableSingletons$SchedulePageKt.lambda-3.<anonymous> (SchedulePage.kt:697)");
            }
            TextKt.m10796TextNvy7gAk("保存", null, 0L, null, TextUnitKt.getSp(16), null, null, null, 0L, null, null, 0L, 1, false, 0, 0, null, null, composer, 24582, 3456, 249838);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$main, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m8608getLambda1$main() {
        return f59lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$main, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8609getLambda2$main() {
        return f60lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$main, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8610getLambda3$main() {
        return f61lambda3;
    }
}
