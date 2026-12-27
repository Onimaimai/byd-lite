package com.byd.lite.trip

import android.app.AlertDialog
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import android.content.Context
import android.text.InputType
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.time.Instant
import java.time.OffsetDateTime

/** Password is transient; the session is encrypted with Android Keystore. */
internal object TripCloud {
    private const val BASE = "https://byd.qiyork.icu"
    private var generation = 0
    private var busy = false
    private var cookie: String? = null
    internal class AuthExpired : Exception()
    private var restored = false
    internal var sessionMessage by androidx.compose.runtime.mutableStateOf<String?>(null)
        private set

    fun restore(context: Context) {
        if (restored) return
        restored = true
        val vault = SessionVault(context.applicationContext)
        if (!vault.exists()) return
        try {
            val session = vault.load()
            cookie = session
            RecentTripSource.install(CloudProvider(session))
        } catch (_: Exception) {
            vault.clear()
            sessionMessage = "本地会话不可用，请重新登录行程云端"
        }
    }
    fun expired(context: Context, provider: RecentTripProvider) {
        if (RecentTripSource.provider !== provider) return
        logout(context)
        sessionMessage = "行程云端会话已过期，请重新登录"
    }

    fun logout(context: Context) {
        generation++
        busy = false
        cookie = null
        SessionVault(context.applicationContext).clear()
        sessionMessage = null
        RecentTripSource.install(null)
    }

    /** 后台（小组件定时刷新 / 手动刷新）时顺带拉一次行程：更新动态续航并让行程卡片下次打开即最新。 */
    @JvmStatic
    fun refreshInBackground(context: Context) {
        val app = context.applicationContext
        val vault = SessionVault(app)
        if (!vault.exists()) return
        val session = try { vault.load() } catch (_: Exception) { return }
        kotlinx.coroutines.CoroutineScope(Dispatchers.IO).launch {
            try {
                CloudProvider(session).loadLatest(app)
                // 若界面正开着，通知行程卡片重载
                if (RecentTripSource.provider != null) RecentTripSource.refresh()
            } catch (_: Exception) { /* 后台刷新失败不影响小组件 */ }
        }
    }
    /** 行程云端账号固定为 admin。 */
    const val CLOUD_USER = "admin"

    /** 登录行程云端（账号固定 admin），供应用登录页在登录比亚迪账号后串联调用。 */
    fun loginAdmin(context: Context, scope: CoroutineScope, password: String, onDone: (Boolean) -> Unit = {}) {
        if (busy || password.isEmpty()) { onDone(false); return }
        val ticket = ++generation
        busy = true
        scope.launch {
            try {
                val session = withContext(Dispatchers.IO) { login(CLOUD_USER, password) }
                if (ticket != generation) return@launch
                try {
                    SessionVault(context.applicationContext).save(session)
                    sessionMessage = null
                } catch (_: Exception) {
                    SessionVault(context.applicationContext).clear()
                    sessionMessage = "会话无法安全保存，本次登录仅在当前进程有效"
                }
                cookie = session
                RecentTripSource.install(CloudProvider(session))
                onDone(true)
            } catch (_: Exception) {
                if (ticket == generation) onDone(false)
            } finally {
                if (ticket == generation) busy = false
            }
        }
    }

    fun loginDialog(context: Context, scope: CoroutineScope) {
        val box = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            val pad = (20 * resources.displayMetrics.density).toInt()
            setPadding(pad, 0, pad, 0)
        }
        val password = EditText(context).apply {
            hint = "行程数据密码"
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            importantForAutofill = android.view.View.IMPORTANT_FOR_AUTOFILL_NO
        }
        box.addView(password)
        val dialog = AlertDialog.Builder(context).setTitle("登录行程云端")
            .setMessage("账号固定为 admin，只需输入行程数据密码；登录会话加密保存在本机，会话失效后需重新登录。")
            .setView(box).setNegativeButton("取消") { _, _ -> password.text.clear() }
            .setPositiveButton("登录", null).create()
        dialog.setOnCancelListener { password.text.clear() }
        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                if (busy) return@setOnClickListener
                val p = password.text.toString()
                if (p.isEmpty()) {
                    Toast.makeText(context, "请输入行程数据密码", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                password.text.clear()
                dialog.dismiss()
                Toast.makeText(context, "正在登录行程云端", Toast.LENGTH_SHORT).show()
                loginAdmin(context, scope, p) { ok ->
                    Toast.makeText(context, if (ok) "行程云端登录成功" else "登录失败，请检查密码或网络", Toast.LENGTH_SHORT).show()
                }
            }
        }
        dialog.show()
    }

    private fun connection(path: String): HttpURLConnection = (URL(BASE + path).openConnection() as HttpURLConnection).apply {
        instanceFollowRedirects = false
        connectTimeout = 12000; readTimeout = 15000
        setRequestProperty("Accept", "application/json")
        useCaches = false
    }
    private fun body(c: HttpURLConnection): String {
        // Bound server responses; no response body or credentials are logged.
        val bytes = c.inputStream.use { input ->
            val out = java.io.ByteArrayOutputStream()
            val buf = ByteArray(4096)
            while (true) {
                val n = input.read(buf)
                if (n < 0) break
                if (out.size() + n > 1024 * 1024) throw IllegalStateException("response too large")
                out.write(buf, 0, n)
            }
            out.toByteArray()
        }
        return String(bytes, Charsets.UTF_8)
    }
    private fun login(username: String, password: String): String {
        val c = connection("/api/auth/login")
        try {
            c.requestMethod = "POST"; c.doOutput = true
            c.setRequestProperty("Content-Type", "application/json; charset=utf-8")
            val bytes = JSONObject().put("username", username).put("password", password).toString().toByteArray(Charsets.UTF_8)
            c.setFixedLengthStreamingMode(bytes.size)
            c.outputStream.use { it.write(bytes) }
            if (c.responseCode !in 200..299) throw IllegalStateException("login failed")
            val cookies = c.headerFields.entries.filter { it.key?.equals("Set-Cookie", true) == true }.flatMap { it.value ?: emptyList() }
            val token = cookies.map { it.substringBefore(';').trim() }.firstOrNull { it.startsWith("byd_token=") }
                ?: throw IllegalStateException("missing session")
            if (token.length > 4096 || token.any { it == '\r' || it == '\n' } || token == "byd_token=") throw IllegalStateException("invalid session")
            return token
        } finally { c.disconnect() }
    }
    private class CloudProvider(private val session: String) : RecentTripProvider {
        override suspend fun loadLatest(context: Context): RecentTrip? =
            loadTrips(context, 3).firstOrNull()

        override suspend fun loadTrips(context: Context, limit: Int): List<RecentTrip> {
            val c = connection("/api/trips?limit=${limit.coerceIn(1, 20)}&offset=0")
            try {
                c.requestMethod = "GET"
                c.setRequestProperty("Cookie", session)
                if (c.responseCode == 401 || c.responseCode == 403) throw AuthExpired()
                if (c.responseCode !in 200..299) throw IllegalStateException("trip query failed")
                val trips = JSONObject(body(c)).getJSONArray("trips")
                if (trips.length() == 0) return emptyList()
                val raw = (0 until trips.length()).mapNotNull { trips.optJSONObject(it) }
                // 计算每段行程的区间估算（VIN 合法、已结束、里程有效、样本足够），
                // 估算不可得的行程不展示、也不参与动态续航。
                data class Measured(val obj: JSONObject, val vin: String, val start: Long, val end: Long, val km: Double, val est: com.byd.lite.trip.RangeEstimator.Result, val tripId: String = obj.opt("id")?.toString() ?: "")
                val measured = raw.mapNotNull { o ->
                    val v = o.optString("vin", "").trim()
                    val a = parseTime(o.opt("start_at")); val b = parseTime(o.opt("end_at"))
                    val distance = o.optDouble("distance_m", Double.NaN) / 1000.0
                    if (!v.matches(Regex("[A-HJ-NPR-Z0-9]{17}")) || a == null || b == null || b <= a ||
                        b > System.currentTimeMillis() || !distance.isFinite() || distance < 1) return@mapNotNull null
                    val est = try {
                        BatteryHistory(context).use { it.estimate(v, a, b, distance) }
                    } catch (_: Exception) { null } ?: return@mapNotNull null
                    Measured(o, v, a, b, distance, est)
                }
                // 展示全部行程（估算不可得的也显示，卡片上估算显示为空）；
                // 动态续航（dropTripsAfter / tripWindow）继续只用 measured 有效样本，过滤逻辑不变。
                val items = raw
                // 行程对齐：本地残留的 _trip_* 若比云端现存最新行程更新（对应行程已被删除），
                // 先清掉残留，避免动态续航继续使用被删除的行程数据。
                measured.groupBy { it.vin }.forEach { (vin, group) ->
                    val maxEnd = group.maxOf { it.end }
                    com.byd.lite.range.RangeDisplay.dropTripsAfter(vin, maxEnd)
                }
                // 电量下降窗口选择：按相邻行程电量上升（startSoc > endSoc + 1）切分窗口，
                // 累积最近 14 天内所有含可用数据（km>=8 且 socDrop>=5）的窗口——
                // 单窗口易被停放损耗污染（跨天窗口的 SOC 降幅大部分来自静置而非行驶，
                // 曾把 42kWh 的车算成 12.6kWh）；多窗口大样本稀释停放损耗，提升容量准确性。
                measured.groupBy { it.vin }.forEach { (vin, group) ->
                    val sorted = group.sortedBy { it.end }
                    val windows = mutableListOf<MutableList<Measured>>()
                    var cur = mutableListOf<Measured>()
                    for (m in sorted) {
                        if (cur.isNotEmpty() && m.est.startSoc > cur.last().est.endSoc + 1) {
                            windows.add(cur); cur = mutableListOf()
                        }
                        cur.add(m)
                    }
                    if (cur.isNotEmpty()) windows.add(cur)
                    // 容量学习样本：按段累积（EMAPool），只收"信息完整"的行程——
                    // 每段行程的 km 与其内部 SOC 掉电（startSoc→endSoc）都是完整的，
                    // 行程间停放损耗天然不计入。池子 90 天滚动 EMA：样本越攒越多、
                    // 单段异常被稀释、容量随驾驶习惯/季节缓慢演进，不再随窗口进出抖动。
                    val poolTrips = windows.asSequence().flatten()
                        .filter { it.km >= 8 && (it.est.startSoc - it.est.endSoc) >= 5 }
                        .toList()
                    if (poolTrips.isNotEmpty()) {
                        com.byd.lite.range.RangeDisplay.tripPool(
                            context, vin,
                            poolTrips.map { arrayOf<String>(it.tripId, it.km.toString(), (it.est.startSoc - it.est.endSoc).toString()) },
                        )
                    }
                    // 兼容保留：tripWindow 继续喂"最新窗口"（供估算链路的 _trip_* 时间戳），
                    // 但不再驱动 cal 样本（cal 由 pool 长期累积）。
                    val usableWindows = windows.filter { w ->
                        w.any { it.km >= 8 && it.est.socDropPercentPoints >= 5 }
                    }
                    if (usableWindows.isEmpty()) return@forEach
                    val chosen = usableWindows.last()
                    val trips = chosen
                    val totalKm = trips.sumOf { it.km }
                    val totalDrop = trips.sumOf { (it.est.startSoc - it.est.endSoc).coerceAtLeast(0) }
                    com.byd.lite.range.RangeDisplay.tripWindow(
                        context, vin,
                        trips.first().start, trips.last().end,
                        totalKm, totalDrop,
                    )
                }
                return items
                    .map { parseTrip(context, it) }
                    .sortedByDescending { it.startedAtMs ?: Long.MIN_VALUE }
            } finally { c.disconnect() }
        }

        private fun parseTrip(context: Context, obj: JSONObject): RecentTrip {
            val start = parseTime(obj.opt("start_at")); val end = parseTime(obj.opt("end_at"))
            val meters = if (obj.isNull("distance_m")) null else obj.optDouble("distance_m", Double.NaN).takeIf { it.isFinite() && it >= 0 }
            val mins = if (start != null && end != null && end >= start && (end - start) / 60000 <= Int.MAX_VALUE) ((end - start) / 60000).toInt() else null
            val vin = obj.optString("vin", "").trim().takeIf { it.matches(Regex("[A-HJ-NPR-Z0-9]{17}")) }
            val km = meters?.div(1000)
            val speed = if (obj.isNull("max_speed")) null else obj.optDouble("max_speed", Double.NaN).takeIf { it.isFinite() && it >= 0 }
            val estimate = if (vin != null && start != null && end != null && end > start && end <= System.currentTimeMillis() && km != null) {
                try { BatteryHistory(context).use { it.estimate(vin, start, end, km) } } catch (_: Exception) { null }
            } else null
            val avg = vin?.let { com.byd.lite.range.RangeDisplay.avgFor(it) }?.takeIf { it > 0 }
            val remaining = vin?.let { com.byd.lite.range.RangeDisplay.remainingFor(it) }?.takeIf { it > 0 }
            val currentSoc = vin?.let { com.byd.lite.range.RangeDisplay.socFor(it) }?.takeIf { it >= 0 }
            val points = if (obj.isNull("point_count")) null else obj.optInt("point_count", -1).takeIf { it >= 0 }
            return RecentTrip(startedAtMs = start, endedAtMs = end, distanceKm = km, durationMinutes = mins,
                estimate = estimate, avgKwhPer100Km = avg, estimatedRemainingKm = remaining, currentSoc = currentSoc,
                vehicleVin = vin, vehicle = vin?.let { vehicleName(session, it) ?: ("…" + it.takeLast(6)) },
                ongoing = obj.has("end_at") && obj.isNull("end_at"),
                endReason = obj.optString("end_reason", "").takeIf { it.isNotBlank() }, maxSpeed = speed, pointCount = points,
                tripId = obj.opt("id")?.toString()?.takeIf { it.matches(Regex("[0-9]{1,19}")) })
        }

            override suspend fun loadRoute(context: Context, tripId: String): List<RoutePoint> {
            require(tripId.matches(Regex("[0-9]{1,19}")))
            val c = connection("/api/trips/$tripId")
            try {
                c.requestMethod = "GET"
                c.setRequestProperty("Cookie", session)
                if (c.responseCode == 401 || c.responseCode == 403) throw AuthExpired()
                if (c.responseCode !in 200..299) throw IllegalStateException("route query failed")
                val points = JSONObject(body(c)).getJSONArray("points")
                // Bound retained points while preserving the first and last valid samples.
                fun point(i: Int): RoutePoint? {
                    val p = points.optJSONObject(i) ?: return null
                    val lat = p.optDouble("lat", Double.NaN); val lng = p.optDouble("lng", Double.NaN)
                    return if (lat.isFinite() && lng.isFinite() && lat in -90.0..90.0 && lng in -180.0..180.0 && !(lat == 0.0 && lng == 0.0)) RoutePoint(lat, lng) else null
                }
                val count = (0 until points.length()).count { point(it) != null }
                val keep = minOf(count, 1000)
                if (keep == 0) return emptyList()
                val result = ArrayList<RoutePoint>(keep)
                var seen = 0
                for (i in 0 until points.length()) {
                    val p = point(i) ?: continue
                    val target = if (keep == 1) 0 else (result.size.toLong() * (count - 1) / (keep - 1)).toInt()
                    if (result.size < keep && seen == target) result.add(p)
                    seen++
                }
                return result
            } finally { c.disconnect() }
        }
    }
    private fun vehicleName(session: String, vin: String): String? {
        val c = connection("/api/vehicles")
        return try {
            c.requestMethod = "GET"
            c.setRequestProperty("Cookie", session)
            if (c.responseCode !in 200..299) return null
            val vehicles = org.json.JSONArray(body(c))
            for (i in 0 until vehicles.length()) {
                val v = vehicles.optJSONObject(i) ?: continue
                if (v.optString("vin", "") != vin) continue
                for (key in arrayOf("plate", "model", "label")) {
                    val value = v.optString(key, "").trim()
                    if (value.isNotEmpty() && value != "null") return value
                }
            }
            null
        } catch (_: Exception) { null } finally { c.disconnect() }
    }
    private fun parseTime(value: Any?): Long? {
        if (value == null || value == JSONObject.NULL) return null
        val raw = value.toString().trim()
        raw.toDoubleOrNull()?.takeIf { it.isFinite() && it > 0 && it < 1e14 }?.let {
            return (if (it < 1e11) it * 1000 else it).toLong()
        }
        return try { Instant.parse(raw).toEpochMilli() } catch (_: Exception) {
            try { OffsetDateTime.parse(raw).toInstant().toEpochMilli() } catch (_: Exception) {
                // No timezone means ambiguous; do not guess a timezone.
                null
            }
        }
    }
}
