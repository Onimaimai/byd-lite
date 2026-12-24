package com.byd.lite.ui.ac;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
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
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.byd.lite.ui.components.ComponentsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import top.yukonga.miuix.kmp.theme.MiuixTheme;

/* JADX INFO: compiled from: SchedulePage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SchedulePageKt$SchedulePage$11$6 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<Boolean> $diagExpanded$delegate;
    final /* synthetic */ MutableIntState $diagRefresh$delegate;

    SchedulePageKt$SchedulePage$11$6(MutableState<Boolean> mutableState, MutableIntState mutableIntState, Context context) {
        this.$diagExpanded$delegate = mutableState;
        this.$diagRefresh$delegate = mutableIntState;
        this.$ctx = context;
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
                ComposerKt.traceEventStart(1022959240, i, -1, "com.byd.lite.ui.ac.SchedulePage.<anonymous>.<anonymous> (SchedulePage.kt:499)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(-1705914648);
            final MutableState<Boolean> mutableState = this.$diagExpanded$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt$SchedulePage$11$6.0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SchedulePageKt$SchedulePage$11$6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Modifier modifierM1050paddingVpY3zN4$default = PaddingKt.m1050paddingVpY3zN4$default(ClickableKt.m319clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) objRememberedValue, 7, null), 0.0f, Dp.m8157constructorimpl(4.0f), 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            MutableState<Boolean> mutableState2 = this.$diagExpanded$delegate;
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
            SchedulePageKt.m8612Label8V94_ZQ("运行状态", MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11031getOnBackground0d7_KjU(), 15, true, RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 3462, 0);
            SchedulePageKt.m8612Label8V94_ZQ(SchedulePageKt.SchedulePage$lambda$39(mutableState2) ? "收起 ▲" : "展开 ▼", MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11032getOnBackgroundVariant0d7_KjU(), 13, false, null, composer, 384, 24);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (SchedulePageKt.SchedulePage$lambda$39(this.$diagExpanded$delegate)) {
                SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(6.0f)), composer, 6);
                int iSchedulePage$lambda$42 = SchedulePageKt.SchedulePage$lambda$42(this.$diagRefresh$delegate);
                composer.startReplaceGroup(-1705892784);
                boolean zChanged = composer.changed(iSchedulePage$lambda$42);
                Context context = this.$ctx;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = context.getSharedPreferences(AcScheduleEngine.PREF_DIAG, 0);
                    composer.updateRememberedValue(objRememberedValue2);
                }
                SharedPreferences sharedPreferences = (SharedPreferences) objRememberedValue2;
                composer.endReplaceGroup();
                String string = sharedPreferences.getString("last_trigger_at", "—");
                ComponentsKt.m8624InfoRowfWhpE4E("上次触发", string == null ? "—" : string, null, 0L, null, false, composer, 6, 60);
                String string2 = sharedPreferences.getString("last_action", "—");
                ComponentsKt.m8624InfoRowfWhpE4E("预约动作", string2 == null ? "—" : string2, null, 0L, null, false, composer, 6, 60);
                String string3 = sharedPreferences.getString("last_result", "—");
                ComponentsKt.m8624InfoRowfWhpE4E("上次结果", string3 == null ? "—" : string3, null, 0L, null, false, composer, 6, 60);
                String string4 = sharedPreferences.getString("last_finish_at", null);
                composer.startReplaceGroup(-1705878468);
                String str = string4;
                if (str != null && str.length() != 0) {
                    ComponentsKt.m8624InfoRowfWhpE4E("完成时间", string4, null, 0L, null, false, composer, 6, 60);
                }
                composer.endReplaceGroup();
                String string5 = sharedPreferences.getString("last_error", null);
                composer.startReplaceGroup(-1705874314);
                String str2 = string5;
                if (str2 != null && str2.length() != 0) {
                    ComponentsKt.m8624InfoRowfWhpE4E("上次异常", string5, null, 0L, null, false, composer, 6, 60);
                }
                composer.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(4.0f)), composer, 6);
                SchedulePageKt.m8612Label8V94_ZQ("原始参数", MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composer, 390, 24);
                String string6 = sharedPreferences.getString("last_params", "—");
                if (string6 == null) {
                    string6 = "—";
                }
                SchedulePageKt.m8612Label8V94_ZQ(string6, MiuixTheme.INSTANCE.getColorScheme(composer, 0).m11032getOnBackgroundVariant0d7_KjU(), 11, false, null, composer, 384, 24);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        composer.skipToGroupEnd();
    }

    static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        SchedulePageKt.SchedulePage$lambda$40(mutableState, !SchedulePageKt.SchedulePage$lambda$39(mutableState));
        return Unit.INSTANCE;
    }
}
