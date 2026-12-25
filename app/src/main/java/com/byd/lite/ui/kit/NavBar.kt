package com.byd.lite.ui.kit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.byd.lite.ui.theme.LocalAppColors
import com.byd.lite.ui.theme.LocalUiStyle
import com.byd.lite.ui.theme.UiStyle
import io.github.suqi8.coui.kmp.basic.NavigationBarItem as CouiNavItem
import top.yukonga.miuix.kmp.basic.NavigationBarItem as MiuixNavItem

/**
 * 悬浮底栏（双风格，图标 + 文字标签）。
 *
 * Miuix 的 FloatingNavigationBar 官方设计为纯图标胶囊（label 仅作无障碍朗读），
 * 本项目按需求改为：外层自绘悬浮胶囊容器（surfaceContainer 色 + 圆角 + 阴影 + 贴底），
 * 内部使用两库官方的 NavigationBarItem（图标 + 文字，选中加粗）。
 *
 * 定位责任在调用方：外层 Box + align(BottomCenter) + padding(bottom)。
 */
@Composable
fun KitFloatingNavBar(
    items: List<Pair<String, ImageVector>>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current
    // Miuix：大圆角悬浮胶囊；COUI：更收敛的圆角条
    val shape = RoundedCornerShape(if (colors.cardCorner >= 20.dp) 34.dp else 26.dp)
    Box(
        modifier
            .shadow(elevation = 12.dp, shape = shape, clip = false)
            .background(colors.container, shape)
            .padding(horizontal = 8.dp, vertical = 4.dp),
    ) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            when (LocalUiStyle.current) {
                UiStyle.Miuix -> items.forEachIndexed { index, (label, icon) ->
                    MiuixNavItem(
                        selected = index == selected,
                        onClick = { onSelect(index) },
                        icon = icon,
                        label = label,
                    )
                }
                UiStyle.Coui -> items.forEachIndexed { index, (label, icon) ->
                    CouiNavItem(
                        selected = index == selected,
                        onClick = { onSelect(index) },
                        icon = icon,
                        label = label,
                    )
                }
            }
        }
    }
}
