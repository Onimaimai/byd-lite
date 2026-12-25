package com.byd.lite.ui

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.byd.lite.data.CarController
import com.byd.lite.data.cloud.CloudConfigStore
import com.byd.lite.data.cloud.SourceMode
import com.byd.lite.ui.components.SectionCard
import com.byd.lite.ui.kit.KitButton
import com.byd.lite.ui.kit.KitTextField
import com.byd.lite.ui.theme.LocalAppColors
import kotlinx.coroutines.launch

/**
 * 整页登录页：云端账号未配置时替代主界面显示。
 */
@Composable
fun LoginScreen(onDone: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var config by remember { mutableStateOf(CloudConfigStore.config) }
    var tripPassword by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    val colors = LocalAppColors.current

    Column(
        Modifier
            .fillMaxSize()
            .background(colors.background)
            .statusBarsPadding()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        SectionCard {
            BasicText(
                "登录比亚迪账号",
                style = TextStyle(colors.onBackground, 22.sp, FontWeight.Bold),
            )
            Spacer(Modifier.height(6.dp))
            BasicText(
                "登录后可查看车辆状态、远程控制和预约。只需账号与密码，IMEI / imeiMD5 / 车架号将自动生成或获取。行程数据密码用于连接云端行程（账号固定 admin）。",
                style = TextStyle(colors.onBackgroundVariant, 13.sp, lineHeight = 17.sp),
            )
            Spacer(Modifier.height(16.dp))
            KitTextField(
                value = config.username,
                onValueChange = { config = config.copy(username = it) },
                label = "账号（手机号）",
            )
            Spacer(Modifier.height(10.dp))
            KitTextField(
                value = config.password,
                onValueChange = { config = config.copy(password = it) },
                label = "密码",
                password = true,
            )
            Spacer(Modifier.height(10.dp))
            KitTextField(
                value = tripPassword,
                onValueChange = { tripPassword = it },
                label = "行程数据密码（必填，用于连接云端行程数据）",
                password = true,
            )
            Spacer(Modifier.height(18.dp))
            Row(Modifier.fillMaxWidth()) {
                KitButton(
                    text = if (busy) "登录中…" else "登录",
                    enabled = !busy,
                    onClick = {
                        if (config.username.isBlank() || config.password.isBlank()) {
                            Toast.makeText(context, "请填写账号和密码", Toast.LENGTH_SHORT).show()
                            return@KitButton
                        }
                        if (tripPassword.isBlank()) {
                            Toast.makeText(context, "请填写行程数据密码", Toast.LENGTH_SHORT).show()
                            return@KitButton
                        }
                        CloudConfigStore.save(context, config)
                        config = CloudConfigStore.regenerateDeviceIdentity(context)
                        CarController.switchSource(SourceMode.Cloud)
                        busy = true
                        scope.launch {
                            val msg = CarController.testCloud()
                            if (!msg.startsWith("失败")) {
                                // 比亚迪账号登录成功后，用行程数据密码连接云端行程（admin）
                                com.byd.lite.trip.TripCloud.loginAdmin(context, scope, tripPassword) { tripOk ->
                                    Toast.makeText(
                                        context,
                                        if (tripOk) "行程云端已连接" else "行程云端连接失败，可稍后在行程页重试",
                                        Toast.LENGTH_SHORT,
                                    ).show()
                                }
                                busy = false
                                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                onDone()
                            } else {
                                busy = false
                                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}
