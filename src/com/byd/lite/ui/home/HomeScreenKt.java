package com.byd.lite.ui.home;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.VectorResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.PointerIconCompat;
import com.byd.lite.R;
import com.byd.lite.data.CarController;
import com.byd.lite.data.ControlCommand;
import com.byd.lite.data.DoorState;
import com.byd.lite.data.VehicleCapabilities;
import com.byd.lite.data.VehicleState;
import com.byd.lite.range.RangeDisplay;
import com.byd.lite.trip.RecentTripKt;
import com.byd.lite.ui.ac.AcScheduleStore;
import com.byd.lite.ui.components.ComponentsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.xmlpull.v1.XmlPullParserException;
import top.yukonga.miuix.kmp.basic.ButtonKt;
import top.yukonga.miuix.kmp.basic.CardKt;
import top.yukonga.miuix.kmp.basic.IconKt;
import top.yukonga.miuix.kmp.basic.PullToRefreshKt;
import top.yukonga.miuix.kmp.basic.TextKt;
import top.yukonga.miuix.kmp.theme.MiuixTheme;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0000\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u0004\u001a'\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0003b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\f\u001a'\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u0010\u001aE\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0003b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u0018\u001a'\u0010\u0019\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0003b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\f\u001a-\u0010\u001a\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0003b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u001e\u001a7\u0010\u001f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0003b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010$\u001a5\u0010%\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010&\u001a\u0010\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020)H\u0002\u001a\u0010\u0010*\u001a\u00020\u00152\u0006\u0010(\u001a\u00020)H\u0002\u001a\u0010\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u0013H\u0002\u001a\u0010\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020/H\u0002\u001a\u0010\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u000202H\u0002¨\u00063²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u00106\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"HomeScreen", "", "onOpenSchedule", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "VehicleHeader", "state", "Lcom/byd/lite/data/VehicleState;", "(Lcom/byd/lite/data/VehicleState;Landroidx/compose/runtime/Composer;I)V", "OnlineBadge", "online", "", "(ZLandroidx/compose/runtime/Composer;I)V", "MiniMetric", "iconRes", "", "value", "", "highlight", "trailingIconRes", "(ILjava/lang/String;ZLjava/lang/Integer;Landroidx/compose/runtime/Composer;II)V", "RealtimeStatusCard", "StatusRow", "items", "", "Lcom/byd/lite/ui/home/StatusItem;", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "QuickControlCard", "scope", "Lkotlinx/coroutines/CoroutineScope;", "capabilities", "Lcom/byd/lite/data/VehicleCapabilities;", "(Lcom/byd/lite/data/VehicleState;Lkotlinx/coroutines/CoroutineScope;Lcom/byd/lite/data/VehicleCapabilities;Landroidx/compose/runtime/Composer;I)V", "AcSettingsCard", "(Lcom/byd/lite/data/VehicleState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "iconFor", "command", "Lcom/byd/lite/data/ControlCommand;", "labelFor", "cycleLabel", "mode", "tireValue", "v", "", "doorText", "doors", "Lcom/byd/lite/data/DoorState;", "app", "refreshing", "busy", "cycleMode"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class HomeScreenKt {

    /* JADX INFO: compiled from: HomeScreen.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ControlCommand.values().length];
            try {
                iArr[ControlCommand.LOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ControlCommand.UNLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ControlCommand.AC_ON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ControlCommand.AC_OFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ControlCommand.SHUTDOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ControlCommand.FIND_CAR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit AcSettingsCard$lambda$4(VehicleState vehicleState, Function0 function0, int i, Composer composer, int i2) {
        AcSettingsCard(vehicleState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$7(Function0 function0, int i, int i2, Composer composer, int i3) {
        HomeScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit MiniMetric$lambda$1(int i, String str, boolean z, Integer num, int i2, int i3, Composer composer, int i4) {
        MiniMetric(i, str, z, num, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit OnlineBadge$lambda$1(boolean z, int i, Composer composer, int i2) {
        OnlineBadge(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit QuickControlCard$lambda$4(VehicleState vehicleState, CoroutineScope coroutineScope, VehicleCapabilities vehicleCapabilities, int i, Composer composer, int i2) {
        QuickControlCard(vehicleState, coroutineScope, vehicleCapabilities, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit RealtimeStatusCard$lambda$1(VehicleState vehicleState, int i, Composer composer, int i2) {
        RealtimeStatusCard(vehicleState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit StatusRow$lambda$1(List list, int i, Composer composer, int i2) throws XmlPullParserException, IOException {
        StatusRow(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VehicleHeader$lambda$1(VehicleState vehicleState, int i, Composer composer, int i2) {
        VehicleHeader(vehicleState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void HomeScreen(Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Function0<Unit> function1;
        int i3;
        final Function0<Unit> function2;
        final Function0<Unit> function3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1420547511);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(HomeScreen)N(onOpenSchedule)56@2346L2,58@2391L16,59@2424L24,61@2521L34,65@2631L157,73@2839L456,63@2561L734:HomeScreen.kt#6jejvd");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            function1 = function0;
        } else if ((i & 6) == 0) {
            function1 = function0;
            i3 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            function1 = function0;
            i3 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            function2 = function1;
        } else {
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -653440487, "CC(remember):HomeScreen.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function3 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                function3 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1420547511, i3, -1, "com.byd.lite.ui.home.HomeScreen (HomeScreen.kt:57)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(CarController.INSTANCE.getState(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final VehicleCapabilities capabilities = CarController.INSTANCE.getCapabilities();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -653434855, "CC(remember):HomeScreen.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean zHomeScreen$lambda$3 = HomeScreen$lambda$3(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -653431212, "CC(remember):HomeScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$5$0(coroutineScope, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1971171760, true, new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.HomeScreen$lambda$6(function3, stateCollectAsState, coroutineScope, capabilities, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            function2 = function3;
            PullToRefreshKt.m10593PullToRefresh2DWL1XU(zHomeScreen$lambda$3, (Function0) objRememberedValue4, modifierFillMaxSize$default, null, null, null, 0L, 0.0f, null, null, composableLambdaRememberComposableLambda, composerStartRestartGroup, 384, 6, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.HomeScreen$lambda$7(function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean HomeScreen$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$5$0(CoroutineScope coroutineScope, MutableState mutableState) {
        HomeScreen$lambda$4(mutableState, true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new HomeScreenKt$HomeScreen$2$1$1(mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$6(final Function0 function0, final State state, final CoroutineScope coroutineScope, final VehicleCapabilities vehicleCapabilities, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@3064L225,74@2849L440:HomeScreen.kt#6jejvd");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1971171760, i, -1, "com.byd.lite.ui.home.HomeScreen.<anonymous> (HomeScreen.kt:74)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM1042PaddingValuesYgX7TsA = PaddingKt.m1042PaddingValuesYgX7TsA(Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(10.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 215491249, "CC(remember):HomeScreen.kt#9igjgp");
            boolean zChanged = composer.changed(state) | composer.changedInstance(coroutineScope) | composer.changedInstance(vehicleCapabilities) | composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeScreenKt.HomeScreen$lambda$6$0$0(state, coroutineScope, vehicleCapabilities, function0, (LazyListScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(modifierFillMaxWidth$default, null, paddingValuesM1042PaddingValuesYgX7TsA, false, horizontalOrVerticalM740spacedBy0680j_4, null, null, false, null, (Function1) objRememberedValue, composer, 24966, 490);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$6$0$0(final State state, final CoroutineScope coroutineScope, final VehicleCapabilities vehicleCapabilities, final Function0 function0, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-290484987, true, new Function3() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$6$0$0$0(state, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-116237636, true, new Function3() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$6$0$0$1(state, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1384907715, true, new Function3() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$6$0$0$2(coroutineScope, vehicleCapabilities, state, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1641389502, true, new Function3() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$6$0$0$3(function0, state, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        RecentTripKt.registerRecentTripItem(LazyColumn);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$6$0$0$0(State state, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C79@3085L20:HomeScreen.kt#6jejvd");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-290484987, i, -1, "com.byd.lite.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:79)");
            }
            VehicleHeader(HomeScreen$lambda$1(state), composer, VehicleState.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$6$0$0$1(State state, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C80@3127L25:HomeScreen.kt#6jejvd");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-116237636, i, -1, "com.byd.lite.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:80)");
            }
            RealtimeStatusCard(HomeScreen$lambda$1(state), composer, VehicleState.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$6$0$0$2(CoroutineScope coroutineScope, VehicleCapabilities vehicleCapabilities, State state, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C81@3174L44:HomeScreen.kt#6jejvd");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1384907715, i, -1, "com.byd.lite.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:81)");
            }
            QuickControlCard(HomeScreen$lambda$1(state), coroutineScope, vehicleCapabilities, composer, VehicleState.$stable | (VehicleCapabilities.$stable << 6));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$6$0$0$3(Function0 function0, State state, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C82@3240L37:HomeScreen.kt#6jejvd");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1641389502, i, -1, "com.byd.lite.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:82)");
            }
            AcSettingsCard(HomeScreen$lambda$1(state), function0, composer, VehicleState.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void VehicleHeader(final VehicleState vehicleState, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1512504066);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VehicleHeader)N(state)92@3454L2485,92@3442L2497:HomeScreen.kt#6jejvd");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(vehicleState) : composerStartRestartGroup.changedInstance(vehicleState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1512504066, i2, -1, "com.byd.lite.ui.home.VehicleHeader (HomeScreen.kt:89)");
            }
            final float fM8157constructorimpl = Dp.m8157constructorimpl(24.0f);
            final float fM8157constructorimpl2 = Dp.m8157constructorimpl(8.0f);
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(1413152247, true, new Function3() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.VehicleHeader$lambda$0(fM8157constructorimpl, fM8157constructorimpl2, vehicleState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.VehicleHeader$lambda$1(vehicleState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit VehicleHeader$lambda$0(float f, float f2, VehicleState vehicleState, ColumnScope SectionCard, Composer composer, int i) throws XmlPullParserException, IOException {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        ComposerKt.sourceInformation(composer, "C93@3464L2469:HomeScreen.kt#6jejvd");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1413152247, i, -1, "com.byd.lite.ui.home.VehicleHeader.<anonymous> (HomeScreen.kt:93)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, -317120130, "C97@3601L1007,119@4621L1302:HomeScreen.kt#6jejvd");
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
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
            Updater.m4473setimpl(composerM4465constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1632373406, "C98@3658L464,108@4139L28,109@4184L410:HomeScreen.kt#6jejvd");
            Modifier modifierM1101height3ABfNKs = SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, f);
            Alignment centerStart = Alignment.INSTANCE.getCenterStart();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(centerStart, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM1101height3ABfNKs);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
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
            Updater.m4473setimpl(composerM4465constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 817443273, "C103@3961L11,99@3749L355:HomeScreen.kt#6jejvd");
            String modelName = vehicleState.getModelName();
            if (StringsKt.isBlank(modelName)) {
                modelName = "我的车辆";
            }
            TextKt.m10796TextNvy7gAk(modelName, null, MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11031getOnBackground0d7_KjU(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8093getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 1597440, 24960, 241578);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, f2), composer, 6);
            Modifier modifierM1101height3ABfNKs2 = SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, f);
            Alignment centerStart2 = Alignment.INSTANCE.getCenterStart();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(centerStart2, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierM1101height3ABfNKs2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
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
            Updater.m4473setimpl(composerM4465constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -194813706, "C113@4426L11,110@4275L301:HomeScreen.kt#6jejvd");
            String plate = vehicleState.getPlate();
            if (StringsKt.isBlank(plate)) {
                plate = "—";
            }
            TextKt.m10796TextNvy7gAk(plate, null, MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11032getOnBackgroundVariant0d7_KjU(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8093getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24576, 24960, 241642);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.05f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default2);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer composerM4465constructorimpl5 = Updater.m4465constructorimpl(composer);
            Updater.m4473setimpl(composerM4465constructorimpl5, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1168926001, "C120@4681L606,133@5304L28,134@5349L560:HomeScreen.kt#6jejvd");
            Modifier modifierM1101height3ABfNKs3 = SizeKt.m1101height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierM1101height3ABfNKs3);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor6);
            } else {
                composer.useNode();
            }
            Composer composerM4465constructorimpl6 = Updater.m4465constructorimpl(composer);
            Updater.m4473setimpl(composerM4465constructorimpl6, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2131382767, "C125@4933L290,131@5244L25:HomeScreen.kt#6jejvd");
            MiniMetric(R.drawable.ic_st_battery, vehicleState.getBatteryPercent() + "%", true, vehicleState.getCharging() ? Integer.valueOf(R.drawable.ic_st_bolt) : null, composer, 384, 0);
            OnlineBadge(vehicleState.getOnline(), composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, f2), composer, 6);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically3, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor7);
            } else {
                composer.useNode();
            }
            Composer composerM4465constructorimpl7 = Updater.m4465constructorimpl(composer);
            Updater.m4473setimpl(composerM4465constructorimpl7, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2101310218, "C139@5601L57,143@5837L11,140@5679L212:HomeScreen.kt#6jejvd");
            HeaderRangeLockKt.HeaderRangeMetric(R.drawable.ic_st_gauge, RangeDisplay.homeText(vehicleState.getRangeKm(), vehicleState.getVin()), false, null, composer, 0);
            TextKt.m10796TextNvy7gAk(vehicleState.getLocked() ? "已锁" : "未锁", null, MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11032getOnBackgroundVariant0d7_KjU(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24576, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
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
        return Unit.INSTANCE;
    }

    private static final void OnlineBadge(final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        long jM11032getOnBackgroundVariant0d7_KjU;
        Composer composerStartRestartGroup = composer.startRestartGroup(779926654);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(OnlineBadge)N(online)154@6109L350:HomeScreen.kt#6jejvd");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(779926654, i2, -1, "com.byd.lite.ui.home.OnlineBadge (HomeScreen.kt:152)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-2109759547);
                ComposerKt.sourceInformation(composerStartRestartGroup, "153@6037L11");
                jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2109758383);
                ComposerKt.sourceInformation(composerStartRestartGroup, "153@6073L11");
                jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11032getOnBackgroundVariant0d7_KjU();
            }
            composerStartRestartGroup.endReplaceGroup();
            long j = jM11032getOnBackgroundVariant0d7_KjU;
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -524281073, "C155@6171L55,156@6235L218:HomeScreen.kt#6jejvd");
            BoxKt.Box(BackgroundKt.m285backgroundbw27NRU(SizeKt.m1115size3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(6.0f)), j, RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m10796TextNvy7gAk(z ? "在线" : "离线", PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(5.0f), 0.0f, 0.0f, 0.0f, 14, null), j, null, TextUnitKt.getSp(13), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 1597488, 0, 262056);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.OnlineBadge$lambda$1(z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x0150  */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x0238  */
    /* JADX WARN: Code duplicated, block: B:73:0x0283  */
    /* JADX WARN: Code duplicated, block: B:76:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:81:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void MiniMetric(final int i, final String str, boolean z, Integer num, Composer composer, final int i2, final int i3) {
        int i4;
        String str2;
        boolean z2;
        int i5;
        Integer num2;
        int i6;
        boolean z3;
        final boolean z4;
        final Integer num3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z5;
        Integer num4;
        Function0<ComposeUiNode> constructor;
        long jM11032getOnBackgroundVariant0d7_KjU;
        long jM11031getOnBackground0d7_KjU;
        Composer composerStartRestartGroup = composer.startRestartGroup(-345632224);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MiniMetric)N(iconRes,value,highlight,trailingIconRes)173@6610L964:HomeScreen.kt#6jejvd");
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            str2 = str;
            i4 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                i4 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    num2 = num;
                    if (composerStartRestartGroup.changed(num2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i4 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i4 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    z4 = z2;
                    num3 = num2;
                } else {
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i5 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-345632224, i4, -1, "com.byd.lite.ui.home.MiniMetric (HomeScreen.kt:172)");
                    }
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 443667847, "C175@6716L23,174@6672L276,180@6957L280:HomeScreen.kt#6jejvd");
                    ImageVector imageVectorVectorResource = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, i, composerStartRestartGroup, ((i4 << 3) & 112) | 6);
                    if (z5) {
                        composerStartRestartGroup.startReplaceGroup(-2063893725);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "177@6825L11");
                        jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-2063892561);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "177@6861L11");
                        jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11032getOnBackgroundVariant0d7_KjU();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    IconKt.m10511Iconww6aTOc(imageVectorVectorResource, (String) null, SizeKt.m1115size3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(16.0f)), jM11032getOnBackgroundVariant0d7_KjU, composerStartRestartGroup, 432, 0);
                    long sp = TextUnitKt.getSp(14);
                    FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                    if (z5) {
                        composerStartRestartGroup.startReplaceGroup(-2063884573);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "184@7111L11");
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-2063883416);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "184@7147L11");
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11031getOnBackground0d7_KjU();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    TextKt.m10796TextNvy7gAk(str2, PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(6.0f), 0.0f, 0.0f, 0.0f, 14, null), jM11031getOnBackground0d7_KjU, null, sp, null, semiBold, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, (14 & (i4 >> 3)) | 1597488, 0, 262056);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (num4 != null) {
                        composerStartRestartGroup.startReplaceGroup(444260473);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "189@7337L31,191@7437L35,188@7289L269");
                        IconKt.m10511Iconww6aTOc(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, num4.intValue(), composerStartRestartGroup, ((i4 >> 6) & 112) | 6), "充电中", SizeKt.m1115size3ABfNKs(PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(5.0f), 0.0f, 0.0f, 0.0f, 14, null), Dp.m8157constructorimpl(16.0f)), ColorResources_androidKt.colorResource(R.color.charge_green, composerStartRestartGroup, 0), composerStartRestartGroup, 432, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(444528902);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z5;
                    num3 = num4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HomeScreenKt.MiniMetric$lambda$1(i, str, z4, num3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            num2 = num;
            if ((i4 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i4 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
                num3 = num2;
            } else {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i5 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-345632224, i4, -1, "com.byd.lite.ui.home.MiniMetric (HomeScreen.kt:172)");
                }
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4473setimpl(composerM4465constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4471reconcileimpl(composerM4465constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 443667847, "C175@6716L23,174@6672L276,180@6957L280:HomeScreen.kt#6jejvd");
                ImageVector imageVectorVectorResource2 = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, i, composerStartRestartGroup, ((i4 << 3) & 112) | 6);
                if (z5) {
                    composerStartRestartGroup.startReplaceGroup(-2063893725);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "177@6825L11");
                    jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2063892561);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "177@6861L11");
                    jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11032getOnBackgroundVariant0d7_KjU();
                }
                composerStartRestartGroup.endReplaceGroup();
                IconKt.m10511Iconww6aTOc(imageVectorVectorResource2, (String) null, SizeKt.m1115size3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(16.0f)), jM11032getOnBackgroundVariant0d7_KjU, composerStartRestartGroup, 432, 0);
                long sp2 = TextUnitKt.getSp(14);
                FontWeight semiBold2 = FontWeight.INSTANCE.getSemiBold();
                if (z5) {
                    composerStartRestartGroup.startReplaceGroup(-2063884573);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "184@7111L11");
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2063883416);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "184@7147L11");
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11031getOnBackground0d7_KjU();
                }
                composerStartRestartGroup.endReplaceGroup();
                TextKt.m10796TextNvy7gAk(str2, PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(6.0f), 0.0f, 0.0f, 0.0f, 14, null), jM11031getOnBackground0d7_KjU, null, sp2, null, semiBold2, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, (14 & (i4 >> 3)) | 1597488, 0, 262056);
                composerStartRestartGroup = composerStartRestartGroup;
                if (num4 != null) {
                    composerStartRestartGroup.startReplaceGroup(444260473);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "189@7337L31,191@7437L35,188@7289L269");
                    IconKt.m10511Iconww6aTOc(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, num4.intValue(), composerStartRestartGroup, ((i4 >> 6) & 112) | 6), "充电中", SizeKt.m1115size3ABfNKs(PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(5.0f), 0.0f, 0.0f, 0.0f, 14, null), Dp.m8157constructorimpl(16.0f)), ColorResources_androidKt.colorResource(R.color.charge_green, composerStartRestartGroup, 0), composerStartRestartGroup, 432, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(444528902);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z5;
                num3 = num4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HomeScreenKt.MiniMetric$lambda$1(i, str, z4, num3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        z2 = z;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                num2 = num;
                if (composerStartRestartGroup.changed(num2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i4 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i4 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
                num3 = num2;
            } else {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i5 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-345632224, i4, -1, "com.byd.lite.ui.home.MiniMetric (HomeScreen.kt:172)");
                }
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4465constructorimpl3 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl3, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4473setimpl(composerM4465constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4471reconcileimpl(composerM4465constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4473setimpl(composerM4465constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 443667847, "C175@6716L23,174@6672L276,180@6957L280:HomeScreen.kt#6jejvd");
                ImageVector imageVectorVectorResource3 = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, i, composerStartRestartGroup, ((i4 << 3) & 112) | 6);
                if (z5) {
                    composerStartRestartGroup.startReplaceGroup(-2063893725);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "177@6825L11");
                    jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2063892561);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "177@6861L11");
                    jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11032getOnBackgroundVariant0d7_KjU();
                }
                composerStartRestartGroup.endReplaceGroup();
                IconKt.m10511Iconww6aTOc(imageVectorVectorResource3, (String) null, SizeKt.m1115size3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(16.0f)), jM11032getOnBackgroundVariant0d7_KjU, composerStartRestartGroup, 432, 0);
                long sp3 = TextUnitKt.getSp(14);
                FontWeight semiBold3 = FontWeight.INSTANCE.getSemiBold();
                if (z5) {
                    composerStartRestartGroup.startReplaceGroup(-2063884573);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "184@7111L11");
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2063883416);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "184@7147L11");
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11031getOnBackground0d7_KjU();
                }
                composerStartRestartGroup.endReplaceGroup();
                TextKt.m10796TextNvy7gAk(str2, PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(6.0f), 0.0f, 0.0f, 0.0f, 14, null), jM11031getOnBackground0d7_KjU, null, sp3, null, semiBold3, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, (14 & (i4 >> 3)) | 1597488, 0, 262056);
                composerStartRestartGroup = composerStartRestartGroup;
                if (num4 != null) {
                    composerStartRestartGroup.startReplaceGroup(444260473);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "189@7337L31,191@7437L35,188@7289L269");
                    IconKt.m10511Iconww6aTOc(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, num4.intValue(), composerStartRestartGroup, ((i4 >> 6) & 112) | 6), "充电中", SizeKt.m1115size3ABfNKs(PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(5.0f), 0.0f, 0.0f, 0.0f, 14, null), Dp.m8157constructorimpl(16.0f)), ColorResources_androidKt.colorResource(R.color.charge_green, composerStartRestartGroup, 0), composerStartRestartGroup, 432, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(444528902);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z5;
                num3 = num4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HomeScreenKt.MiniMetric$lambda$1(i, str, z4, num3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        num2 = num;
        if ((i4 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i4 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            z4 = z2;
            num3 = num2;
        } else {
            if (i7 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i5 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-345632224, i4, -1, "com.byd.lite.ui.home.MiniMetric (HomeScreen.kt:172)");
            }
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM4465constructorimpl4 = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl4, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 443667847, "C175@6716L23,174@6672L276,180@6957L280:HomeScreen.kt#6jejvd");
            ImageVector imageVectorVectorResource4 = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, i, composerStartRestartGroup, ((i4 << 3) & 112) | 6);
            if (z5) {
                composerStartRestartGroup.startReplaceGroup(-2063893725);
                ComposerKt.sourceInformation(composerStartRestartGroup, "177@6825L11");
                jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2063892561);
                ComposerKt.sourceInformation(composerStartRestartGroup, "177@6861L11");
                jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11032getOnBackgroundVariant0d7_KjU();
            }
            composerStartRestartGroup.endReplaceGroup();
            IconKt.m10511Iconww6aTOc(imageVectorVectorResource4, (String) null, SizeKt.m1115size3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(16.0f)), jM11032getOnBackgroundVariant0d7_KjU, composerStartRestartGroup, 432, 0);
            long sp4 = TextUnitKt.getSp(14);
            FontWeight semiBold4 = FontWeight.INSTANCE.getSemiBold();
            if (z5) {
                composerStartRestartGroup.startReplaceGroup(-2063884573);
                ComposerKt.sourceInformation(composerStartRestartGroup, "184@7111L11");
                jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2063883416);
                ComposerKt.sourceInformation(composerStartRestartGroup, "184@7147L11");
                jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11031getOnBackground0d7_KjU();
            }
            composerStartRestartGroup.endReplaceGroup();
            TextKt.m10796TextNvy7gAk(str2, PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(6.0f), 0.0f, 0.0f, 0.0f, 14, null), jM11031getOnBackground0d7_KjU, null, sp4, null, semiBold4, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, (14 & (i4 >> 3)) | 1597488, 0, 262056);
            composerStartRestartGroup = composerStartRestartGroup;
            if (num4 != null) {
                composerStartRestartGroup.startReplaceGroup(444260473);
                ComposerKt.sourceInformation(composerStartRestartGroup, "189@7337L31,191@7437L35,188@7289L269");
                IconKt.m10511Iconww6aTOc(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, num4.intValue(), composerStartRestartGroup, ((i4 >> 6) & 112) | 6), "充电中", SizeKt.m1115size3ABfNKs(PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(5.0f), 0.0f, 0.0f, 0.0f, 14, null), Dp.m8157constructorimpl(16.0f)), ColorResources_androidKt.colorResource(R.color.charge_green, composerStartRestartGroup, 0), composerStartRestartGroup, 432, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(444528902);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z5;
            num3 = num4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.MiniMetric$lambda$1(i, str, z4, num3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void RealtimeStatusCard(final VehicleState vehicleState, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(40135982);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RealtimeStatusCard)N(state)201@7692L969,201@7680L981:HomeScreen.kt#6jejvd");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(vehicleState) : composerStartRestartGroup.changedInstance(vehicleState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(40135982, i2, -1, "com.byd.lite.ui.home.RealtimeStatusCard (HomeScreen.kt:200)");
            }
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(56895445, true, new Function3() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.RealtimeStatusCard$lambda$0(vehicleState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.RealtimeStatusCard$lambda$1(vehicleState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RealtimeStatusCard$lambda$0(VehicleState vehicleState, ColumnScope SectionCard, Composer composer, int i) throws XmlPullParserException, IOException {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        ComposerKt.sourceInformation(composer, "C202@7702L251,208@7962L233,214@8204L221,220@8434L221:HomeScreen.kt#6jejvd");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(56895445, i, -1, "com.byd.lite.ui.home.RealtimeStatusCard.<anonymous> (HomeScreen.kt:202)");
            }
            StatusItem[] statusItemArr = new StatusItem[2];
            statusItemArr[0] = new StatusItem(R.drawable.ic_st_car, "总里程", vehicleState.getOdometerKm() + " km", false, 8, null);
            statusItemArr[1] = new StatusItem(R.drawable.ic_tile_ac, "空调", vehicleState.getAcOn() ? "开 " + ((int) vehicleState.getAcTempC()) + "°" : "关", false, 8, null);
            StatusRow(CollectionsKt.listOf((Object[]) statusItemArr), composer, 0);
            StatusItem[] statusItemArr2 = new StatusItem[2];
            statusItemArr2[0] = new StatusItem(R.drawable.ic_st_door, "车门", doorText(vehicleState.getDoors()), false, 8, null);
            statusItemArr2[1] = new StatusItem(R.drawable.ic_st_trunk, "后备箱", vehicleState.getTrunkOpen() ? "已开启" : "已关闭", false, 8, null);
            StatusRow(CollectionsKt.listOf((Object[]) statusItemArr2), composer, 0);
            StatusRow(CollectionsKt.listOf((Object[]) new StatusItem[]{new StatusItem(R.drawable.ic_st_tire, "左前胎", tireValue(vehicleState.getTireFl()), false, 8, null), new StatusItem(R.drawable.ic_st_tire, "右前胎", tireValue(vehicleState.getTireFr()), false, 8, null)}), composer, 0);
            StatusRow(CollectionsKt.listOf((Object[]) new StatusItem[]{new StatusItem(R.drawable.ic_st_tire, "左后胎", tireValue(vehicleState.getTireRl()), false, 8, null), new StatusItem(R.drawable.ic_st_tire, "右后胎", tireValue(vehicleState.getTireRr()), false, 8, null)}), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void StatusRow(final List<StatusItem> list, Composer composer, final int i) throws XmlPullParserException, IOException {
        long jM11032getOnBackgroundVariant0d7_KjU;
        int i2;
        long jM11031getOnBackground0d7_KjU;
        Composer composerStartRestartGroup = composer.startRestartGroup(1454432436);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StatusRow)N(items)238@8868L1360:HomeScreen.kt#6jejvd");
        int i3 = (i & 6) == 0 ? ((i & 8) == 0 ? composerStartRestartGroup.changed(list) : composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        int i4 = 0;
        if (!composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1454432436, i3, -1, "com.byd.lite.ui.home.StatusRow (HomeScreen.kt:237)");
            }
            Modifier modifierM1050paddingVpY3zN4$default = PaddingKt.m1050paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8157constructorimpl(4.0f), 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(12.0f));
            int i5 = 844473419;
            String str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            int i6 = -1159599143;
            String str2 = "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1050paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = -553112988;
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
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
            int i8 = 1456264949;
            String str4 = "C101@5233L9:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -388311720, "C:HomeScreen.kt#6jejvd");
            composerStartRestartGroup.startReplaceGroup(-428168052);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*243@9055L1100");
            for (StatusItem statusItem : list) {
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i5, str);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i6, str2);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i4));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i7, str3);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4473setimpl(composerM4465constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4471reconcileimpl(composerM4465constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i8, str4);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -985203934, "C248@9256L28,247@9204L326,253@9547L594:HomeScreen.kt#6jejvd");
                ImageVector imageVectorVectorResource = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, statusItem.getIconRes(), composerStartRestartGroup, 6);
                if (statusItem.getHighlight()) {
                    composerStartRestartGroup.startReplaceGroup(1215150655);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "250@9391L11");
                    jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1215151819);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "250@9427L11");
                    jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11032getOnBackgroundVariant0d7_KjU();
                }
                composerStartRestartGroup.endReplaceGroup();
                String str5 = str2;
                String str6 = str;
                IconKt.m10511Iconww6aTOc(imageVectorVectorResource, (String) null, SizeKt.m1115size3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(20.0f)), jM11032getOnBackgroundVariant0d7_KjU, composerStartRestartGroup, 432, 0);
                Modifier modifierM1052paddingqDBjuR0$default = PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(8.0f), 0.0f, 0.0f, 0.0f, 14, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, i4);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, str5);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i4));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1052paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, str3);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4465constructorimpl3 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4473setimpl(composerM4465constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4471reconcileimpl(composerM4465constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4473setimpl(composerM4465constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 200420009, "C254@9619L295,263@10069L11,260@9935L188:HomeScreen.kt#6jejvd");
                String value = statusItem.getValue();
                long sp = TextUnitKt.getSp(14);
                FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                if (statusItem.getHighlight()) {
                    composerStartRestartGroup.startReplaceGroup(560661161);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "258@9831L11");
                    i2 = 6;
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11052getPrimary0d7_KjU();
                } else {
                    i2 = 6;
                    composerStartRestartGroup.startReplaceGroup(560662318);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "258@9867L11");
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11031getOnBackground0d7_KjU();
                }
                composerStartRestartGroup.endReplaceGroup();
                Composer composer2 = composerStartRestartGroup;
                TextKt.m10796TextNvy7gAk(value, null, jM11031getOnBackground0d7_KjU, null, sp, null, semiBold, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 1597440, 0, 262058);
                TextKt.m10796TextNvy7gAk(statusItem.getLabel(), null, MiuixTheme.INSTANCE.getColorScheme(composer2, i2).m11032getOnBackgroundVariant0d7_KjU(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 24576, 0, 262122);
                composerStartRestartGroup = composer2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                rowScopeInstance = rowScopeInstance2;
                str = str6;
                i5 = 844473419;
                str4 = str4;
                str2 = str5;
                i6 = -1159599143;
                str3 = str3;
                i8 = 1456264949;
                i7 = -553112988;
                i4 = 0;
            }
            RowScopeInstance rowScopeInstance4 = rowScopeInstance;
            composerStartRestartGroup.endReplaceGroup();
            if (list.size() == 1) {
                composerStartRestartGroup.startReplaceGroup(-428131725);
                ComposerKt.sourceInformation(composerStartRestartGroup, "268@10195L27");
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(-387155638);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.StatusRow$lambda$1(list, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void QuickControlCard(final VehicleState vehicleState, final CoroutineScope coroutineScope, final VehicleCapabilities vehicleCapabilities, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1160063647);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(QuickControlCard)N(state,scope,capabilities)279@10445L7,280@10488L16,290@10995L2075,290@10983L2087:HomeScreen.kt#6jejvd");
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? composerStartRestartGroup.changed(vehicleState) : composerStartRestartGroup.changedInstance(vehicleState) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(coroutineScope) : composerStartRestartGroup.changedInstance(coroutineScope) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(vehicleCapabilities) : composerStartRestartGroup.changedInstance(vehicleCapabilities) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1160063647, i2, -1, "com.byd.lite.ui.home.QuickControlCard (HomeScreen.kt:278)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(CarController.INSTANCE.getBusy(), null, composerStartRestartGroup, 0, 1);
            ControlCommand controlCommand = vehicleState.getLocked() ? ControlCommand.UNLOCK : ControlCommand.LOCK;
            ControlCommand controlCommand2 = vehicleState.getAcOn() ? ControlCommand.AC_OFF : ControlCommand.AC_ON;
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            listCreateListBuilder.add(TuplesKt.to(controlCommand, Integer.valueOf(iconFor(controlCommand))));
            listCreateListBuilder.add(TuplesKt.to(controlCommand2, Integer.valueOf(R.drawable.ic_tile_ac)));
            listCreateListBuilder.add(TuplesKt.to(ControlCommand.SHUTDOWN, Integer.valueOf(R.drawable.ic_act_power)));
            listCreateListBuilder.add(TuplesKt.to(ControlCommand.FIND_CAR, Integer.valueOf(R.drawable.ic_tile_find)));
            List listBuild = CollectionsKt.build(listCreateListBuilder);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listBuild) {
                if (vehicleCapabilities.supports((ControlCommand) ((Pair) obj).getFirst())) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = arrayList;
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(166939546, true, new Function3() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return HomeScreenKt.QuickControlCard$lambda$3(stateCollectAsState, arrayList2, coroutineScope, context, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return HomeScreenKt.QuickControlCard$lambda$4(vehicleState, coroutineScope, vehicleCapabilities, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit QuickControlCard$lambda$3(State state, List list, final CoroutineScope coroutineScope, final Context context, ColumnScope SectionCard, Composer composer, int i) {
        float f;
        Function0 function0;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        ComposerKt.sourceInformation(composer2, "C299@11263L1801:HomeScreen.kt#6jejvd");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(166939546, i, -1, "com.byd.lite.ui.home.QuickControlCard.<anonymous> (HomeScreen.kt:291)");
            }
            if (QuickControlCard$lambda$0(state)) {
                composer2.startReplaceGroup(-276073487);
                ComposerKt.sourceInformation(composer2, "295@11135L11,292@11029L215");
                f = 0.0f;
                function0 = null;
                TextKt.m10796TextNvy7gAk("处理中…", PaddingKt.m1052paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m8157constructorimpl(8.0f), 7, null), MiuixTheme.INSTANCE.getColorScheme(composer2, 6).m11052getPrimary0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24630, 0, 262120);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                f = 0.0f;
                function0 = null;
                composer2.startReplaceGroup(-275856952);
                composer2.endReplaceGroup();
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, function0);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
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
            Updater.m4473setimpl(composerM4465constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -166276996, "C:HomeScreen.kt#6jejvd");
            composer2.startReplaceGroup(1241562401);
            ComposerKt.sourceInformation(composer2, "*304@11481L439,318@12114L926,314@11937L1103");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final ControlCommand controlCommand = (ControlCommand) pair.component1();
                final int iIntValue = ((Number) pair.component2()).intValue();
                ComposerKt.sourceInformationMarkerStart(composer2, 958569396, "CC(remember):HomeScreen.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(coroutineScope) | composer2.changed(controlCommand.ordinal()) | composer2.changedInstance(context);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeScreenKt.QuickControlCard$lambda$3$0$0$0$0(coroutineScope, controlCommand, context);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                Function0 function1 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                CardKt.m10366Cardy8mjxYs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, null, null, null, true, false, QuickControlCard$lambda$0(state) ? function0 : function1, null, ComposableLambdaKt.rememberComposableLambda(344398579, true, new Function3() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return HomeScreenKt.QuickControlCard$lambda$3$0$0$1(iIntValue, controlCommand, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, 805502976, 350);
                composer2 = composer;
                rowScopeInstance = rowScopeInstance2;
            }
            composer.endReplaceGroup();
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
    public static final Unit QuickControlCard$lambda$3$0$0$0$0(CoroutineScope coroutineScope, ControlCommand controlCommand, Context context) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1(controlCommand, context, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickControlCard$lambda$3$0$0$1(int i, ControlCommand controlCommand, ColumnScope Card, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C319@12136L886:HomeScreen.kt#6jejvd");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(344398579, i2, -1, "com.byd.lite.ui.home.QuickControlCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:319)");
            }
            Modifier modifierM1050paddingVpY3zN4$default = PaddingKt.m1050paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8157constructorimpl(10.0f), 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1050paddingVpY3zN4$default);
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
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1036245132, "C324@12414L20,326@12537L11,323@12354L290,332@12822L11,329@12669L331:HomeScreen.kt#6jejvd");
            IconKt.m10511Iconww6aTOc(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, i, composer, 6), (String) null, SizeKt.m1115size3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(24.0f)), MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11052getPrimary0d7_KjU(), composer, 432, 0);
            TextKt.m10796TextNvy7gAk(labelFor(controlCommand), PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m8157constructorimpl(4.0f), 0.0f, 0.0f, 13, null), MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11031getOnBackground0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, TextAlign.m8028boximpl(TextAlign.INSTANCE.m8035getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer, 24624, 0, 261096);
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

    private static final void AcSettingsCard(final VehicleState vehicleState, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1920304330);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AcSettingsCard)N(state,onOpenSchedule)346@13229L7,347@13258L68,349@13344L2422,349@13332L2434:HomeScreen.kt#6jejvd");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(vehicleState) : composerStartRestartGroup.changedInstance(vehicleState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1920304330, i2, -1, "com.byd.lite.ui.home.AcSettingsCard (HomeScreen.kt:345)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1423471922, "CC(remember):HomeScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(AcScheduleStore.INSTANCE.load(context).getCycleMode()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(1098016305, true, new Function3() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.AcSettingsCard$lambda$3(vehicleState, mutableState, context, function0, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.AcSettingsCard$lambda$4(vehicleState, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int AcSettingsCard$lambda$1(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void AcSettingsCard$lambda$2(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    static final Unit AcSettingsCard$lambda$3(VehicleState vehicleState, final MutableState mutableState, final Context context, Function0 function0, ColumnScope SectionCard, Composer composer, int i) {
        String str;
        long jM11032getOnBackgroundVariant0d7_KjU;
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        ComposerKt.sourceInformation(composer, "C350@13354L1173,377@14536L30,378@14575L525,394@15109L30,395@15148L612:HomeScreen.kt#6jejvd");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1098016305, i, -1, "com.byd.lite.ui.home.AcSettingsCard.<anonymous> (HomeScreen.kt:350)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 445209930, "C355@13553L646,370@14212L305:HomeScreen.kt#6jejvd");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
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
            Updater.m4473setimpl(composerM4465constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1375961800, "C357@13675L37,359@13799L11,356@13623L267,366@14079L11,362@13907L278:HomeScreen.kt#6jejvd");
            IconKt.m10511Iconww6aTOc(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, R.drawable.ic_tile_ac, composer, 6), (String) null, SizeKt.m1115size3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(20.0f)), MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11052getPrimary0d7_KjU(), composer, 432, 0);
            TextKt.m10796TextNvy7gAk("空调设置", PaddingKt.m1052paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8157constructorimpl(8.0f), 0.0f, 0.0f, 0.0f, 14, null), MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11031getOnBackground0d7_KjU(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597494, 0, 262056);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (vehicleState.getAcOn()) {
                str = "已开启 " + ((int) vehicleState.getAcTempC()) + "°C";
            } else {
                str = "已关闭";
            }
            long sp = TextUnitKt.getSp(13);
            FontWeight medium = FontWeight.INSTANCE.getMedium();
            if (vehicleState.getAcOn()) {
                composer.startReplaceGroup(-1648178724);
                ComposerKt.sourceInformation(composer, "374@14435L11");
                jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11052getPrimary0d7_KjU();
            } else {
                composer.startReplaceGroup(-1648177560);
                ComposerKt.sourceInformation(composer, "374@14471L11");
                jM11032getOnBackgroundVariant0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11032getOnBackgroundVariant0d7_KjU();
            }
            composer.endReplaceGroup();
            TextKt.m10796TextNvy7gAk(str, null, jM11032getOnBackgroundVariant0d7_KjU, null, sp, null, medium, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597440, 0, 262058);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(10.0f)), composer, 6);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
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
            Updater.m4473setimpl(composerM4465constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1367798359, "C386@14886L11,382@14719L206,391@15044L11,388@14938L152:HomeScreen.kt#6jejvd");
            TextKt.m10796TextNvy7gAk(cycleLabel(AcSettingsCard$lambda$1(mutableState)), null, MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11031getOnBackground0d7_KjU(), null, TextUnitKt.getSp(26), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597440, 0, 262058);
            TextKt.m10796TextNvy7gAk("循环模式", null, MiuixTheme.INSTANCE.getColorScheme(composer, 6).m11032getOnBackgroundVariant0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24582, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(14.0f)), composer, 6);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default3);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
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
            Updater.m4473setimpl(composerM4465constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4473setimpl(composerM4465constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4471reconcileimpl(composerM4465constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4473setimpl(composerM4465constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1863599083, "C400@15324L149,399@15290L291,408@15594L156:HomeScreen.kt#6jejvd");
            ComposerKt.sourceInformationMarkerStart(composer, 752853537, "CC(remember):HomeScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.byd.lite.ui.home.HomeScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.AcSettingsCard$lambda$3$2$0$0(context, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.m10353ButtoneZJyerg((Function0) objRememberedValue, RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableSingletons$HomeScreenKt.INSTANCE.m8625getLambda$2133812102$app(), composer, 0, 6, PointerIconCompat.TYPE_GRAB);
            ButtonKt.m10353ButtoneZJyerg(function0, RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableSingletons$HomeScreenKt.INSTANCE.m8626getLambda$358589199$app(), composer, 0, 6, PointerIconCompat.TYPE_GRAB);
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
    public static final Unit AcSettingsCard$lambda$3$2$0$0(Context context, MutableState mutableState) {
        AcSettingsCard$lambda$2(mutableState, AcSettingsCard$lambda$1(mutableState) == 2 ? 1 : 2);
        AcScheduleStore.INSTANCE.setCycleMode(context, AcSettingsCard$lambda$1(mutableState));
        return Unit.INSTANCE;
    }

    private static final int iconFor(ControlCommand controlCommand) {
        switch (WhenMappings.$EnumSwitchMapping$0[controlCommand.ordinal()]) {
            case 1:
                return R.drawable.ic_tile_lock;
            case 2:
                return R.drawable.ic_act_unlock;
            case 3:
            case 4:
                return R.drawable.ic_tile_ac;
            case 5:
                return R.drawable.ic_act_power;
            case 6:
                return R.drawable.ic_tile_find;
            default:
                return R.drawable.ic_st_car;
        }
    }

    private static final String labelFor(ControlCommand controlCommand) {
        switch (WhenMappings.$EnumSwitchMapping$0[controlCommand.ordinal()]) {
            case 1:
                return "上锁";
            case 2:
                return "解锁";
            case 3:
                return "开空调";
            case 4:
                return "关空调";
            case 5:
                return "熄火";
            case 6:
                return "闪灯鸣笛";
            default:
                return controlCommand.getLabel();
        }
    }

    private static final String cycleLabel(int i) {
        if (i == 1) {
            return "外循环";
        }
        return "内循环";
    }

    private static final String tireValue(double d) {
        if (d <= 0.0d) {
            return "—";
        }
        if (d % 1.0d == 0.0d) {
            return ((int) d) + " kPa";
        }
        String str = String.format("%.1f kPa", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final String doorText(DoorState doorState) {
        if (doorState.getOpenCount() == 4) {
            return "全开";
        }
        if (doorState.getOpenCount() == 0) {
            return "已关闭";
        }
        return "开" + doorState.getOpenCount() + "扇";
    }

    private static final VehicleState HomeScreen$lambda$1(State<VehicleState> state) {
        return state.getValue();
    }

    private static final boolean QuickControlCard$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
