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
private const val RANGE_NOTE = "按当前电量 × 估算容量 ÷ 最近50km平均电耗实时估算，不可用时显示原车续航。"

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

fun registerRangeSettings(scope: LazyListScope) {
    scope.item(key = "range_display_settings") { RangeSwitchCard() }
}
