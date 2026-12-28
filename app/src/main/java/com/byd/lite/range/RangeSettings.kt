package com.byd.lite.range

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.byd.lite.ui.theme.LocalAppColors
import com.byd.lite.ui.components.CardTitle
import com.byd.lite.ui.components.SectionCard
import com.byd.lite.ui.kit.KitSwitch

private const val RANGE_PREFS = "byd_range_estimate"
private const val RANGE_KEY = "use_estimated_range"
private const val RANGE_NOTE = "按当前电量 × 电池容量 ÷ 最近50km平均电耗实时估算，不可用时显示原车续航。"

/** 与设置页其它开关（如「使用云端通道」）同样的 SectionCard + 右侧 Switch 卡片样式。 */
@Composable
private fun RangeSwitchCard() {
    val ctx = LocalContext.current
    val prefs = remember { ctx.getSharedPreferences(RANGE_PREFS, Context.MODE_PRIVATE) }
    var checked by remember {
        mutableStateOf(try { prefs.getBoolean(RANGE_KEY, false) } catch (_: ClassCastException) { false })
    }
    SectionCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                CardTitle("使用动态续航")
                BasicText(
                    RANGE_NOTE,
                    modifier = Modifier.padding(top = 4.dp, end = 12.dp),
                    style = TextStyle(
                        color = LocalAppColors.current.onBackgroundVariant,
                        fontSize = 12.sp,
                        lineHeight = 16.sp
                    )
                )
            }
            KitSwitch(
                checked = checked,
                onCheckedChange = { value ->
                    checked = value
                    prefs.edit().putBoolean(RANGE_KEY, value).apply()
                    // Recompose the home page even when the retained navigation tree would skip it.
                    var current: Context = ctx
                    while (current is ContextWrapper && current !is Activity) {
                        val base = current.baseContext
                        if (base === current) break
                        current = base
                    }
                    (current as? Activity)?.recreate()
                }
            )
        }
    }
}


/** 动态续航学习参数：显示 + 重置。容量由长期校准持续估算（SOC 消耗率 × 区间里程反推），无手动输入。 */
@Composable
private fun RangeLearningCard() {
    val vehicle by com.byd.lite.data.CarController.state.collectAsState()
    val vin = vehicle.vin
    if (vin.isBlank()) return
    var summary by remember(vin) { mutableStateOf(com.byd.lite.range.RangeDisplay.learningSummary(vin)) }
    SectionCard {
        CardTitle("续航学习数据")
        BasicText(
            if (summary.isBlank()) "暂无学习数据（行驶几段后会自动累积）" else summary,
            modifier = Modifier.padding(top = 4.dp, end = 12.dp),
            style = TextStyle(color = LocalAppColors.current.onBackgroundVariant, fontSize = 12.sp, lineHeight = 16.sp)
        )
        var showCalib by remember { mutableStateOf(false) }
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            com.byd.lite.ui.kit.KitButton(
                text = "手动校准容量",
                modifier = Modifier.weight(1f),
                onClick = { showCalib = true },
            )
            com.byd.lite.ui.kit.KitButton(
                text = "重置学习数据",
                modifier = Modifier.weight(1f),
                onClick = {
                    com.byd.lite.range.RangeDisplay.resetLearning(vin)
                    com.byd.lite.range.RangeLearn.bump()
                    summary = com.byd.lite.range.RangeDisplay.learningSummary(vin)
                },
            )
        }
        if (showCalib) {
            var capInput by remember { mutableStateOf("") }
            val calibCtx = androidx.compose.ui.platform.LocalContext.current
            androidx.compose.ui.window.Dialog(onDismissRequest = { showCalib = false }) {
                SectionCard {
                    CardTitle("手动校准容量")
                    BasicText(
                        "输入电池实际可用容量（kWh），单次覆盖当前校准值；长期校准会在此基础上继续演进。",
                        modifier = Modifier.padding(top = 4.dp),
                        style = TextStyle(color = LocalAppColors.current.onBackgroundVariant, fontSize = 12.sp, lineHeight = 16.sp)
                    )
                    com.byd.lite.ui.kit.KitTextField(
                        value = capInput,
                        onValueChange = { capInput = it },
                        label = "容量 kWh（10-80）",
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    )
                    com.byd.lite.ui.kit.KitButton(
                        text = "应用",
                        modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                        onClick = {
                            val v = capInput.trim().toDoubleOrNull()
                            if (v != null && v in 10.0..80.0) {
                                com.byd.lite.range.RangeEstimatorV2.setManualCapacity(calibCtx, vin, v)
                                com.byd.lite.range.RangeLearn.bump()
                            }
                            showCalib = false
                            summary = com.byd.lite.range.RangeDisplay.learningSummary(vin)
                        },
                    )
                }
            }
        }
        BasicText(
            "估算 = 电量 × 电池容量 ÷ 近期电耗。容量从设计值 42kWh 出发，随行驶中电量的实际消耗速度持续校准收敛到真实可用容量。",
            modifier = Modifier.padding(top = 6.dp, end = 12.dp),
            style = TextStyle(color = LocalAppColors.current.onBackgroundVariant, fontSize = 11.sp, lineHeight = 14.sp)
        )
    }
}

fun registerRangeSettings(scope: LazyListScope) {
    scope.item(key = "range_display_settings") { RangeSwitchCard() }
    scope.item(key = "range_learning_settings") { RangeLearningCard() }
}
