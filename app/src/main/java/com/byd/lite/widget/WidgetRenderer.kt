package com.byd.lite.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.byd.lite.R
import com.byd.lite.data.CarController
import com.byd.lite.data.ControlCommand
import com.byd.lite.data.VehicleState
import com.byd.lite.range.RangeDisplay

/**
 * 大小两套小组件的渲染与 PendingIntent 绑定。
 */
object WidgetRenderer {

    fun updateAll(context: Context, state: VehicleState = CarController.currentState()) {
        updateLarge(context, state)
        updateSmall(context, state)
    }

    private fun requestCode(widgetId: Int, slot: Int): Int = widgetId * 16 + slot

    /** 点击卡片主体打开应用主界面。 */
    private fun openAppIntent(context: Context): PendingIntent {
        val intent = context.packageManager.getLaunchIntentForPackage(context.packageName)
            ?: android.content.Intent().setClassName(context, "com.byd.lite.MainActivity")
        intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK or android.content.Intent.FLAG_ACTIVITY_SINGLE_TOP)
        return PendingIntent.getActivity(
            context, 999, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    private fun controlIntent(context: Context, providerClass: Class<*>, command: ControlCommand?, requestCode: Int): PendingIntent {
        val intent = Intent(context, providerClass).apply {
            action = if (command != null) WidgetContract.ACTION_CONTROL else WidgetContract.ACTION_REFRESH
            if (command != null) putExtra(WidgetContract.EXTRA_COMMAND, command.id)
        }
        return PendingIntent.getBroadcast(
            context, requestCode, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    fun statusText(s: VehicleState): String {
        val base = (if (s.locked) "已锁" else "未锁") + "·" + (if (s.acOn) "空调开" else "空调关")
        return when {
            s.charging -> "$base·充电"
            s.doors.anyOpen -> "$base·车门"
            s.windowsOpen -> "$base·车窗"
            else -> base
        }
    }

    private fun updateLarge(context: Context, s: VehicleState) {
        val mgr = AppWidgetManager.getInstance(context)
        val provider = ComponentName(context, VehicleWidgetProvider::class.java)
        val ids = mgr.getAppWidgetIds(provider)
        if (ids.isEmpty()) return

        val lockCmd = if (s.locked) ControlCommand.UNLOCK else ControlCommand.LOCK
        val acCmd = if (s.acOn) ControlCommand.AC_OFF else ControlCommand.AC_ON

        for (id in ids) {
            val views = RemoteViews(context.packageName, R.layout.widget_vehicle_large)
            views.setTextViewText(R.id.tv_car_name, s.modelName)
            views.setTextViewText(R.id.tv_battery, s.batteryPercent.toString())
            views.setTextViewText(R.id.tv_range, RangeDisplay.homeText(s.rangeKm, s.vin).substringBefore('·'))
            views.setTextViewText(R.id.tv_status, statusText(s))
            views.setTextViewText(R.id.tv_refresh_time, BgRefresh.stampText(context, false))
            views.setTextViewText(R.id.btn_lock, if (s.locked) "解锁" else "上锁")
            views.setTextViewText(R.id.btn_ac, if (s.acOn) "关空调" else "开空调")
            views.setOnClickPendingIntent(R.id.widget_root, openAppIntent(context))
            views.setOnClickPendingIntent(R.id.btn_refresh, controlIntent(context, VehicleWidgetProvider::class.java, null, requestCode(id, 0)))
            views.setOnClickPendingIntent(R.id.btn_lock, controlIntent(context, VehicleWidgetProvider::class.java, lockCmd, requestCode(id, 1)))
            views.setOnClickPendingIntent(R.id.btn_ac, controlIntent(context, VehicleWidgetProvider::class.java, acCmd, requestCode(id, 2)))
            views.setOnClickPendingIntent(R.id.btn_trunk, controlIntent(context, VehicleWidgetProvider::class.java, ControlCommand.SHUTDOWN, requestCode(id, 3)))
            views.setOnClickPendingIntent(R.id.btn_find, controlIntent(context, VehicleWidgetProvider::class.java, ControlCommand.FIND_CAR, requestCode(id, 4)))
            mgr.updateAppWidget(id, views)
        }
    }

    private fun updateSmall(context: Context, s: VehicleState) {
        val mgr = AppWidgetManager.getInstance(context)
        val provider = ComponentName(context, VehicleWidgetSmallProvider::class.java)
        val ids = mgr.getAppWidgetIds(provider)
        if (ids.isEmpty()) return

        val lockCmd = if (s.locked) ControlCommand.UNLOCK else ControlCommand.LOCK
        val acCmd = if (s.acOn) ControlCommand.AC_OFF else ControlCommand.AC_ON

        for (id in ids) {
            val views = RemoteViews(context.packageName, R.layout.widget_vehicle_small)
            views.setTextViewText(R.id.tv_car_name, s.modelName)
            views.setTextViewText(R.id.tv_battery, s.batteryPercent.toString() + "%")
            views.setTextViewText(R.id.tv_range, RangeDisplay.homeText(s.rangeKm, s.vin).substringBefore('·').replace(" ", ""))
            views.setTextViewText(R.id.tv_status, statusText(s))
            views.setTextViewText(R.id.tv_refresh_time, BgRefresh.stampText(context, true))
            views.setTextViewText(R.id.btn_lock, if (s.locked) "解锁" else "上锁")
            views.setTextViewText(R.id.btn_ac, if (s.acOn) "关空调" else "开空调")
            views.setOnClickPendingIntent(R.id.widget_root, openAppIntent(context))
            views.setOnClickPendingIntent(R.id.btn_lock, controlIntent(context, VehicleWidgetSmallProvider::class.java, lockCmd, requestCode(id, 1)))
            views.setOnClickPendingIntent(R.id.btn_ac, controlIntent(context, VehicleWidgetSmallProvider::class.java, acCmd, requestCode(id, 2)))
            mgr.updateAppWidget(id, views)
        }
    }
}
