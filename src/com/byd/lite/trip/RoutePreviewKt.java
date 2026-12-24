package com.byd.lite.trip;

import android.content.Context;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import com.byd.lite.ui.components.ComponentsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoutePreview.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u008e\u0002"}, d2 = {"RoutePreview", "", "source", "Lcom/byd/lite/trip/RecentTripProvider;", "revision", "", "id", "", "(Lcom/byd/lite/trip/RecentTripProvider;ILjava/lang/String;Landroidx/compose/runtime/Composer;I)V", "state", "Lcom/byd/lite/trip/RouteState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RoutePreviewKt {
    static final Unit RoutePreview$lambda$10(RecentTripProvider recentTripProvider, int i, String str, int i2, Composer composer, int i3) {
        RoutePreview(recentTripProvider, i, str, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void RoutePreview(RecentTripProvider recentTripProvider, final int i, String str, Composer composer, final int i2) {
        int i3;
        final RecentTripProvider source = recentTripProvider;
        final String id = str;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(id, "id");
        Composer composerStartRestartGroup = composer.startRestartGroup(-119805648);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? composerStartRestartGroup.changed(source) : composerStartRestartGroup.changedInstance(source) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(id) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-119805648, i4, -1, "com.byd.lite.trip.RoutePreview (RoutePreview.kt:30)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context applicationContext = ((Context) objConsume).getApplicationContext();
            composerStartRestartGroup.startReplaceGroup(-1997381945);
            int i5 = i4 & 14;
            int i6 = i4 & 896;
            boolean z = ((i4 & 112) == 32) | (i5 == 4 || ((i4 & 8) != 0 && composerStartRestartGroup.changed(source))) | (i6 == 256);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(RouteState.Loading.INSTANCE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(i);
            composerStartRestartGroup.startReplaceGroup(-1997377776);
            boolean zChanged = (i5 == 4 || ((i4 & 8) != 0 && composerStartRestartGroup.changedInstance(source))) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(applicationContext) | (i6 == 256);
            RoutePreviewKt$RoutePreview$1$1 routePreviewKt$RoutePreview$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || routePreviewKt$RoutePreview$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                routePreviewKt$RoutePreview$1$1RememberedValue = new RoutePreviewKt$RoutePreview$1$1(applicationContext, recentTripProvider, id, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(routePreviewKt$RoutePreview$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            source = recentTripProvider;
            id = str;
            EffectsKt.LaunchedEffect(source, numValueOf, id, (Function2) routePreviewKt$RoutePreview$1$1RememberedValue, composerStartRestartGroup, i4 & 1022);
            final RouteState routeStateRoutePreview$lambda$1 = RoutePreview$lambda$1(mutableState);
            if (Intrinsics.areEqual(routeStateRoutePreview$lambda$1, RouteState.Loading.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(-1997366166);
                ComponentsKt.m8624InfoRowfWhpE4E("轨迹", "加载中", null, 0L, null, false, composerStartRestartGroup, 54, 60);
                composerStartRestartGroup.endReplaceGroup();
            } else if (Intrinsics.areEqual(routeStateRoutePreview$lambda$1, RouteState.Failed.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(-1997364557);
                ComponentsKt.m8624InfoRowfWhpE4E("轨迹", "加载失败，请刷新行程重试", null, 0L, null, false, composerStartRestartGroup, 54, 60);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(routeStateRoutePreview$lambda$1 instanceof RouteState.Ready)) {
                    composerStartRestartGroup.startReplaceGroup(-1997366097);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-1997361019);
                if (((RouteState.Ready) routeStateRoutePreview$lambda$1).getPoints().size() < 2) {
                    composerStartRestartGroup.startReplaceGroup(-1997361874);
                    ComponentsKt.m8624InfoRowfWhpE4E("轨迹", "有效轨迹点不足", null, 0L, null, false, composerStartRestartGroup, 54, 60);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1788598510);
                    Modifier modifierM1101height3ABfNKs = SizeKt.m1101height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8157constructorimpl(160.0f));
                    composerStartRestartGroup.startReplaceGroup(-1997357495);
                    boolean zChanged2 = composerStartRestartGroup.changed(routeStateRoutePreview$lambda$1);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.byd.lite.trip.RoutePreviewKt.0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RoutePreviewKt.RoutePreview$lambda$9$lambda$8(routeStateRoutePreview$lambda$1, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CanvasKt.Canvas(modifierM1101height3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 6);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.trip.RoutePreviewKt.1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RoutePreviewKt.RoutePreview$lambda$10(source, i, id, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final RouteState RoutePreview$lambda$1(MutableState<RouteState> mutableState) {
        return mutableState.getValue();
    }

    static final Unit RoutePreview$lambda$9$lambda$8(RouteState routeState, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        List<RoutePoint> points = ((RouteState.Ready) routeState).getPoints();
        List<RoutePoint> list = points;
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double lat = ((RoutePoint) it.next()).getLat();
        while (it.hasNext()) {
            lat = Math.min(lat, ((RoutePoint) it.next()).getLat());
        }
        Iterator<T> it2 = list.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        double lat2 = ((RoutePoint) it2.next()).getLat();
        while (it2.hasNext()) {
            lat2 = Math.max(lat2, ((RoutePoint) it2.next()).getLat());
        }
        double lng = ((RoutePoint) CollectionsKt.first((List) points)).getLng();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            double lng2 = ((RoutePoint) it3.next()).getLng() - lng;
            if (lng2 > 180.0d) {
                lng2 -= 360.0d;
            }
            if (lng2 < -180.0d) {
                lng2 += 360.0d;
            }
            arrayList.add(Double.valueOf(lng2));
        }
        ArrayList arrayList2 = arrayList;
        double dMax = Math.max(1.0E-6d, Math.cos(((lat + lat2) * 3.141592653589793d) / 360.0d));
        ArrayList arrayList3 = arrayList2;
        Double dMinOrNull = CollectionsKt.minOrNull((Iterable<? extends Double>) arrayList3);
        Intrinsics.checkNotNull(dMinOrNull);
        double dDoubleValue = dMinOrNull.doubleValue();
        Double dMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Double>) arrayList3);
        Intrinsics.checkNotNull(dMaxOrNull);
        double dMax2 = Math.max((dMaxOrNull.doubleValue() - dDoubleValue) * dMax, 1.0E-6d);
        double dMax3 = Math.max(lat2 - lat, 1.0E-6d);
        float f = Canvas.mo432toPx0680j_4(Dp.m8157constructorimpl(12.0f)) * 2.0f;
        double dMin = Math.min(((double) Math.max(1.0f, Size.m5169getWidthimpl(Canvas.mo5919getSizeNHjbRc()) - f)) / dMax2, ((double) Math.max(1.0f, Size.m5166getHeightimpl(Canvas.mo5919getSizeNHjbRc()) - f)) / dMax3);
        float fM5169getWidthimpl = (Size.m5169getWidthimpl(Canvas.mo5919getSizeNHjbRc()) - ((float) (dMax2 * dMin))) / 2.0f;
        double d = dDoubleValue;
        float fM5166getHeightimpl = (Size.m5166getHeightimpl(Canvas.mo5919getSizeNHjbRc()) - ((float) (dMax3 * dMin))) / 2.0f;
        Path Path = AndroidPath_androidKt.Path();
        ArrayList arrayList4 = arrayList2;
        long jRoutePreview$lambda$9$lambda$8$at = RoutePreview$lambda$9$lambda$8$at(fM5169getWidthimpl, arrayList4, d, dMax, dMin, fM5166getHeightimpl, lat2, points, 0);
        float f2 = fM5169getWidthimpl;
        Path.moveTo(Offset.m5100getXimpl(jRoutePreview$lambda$9$lambda$8$at), Offset.m5101getYimpl(jRoutePreview$lambda$9$lambda$8$at));
        int size = points.size();
        int i = 1;
        while (true) {
            int i2 = i;
            if (i2 >= size) {
                float f3 = f2;
                double d2 = d;
                float f4 = fM5166getHeightimpl;
                ArrayList arrayList5 = arrayList4;
                DrawScope.m5909drawPathLG529CI$default(Canvas, Path, ColorKt.Color(4282549748L), 0.0f, new Stroke(Canvas.mo432toPx0680j_4(Dp.m8157constructorimpl(3.0f)), 0.0f, StrokeCap.INSTANCE.m5720getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
                DrawScope.m5900drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(4279673674L), Canvas.mo432toPx0680j_4(Dp.m8157constructorimpl(5.0f)), RoutePreview$lambda$9$lambda$8$at(f3, arrayList5, d2, dMax, dMin, f4, lat2, points, 0), 0.0f, null, null, 0, 120, null);
                DrawScope.m5900drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(4292617766L), Canvas.mo432toPx0680j_4(Dp.m8157constructorimpl(5.0f)), RoutePreview$lambda$9$lambda$8$at(f3, arrayList5, d2, dMax, dMin, f4, lat2, points, CollectionsKt.getLastIndex(points)), 0.0f, null, null, 0, 120, null);
                return Unit.INSTANCE;
            }
            float f5 = f2;
            long jRoutePreview$lambda$9$lambda$8$at2 = RoutePreview$lambda$9$lambda$8$at(f5, arrayList4, d, dMax, dMin, fM5166getHeightimpl, lat2, points, i2);
            float f6 = fM5166getHeightimpl;
            Path.lineTo(Offset.m5100getXimpl(jRoutePreview$lambda$9$lambda$8$at2), Offset.m5101getYimpl(jRoutePreview$lambda$9$lambda$8$at2));
            i = i2 + 1;
            arrayList4 = arrayList4;
            f2 = f5;
            d = d;
            fM5166getHeightimpl = f6;
        }
    }

    private static final long RoutePreview$lambda$9$lambda$8$at(float f, List<Double> list, double d, double d2, double d3, float f2, double d4, List<RoutePoint> list2, int i) {
        return OffsetKt.Offset(f + ((float) ((list.get(i).doubleValue() - d) * d2 * d3)), f2 + ((float) ((d4 - list2.get(i).getLat()) * d3)));
    }
}
