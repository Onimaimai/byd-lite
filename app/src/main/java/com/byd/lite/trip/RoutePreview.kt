package com.byd.lite.trip

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.byd.lite.ui.components.InfoRow
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min

data class RoutePoint(val lat: Double, val lng: Double)
private sealed class RouteState {
    object Loading : RouteState()
    object Failed : RouteState()
    data class Ready(val points: List<RoutePoint>) : RouteState()
}

@Composable
internal fun RoutePreview(source: RecentTripProvider, revision: Int, id: String) {
    val context = LocalContext.current.applicationContext
    var state by remember(source, revision, id) { mutableStateOf<RouteState>(RouteState.Loading) }
    LaunchedEffect(source, revision, id) {
        state = try { RouteState.Ready(withContext(Dispatchers.IO) { source.loadRoute(context, id) }) }
        catch (e: CancellationException) { throw e }
        catch (_: TripCloud.AuthExpired) { TripCloud.expired(context, source); RouteState.Failed }
        catch (_: Exception) { RouteState.Failed }
    }
    when (val s = state) {
        RouteState.Loading -> InfoRow("轨迹", "加载中")
        RouteState.Failed -> InfoRow("轨迹", "加载失败，请刷新行程重试")
        is RouteState.Ready -> if (s.points.size < 2) InfoRow("轨迹", "有效轨迹点不足") else {
            Canvas(Modifier.fillMaxWidth().height(160.dp)) {
                val pts = s.points
                val minLat = pts.minOf { it.lat }; val maxLat = pts.maxOf { it.lat }
                // Unwrap around the first longitude to avoid a dateline-spanning stroke.
                val base = pts.first().lng
                val xs = pts.map { var d = it.lng - base; if (d > 180) d -= 360; if (d < -180) d += 360; d }
                val cosLat = max(0.000001, cos((minLat + maxLat) * Math.PI / 360.0))
                val minX = xs.minOrNull()!!; val maxX = xs.maxOrNull()!!
                val dx = max((maxX - minX) * cosLat, 0.000001); val dy = max(maxLat - minLat, 0.000001)
                val pad = 12.dp.toPx(); val w = max(1f, size.width - 2 * pad); val h = max(1f, size.height - 2 * pad)
                val scale = min(w / dx, h / dy)
                val left = (size.width - (dx * scale).toFloat()) / 2
                val top = (size.height - (dy * scale).toFloat()) / 2
                fun at(i: Int) = Offset(left + ((xs[i] - minX) * cosLat * scale).toFloat(), top + ((maxLat - pts[i].lat) * scale).toFloat())
                val path = Path().apply { val first = at(0); moveTo(first.x, first.y); for (i in 1 until pts.size) { val p = at(i); lineTo(p.x, p.y) } }
                drawPath(path, Color(0xff4285f4), style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
                drawCircle(Color(0xff16a34a), 5.dp.toPx(), at(0))
                drawCircle(Color(0xffdc2626), 5.dp.toPx(), at(pts.lastIndex))
            }
        }
    }
}
