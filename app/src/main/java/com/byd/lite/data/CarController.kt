package com.byd.lite.data

import android.content.Context
import android.util.Log
import com.byd.lite.data.cloud.CloudCarDataSource
import com.byd.lite.data.cloud.CloudConfigStore
import com.byd.lite.data.cloud.SourceMode
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 应用级状态中枢：数据源切换、StateFlow 分发、后台轮询、指令下发（含状态确认重试）、快照持久化。
 *
 * 线程模型：`scope = SupervisorJob() + Dispatchers.Default`；`ensureInit` / `switchSource` 同步。
 */
object CarController {

    @JvmField
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private var appContext: Context? = null
    private var source: CarDataSource? = null
    private var collectJob: Job? = null
    private var pollJob: Job? = null
    private var foreground: Boolean = true

    private val _state = MutableStateFlow(VehicleState())
    val state: StateFlow<VehicleState> = _state.asStateFlow()

    private val _mode = MutableStateFlow(SourceMode.Mock)
    val mode: StateFlow<SourceMode> = _mode.asStateFlow()

    private val _busy = MutableStateFlow(false)
    val busy: StateFlow<Boolean> = _busy.asStateFlow()

    private val _status = MutableStateFlow("")
    val status: StateFlow<String> = _status.asStateFlow()

    /** 每次状态发射时回调（BydLiteApp 里挂 ChargeGuard + 小组件刷新）。 */
    var onStateChanged: ((Context, VehicleState) -> Unit)? = null

    /** 幂等初始化：读快照 → 按持久化模式建数据源。 */
    @Synchronized
    fun ensureInit(context: Context) {
        if (source != null) return
        val app = context.applicationContext
        appContext = app
        CloudConfigStore.init(app)
        _state.value = SnapshotStore.load(app) ?: VehicleState()
        switchSource(CloudConfigStore.mode, false)
    }

    /**
     * 切换数据源（幂等）。persist=true 时把模式写入 SharedPreferences。
     * 取消旧采集协程 → 建新数据源 → 采集状态流（写快照 + 回调）→ Cloud 时立即 refresh → 重排轮询。
     */
    @Synchronized
    fun switchSource(mode: SourceMode, persist: Boolean = true) {
        val ctx = appContext ?: return
        collectJob?.cancel()
        val src: CarDataSource = when (mode) {
            SourceMode.Mock -> MockCarDataSource(_state.value)
            SourceMode.Cloud -> CloudCarDataSource(_state.value, ctx) { CloudConfigStore.config }
        }
        source = src
        _mode.value = mode
        if (persist) CloudConfigStore.setMode(ctx, mode)

        collectJob = scope.launch {
            src.state.collect { s ->
                _state.value = s
                SnapshotStore.save(ctx, s)
                onStateChanged?.invoke(ctx, s)
                // 车机蓝牙回连触发：OK 灯=1（车辆上电就绪）；0=已熄火停止扫描
                try { CarBluetoothLinker.setVehicleActive(ctx, s.okLight) } catch (_: Throwable) {}
                // 动态续航行驶中实时递减：车速 > 0 时按速度 × 距上次刷新的时长扣减里程，
                // SOC 变化时由 RangeDisplay 重算校正——行驶中数字连续变化而非整数级跳变。
                try { com.byd.lite.range.RangeDisplay.tickDriving(ctx, s.vin, s.speedKmh) } catch (_: Throwable) {}
            }
        }
        if (mode == SourceMode.Cloud) {
            scope.launch { src.refresh() }
        }
        updatePolling()
    }

    fun setForeground(value: Boolean) {
        foreground = value
        updatePolling()
    }

    /** 轮询配置变更后重排（先取消再按新配置启动）。 */
    fun applyPollingConfig() {
        pollJob?.cancel()
        pollJob = null
        updatePolling()
    }

    /**
     * 后台轮询：仅当 `mode == Cloud && config.pollEnabled && foreground` 才跑。
     * 节奏：`while (true) { delay(interval) ; if (!busy) try { source?.refresh() } catch (_: Throwable) {} }`，
     * interval = `pollIntervalSec.coerceIn(1, 3600) * 1000L`。
     */
    private fun updatePolling() {
        val config = CloudConfigStore.config
        if (_mode.value == SourceMode.Cloud && config.pollEnabled && foreground) {
            val job = pollJob
            if (job == null || !job.isActive) {
                val interval = config.pollIntervalSec.coerceIn(1, 3600) * 1000L
                pollJob = scope.launch {
                    // 行程数据跟随轮询同步获取（60 秒节流，避免高频轮询打爆行程云端）
                    var lastTripSync = 0L
                    while (true) {
                        delay(interval)
                        if (!_busy.value) {
                            try {
                                source?.refresh()
                            } catch (_: Throwable) {
                            }
                            val now = System.currentTimeMillis()
                            if (now - lastTripSync >= 60_000L) {
                                lastTripSync = now
                                try {
                                    appContext?.let { com.byd.lite.trip.TripCloud.refreshInBackground(it) }
                                } catch (_: Throwable) {
                                }
                            }
                        }
                    }
                }
            }
            return
        }
        pollJob?.cancel()
        pollJob = null
    }

    fun getCapabilities(): VehicleCapabilities = source?.capabilities ?: VehicleCapabilities.Default

    /**
     * 下发指令。
     *
     * 语义（v1.1.8 smali 还原）：
     * 1. busy 互斥：`_busy.value == true` → Failure("操作进行中，请稍候")；source 未初始化 → Failure("控制器未初始化")。
     * 2. `_busy = true`，`_status = "正在下发：<label>…"`，调 `src.send(command, params)`。
     * 3. 返回 Failure → `_status = failure.message`，直接返回（finally 复位 busy）。
     * 4. 返回 Success → `_status = "正在刷新车况…"`，取 `expect = expectedState(command)`：
     *    - expect == null（13 条无状态判据的指令）：只 `src.refresh()` 一次（异常吞掉）。
     *    - expect != null：先按当前 `src.state.value` 判 `matched`；未命中则最多重试 3 轮，每轮先 `delay(1500)`、
     *      再 `src.refresh()`（异常吞掉）、再重判 `matched`；命中或 3 轮用尽即结束。
     * 5. `_status = successMessage`，返回该 Success。
     * 6. 无论哪条路径，结束时 `_busy = false`（finally）。
     */
    suspend fun send(command: ControlCommand, params: JSONObject? = null): ControlResult {
        Log.w("BYDLite", "send ${command.label} busy=${_busy.value}")
        if (_busy.value) return ControlResult.Failure("操作进行中，请稍候")
        val src = source ?: return ControlResult.Failure("控制器未初始化")
        _busy.value = true
        try {
            _status.value = "正在下发：${command.label}…"
            val result = src.send(command, params)
            if (result is ControlResult.Failure) {
                _status.value = result.message
                return result
            }
            val successMessage = (result as ControlResult.Success).message
            _status.value = "正在刷新车况…"
            val expect = expectedState(command)
            if (expect == null) {
                try {
                    src.refresh()
                } catch (_: Throwable) {
                }
            } else {
                var matched = expect(src.state.value)
                var attempt = 0
                while (!matched && attempt < 3) {
                    attempt++
                    delay(1500L)
                    try {
                        src.refresh()
                    } catch (_: Throwable) {
                    }
                    matched = expect(src.state.value)
                }
            }
            _status.value = successMessage
            return result
        } finally {
            _busy.value = false
        }
    }

    /** 指令 → 状态期望判据；null 表示该指令不做状态确认。 */
    private fun expectedState(command: ControlCommand): ((VehicleState) -> Boolean)? = when (command) {
        ControlCommand.LOCK -> { s -> s.locked }
        ControlCommand.UNLOCK -> { s -> !s.locked }
        ControlCommand.AC_ON -> { s -> s.acOn }
        ControlCommand.AC_OFF, ControlCommand.SHUTDOWN -> { s -> !s.acOn }
        ControlCommand.TRUNK_OPEN -> { s -> s.trunkOpen }
        ControlCommand.TRUNK_CLOSE -> { s -> !s.trunkOpen }
        ControlCommand.WINDOW_OPEN -> { s -> s.windowsOpen }
        ControlCommand.WINDOW_CLOSE -> { s -> !s.windowsOpen }
        ControlCommand.SKY_VENT -> { s -> s.skyWindowOpen }
        else -> null
    }

    suspend fun refresh() {
        if (_busy.value) return
        source?.refresh()
    }

    /** 设置页「测试云端」：返回人类可读结果。 */
    suspend fun testCloud(): String {
        val src = source
        if (src !is CloudCarDataSource) return "当前不是云端数据源"
        val before = src.state.value.updatedAt
        src.refresh()
        val err = src.lastError
        if (err != null) return "失败：$err"
        return if (src.state.value.updatedAt != before) "连接成功" else "未获取到数据"
    }

    /** 仅 Mock 数据源生效。 */
    fun setAcTemp(tempC: Double) {
        (source as? MockCarDataSource)?.setAcTemp(tempC)
    }

    /** 设置页「云端诊断」纯文本。 */
    fun cloudDebugText(): String {
        val cloud = source as? CloudCarDataSource ?: return "当前不是云端数据源"
        val sb = StringBuilder()
        val err = cloud.lastError
        if (err != null) sb.append("最近错误：").append(err).append("\n\n")
        sb.append("— 车辆列表 —\n")
        val vehicles = cloud.rawVehicles
        sb.append(if (vehicles.isBlank()) "(空)" else vehicles)
        sb.append("\n\n— 状态原始数据(getStatusNow) —\n")
        val raw = cloud.rawStatus
        sb.append(if (raw.isBlank()) "(空)" else raw)
        return sb.toString()
    }

    /** 设置页「导出台云诊断 JSON」（pretty print，缩进 2）。 */
    fun cloudDebugJson(): String {
        val cloud = source as? CloudCarDataSource
        val root = JSONObject()
        root.put("app", "byd-lite")
        root.put("exportedAt", System.currentTimeMillis())
        root.put(
            "exportedAtText",
            SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date()),
        )
        if (cloud == null) {
            root.put("note", "当前不是云端数据源")
            root.put("snapshot", snapshotJson(currentState()))
            return root.toString(2)
        }
        root.put("lastError", cloud.lastError ?: JSONObject.NULL)
        root.put("vehicleList", parseOrRaw(cloud.rawVehicles))
        root.put("status", parseOrRaw(cloud.rawStatus))
        root.put("snapshot", snapshotJson(currentState()))
        return root.toString(2)
    }

    private fun parseOrRaw(text: String): Any {
        val t = text.trim()
        if (t.isEmpty()) return JSONObject.NULL
        return try {
            if (t.startsWith("[")) JSONArray(t) else JSONObject(t)
        } catch (_: Throwable) {
            text
        }
    }

    private fun snapshotJson(s: VehicleState): JSONObject {
        val doors = JSONObject()
            .put("frontLeft", s.doors.frontLeft)
            .put("frontRight", s.doors.frontRight)
            .put("rearLeft", s.doors.rearLeft)
            .put("rearRight", s.doors.rearRight)
        return JSONObject()
            .put("modelName", s.modelName)
            .put("plate", s.plate)
            .put("vin", s.vin)
            .put("online", s.online)
            .put("locked", s.locked)
            .put("doors", doors)
            .put("windowsOpen", s.windowsOpen)
            .put("trunkOpen", s.trunkOpen)
            .put("skyWindowOpen", s.skyWindowOpen)
            .put("batteryPercent", s.batteryPercent)
            .put("rangeKm", s.rangeKm)
            .put("charging", s.charging)
            .put("acOn", s.acOn)
            .put("acTempC", s.acTempC)
            .put("cycleMode", s.cycleMode)
            .put("insideTempC", s.insideTempC)
            .put("outsideTempC", s.outsideTempC)
            .put("tireFl", s.tireFl)
            .put("tireFr", s.tireFr)
            .put("tireRl", s.tireRl)
            .put("tireRr", s.tireRr)
            .put("odometerKm", s.odometerKm)
            .put("updatedAt", s.updatedAt)
    }

    fun currentState(): VehicleState = _state.value
}
