package com.byd.lite.data.cloud

import android.content.Context
import android.util.Log
import com.byd.lite.data.BaseCarDataSource
import com.byd.lite.data.ControlCommand
import com.byd.lite.data.ControlResult
import com.byd.lite.data.DoorState
import com.byd.lite.data.VehicleState
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.json.JSONArray
import org.json.JSONObject

/**
 * 云端数据源：登录 → 拉车辆列表 → 周期拉车况 → 下发指令。
 *
 * - 所有网络/会话初始化受 [mutex] 保护；`lastError` / `rawStatus` / `rawVehicles` 对外暴露诊断原文。
 * - `ensureVehicle` 会把车辆列表里的车型/车牌/图片/别名/VIN/锁态写进状态流（online 等其余字段保持旧值）。
 */
class CloudCarDataSource(
    initial: VehicleState,
    private val context: Context,
    private val configProvider: () -> CloudConfig,
) : BaseCarDataSource(initial) {

    private var api: BydGeekApi? = null
    private var session: BydSession = CloudConfigStore.session
    private var idType: Int = CloudConfigStore.config.identifierType
    private var vehicleLoaded: Boolean = false
    private val mutex = Mutex()

    @Volatile
    var lastError: String? = null
        private set

    @Volatile
    var rawStatus: String = ""
        private set

    @Volatile
    var rawVehicles: String = ""
        private set

    private fun client(cfg: CloudConfig): BydGeekApi {
        api?.let { return it }
        val created = BydGeekApi(cfg)
        api = created
        return created
    }

    /**
     * 保证有可用会话：未配置抛 IllegalArgumentException；会话无效则登录并持久化。
     */
    suspend fun ensureSession(): BydSession = mutex.withLock {
        val cfg = configProvider()
        if (!cfg.isComplete()) {
            throw IllegalArgumentException("云端未配置：请到「设置 → 云端登录」填写账号/密码/VIN")
        }
        if (!session.isValid()) {
            val s = client(cfg).login(cfg.username, cfg.password)
            session = s
            CloudConfigStore.saveSession(context, s)
            vehicleLoaded = false
        }
        session
    }

    private fun firstNonBlank(o: JSONObject, vararg keys: String): String {
        for (k in keys) {
            val v = o.optString(k, "")
            if (v.isNotBlank()) return v
        }
        return ""
    }

    private fun pickVehicle(list: JSONArray, vin: String): JSONObject? {
        if (vin.isNotBlank()) {
            val n = list.length()
            for (i in 0 until n) {
                val o = list.optJSONObject(i)
                if (o != null && firstNonBlank(o, "vin").equals(vin, ignoreCase = true)) return o
            }
        }
        return list.optJSONObject(0)
    }

    /**
     * 保证车辆信息已加载（仅首次真正请求车辆列表），返回用于请求的 VIN。
     */
    suspend fun ensureVehicle(cfg: CloudConfig): String {
        val s = ensureSession()
        val c = client(cfg)
        if (!vehicleLoaded) {
            val list = c.vehicleList(s)
            rawVehicles = list.toString()
            val v = pickVehicle(list, cfg.vin)
            if (v != null) {
                idType = BydGeekApi.identifierTypeOf(v)
                var brand = firstNonBlank(v, "channel")
                if (brand.isBlank()) brand = cfg.targetBrand
                c.setVehicleContext(brand, brand, idType)

                val rawModel = firstNonBlank(v, "outModelType", "cCarType", "autoModel", "model", "modelName")
                val cleaned = rawModel.replace(Regex("[0-9]+$"), "").trim()
                var plate = firstNonBlank(v, "autoPlate", "plate", "licensePlate", "carPlate")
                var alias = firstNonBlank(v, "autoAlias")
                var img = firstNonBlank(v, "diFansVehicleImg", "vehicleImg", "imageUrl")
                var vin = firstNonBlank(v, "vin")
                if (vin.isBlank()) vin = cfg.vin
                val vs = v.optString("vehicleState").toIntOrNull()

                var modelName = rawModel
                if (cleaned.isNotBlank()) modelName = cleaned
                if (modelName.isNotBlank()) alias = modelName
                if (alias.isBlank()) alias = mutable.value.modelName
                if (plate.isBlank()) plate = mutable.value.plate
                if (img.isBlank()) img = mutable.value.imageUrl
                if (vin.isBlank()) vin = mutable.value.vin

                val locked = when (vs) {
                    0 -> false
                    1, 2 -> true
                    else -> mutable.value.locked
                }
                mutable.value = mutable.value.copy(
                    modelName = alias,
                    plate = plate,
                    imageUrl = img,
                    vin = vin,
                    locked = locked,
                )
            }
            vehicleLoaded = true
        }
        val currentVin = mutable.value.vin
        return if (currentVin.isBlank()) cfg.vin else currentVin
    }

    override suspend fun refresh() {
        val cfg = configProvider()
        if (!cfg.isComplete()) {
            lastError = "云端未配置"
            return
        }
        try {
            val vin = ensureVehicle(cfg)
            val c = client(cfg)
            val s = ensureSession()
            val json = c.getFullStatus(vin, s, idType)
            recordCloudObservation(json, vin)
            rawStatus = json.toString()
            if (json.length() == 0) {
                lastError = "车况返回为空"
            } else {
                mutable.value = toVehicleState(json, mutable.value)
                lastError = null
            }
        } catch (t: Throwable) {
            lastError = t.message ?: "刷新失败"
            Log.w("BYDLite", "refresh failed", t)
            if (t is BydGeekApi.ApiException && t.message?.contains("登录") == true) {
                session = BydSession()
                vehicleLoaded = false
                CloudConfigStore.clearSession(context)
            }
        }
    }

    override suspend fun send(command: ControlCommand, params: JSONObject?): ControlResult {
        val cfg = configProvider()
        if (!cfg.isComplete()) {
            return ControlResult.Failure("云端未配置：请到「设置 → 云端登录」填写")
        }
        try {
            val vin = ensureVehicle(cfg)
            // AC_ON 走车端预约通道（BOOKINGAIR）：车端 TBOX 按预约时刻自主执行。
            // 逆向发现：车端 A/C 压缩机状态值 2=开，BOOKINGAIR 的 acSwitch 参数可试验（1=只吹风/2=开压缩机），
            // 用户可在「远程开空调默认参数 → 自定义参数」中调整 acSwitch 与 bookingDelaySec。
            val isAcOn = command == ControlCommand.AC_ON
            val commandType = if (isAcOn) "BOOKINGAIR" else command.type
            val controlParams = if (isAcOn) {
                bookingAirParams(context, params ?: controlParamsFor(command, context))
            } else {
                params ?: controlParamsFor(command, context)
            }
            val c = client(cfg)
            val s = ensureSession()
            val res = c.control(
                session = s,
                vin = vin,
                commandType = commandType,
                params = controlParams,
                idType = idType,
            )
            Log.w("BYDLite", "control $commandType -> $res")
            return if (res.optString("code") == "0") {
                ControlResult.Success(command.label + " 已完成")
            } else {
                ControlResult.Failure(
                    command.label + " 失败：" + res.optString("message") +
                        " (" + res.optString("code") + ")",
                )
            }
        } catch (t: Throwable) {
            Log.w("BYDLite", "control ${command.type} exception", t)
            return ControlResult.Failure(t.message ?: "网络错误")
        }
    }

    /**
     * 车况落库（v1.1.8 的 trip.CloudObservation.record）。
     * 用反射调用：data 层不强依赖 trip 包；trip.CloudObservation 存在时行为与 v1.1.8 完全一致。
     */
    private fun recordCloudObservation(json: JSONObject, vin: String) {
        try {
            val cls = Class.forName("com.byd.lite.trip.CloudObservation")
            val m = cls.getMethod("record", JSONObject::class.java, String::class.java)
            m.invoke(null, json, vin)
        } catch (_: Throwable) {
        }
    }
}

// ───────────────────────────── 顶层工具（原 CloudCarDataSourceKt） ─────────────────────────────

/**
 * AC_ON 未显式给参数时，自动用"预约默认值"生成一份开空调参数；其余指令返回 null。
 * 算法等价于 v1.1.8 的 AcScheduleEngine.remoteAcParams（内置实现，不依赖 ui.ac 包）。
 */
/**
 * BOOKINGAIR（车端预约开空调）参数：acSwitch/bookingDelaySec 可由自定义参数覆盖（默认 1 / 60 秒），
 * 其余自定义键值直接覆盖对应字段。
 */
private fun bookingAirParams(context: Context, base: JSONObject?): JSONObject {
    val custom = try {
        com.byd.lite.ui.ac.AcScheduleEngine.remoteDefaults(context).custom
    } catch (_: Throwable) { emptyMap() }
    val booking = JSONObject()
    booking.put("acSwitch", custom["acSwitch"]?.trim()?.toIntOrNull() ?: 1)
    booking.put("bookingTime", System.currentTimeMillis() / 1000L + (custom["bookingDelaySec"]?.trim()?.toIntOrNull() ?: 60L))
    booking.put("copilotSettingTemp", base?.optInt("copilotSettingTemp", 0) ?: 0)
    booking.put("cycleMode", base?.optInt("cycleMode", 2) ?: 2)
    booking.put("mainSettingTemp", base?.optInt("mainSettingTemp", 8) ?: 8)
    booking.put("remoteMode", 1)
    booking.put("timeSpan", base?.optInt("timeSpan", 2) ?: 2)
    custom.forEach { (k, v) ->
        if (k == "acSwitch" || k == "bookingDelaySec") return@forEach
        val i = v.trim().toIntOrNull()
        if (i != null) booking.put(k, i) else booking.put(k, v.trim())
    }
    return booking
}

fun controlParamsFor(command: ControlCommand, context: Context): JSONObject? =
    // v1.x 指令逻辑：AC_ON 携带 6 参数（controlParamsMap 省略会被云端拒绝 code 45）
    if (command == ControlCommand.AC_ON) remoteAcParams(context) else null

private fun remoteAcParams(context: Context): JSONObject {
    val d = remoteDefaults(context)
    val custom = try {
        com.byd.lite.ui.ac.AcScheduleEngine.remoteDefaults(context).custom
    } catch (_: Throwable) { emptyMap() }
    return acOnParams(d.first, d.second, d.third, custom)
}

private const val PREF_AC_DEFAULTS = "byd_lite_ac_defaults"
private const val PREF_AC_SCHEDULE = "byd_lite_ac_schedule"

/** @return Triple(tempC, cycleMode, durationMin) */
private fun remoteDefaults(context: Context): Triple<Int, Int, Int> {
    val sp = context.getSharedPreferences(PREF_AC_DEFAULTS, Context.MODE_PRIVATE)
    if (sp.contains("tempC") || sp.contains("durationMin") || sp.contains("cycleMode")) {
        return Triple(
            sp.getInt("tempC", 24).coerceIn(16, 32),
            sp.getInt("cycleMode", 2),
            sp.getInt("durationMin", 10),
        )
    }
    val sp2 = context.getSharedPreferences(PREF_AC_SCHEDULE, Context.MODE_PRIVATE)
    val d = Triple(
        sp2.getInt("tempC", 24).coerceIn(16, 32),
        sp2.getInt("cycleMode", 2),
        sp2.getInt("durationMin", 10),
    )
    sp.edit()
        .putInt("tempC", d.first.coerceIn(16, 32))
        .putInt("durationMin", d.third)
        .putInt("cycleMode", d.second)
        .apply()
    return d
}

private fun span(min: Int): Int = when {
    min <= 10 -> 1
    min <= 15 -> 2
    min <= 20 -> 3
    min <= 25 -> 4
    else -> 5
}

private fun acOnParams(tempC: Int, cycleMode: Int, durationMin: Int, overrides: Map<String, String> = emptyMap()): JSONObject {
    // v1.x（重构前）指令逻辑：6 参数 + 用户自定义覆盖
    val t = tempC.coerceIn(16, 32)
    val p = JSONObject()
        .put("mainSettingTemp", (t - 16).coerceIn(1, 17))
        .put("cycleMode", cycleMode)
        .put("remoteMode", 4)
        .put("copilotSettingTemp", 0)
        .put("timeSpan", span(durationMin))
        .put("ventilateStatus", 2)
    overrides.forEach { (k, v) ->
        val i = v.trim().toIntOrNull()
        if (i != null) p.put(k, i) else p.put(k, v.trim())
    }
    return p
}

private fun flatten(json: JSONObject): HashMap<String, Any?> {
    val map = HashMap<String, Any?>()
    flattenWalk(map, json)
    return map
}

private fun flattenWalk(map: HashMap<String, Any?>, json: JSONObject) {
    val keys = json.keys()
    while (keys.hasNext()) {
        val k = keys.next()
        val v: Any? = json.get(k)
        map.putIfAbsent(k, v)
        if (v is JSONObject) flattenWalk(map, v)
    }
}

private fun rawOf(map: Map<String, Any?>, key: String): String? {
    val v = map[key]
    if (v == null || v == JSONObject.NULL) return null
    val s = v.toString()
    return if (s.isBlank()) null else s
}

/** 数值字段取值：`<= -999.0` 与 `== -129.0` 是车端"无效值"哨兵，视为缺失。 */
private fun numOf(map: Map<String, Any?>, key: String): Double? {
    val raw = rawOf(map, key) ?: return null
    val d = raw.toDoubleOrNull() ?: return null
    if (d > -999.0 && d != -129.0) return d
    return null
}

private fun intOr(map: Map<String, Any?>, key: String, def: Int): Int = numOf(map, key)?.toInt() ?: def

private fun dblOr(map: Map<String, Any?>, key: String, def: Double): Double = numOf(map, key) ?: def

private fun doorOf(map: Map<String, Any?>, key: String): Boolean = rawOf(map, key) == "1"

/**
 * 云端扁平 JSON → VehicleState。
 * 规则：递归 flatten（同名键先到先得）→ 数值哨兵 → 四门/四窗/锁态/胎压判定 → 逐字段替换（未出现字段保留旧值）。
 */
fun toVehicleState(json: JSONObject, old: VehicleState): VehicleState =
    toVehicleState(flatten(json), old)

private fun toVehicleState(map: Map<String, Any?>, old: VehicleState): VehicleState {
    // 车锁：四门锁值齐全（4 个）时用"没有任何一门 == 1"判锁；否则退回 vehicleState ∈ {1,2}
    val doorLocks = listOf(
        "leftFrontDoorLock",
        "rightFrontDoorLock",
        "leftRearDoorLock",
        "rightRearDoorLock",
    ).mapNotNull { rawOf(map, it)?.toIntOrNull() }
    val vehicleState = rawOf(map, "vehicleState")?.toIntOrNull()
    val noneUnlocked: Boolean? = if (doorLocks.size == 4) doorLocks.none { it == 1 } else null
    val locked: Boolean = when {
        noneUnlocked != null -> noneUnlocked || vehicleState == 1 || vehicleState == 2
        vehicleState != null -> vehicleState == 1 || vehicleState == 2
        else -> old.locked
    }

    // 四窗任一 == 2 即视为开启
    val windows = listOf(
        "leftFrontWindow",
        "rightFrontWindow",
        "leftRearWindow",
        "rightRearWindow",
    ).mapNotNull { rawOf(map, it)?.toIntOrNull() }.any { it == 2 }

    val skyWindowOpen = rawOf(map, "skylight")?.toIntOrNull() == 2
    val charging = rawOf(map, "chargeState")?.toIntOrNull() == 1
    // v1.1.8 会解析 chargeGunConnectStatus 但不参与任何字段，保留解析无副作用。
    rawOf(map, "chargeGunConnectStatus")?.toIntOrNull()
    val acOn = rawOf(map, "status")?.toIntOrNull() == 1

    val gpsOnlineStatus = rawOf(map, "gpsOnlineStatus")?.toIntOrNull()
    val onlineState = rawOf(map, "onlineState")?.toIntOrNull()
    val online: Boolean = if (onlineState != null) {
        onlineState != 2
    } else {
        gpsOnlineStatus == null || gpsOnlineStatus < 0 || gpsOnlineStatus == 1
    }

    val battery = intOr(map, "elecPercent", old.batteryPercent).coerceIn(0, 100)
    val range = intOr(map, "enduranceMileage", intOr(map, "evEndurance", old.rangeKm))

    val tireStatus = listOf(
        "leftFrontTireStatus",
        "rightFrontTireStatus",
        "leftRearTireStatus",
        "rightRearTireStatus",
    ).mapNotNull { rawOf(map, it)?.toIntOrNull() }
    val tireOk = tireStatus.isEmpty() || tireStatus.all { it == 0 }

    val latRaw = rawOf(map, "gpsLatitude")
    val lonRaw = rawOf(map, "gpsLongitude")
    val location = if (latRaw.isNullOrBlank() || lonRaw.isNullOrBlank()) {
        old.location
    } else {
        "$latRaw, $lonRaw"
    }

    val doors = DoorState(
        frontLeft = doorOf(map, "leftFrontDoor"),
        frontRight = doorOf(map, "rightFrontDoor"),
        rearLeft = doorOf(map, "leftRearDoor"),
        rearRight = doorOf(map, "rightRearDoor"),
    )
    val trunkOpen = doorOf(map, "trunkLid")

    val power = if (charging) {
        val rate = dblOr(map, "rate", 0.0)
        if (rate < 0.0) -rate else rate
    } else {
        0.0
    }

    val acTemp = numOf(map, "mainSettingTemp") ?: old.acTempC
    val cycleMode = numOf(map, "cycleChoice")?.toInt() ?: old.cycleMode
    val insideTemp = dblOr(map, "tempInCar", old.insideTempC)
    val outsideTemp = dblOr(map, "tempOutCar", old.outsideTempC)
    val tireFl = numOf(map, "leftFrontTirepressure") ?: old.tireFl
    val tireFr = numOf(map, "rightFrontTirepressure") ?: old.tireFr
    val tireRl = numOf(map, "leftRearTirepressure") ?: old.tireRl
    val tireRr = numOf(map, "rightRearTirepressure") ?: old.tireRr

    return old.copy(
        online = online,
        locked = locked,
        doors = doors,
        windowsOpen = windows,
        trunkOpen = trunkOpen,
        skyWindowOpen = skyWindowOpen,
        batteryPercent = battery,
        rangeKm = range,
        charging = charging,
        chargePowerKw = power,
        acOn = acOn,
        acTempC = acTemp,
        cycleMode = cycleMode,
        insideTempC = insideTemp,
        outsideTempC = outsideTemp,
        tirePressureOk = tireOk,
        tireFl = tireFl,
        tireFr = tireFr,
        tireRl = tireRl,
        tireRr = tireRr,
        odometerKm = intOr(map, "totalMileage", old.odometerKm),
        // 车端自维护的最近 50km 平均电耗：本次有效则更新，缺失/无效时用缓存值兜底（仅在成功刷新时更新）
        avgConsumptionKwh = (map["energyConsumption"]?.toString()?.toDoubleOrNull())
            ?.takeIf { it.isFinite() && it >= 1.0 && it <= 100.0 } ?: old.avgConsumptionKwh,
        location = location,
        lat = latRaw?.toDoubleOrNull() ?: old.lat,
        lon = lonRaw?.toDoubleOrNull() ?: old.lon,
        updatedAt = System.currentTimeMillis(),
    )
}
