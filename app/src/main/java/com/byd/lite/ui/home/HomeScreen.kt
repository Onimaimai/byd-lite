package com.byd.lite.ui.home

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.byd.lite.R
import com.byd.lite.data.CarController
import com.byd.lite.data.ControlCommand
import com.byd.lite.data.ControlResult
import com.byd.lite.range.RangeDisplay
import com.byd.lite.ui.components.CardTitle
import com.byd.lite.ui.components.InfoRow
import com.byd.lite.ui.components.SectionCard
import com.byd.lite.ui.kit.KitButton
import com.byd.lite.ui.kit.KitText
import com.byd.lite.ui.kit.KitPullToRefresh
import com.byd.lite.ui.theme.LocalAppColors
import kotlinx.coroutines.launch

/**
 * 2.0 首页：车辆状态 + 快捷控制 + 空调设置，下拉刷新。
 */
@Composable
fun HomeScreen(onOpenSchedule: () -> Unit = {}) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val state by CarController.state.collectAsState()
    val busy by CarController.busy.collectAsState()
    val capabilities = remember { CarController.getCapabilities() }
    var refreshing by remember { mutableStateOf(false) }

    KitPullToRefresh(
        isRefreshing = refreshing,
        onRefresh = {
            refreshing = true
            scope.launch {
                try {
                    CarController.refresh()
                } finally {
                    refreshing = false
                }
            }
        },
        modifier = Modifier.fillMaxSize(),
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item(key = "vehicle_header") { VehicleHeader(state) }
            item(key = "realtime_status") { RealtimeStatusCard(state) }
            item(key = "quick_control") { QuickControlCard(state, busy, capabilities) }
            item(key = "ac_settings") { AcSettingsCard(state, onOpenSchedule) }
            com.byd.lite.trip.registerRecentTripItem(this)
        }
    }
}

@Composable
private fun VehicleHeader(state: com.byd.lite.data.VehicleState) {
    val colors = LocalAppColors.current
    val context = androidx.compose.ui.platform.LocalContext.current
    SectionCard {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                BasicText(
                    state.modelName,
                    style = TextStyle(colors.onBackground, 20.sp, FontWeight.Bold),
                )
                Spacer(Modifier.height(2.dp))
                BasicText(
                    state.plate,
                    style = TextStyle(colors.onBackgroundVariant, 13.sp),
                )
            }
            OnlineBadge(state.online)
        }
        Spacer(Modifier.height(14.dp))
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom,
        ) {
            Column(Modifier.weight(1f)) {
                BasicText(
                    "${state.batteryPercent}",
                    style = TextStyle(colors.onBackground, 44.sp, FontWeight.Bold),
                )
                BasicText(
                    if (state.charging) "充电中" else "电量 %",
                    style = TextStyle(colors.onBackgroundVariant, 12.sp),
                )
            }
            Column(
                Modifier.weight(1f),
                horizontalAlignment = Alignment.End,
            ) {
                val rangeText = remember(state.rangeKm, state.vin) {
                    RangeDisplay.homeText(state.rangeKm, state.vin)
                }
                HeaderRangeMetric(
                    icon = R.drawable.ic_st_gauge,
                    text = rangeText,
                    flag = true,
                    tint = null,
                )
                Spacer(Modifier.height(4.dp))
                if (state.charging && state.chargePowerKw > 0) {
                    BasicText(
                        "充电功率 ${"%.1f".format(state.chargePowerKw)} kW",
                        style = TextStyle(Color(0xFF34C759), 13.sp, FontWeight.SemiBold),
                    )
                }
            }
        }
    }
}

@Composable
private fun OnlineBadge(online: Boolean) {
    val colors = LocalAppColors.current
    val (bg, fg, text) = if (online) Triple(Color(0x1A34C759), Color(0xFF34C759), "在线")
    else Triple(colors.onBackgroundVariant.copy(alpha = 0.12f), colors.onBackgroundVariant, "离线")
    androidx.compose.foundation.layout.Box(
        Modifier
            .padding(start = 8.dp)
            .background(bg, androidx.compose.foundation.shape.RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp),
    ) {
        BasicText(text, style = TextStyle(fg, 12.sp, FontWeight.SemiBold))
    }
}

@Composable
private fun RealtimeStatusCard(state: com.byd.lite.data.VehicleState) {
    SectionCard {
        CardTitle("车辆状态")
        InfoRow("车门", doorText(state.doors))
        InfoRow("车锁", if (state.locked) "已上锁" else "未上锁")
        InfoRow("车窗", if (state.windowsOpen) "有开启" else "已关闭")
        if (state.trunkOpen) InfoRow("后备箱", "已打开")
        if (state.skyWindowOpen) InfoRow("天窗", "透气中")
        InfoRow("空调", if (state.acOn) "已开启 ${state.acTempC.toInt()}°C" else "已关闭")
        InfoRow("循环模式", cycleLabel(state.cycleMode))
        InfoRow("车内温度", "${state.insideTempC.toInt()}°C")
        InfoRow("车外温度", "${state.outsideTempC.toInt()}°C")
        InfoRow("胎压", tireSummary(state))
        InfoRow("总里程", "${state.odometerKm} km")
        InfoRow("位置", state.location)
        InfoRow("更新时间", formatTime(state.updatedAt))
    }
}

private fun tireSummary(state: com.byd.lite.data.VehicleState): String {
    val values = listOf(state.tireFl, state.tireFr, state.tireRl, state.tireRr)
    if (values.all { it <= 0 }) return "—"
    val ok = if (state.tirePressureOk) "正常" else "异常"
    return "$ok (${values.joinToString("/") { tireValue(it) }})"
}

private fun tireValue(v: Double): String =
    if (v <= 0) "—" else if (v == v.toLong().toDouble()) "${v.toInt()}kPa" else "%.1fkPa".format(v)

private fun doorText(doors: com.byd.lite.data.DoorState): String = when {
    doors.openCount == 4 -> "全开"
    doors.openCount == 0 -> "已关闭"
    else -> "开${doors.openCount}扇"
}

private fun cycleLabel(mode: Int): String = if (mode == 1) "外循环" else "内循环"

private fun formatTime(ms: Long): String {
    if (ms <= 0) return "—"
    val cal = java.util.Calendar.getInstance().apply { timeInMillis = ms }
    return "%02d-%02d %02d:%02d".format(
        cal.get(java.util.Calendar.MONTH) + 1,
        cal.get(java.util.Calendar.DAY_OF_MONTH),
        cal.get(java.util.Calendar.HOUR_OF_DAY),
        cal.get(java.util.Calendar.MINUTE),
    )
}

@Composable
private fun QuickControlCard(
    state: com.byd.lite.data.VehicleState,
    busy: Boolean,
    capabilities: com.byd.lite.data.VehicleCapabilities,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    fun doSend(command: ControlCommand) {
        if (busy) {
            Toast.makeText(context, "操作进行中，请稍候", Toast.LENGTH_SHORT).show()
            return
        }
        scope.launch {
            val result = CarController.send(command)
            val msg = when (result) {
                is ControlResult.Success -> result.message
                is ControlResult.Failure -> result.message
            }
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
        }
    }

    // 高频快捷（随车锁/空调状态切换方向）
    val quick = remember(state.locked, state.acOn) {
        listOf(
            (if (state.locked) ControlCommand.UNLOCK else ControlCommand.LOCK) to (if (state.locked) "解锁" else "上锁"),
            (if (state.acOn) ControlCommand.AC_OFF else ControlCommand.AC_ON) to (if (state.acOn) "关空调" else "开空调"),
            ControlCommand.FIND_CAR to "闪灯鸣笛",
            ControlCommand.SHUTDOWN to "熄火",
        )
    }

    SectionCard {
        CardTitle("快捷控制")
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            quick.chunked(2).forEach { rowItems ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    rowItems.forEach { (command, label) ->
                        KitButton(
                            onClick = { doSend(command) },
                            modifier = Modifier.weight(1f),
                        ) {
                            KitText(text = label, maxLines = 1)
                        }
                    }
                }
            }
        }
    }

    // 全部指令（按 v1.x 的分组，capabilities 过滤）
    val grouped = remember(capabilities) {
        ControlCommand.entries
            .filter { capabilities.supports(it) }
            .groupBy { it.group }
    }
    Spacer(Modifier.height(10.dp))
    SectionCard {
        CardTitle("全部控制")
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            grouped.forEach { (group, commands) ->
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    com.byd.lite.ui.components.Label(
                        text = group.label,
                        color = LocalAppColors.current.onBackgroundVariant,
                        size = 13,
                    )
                    commands.chunked(3).forEach { rowItems ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            rowItems.forEach { command ->
                                KitButton(
                                    onClick = { doSend(command) },
                                    modifier = Modifier.weight(1f),
                                ) {
                                    KitText(text = command.label, maxLines = 1)
                                }
                            }
                            repeat(3 - rowItems.size) {
                                Spacer(Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AcSettingsCard(state: com.byd.lite.data.VehicleState, onOpenSchedule: () -> Unit) {
    val context = LocalContext.current
    val colors = LocalAppColors.current
    SectionCard {
        CardTitle("空调设置")
        InfoRow(
            "空调",
            if (state.acOn) "已开启 ${state.acTempC.toInt()}°C" else "已关闭",
        )
        InfoRow("循环模式", cycleLabel(state.cycleMode))
        Row(
            Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            KitButton(
                text = "循环模式",
                onClick = {
                    val next = if (state.cycleMode == 1) 2 else 1
                    com.byd.lite.ui.ac.AcScheduleStore.setCycleMode(context, next)
                },
                modifier = Modifier.weight(1f),
            )
            KitButton(
                text = "预约设置",
                onClick = onOpenSchedule,
                modifier = Modifier.weight(1f),
            )
        }
    }
}
