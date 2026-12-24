package com.byd.lite.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.platform.LocalContext
import com.byd.lite.data.CarController
import com.byd.lite.data.cloud.CloudConfig
import com.byd.lite.data.cloud.CloudConfigStore
import com.byd.lite.data.cloud.SourceMode
import com.byd.lite.ui.components.SectionCard
import com.byd.lite.ui.kit.KitButton
import com.byd.lite.ui.kit.KitTextField
import com.byd.lite.ui.theme.LocalAppColors
import kotlinx.coroutines.launch

/**
 * 首启登录弹窗：登录比亚迪账号（逻辑与 v1.x 一致）。
 */
@Composable
fun FirstLaunchLoginDialog(onDismiss: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var config by remember { mutableStateOf(CloudConfigStore.config) }
    var busy by remember { mutableStateOf(false) }
    val colors = LocalAppColors.current

    Dialog(onDismissRequest = { if (!busy) onDismiss() }) {
        SectionCard {
            BasicText(
                "登录比亚迪账号",
                style = TextStyle(colors.onBackground, 18.sp, FontWeight.Bold),
            )
            Spacer(Modifier.height(6.dp))
            BasicText(
                "只需账号与密码，IMEI / imeiMD5 / 车架号将自动生成或获取",
                style = TextStyle(colors.onBackgroundVariant, 12.sp),
            )
            Spacer(Modifier.height(14.dp))
            KitTextField(
                value = config.username,
                onValueChange = { config = config.copy(username = it) },
                placeholder = "账号（手机号）",
                singleLine = true,
            )
            Spacer(Modifier.height(10.dp))
            KitTextField(
                value = config.password,
                onValueChange = { config = config.copy(password = it) },
                placeholder = "密码",
                singleLine = true,
                visualTransformation = { PasswordVisualTransformation() },
            )
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth()) {
                KitButton(
                    text = if (busy) "登录中…" else "登录",
                    enabled = !busy,
                    onClick = {
                        if (config.username.isBlank() || config.password.isBlank()) {
                            Toast.makeText(context, "请填写账号和密码", Toast.LENGTH_SHORT).show()
                            return@KitButton
                        }
                        CloudConfigStore.save(context, config)
                        config = CloudConfigStore.regenerateDeviceIdentity(context)
                        CarController.switchSource(SourceMode.Cloud)
                        busy = true
                        scope.launch {
                            val msg = CarController.testCloud()
                            busy = false
                            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                            if (!msg.startsWith("失败")) onDismiss()
                        }
                    },
                    modifier = Modifier.weight(1f),
                )
                Spacer(Modifier.padding(4.dp))
                KitButton(
                    text = "稍后",
                    enabled = !busy,
                    onClick = { onDismiss() },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}
