package com.byd.lite.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect

/**
 * 页面内层返回分发。
 *
 * AppRoot（顶部「返回」按钮）在把 SubPage 置空回到首页之前，先调用 [handle]：
 * 如果当前子页面内部还有层级（例如预约设置里的编辑页 / 默认参数页），
 * 由页面先消费这次返回，AppRoot 不再跳回首页。
 */
object AppBack {
    @Volatile
    private var handler: (() -> Boolean)? = null

    @JvmStatic
    fun install(h: (() -> Boolean)?) {
        handler = h
    }

    @JvmStatic
    fun handle(): Boolean {
        val h = handler ?: return false
        return try {
            h()
        } catch (_: Throwable) {
            false
        }
    }
}

/**
 * 在页面组合期登记内层返回处理；返回 true 表示已消费（页面内已退出当前层级）。
 * 离开页面时自动注销。
 */
@Composable
fun InstallBackHandler(handler: () -> Boolean) {
    SideEffect { AppBack.install(handler) }
    DisposableEffect(Unit) {
        onDispose { AppBack.install(null) }
    }
}
