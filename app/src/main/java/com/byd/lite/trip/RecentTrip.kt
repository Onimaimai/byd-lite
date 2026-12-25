package com.byd.lite.trip

import android.content.Context
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.byd.lite.ui.kit.KitButton
import com.byd.lite.ui.kit.KitText
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.byd.lite.ui.components.CardTitle
import com.byd.lite.ui.components.InfoRow
import com.byd.lite.ui.components.SectionCard
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Values normalized by the adapter; timestamps are epoch milliseconds. null means unknown. */
data class RecentTrip(
    val startedAtMs: Long? = null,
    val endedAtMs: Long? = null,
    val distanceKm: Double? = null,
    val durationMinutes: Int? = null,
    val energyKwh: Double? = null,
    val startLabel: String? = null,
    val endLabel: String? = null,
    val vehicle: String? = null,
    val vehicleVin: String? = null,
    val batteryCurve: String? = null,
    val estimate: RangeEstimator.Result? = null,
    val avgKwhPer100Km: Double? = null,
    val estimatedRemainingKm: Double? = null,
    val currentSoc: Int? = null,
    val ongoing: Boolean = false,
    val endReason: String? = null,
    val maxSpeed: Double? = null,
    val pointCount: Int? = null,
    val tripId: String? = null
)

/** Read-only adapter: return null only for a successful query with no trips.
 * Throw on auth/network/parse failure. Called on IO dispatcher; never send control commands.
 * Adapter owns account/vehicle selection and must use the app's existing session, not hardcoded credentials.
 */
interface RecentTripProvider {
    suspend fun loadLatest(context: Context): RecentTrip?
    /** 多段行程：按出发时间降序返回至多 limit 条；默认仅取最近一条。 */
    suspend fun loadTrips(context: Context, limit: Int): List<RecentTrip> =
        listOfNotNull(loadLatest(context))
    suspend fun loadRoute(context: Context, tripId: String): List<RoutePoint> = emptyList()
}

/** Install/clear on the main thread when session or selected vehicle changes. */
object RecentTripSource {
    internal var provider by mutableStateOf<RecentTripProvider?>(null)
        private set
    internal var revision by mutableStateOf(0)
        private set

    @JvmStatic fun install(provider: RecentTripProvider?) {
        this.provider = provider
        revision++
    }
    /** Invalidate after a vehicle/session change or when an explicit refresh is needed. */
    @JvmStatic fun refresh() { revision++ }
}

private sealed class TripUi {
    object Unavailable : TripUi()
    object Loading : TripUi()
    object Empty : TripUi()
    object Failed : TripUi()
    data class Ready(val trip: RecentTrip) : TripUi()
}

fun registerRecentTripItem(scope: LazyListScope) {
    scope.item(key = "recent_trip_card") { RecentTripCard() }
}

@Composable
private fun RecentTripCard() {
    val activityContext = LocalContext.current
    val context = activityContext.applicationContext
    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) { TripCloud.restore(context) }
    val source = RecentTripSource.provider
    val revision = RecentTripSource.revision
    // Keying the state also prevents displaying another vehicle's old trip on source changes.
    var ui by remember(source, revision) {
        mutableStateOf<TripUi>(if (source == null) TripUi.Unavailable else TripUi.Loading)
    }
    LaunchedEffect(source, revision) {
        if (source != null) {
            ui = TripUi.Loading
            ui = try {
                val trip = withContext(Dispatchers.IO) { source.loadLatest(context) }
                if (trip == null) TripUi.Empty else TripUi.Ready(trip)
            } catch (e: CancellationException) {
                throw e
            } catch (_: TripCloud.AuthExpired) {
                TripCloud.expired(context, source)
                TripUi.Unavailable
            } catch (_: Exception) {
                TripUi.Failed
            }
        }
    }
    SectionCard {
        CardTitle("最近行程")
        TripCloud.sessionMessage?.let { InfoRow("提示", it) }
        when (val state = ui) {
            TripUi.Unavailable -> InfoRow("状态", "请登录行程云端")
            TripUi.Loading -> InfoRow("状态", "正在加载")
            TripUi.Empty -> InfoRow("状态", "暂无行程")
            TripUi.Failed -> InfoRow("状态", "加载失败，请刷新或重新登录")
            is TripUi.Ready -> {
                val t = state.trip
                var now by remember(t) { mutableStateOf(System.currentTimeMillis()) }
                LaunchedEffect(t) {
                    while (t.ongoing) { delay(30_000); now = System.currentTimeMillis() }
                }
                t.startedAtMs?.takeIf { it > 0 }?.let { InfoRow("出发时间", time(it)) }
                if (t.ongoing) InfoRow("行程状态", "进行中")
                else {
                    t.endedAtMs?.takeIf { it > 0 }?.let { InfoRow("结束时间", time(it)) }
                    when (t.endReason) {
                        "lock" -> InfoRow("结束状态", "已锁车")
                        "timeout" -> InfoRow("结束状态", "超时结束")
                    }
                }
                val duration = if (t.ongoing && t.startedAtMs != null && now >= t.startedAtMs)
                    ((now - t.startedAtMs) / 60000).coerceAtMost(Int.MAX_VALUE.toLong()).toInt()
                    else t.durationMinutes
                duration?.takeIf { it >= 0 }?.let {
                    InfoRow("时长", if (it < 60) "${it} 分钟" else "${it / 60} 小时 ${it % 60} 分")
                }
                t.distanceKm?.takeIf { it.isFinite() && it >= 0 }?.let { InfoRow("里程", String.format(Locale.getDefault(), "%.2f km", it)) }
                val e = t.estimate
                val avg = t.avgKwhPer100Km
                if (e != null) {
                    InfoRow("耗电百分比", "${e.socDropPercentPoints}%")
                    val remaining = t.estimatedRemainingKm
                    val soc = t.currentSoc
                    if (remaining != null && remaining > 0 && soc != null) {
                        InfoRow("预计剩余里程", String.format(Locale.getDefault(), "%.0f km", remaining))
                    } else {
                        InfoRow("预计剩余里程", "—")
                    }
                } else {
                    InfoRow("耗电百分比", "—")
                    InfoRow("预计剩余里程", "—")
                }
                InfoRow("50km平均电耗", if (avg != null) String.format(Locale.getDefault(), "%.1f kWh/100km", avg) else "—")
                t.maxSpeed?.takeIf { it.isFinite() && it >= 0 }?.let { InfoRow("最高速度", "${Math.round(it)} km/h") }
                if (t.startedAtMs == null && t.endedAtMs == null && t.distanceKm == null && t.pointCount == null)
                    InfoRow("状态", "行程详情不可用")
                if (source != null && t.tripId != null) RoutePreview(source, revision, t.tripId)
            }
        }
        // Keep actions in the card's normal flow: use a spaced row when both labels fit,
        // otherwise stack full-width controls so large font scales never collide or clip.
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val compact = maxWidth >= 380.dp
            if (source == null) {
                KitButton(onClick = { TripCloud.loginDialog(activityContext, scope) }) { KitText("登录行程云端") }
            } else if (compact) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    KitButton(onClick = { RecentTripSource.refresh() }, modifier = Modifier.weight(1f)) { KitText("刷新行程") }
                    KitButton(onClick = { TripCloud.logout(context) }, modifier = Modifier.weight(1f)) { KitText("退出行程云端") }
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    KitButton(onClick = { RecentTripSource.refresh() }, modifier = Modifier.fillMaxWidth()) { KitText("刷新行程") }
                    KitButton(onClick = { TripCloud.logout(context) }, modifier = Modifier.fillMaxWidth()) { KitText("退出行程云端") }
                }
            }
        }
    }
}

private fun time(ms: Long): String = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date(ms))
