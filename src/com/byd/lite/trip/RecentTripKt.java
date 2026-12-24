package com.byd.lite.trip;

import android.content.Context;
import androidx.collection.SieveCacheKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import com.byd.lite.ui.components.ComponentsKt;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CoroutineScope;
import top.yukonga.miuix.kmp.basic.ButtonKt;

/* JADX INFO: compiled from: RecentTrip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\r\u0010\u0004\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0005\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"registerRecentTripItem", "", "scope", "Landroidx/compose/foundation/lazy/LazyListScope;", "RecentTripCard", "(Landroidx/compose/runtime/Composer;I)V", "time", "", "ms", "", "ui", "Lcom/byd/lite/trip/TripUi;", "now"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RecentTripKt {
    static final Unit RecentTripCard$lambda$5(int i, Composer composer, int i2) {
        RecentTripCard(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void registerRecentTripItem(LazyListScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        LazyListScope.item$default(scope, "recent_trip_card", null, ComposableSingletons$RecentTripKt.INSTANCE.m8595getLambda1$main(), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecentTripCard(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1189412651);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1189412651, i, -1, "com.byd.lite.trip.RecentTripCard (RecentTrip.kt:92)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            Context applicationContext = context.getApplicationContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1024442939);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(applicationContext);
            RecentTripKt$RecentTripCard$1$1 recentTripKt$RecentTripCard$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || recentTripKt$RecentTripCard$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                recentTripKt$RecentTripCard$1$1RememberedValue = new RecentTripKt$RecentTripCard$1$1(applicationContext, null);
                composerStartRestartGroup.updateRememberedValue(recentTripKt$RecentTripCard$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) recentTripKt$RecentTripCard$1$1RememberedValue, composerStartRestartGroup, 6);
            RecentTripProvider provider$main = RecentTripSource.INSTANCE.getProvider$main();
            int revision$main = RecentTripSource.INSTANCE.getRevision$main();
            composerStartRestartGroup.startReplaceGroup(-1024435548);
            boolean zChanged = composerStartRestartGroup.changed(provider$main) | composerStartRestartGroup.changed(revision$main);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(provider$main == null ? TripUi.Unavailable.INSTANCE : TripUi.Loading.INSTANCE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(revision$main);
            composerStartRestartGroup.startReplaceGroup(-1024429909);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(provider$main) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(applicationContext);
            RecentTripKt$RecentTripCard$2$1 recentTripKt$RecentTripCard$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || recentTripKt$RecentTripCard$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                recentTripKt$RecentTripCard$2$1RememberedValue = new RecentTripKt$RecentTripCard$2$1(provider$main, applicationContext, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(recentTripKt$RecentTripCard$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(provider$main, numValueOf, (Function2) recentTripKt$RecentTripCard$2$1RememberedValue, composerStartRestartGroup, 0);
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(1279995876, true, new AnonymousClass3(provider$main, revision$main, mutableState, context, coroutineScope, applicationContext), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.trip.RecentTripKt.0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecentTripKt.RecentTripCard$lambda$5(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripUi RecentTripCard$lambda$2(MutableState<TripUi> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.byd.lite.trip.RecentTripKt$RecentTripCard$3, reason: invalid class name */
    /* JADX INFO: compiled from: RecentTrip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $activityContext;
        final /* synthetic */ Context $context;
        final /* synthetic */ int $revision;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ RecentTripProvider $source;
        final /* synthetic */ MutableState<TripUi> $ui$delegate;

        AnonymousClass3(RecentTripProvider recentTripProvider, int i, MutableState<TripUi> mutableState, Context context, CoroutineScope coroutineScope, Context context2) {
            this.$source = recentTripProvider;
            this.$revision = i;
            this.$ui$delegate = mutableState;
            this.$activityContext = context;
            this.$scope = coroutineScope;
            this.$context = context2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x02fc  */
        /* JADX WARN: Code duplicated, block: B:129:0x0436  */
        public final void invoke(ColumnScope SectionCard, Composer composer, int i) {
            Integer durationMinutes;
            String str;
            StringBuilder sb;
            String str2;
            Composer composer2 = composer;
            Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
            if ((i & 17) != 16 || !composer2.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1279995876, i, -1, "com.byd.lite.trip.RecentTripCard.<anonymous> (RecentTrip.kt:120)");
                }
                ComponentsKt.CardTitle("最近行程", null, composer2, 6, 2);
                String sessionMessage$main = TripCloud.INSTANCE.getSessionMessage$main();
                composer2.startReplaceGroup(-284038017);
                if (sessionMessage$main != null) {
                    ComponentsKt.m8624InfoRowfWhpE4E("提示", sessionMessage$main, null, 0L, null, false, composer2, 6, 60);
                    Unit unit = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                TripUi tripUiRecentTripCard$lambda$2 = RecentTripKt.RecentTripCard$lambda$2(this.$ui$delegate);
                if (Intrinsics.areEqual(tripUiRecentTripCard$lambda$2, TripUi.Unavailable.INSTANCE)) {
                    composer2.startReplaceGroup(-284035074);
                    ComponentsKt.m8624InfoRowfWhpE4E("状态", "请登录行程云端", null, 0L, null, false, composer2, 54, 60);
                    composer2.endReplaceGroup();
                } else if (Intrinsics.areEqual(tripUiRecentTripCard$lambda$2, TripUi.Loading.INSTANCE)) {
                    composer2.startReplaceGroup(-284033317);
                    ComponentsKt.m8624InfoRowfWhpE4E("状态", "正在加载", null, 0L, null, false, composer2, 54, 60);
                    composer2.endReplaceGroup();
                } else if (Intrinsics.areEqual(tripUiRecentTripCard$lambda$2, TripUi.Empty.INSTANCE)) {
                    composer2.startReplaceGroup(-284031717);
                    ComponentsKt.m8624InfoRowfWhpE4E("状态", "暂无行程", null, 0L, null, false, composer2, 54, 60);
                    composer2.endReplaceGroup();
                } else if (Intrinsics.areEqual(tripUiRecentTripCard$lambda$2, TripUi.Failed.INSTANCE)) {
                    composer2.startReplaceGroup(-284030076);
                    ComponentsKt.m8624InfoRowfWhpE4E("状态", "加载失败，请刷新或重新登录", null, 0L, null, false, composer2, 54, 60);
                    composer2.endReplaceGroup();
                } else {
                    if (!(tripUiRecentTripCard$lambda$2 instanceof TripUi.Ready)) {
                        composer2.startReplaceGroup(-284034229);
                        composer2.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer2.startReplaceGroup(-214861579);
                    RecentTrip trip = ((TripUi.Ready) tripUiRecentTripCard$lambda$2).getTrip();
                    composer2.startReplaceGroup(-284026016);
                    boolean zChanged = composer2.changed(trip);
                    Object objRememberedValue = composer2.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Long.valueOf(System.currentTimeMillis()), null, 2, null);
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    MutableState mutableState = (MutableState) objRememberedValue;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-284022989);
                    boolean zChangedInstance = composer2.changedInstance(trip) | composer2.changed(mutableState);
                    RecentTripKt$RecentTripCard$3$2$1 recentTripKt$RecentTripCard$3$2$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance || recentTripKt$RecentTripCard$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        recentTripKt$RecentTripCard$3$2$1RememberedValue = new RecentTripKt$RecentTripCard$3$2$1(trip, mutableState, null);
                        composer2.updateRememberedValue(recentTripKt$RecentTripCard$3$2$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    EffectsKt.LaunchedEffect(trip, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) recentTripKt$RecentTripCard$3$2$1RememberedValue, composer2, 0);
                    Long startedAtMs = trip.getStartedAtMs();
                    if (startedAtMs == null || startedAtMs.longValue() <= 0) {
                        startedAtMs = null;
                    }
                    composer2.startReplaceGroup(-284017945);
                    if (startedAtMs != null) {
                        ComponentsKt.m8624InfoRowfWhpE4E("出发时间", RecentTripKt.time(startedAtMs.longValue()), null, 0L, null, false, composer2, 6, 60);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (trip.getOngoing()) {
                        composer2.startReplaceGroup(-284015876);
                        ComponentsKt.m8624InfoRowfWhpE4E("行程状态", "进行中", null, 0L, null, false, composer2, 54, 60);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-214505730);
                        Long endedAtMs = trip.getEndedAtMs();
                        if (endedAtMs == null || endedAtMs.longValue() <= 0) {
                            endedAtMs = null;
                        }
                        composer2.startReplaceGroup(-284012729);
                        if (endedAtMs != null) {
                            ComponentsKt.m8624InfoRowfWhpE4E("结束时间", RecentTripKt.time(endedAtMs.longValue()), null, 0L, null, false, composer2, 6, 60);
                            Unit unit3 = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        String endReason = trip.getEndReason();
                        if (Intrinsics.areEqual(endReason, "lock")) {
                            composer2.startReplaceGroup(-284009252);
                            ComponentsKt.m8624InfoRowfWhpE4E("结束状态", "已锁车", null, 0L, null, false, composer2, 54, 60);
                            composer2.endReplaceGroup();
                        } else if (Intrinsics.areEqual(endReason, "timeout")) {
                            composer2.startReplaceGroup(-284007331);
                            ComponentsKt.m8624InfoRowfWhpE4E("结束状态", "超时结束", null, 0L, null, false, composer2, 54, 60);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-214248740);
                            composer2.endReplaceGroup();
                        }
                        composer2.endReplaceGroup();
                    }
                    if (trip.getOngoing() && trip.getStartedAtMs() != null && invoke$lambda$2(mutableState) >= trip.getStartedAtMs().longValue()) {
                        durationMinutes = Integer.valueOf((int) RangesKt.coerceAtMost((invoke$lambda$2(mutableState) - trip.getStartedAtMs().longValue()) / DurationKt.MILLIS_IN_MINUTE, SieveCacheKt.NodeLinkMask));
                    } else {
                        durationMinutes = trip.getDurationMinutes();
                    }
                    if (durationMinutes == null || durationMinutes.intValue() < 0) {
                        durationMinutes = null;
                    }
                    composer2.startReplaceGroup(-283996198);
                    if (durationMinutes != null) {
                        int iIntValue = durationMinutes.intValue();
                        if (iIntValue < 60) {
                            sb = new StringBuilder();
                            sb.append(iIntValue);
                            str2 = " 分钟";
                        } else {
                            sb = new StringBuilder();
                            sb.append(iIntValue / 60);
                            sb.append(" 小时 ");
                            sb.append(iIntValue % 60);
                            str2 = " 分";
                        }
                        sb.append(str2);
                        ComponentsKt.m8624InfoRowfWhpE4E("时长", sb.toString(), null, 0L, null, false, composer2, 6, 60);
                        Unit unit4 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    Double distanceKm = trip.getDistanceKm();
                    if (distanceKm != null) {
                        double dDoubleValue = distanceKm.doubleValue();
                        if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue) || dDoubleValue < 0.0d) {
                            distanceKm = null;
                        }
                    } else {
                        distanceKm = null;
                    }
                    composer2.startReplaceGroup(-283990354);
                    if (distanceKm != null) {
                        double dDoubleValue2 = distanceKm.doubleValue();
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str3 = String.format(Locale.getDefault(), "%.2f km", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        ComponentsKt.m8624InfoRowfWhpE4E("里程", str3, null, 0L, null, false, composer2, 6, 60);
                        Unit unit5 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    RangeEstimator.Result estimate = trip.getEstimate();
                    Double avgKwhPer100Km = trip.getAvgKwhPer100Km();
                    if (estimate != null) {
                        composer2.startReplaceGroup(-213573715);
                        ComponentsKt.m8624InfoRowfWhpE4E("耗电百分比", estimate.socDropPercentPoints + "%", null, 0L, null, false, composer2, 6, 60);
                        Double estimatedRemainingKm = trip.getEstimatedRemainingKm();
                        Integer currentSoc = trip.getCurrentSoc();
                        if (estimatedRemainingKm != null && estimatedRemainingKm.doubleValue() > 0.0d && currentSoc != null) {
                            composer2.startReplaceGroup(-213340223);
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            String str4 = String.format(Locale.getDefault(), "%.0f km", Arrays.copyOf(new Object[]{estimatedRemainingKm}, 1));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            ComponentsKt.m8624InfoRowfWhpE4E("预计剩余里程", str4, null, 0L, null, false, composer2, 6, 60);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-213213898);
                            ComponentsKt.m8624InfoRowfWhpE4E("预计剩余里程", "—", null, 0L, null, false, composer2, 54, 60);
                            composer2.endReplaceGroup();
                        }
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-213119596);
                        ComponentsKt.m8624InfoRowfWhpE4E("耗电百分比", "—", null, 0L, null, false, composer2, 54, 60);
                        ComponentsKt.m8624InfoRowfWhpE4E("预计剩余里程", "—", null, 0L, null, false, composer, 54, 60);
                        composer.endReplaceGroup();
                    }
                    if (avgKwhPer100Km != null) {
                        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                        str = String.format(Locale.getDefault(), "%.1f kWh/100km", Arrays.copyOf(new Object[]{avgKwhPer100Km}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = "—";
                    }
                    composer2 = composer;
                    ComponentsKt.m8624InfoRowfWhpE4E("50km平均电耗", str, null, 0L, null, false, composer2, 6, 60);
                    Double maxSpeed = trip.getMaxSpeed();
                    if (maxSpeed != null) {
                        double dDoubleValue3 = maxSpeed.doubleValue();
                        if (Double.isInfinite(dDoubleValue3) || Double.isNaN(dDoubleValue3) || dDoubleValue3 < 0.0d) {
                            maxSpeed = null;
                        }
                    } else {
                        maxSpeed = null;
                    }
                    composer2.startReplaceGroup(-283960233);
                    if (maxSpeed != null) {
                        ComponentsKt.m8624InfoRowfWhpE4E("最高速度", Math.round(maxSpeed.doubleValue()) + " km/h", null, 0L, null, false, composer2, 6, 60);
                        Unit unit6 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-283958028);
                    if (trip.getStartedAtMs() == null && trip.getEndedAtMs() == null && trip.getDistanceKm() == null && trip.getPointCount() == null) {
                        ComponentsKt.m8624InfoRowfWhpE4E("状态", "行程详情不可用", null, 0L, null, false, composer2, 54, 60);
                    }
                    composer2.endReplaceGroup();
                    if (this.$source != null && trip.getTripId() != null) {
                        RoutePreviewKt.RoutePreview(this.$source, this.$revision, trip.getTripId(), composer2, 0);
                    }
                    composer2.endReplaceGroup();
                }
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-933059762, true, new AnonymousClass13(this.$source, this.$activityContext, this.$scope, this.$context), composer2, 54), composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer2.skipToGroupEnd();
        }

        private static final long invoke$lambda$2(MutableState<Long> mutableState) {
            return mutableState.getValue().longValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$3(MutableState<Long> mutableState, long j) {
            mutableState.setValue(Long.valueOf(j));
        }

        /* JADX INFO: renamed from: com.byd.lite.trip.RecentTripKt$RecentTripCard$3$13, reason: invalid class name */
        /* JADX INFO: compiled from: RecentTrip.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class AnonymousClass13 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $activityContext;
            final /* synthetic */ Context $context;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ RecentTripProvider $source;

            AnonymousClass13(RecentTripProvider recentTripProvider, Context context, CoroutineScope coroutineScope, Context context2) {
                this.$source = recentTripProvider;
                this.$activityContext = context;
                this.$scope = coroutineScope;
                this.$context = context2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
                invoke(boxWithConstraintsScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
                int i2;
                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                if ((i & 6) == 0) {
                    i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
                } else {
                    i2 = i;
                }
                if ((i2 & 19) != 18 || !composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-933059762, i2, -1, "com.byd.lite.trip.RecentTripCard.<anonymous>.<anonymous> (RecentTrip.kt:174)");
                    }
                    boolean z = Dp.m8156compareTo0680j_4(BoxWithConstraints.mo766getMaxWidthD9Ej5fM(), Dp.m8157constructorimpl(380.0f)) >= 0;
                    if (this.$source == null) {
                        composer.startReplaceGroup(165974055);
                        composer.startReplaceGroup(1390828374);
                        boolean zChangedInstance = composer.changedInstance(this.$activityContext) | composer.changedInstance(this.$scope);
                        final Context context = this.$activityContext;
                        final CoroutineScope coroutineScope = this.$scope;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.byd.lite.trip.RecentTripKt.RecentTripCard.3.13.0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AnonymousClass13.invoke$lambda$1$lambda$0(context, coroutineScope);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        ButtonKt.m10353ButtoneZJyerg((Function0) objRememberedValue, null, false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableSingletons$RecentTripKt.INSTANCE.m8596getLambda2$main(), composer, 0, 6, 1022);
                        composer.endReplaceGroup();
                    } else if (z) {
                        composer.startReplaceGroup(166119910);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(12.0f));
                        final Context context2 = this.$context;
                        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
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
                        composer.startReplaceGroup(-568269694);
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.byd.lite.trip.RecentTripKt.RecentTripCard.3.13.1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AnonymousClass13.invoke$lambda$6$lambda$3$lambda$2();
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        ButtonKt.m10353ButtoneZJyerg((Function0) objRememberedValue2, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableSingletons$RecentTripKt.INSTANCE.m8597getLambda3$main(), composer, 6, 6, PointerIconCompat.TYPE_GRAB);
                        composer.startReplaceGroup(-568265919);
                        boolean zChangedInstance2 = composer.changedInstance(context2);
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.byd.lite.trip.RecentTripKt.RecentTripCard.3.13.2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AnonymousClass13.invoke$lambda$6$lambda$5$lambda$4(context2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        composer.endReplaceGroup();
                        ButtonKt.m10353ButtoneZJyerg((Function0) objRememberedValue3, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableSingletons$RecentTripKt.INSTANCE.m8598getLambda4$main(), composer, 0, 6, PointerIconCompat.TYPE_GRAB);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(166561598);
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_5 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(8.0f));
                        final Context context3 = this.$context;
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, 6);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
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
                        composer.startReplaceGroup(-568255454);
                        Object objRememberedValue4 = composer.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.byd.lite.trip.RecentTripKt.RecentTripCard.3.13.3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AnonymousClass13.invoke$lambda$11$lambda$8$lambda$7();
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue4);
                        }
                        composer.endReplaceGroup();
                        ButtonKt.m10353ButtoneZJyerg((Function0) objRememberedValue4, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableSingletons$RecentTripKt.INSTANCE.m8599getLambda5$main(), composer, 54, 6, PointerIconCompat.TYPE_GRAB);
                        composer.startReplaceGroup(-568251551);
                        boolean zChangedInstance3 = composer.changedInstance(context3);
                        Object objRememberedValue5 = composer.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.byd.lite.trip.RecentTripKt.RecentTripCard.3.13.4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AnonymousClass13.invoke$lambda$11$lambda$10$lambda$9(context3);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue5);
                        }
                        composer.endReplaceGroup();
                        ButtonKt.m10353ButtoneZJyerg((Function0) objRememberedValue5, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0.0f, 0.0f, 0.0f, null, null, null, null, ComposableSingletons$RecentTripKt.INSTANCE.m8600getLambda6$main(), composer, 48, 6, PointerIconCompat.TYPE_GRAB);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer.skipToGroupEnd();
            }

            static final Unit invoke$lambda$1$lambda$0(Context context, CoroutineScope coroutineScope) {
                TripCloud.INSTANCE.loginDialog(context, coroutineScope);
                return Unit.INSTANCE;
            }

            static final Unit invoke$lambda$6$lambda$3$lambda$2() {
                RecentTripSource.refresh();
                return Unit.INSTANCE;
            }

            static final Unit invoke$lambda$6$lambda$5$lambda$4(Context context) {
                TripCloud tripCloud = TripCloud.INSTANCE;
                Intrinsics.checkNotNull(context);
                tripCloud.logout(context);
                return Unit.INSTANCE;
            }

            static final Unit invoke$lambda$11$lambda$8$lambda$7() {
                RecentTripSource.refresh();
                return Unit.INSTANCE;
            }

            static final Unit invoke$lambda$11$lambda$10$lambda$9(Context context) {
                TripCloud tripCloud = TripCloud.INSTANCE;
                Intrinsics.checkNotNull(context);
                tripCloud.logout(context);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String time(long j) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
