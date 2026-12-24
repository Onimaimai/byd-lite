package com.byd.lite.ui.ac

import android.content.Context

/**
 * 重复规则（旧版单条预约用，兼容读取）。
 */
enum class AcRepeat { ONCE, DAILY, WEEKDAYS, WEEKENDS, CUSTOM }

/**
 * 旧版单条预约模型（v1.x 存储 `byd_lite_ac_schedule` 顶层键）。
 */
data class AcSchedule(
    val enabled: Boolean = false,
    val repeat: AcRepeat = AcRepeat.DAILY,
    val weekdays: Set<Int> = setOf(1, 2, 3, 4, 5, 6, 7),
    val hour: Int = 8,
    val minute: Int = 0,
    val durationMin: Int = 10,
    val tempC: Int = 24,
    val cycleMode: Int = 2,
) {
    fun effectiveWeekdays(): Set<Int> = when (repeat) {
        AcRepeat.ONCE, AcRepeat.DAILY -> setOf(1, 2, 3, 4, 5, 6, 7)
        AcRepeat.WEEKDAYS -> setOf(1, 2, 3, 4, 5)
        AcRepeat.WEEKENDS -> setOf(6, 7)
        AcRepeat.CUSTOM -> weekdays.ifEmpty { setOf(1, 2, 3, 4, 5, 6, 7) }
    }
}

/**
 * 旧版预约存取。v1.1.8 起多预约列表由 AcScheduleEngine 管理，本类仍承载
 * cycleMode（首页空调卡）与 controlParamsFor 的默认参数读取。
 */
object AcScheduleStore {
    private const val PREF = "byd_lite_ac_schedule"

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREF, Context.MODE_PRIVATE)

    fun load(context: Context): AcSchedule {
        val sp = prefs(context)
        val weekdays = (sp.getString("weekdays", "1,2,3,4,5,6,7") ?: "1,2,3,4,5,6,7")
            .split(",")
            .mapNotNull { it.trim().toIntOrNull() }
            .toSet()
            .ifEmpty { setOf(1, 2, 3, 4, 5, 6, 7) }
        val repeat = try {
            AcRepeat.valueOf(sp.getString("repeat", "DAILY") ?: "DAILY")
        } catch (_: Throwable) {
            AcRepeat.DAILY
        }
        return AcSchedule(
            enabled = sp.getBoolean("enabled", false),
            repeat = repeat,
            weekdays = weekdays,
            hour = sp.getInt("hour", 8),
            minute = sp.getInt("minute", 0),
            durationMin = sp.getInt("durationMin", 10),
            tempC = sp.getInt("tempC", 24),
            cycleMode = sp.getInt("cycleMode", 2),
        )
    }

    fun save(context: Context, s: AcSchedule) {
        prefs(context).edit()
            .putBoolean("enabled", s.enabled)
            .putString("repeat", s.repeat.name)
            .putString("weekdays", s.weekdays.sorted().joinToString(","))
            .putInt("hour", s.hour)
            .putInt("minute", s.minute)
            .putInt("durationMin", s.durationMin)
            .putInt("tempC", s.tempC)
            .putInt("cycleMode", s.cycleMode)
            .apply()
    }

    fun setCycleMode(context: Context, mode: Int) {
        save(context, load(context).copy(cycleMode = mode))
    }

    fun durationToSpan(min: Int): Int = when (min) {
        10 -> 1
        15 -> 2
        20 -> 3
        25 -> 4
        30 -> 5
        else -> 1
    }
}
