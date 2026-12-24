package com.byd.lite.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.byd.lite.ui.theme.LocalAppColors

/** 估算值（动态续航）专用配色，与原车续航的普通文字色区分。 */
private val EstimateColor = Color(0xFF34C759)

/** 图标 + 数值的单行指标（v1.x MiniMetric 的 2.0 等价实现）。 */
@Composable
fun MiniMetric(iconRes: Int, value: String, highlight: Boolean, tintRes: Int?) {
    val colors = LocalAppColors.current
    val fg = if (highlight) colors.primary else colors.onBackground
    val vector = vectorResource(id = iconRes)
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter = rememberVectorPainter(vector),
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            colorFilter = ColorFilter.tint(fg),
        )
        BasicText(
            value,
            modifier = Modifier.padding(start = 6.dp),
            style = TextStyle(color = fg, fontSize = 14.sp, fontWeight = FontWeight.SemiBold),
            maxLines = 1,
        )
    }
}

/** Left side of the original space-between row; lock remains its right-hand sibling. */
@Composable
fun HeaderRangeMetric(icon: Int, text: String, flag: Boolean, tint: Int?) {
    val estimated = text.endsWith("·动态")
    val value = text.substringBefore('·')
    if (!estimated) {
        // 原车续航：保持原样式（无附加标签，与其他项垂直居中对齐）
        MiniMetric(icon, value, flag, tint)
        return
    }
    // 动态续航：与 MiniMetric 相同尺寸，改用估算配色，不再显示"动态续航"文字
    val vector = vectorResource(id = icon)
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter = rememberVectorPainter(vector),
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            colorFilter = ColorFilter.tint(EstimateColor),
        )
        BasicText(
            value,
            modifier = Modifier.padding(start = 6.dp),
            style = TextStyle(color = EstimateColor, fontSize = 14.sp, fontWeight = FontWeight.SemiBold),
            maxLines = 1,
        )
    }
}
