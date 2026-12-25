package com.byd.lite.ui.ac

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * 开机 / 应用被覆盖安装后，系统会清空本应用已登记的 AlarmManager 闹钟
 * （包更新时 dumpsys alarm 里能看到 AC_SCHEDULE 全部 pi_cancelled）。
 * 这里收到系统广播后重新登记全部空调预约，避免“预约到点不触发”。
 */
class AcScheduleBootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        val ctx = context?.applicationContext ?: return
        when (intent?.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_LOCKED_BOOT_COMPLETED,
            Intent.ACTION_MY_PACKAGE_REPLACED -> {
                try {
                    AcScheduleEngine.apply(ctx)
                } catch (_: Throwable) {
                }
            }
        }
    }
}
