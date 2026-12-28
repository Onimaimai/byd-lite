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
        val listState = androidx.compose.foundation.lazy.rememberLazyListState()
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 10.dp, bottom = 108.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item(key = "vehicle_header") { VehicleHeader(state) }
            item(key = "quick_control") { QuickControlCard(state, busy, capabilities) }
            item(key = "realtime_status") { RealtimeStatusCard(state) }
        }
    }
}

@Composable
private fun VehicleHeader(state: com.byd.lite.data.VehicleState) {
    val colors = LocalAppColors.current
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
            Column(horizontalAlignment = Alignment.End) {
                OnlineBadge(state.online)
                Spacer(Modifier.height(4.dp))
                BasicText(
                    formatTime(state.updatedAt),
                    style = TextStyle(colors.onBackgroundVariant, 12.sp),
                )
            }
        }
        Spacer(Modifier.height(3.dp))
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom,
        ) {
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.Bottom) {
                    BasicText(
                        "${state.batteryPercent}",
                        style = TextStyle(colors.onBackground, 36.sp, FontWeight.Bold),
                    )
                    BasicText(
                        "%",
                        style = TextStyle(colors.onBackground, 17.sp, FontWeight.Bold),
                        modifier = Modifier.padding(start = 2.dp, bottom = 5.dp),
                    )
                }
                BasicText(
                    if (state.charging) {
                        if (state.chargeRemainMin > 0) {
                            val h = state.chargeRemainMin / 60
                            val m = state.chargeRemainMin % 60
                            if (h > 0) "充电中 · 剩余 $h 时 $m 分" else "充电中 · 剩余 $m 分"
                        } else {
                            "充电中"
                        }
                    } else {
                        "电量"
                    },
                    style = TextStyle(colors.onBackgroundVariant, 12.sp),
                )
            }
            Column(
                Modifier.weight(1f),
                horizontalAlignment = Alignment.End,
            ) {
                // 动态续航：沿用旧版数据链路（RangeDisplay.homeText，带 ·动态 后缀）与绿色 #34C759
                // 每 5 秒随车况刷新重算（state.updatedAt 每轮变化）——
                // 动态续航行驶中递减（tickDriving）才能在 UI 上实时可见
                val rangeText = remember(state.rangeKm, state.vin, com.byd.lite.range.RangeLearn.revision, state.updatedAt) {
                    RangeDisplay.homeText(state.rangeKm, state.vin)
                }
                val estimated = rangeText.endsWith("·动态")
                // 大字只显示数字（与电量的 "64" 对称），单位并入下方小标签
                val rangeValue = rangeText.substringBefore('·').removeSuffix(" km").trim()
                Row(verticalAlignment = Alignment.Bottom) {
                    BasicText(
                        rangeValue,
                        style = TextStyle(
                            if (estimated) Color(0xFF34C759) else colors.onBackground,
                            36.sp,
                            FontWeight.Bold,
                        ),
                        maxLines = 1,
                    )
                    BasicText(
                        "km",
                        style = TextStyle(
                            if (estimated) Color(0xFF34C759) else colors.onBackground,
                            17.sp,
                            FontWeight.Bold,
                        ),
                        modifier = Modifier.padding(start = 2.dp, bottom = 5.dp),
                    )
                }
                BasicText(
                    if (state.charging && state.chargePowerKw > 0) "续航 · 充电 %.1f kW".format(state.chargePowerKw) else "续航",
                    style = TextStyle(colors.onBackgroundVariant, 12.sp),
                )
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
private fun RealtimeStatusCard(state: com.byd.lite.data.VehicleState) {
    SectionCard {
        CardTitle("车辆状态")
        val pairs = listOf(
            "车门" to doorText(state.doors),
            "车锁" to if (state.locked) "已上锁" else "未上锁",
            "空调" to if (state.acOn) "已开启 ${state.acTempC.toInt()}°C" else "已关闭",
            "循环模式" to cycleLabel(state.cycleMode),
            "车内温度" to "${state.insideTempC.toInt()}°C",
            "车外温度" to "${state.outsideTempC.toInt()}°C",
        )
        pairs.chunked(2).forEach { rowItems ->
            StatusPairRow(rowItems)
        }
        // 胎压：四轮两行两列（v1.x 独立显示）
        val tires = listOf(
            "左前轮" to tireValue(state.tireFl),
            "右前轮" to tireValue(state.tireFr),
            "左后轮" to tireValue(state.tireRl),
            "右后轮" to tireValue(state.tireRr),
        )
        tires.chunked(2).forEach { rowItems ->
            StatusPairRow(rowItems)
        }
        StatusInfoRow(
            "最近50km电耗",
            state.avgConsumptionKwh?.let { "%.1f kWh/100km".format(it) } ?: "—",
        )
        StatusInfoRow("总里程", "${state.odometerKm} km")
    }
}

@Composable
private fun StatusPairRow(rowItems: List<Pair<String, String>>) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        rowItems.forEach { (label, value) ->
            Row(
                Modifier
                    .weight(1f)
                    .padding(vertical = 5.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                com.byd.lite.ui.components.Label(
                    text = label,
                    color = LocalAppColors.current.onBackgroundVariant,
                    size = 14,
                )
                com.byd.lite.ui.components.Label(
                    text = value,
                    color = LocalAppColors.current.onBackground,
                    size = 16,
                    bold = true,
                )
            }
        }
    }
}

/** 车辆状态卡的大字信息行（老人友好：标签 14sp、数值 16sp 加粗）。 */
@Composable
private fun StatusInfoRow(label: String, value: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        com.byd.lite.ui.components.Label(
            text = label,
            color = LocalAppColors.current.onBackgroundVariant,
            size = 14,
        )
        com.byd.lite.ui.components.Label(
            text = value,
            color = LocalAppColors.current.onBackground,
            size = 16,
            bold = true,
        )
    }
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
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CardTitle("快捷控制")
            if (busy) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    com.byd.lite.ui.kit.LoadingSpinner(size = 16.dp)
                    com.byd.lite.ui.components.Label(
                        text = "正在执行…",
                        color = LocalAppColors.current.onBackgroundVariant,
                        size = 12,
                    )
                }
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            quick.chunked(2).forEach { rowItems ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    rowItems.forEach { (command, label) ->
                        KitButton(
                            onClick = { doSend(command) },
                            enabled = !busy,
                            modifier = Modifier.weight(1f),
                        ) {
                            KitText(
                                text = if (busy) "…" else label,
                                maxLines = 1,
                                color = if (busy) LocalAppColors.current.onBackgroundVariant else androidx.compose.ui.graphics.Color.Unspecified,
                            )
                        }
                    }
                }
            }
        }
    }

}
