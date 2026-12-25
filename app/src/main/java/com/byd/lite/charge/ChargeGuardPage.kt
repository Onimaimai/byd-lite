package com.byd.lite.charge

import android.app.Activity
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.text.format.DateFormat
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.byd.lite.ui.theme.LocalAppColors
import com.byd.lite.ui.components.CardTitle
import com.byd.lite.ui.components.InfoRow
import com.byd.lite.ui.components.SectionCard
import com.byd.lite.ui.kit.KitButton
import com.byd.lite.ui.kit.KitSlider
import com.byd.lite.ui.kit.KitSwitch
import com.byd.lite.ui.kit.KitText
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

private const val PREF = "byd_lite_charge_guard"

/** 充电守护设置页：沿用应用自身（miuix）的顶栏、卡片、开关、滑杆与按钮样式。 */
@Composable
fun ChargeGuardPage(onBack: () -> Unit) {
    val ctx = LocalContext.current
    val sp = remember { ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE) }

    var enabled by remember { mutableStateOf(sp.getBoolean("enabled", false)) }
    var alertNotCharging by remember { mutableStateOf(sp.getBoolean("alert_not_charging", true)) }
    var windowOn by remember { mutableStateOf(sp.getBoolean("window_enabled", false)) }
    var startMin by remember { mutableIntStateOf(sp.getInt("window_start", 22 * 60)) }
    var endMin by remember { mutableIntStateOf(sp.getInt("window_end", 7 * 60)) }
    var staleMin by remember { mutableIntStateOf(sp.getInt("stale_min", 60)) }
    var repeatMin by remember { mutableIntStateOf(sp.getInt("repeat_min", 10)) }

    fun resetSession() {
        sp.edit().putBoolean("session", false).putLong("change_at", 0L).putLong("alert_at", 0L).apply()
    }

    fun openPicker(isStart: Boolean) {
        val cur = if (isStart) startMin else endMin
        val act = ctx as? Activity ?: return
        TimePickerDialog(act, { _, h, m ->
            val v = h * 60 + m
            if (isStart) startMin = v else endMin = v
            sp.edit().putInt(if (isStart) "window_start" else "window_end", v)
                .putBoolean("window_enabled", true).apply()
            windowOn = true
            resetSession()
            ChargeGuardReceiver.schedule(ctx)
        }, cur / 60, cur % 60, DateFormat.is24HourFormat(act)).show()
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(LocalAppColors.current.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // 顶栏：与设置页一致的「返回」胶囊 + 居中标题
        Box(
            Modifier
                .fillMaxWidth()
                .padding(start = 14.dp, end = 14.dp, top = 10.dp, bottom = 4.dp)
        ) {
            BasicText(
                "充电守护",
                modifier = Modifier.align(Alignment.Center),
                style = TextStyle(
                    color = LocalAppColors.current.onBackground,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Row(Modifier.align(Alignment.CenterStart)) {
                KitButton(onClick = onBack) { KitText("返回") }
            }
        }

        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(start = 14.dp, end = 14.dp, top = 6.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // ---- 总开关 ----
            CardTitle("守护总开关")
            SectionCard {
                ToggleRow("电量长时间不涨时响铃提醒", enabled) { on ->
                    enabled = on
                    val e = sp.edit().putBoolean("enabled", on)
                    if (on) {
                        resetSession()
                        ChargeGuardReceiver.schedule(ctx)
                    } else {
                        ChargeGuardReceiver.cancel(ctx)
                        ChargeGuard.stopRing(ctx)
                        ChargeGuard.cancelNotif(ctx)
                    }
                    e.apply()
                }
                ToggleRow("车端显示未在充电时也提醒", alertNotCharging) { on ->
                    alertNotCharging = on
                    sp.edit().putBoolean("alert_not_charging", on).apply()
                }
            }

            // ---- 时间段 ----
            CardTitle("守护时间段")
            SectionCard {
                ToggleRow("仅在指定时间段内守护", windowOn) { on ->
                    windowOn = on
                    sp.edit().putBoolean("window_enabled", on).apply()
                    resetSession()
                    if (!on) ChargeGuard.stopRing(ctx)
                    if (enabled) ChargeGuardReceiver.schedule(ctx)
                }
                InfoRow("生效时段", windowSummary(windowOn, startMin, endMin))
                InfoRow(
                    "当前状态",
                    when {
                        !windowOn -> "全天守护"
                        inWindow(startMin, endMin) -> "在时段内，正常守护"
                        else -> "不在时段内，不会响铃"
                    }
                )
                Spacer(Modifier.height(4.dp))
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(Modifier.weight(1f)) {
                        KitButton(onClick = { openPicker(true) }, modifier = Modifier.fillMaxWidth(), insideMargin = PaddingValues(horizontal = 4.dp, vertical = 12.dp)) {
                            KitText("开始 " + hhmm(startMin), fontSize = 13.sp, maxLines = 1, softWrap = false)
                        }
                    }
                    Box(Modifier.weight(1f)) {
                        KitButton(onClick = { openPicker(false) }, modifier = Modifier.fillMaxWidth(), insideMargin = PaddingValues(horizontal = 4.dp, vertical = 12.dp)) {
                            KitText("结束 " + hhmm(endMin), fontSize = 13.sp, maxLines = 1, softWrap = false)
                        }
                    }
                    Box(Modifier.weight(1f)) {
                        KitButton(onClick = {
                            windowOn = false
                            sp.edit().putBoolean("window_enabled", false).apply()
                            resetSession()
                            if (enabled) ChargeGuardReceiver.schedule(ctx)
                        }, modifier = Modifier.fillMaxWidth(), insideMargin = PaddingValues(horizontal = 4.dp, vertical = 12.dp)) {
                            KitText("全天", fontSize = 13.sp, maxLines = 1, softWrap = false)
                        }
                    }
                }
            }

            // ---- 提醒条件 ----
            CardTitle("提醒条件")
            SectionCard {
                InfoRow("电量多久未变化算异常", "$staleMin 分钟")
                KitSlider(
                    value = staleMin.toFloat(),
                    onValueChange = { v ->
                        val clamped = ((v / 5f).toInt() * 5).coerceIn(15, 180)
                        if (clamped != staleMin) {
                            staleMin = clamped
                            sp.edit().putInt("stale_min", clamped).apply()
                        }
                    },
                    valueRange = 15f..180f,
                    steps = 32
                )
                InfoRow("重复提醒间隔", "$repeatMin 分钟")
                KitSlider(
                    value = repeatMin.toFloat(),
                    onValueChange = { v ->
                        val clamped = ((v / 5f).toInt() * 5).coerceIn(5, 60)
                        if (clamped != repeatMin) {
                            repeatMin = clamped
                            sp.edit().putInt("repeat_min", clamped).apply()
                        }
                    },
                    valueRange = 5f..60f,
                    steps = 10
                )
            }

            // ---- 手动操作 ----
            CardTitle("手动操作")
            SectionCard {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(Modifier.weight(1f)) {
                        KitButton(onClick = {
                            ctx.sendBroadcast(Intent(ctx, ChargeGuardReceiver::class.java).setAction(ChargeGuard.ACTION_CHECK))
                            Toast.makeText(ctx, "已触发刷新", Toast.LENGTH_SHORT).show()
                        }, modifier = Modifier.fillMaxWidth(), insideMargin = PaddingValues(horizontal = 6.dp, vertical = 12.dp)) {
                            KitText("立即检查", fontSize = 14.sp, maxLines = 1, softWrap = false)
                        }
                    }
                    Box(Modifier.weight(1f)) {
                        KitButton(onClick = {
                            ChargeGuard.playRing(ctx)
                            ChargeGuard.postNotif(ctx, sp.getInt("soc", 0), 60 * 60_000L, true)
                        }, modifier = Modifier.fillMaxWidth(), insideMargin = PaddingValues(horizontal = 6.dp, vertical = 12.dp)) {
                            KitText("试听铃声", fontSize = 14.sp, maxLines = 1, softWrap = false)
                        }
                    }
                    Box(Modifier.weight(1f)) {
                        KitButton(onClick = {
                            ChargeGuard.stopRing(ctx)
                            ChargeGuard.cancelNotif(ctx)
                        }, modifier = Modifier.fillMaxWidth(), insideMargin = PaddingValues(horizontal = 6.dp, vertical = 12.dp)) {
                            KitText("停止铃声", fontSize = 14.sp, maxLines = 1, softWrap = false)
                        }
                    }
                }
                KitButton(onClick = {
                    ctx.startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS))
                }, modifier = Modifier.fillMaxWidth()) {
                    KitText("电池优化设置")
                }
            }

            // ---- 运行状态 ----
            CardTitle("运行状态")
            SectionCard {
                InfoRow("功能", if (sp.getBoolean("enabled", false)) "已启用" else "未启用")
                val seenAt = sp.getLong("seen_at", 0L)
                if (seenAt > 0) {
                    val charging = sp.getBoolean("charging", false)
                    InfoRow(
                        "最近数据",
                        fmt(seenAt) + "  " + sp.getInt("soc", -1) + "%  " + (if (charging) "充电中" else "未充电")
                    )
                }
                val changeAt = sp.getLong("change_at", 0L)
                if (changeAt > 0) {
                    InfoRow("计时起点", fmt(changeAt) + " · " + (System.currentTimeMillis() - changeAt) / 60_000 + " 分钟未变化")
                }
                val nextAt = sp.getLong("next_at", 0L)
                if (nextAt > 0) InfoRow("下次后台检查", fmt(nextAt))
                val alertAt = sp.getLong("alert_at", 0L)
                if (alertAt > 0) InfoRow("上次提醒", fmt(alertAt))
            }
        }
    }
}

@Composable
private fun ToggleRow(title: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable { onChecked(!checked) }
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        KitText(title, modifier = Modifier.weight(1f).padding(end = 12.dp))
        KitSwitch(checked = checked, onCheckedChange = onChecked)
    }
}

private fun hhmm(min: Int): String {
    val m = ((min % 1440) + 1440) % 1440
    return String.format(Locale.getDefault(), "%02d:%02d", m / 60, m % 60)
}

private fun fmt(t: Long): String =
    SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(Date(t))

private fun windowSummary(on: Boolean, start: Int, end: Int): String {
    if (!on) return "全天守护"
    if (start == end) return "全天守护（起止相同）"
    return "每天 " + hhmm(start) + "–" + hhmm(end) + (if (start > end) "（跨天）" else "")
}

private fun inWindow(start: Int, end: Int): Boolean {
    if (start == end) return true
    val cal = Calendar.getInstance()
    val now = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
    return if (start < end) now >= start && now < end else now >= start || now < end
}
