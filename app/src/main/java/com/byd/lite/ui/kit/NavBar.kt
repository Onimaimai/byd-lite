package com.byd.lite.ui.kit

import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.byd.lite.ui.theme.LocalAppColors
import com.byd.lite.ui.theme.LocalUiStyle
import com.byd.lite.ui.theme.UiStyle
import io.github.suqi8.coui.kmp.basic.FloatingNavigationBar as CouiNavBar
import io.github.suqi8.coui.kmp.basic.FloatingNavigationBarItem as CouiNavItem
import top.yukonga.miuix.kmp.basic.FloatingNavigationBar as MiuixNavBar
import top.yukonga.miuix.kmp.basic.FloatingNavigationBarItem as MiuixNavItem

private data class KitTab(val label: String, val icon: ImageVector)

/**
 * 悬浮胶囊底栏（双风格）：Miuix 用 HyperOS 悬浮导航，COUI 用 ColorOS 悬浮导航。
 */
@Composable
fun KitFloatingNavBar(
    items: List<Pair<String, ImageVector>>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixNavBar(
            modifier = modifier,
            color = LocalAppColors.current.surface,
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
            color = LocalAppColors.current.surface,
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
