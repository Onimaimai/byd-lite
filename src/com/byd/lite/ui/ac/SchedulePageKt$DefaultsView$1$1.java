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
import java.util.ArrayList;
import java.util.Iterator;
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
import top.yukonga.miuix.kmp.theme.MiuixTheme;

/* JADX INFO: compiled from: SchedulePage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SchedulePageKt$DefaultsView$1$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ RemoteAcDefaults $defaults;
    final /* synthetic */ Function1<RemoteAcDefaults, Unit> $onChange;

    /* JADX WARN: Multi-variable type inference failed */
    SchedulePageKt$DefaultsView$1$1(RemoteAcDefaults remoteAcDefaults, Function1<? super RemoteAcDefaults, Unit> function1) {
        this.$defaults = remoteAcDefaults;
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
            ComposerKt.traceEventStart(1264089449, i, -1, "com.byd.lite.ui.ac.DefaultsView.<anonymous>.<anonymous> (SchedulePage.kt:744)");
        }
        SchedulePageKt.m8612Label8V94_ZQ("在 App 内直接点「远程开空调」时使用的参数；修改后立即生效。", MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11032getOnBackgroundVariant0d7_KjU(), 13, false, null, composer, 390, 24);
        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(12.0f)), composer, 6);
        SchedulePageKt.FieldTitle("空调温度", composer, 6);
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(8.0f));
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        final Function1<RemoteAcDefaults, Unit> function1 = this.$onChange;
        final RemoteAcDefaults remoteAcDefaults = this.$defaults;
        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, centerVertically, composer, 54);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        composer.startReplaceGroup(17731490);
        boolean zChanged = composer.changed(function1) | composer.changedInstance(remoteAcDefaults);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt$DefaultsView$1$1.0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SchedulePageKt$DefaultsView$1$1.invoke$lambda$5$lambda$1$lambda$0(function1, remoteAcDefaults);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        SchedulePageKt.Chip("－", false, null, (Function0) objRememberedValue, composer, 54, 4);
        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
        Alignment center = Alignment.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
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
        Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM4465constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
            composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
        }
        Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        SchedulePageKt.m8612Label8V94_ZQ(remoteAcDefaults.getTempC() + " °C", MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composer, 3456, 16);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.startReplaceGroup(17741538);
        boolean zChanged2 = composer.changed(function1) | composer.changedInstance(remoteAcDefaults);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt$DefaultsView$1$1.1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SchedulePageKt$DefaultsView$1$1.invoke$lambda$5$lambda$4$lambda$3(function1, remoteAcDefaults);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        SchedulePageKt.Chip("＋", false, null, (Function0) objRememberedValue2, composer, 54, 4);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(14.0f)), composer, 6);
        SchedulePageKt.FieldTitle("开启时长", composer, 6);
        List list = SchedulePageKt.DURATIONS;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Number) it.next()).intValue() + " 分");
        }
        ArrayList arrayList2 = arrayList;
        int iIndexOf = SchedulePageKt.DURATIONS.indexOf(Integer.valueOf(this.$defaults.getDurationMin()));
        if (iIndexOf < 0) {
            iIndexOf = 0;
        }
        composer.startReplaceGroup(122531321);
        boolean zChanged3 = composer.changed(this.$onChange) | composer.changedInstance(this.$defaults);
        final Function1<RemoteAcDefaults, Unit> function2 = this.$onChange;
        final RemoteAcDefaults remoteAcDefaults2 = this.$defaults;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.byd.lite.ui.ac.SchedulePageKt$DefaultsView$1$1.2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SchedulePageKt$DefaultsView$1$1.invoke$lambda$9$lambda$8(function2, remoteAcDefaults2, ((Integer) obj).intValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        SchedulePageKt.ChoiceGrid(arrayList2, iIndexOf, 5, (Function1) objRememberedValue3, composer, 384);
        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(14.0f)), composer, 6);
        SchedulePageKt.FieldTitle("循环模式", composer, 6);
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"外循环", "内循环"});
        int i2 = this.$defaults.getCycleMode() != 1 ? 1 : 0;
        composer.startReplaceGroup(122540543);
        boolean zChanged4 = composer.changed(this.$onChange) | composer.changedInstance(this.$defaults);
        final Function1<RemoteAcDefaults, Unit> function3 = this.$onChange;
        final RemoteAcDefaults remoteAcDefaults3 = this.$defaults;
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function1() { // from class: com.byd.lite.ui.ac.SchedulePageKt$DefaultsView$1$1.3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SchedulePageKt$DefaultsView$1$1.invoke$lambda$11$lambda$10(function3, remoteAcDefaults3, ((Integer) obj).intValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        SchedulePageKt.ChoiceGrid(listListOf, i2, 2, (Function1) objRememberedValue4, composer, 390);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    static final Unit invoke$lambda$5$lambda$1$lambda$0(Function1 function1, RemoteAcDefaults remoteAcDefaults) {
        function1.invoke(RemoteAcDefaults.copy$default(remoteAcDefaults, RangesKt.coerceIn(remoteAcDefaults.getTempC() - 1, 16, 32), 0, 0, 6, null));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$5$lambda$4$lambda$3(Function1 function1, RemoteAcDefaults remoteAcDefaults) {
        function1.invoke(RemoteAcDefaults.copy$default(remoteAcDefaults, RangesKt.coerceIn(remoteAcDefaults.getTempC() + 1, 16, 32), 0, 0, 6, null));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$9$lambda$8(Function1 function1, RemoteAcDefaults remoteAcDefaults, int i) {
        function1.invoke(RemoteAcDefaults.copy$default(remoteAcDefaults, 0, ((Number) SchedulePageKt.DURATIONS.get(i)).intValue(), 0, 5, null));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$11$lambda$10(Function1 function1, RemoteAcDefaults remoteAcDefaults, int i) {
        function1.invoke(RemoteAcDefaults.copy$default(remoteAcDefaults, 0, 0, i == 0 ? 1 : 2, 3, null));
        return Unit.INSTANCE;
    }
}
