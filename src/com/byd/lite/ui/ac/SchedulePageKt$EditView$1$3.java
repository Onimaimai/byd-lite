package com.byd.lite.ui.ac;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SchedulePage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SchedulePageKt$EditView$1$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ AcItem $d;
    final /* synthetic */ Function1<AcItem, Unit> $onChange;

    /* JADX WARN: Multi-variable type inference failed */
    SchedulePageKt$EditView$1$3(AcItem acItem, Function1<? super AcItem, Unit> function1) {
        this.$d = acItem;
        this.$onChange = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final void invoke(ColumnScope SectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        if ((i & 17) != 16 || !composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(954481855, i, -1, "com.byd.lite.ui.ac.EditView.<anonymous>.<anonymous> (SchedulePage.kt:644)");
            }
            SchedulePageKt.FieldTitle("重复", composer, 6);
            List list = SchedulePageKt.REPEAT_LABELS;
            ?? r8 = 0;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(SchedulePageKt.REPEATS.indexOf(this.$d.getRepeat()), 0);
            composer.startReplaceGroup(-1030207280);
            boolean zChangedInstance = composer.changedInstance(this.$d) | composer.changed(this.$onChange);
            final AcItem acItem = this.$d;
            final Function1<AcItem, Unit> function1 = this.$onChange;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.byd.lite.ui.ac.SchedulePageKt$EditView$1$3.0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SchedulePageKt$EditView$1$3.invoke$lambda$2$lambda$1(acItem, function1, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            SchedulePageKt.ChoiceGrid(list, iCoerceAtLeast, 3, (Function1) objRememberedValue, composer, 384);
            Composer composer2 = composer;
            if (Intrinsics.areEqual(this.$d.getRepeat(), "CUSTOM")) {
                SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(10.0f)), composer2, 6);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(6.0f));
                final AcItem acItem2 = this.$d;
                final Function1<AcItem, Unit> function2 = this.$onChange;
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                int i2 = -1323940314;
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                String str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                Composer composerM4465constructorimpl = Updater.m4465constructorimpl(composer2);
                Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM4465constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                composer2.startReplaceGroup(266729349);
                final int i3 = 1;
                while (i3 < 8) {
                    final boolean zContains = acItem2.getWeekdays().contains(Integer.valueOf(i3));
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r8);
                    ComposerKt.sourceInformationMarkerStart(composer2, i2, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, r8);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM4465constructorimpl2 = Updater.m4465constructorimpl(composer2);
                    Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM4465constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    String str2 = SchedulePageKt.DAY_NAMES[i3 - 1];
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composer2.startReplaceGroup(1193519841);
                    boolean zChanged = composer2.changed(zContains) | composer2.changedInstance(acItem2) | composer2.changed(i3) | composer2.changed(function2);
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt$EditView$1$3.1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SchedulePageKt$EditView$1$3.invoke$lambda$6$lambda$5$lambda$4$lambda$3(zContains, acItem2, i3, function2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    composer2.endReplaceGroup();
                    SchedulePageKt.Chip(str2, zContains, modifierFillMaxWidth$default2, (Function0) objRememberedValue2, composer2, 384, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    i3++;
                    composer2 = composer;
                    str = str;
                    i2 = -1323940314;
                    r8 = 0;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        composer.skipToGroupEnd();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    static final Unit invoke$lambda$2$lambda$1(AcItem acItem, Function1 function1, int i) {
        List<Integer> listListOf;
        String str = (String) SchedulePageKt.REPEATS.get(i);
        int iHashCode = str.hashCode();
        if (iHashCode != 160654923) {
            if (iHashCode != 160696556) {
                if (iHashCode == 1999208305 && str.equals("CUSTOM")) {
                    List<Integer> weekdays = acItem.getWeekdays();
                    if (weekdays.isEmpty()) {
                        weekdays = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
                    }
                    listListOf = weekdays;
                } else {
                    listListOf = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
                }
            } else if (str.equals("WEEKENDS")) {
                listListOf = CollectionsKt.listOf((Object[]) new Integer[]{6, 7});
            } else {
                listListOf = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
            }
        } else if (str.equals("WEEKDAYS")) {
            listListOf = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5});
        } else {
            listListOf = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
        }
        function1.invoke(AcItem.copy$default(acItem, 0, false, str, listListOf, 0, 0, null, 0, 0, 0, null, 2035, null));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3(boolean z, AcItem acItem, int i, Function1 function1) {
        List listMinus = z ? CollectionsKt.minus(acItem.getWeekdays(), Integer.valueOf(i)) : CollectionsKt.plus((Collection<? extends Integer>) acItem.getWeekdays(), Integer.valueOf(i));
        function1.invoke(AcItem.copy$default(acItem, 0, false, null, listMinus.isEmpty() ? acItem.getWeekdays() : CollectionsKt.sorted(listMinus), 0, 0, null, 0, 0, 0, null, 2039, null));
        return Unit.INSTANCE;
    }
}
