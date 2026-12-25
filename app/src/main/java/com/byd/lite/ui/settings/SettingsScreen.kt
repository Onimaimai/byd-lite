package com.byd.lite.ui.settings

import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.byd.lite.data.CarController
import com.byd.lite.data.cloud.CloudConfig
import com.byd.lite.data.cloud.CloudConfigStore
import com.byd.lite.data.cloud.SourceMode
import com.byd.lite.range.registerRangeSettings
import com.byd.lite.charge.registerChargeGuardItem
import com.byd.lite.ui.components.CardTitle
import com.byd.lite.ui.components.InfoRow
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
fun SettingsScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val mode by CarController.mode.collectAsState()
    var config by remember { mutableStateOf(CloudConfigStore.config) }
    var style by remember { mutableStateOf(StyleStore.load(context)) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 10.dp, bottom = 130.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "account") {
            SectionCard {
                CardTitle("云端账号")
                InfoRow("账号", config.username.ifBlank { "未设置" })
                InfoRow("VIN", config.vin.ifBlank { "自动匹配" })
                Spacer(Modifier.height(6.dp))
                // 已登录：隐藏账号/密码输入，提供重新登录与退出登录
                var reloginMode by remember { mutableStateOf(false) }
                val loggedIn = config.username.isNotBlank()
                Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (!loggedIn || reloginMode) {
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
                        Row(Modifier.fillMaxWidth()) {
                            KitButton(
                                text = if (reloginMode) "重新连接" else "保存并连接云端",
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    if (config.username.isBlank() || config.password.isBlank()) {
                                        Toast.makeText(context, "请填写账号和密码", Toast.LENGTH_SHORT).show()
                                        return@KitButton
                                    }
                                    CloudConfigStore.save(context, config)
                                    config = CloudConfigStore.regenerateDeviceIdentity(context)
                                    CarController.switchSource(SourceMode.Cloud)
                                    reloginMode = false
                                    Toast.makeText(context, "已切换到云端数据源，下拉首页测试连接", Toast.LENGTH_SHORT).show()
                                },
                            )
                            if (reloginMode) {
                                Spacer(Modifier.padding(2.dp))
                                KitButton(
                                    text = "取消",
                                    modifier = Modifier.weight(1f),
                                    onClick = {
                                        config = CloudConfigStore.config
                                        reloginMode = false
                                    },
                                )
                            }
                        }
                    } else {
                        Row(Modifier.fillMaxWidth()) {
                            KitButton(
                                text = "重新登录",
                                modifier = Modifier.weight(1f),
                                onClick = { reloginMode = true },
                            )
                            Spacer(Modifier.padding(2.dp))
                            KitButton(
                                text = "退出登录",
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    val cleared = CloudConfigStore.config.copy(username = "", password = "")
                                    CloudConfigStore.save(context, cleared)
                                    CloudConfigStore.clearSession(context)
                                    config = CloudConfigStore.config
                                    Toast.makeText(context, "已退出登录", Toast.LENGTH_SHORT).show()
                                },
                            )
                        }
                    }
                }
            }
        }

        item(key = "source") {
            SectionCard {
                CardTitle("数据源")
                InfoRow("当前", if (mode == SourceMode.Cloud) "云端（真实车辆）" else "Mock（演示数据）")
                Row(
                    Modifier.fillMaxWidth().padding(top = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    KitButton(
                        text = if (mode == SourceMode.Cloud) "云端（当前）" else "切换到云端",
                        onClick = { CarController.switchSource(SourceMode.Cloud) },
                        modifier = Modifier.weight(1f),
                    )
                    KitButton(
                        text = if (mode == SourceMode.Mock) "Mock（当前）" else "切换到 Mock",
                        onClick = { CarController.switchSource(SourceMode.Mock) },
                        modifier = Modifier.weight(1f),
                    )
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
                        text = "间隔 +5s",
                        onClick = {
                            config = config.copy(pollIntervalSec = (config.pollIntervalSec + 5).coerceIn(1, 3600))
                            CloudConfigStore.save(context, config)
                            CarController.applyPollingConfig()
                        },
                        modifier = Modifier.weight(1f),
                    )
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
                InfoRow("版本", "2.0.0")
                InfoRow("数据源模式", mode.name)
            }
        }
    }
}
