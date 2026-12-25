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


/** 动态续航学习参数：显示 + 手动容量 + 重置。VIN 取自运行时车辆状态（支持「自动匹配 VIN」）。 */
@Composable
private fun RangeLearningCard() {
    val vehicle by com.byd.lite.data.CarController.state.collectAsState()
    val vin = vehicle.vin
    if (vin.isBlank()) return
    var summary by remember(vin) { mutableStateOf(com.byd.lite.range.RangeDisplay.learningSummary(vin)) }
    var manual by remember(vin) { mutableStateOf(com.byd.lite.range.RangeDisplay.manualCapacity(vin)) }
    var input by remember(manual) { mutableStateOf(if (manual > 0) java.text.DecimalFormat("#.#").format(manual) else "") }
    SectionCard {
        CardTitle("续航学习数据")
        BasicText(
            if (summary.isBlank()) "暂无学习数据（行驶几段后会自动累积）" else summary,
            modifier = Modifier.padding(top = 4.dp, end = 12.dp),
            style = TextStyle(color = LocalAppColors.current.onBackgroundVariant, fontSize = 12.sp, lineHeight = 16.sp)
        )
        BasicText(
            "电池容量（kWh，手动校准，留空则自学习）",
            modifier = Modifier.padding(top = 8.dp, end = 12.dp),
            style = TextStyle(color = LocalAppColors.current.onBackground, fontSize = 13.sp)
        )
        com.byd.lite.ui.kit.KitTextField(
            value = input,
            onValueChange = { input = it },
            label = "如 33",
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
        )
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            com.byd.lite.ui.kit.KitButton(
                text = "保存容量",
                modifier = Modifier.weight(1f),
                onClick = {
                    val v = input.trim().toDoubleOrNull()
                    com.byd.lite.range.RangeDisplay.setManualCapacity(vin, v ?: 0.0)
                    com.byd.lite.range.RangeLearn.bump()
                    manual = com.byd.lite.range.RangeDisplay.manualCapacity(vin)
                    summary = com.byd.lite.range.RangeDisplay.learningSummary(vin)
                },
            )
            com.byd.lite.ui.kit.KitButton(
                text = "重置学习数据",
                modifier = Modifier.weight(1f),
                onClick = {
                    com.byd.lite.range.RangeDisplay.resetLearning(vin)
                    com.byd.lite.range.RangeLearn.bump()
                    manual = com.byd.lite.range.RangeDisplay.manualCapacity(vin)
                    summary = com.byd.lite.range.RangeDisplay.learningSummary(vin)
                },
            )
        }
        BasicText(
            "估算 = 电量 × 电池容量 ÷ 最近50km电耗。重置会清除行程样本与容量/电耗累积（删除云端异常行程后建议使用）。",
            modifier = Modifier.padding(top = 6.dp, end = 12.dp),
            style = TextStyle(color = LocalAppColors.current.onBackgroundVariant, fontSize = 11.sp, lineHeight = 14.sp)
        )
    }
}

fun registerRangeSettings(scope: LazyListScope) {
    scope.item(key = "range_display_settings") { RangeSwitchCard() }
    scope.item(key = "range_learning_settings") { RangeLearningCard() }
}
