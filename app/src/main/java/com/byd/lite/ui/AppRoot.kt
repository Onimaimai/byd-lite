package com.byd.lite.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.gestures.DraggableState
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.byd.lite.data.cloud.CloudConfigStore
import com.byd.lite.trip.registerRecentTripItem
import com.byd.lite.ui.home.HomeScreen
import com.byd.lite.ui.components.CardTitle
import com.byd.lite.ui.components.InfoRow
import com.byd.lite.ui.components.SectionCard
import com.byd.lite.ui.kit.KitButton
import com.byd.lite.ui.kit.KitFloatingNavBar
import com.byd.lite.ui.kit.KitText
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
            transitionSpec = {
                val forward = targetState > initialState
                (
                    slideInHorizontally(tween(240)) { if (forward) it / 4 else -it / 4 } +
                        fadeIn(tween(180))
                    ) togetherWith (
                    slideOutHorizontally(tween(240)) { if (forward) -it / 4 else it / 4 } +
                        fadeOut(tween(140))
                    )
            },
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
                    .offset {
                        // 拖动时内容跟手实时平移（lambda 内读 state，每帧取新值）
                        IntOffset((swipeAccum.floatValue * 0.30f).toInt(), 0)
                    }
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

/** 行程页：多段行程列表（每段一张卡，点击展开轨迹预览，最新一段默认展开）。 */
@Composable
private fun TripScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val source = com.byd.lite.trip.RecentTripSource.provider
    val revision = com.byd.lite.trip.RecentTripSource.revision
    var trips by remember { mutableStateOf<List<com.byd.lite.trip.RecentTrip>?>(null) }
    var failed by remember { mutableStateOf(false) }
    var expandedId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(source, revision) {
        if (source == null) { trips = null; failed = false; return@LaunchedEffect }
        trips = null; failed = false
        try {
            val result = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                source.loadTrips(context, 10)
            }
            trips = result
            expandedId = result.firstOrNull()?.tripId
        } catch (e: kotlinx.coroutines.CancellationException) {
            throw e
        } catch (e: com.byd.lite.trip.TripCloud.AuthExpired) {
            com.byd.lite.trip.TripCloud.expired(context, source)
        } catch (_: Exception) {
            failed = true
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 14.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(top = 10.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item(key = "trips_header") {
            SectionCard {
                CardTitle("行程记录")
                val colors = LocalAppColors.current
                when {
                    com.byd.lite.trip.TripCloud.sessionMessage != null ->
                        InfoRow("提示", com.byd.lite.trip.TripCloud.sessionMessage ?: "")
                    source == null ->
                        com.byd.lite.ui.components.Label(
                            text = "登录行程云端后查看多段行程、轨迹与耗电。",
                            color = colors.onBackgroundVariant,
                            size = 13,
                        )
                    trips == null && !failed -> InfoRow("状态", "正在加载")
                    failed -> InfoRow("状态", "加载失败，请刷新或重新登录")
                    trips.orEmpty().isEmpty() -> InfoRow("状态", "暂无行程")
                    else -> InfoRow("共", "${trips!!.size} 段")
                }
            }
        }
        if (source == null) {
            item(key = "trip_login") {
                SectionCard {
                    KitButton(
                        onClick = {
                            val activityContext = context
                            com.byd.lite.trip.TripCloud.loginDialog(activityContext, scope)
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        KitText(text = "登录行程云端")
                    }
                }
            }
        } else if (trips != null) {
            val list = trips!!
            itemsIndexed(list, key = { _, t -> t.tripId ?: "trip_${t.startedAtMs ?: t.hashCode().toLong()}" }) { _, trip ->
                TripHistoryCard(
                    trip = trip,
                    source = source,
                    revision = revision,
                    expanded = expandedId != null && expandedId == trip.tripId,
                    onToggle = { want ->
                        expandedId = if (want) trip.tripId else null
                    },
                )
            }
        }
    }
}

private fun tripTime(ms: Long?): String {
    if (ms == null || ms <= 0) return "—"
    return java.text.SimpleDateFormat("MM-dd HH:mm", java.util.Locale.getDefault()).format(java.util.Date(ms))
}

@Composable
private fun TripHistoryCard(
    trip: com.byd.lite.trip.RecentTrip,
    source: com.byd.lite.trip.RecentTripProvider,
    revision: Int,
    expanded: Boolean,
    onToggle: (Boolean) -> Unit,
) {
    SectionCard(onClick = { onToggle(!expanded) }) {
        CardTitle(
            if (trip.ongoing) "进行中 · " + tripTime(trip.startedAtMs)
            else tripTime(trip.startedAtMs) + " — " + tripTime(trip.endedAtMs).substringAfter(' ')
        )
        trip.distanceKm?.takeIf { it.isFinite() && it >= 0 }?.let {
            InfoRow("里程", String.format(java.util.Locale.getDefault(), "%.2f km", it))
        }
        trip.durationMinutes?.takeIf { it >= 0 }?.let {
            InfoRow("时长", if (it < 60) "$it 分钟" else "${it / 60} 小时 ${it % 60} 分")
        }
        trip.estimate?.let { InfoRow("耗电百分比", "${it.socDropPercentPoints}%") }
        trip.maxSpeed?.takeIf { it >= 0 }?.let { InfoRow("最高速度", "${Math.round(it)} km/h") }
        when (trip.endReason) {
            "lock" -> InfoRow("结束状态", "已锁车")
            "timeout" -> InfoRow("结束状态", "超时结束")
        }
        if (expanded && trip.tripId != null) {
            com.byd.lite.trip.RoutePreview(source, revision, trip.tripId)
        }
    }
}

