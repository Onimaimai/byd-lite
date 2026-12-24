package com.byd.lite.ui.ac;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulePage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SchedulePageKt$EditView$1$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ AcItem $d;
    final /* synthetic */ Function1<AcItem, Unit> $onChange;

    /* JADX WARN: Multi-variable type inference failed */
    SchedulePageKt$EditView$1$4(AcItem acItem, Function1<? super AcItem, Unit> function1) {
        this.$d = acItem;
        this.$onChange = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1661078084, i, -1, "com.byd.lite.ui.ac.EditView.<anonymous>.<anonymous> (SchedulePage.kt:677)");
        }
        SchedulePageKt.FieldTitle("开启时长", composer, 6);
        List list = SchedulePageKt.DURATIONS;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Number) it.next()).intValue() + " 分");
        }
        ArrayList arrayList2 = arrayList;
        int iIndexOf = SchedulePageKt.DURATIONS.indexOf(Integer.valueOf(this.$d.getDurationMin()));
        if (iIndexOf < 0) {
            iIndexOf = 0;
        }
        composer.startReplaceGroup(-1030162006);
        boolean zChanged = composer.changed(this.$onChange) | composer.changedInstance(this.$d);
        final Function1<AcItem, Unit> function1 = this.$onChange;
        final AcItem acItem = this.$d;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.byd.lite.ui.ac.SchedulePageKt$EditView$1$4.0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SchedulePageKt$EditView$1$4.invoke$lambda$3$lambda$2(function1, acItem, ((Integer) obj).intValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        SchedulePageKt.ChoiceGrid(arrayList2, iIndexOf, 5, (Function1) objRememberedValue, composer, 384);
        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(14.0f)), composer, 6);
        SchedulePageKt.FieldTitle("循环模式", composer, 6);
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"外循环", "内循环"});
        int i2 = this.$d.getCycleMode() != 1 ? 1 : 0;
        composer.startReplaceGroup(-1030152336);
        boolean zChanged2 = composer.changed(this.$onChange) | composer.changedInstance(this.$d);
        final Function1<AcItem, Unit> function2 = this.$onChange;
        final AcItem acItem2 = this.$d;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.byd.lite.ui.ac.SchedulePageKt$EditView$1$4.1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SchedulePageKt$EditView$1$4.invoke$lambda$5$lambda$4(function2, acItem2, ((Integer) obj).intValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        SchedulePageKt.ChoiceGrid(listListOf, i2, 2, (Function1) objRememberedValue2, composer, 390);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    static final Unit invoke$lambda$3$lambda$2(Function1 function1, AcItem acItem, int i) {
        function1.invoke(AcItem.copy$default(acItem, 0, false, null, null, 0, 0, null, ((Number) SchedulePageKt.DURATIONS.get(i)).intValue(), 0, 0, null, 1919, null));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$5$lambda$4(Function1 function1, AcItem acItem, int i) {
        function1.invoke(AcItem.copy$default(acItem, 0, false, null, null, 0, 0, null, 0, 0, i == 0 ? 1 : 2, null, 1535, null));
        return Unit.INSTANCE;
    }
}
