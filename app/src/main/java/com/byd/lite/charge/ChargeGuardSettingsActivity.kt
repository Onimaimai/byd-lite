package com.byd.lite.charge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.byd.lite.ui.theme.BydLiteTheme

/** 充电守护设置页：从应用内「设置」进入，界面用应用自带的 miuix 风格实现。 */
class ChargeGuardSettingsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BydLiteTheme {
                ChargeGuardPage(onBack = { finish() })
            }
        }
    }
}
