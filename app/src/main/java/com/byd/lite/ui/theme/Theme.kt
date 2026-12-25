package com.byd.lite.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.platform.LocalContext
import io.github.suqi8.coui.kmp.theme.COUITheme
import top.yukonga.miuix.kmp.theme.MiuixTheme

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
    val isDark: Boolean,
)

val LocalAppColors = staticCompositionLocalOf<AppColors> {
    error("AppColors not provided: wrap content in AppTheme")
}

val LocalUiStyle = staticCompositionLocalOf<UiStyle> { UiStyle.Miuix }

// COUI 的 Colors 不含 onBackground 文字色字段，用 ColorOS 标准文字色近似
private val COUI_TEXT_LIGHT = androidx.compose.ui.graphics.Color(0xFF1A1A1A)
private val COUI_TEXT_DARK = androidx.compose.ui.graphics.Color(0xFFF2F2F2)
private val COUI_TEXT_LIGHT_VARIANT = androidx.compose.ui.graphics.Color(0xFF8C93B0)
private val COUI_TEXT_DARK_VARIANT = androidx.compose.ui.graphics.Color(0x99FFFFFF)

/** 便捷访问：风格化颜色。 */
object AppColorsBridge

/** 取当前风格化颜色（页面用法：LocalAppColors.current.primary）。 */

/**
 * 应用主题：按用户设置切换 Miuix / COUI 两种设计语言。
 */
@Composable
fun AppTheme(
    style: UiStyle,
    content: @Composable () -> Unit,
) {
    when (style) {
        UiStyle.Miuix -> MiuixTheme {
            val cs = MiuixTheme.colorScheme
            val dark = isSystemInDarkTheme()
            CompositionLocalProvider(
                LocalAppColors provides AppColors(
                    background = cs.background,
                    onBackground = cs.onBackground,
                    onBackgroundVariant = cs.onBackgroundVariant,
                    primary = cs.primary,
                    secondary = cs.secondary,
                    surface = cs.surface,
                    isDark = dark,
                ),
                LocalUiStyle provides style,
            ) { content() }
        }
        UiStyle.Coui -> COUITheme {
            val cs = COUITheme.colorScheme
            val dark = isSystemInDarkTheme()
            CompositionLocalProvider(
                LocalAppColors provides AppColors(
                    background = cs.background,
                    onBackground = if (dark) COUI_TEXT_DARK else COUI_TEXT_LIGHT,
                    onBackgroundVariant = if (dark) COUI_TEXT_DARK_VARIANT else COUI_TEXT_LIGHT_VARIANT,
                    primary = cs.primary,
                    secondary = cs.secondary,
                    surface = cs.surface,
                    isDark = dark,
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
