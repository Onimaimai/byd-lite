package com.byd.lite.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.byd.lite.BuildConfig;
import com.byd.lite.R;
import com.byd.lite.data.CarController;
import com.byd.lite.data.ControlCommand;
import com.byd.lite.data.VehicleState;
import com.byd.lite.range.RangeDisplay;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WidgetRenderer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ \u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J \u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\tH\u0002JD\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J,\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0002Ê\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, d2 = {"Lcom/byd/lite/widget/WidgetRenderer;", "", "<init>", "()V", "updateAll", "", "context", "Landroid/content/Context;", "state", "Lcom/byd/lite/data/VehicleState;", "updateLarge", "mgr", "Landroid/appwidget/AppWidgetManager;", "updateSmall", "largeViews", "Landroid/widget/RemoteViews;", "widgetId", "", "smallViews", "statusText", "", "bindControl", "provider", "Ljava/lang/Class;", "views", "slot", "viewId", "command", "Lcom/byd/lite/data/ControlCommand;", "refreshIntent", "Landroid/app/PendingIntent;", "requestCode", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WidgetRenderer {
    public static final int $stable = 0;
    public static final WidgetRenderer INSTANCE = new WidgetRenderer();

    private static final void bindOpenApp(Context context, RemoteViews remoteViews) {
        Intent intent = new Intent();
        intent.setClassName(BuildConfig.APPLICATION_ID, "com.byd.lite.MainActivity");
        intent.addFlags(872415232);
        remoteViews.setOnClickPendingIntent(R.id.widget_root, PendingIntent.getActivity(context, 0, intent, 201326592));
    }

    private final int requestCode(int widgetId, int slot) {
        return (widgetId * 16) + slot;
    }

    private WidgetRenderer() {
    }

    public static /* synthetic */ void updateAll$default(WidgetRenderer widgetRenderer, Context context, VehicleState vehicleState, int i, Object obj) {
        if ((i & 2) != 0) {
            vehicleState = CarController.INSTANCE.currentState();
        }
        widgetRenderer.updateAll(context, vehicleState);
    }

    public final void updateAll(Context context, VehicleState state) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        Intrinsics.checkNotNull(appWidgetManager);
        updateLarge(context, appWidgetManager, state);
        updateSmall(context, appWidgetManager, state);
    }

    private final void updateLarge(Context context, AppWidgetManager mgr, VehicleState state) {
        int[] appWidgetIds = mgr.getAppWidgetIds(new ComponentName(context, (Class<?>) VehicleWidgetProvider.class));
        Intrinsics.checkNotNull(appWidgetIds);
        if (appWidgetIds.length == 0) {
            return;
        }
        for (int i : appWidgetIds) {
            mgr.updateAppWidget(i, INSTANCE.largeViews(context, state, i));
        }
    }

    private final void updateSmall(Context context, AppWidgetManager mgr, VehicleState state) {
        int[] appWidgetIds = mgr.getAppWidgetIds(new ComponentName(context, (Class<?>) VehicleWidgetSmallProvider.class));
        Intrinsics.checkNotNull(appWidgetIds);
        if (appWidgetIds.length == 0) {
            return;
        }
        for (int i : appWidgetIds) {
            mgr.updateAppWidget(i, INSTANCE.smallViews(context, state, i));
        }
    }

    private final RemoteViews largeViews(Context context, VehicleState state, int widgetId) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.widget_vehicle_large);
        bindOpenApp(context, remoteViews);
        remoteViews.setTextViewText(R.id.tv_car_name, state.getModelName());
        remoteViews.setTextViewText(R.id.tv_battery, String.valueOf(state.getBatteryPercent()));
        remoteViews.setTextViewText(R.id.tv_range, RangeDisplay.text(state.getRangeKm(), state.getVin()));
        int i = R.id.tv_status;
        WidgetRenderer widgetRenderer = INSTANCE;
        remoteViews.setTextViewText(i, widgetRenderer.statusText(state));
        remoteViews.setTextViewText(R.id.btn_lock, state.getLocked() ? "解锁" : "上锁");
        remoteViews.setTextViewText(R.id.btn_ac, state.getAcOn() ? "关空调" : "开空调");
        remoteViews.setTextViewText(R.id.btn_trunk, "熄火");
        widgetRenderer.bindControl(context, VehicleWidgetProvider.class, remoteViews, widgetId, 1, R.id.btn_lock, state.getLocked() ? ControlCommand.UNLOCK : ControlCommand.LOCK);
        widgetRenderer.bindControl(context, VehicleWidgetProvider.class, remoteViews, widgetId, 2, R.id.btn_ac, state.getAcOn() ? ControlCommand.AC_OFF : ControlCommand.AC_ON);
        widgetRenderer.bindControl(context, VehicleWidgetProvider.class, remoteViews, widgetId, 3, R.id.btn_trunk, ControlCommand.SHUTDOWN);
        widgetRenderer.bindControl(context, VehicleWidgetProvider.class, remoteViews, widgetId, 4, R.id.btn_find, ControlCommand.FIND_CAR);
        remoteViews.setOnClickPendingIntent(R.id.btn_refresh, widgetRenderer.refreshIntent(context, VehicleWidgetProvider.class, widgetId, 0));
        remoteViews.setTextViewText(R.id.tv_refresh_time, BgRefresh.stampText(context, false));
        return remoteViews;
    }

    private final RemoteViews smallViews(Context context, VehicleState state, int widgetId) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.widget_vehicle_small);
        bindOpenApp(context, remoteViews);
        remoteViews.setTextViewText(R.id.tv_car_name, state.getModelName());
        remoteViews.setTextViewText(R.id.tv_battery, state.getBatteryPercent() + "%");
        remoteViews.setTextViewText(R.id.tv_range, RangeDisplay.compactText(state.getRangeKm(), state.getVin()));
        int i = R.id.tv_status;
        WidgetRenderer widgetRenderer = INSTANCE;
        remoteViews.setTextViewText(i, widgetRenderer.statusText(state));
        remoteViews.setTextViewText(R.id.btn_lock, state.getLocked() ? "解锁" : "上锁");
        remoteViews.setTextViewText(R.id.btn_ac, state.getAcOn() ? "关空调" : "开空调");
        widgetRenderer.bindControl(context, VehicleWidgetSmallProvider.class, remoteViews, widgetId, 1, R.id.btn_lock, state.getLocked() ? ControlCommand.UNLOCK : ControlCommand.LOCK);
        widgetRenderer.bindControl(context, VehicleWidgetSmallProvider.class, remoteViews, widgetId, 2, R.id.btn_ac, state.getAcOn() ? ControlCommand.AC_OFF : ControlCommand.AC_ON);
        remoteViews.setTextViewText(R.id.tv_refresh_time, BgRefresh.stampText(context, true));
        return remoteViews;
    }

    private final String statusText(VehicleState state) {
        StringBuilder sb = new StringBuilder();
        sb.append(state.getLocked() ? "已锁" : "未锁");
        sb.append("·");
        sb.append(state.getAcOn() ? "空调开" : "空调关");
        if (state.getCharging()) {
            sb.append("·充电");
        } else if (state.getDoors().getAnyOpen()) {
            sb.append("·车门");
        } else if (state.getWindowsOpen()) {
            sb.append("·车窗");
        }
        return sb.toString();
    }

    private final void bindControl(Context context, Class<?> provider, RemoteViews views, int widgetId, int slot, int viewId, ControlCommand command) {
        Intent intent = new Intent(context, provider);
        intent.setAction(WidgetContract.ACTION_CONTROL);
        intent.putExtra(WidgetContract.EXTRA_COMMAND, command.getId());
        views.setOnClickPendingIntent(viewId, PendingIntent.getBroadcast(context, requestCode(widgetId, slot), intent, 201326592));
    }

    private final PendingIntent refreshIntent(Context context, Class<?> provider, int widgetId, int slot) {
        Intent intent = new Intent(context, provider);
        intent.setAction(WidgetContract.ACTION_REFRESH);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, requestCode(widgetId, slot), intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }
}
