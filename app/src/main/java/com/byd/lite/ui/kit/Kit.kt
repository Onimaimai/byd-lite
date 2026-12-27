package com.byd.lite.ui.kit
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

import androidx.compose.runtime.getValue
import androidx.compose.foundation.Indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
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
 * 双风格组件层：签名与 Miuix 官方 API 对齐，内部分发到 Miuix 或 COUI。
 */

@Composable
fun KitButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    insideMargin: PaddingValues? = null,
    content: @Composable RowScope.() -> Unit,
) {
    // 统一按钮规格：固定高度 44dp（全局一致）；默认垂直内边距 6dp，
    // 防止大字号文本（如 16sp 的保存按钮）在 44dp 内被裁剪（Miuix 默认 insideMargin=0）。
    val defaultMargin = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
    val unified = modifier.height(44.dp)
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixButton(
            onClick = onClick,
            modifier = unified,
            enabled = enabled,
            insideMargin = insideMargin ?: defaultMargin,
            content = content,
        )
        UiStyle.Coui -> CouiButton(
            onClick = onClick,
            modifier = unified,
            enabled = enabled,
            insideMargin = insideMargin ?: defaultMargin,
            content = content,
        )
    }
}

/** 便捷重载：纯文字按钮。 */
@Composable
fun KitButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    KitButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
    ) {
        KitText(text = text)
    }
}

@Composable
fun KitText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    softWrap: Boolean = true,
    style: TextStyle? = null,
) {
    // 兜底主题色：未显式指定颜色时使用应用主题文字色（修复部分组件默认色不随深浅色）
    val resolvedColor = if (color == androidx.compose.ui.graphics.Color.Unspecified) {
        com.byd.lite.ui.theme.LocalAppColors.current.onBackground
    } else color
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixText(
            text = text,
            modifier = modifier,
            color = resolvedColor,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            textAlign = textAlign,
            maxLines = maxLines,
            softWrap = softWrap,
        )
        UiStyle.Coui -> CouiText(
            text = text,
            modifier = modifier,
            color = resolvedColor,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            textAlign = textAlign,
            maxLines = maxLines,
            softWrap = softWrap,
        )
    }
}

@Composable
fun KitSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)? = null,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = modifier,
            enabled = enabled,
        )
        UiStyle.Coui -> CouiSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = modifier,
            enabled = enabled,
        )
    }
}

@Composable
fun KitSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    steps: Int = 0,
    onValueChangeFinished: (() -> Unit)? = null,
) {
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixSlider(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            enabled = enabled,
            valueRange = valueRange,
            steps = steps,
            onValueChangeFinished = onValueChangeFinished,
        )
        UiStyle.Coui -> CouiSlider(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            enabled = enabled,
            valueRange = valueRange,
            steps = steps,
            onValueChangeFinished = onValueChangeFinished,
        )
    }
}


/** 旋转加载指示器（Canvas 自绘，双风格通用）。 */
@Composable
fun LoadingSpinner(modifier: Modifier = Modifier, size: Dp = 18.dp, color: Color = Color.Unspecified) {
    val transition = androidx.compose.animation.core.rememberInfiniteTransition(label = "spin")
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = androidx.compose.animation.core.infiniteRepeatable(
            androidx.compose.animation.core.tween(700, easing = androidx.compose.animation.core.LinearEasing)
        ),
        label = "angle",
    )
    val resolved = if (color == androidx.compose.ui.graphics.Color.Unspecified) {
        com.byd.lite.ui.theme.LocalAppColors.current.primary
    } else color
    androidx.compose.foundation.Canvas(modifier.then(Modifier.size(size))) {
        drawArc(
            color = resolved,
            startAngle = angle,
            sweepAngle = 270f,
            useCenter = false,
            style = androidx.compose.ui.graphics.drawscope.Stroke(
                width = this.size.minDimension / 8f,
                cap = androidx.compose.ui.graphics.StrokeCap.Round,
            ),
        )
    }
}
