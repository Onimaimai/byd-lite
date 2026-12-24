package com.byd.lite.widget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import com.byd.lite.R
import com.byd.lite.data.CarController
import com.byd.lite.data.ControlCommand
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * 大小两组件的公共逻辑：刷新与指令分发（goAsync + 协程）。
 */
abstract class BaseVehicleWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        CarController.ensureInit(context)
        WidgetRenderer.updateAll(context)
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        val action = intent.action ?: return
        when (action) {
            WidgetContract.ACTION_REFRESH, "com.byd.lite.widget.BG_REFRESH" ->
                runAsync(context) {
                    CarController.refresh()
                }
            WidgetContract.ACTION_CONTROL -> {
                val command = ControlCommand.fromId(intent.getStringExtra(WidgetContract.EXTRA_COMMAND))
                if (command != null) {
                    runAsync(context) {
                        CarController.send(command)
                        CarController.refresh()
                    }
                }
            }
        }
    }

    private fun runAsync(context: Context, block: suspend () -> Unit) {
        val pending = goAsync()
        CarController.ensureInit(context)
        CarController.scope.launch(Dispatchers.IO) {
            try {
                block()
            } catch (t: Throwable) {
                Log.w("BYDLite", "widget run failed", t)
            } finally {
                try {
                    pending.finish()
                } catch (_: Throwable) {
                }
            }
        }
    }
}

/** 大组件。 */
class VehicleWidgetProvider : BaseVehicleWidgetProvider()

/** 小组件。 */
class VehicleWidgetSmallProvider : BaseVehicleWidgetProvider()
