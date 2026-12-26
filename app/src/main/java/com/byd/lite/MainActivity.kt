package com.byd.lite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.byd.lite.data.CarController
import com.byd.lite.ui.AppRoot
import com.byd.lite.ui.theme.BydLiteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // 车机蓝牙主动回连所需的运行时权限（扫描 + 连接）
        if (android.os.Build.VERSION.SDK_INT >= 31) {
            val need = mutableListOf<String>()
            if (checkSelfPermission(android.Manifest.permission.BLUETOOTH_SCAN) != android.content.pm.PackageManager.PERMISSION_GRANTED)
                need.add(android.Manifest.permission.BLUETOOTH_SCAN)
            if (checkSelfPermission(android.Manifest.permission.BLUETOOTH_CONNECT) != android.content.pm.PackageManager.PERMISSION_GRANTED)
                need.add(android.Manifest.permission.BLUETOOTH_CONNECT)
            if (need.isNotEmpty()) requestPermissions(need.toTypedArray(), 200)
        }
        CarController.ensureInit(this)
        val open = intent?.getStringExtra("open")
        setContent {
            BydLiteTheme {
                AppRoot(open)
            }
        }
    }
}
