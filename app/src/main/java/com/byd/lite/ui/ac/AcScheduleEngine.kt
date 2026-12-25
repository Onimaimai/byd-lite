package com.byd.lite.ui.ac

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import android.util.Log
import com.byd.lite.data.CarController
import com.byd.lite.data.ControlCommand
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/** 一条预约：支持 开空调 / 解锁 / 上锁。 */
data class AcItem(
    var id: Int = 0,
    var enabled: Boolean = true,
    var repeat: String = "DAILY",
    var weekdays: List<Int> = listOf(1, 2, 3, 4, 5, 6, 7),
    var hour: Int = 8,
    var minute: Int = 0,
    var action: String = "AC_ON",
    var durationMin: Int = 10,
    var tempC: Int = 24,
    var cycleMode: Int = 2,
    /** 多时间点：每天的第几分钟（0..1439）。为空时回退到 hour/minute。 */
    var times: List<Int> = emptyList()
)

data class RemoteAcDefaults(
    var tempC: Int = 24,
    var durationMin: Int = 10,
    var cycleMode: Int = 2,
    /** 远程开空调指令的自定义参数覆盖（键值 → 覆盖 acOnParams 默认换算） */
    var custom: Map<String, String> = emptyMap()
)

/**
 * 空调预约 / 远程开空调参数。
 *
 * 官方 App 实现（com.byd.aeri.caranywhere）：
 *  - timeSpan 为 1..5，对应 10/15/20/25/30 分钟（m7.a.getDuration，保存键 autoDuration）；
 *  - OPENAIR / BOOKINGAIR 的 controlParamsMap 携带 timeSpan（见 AutoAirOpenControl、BookingCommandBuilder）；
 *  - 实际超时由车机执行，timeSpan=1 即 10 分钟。
 *
 * 本应用旧实现的问题：
 *  - 远程开空调 controlParamsFor(AC_ON) 把 timeSpan 写死成 1（永远 10 分钟）；
 *  - 预约只有单条、时长只有在点“保存”时才落盘，容易丢失设置。
 * 这里统一：预约每条带自己的时长/温度/循环与动作；远程开空调用可设置的默认值；都经 span() 映射。
 */
object AcScheduleEngine {
    private const val TAG = "BYDLite"
    const val PREF_SCHED = "byd_lite_ac_schedule"
    const val PREF_DIAG = "byd_lite_ac_diag"
    const val PREF_DEFAULTS = "byd_lite_ac_defaults"
    const val ACTION = "com.byd.lite.action.AC_SCHEDULE"
    const val EXTRA_ID = "schedule_id"
    const val EXTRA_SLOT = "schedule_slot"
    private const val LEGACY_REQ = 0x3e9
    private const val REQ_BASE = 2000

    const val ACTION_AC_ON = "AC_ON"
    const val ACTION_AC_OFF = "AC_OFF"
    const val ACTION_LOCK = "LOCK"
    const val ACTION_UNLOCK = "UNLOCK"
    const val ACTION_FIND_CAR = "FIND_CAR"
    const val ACTION_SHUTDOWN = "SHUTDOWN"

    @JvmStatic
    fun span(min: Int): Int = when {
        min <= 10 -> 1
        min <= 15 -> 2
        min <= 20 -> 3
        min <= 25 -> 4
        else -> 5
    }

    private fun fmt(ms: Long): String =
        SimpleDateFormat("MM-dd HH:mm:ss", Locale.getDefault()).format(Date(ms))

    private fun putDiag(context: Context, key: String, value: String?) {
        try {
            context.getSharedPreferences(PREF_DIAG, Context.MODE_PRIVATE)
                .edit().putString(key, value).apply()
        } catch (_: Throwable) {
        }
    }

    // ---------------- 存储 ----------------

    private fun itemFromJson(o: JSONObject): AcItem {
        val it = AcItem()
        it.id = o.optInt("id", 1)
        it.enabled = o.optBoolean("enabled", false)
        it.repeat = o.optString("repeat", "DAILY")
        val wd = try {
            val a = o.optJSONArray("weekdays")
            val list = ArrayList<Int>()
            if (a != null) for (i in 0 until a.length()) list.add(a.optInt(i))
            list
        } catch (_: Throwable) {
            emptyList()
        }
        it.weekdays = if (wd.isEmpty()) listOf(1, 2, 3, 4, 5, 6, 7) else wd
        it.hour = o.optInt("hour", 8).coerceIn(0, 23)
        it.minute = o.optInt("minute", 0).coerceIn(0, 59)
        it.action = o.optString("action", ACTION_AC_ON)
        it.durationMin = o.optInt("durationMin", 10)
        it.tempC = o.optInt("tempC", 24).coerceIn(16, 32)
        it.cycleMode = o.optInt("cycleMode", 2)
        val ta = try { o.optJSONArray("times") } catch (_: Throwable) { null }
        if (ta != null) {
            val tl = ArrayList<Int>()
            for (k in 0 until ta.length()) {
                val v = ta.optInt(k, -1)
                if (v in 0..1439) tl.add(v)
            }
            it.times = tl.distinct().sorted()
        }
        return it
    }

    private fun itemToJson(i: AcItem): JSONObject {
        val o = JSONObject()
        o.put("id", i.id)
        o.put("enabled", i.enabled)
        o.put("repeat", i.repeat)
        val a = JSONArray()
        i.weekdays.sorted().forEach { a.put(it) }
        o.put("weekdays", a)
        o.put("hour", i.hour)
        o.put("minute", i.minute)
        o.put("action", i.action)
        o.put("durationMin", i.durationMin)
        o.put("tempC", i.tempC)
        o.put("cycleMode", i.cycleMode)
        val ta = JSONArray()
        timePointsOf(i).forEach { ta.put(it) }
        o.put("times", ta)
        return o
    }

    @JvmStatic
    @Synchronized
    fun loadAll(context: Context): List<AcItem> {
        val sp = context.getSharedPreferences(PREF_SCHED, Context.MODE_PRIVATE)
        val raw = sp.getString("items", null)
        if (raw != null) {
            return try {
                val arr = JSONArray(raw)
                val out = ArrayList<AcItem>()
                for (k in 0 until arr.length()) {
                    val o = arr.optJSONObject(k) ?: continue
                    out.add(itemFromJson(o))
                }
                out
            } catch (_: Throwable) {
                ArrayList()
            }
        }
        // 旧版单条预约迁移
        val out = ArrayList<AcItem>()
        if (sp.contains("hour") || sp.contains("enabled") || sp.contains("durationMin")) {
            val item = AcItem()
            item.id = 1
            item.enabled = sp.getBoolean("enabled", false)
            item.repeat = sp.getString("repeat", "DAILY") ?: "DAILY"
            val wdStr = sp.getString("weekdays", "1,2,3,4,5,6,7") ?: "1,2,3,4,5,6,7"
            val wd = wdStr.split(",").mapNotNull { it.trim().toIntOrNull() }
            item.weekdays = if (wd.isEmpty()) listOf(1, 2, 3, 4, 5, 6, 7) else wd
            item.hour = sp.getInt("hour", 8).coerceIn(0, 23)
            item.minute = sp.getInt("minute", 0).coerceIn(0, 59)
            item.action = ACTION_AC_ON
            item.durationMin = sp.getInt("durationMin", 10)
            item.tempC = sp.getInt("tempC", 24).coerceIn(16, 32)
            item.cycleMode = sp.getInt("cycleMode", 2)
            out.add(item)
            saveAll(context, out)
        }
        return out
    }

    @JvmStatic
    @Synchronized
    fun saveAll(context: Context, items: List<AcItem>) {
        val arr = JSONArray()
        items.forEach { arr.put(itemToJson(it)) }
        context.getSharedPreferences(PREF_SCHED, Context.MODE_PRIVATE)
            .edit().putString("items", arr.toString()).apply()
    }

    fun newId(items: List<AcItem>): Int = (items.maxOfOrNull { it.id } ?: 0) + 1

    // ---------------- 远程开空调默认设置 ----------------

    @JvmStatic
    fun remoteDefaults(context: Context): RemoteAcDefaults {
        val sp = context.getSharedPreferences(PREF_DEFAULTS, Context.MODE_PRIVATE)
        val d = RemoteAcDefaults()
        if (sp.contains("tempC") || sp.contains("durationMin") || sp.contains("cycleMode")) {
            d.tempC = sp.getInt("tempC", 24).coerceIn(16, 32)
            d.durationMin = sp.getInt("durationMin", 10)
            d.cycleMode = sp.getInt("cycleMode", 2)
        } else {
            // 首次：沿用旧预约里的温度/循环/时长
            val old = context.getSharedPreferences(PREF_SCHED, Context.MODE_PRIVATE)
            d.tempC = old.getInt("tempC", 24).coerceIn(16, 32)
            d.durationMin = old.getInt("durationMin", 10)
            d.cycleMode = old.getInt("cycleMode", 2)
            saveRemoteDefaults(context, d)
        }
        d.custom = readCustomParams(context)
        return d
    }

    private fun readCustomParams(context: Context): Map<String, String> {
        return try {
            val raw = context.getSharedPreferences(PREF_DEFAULTS, Context.MODE_PRIVATE)
                .getString("custom_json", null) ?: return emptyMap()
            val o = JSONObject(raw)
            val out = LinkedHashMap<String, String>()
            o.keys().forEach { k -> o.optString(k, "")?.let { v -> if (v.isNotBlank()) out[k] = v } }
            out
        } catch (_: Throwable) { emptyMap() }
    }

    @JvmStatic
    fun saveRemoteDefaults(context: Context, d: RemoteAcDefaults) {
        context.getSharedPreferences(PREF_DEFAULTS, Context.MODE_PRIVATE)
            .edit()
            .putInt("tempC", d.tempC.coerceIn(16, 32))
            .putInt("durationMin", d.durationMin)
            .putInt("cycleMode", d.cycleMode)
            .putString("custom_json", JSONObject(d.custom.mapValues { it.value }).toString())
            .apply()
    }

    /**
     * OPENAIR 参数。按官方 App（com.byd.aeri.caranywhere, AutoAirOpenControl）自动空调(type=5) 的写法：
     *   tempType / tempStepType / mainT(温度字符串) / timeSpan / cycleMode / remoteMode=4
     * 同时保留旧版 mainSettingTemp / copilotSettingTemp / ventilateStatus 字段兼容云端旧解析。
     * timeSpan: 1..5 对应 10/15/20/25/30 分钟（m7.a.getDuration / autoDuration）。
     */
    @JvmStatic
    fun acOnParams(tempC: Int, cycleMode: Int, durationMin: Int, overrides: Map<String, String> = emptyMap()): JSONObject {
        // v1.x（重构前）指令逻辑的精确恢复：6 参数（温度档位/循环/远程模式/副驾档位/时长/通风状态）。
        // 注：controlParamsMap 字段省略会被云端拒绝（code 45），必须携带。
        // overrides：用户在「远程开空调默认参数 → 自定义参数」设置的键值，覆盖默认换算。
        val t = tempC.coerceIn(16, 32)
        val params = JSONObject()
        params.put("mainSettingTemp", (t - 16).coerceIn(1, 17))
        params.put("cycleMode", cycleMode)
        params.put("remoteMode", 4)
        params.put("copilotSettingTemp", 0)
        params.put("timeSpan", span(durationMin))
        params.put("ventilateStatus", 2)
        overrides.forEach { (k, v) ->
            val i = v.trim().toIntOrNull()
            if (i != null) params.put(k, i) else params.put(k, v.trim())
        }
        return params
    }

    /** 远程开启空调（OPENAIR）的参数；timeSpan 不再写死为 1。 */
    @JvmStatic
    fun remoteAcParams(context: Context): JSONObject {
        val d = remoteDefaults(context)
        return acOnParams(d.tempC, d.cycleMode, d.durationMin)
    }

    // ---------------- 调度 ----------------

    private fun isoWeekday(cal: Calendar): Int {
        val dow = cal.get(Calendar.DAY_OF_WEEK)
        return if (dow == Calendar.SUNDAY) 7 else dow - 1
    }

    private fun effectiveWeekdays(item: AcItem): Set<Int> = when (item.repeat) {
        "ONCE", "DAILY" -> setOf(1, 2, 3, 4, 5, 6, 7)
        "WEEKDAYS" -> setOf(1, 2, 3, 4, 5)
        "WEEKENDS" -> setOf(6, 7)
        "CUSTOM" -> if (item.weekdays.isEmpty()) setOf(1, 2, 3, 4, 5, 6, 7) else item.weekdays.toSet()
        else -> setOf(1, 2, 3, 4, 5, 6, 7)
    }

    /** 该预约的全部时间点（分钟数，0..1439，升序）。times 为空时回退到 hour/minute。 */
    @JvmStatic
    fun timePointsOf(item: AcItem): List<Int> {
        val t = item.times.filter { it in 0..1439 }.distinct().sorted()
        if (t.isNotEmpty()) return t
        val m = item.hour.coerceIn(0, 23) * 60 + item.minute.coerceIn(0, 59)
        return listOf(m)
    }

    private fun nextTriggerAt(item: AcItem, minuteOfDay: Int, from: Long): Long {
        val eff = effectiveWeekdays(item)
        val cal = Calendar.getInstance()
        cal.timeInMillis = from
        cal.set(Calendar.HOUR_OF_DAY, minuteOfDay / 60)
        cal.set(Calendar.MINUTE, minuteOfDay % 60)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        if (cal.timeInMillis <= from) cal.add(Calendar.DAY_OF_YEAR, 1)
        var guard = 0
        while (guard < 8) {
            if (eff.contains(isoWeekday(cal))) return cal.timeInMillis
            cal.add(Calendar.DAY_OF_YEAR, 1)
            guard++
        }
        return cal.timeInMillis
    }

    fun nextTrigger(item: AcItem, from: Long): Long {
        var best = Long.MAX_VALUE
        for (pt in timePointsOf(item)) {
            val at = nextTriggerAt(item, pt, from)
            if (at < best) best = at
        }
        return if (best == Long.MAX_VALUE) from else best
    }

    /** 该预约所有时间点的下一次触发时间（升序），用于界面展示。 */
    @JvmStatic
    fun upcoming(item: AcItem, from: Long): List<Long> =
        timePointsOf(item).map { nextTriggerAt(item, it, from) }.sorted()

    private fun pending(context: Context, id: Int, slot: Int): PendingIntent? {
        val intent = Intent(context, AcScheduleReceiver::class.java).apply {
            action = ACTION
            putExtra(EXTRA_ID, id)
            putExtra(EXTRA_SLOT, slot)
        }
        val flags = PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        return try {
            PendingIntent.getBroadcast(context, REQ_BASE + id * 16 + slot, intent, flags)
        } catch (_: Throwable) {
            null
        }
    }

    private fun parseIds(raw: String?): List<Int> =
        raw?.split(",")?.mapNotNull { it.trim().toIntOrNull() } ?: emptyList()

    /** armed_ids 里存 "id:slot"，旧格式单个 id 视为 slot=0。 */
    private fun parseArmed(raw: String?): List<Pair<Int, Int>> =
        raw?.split(",")?.mapNotNull { tok ->
            val t = tok.trim()
            if (t.isEmpty()) return@mapNotNull null
            val p = t.split(":")
            val id = p[0].toIntOrNull() ?: return@mapNotNull null
            val slot = p.getOrNull(1)?.toIntOrNull() ?: 0
            id to slot
        } ?: emptyList()

    /** 重排全部预约（全部取消后按各条 enabled 重新登记）。 */
    @JvmStatic
    @Synchronized
    fun apply(context: Context) {
        try {
            val sp = context.getSharedPreferences(PREF_SCHED, Context.MODE_PRIVATE)
            val am = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
            // 取消旧版单条预约的闹钟
            try {
                val legacy = Intent(context, AcScheduleReceiver::class.java).setAction(ACTION)
                val pi = PendingIntent.getBroadcast(
                    context, LEGACY_REQ, legacy,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                am.cancel(pi)
            } catch (_: Throwable) {
            }
            // 取消上次登记过的所有条目（含多时间点）
            parseArmed(sp.getString("armed_ids", "")).forEach { (id, slot) ->
                try {
                    pending(context, id, slot)?.let { am.cancel(it) }
                } catch (_: Throwable) {
                }
            }
            val items = loadAll(context)
            val now = System.currentTimeMillis()
            val armed = ArrayList<String>()
            for (item in items) {
                if (!item.enabled) continue
                val points = timePointsOf(item)
                for ((slot, pt) in points.withIndex()) {
                    if (slot >= 16) break
                    val pi = pending(context, item.id, slot) ?: continue
                    val at = nextTriggerAt(item, pt, now)
                    try {
                        if (am.canScheduleExactAlarms()) {
                            am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi)
                        } else {
                            am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi)
                        }
                        armed.add(item.id.toString() + ":" + slot)
                    } catch (_: Throwable) {
                        try {
                            am.set(AlarmManager.RTC_WAKEUP, at, pi)
                            armed.add(item.id.toString() + ":" + slot)
                        } catch (_: Throwable) {
                        }
                    }
                }
            }
            sp.edit().putString("armed_ids", armed.joinToString(",")).apply()
        } catch (t: Throwable) {
            Log.w(TAG, "ac schedule apply failed", t)
        }
    }

    // ---------------- 触发执行 ----------------

    @JvmStatic
    fun onReceive(receiver: BroadcastReceiver?, context0: Context?, intent: Intent?) {
        val context = context0?.applicationContext ?: return
        val dryRun = try {
            intent?.getBooleanExtra("dry_run", false) ?: false
        } catch (_: Throwable) {
            false
        }
        val wantId = try {
            intent?.getIntExtra(EXTRA_ID, -1) ?: -1
        } catch (_: Throwable) {
            -1
        }
        val pending = try {
            receiver?.goAsync()
        } catch (_: Throwable) {
            null
        }
        val now = System.currentTimeMillis()
        Log.w(TAG, "ac schedule fired " + fmt(now) + " id=" + wantId)
        try {
            val p = context.getSharedPreferences(PREF_DIAG, Context.MODE_PRIVATE)
            p.edit()
                .putInt("run_count", p.getInt("run_count", 0) + 1)
                .putLong("last_trigger_ms", now)
                .putString("last_trigger_at", fmt(now))
                .remove("last_error")
                .remove("last_result")
                .remove("last_result_at")
                .remove("last_params")
                .remove("last_finish_at")
                .apply()
        } catch (_: Throwable) {
        }
        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            runItem(context, pending, dryRun, wantId)
        }
    }

    private suspend fun runItem(
        context: Context,
        pending: BroadcastReceiver.PendingResult?,
        dryRun: Boolean,
        wantId: Int
    ) {
        var wl: PowerManager.WakeLock? = null
        var completed = false
        try {
            try {
                val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
                wl = pm?.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "bydlite:ac_schedule")
                wl?.acquire(3 * 60_000L)
            } catch (_: Throwable) {
            }

            val items = loadAll(context)
            // 闹钟 id 与当前预约严格匹配；残留闹钟（已删除/改动的预约）绝不回退执行其它预约
            val item = items.firstOrNull { it.id == wantId }
            if (item == null) {
                putDiag(context, "last_result", "skipped: schedule not found")
                putDiag(context, "last_plan", "id=$wantId not found (stale alarm)")
                completed = true
                return
            }
            val plan = "id=${item.id} enabled=${item.enabled} action=${item.action} time=${item.hour}:${item.minute} " +
                "repeat=${item.repeat} dur=${item.durationMin} temp=${item.tempC}C cycle=${item.cycleMode}"
            putDiag(context, "last_plan", plan)
            putDiag(context, "last_item_id", item.id.toString())
            putDiag(context, "last_action", item.action)
            Log.w(TAG, "ac schedule plan " + plan)
            if (!item.enabled) {
                putDiag(context, "last_result", "skipped: enabled=false")
                completed = true
                return
            }

            CarController.ensureInit(context)
            putDiag(context, "last_busy_before", try {
                CarController.busy.value.toString()
            } catch (_: Throwable) {
                "?"
            })
            putDiag(context, "last_pre_status", try {
                CarController.status.value
            } catch (_: Throwable) {
                ""
            })

            val params: JSONObject?
            val cmd: ControlCommand
            when (item.action) {
                ACTION_LOCK -> {
                    cmd = ControlCommand.LOCK
                    params = null
                }
                ACTION_UNLOCK -> {
                    cmd = ControlCommand.UNLOCK
                    params = null
                }
                ACTION_AC_OFF -> {
                    cmd = ControlCommand.AC_OFF
                    params = null
                }
                ACTION_FIND_CAR -> {
                    cmd = ControlCommand.FIND_CAR
                    params = null
                }
                ACTION_SHUTDOWN -> {
                    cmd = ControlCommand.SHUTDOWN
                    params = null
                }
                else -> {
                    cmd = ControlCommand.AC_ON
                    params = acOnParams(item.tempC, item.cycleMode, item.durationMin)
                }
            }
            putDiag(context, "last_duration_min", item.durationMin.toString())
            putDiag(context, "last_time_span", span(item.durationMin).toString())
            putDiag(context, "last_params", params?.toString() ?: "{}")
            Log.w(TAG, "ac schedule send " + item.action + " " + (params?.toString() ?: "{}"))

            if (dryRun) {
                putDiag(context, "last_result_at", fmt(System.currentTimeMillis()))
                putDiag(context, "last_result", "dry_run: skipped send")
                completed = true
                return
            }
            val t0 = System.currentTimeMillis()
            val result = CarController.send(cmd, params)
            val cost = System.currentTimeMillis() - t0
            val rClass = result?.javaClass?.simpleName ?: "null"
            val rText = result?.toString() ?: "null"
            putDiag(context, "last_result_at", fmt(System.currentTimeMillis()))
            putDiag(context, "last_result", rClass + " " + rText)
            putDiag(context, "last_cost_ms", cost.toString())
            Log.w(TAG, "ac schedule result " + cost + "ms " + rClass + " " + rText)
            completed = true
        } catch (t: Throwable) {
            Log.w(TAG, "ac schedule exception", t)
            putDiag(context, "last_error", t.javaClass.name + ": " + t.message)
        } finally {
            try {
                if (completed) {
                    val items = loadAll(context)
                    val item = items.firstOrNull { it.id == wantId }
                    if (item != null && item.repeat == "ONCE" && item.enabled) {
                        val updated = items.map {
                            if (it.id == item.id) it.copy(enabled = false) else it
                        }
                        saveAll(context, updated)
                    }
                }
                apply(context)
            } catch (t: Throwable) {
                Log.w(TAG, "ac schedule rearm failed", t)
            }
            putDiag(context, "last_finish_at", fmt(System.currentTimeMillis()))
            try {
                pending?.finish()
            } catch (_: Throwable) {
            }
            try {
                wl?.release()
            } catch (_: Throwable) {
            }
        }
    }

    fun repeatLabel(item: AcItem): String = when (item.repeat) {
        "ONCE" -> "仅一次"
        "DAILY" -> "每天"
        "WEEKDAYS" -> "工作日"
        "WEEKENDS" -> "周末"
        "CUSTOM" -> {
            val names = arrayOf("一", "二", "三", "四", "五", "六", "日")
            "每周 " + item.weekdays.sorted().joinToString("") { names.getOrElse(it - 1) { "?" } }
        }
        else -> item.repeat
    }

    fun actionLabel(action: String): String = when (action) {
        ACTION_LOCK -> "车门上锁"
        ACTION_UNLOCK -> "车门解锁"
        ACTION_AC_OFF -> "关闭空调"
        ACTION_FIND_CAR -> "闪灯鸣笛"
        ACTION_SHUTDOWN -> "车辆熄火"
        else -> "开启空调"
    }
}
