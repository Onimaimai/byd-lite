package com.byd.lite.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.byd.lite.data.cloud.CloudConfigStore
import com.byd.lite.ui.home.HomeScreen
import com.byd.lite.ui.components.CardTitle
import com.byd.lite.ui.components.InfoRow
import com.byd.lite.ui.components.SectionCard
import com.byd.lite.ui.kit.KitButton
import com.byd.lite.ui.kit.KitFloatingNavBar
import com.byd.lite.ui.kit.KitText
import kotlinx.coroutines.launch
import com.byd.lite.ui.settings.SettingsScreen
import com.byd.lite.ui.theme.LocalAppColors

private data class MainTab(val label: String, val icon: ImageVector)

/**
 * 2.0 顶层导航：悬浮底栏切换 车辆 / 行程 / 预约 / 设置 四个主页面。
 * "open" extra 兼容外部直达（schedule / settings）。
 */
@Composable
fun AppRoot(open: String? = null) {
    val tabs = remember {
        listOf(
            MainTab("车辆", Icons.Outlined.DirectionsCar),
            MainTab("预约", Icons.Outlined.Schedule),
            MainTab("设置", Icons.Outlined.Settings),
        )
    }
    val initialPage = remember(open) {
        when (open) {
            "schedule" -> 1
            "settings" -> 2
            else -> 0
        }
    }
    var showLogin by remember {
        mutableStateOf(CloudConfigStore.config.username.isBlank())
    }
    val scope = rememberCoroutineScope()
    // 官方 Pager：整页跟手滑动、松手吸附；滑入动画期间新页即组合渲染，切换无缝
    val pagerState = androidx.compose.foundation.pager.rememberPagerState(
        initialPage = initialPage,
        pageCount = { tabs.size },
    )

    // 未登录：整页登录页，不渲染主界面与底栏
    if (showLogin) {
        com.byd.lite.ui.LoginScreen(onDone = { showLogin = false })
        return
    }

    Box(Modifier.fillMaxSize()) {
        androidx.compose.foundation.pager.HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
            beyondViewportPageCount = 3,
        ) { page ->
            Box(
                Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {
                when (page) {
                    0 -> HomeScreen()
                    1 -> com.byd.lite.ui.ac.SchedulePage()
                    2 -> SettingsScreen(onLoggedOut = { showLogin = true })
                }
            }
        }

        // 悬浮底栏：外层 Box 承担贴底居中定位，贴近屏幕底部
        Box(
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(start = 12.dp, end = 12.dp, bottom = 2.dp),
        ) {
            KitFloatingNavBar(
                items = tabs.map { it.label to it.icon },
                selected = pagerState.currentPage,
                onSelect = { tab ->
                    scope.launch { pagerState.animateScrollToPage(tab) }
                },
            )
        }
    }
}

/** 行程页数据缓存：切页回不重新拉取，仅下拉刷新或登录态/后台刷新（revision）变化时重载。 */
