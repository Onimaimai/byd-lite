package com.byd.lite.ui.kit

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.foundation.layout.height
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.graphics.Color
import com.byd.lite.ui.theme.LocalAppColors
import com.byd.lite.ui.theme.LocalUiStyle
import com.byd.lite.ui.theme.UiStyle
import io.github.suqi8.coui.kmp.basic.TextField as CouiTextField
import top.yukonga.miuix.kmp.basic.TextField as MiuixTextField

/**
 * 双风格输入框：包装两库的 TextFieldState API 为 value/onValueChange 形态。
 */
@Composable
fun KitTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String = "",
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    password: Boolean = false,
) {
    val state = rememberTextFieldState(value)
    // 外部值变化时同步到输入框
    LaunchedEffect(value) {
        if (state.text.toString() != value) state.setTextAndPlaceCursorAtEnd(value)
    }
    // 输入框变化时回调外部
    LaunchedEffect(state) {
        snapshotFlow { state.text.toString() }.collect { text ->
            if (text != value) onValueChange(text)
        }
    }
    val textStyle = TextStyle(color = LocalAppColors.current.onBackground)
    // 统一输入框规格：固定高度 44dp（与按钮一致）
    val unified = modifier.height(44.dp)
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixTextField(
            state = state,
            modifier = unified,
            label = label,
            useLabelAsPlaceholder = true,
            textStyle = textStyle,
        )
        UiStyle.Coui -> CouiTextField(
            state = state,
            modifier = unified,
            label = label,
            useLabelAsPlaceholder = true,
            textStyle = textStyle,
        )
    }
}
