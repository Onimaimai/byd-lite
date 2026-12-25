package com.byd.lite.charge

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.compose.ui.platform.LocalLifecycleOwner
import com.byd.lite.ui.theme.LocalAppColors
import com.byd.lite.ui.components.CardTitle
import com.byd.lite.ui.components.SectionCard

/**
 * 把「充电守护」入口插入应用内「设置」页（顶部数据源开关之后）。
 * 与设置页其它条目一致：SectionCard 卡片 + 标题 + 摘要 + 右箭头，点击打开 ChargeGuardSettingsActivity。
 */
fun registerChargeGuardItem(scope: LazyListScope) {
    scope.item(key = "charge_guard_entry") { ChargeGuardEntryCard() }
}

@Composable
private fun ChargeGuardEntryCard() {
    val ctx = LocalContext.current
    var summary by remember { mutableStateOf(ChargeGuardRowView.describe(ctx)) }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) summary = ChargeGuardRowView.describe(ctx)
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    SectionCard {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    val intent = Intent().setClassName(ctx, "com.byd.lite.charge.ChargeGuardSettingsActivity")
                    if (ctx !is Activity) intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    ctx.startActivity(intent)
                },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CardTitle("充电守护", modifier = Modifier.weight(1f))
            BasicText(
                "›",
                modifier = Modifier.padding(start = 8.dp),
                style = TextStyle(color = LocalAppColors.current.onBackgroundVariant, fontSize = 22.sp)
            )
        }
        BasicText(
            summary,
            modifier = Modifier.padding(top = 4.dp),
            style = TextStyle(color = LocalAppColors.current.onBackgroundVariant, fontSize = 13.sp)
        )
    }
}

/** 设置页「充电守护」的状态摘要（与 ChargeGuard 保持一致）。 */
object ChargeGuardRowView {
    private const val PREF = "byd_lite_charge_guard"

    fun describe(ctx: Context): String {
        val sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        if (!sp.getBoolean("enabled", false)) return "未启用 · 电量长时间不涨时响铃提醒"
        if (!sp.getBoolean("window_enabled", false)) return "已启用 · 全天守护"
        val s = sp.getInt("window_start", 22 * 60)
        val e = sp.getInt("window_end", 7 * 60)
        val cross = if (s > e) "（跨天）" else ""
        return "已启用 · 每天 " + hhmm(s) + "–" + hhmm(e) + cross
    }

    private fun hhmm(min: Int): String {
        val m = ((min % 1440) + 1440) % 1440
        return String.format("%02d:%02d", m / 60, m % 60)
    }
}
