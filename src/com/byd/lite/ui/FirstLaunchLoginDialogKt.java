package com.byd.lite.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.core.view.PointerIconCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.byd.lite.data.CarController;
import com.byd.lite.data.cloud.CloudConfig;
import com.byd.lite.data.cloud.CloudConfigStore;
import com.byd.lite.data.cloud.SourceMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import top.yukonga.miuix.kmp.basic.ButtonKt;
import top.yukonga.miuix.kmp.basic.CardKt;
import top.yukonga.miuix.kmp.basic.TextFieldColors;
import top.yukonga.miuix.kmp.basic.TextFieldKt;
import top.yukonga.miuix.kmp.basic.TextKt;
import top.yukonga.miuix.kmp.theme.MiuixTheme;

/* JADX INFO: compiled from: FirstLaunchLoginDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a-\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u0004¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"FirstLaunchLoginDialog", "", "onDismiss", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "app", "config", "Lcom/byd/lite/data/cloud/CloudConfig;", "busy", ""}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class FirstLaunchLoginDialogKt {
    static final Unit FirstLaunchLoginDialog$lambda$8(Function0 function0, int i, Composer composer, int i2) {
        FirstLaunchLoginDialog(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FirstLaunchLoginDialog(final Function0<Unit> onDismiss, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(1027004368);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FirstLaunchLoginDialog)N(onDismiss)38@1587L7,39@1611L24,40@1654L52,41@1723L34,43@1789L26,43@1817L2752,43@1763L2806:FirstLaunchLoginDialog.kt#ksmn8a");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            function0 = onDismiss;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1027004368, i2, -1, "com.byd.lite.ui.FirstLaunchLoginDialog (FirstLaunchLoginDialog.kt:37)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -891275580, "CC(remember):FirstLaunchLoginDialog.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CloudConfigStore.INSTANCE.getConfig(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -891273390, "CC(remember):FirstLaunchLoginDialog.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -891271286, "CC(remember):FirstLaunchLoginDialog.kt#9igjgp");
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.byd.lite.ui.FirstLaunchLoginDialogKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FirstLaunchLoginDialogKt.FirstLaunchLoginDialog$lambda$6$0(onDismiss, mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onDismiss;
            AndroidDialog_androidKt.Dialog((Function0) objRememberedValue4, null, ComposableLambdaKt.rememberComposableLambda(-1950419367, true, new Function2() { // from class: com.byd.lite.ui.FirstLaunchLoginDialogKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FirstLaunchLoginDialogKt.FirstLaunchLoginDialog$lambda$7(mutableState, context, coroutineScope, function0, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.FirstLaunchLoginDialogKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FirstLaunchLoginDialogKt.FirstLaunchLoginDialog$lambda$8(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final CloudConfig FirstLaunchLoginDialog$lambda$1(MutableState<CloudConfig> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FirstLaunchLoginDialog$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FirstLaunchLoginDialog$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FirstLaunchLoginDialog$lambda$6$0(Function0 function0, MutableState mutableState) {
        if (!FirstLaunchLoginDialog$lambda$4(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit FirstLaunchLoginDialog$lambda$7(final MutableState mutableState, final Context context, final CoroutineScope coroutineScope, final Function0 function0, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@1940L2623,44@1827L2736:FirstLaunchLoginDialog.kt#ksmn8a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1950419367, i, -1, "com.byd.lite.ui.FirstLaunchLoginDialog.<anonymous> (FirstLaunchLoginDialog.kt:44)");
            }
            CardKt.m10353CardEUb7tLY(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, PaddingKt.m1041PaddingValues0680j_4(Dp.m8157constructorimpl(20.0f)), null, ComposableLambdaKt.rememberComposableLambda(2007417288, true, new Function3() { // from class: com.byd.lite.ui.FirstLaunchLoginDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FirstLaunchLoginDialogKt.FirstLaunchLoginDialog$lambda$7$0(mutableState, context, coroutineScope, function0, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 24966, 10);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FirstLaunchLoginDialog$lambda$7$0(final MutableState mutableState, final Context context, final CoroutineScope coroutineScope, final Function0 function0, final MutableState mutableState2, ColumnScope Card, Composer composer, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C49@2109L11,45@1954L194,54@2299L11,51@2161L241,57@2415L30,60@2542L39,58@2458L260,67@2815L39,65@2731L347,73@3091L30,74@3134L1419:FirstLaunchLoginDialog.kt#ksmn8a");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2007417288, i, -1, "com.byd.lite.ui.FirstLaunchLoginDialog.<anonymous>.<anonymous> (FirstLaunchLoginDialog.kt:45)");
            }
            TextKt.m10784TextNvy7gAk("登录比亚迪账号", null, MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11019getOnBackground0d7_KjU(), null, TextUnitKt.getSp(18), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597446, 0, 262058);
            TextKt.m10784TextNvy7gAk("只需账号与密码，IMEI / imeiMD5 / 车架号将自动生成或获取", PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m8157constructorimpl(6.0f), 0.0f, 0.0f, 13, null), MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11020getOnBackgroundVariant0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24630, 0, 262120);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(14.0f)), composer, 6);
            String username = FirstLaunchLoginDialog$lambda$1(mutableState).getUsername();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 687717167, "CC(remember):FirstLaunchLoginDialog.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.byd.lite.ui.FirstLaunchLoginDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return FirstLaunchLoginDialogKt.FirstLaunchLoginDialog$lambda$7$0$0$0(mutableState, (String) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m10777TextFieldPK7Qhw0(username, (Function1<? super String, Unit>) objRememberedValue, modifierFillMaxWidth$default, 0L, (TextFieldColors) null, 0.0f, "账号（手机号）", false, false, false, (TextStyle) null, (KeyboardOptions) null, (KeyboardActions) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, composer, 1573296, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 4161464);
            String password = FirstLaunchLoginDialog$lambda$1(mutableState).getPassword();
            PasswordVisualTransformation passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, null);
            Modifier modifierM1052paddingqDBjuR0$default = PaddingKt.m1052paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8157constructorimpl(10.0f), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(composer, 687725903, "CC(remember):FirstLaunchLoginDialog.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.byd.lite.ui.FirstLaunchLoginDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return FirstLaunchLoginDialogKt.FirstLaunchLoginDialog$lambda$7$0$1$0(mutableState, (String) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m10777TextFieldPK7Qhw0(password, (Function1<? super String, Unit>) objRememberedValue2, modifierM1052paddingqDBjuR0$default, 0L, (TextFieldColors) null, 0.0f, "密码", false, false, false, (TextStyle) null, (KeyboardOptions) null, (KeyboardActions) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, true, 0, 0, (VisualTransformation) passwordVisualTransformation, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, composer, 1573296, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 3899320);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(16.0f)), composer, 6);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, 456902765, "C76@3247L902,95@4258L72,75@3209L1121,98@4347L192:FirstLaunchLoginDialog.kt#ksmn8a");
            boolean z = !FirstLaunchLoginDialog$lambda$4(mutableState2);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -816544406, "CC(remember):FirstLaunchLoginDialog.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context) | composer.changedInstance(coroutineScope) | composer.changed(function0);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.byd.lite.ui.FirstLaunchLoginDialogKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FirstLaunchLoginDialogKt.FirstLaunchLoginDialog$lambda$7$0$2$0$0(context, coroutineScope, mutableState, mutableState2, function0);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue3;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.m10341ButtoneZJyerg((Function0) obj, modifierWeight$default, z, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1422150582, r2, new Function3() { // from class: com.byd.lite.ui.FirstLaunchLoginDialogKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return FirstLaunchLoginDialogKt.FirstLaunchLoginDialog$lambda$7$0$2$1(mutableState2, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer, 54), composer, 0, 6, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW);
            ButtonKt.m10342TextButton6BC80vA("稍后", function0, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), !FirstLaunchLoginDialog$lambda$4(mutableState2), 0.0f, 0.0f, 0.0f, null, null, null, null, composer, 6, 0, 2032);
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
    public static final Unit FirstLaunchLoginDialog$lambda$7$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(CloudConfig.copy$default(FirstLaunchLoginDialog$lambda$1(mutableState), null, it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 0, 524285, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FirstLaunchLoginDialog$lambda$7$0$1$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(CloudConfig.copy$default(FirstLaunchLoginDialog$lambda$1(mutableState), null, null, it, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 0, 524283, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FirstLaunchLoginDialog$lambda$7$0$2$0$0(Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, Function0 function0) {
        if (StringsKt.isBlank(FirstLaunchLoginDialog$lambda$1(mutableState).getUsername()) || StringsKt.isBlank(FirstLaunchLoginDialog$lambda$1(mutableState).getPassword())) {
            Toast.makeText(context, "请填写账号和密码", 0).show();
            return Unit.INSTANCE;
        }
        CloudConfigStore.INSTANCE.save(context, FirstLaunchLoginDialog$lambda$1(mutableState));
        mutableState.setValue(CloudConfigStore.INSTANCE.regenerateDeviceIdentity(context));
        CarController.switchSource$default(CarController.INSTANCE, SourceMode.Cloud, false, 2, null);
        FirstLaunchLoginDialog$lambda$5(mutableState2, true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FirstLaunchLoginDialogKt$FirstLaunchLoginDialog$2$1$3$1$1$1(context, function0, mutableState2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FirstLaunchLoginDialog$lambda$7$0$2$1(MutableState mutableState, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C96@4280L32:FirstLaunchLoginDialog.kt#ksmn8a");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1422150582, i, -1, "com.byd.lite.ui.FirstLaunchLoginDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FirstLaunchLoginDialog.kt:96)");
            }
            TextKt.m10784TextNvy7gAk(FirstLaunchLoginDialog$lambda$4(mutableState) ? "登录中…" : "登录", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
