package com.byd.lite.ui.kit

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp
import com.byd.lite.ui.theme.LocalUiStyle
import com.byd.lite.ui.theme.UiStyle
import io.github.suqi8.coui.kmp.basic.PullToRefresh as CouiPullToRefresh
import top.yukonga.miuix.kmp.basic.PullToRefresh as MiuixPullToRefresh

/** 双风格下拉刷新。 */
@Composable
fun KitPullToRefresh(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    content: @Composable () -> Unit,
) {
    when (LocalUiStyle.current) {
        UiStyle.Miuix -> MiuixPullToRefresh(
            isRefreshing = isRefreshing,
            onRefresh = onRefresh,
            modifier = modifier,
            contentPadding = contentPadding,
            content = content,
        )
        UiStyle.Coui -> CouiPullToRefresh(
            isRefreshing = isRefreshing,
            onRefresh = onRefresh,
            modifier = modifier,
            contentPadding = contentPadding,
            content = content,
        )
    }
}
