package com.byd.lite.ui.ac;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SchedulePage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SchedulePageKt$EditView$1$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ AcItem $d;
    final /* synthetic */ Function1<AcItem, Unit> $onChange;

    /* JADX WARN: Multi-variable type inference failed */
    SchedulePageKt$EditView$1$1(AcItem acItem, Function1<? super AcItem, Unit> function1) {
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
            ComposerKt.traceEventStart(2011036919, i, -1, "com.byd.lite.ui.ac.EditView.<anonymous>.<anonymous> (SchedulePage.kt:573)");
        }
        SchedulePageKt.FieldTitle("动作", composer, 6);
        List list = SchedulePageKt.ACTIONS;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AcScheduleEngine.INSTANCE.actionLabel((String) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(SchedulePageKt.ACTIONS.indexOf(this.$d.getAction()), 0);
        composer.startReplaceGroup(-1030302109);
        boolean zChanged = composer.changed(this.$onChange) | composer.changedInstance(this.$d);
        final Function1<AcItem, Unit> function1 = this.$onChange;
        final AcItem acItem = this.$d;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.byd.lite.ui.ac.SchedulePageKt$EditView$1$1.0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SchedulePageKt$EditView$1$1.invoke$lambda$2$lambda$1(function1, acItem, ((Integer) obj).intValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        SchedulePageKt.ChoiceGrid(arrayList2, iCoerceAtLeast, 3, (Function1) objRememberedValue, composer, 384);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    static final Unit invoke$lambda$2$lambda$1(Function1 function1, AcItem acItem, int i) {
        function1.invoke(AcItem.copy$default(acItem, 0, false, null, null, 0, 0, (String) SchedulePageKt.ACTIONS.get(i), 0, 0, 0, null, 1983, null));
        return Unit.INSTANCE;
    }
}
