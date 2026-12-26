package com.byd.lite.ui.settings

import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.ui.Alignment
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.height
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsets.Companion.navigationBars
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.byd.lite.data.CarBluetoothLinker
import com.byd.lite.data.CarController
import com.byd.lite.data.cloud.CloudConfig
import com.byd.lite.data.cloud.CloudConfigStore
import com.byd.lite.data.cloud.SourceMode
import com.byd.lite.range.registerRangeSettings
import com.byd.lite.charge.registerChargeGuardItem
import com.byd.lite.ui.components.CardTitle
import com.byd.lite.ui.components.InfoRow
import com.byd.lite.ui.components.Label
import com.byd.lite.ui.theme.LocalAppColors
import com.byd.lite.ui.components.SectionCard
import com.byd.lite.ui.kit.KitButton
import com.byd.lite.ui.kit.KitTextField
import com.byd.lite.ui.theme.LocalUiStyle
import com.byd.lite.ui.theme.StyleStore
import com.byd.lite.ui.theme.UiStyle
import kotlinx.coroutines.launch

/**
 * 2.0 设置页：账号登录、数据源、轮询、动态续航、充电守护、UI 风格切换。
 */
@Composable
fun SettingsScreen(onLoggedOut: () -> Unit = {}) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val mode by CarController.mode.collectAsState()
    var config by remember { mutableStateOf(CloudConfigStore.config) }
    var showPollSlider by remember { mutableStateOf(false) }
    var style by remember { mutableStateOf(StyleStore.load(context)) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 10.dp, bottom = 78.dp + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "account") {
            SectionCard {
                CardTitle("云端账号")
                InfoRow("账号", config.username.ifBlank { "未设置" })
                InfoRow("VIN", config.vin.ifBlank { "自动匹配" })
                Spacer(Modifier.height(6.dp))
                // 已登录：隐藏账号/密码输入；重新连接直接用保存的凭据重试
                val loggedIn = config.username.isNotBlank()
                var busy by remember { mutableStateOf(false) }
                Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (!loggedIn) {
                        KitTextField(
                            value = config.username,
                            onValueChange = { config = config.copy(username = it) },
                            label = "账号（手机号）",
                        )
                        KitTextField(
                            value = config.password,
                            onValueChange = { config = config.copy(password = it) },
                            label = "密码",
                            password = true,
                        )
                        KitButton(
                            text = "保存并连接云端",
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                if (config.username.isBlank() || config.password.isBlank()) {
                                    Toast.makeText(context, "请填写账号和密码", Toast.LENGTH_SHORT).show()
                                    return@KitButton
                                }
                                CloudConfigStore.save(context, config)
                                config = CloudConfigStore.regenerateDeviceIdentity(context)
                                CarController.switchSource(SourceMode.Cloud)
                                Toast.makeText(context, "已切换到云端数据源，下拉首页测试连接", Toast.LENGTH_SHORT).show()
                            },
                        )
                    } else {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            KitButton(
                                text = if (busy) "连接中…" else "重新连接",
                                enabled = !busy,
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    busy = true
                                    CarController.switchSource(SourceMode.Cloud)
                                    scope.launch {
                                        val msg = CarController.testCloud()
                                        busy = false
                                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                    }
                                },
                            )
                            KitButton(
                                text = "退出登录",
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    // 保留账号预填，只清密码与会话，回到登录页
                                    val cleared = CloudConfigStore.config.copy(password = "")
                                    CloudConfigStore.save(context, cleared)
                                    CloudConfigStore.clearSession(context)
                                    Toast.makeText(context, "已退出登录", Toast.LENGTH_SHORT).show()
                                    onLoggedOut()
                                },
                            )
                        }
                    }
                }
            }
        }

        item(key = "polling") {
            SectionCard {
                CardTitle("轮询设置")
                InfoRow("自动轮询", if (config.pollEnabled) "开启" else "关闭")
                InfoRow("轮询间隔", "${config.pollIntervalSec.coerceIn(1, 3600)} 秒")
                Row(
                    Modifier.fillMaxWidth().padding(top = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    KitButton(
                        text = if (config.pollEnabled) "关闭轮询" else "开启轮询",
                        onClick = {
                            config = config.copy(pollEnabled = !config.pollEnabled)
                            CloudConfigStore.save(context, config)
                            CarController.applyPollingConfig()
                        },
                        modifier = Modifier.weight(1f),
                    )
                    KitButton(
                        text = "每 ${config.pollIntervalSec} 秒",
                        onClick = { showPollSlider = true },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        item(key = "car_bluetooth") {
            SectionCard {
                CardTitle("车机蓝牙")
                InfoRow("回连目标", CarBluetoothLinker.targetName(context).ifBlank { "未设置（不启用）" })
                var btListOpen by remember { mutableStateOf(false) }
                KitButton(
                    text = if (btListOpen) "收起设备列表" else "选择设备",
                    onClick = { btListOpen = !btListOpen },
                    modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                )
                if (btListOpen) {
                    Spacer(Modifier.height(6.dp))
                    val bonded = remember { mutableStateOf(listOf<Pair<String, String>>()) }
                    LaunchedEffect(Unit) {
                        try {
                            val adapter = android.bluetooth.BluetoothAdapter.getDefaultAdapter()
                            if (adapter != null && adapter.isEnabled) {
                                bonded.value = adapter.bondedDevices.map { it.address to (it.name ?: it.address) }.sortedBy { it.second }
                            }
                        } catch (_: Throwable) {
                        }
                    }
                    if (bonded.value.isEmpty()) {
                        InfoRow("已配对设备", "无（请开启手机蓝牙后重试）")
                    } else {
                        val current = CarBluetoothLinker.targetMac(context)
                        val options = listOf("不启用" to "") + bonded.value
                        options.forEach { (mac, name) ->
                            val selected = mac == current
                            KitButton(
                                text = (if (selected) "✓ " else "") + name,
                                onClick = {
                                    CarBluetoothLinker.setTarget(context, mac, name)
                                    btListOpen = false
                                },
                                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                            )
                        }
                    }
                }
            }
        }

        item(key = "ui_style") {
            SectionCard {
                CardTitle("界面风格")
                InfoRow("当前风格", style.label)
                Row(
                    Modifier.fillMaxWidth().padding(top = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    UiStyle.entries.forEach { s ->
                        KitButton(
                            text = s.name,
                            onClick = {
                                style = s
                                StyleStore.save(context, s)
                                Toast.makeText(context, "已切换到 ${s.label}，重启应用后完全生效", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }

        registerRangeSettings(this)
        registerChargeGuardItem(this)

        item(key = "about") {
            SectionCard {
                CardTitle("关于")
                InfoRow("版本", try {
    context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "?"
} catch (_: Exception) { "?" })
                InfoRow("数据源模式", mode.name)
            }
        }
    }

    if (showPollSlider) {
        PollIntervalDialog(
            current = config.pollIntervalSec,
            onDismiss = { showPollSlider = false },
            onSet = { sec ->
                config = config.copy(pollIntervalSec = sec)
                CloudConfigStore.save(context, config)
                CarController.applyPollingConfig()
                showPollSlider = false
            },
        )
    }
}


/** 轮询间隔滑块弹窗：5-300 秒，5 秒一档吸附。 */
@Composable
private fun PollIntervalDialog(
    current: Int,
    onDismiss: () -> Unit,
    onSet: (Int) -> Unit,
) {
    var value by remember { mutableStateOf(current.coerceIn(5, 300)) }
    val trackColor = LocalAppColors.current.onBackgroundVariant
    val activeColor = LocalAppColors.current.primary

    fun snapFromX(x: Float, width: Float): Int {
        if (width <= 0f) return value
        val ratio = (x / width).coerceIn(0f, 1f)
        val secs = (5 + ratio * 295).toInt()
        return ((secs + 2) / 5 * 5).coerceIn(5, 300)
    }

    androidx.compose.ui.window.Dialog(onDismissRequest = onDismiss) {
        SectionCard {
            CardTitle("轮询间隔")
            Spacer(Modifier.height(6.dp))
            Label("$value 秒", LocalAppColors.current.onBackground, 18, true)
            Spacer(Modifier.height(10.dp))
            BoxWithConstraints(
                Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .pointerInput(Unit) {
                        detectTapGestures { offset ->
                            value = snapFromX(offset.x, size.width.toFloat())
                        }
                    }
                    .pointerInput(Unit) {
                        detectDragGestures { change, _ ->
                            value = snapFromX(change.position.x, size.width.toFloat())
                        }
                    },
            ) {
                val w = maxWidth
                Canvas(Modifier.fillMaxWidth().height(44.dp)) {
                    val y = size.height / 2
                    val trackY = y - 1.dp.toPx()
                    drawLine(trackColor, Offset(0f, trackY), Offset(size.width, trackY), strokeWidth = 2.dp.toPx())
                    // 已选部分
                    val ratio = (value - 5f) / 295f
                    val activeEnd = size.width * ratio
                    drawLine(activeColor, Offset(0f, trackY), Offset(activeEnd, trackY), strokeWidth = 4.dp.toPx())
                    // 圆点
                    drawCircle(activeColor, radius = 9.dp.toPx(), center = Offset(activeEnd, trackY))
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Label("5s", LocalAppColors.current.onBackgroundVariant, 11)
                Label("150s", LocalAppColors.current.onBackgroundVariant, 11)
                Label("300s", LocalAppColors.current.onBackgroundVariant, 11)
            }
            Spacer(Modifier.height(10.dp))
            KitButton(
                text = "确定",
                onClick = { onSet(value) },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
