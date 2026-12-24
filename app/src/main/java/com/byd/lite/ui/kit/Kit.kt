package com.byd.lite.ui.kit

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.byd.lite.ui.theme.LocalUiStyle
import com.byd.lite.ui.theme.UiStyle
import io.github.suqi8.coui.kmp.basic.Button as CouiButton
import io.github.suqi8.coui.kmp.basic.Slider as CouiSlider
import io.github.suqi8.coui.kmp.basic.Switch as CouiSwitch
import io.github.suqi8.coui.kmp.basic.Text as CouiText
import top.yukonga.miuix.kmp.basic.Button as MiuixButton
import top.yukonga.miuix.kmp.basic.Slider as MiuixSlider
import top.yukonga.miuix.kmp.basic.Switch as MiuixSwitch
import top.yukonga.miuix.kmp.basic.Text as MiuixText

/**
 * 双风格组件层：同名 API 分发到 Miuix 或 COUI 的官方组件。
 * 页面代码统一 import 本包，保证"设置里切换风格"即刻生效。
 */

@Composable
fun KitButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixButton(
            text = text,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
        )
        UiStyle.Coui -> CouiButton(
            text = text,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
        )
    }
}

@Composable
fun KitSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = modifier,
        )
        UiStyle.Coui -> CouiSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = modifier,
        )
    }
}

@Composable
fun KitSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
) {
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixSlider(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            valueRange = valueRange,
        )
        UiStyle.Coui -> CouiSlider(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            valueRange = valueRange,
        )
    }
}

@Composable
fun KitText(
    text: String,
    modifier: Modifier = Modifier,
    color: androidx.compose.ui.graphics.Color? = null,
    fontSize: androidx.compose.ui.unit.TextUnit = androidx.compose.ui.unit.TextUnit.Unspecified,
    fontWeight: androidx.compose.ui.text.font.FontWeight? = null,
) {
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixText(
            text = text,
            modifier = modifier,
            color = color ?: androidx.compose.ui.graphics.Color.Unspecified,
            fontSize = fontSize,
            fontWeight = fontWeight,
        )
        UiStyle.Coui -> CouiText(
            text = text,
            modifier = modifier,
            color = color ?: androidx.compose.ui.graphics.Color.Unspecified,
            fontSize = fontSize,
            fontWeight = fontWeight,
        )
    }
}
