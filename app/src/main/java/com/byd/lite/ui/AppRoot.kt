package com.byd.lite.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.gestures.DraggableState
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ListAlt
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.byd.lite.data.cloud.CloudConfigStore
import com.byd.lite.trip.registerRecentTripItem
import com.byd.lite.ui.home.HomeScreen
import com.byd.lite.ui.kit.KitFloatingNavBar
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
            MainTab("行程", Icons.AutoMirrored.Outlined.ListAlt),
            MainTab("预约", Icons.Outlined.Schedule),
            MainTab("设置", Icons.Outlined.Settings),
        )
    }
    var current by rememberSaveable {
        mutableIntStateOf(
            when (open) {
                "schedule" -> 2
                "settings" -> 3
                else -> 0
            }
        )
    }
    var showLogin by remember {
        mutableStateOf(CloudConfigStore.config.username.isBlank())
    }

    // 全局左右滑动切换底栏 tab
    val density = LocalDensity.current
    val swipeThreshold = with(density) { 72.dp.toPx() }
    val swipeAccum = remember { mutableFloatStateOf(0f) }
    val dragState = remember { DraggableState { swipeAccum.floatValue += it } }
    fun handleSwipeEnd() {
        val dx = swipeAccum.floatValue
        swipeAccum.floatValue = 0f
        when {
            dx < -swipeThreshold && current < tabs.size - 1 -> current++
            dx > swipeThreshold && current > 0 -> current--
        }
    }

    Box(Modifier.fillMaxSize()) {
        AnimatedContent(
            targetState = current,
            transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(120)) },
            label = "tab",
            modifier = Modifier
                .fillMaxSize()
                .draggable(
                    orientation = Orientation.Horizontal,
                    state = dragState,
                    onDragStopped = { handleSwipeEnd() },
                ),
        ) { index ->
            Box(
                Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(bottom = 100.dp)
            ) {
                when (index) {
                    0 -> HomeScreen()
                    1 -> TripScreen()
                    2 -> com.byd.lite.ui.ac.SchedulePage()
                    3 -> SettingsScreen()
                }
            }
        }

        if (showLogin) {
            com.byd.lite.ui.FirstLaunchLoginDialog(onDismiss = { showLogin = false })
        }

        // 悬浮底栏：外层 Box 承担贴底居中定位，贴近屏幕底部
        Box(
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(start = 12.dp, end = 12.dp, bottom = 6.dp),
        ) {
            KitFloatingNavBar(
                items = tabs.map { it.label to it.icon },
                selected = current,
                onSelect = { current = it },
            )
        }
    }
}

/** 行程页：最近行程卡片。 */
@Composable
private fun TripScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp),
    ) {
        registerRecentTripItem(this)
    }
}
