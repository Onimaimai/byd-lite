package com.byd.lite.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.byd.lite.ui.kit.KitSwitch
import com.byd.lite.ui.theme.LocalAppColors

/**
 * 双风格通用组件（v1.x 组件体系的 2.0 延续，颜色随 Miuix / COUI 主题走）。
 */

/** 卡片容器。 */
@Composable
fun SectionCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit,
) {
    val colors = LocalAppColors.current
    val shape = RoundedCornerShape(colors.cardCorner)
    var base = Modifier
        .fillMaxWidth()
        .clip(shape)
        .background(colors.container)
    // COUI（ColorOS）：卡片带细描边；Miuix（HyperOS）：纯净大圆角无描边
    if (colors.cardStroke != null) base = base.border(0.75.dp, colors.cardStroke, shape)
    val m = if (onClick != null) base.clickable(onClick = onClick) else base
    // Miuix/COUI 统一卡片内边距（此前 Miuix 14dp 比 COUI 12dp 大）
    val vPad = 12.dp
    Column(
        modifier = m.then(modifier).padding(horizontal = 16.dp, vertical = vPad),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        content = content,
    )
}

/** 卡片标题（左对齐加粗）。 */
@Composable
fun CardTitle(text: String, modifier: Modifier = Modifier) {
    // Miuix（HyperOS）大标题风格；COUI（ColorOS）更小更轻
    val big = LocalAppColors.current.cardCorner >= 20.dp
    Label(
        text = text,
        color = LocalAppColors.current.onBackground,
        size = if (big) 17 else 14,
        bold = true,
        modifier = modifier,
    )
}

/** 信息行：label 左、value 右。 */
@Composable
fun InfoRow(label: String, value: String) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Label(label, LocalAppColors.current.onBackgroundVariant, 13)
        Label(value, LocalAppColors.current.onBackground, 13)
    }
}

/** 通用文本。 */
@Composable
fun Label(
    text: String,
    color: Color,
    size: Int = 14,
    bold: Boolean = false,
    modifier: Modifier = Modifier,
) {
    BasicText(
        text = text,
        modifier = modifier,
        style = TextStyle(
            color = color,
            fontSize = size.sp,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Medium,
        ),
    )
}

/** 字段小标题。 */
@Composable
fun FieldTitle(text: String) {
    Label(text, LocalAppColors.current.onBackgroundVariant, 13)
    Spacer(Modifier.height(8.dp))
}

/** 开关行：标题左 + Switch 右。 */
@Composable
fun ToggleRow(title: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.weight(1f)) {
            Label(title, LocalAppColors.current.onBackground, 14)
        }
        KitSwitch(checked = checked, onCheckedChange = onChecked)
    }
}
