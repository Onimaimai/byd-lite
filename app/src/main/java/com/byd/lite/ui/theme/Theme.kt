package com.byd.lite.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.theme.darkColorScheme as couiDark
import io.github.suqi8.coui.kmp.theme.lightColorScheme as couiLight
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.darkColorScheme as miuixDark
import top.yukonga.miuix.kmp.theme.lightColorScheme as miuixLight

/**
 * 风格中立的颜色抽象（页面只通过它取色）。
 */
@Immutable
data class AppColors(
    val background: Color,
    val onBackground: Color,
    val onBackgroundVariant: Color,
    val primary: Color,
    val secondary: Color,
    val surface: Color,
    val container: Color,
    val isDark: Boolean,
    /** 卡片圆角（Miuix 大圆角 / COUI 中圆角）。 */
    val cardCorner: Dp,
    /** 卡片描边（COUI 有细描边，Miuix 无）。 */
    val cardStroke: Color? = null,
)

val LocalAppColors = staticCompositionLocalOf<AppColors> {
    error("AppColors not provided: wrap content in AppTheme")
}

val LocalUiStyle = staticCompositionLocalOf<UiStyle> { UiStyle.Miuix }

// COUI 的 Colors 不含 onBackground 文字色字段，用 ColorOS 标准文字色近似
private val COUI_TEXT_LIGHT = Color(0xFF1A1A1A)
private val COUI_TEXT_DARK = Color(0xFFF2F2F2)
private val COUI_TEXT_LIGHT_VARIANT = Color(0xFF8C93B0)
private val COUI_TEXT_DARK_VARIANT = Color(0x99FFFFFF)

/**
 * 应用主题：按用户设置切换 Miuix / COUI 两种设计语言，跟随系统深浅色。
 */
@Composable
fun AppTheme(
    style: UiStyle,
    content: @Composable () -> Unit,
) {
    val dark = isSystemInDarkTheme()
    when (style) {
        UiStyle.Miuix -> MiuixTheme(
            colors = if (dark) miuixDark() else miuixLight(),
        ) {
            val cs = MiuixTheme.colorScheme
            CompositionLocalProvider(
                LocalAppColors provides AppColors(
                    background = cs.background,
                    onBackground = cs.onBackground,
                    onBackgroundVariant = cs.onBackgroundVariant,
                    primary = cs.primary,
                    secondary = cs.secondary,
                    surface = cs.surface,
                    container = cs.surfaceContainer,
                    isDark = dark,
                    cardCorner = 24.dp,
                ),
                LocalUiStyle provides style,
            ) { content() }
        }
        UiStyle.Coui -> COUITheme(
            colors = if (dark) couiDark() else couiLight(),
        ) {
            val cs = COUITheme.colorScheme
            CompositionLocalProvider(
                LocalAppColors provides AppColors(
                    background = cs.background,
                    onBackground = if (dark) COUI_TEXT_DARK else COUI_TEXT_LIGHT,
                    onBackgroundVariant = if (dark) COUI_TEXT_DARK_VARIANT else COUI_TEXT_LIGHT_VARIANT,
                    primary = cs.primary,
                    secondary = cs.secondary,
                    surface = cs.surface,
                    container = cs.surfaceContainerHighest,
                    isDark = dark,
                    cardCorner = 14.dp,
                    cardStroke = if (dark) Color(0x14FFFFFF) else Color(0x0F000000),
                ),
                LocalUiStyle provides style,
            ) { content() }
        }
    }
}

/**
 * 兼容 v1.x 的主题入口：读取用户设置的风格。
 */
@Composable
fun BydLiteTheme(content: @Composable () -> Unit) {
    val context = LocalContext.current
    val style = remember { StyleStore.load(context) }
    AppTheme(style, content)
}
