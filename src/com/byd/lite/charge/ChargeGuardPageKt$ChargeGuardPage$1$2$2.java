package com.byd.lite.charge;

import android.content.Context;
import android.content.SharedPreferences;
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
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import com.byd.lite.ui.components.ComponentsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import top.yukonga.miuix.kmp.basic.ButtonKt;
import top.yukonga.miuix.kmp.basic.TextKt;

/* JADX INFO: compiled from: ChargeGuardPage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ChargeGuardPageKt$ChargeGuardPage$1$2$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<Boolean> $enabled$delegate;
    final /* synthetic */ MutableIntState $endMin$delegate;
    final /* synthetic */ SharedPreferences $sp;
    final /* synthetic */ MutableIntState $startMin$delegate;
    final /* synthetic */ MutableState<Boolean> $windowOn$delegate;

    ChargeGuardPageKt$ChargeGuardPage$1$2$2(SharedPreferences sharedPreferences, Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
        this.$sp = sharedPreferences;
        this.$ctx = context;
        this.$windowOn$delegate = mutableState;
        this.$enabled$delegate = mutableState2;
        this.$startMin$delegate = mutableIntState;
        this.$endMin$delegate = mutableIntState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SectionCard, Composer composer, int i) {
        String str;
        final MutableIntState mutableIntState;
        final MutableState<Boolean> mutableState;
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1905755742, i, -1, "com.byd.lite.charge.ChargeGuardPage.<anonymous>.<anonymous>.<anonymous> (ChargeGuardPage.kt:132)");
        }
        boolean zChargeGuardPage$lambda$8 = ChargeGuardPageKt.ChargeGuardPage$lambda$8(this.$windowOn$delegate);
        composer.startReplaceGroup(2143593460);
        boolean zChangedInstance = composer.changedInstance(this.$sp) | composer.changedInstance(this.$ctx);
        final SharedPreferences sharedPreferences = this.$sp;
        final Context context = this.$ctx;
        final MutableState<Boolean> mutableState2 = this.$windowOn$delegate;
        final MutableState<Boolean> mutableState3 = this.$enabled$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$2.0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChargeGuardPageKt$ChargeGuardPage$1$2$2.invoke$lambda$1$lambda$0(sharedPreferences, context, mutableState2, mutableState3, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ChargeGuardPageKt.ToggleRow("仅在指定时间段内守护", zChargeGuardPage$lambda$8, (Function1) objRememberedValue, composer, 6);
        ComponentsKt.m8612InfoRowfWhpE4E("生效时段", ChargeGuardPageKt.windowSummary(ChargeGuardPageKt.ChargeGuardPage$lambda$8(this.$windowOn$delegate), ChargeGuardPageKt.ChargeGuardPage$lambda$11(this.$startMin$delegate), ChargeGuardPageKt.ChargeGuardPage$lambda$14(this.$endMin$delegate)), null, 0L, null, false, composer, 6, 60);
        if (ChargeGuardPageKt.ChargeGuardPage$lambda$8(this.$windowOn$delegate)) {
            str = ChargeGuardPageKt.inWindow(ChargeGuardPageKt.ChargeGuardPage$lambda$11(this.$startMin$delegate), ChargeGuardPageKt.ChargeGuardPage$lambda$14(this.$endMin$delegate)) ? "在时段内，正常守护" : "不在时段内，不会响铃";
        } else {
            str = "全天守护";
        }
        ComponentsKt.m8612InfoRowfWhpE4E("当前状态", str, null, 0L, null, false, composer, 6, 60);
        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(4.0f)), composer, 6);
        Modifier modifierM1052paddingqDBjuR0$default = PaddingKt.m1052paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m8157constructorimpl(4.0f), 7, null);
        Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(8.0f));
        final Context context2 = this.$ctx;
        final SharedPreferences sharedPreferences2 = this.$sp;
        final MutableIntState mutableIntState2 = this.$startMin$delegate;
        final MutableIntState mutableIntState3 = this.$endMin$delegate;
        final MutableState<Boolean> mutableState4 = this.$windowOn$delegate;
        final MutableState<Boolean> mutableState5 = this.$enabled$delegate;
        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1052paddingqDBjuR0$default);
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
        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
        composer.startReplaceGroup(830426791);
        boolean zChangedInstance2 = composer.changedInstance(context2) | composer.changedInstance(sharedPreferences2);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            Object obj = new Function0() { // from class: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$2.1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChargeGuardPageKt$ChargeGuardPage$1$2$2.invoke$lambda$11$lambda$4$lambda$3$lambda$2(context2, mutableIntState2, mutableIntState3, sharedPreferences2, mutableState4);
                }
            };
            composer.updateRememberedValue(obj);
            objRememberedValue2 = obj;
        }
        composer.endReplaceGroup();
        ButtonKt.m10341ButtoneZJyerg((Function0) objRememberedValue2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1511662518, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$2$2$1$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                invoke(rowScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope Button, Composer composer2, int i2) {
                Intrinsics.checkNotNullParameter(Button, "$this$Button");
                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1511662518, i2, -1, "com.byd.lite.charge.ChargeGuardPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChargeGuardPage.kt:157)");
                }
                TextKt.m10784TextNvy7gAk("开始 " + ChargeGuardPageKt.hhmm(ChargeGuardPageKt.ChargeGuardPage$lambda$11(mutableIntState2)), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262142);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, composer, 54), composer, 48, 6, PointerIconCompat.TYPE_GRAB);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default2);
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
        Updater.m4473setimpl(composerM4465constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4473setimpl(composerM4465constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM4465constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
            composerM4465constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM4465constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
        }
        Updater.m4473setimpl(composerM4465constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
        composer.startReplaceGroup(830434888);
        boolean zChangedInstance3 = composer.changedInstance(context2) | composer.changedInstance(sharedPreferences2);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            mutableIntState = mutableIntState3;
            mutableState = mutableState4;
            objRememberedValue3 = new Function0() { // from class: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$2.2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChargeGuardPageKt$ChargeGuardPage$1$2$2.invoke$lambda$11$lambda$7$lambda$6$lambda$5(context2, mutableIntState2, mutableIntState, sharedPreferences2, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        } else {
            mutableIntState = mutableIntState3;
            mutableState = mutableState4;
        }
        composer.endReplaceGroup();
        final MutableState<Boolean> mutableState6 = mutableState;
        ButtonKt.m10341ButtoneZJyerg((Function0) objRememberedValue3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1423697581, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$2$2$2$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                invoke(rowScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope Button, Composer composer2, int i2) {
                Intrinsics.checkNotNullParameter(Button, "$this$Button");
                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1423697581, i2, -1, "com.byd.lite.charge.ChargeGuardPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChargeGuardPage.kt:162)");
                }
                TextKt.m10784TextNvy7gAk("结束 " + ChargeGuardPageKt.hhmm(ChargeGuardPageKt.ChargeGuardPage$lambda$14(mutableIntState)), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262142);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, composer, 54), composer, 48, 6, PointerIconCompat.TYPE_GRAB);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierWeight$default3 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default3);
        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor4);
        } else {
            composer.useNode();
        }
        Composer composerM4465constructorimpl4 = Updater.m4465constructorimpl(composer);
        Updater.m4473setimpl(composerM4465constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4473setimpl(composerM4465constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM4465constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
            composerM4465constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM4465constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
        }
        Updater.m4473setimpl(composerM4465constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
        composer.startReplaceGroup(830443203);
        boolean zChangedInstance4 = composer.changedInstance(sharedPreferences2) | composer.changedInstance(context2);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function0() { // from class: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$2.3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChargeGuardPageKt$ChargeGuardPage$1$2$2.invoke$lambda$11$lambda$10$lambda$9$lambda$8(sharedPreferences2, context2, mutableState6, mutableState5);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        ButtonKt.m10341ButtoneZJyerg((Function0) objRememberedValue4, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableSingletons$ChargeGuardPageKt.INSTANCE.m8588getLambda2$main(), composer, 48, 6, PointerIconCompat.TYPE_GRAB);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    static final Unit invoke$lambda$1$lambda$0(SharedPreferences sharedPreferences, Context context, MutableState mutableState, MutableState mutableState2, boolean z) {
        ChargeGuardPageKt.ChargeGuardPage$lambda$9(mutableState, z);
        sharedPreferences.edit().putBoolean("window_enabled", z).apply();
        ChargeGuardPageKt.ChargeGuardPage$resetSession(sharedPreferences);
        if (!z) {
            ChargeGuard.stopRing(context);
        }
        if (ChargeGuardPageKt.ChargeGuardPage$lambda$2(mutableState2)) {
            ChargeGuardReceiver.schedule(context);
        }
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$11$lambda$4$lambda$3$lambda$2(Context context, MutableIntState mutableIntState, MutableIntState mutableIntState2, SharedPreferences sharedPreferences, MutableState mutableState) {
        ChargeGuardPageKt.ChargeGuardPage$openPicker(context, mutableIntState, mutableIntState2, sharedPreferences, mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$11$lambda$7$lambda$6$lambda$5(Context context, MutableIntState mutableIntState, MutableIntState mutableIntState2, SharedPreferences sharedPreferences, MutableState mutableState) {
        ChargeGuardPageKt.ChargeGuardPage$openPicker(context, mutableIntState, mutableIntState2, sharedPreferences, mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$11$lambda$10$lambda$9$lambda$8(SharedPreferences sharedPreferences, Context context, MutableState mutableState, MutableState mutableState2) {
        ChargeGuardPageKt.ChargeGuardPage$lambda$9(mutableState, false);
        sharedPreferences.edit().putBoolean("window_enabled", false).apply();
        ChargeGuardPageKt.ChargeGuardPage$resetSession(sharedPreferences);
        if (ChargeGuardPageKt.ChargeGuardPage$lambda$2(mutableState2)) {
            ChargeGuardReceiver.schedule(context);
        }
        return Unit.INSTANCE;
    }
}
