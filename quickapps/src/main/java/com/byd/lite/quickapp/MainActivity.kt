package com.byd.lite.quickapp

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.widget.Toast

/**
 * 快捷指令入口：启动即通过主 App 的 ContentProvider 下发指令，完成后退出。
 */
class MainActivity : Activity() {
    private val uri = Uri.parse("content://com.byd.lite.remote/control")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val cmd = BuildConfig.CMD
        val result = try {
            contentResolver.call(uri, "run", cmd, null)?.getString("result") ?: "无结果"
        } catch (t: Throwable) {
            "失败：${t.message}"
        }
        Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
        finish()
    }
}
