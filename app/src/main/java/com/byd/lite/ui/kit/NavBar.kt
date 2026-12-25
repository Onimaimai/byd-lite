package com.byd.lite.ui.kit

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.byd.lite.ui.theme.LocalAppColors
import com.byd.lite.ui.theme.LocalUiStyle
import com.byd.lite.ui.theme.UiStyle
import io.github.suqi8.coui.kmp.basic.FloatingNavigationBar as CouiNavBar
import io.github.suqi8.coui.kmp.basic.FloatingNavigationBarItem as CouiNavItem
import top.yukonga.miuix.kmp.basic.FloatingNavigationBar as MiuixNavBar
import top.yukonga.miuix.kmp.basic.FloatingNavigationBarItem as MiuixNavItem

/**
 * 悬浮胶囊底栏（双风格）。
 *
 * 重要：两库的 FloatingNavigationBar 内部把传入 modifier 应用到内容 Row 上，
 * 组件本身不在父容器中定位（设计为放进 Scaffold 的 bottomBar）。
 * 调用方必须用外层 Box + align(BottomCenter) 承担"贴底居中"定位，
 * 不要给本组件传定位类 modifier。
 */
@Composable
fun KitFloatingNavBar(
    items: List<Pair<String, ImageVector>>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixNavBar(
            modifier = modifier,
            color = colors.container,
        ) {
            items.forEachIndexed { index, (label, icon) ->
                MiuixNavItem(
                    selected = index == selected,
                    onClick = { onSelect(index) },
                    icon = icon,
                    label = label,
                )
            }
        }
        UiStyle.Coui -> CouiNavBar(
            modifier = modifier,
            color = colors.container,
        ) {
            items.forEachIndexed { index, (label, icon) ->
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
