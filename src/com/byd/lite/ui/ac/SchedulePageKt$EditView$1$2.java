package com.byd.lite.ui.ac;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.window.core.layout.WindowSizeClass;
import java.util.ArrayList;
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
import top.yukonga.miuix.kmp.theme.MiuixTheme;

/* JADX INFO: compiled from: SchedulePage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SchedulePageKt$EditView$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ AcItem $d;
    final /* synthetic */ Function1<AcItem, Unit> $onChange;
    final /* synthetic */ Function3<Integer, Integer, Function2<? super Integer, ? super Integer, Unit>, Unit> $onPickTime;
    final /* synthetic */ List<Integer> $points;

    /* JADX WARN: Multi-variable type inference failed */
    SchedulePageKt$EditView$1$2(List<Integer> list, Function3<? super Integer, ? super Integer, ? super Function2<? super Integer, ? super Integer, Unit>, Unit> function3, Function1<? super AcItem, Unit> function1, AcItem acItem) {
        this.$points = list;
        this.$onPickTime = function3;
        this.$onChange = function1;
        this.$d = acItem;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SectionCard, Composer composer, int i) {
        Object obj;
        final Function1<AcItem, Unit> function1;
        final AcItem acItem;
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        if ((i & 17) != 16 || !composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(718312032, i, -1, "com.byd.lite.ui.ac.EditView.<anonymous>.<anonymous> (SchedulePage.kt:585)");
            }
            SchedulePageKt.FieldTitle("启动时间（可多个）", composer, 6);
            composer.startReplaceGroup(-1030291540);
            final List<Integer> list = this.$points;
            final Function3<Integer, Integer, Function2<? super Integer, ? super Integer, Unit>, Unit> function3 = this.$onPickTime;
            Function1<AcItem, Unit> function2 = this.$onChange;
            AcItem acItem2 = this.$d;
            int i2 = 0;
            final int i3 = 0;
            for (Object obj2 : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final int iIntValue = ((Number) obj2).intValue();
                Modifier modifierM1050paddingVpY3zN4$default = PaddingKt.m1050paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8157constructorimpl(2.0f), 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, i2);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1050paddingVpY3zN4$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM4465constructorimpl = Updater.m4465constructorimpl(composer);
                Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM4465constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifierClip = ClipKt.clip(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(12.0f)));
                composer.startReplaceGroup(1193422224);
                boolean zChanged = composer.changed(function3) | composer.changed(iIntValue) | composer.changedInstance(list) | composer.changed(i3) | composer.changed(function2) | composer.changedInstance(acItem2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function1<AcItem, Unit> function4 = function2;
                    final AcItem acItem3 = acItem2;
                    obj = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt$EditView$1$2.1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SchedulePageKt$EditView$1$2.invoke$lambda$9$lambda$8$lambda$2$lambda$1(function3, iIntValue, list, i3, function4, acItem3);
                        }
                    };
                    function1 = function4;
                    acItem = acItem3;
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                    function1 = function2;
                    acItem = acItem2;
                }
                composer.endReplaceGroup();
                final int i5 = i3;
                Modifier modifierM1050paddingVpY3zN4$default2 = PaddingKt.m1050paddingVpY3zN4$default(ClickableKt.m319clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) obj, 7, null), 0.0f, Dp.m8157constructorimpl(8.0f), 1, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM1050paddingVpY3zN4$default2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM4465constructorimpl2 = Updater.m4465constructorimpl(composer);
                Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM4465constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Function3<Integer, Integer, Function2<? super Integer, ? super Integer, Unit>, Unit> function5 = function3;
                SchedulePageKt.m8612Label8V94_ZQ(SchedulePageKt.minuteLabel(iIntValue), MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11031getOnBackground0d7_KjU(), 26, true, RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 3456, 0);
                SchedulePageKt.m8612Label8V94_ZQ("点击修改", MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11052getPrimary0d7_KjU(), 13, false, null, composer, 390, 24);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.startReplaceGroup(1193451473);
                if (list.size() > 1) {
                    Modifier modifierClip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(10.0f)));
                    composer.startReplaceGroup(1193457338);
                    boolean zChanged2 = composer.changed(function1) | composer.changedInstance(acItem) | composer.changedInstance(list) | composer.changed(i5);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt$EditView$1$2.2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SchedulePageKt$EditView$1$2.invoke$lambda$9$lambda$8$lambda$6$lambda$5(function1, acItem, list, i5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    Modifier modifierM1049paddingVpY3zN4 = PaddingKt.m1049paddingVpY3zN4(ClickableKt.m319clickableXHw0xAI$default(modifierClip2, false, null, null, (Function0) objRememberedValue2, 7, null), Dp.m8157constructorimpl(12.0f), Dp.m8157constructorimpl(10.0f));
                    ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM1049paddingVpY3zN4);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor3);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM4465constructorimpl3 = Updater.m4465constructorimpl(composer);
                    Updater.m4473setimpl(composerM4465constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM4465constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM4465constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM4465constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    SchedulePageKt.m8612Label8V94_ZQ("✕", MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11032getOnBackgroundVariant0d7_KjU(), 15, false, null, composer, 390, 24);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                function3 = function5;
                i2 = 0;
                function2 = function1;
                acItem2 = acItem;
                i3 = i4;
            }
            composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(6.0f)), composer, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(-1030226521);
            boolean zChangedInstance = composer.changedInstance(this.$points) | composer.changed(this.$onPickTime) | composer.changed(this.$onChange) | composer.changedInstance(this.$d);
            final List<Integer> list2 = this.$points;
            final Function3<Integer, Integer, Function2<? super Integer, ? super Integer, Unit>, Unit> function6 = this.$onPickTime;
            final Function1<AcItem, Unit> function7 = this.$onChange;
            final AcItem acItem4 = this.$d;
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt$EditView$1$2.3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SchedulePageKt$EditView$1$2.invoke$lambda$12$lambda$11(list2, function6, function7, acItem4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            SchedulePageKt.Chip("＋ 添加时间点", false, modifierFillMaxWidth$default, (Function0) objRememberedValue3, composer, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        composer.skipToGroupEnd();
    }

    static final Unit invoke$lambda$9$lambda$8$lambda$2$lambda$1(Function3 function3, int i, final List list, final int i2, final Function1 function1, final AcItem acItem) {
        function3.invoke(Integer.valueOf(i / 60), Integer.valueOf(i % 60), new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt$EditView$1$2.0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SchedulePageKt$EditView$1$2.invoke$lambda$9$lambda$8$lambda$2$lambda$1$lambda$0(list, i2, function1, acItem, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$9$lambda$8$lambda$2$lambda$1$lambda$0(List list, int i, Function1 function1, AcItem acItem, int i2, int i3) {
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.set(i, Integer.valueOf((i2 * 60) + i3));
        function1.invoke(SchedulePageKt.withTimes(acItem, mutableList));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$9$lambda$8$lambda$6$lambda$5(Function1 function1, AcItem acItem, List list, int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((Number) obj).intValue();
            if (i2 != i) {
                arrayList.add(obj);
            }
            i2 = i3;
        }
        function1.invoke(SchedulePageKt.withTimes(acItem, arrayList));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$12$lambda$11(final List list, Function3 function3, final Function1 function1, final AcItem acItem) {
        Integer num = (Integer) CollectionsKt.lastOrNull(list);
        int iIntValue = ((num != null ? num.intValue() : WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND) + 60) % 1440;
        function3.invoke(Integer.valueOf(iIntValue / 60), Integer.valueOf(iIntValue % 60), new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt$EditView$1$2.4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SchedulePageKt$EditView$1$2.invoke$lambda$12$lambda$11$lambda$10(list, function1, acItem, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$12$lambda$11$lambda$10(List list, Function1 function1, AcItem acItem, int i, int i2) {
        int i3 = (i * 60) + i2;
        if (!list.contains(Integer.valueOf(i3))) {
            function1.invoke(SchedulePageKt.withTimes(acItem, CollectionsKt.plus((Collection<? extends Integer>) list, Integer.valueOf(i3))));
        }
        return Unit.INSTANCE;
    }
}
