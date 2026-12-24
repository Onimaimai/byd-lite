package com.byd.lite.ui.ac

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * 预约到点广播接收：v1.1.8 起由 AcScheduleEngine 排程、AcDiag 执行。
 */
class AcScheduleReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        AcDiag.onReceive(this, context, intent)
    }
}
