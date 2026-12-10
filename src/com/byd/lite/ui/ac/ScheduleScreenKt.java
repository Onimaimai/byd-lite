package com.byd.lite.ui.ac;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.PointerIconCompat;
import com.byd.lite.ui.components.ComponentsKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import top.yukonga.miuix.kmp.basic.ButtonKt;
import top.yukonga.miuix.kmp.basic.CardKt;
import top.yukonga.miuix.kmp.basic.NumberPickerKt;
import top.yukonga.miuix.kmp.basic.SwitchKt;
import top.yukonga.miuix.kmp.basic.TextKt;
import top.yukonga.miuix.kmp.theme.MiuixTheme;

/* JADX INFO: compiled from: ScheduleScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a\u001f\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\b\u001aM\u0010\r\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000e0\u00040\u00012\u0006\u0010\u0010\u001a\u0002H\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u00020\u00070\u0012H\u0003b\u0002\b\t¢\u0006\u0002\u0010\u0013\u001a[\u0010\u0014\u001a\u00020\u00072\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00040\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0012H\u0003b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\u0017\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00040\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u008e\u0002"}, d2 = {"DURATIONS", "", "", "WEEKDAY_LABELS", "Lkotlin/Pair;", "", "ScheduleScreen", "", "(Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ChoiceRow", "T", "options", "selected", "onSelect", "Lkotlin/Function1;", "(Ljava/util/List;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "MultiChipRow", "", "onToggle", "(Ljava/util/List;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app", "s", "Lcom/byd/lite/ui/ac/AcSchedule;"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ScheduleScreenKt {
    private static final List<Integer> DURATIONS = CollectionsKt.listOf((Object[]) new Integer[]{10, 15, 20, 25, 30});
    private static final List<Pair<Integer, String>> WEEKDAY_LABELS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(1, "一"), TuplesKt.to(2, "二"), TuplesKt.to(3, "三"), TuplesKt.to(4, "四"), TuplesKt.to(5, "五"), TuplesKt.to(6, "六"), TuplesKt.to(7, "日")});

    static final Unit ChoiceRow$lambda$1(List list, Object obj, Function1 function1, int i, Composer composer, int i2) {
        ChoiceRow(list, obj, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MultiChipRow$lambda$1(List list, Set set, Function1 function1, int i, Composer composer, int i2) {
        MultiChipRow(list, set, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ScheduleScreen$lambda$4(int i, Composer composer, int i2) {
        ScheduleScreen(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ScheduleScreen(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1243249934);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ScheduleScreen)44@1798L7,45@1819L58,51@2082L4412,47@1883L4611:ScheduleScreen.kt#k8u622");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1243249934, i, -1, "com.byd.lite.ui.ac.ScheduleScreen (ScheduleScreen.kt:43)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 762280744, "CC(remember):ScheduleScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AcScheduleStore.INSTANCE.load(context), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM1042PaddingValuesYgX7TsA = PaddingKt.m1042PaddingValuesYgX7TsA(Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 762293514, "CC(remember):ScheduleScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleScreenKt.ScheduleScreen$lambda$3$0(context, mutableState, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LazyDslKt.LazyColumn(modifierFillMaxWidth$default, null, paddingValuesM1042PaddingValuesYgX7TsA, false, horizontalOrVerticalM740spacedBy0680j_4, null, null, false, null, (Function1) objRememberedValue2, composerStartRestartGroup, 24966, 490);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduleScreenKt.ScheduleScreen$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final AcSchedule ScheduleScreen$lambda$1(MutableState<AcSchedule> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0(final Context context, final MutableState mutableState, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-784053287, true, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ScheduleScreenKt.ScheduleScreen$lambda$3$0$0(context, mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-904689790, true, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ScheduleScreenKt.ScheduleScreen$lambda$3$0$1(mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1580373921, true, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ScheduleScreenKt.ScheduleScreen$lambda$3$0$2(mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-229529664, true, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ScheduleScreenKt.ScheduleScreen$lambda$3$0$3(mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-2039433249, true, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ScheduleScreenKt.ScheduleScreen$lambda$3$0$4(context, mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$0(final Context context, final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C53@2123L647,53@2111L659:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-784053287, i, -1, "com.byd.lite.ui.ac.ScheduleScreen.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:53)");
            }
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(-628166016, true, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ScheduleScreenKt.ScheduleScreen$lambda$3$0$0$0(context, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$0$0(final Context context, final MutableState mutableState, ColumnScope SectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        ComposerKt.sourceInformation(composer, "C54@2141L615:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-628166016, i, -1, "com.byd.lite.ui.ac.ScheduleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:54)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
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
            Updater.m4473setimpl(composerM4465constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 249136441, "C59@2380L17,62@2513L202,60@2418L320:ScheduleScreen.kt#k8u622");
            ComponentsKt.CardTitle("启用预约", null, composer, 6, 2);
            boolean enabled = ScheduleScreen$lambda$1(mutableState).getEnabled();
            ComposerKt.sourceInformationMarkerStart(composer, -1377432562, "CC(remember):ScheduleScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleScreenKt.ScheduleScreen$lambda$3$0$0$0$0$0$0(context, mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SwitchKt.Switch(enabled, (Function1) objRememberedValue, null, null, false, composer, 0, 28);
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$0$0$0$0$0(Context context, MutableState mutableState, boolean z) {
        mutableState.setValue(AcSchedule.copy$default(ScheduleScreen$lambda$1(mutableState), z, null, null, 0, 0, 0, 0, 0, 254, null));
        AcScheduleStore.INSTANCE.save(context, ScheduleScreen$lambda$1(mutableState));
        AcScheduler.INSTANCE.apply(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$1(final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C73@2821L1013,73@2809L1025:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-904689790, i, -1, "com.byd.lite.ui.ac.ScheduleScreen.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:73)");
            }
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(-1420877719, true, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ScheduleScreenKt.ScheduleScreen$lambda$3$0$1$0(mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$1$0(final MutableState mutableState, ColumnScope SectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        ComposerKt.sourceInformation(composer, "C74@2839L15,75@2871L30,79@3072L27,76@2918L200:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1420877719, i, -1, "com.byd.lite.ui.ac.ScheduleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:74)");
            }
            ComponentsKt.CardTitle("重复", null, composer, 6, 2);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(10.0f)), composer, 6);
            EnumEntries<AcRepeat> entries = AcRepeat.getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            for (AcRepeat acRepeat : entries) {
                arrayList.add(TuplesKt.to(acRepeat.getLabel(), acRepeat));
            }
            ArrayList arrayList2 = arrayList;
            AcRepeat repeat = ScheduleScreen$lambda$1(mutableState).getRepeat();
            ComposerKt.sourceInformationMarkerStart(composer, 336120228, "CC(remember):ScheduleScreen.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleScreenKt.ScheduleScreen$lambda$3$0$1$0$1$0(mutableState, (AcRepeat) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChoiceRow(arrayList2, repeat, (Function1) objRememberedValue, composer, 384);
            if (ScheduleScreen$lambda$1(mutableState).getRepeat() == AcRepeat.CUSTOM) {
                composer.startReplaceGroup(1829907085);
                ComposerKt.sourceInformation(composer, "82@3190L30,83@3291L11,83@3241L82,84@3344L29,88@3540L239,85@3394L408");
                SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(12.0f)), composer, 6);
                TextKt.m10784TextNvy7gAk("选择星期", null, MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11020getOnBackgroundVariant0d7_KjU(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24582, 0, 262122);
                SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(6.0f)), composer, 6);
                List<Pair<Integer, String>> list = WEEKDAY_LABELS;
                Set<Integer> weekdays = ScheduleScreen$lambda$1(mutableState).getWeekdays();
                ComposerKt.sourceInformationMarkerStart(composer, 336135416, "CC(remember):ScheduleScreen.kt#9igjgp");
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleScreenKt.ScheduleScreen$lambda$3$0$1$0$2$0(mutableState, ((Integer) obj).intValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                MultiChipRow(list, weekdays, (Function1) objRememberedValue2, composer, 384);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1830533657);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$1$0$1$0(MutableState mutableState, AcRepeat it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(AcSchedule.copy$default(ScheduleScreen$lambda$1(mutableState), false, it, null, 0, 0, 0, 0, 0, 253, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$1$0$2$0(MutableState mutableState, int i) {
        Set mutableSet = CollectionsKt.toMutableSet(ScheduleScreen$lambda$1(mutableState).getWeekdays());
        if (!mutableSet.add(Integer.valueOf(i))) {
            mutableSet.remove(Integer.valueOf(i));
        }
        AcSchedule acScheduleScheduleScreen$lambda$1 = ScheduleScreen$lambda$1(mutableState);
        Set of = mutableSet;
        if (of.isEmpty()) {
            of = SetsKt.setOf(Integer.valueOf(i));
        }
        mutableState.setValue(AcSchedule.copy$default(acScheduleScheduleScreen$lambda$1, false, null, of, 0, 0, 0, 0, 0, 251, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$2(final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C99@3885L1389,99@3873L1401:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1580373921, i, -1, "com.byd.lite.ui.ac.ScheduleScreen.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:99)");
            }
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(1064185992, true, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ScheduleScreenKt.ScheduleScreen$lambda$3$0$2$0(mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$2$0(final MutableState mutableState, ColumnScope SectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        ComposerKt.sourceInformation(composer, "C100@3903L17,101@3937L29,102@3983L1277:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1064185992, i, -1, "com.byd.lite.ui.ac.ScheduleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:100)");
            }
            ComponentsKt.CardTitle("启动时间", null, composer, 6, 2);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(4.0f)), composer, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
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
            Updater.m4473setimpl(composerM4465constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -685235179, "C109@4310L25,111@4408L21,107@4216L340,119@4758L11,115@4577L300,124@4994L27,126@5094L21,122@4898L344:ScheduleScreen.kt#k8u622");
            int hour = ScheduleScreen$lambda$1(mutableState).getHour();
            IntRange intRange = new IntRange(0, 23);
            Modifier modifierM1120width3ABfNKs = SizeKt.m1120width3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(96.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -1407575675, "CC(remember):ScheduleScreen.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleScreenKt.ScheduleScreen$lambda$3$0$2$0$0$0$0(mutableState, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1407572543, "CC(remember):ScheduleScreen.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleScreenKt.ScheduleScreen$lambda$3$0$2$0$0$1$0(((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NumberPickerKt.m10549NumberPickeryKJFJhA(hour, function1, modifierM1120width3ABfNKs, false, intRange, (Function1) objRememberedValue2, 3, false, null, null, 0.0f, composer, 1769904, 0, 1928);
            TextKt.m10784TextNvy7gAk(":", PaddingKt.m1050paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8157constructorimpl(4.0f), 0.0f, 2, null), MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11019getOnBackground0d7_KjU(), null, TextUnitKt.getSp(30), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597494, 0, 262056);
            int minute = ScheduleScreen$lambda$1(mutableState).getMinute();
            IntRange intRange2 = new IntRange(0, 59);
            Modifier modifierM1120width3ABfNKs2 = SizeKt.m1120width3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(96.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -1407553785, "CC(remember):ScheduleScreen.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleScreenKt.ScheduleScreen$lambda$3$0$2$0$0$2$0(mutableState, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function1 function2 = (Function1) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1407550591, "CC(remember):ScheduleScreen.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleScreenKt.ScheduleScreen$lambda$3$0$2$0$0$3$0(((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NumberPickerKt.m10549NumberPickeryKJFJhA(minute, function2, modifierM1120width3ABfNKs2, false, intRange2, (Function1) objRememberedValue4, 3, false, null, null, 0.0f, composer, 1769904, 0, 1928);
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$2$0$0$0$0(MutableState mutableState, int i) {
        mutableState.setValue(AcSchedule.copy$default(ScheduleScreen$lambda$1(mutableState), false, null, null, i, 0, 0, 0, 0, 247, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduleScreen$lambda$3$0$2$0$0$1$0(int i) {
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$2$0$0$2$0(MutableState mutableState, int i) {
        mutableState.setValue(AcSchedule.copy$default(ScheduleScreen$lambda$1(mutableState), false, null, null, 0, i, 0, 0, 0, 239, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduleScreen$lambda$3$0$2$0$0$3$0(int i) {
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$3(final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C135@5325L315,135@5313L327:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-229529664, i, -1, "com.byd.lite.ui.ac.ScheduleScreen.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:135)");
            }
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(-745717593, true, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ScheduleScreenKt.ScheduleScreen$lambda$3$0$3$0(mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$3$0(final MutableState mutableState, ColumnScope SectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        ComposerKt.sourceInformation(composer, "C136@5343L17,137@5377L30,141@5575L32,138@5424L202:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745717593, i, -1, "com.byd.lite.ui.ac.ScheduleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:136)");
            }
            ComponentsKt.CardTitle("开启时长", null, composer, 6, 2);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(10.0f)), composer, 6);
            List<Integer> list = DURATIONS;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                arrayList.add(TuplesKt.to(iIntValue + " 分", Integer.valueOf(iIntValue)));
            }
            ArrayList arrayList2 = arrayList;
            Integer numValueOf = Integer.valueOf(ScheduleScreen$lambda$1(mutableState).getDurationMin());
            ComposerKt.sourceInformationMarkerStart(composer, 624939591, "CC(remember):ScheduleScreen.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleScreenKt.ScheduleScreen$lambda$3$0$3$0$1$0(mutableState, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChoiceRow(arrayList2, numValueOf, (Function1) objRememberedValue, composer, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$3$0$1$0(MutableState mutableState, int i) {
        mutableState.setValue(AcSchedule.copy$default(ScheduleScreen$lambda$1(mutableState), false, null, null, 0, 0, i, 0, 0, 223, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$4(final Context context, final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C147@5691L787,147@5679L799:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2039433249, i, -1, "com.byd.lite.ui.ac.ScheduleScreen.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:147)");
            }
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(1739346118, true, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ScheduleScreenKt.ScheduleScreen$lambda$3$0$4$0(context, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$4$0(final Context context, final MutableState mutableState, ColumnScope SectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        ComposerKt.sourceInformation(composer, "C149@5814L205,154@6036L30,156@6121L215,155@6083L381:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1739346118, i, -1, "com.byd.lite.ui.ac.ScheduleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:148)");
            }
            long jNextTrigger = ScheduleScreen$lambda$1(mutableState).getEnabled() ? AcScheduler.INSTANCE.nextTrigger(ScheduleScreen$lambda$1(mutableState), System.currentTimeMillis()) : 0L;
            String str = jNextTrigger > 0 ? new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(new Date(jNextTrigger)) : "未启用";
            Intrinsics.checkNotNull(str);
            ComponentsKt.m8612InfoRowfWhpE4E("下次触发", str, null, 0L, null, true, composer, 196614, 28);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(12.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, 769355229, "CC(remember):ScheduleScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduleScreenKt.ScheduleScreen$lambda$3$0$4$0$0$0(context, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.m10341ButtoneZJyerg((Function0) objRememberedValue, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableSingletons$ScheduleScreenKt.INSTANCE.m8601getLambda$207015500$app(), composer, 48, 6, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduleScreen$lambda$3$0$4$0$0$0(Context context, MutableState mutableState) {
        AcScheduleStore.INSTANCE.save(context, ScheduleScreen$lambda$1(mutableState));
        AcScheduler.INSTANCE.apply(context);
        Toast.makeText(context, "预约已保存", 0).show();
        return Unit.INSTANCE;
    }

    private static final <T> void ChoiceRow(final List<? extends Pair<String, ? extends T>> list, final T t, final Function1<? super T, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1563514037);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ChoiceRow)N(options,selected,onSelect)172@6610L782:ScheduleScreen.kt#k8u622");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(list) : composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(t) : composerStartRestartGroup.changedInstance(t) ? 32 : 16;
        }
        int i3 = 256;
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        boolean z = false;
        boolean z2 = true;
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1563514037, i2, -1, "com.byd.lite.ui.ac.ChoiceRow (ScheduleScreen.kt:171)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 96743903, "C:ScheduleScreen.kt#k8u622");
            composerStartRestartGroup.startReplaceGroup(1111499676);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*178@6870L19,178@6914L462,178@6823L553");
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final String str = (String) pair.component1();
                final Object objComponent2 = pair.component2();
                final boolean zAreEqual = Intrinsics.areEqual(objComponent2, t);
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2126424677, "CC(remember):ScheduleScreen.kt#9igjgp");
                boolean zChangedInstance = ((i2 & 896) == i3 ? z2 : z) | composerStartRestartGroup.changedInstance(objComponent2);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduleScreenKt.ChoiceRow$lambda$0$0$0$0(function1, objComponent2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CardKt.m10354Cardy8mjxYs(modifierWeight$default, 0.0f, null, null, null, true, false, (Function0) objRememberedValue, null, ComposableLambdaKt.rememberComposableLambda(1471491772, z2, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ScheduleScreenKt.ChoiceRow$lambda$0$0$1(zAreEqual, str, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805502976, 350);
                rowScopeInstance = rowScopeInstance2;
                z = z;
                z2 = z2;
                i3 = i3;
                i2 = i2;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduleScreenKt.ChoiceRow$lambda$1(list, t, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChoiceRow$lambda$0$0$0$0(Function1 function1, Object obj) {
        function1.invoke(obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChoiceRow$lambda$0$0$1(boolean z, String str, ColumnScope Card, Composer composer, int i) {
        long jM11020getOnBackgroundVariant0d7_KjU;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C179@6932L430:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1471491772, i, -1, "com.byd.lite.ui.ac.ChoiceRow.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:179)");
            }
            long sp = TextUnitKt.getSp(13);
            FontWeight.Companion companion = FontWeight.INSTANCE;
            FontWeight semiBold = z ? companion.getSemiBold() : companion.getNormal();
            if (z) {
                composer.startReplaceGroup(1059360259);
                ComposerKt.sourceInformation(composer, "183@7144L11");
                jM11020getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11040getPrimary0d7_KjU();
            } else {
                composer.startReplaceGroup(1059361423);
                ComposerKt.sourceInformation(composer, "183@7180L11");
                jM11020getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11020getOnBackgroundVariant0d7_KjU();
            }
            composer.endReplaceGroup();
            TextKt.m10784TextNvy7gAk(str, PaddingKt.m1050paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8157constructorimpl(10.0f), 1, null), jM11020getOnBackgroundVariant0d7_KjU, null, sp, null, semiBold, null, 0L, null, TextAlign.m8028boximpl(TextAlign.INSTANCE.m8035getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer, 24624, 0, 261032);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void MultiChipRow(final List<Pair<Integer, String>> list, final Set<Integer> set, final Function1<? super Integer, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1974698017);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MultiChipRow)N(options,selected,onToggle)194@7518L783:ScheduleScreen.kt#k8u622");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(list) : composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(set) : composerStartRestartGroup.changedInstance(set) ? 32 : 16;
        }
        int i3 = 256;
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        boolean z = false;
        boolean z2 = true;
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1974698017, i2, -1, "com.byd.lite.ui.ac.MultiChipRow (ScheduleScreen.kt:193)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2075065820, "C:ScheduleScreen.kt#k8u622");
            composerStartRestartGroup.startReplaceGroup(66937855);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@7781L17,200@7823L462,200@7734L551");
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final int iIntValue = ((Number) pair.component1()).intValue();
                final String str = (String) pair.component2();
                final boolean zContains = set.contains(Integer.valueOf(iIntValue));
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2076055149, "CC(remember):ScheduleScreen.kt#9igjgp");
                boolean zChanged = ((i2 & 896) == i3 ? z2 : z) | composerStartRestartGroup.changed(iIntValue);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduleScreenKt.MultiChipRow$lambda$0$0$0$0(function1, iIntValue);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CardKt.m10354Cardy8mjxYs(modifierWeight$default, 0.0f, null, null, null, true, false, (Function0) objRememberedValue, null, ComposableLambdaKt.rememberComposableLambda(-1240280520, z2, new Function3() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ScheduleScreenKt.MultiChipRow$lambda$0$0$1(zContains, str, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805502976, 350);
                rowScopeInstance = rowScopeInstance2;
                z = z;
                z2 = z2;
                i3 = i3;
                i2 = i2;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.ScheduleScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduleScreenKt.MultiChipRow$lambda$1(list, set, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiChipRow$lambda$0$0$0$0(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiChipRow$lambda$0$0$1(boolean z, String str, ColumnScope Card, Composer composer, int i) {
        long jM11020getOnBackgroundVariant0d7_KjU;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C201@7841L430:ScheduleScreen.kt#k8u622");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1240280520, i, -1, "com.byd.lite.ui.ac.MultiChipRow.<anonymous>.<anonymous>.<anonymous> (ScheduleScreen.kt:201)");
            }
            long sp = TextUnitKt.getSp(13);
            FontWeight.Companion companion = FontWeight.INSTANCE;
            FontWeight semiBold = z ? companion.getSemiBold() : companion.getNormal();
            if (z) {
                composer.startReplaceGroup(2091336319);
                ComposerKt.sourceInformation(composer, "205@8053L11");
                jM11020getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11040getPrimary0d7_KjU();
            } else {
                composer.startReplaceGroup(2091337483);
                ComposerKt.sourceInformation(composer, "205@8089L11");
                jM11020getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11020getOnBackgroundVariant0d7_KjU();
            }
            composer.endReplaceGroup();
            TextKt.m10784TextNvy7gAk(str, PaddingKt.m1050paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8157constructorimpl(10.0f), 1, null), jM11020getOnBackgroundVariant0d7_KjU, null, sp, null, semiBold, null, 0L, null, TextAlign.m8028boximpl(TextAlign.INSTANCE.m8035getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer, 24624, 0, 261032);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
