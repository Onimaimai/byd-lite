package com.byd.lite.ui;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.byd.lite.data.cloud.CloudConfigStore;
import com.byd.lite.ui.ac.SchedulePageKt;
import com.byd.lite.ui.home.HomeScreenKt;
import com.byd.lite.ui.settings.SettingsScreenKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import top.yukonga.miuix.kmp.basic.ButtonKt;
import top.yukonga.miuix.kmp.basic.IconButtonKt;
import top.yukonga.miuix.kmp.basic.ScaffoldKt;
import top.yukonga.miuix.kmp.basic.TopAppBarKt;

/* JADX INFO: compiled from: AppRoot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a+\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0007b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u0004¨\u0006\t²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"AppRoot", "", "open", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "app", "sub", "Lcom/byd/lite/ui/SubPage;", "showLogin", ""}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class AppRootKt {

    /* JADX INFO: compiled from: AppRoot.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SubPage.values().length];
            try {
                iArr[SubPage.Schedule.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubPage.Settings.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit AppRoot$lambda$10(String str, int i, int i2, Composer composer, int i3) {
        AppRoot(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void AppRoot(String str, Composer composer, final int i, final int i2) {
        String str2;
        int i3;
        Composer composer2;
        final String str3;
        SubPage subPage;
        Composer composerStartRestartGroup = composer.startRestartGroup(1627647669);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AppRoot)N(open)34@1232L131,35@1385L71,42@1613L14,42@1578L49,45@1660L785,66@2453L308,44@1633L1128:AppRoot.kt#ksmn8a");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            str2 = str;
        } else if ((i & 6) == 0) {
            str2 = str;
            i3 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            str3 = str2;
        } else {
            String str4 = i4 != 0 ? null : str2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1627647669, i3, -1, "com.byd.lite.ui.AppRoot (AppRoot.kt:33)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 801315928, "CC(remember):AppRoot.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                if (Intrinsics.areEqual(str4, "schedule")) {
                    subPage = SubPage.Schedule;
                } else {
                    subPage = Intrinsics.areEqual(str4, "settings") ? SubPage.Settings : null;
                }
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(subPage, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 801320764, "CC(remember):AppRoot.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(StringsKt.isBlank(CloudConfigStore.INSTANCE.getConfig().getUsername())), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (AppRoot$lambda$4(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(-928768764);
                ComposerKt.sourceInformation(composerStartRestartGroup, "38@1522L21,38@1487L57");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 801325098, "CC(remember):AppRoot.kt#9igjgp");
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.byd.lite.ui.AppRootKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppRootKt.AppRoot$lambda$6$0(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                FirstLaunchLoginDialogKt.FirstLaunchLoginDialog((Function0) objRememberedValue3, composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-928698611);
                composerStartRestartGroup.endReplaceGroup();
            }
            boolean z = AppRoot$lambda$1(mutableState) != null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 801328003, "CC(remember):AppRoot.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.byd.lite.ui.AppRootKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppRootKt.AppRoot$lambda$7$0(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.BackHandler(z, (Function0) objRememberedValue4, composerStartRestartGroup, 48, 0);
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(139347577, true, new Function2() { // from class: com.byd.lite.ui.AppRootKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppRootKt.AppRoot$lambda$8(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1312643437, true, new Function3() { // from class: com.byd.lite.ui.AppRootKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AppRootKt.AppRoot$lambda$9(mutableState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            composer2 = composerStartRestartGroup;
            str3 = str4;
            ScaffoldKt.m10615ScaffoldbzZsJEA(null, composableLambdaRememberComposableLambda, null, null, 0, null, 0, null, null, 0L, null, composableLambdaRememberComposableLambda2, composer2, 48, 48, 2045);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.AppRootKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppRootKt.AppRoot$lambda$10(str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final SubPage AppRoot$lambda$1(MutableState<SubPage> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AppRoot$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AppRoot$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppRoot$lambda$6$0(MutableState mutableState) {
        AppRoot$lambda$5(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppRoot$lambda$7$0(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$8(final MutableState mutableState, Composer composer, int i) {
        String title;
        ComposerKt.sourceInformation(composer, "C48@1767L154,53@1949L471,46@1674L761:AppRoot.kt#ksmn8a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(139347577, i, -1, "com.byd.lite.ui.AppRoot.<anonymous> (AppRoot.kt:46)");
            }
            SubPage subPageAppRoot$lambda$1 = AppRoot$lambda$1(mutableState);
            if (subPageAppRoot$lambda$1 == null || (title = subPageAppRoot$lambda$1.getTitle()) == null) {
                title = "首页";
            }
            TopAppBarKt.m10826SmallTopAppBaroLyic2g(title, null, 0L, 0L, null, 0L, ComposableLambdaKt.rememberComposableLambda(-1774834068, true, new Function2() { // from class: com.byd.lite.ui.AppRootKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppRootKt.AppRoot$lambda$8$0(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(333647061, true, new Function3() { // from class: com.byd.lite.ui.AppRootKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AppRootKt.AppRoot$lambda$8$1(mutableState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), null, false, 0.0f, 0.0f, 0.0f, null, composer, 14155776, 0, 16190);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppRoot$lambda$8$0(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:AppRoot.kt#ksmn8a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1774834068, i, -1, "com.byd.lite.ui.AppRoot.<anonymous>.<anonymous> (AppRoot.kt:49)");
            }
            if (AppRoot$lambda$1(mutableState) != null) {
                composer.startReplaceGroup(1260702965);
                ComposerKt.sourceInformation(composer, "50@1866L14,50@1832L49");
                ComposerKt.sourceInformationMarkerStart(composer, -513519654, "CC(remember):AppRoot.kt#9igjgp");
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.byd.lite.ui.AppRootKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppRootKt.AppRoot$lambda$8$0$0$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.m10354TextButton6BC80vA("返回", (Function0) objRememberedValue, null, false, 0.0f, 0.0f, 0.0f, null, null, null, null, composer, 54, 0, 2044);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1260796182);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppRoot$lambda$8$0$0$0(MutableState mutableState) {
        if (AppBack.handle()) {
            return Unit.INSTANCE;
        }
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppRoot$lambda$8$1(final MutableState mutableState, RowScope SmallTopAppBar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SmallTopAppBar, "$this$SmallTopAppBar");
        ComposerKt.sourceInformation(composer, "C:AppRoot.kt#ksmn8a");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(333647061, i, -1, "com.byd.lite.ui.AppRoot.<anonymous>.<anonymous> (AppRoot.kt:54)");
            }
            if (AppRoot$lambda$1(mutableState) == null) {
                composer.startReplaceGroup(1125322831);
                ComposerKt.sourceInformation(composer, "55@2035L26,55@2014L366");
                ComposerKt.sourceInformationMarkerStart(composer, -1487718801, "CC(remember):AppRoot.kt#9igjgp");
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.byd.lite.ui.AppRootKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppRootKt.AppRoot$lambda$8$1$0$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconButtonKt.m10504IconButton0xlP5wg((Function0) objRememberedValue, null, false, false, 0L, 0.0f, 0.0f, 0.0f, ComposableSingletons$AppRootKt.INSTANCE.m8603getLambda$1541677766$app(), composer, 100663302, 254);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1125720685);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppRoot$lambda$8$1$0$0(MutableState mutableState) {
        mutableState.setValue(SubPage.Settings);
        return Unit.INSTANCE;
    }

    static final Unit AppRoot$lambda$9(final MutableState mutableState, PaddingValues padding, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)67@2474L281:AppRoot.kt#ksmn8a");
        if ((i & 6) == 0) {
            i |= composer.changed(padding) ? 4 : 2;
        }
        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1312643437, i, -1, "com.byd.lite.ui.AppRoot.<anonymous> (AppRoot.kt:67)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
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
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1685812196, "C:AppRoot.kt#ksmn8a");
            SubPage subPageAppRoot$lambda$1 = AppRoot$lambda$1(mutableState);
            int i2 = subPageAppRoot$lambda$1 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[subPageAppRoot$lambda$1.ordinal()];
            if (i2 == -1) {
                composer.startReplaceGroup(1746738698);
                ComposerKt.sourceInformation(composer, "71@2704L26,71@2676L55");
                ComposerKt.sourceInformationMarkerStart(composer, 1746739565, "CC(remember):AppRoot.kt#9igjgp");
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.byd.lite.ui.AppRootKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppRootKt.AppRoot$lambda$9$0$0$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                HomeScreenKt.HomeScreen((Function0) objRememberedValue, composer, 6, 0);
                composer.endReplaceGroup();
            } else if (i2 == 1) {
                composer.startReplaceGroup(1746735651);
                ComposerKt.sourceInformation(composer, "69@2582L16");
                SchedulePageKt.SchedulePage(composer, 0);
                composer.endReplaceGroup();
            } else {
                if (i2 != 2) {
                    composer.startReplaceGroup(1746734279);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(1746737347);
                ComposerKt.sourceInformation(composer, "70@2635L16");
                SettingsScreenKt.SettingsScreen(composer, 0);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppRoot$lambda$9$0$0$0(MutableState mutableState) {
        mutableState.setValue(SubPage.Schedule);
        return Unit.INSTANCE;
    }
}
