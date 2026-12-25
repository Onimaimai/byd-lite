package com.byd.lite.ui.ac

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * 预约到点广播接收：转发 AcScheduleEngine（多预约执行器，按 EXTRA_ID 严格匹配）。
 * v1.x 的 AcDiag 执行器已断开（它无条件执行 AC_ON，导致"预约车门解锁却开空调"）。
 */
class AcScheduleReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        AcScheduleEngine.onReceive(this, context, intent)
    }
}
