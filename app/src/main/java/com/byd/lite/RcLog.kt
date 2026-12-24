package com.byd.lite

import java.io.FileOutputStream

/** 远程控制日志：/sdcard/Android/data/com.byd.lite/files/rc.log */
object RcLog {
    @JvmStatic
    fun log(msg: String) {
        try {
            FileOutputStream("/sdcard/Android/data/com.byd.lite/files/rc.log", true).use { fos ->
                fos.write(msg.toByteArray())
                fos.write("\n".toByteArray())
            }
        } catch (_: Throwable) {
        }
    }
}
