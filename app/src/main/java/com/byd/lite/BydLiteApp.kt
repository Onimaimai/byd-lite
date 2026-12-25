package com.byd.lite

import android.app.Application
import android.content.Context
import android.content.IntentFilter
import android.util.Log
import com.byd.lite.charge.ChargeGuard
import com.byd.lite.data.CarController
import com.byd.lite.data.VehicleState
import com.byd.lite.range.RangeDisplay
import com.byd.lite.widget.WidgetRenderer

class BydLiteApp : Application() {
    private var startedActivities = 0

    override fun onCreate() {
        super.onCreate()
        RangeDisplay.init(this)
        com.byd.lite.trip.TripCloud.restore(this)
        Log.w("BYDLite", "app onCreate")
        CarController.ensureInit(this)
        CarController.onStateChanged = { context: Context, state: VehicleState ->
            ChargeGuard.onState(context, state)
            WidgetRenderer.updateAll(context)
        }
        registerActivityLifecycleCallbacks(object : ActivityLifecycleCallbacks {
            override fun onActivityStarted(activity: android.app.Activity) {
                startedActivities++
                if (startedActivities == 1) CarController.setForeground(true)
            }
            override fun onActivityStopped(activity: android.app.Activity) {
                startedActivities = (startedActivities - 1).coerceAtLeast(0)
                if (startedActivities == 0) CarController.setForeground(false)
            }
            override fun onActivityCreated(activity: android.app.Activity, savedInstanceState: android.os.Bundle?) {}
            override fun onActivityResumed(activity: android.app.Activity) {}
            override fun onActivityPaused(activity: android.app.Activity) {}
            override fun onActivitySaveInstanceState(activity: android.app.Activity, outState: android.os.Bundle) {}
            override fun onActivityDestroyed(activity: android.app.Activity) {}
        })
        registerReceiver(
            InternalControlReceiver(),
            IntentFilter("com.byd.lite.action.INTERNAL_CONTROL"),
            Context.RECEIVER_NOT_EXPORTED,
        )
    }
}
