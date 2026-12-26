package com.byd.lite.quickapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.Uri

/** 自动任务触发入口：收到广播即下发指令。 */
class TriggerReceiver : BroadcastReceiver() {
    private val uri = Uri.parse("content://com.byd.lite.remote/control")

    override fun onReceive(context: Context, intent: Intent) {
        val result = try {
            context.contentResolver.call(uri, "run", BuildConfig.CMD, null)?.getString("result") ?: "无结果"
        } catch (t: Throwable) {
            "失败：${t.message}"
        }
        android.widget.Toast.makeText(context, result, android.widget.Toast.LENGTH_SHORT).show()
    }
}
