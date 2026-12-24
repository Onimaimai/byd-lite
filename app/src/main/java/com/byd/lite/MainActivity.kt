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
        CarController.ensureInit(this)
        val open = intent?.getStringExtra("open")
        setContent {
            BydLiteTheme {
                AppRoot(open)
            }
        }
    }
}
