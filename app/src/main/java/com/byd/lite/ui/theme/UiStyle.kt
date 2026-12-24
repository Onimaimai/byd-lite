package com.byd.lite.ui.theme

import android.content.Context

/**
 * UI 风格：Miuix（HyperOS 设计语言）或 COUI（ColorOS 17 设计语言）。
 */
enum class UiStyle(val label: String) {
    Miuix("Miuix（HyperOS）"),
    Coui("COUI（ColorOS）");

    companion object {
        fun fromName(name: String?): UiStyle =
            entries.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: Miuix
    }
}

/**
 * UI 风格持久化（byd_lite_ui / style）。
 */
object StyleStore {
    private const val PREF = "byd_lite_ui"
    private const val KEY = "style"

    fun load(context: Context): UiStyle {
        val name = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .getString(KEY, UiStyle.Miuix.name)
        return UiStyle.fromName(name)
    }

    fun save(context: Context, style: UiStyle) {
        context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .edit().putString(KEY, style.name).apply()
    }
}
