package com.byd.lite.ui.ac;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import top.yukonga.miuix.kmp.basic.SwitchKt;
import top.yukonga.miuix.kmp.theme.MiuixTheme;

/* JADX INFO: compiled from: SchedulePage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SchedulePageKt$SchedulePage$11$2$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ AcItem $current;
    final /* synthetic */ MutableState<List<AcItem>> $items$delegate;
    final /* synthetic */ long $now;
    final /* synthetic */ List<Integer> $points;

    SchedulePageKt$SchedulePage$11$2$2(AcItem acItem, Context context, long j, List<Integer> list, MutableState<List<AcItem>> mutableState) {
        this.$current = acItem;
        this.$ctx = context;
        this.$now = j;
        this.$points = list;
        this.$items$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        if ((i & 17) != 16 || !composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2110069795, i, -1, "com.byd.lite.ui.ac.SchedulePage.<anonymous>.<anonymous>.<anonymous> (SchedulePage.kt:402)");
            }
            Modifier modifierM1050paddingVpY3zN4$default = PaddingKt.m1050paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8157constructorimpl(4.0f), 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            final AcItem acItem = this.$current;
            final Context context = this.$ctx;
            long j = this.$now;
            List<Integer> list = this.$points;
            final MutableState<List<AcItem>> mutableState = this.$items$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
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
            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4465constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4473setimpl(composerM4465constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4465constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM4465constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM4465constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m4473setimpl(composerM4465constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            List<Integer> list2 = list;
            composer.startReplaceGroup(252698039);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.byd.lite.ui.ac.SchedulePageKt$SchedulePage$11$2$2.0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SchedulePageKt$SchedulePage$11$2$2.invoke$lambda$7$lambda$3$lambda$2$lambda$1$lambda$0(((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            SchedulePageKt.m8612Label8V94_ZQ(CollectionsKt.joinToString$default(list2, str, null, null, 0, null, (Function1) objRememberedValue, 30, null), MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11031getOnBackground0d7_KjU(), list.size() > 1 ? 22 : 28, true, rowScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), composer, 3072, 0);
            SpacerKt.Spacer(PaddingKt.m1050paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f), 0.0f, 2, null), composer, 6);
            SchedulePageKt.ActionBadge(acItem.getAction(), composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(4.0f)), composer, 6);
            SchedulePageKt.m8612Label8V94_ZQ(AcScheduleEngine.INSTANCE.repeatLabel(acItem), MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11032getOnBackgroundVariant0d7_KjU(), 13, false, null, composer, 384, 24);
            composer.startReplaceGroup(172411528);
            if (Intrinsics.areEqual(acItem.getAction(), AcScheduleEngine.ACTION_AC_ON)) {
                SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(2.0f)), composer, 6);
                SchedulePageKt.m8612Label8V94_ZQ(acItem.getTempC() + "°C · " + acItem.getDurationMin() + " 分钟 · " + SchedulePageKt.cycleLabel(acItem.getCycleMode()), MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11032getOnBackgroundVariant0d7_KjU(), 13, false, null, composer, 384, 24);
            }
            composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(4.0f)), composer, 6);
            if (acItem.getEnabled()) {
                composer.startReplaceGroup(1050361590);
                SchedulePageKt.m8612Label8V94_ZQ("下次 " + SchedulePageKt.nextTriggerLabel(acItem, j), MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11052getPrimary0d7_KjU(), 12, false, null, composer, 384, 24);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1050623881);
                SchedulePageKt.m8612Label8V94_ZQ("已关闭", MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composer, 390, 24);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean enabled = acItem.getEnabled();
            composer.startReplaceGroup(449665841);
            boolean zChangedInstance = composer.changedInstance(context) | composer.changedInstance(acItem);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.byd.lite.ui.ac.SchedulePageKt$SchedulePage$11$2$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SchedulePageKt$SchedulePage$11$2$2.invoke$lambda$7$lambda$6$lambda$5(mutableState, acItem, context, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            SwitchKt.Switch(enabled, (Function1) objRememberedValue2, null, null, false, composer, 0, 28);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        composer.skipToGroupEnd();
    }

    static final CharSequence invoke$lambda$7$lambda$3$lambda$2$lambda$1$lambda$0(int i) {
        return SchedulePageKt.minuteLabel(i);
    }

    static final Unit invoke$lambda$7$lambda$6$lambda$5(MutableState mutableState, AcItem acItem, Context context, boolean z) {
        List<AcItem> listSchedulePage$lambda$24 = SchedulePageKt.SchedulePage$lambda$24(mutableState);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSchedulePage$lambda$24, 10));
        for (AcItem acItemCopy$default : listSchedulePage$lambda$24) {
            if (acItemCopy$default.getId() == acItem.getId()) {
                acItemCopy$default = AcItem.copy$default(acItemCopy$default, 0, z, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
            }
            arrayList.add(acItemCopy$default);
        }
        SchedulePageKt.SchedulePage$persist(context, mutableState, arrayList);
        return Unit.INSTANCE;
    }
}
