package com.byd.lite.range
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.runtime.mutableIntStateOf

/**
 * 续航学习数据版本号：重置学习数据 / 手动容量等不伴随车辆状态变化的操作后 bump，
 * 驱动首页续航显示重算（否则 remember(rangeKm, vin) 的缓存不会失效）。
 */
object RangeLearn {
    var revision by mutableIntStateOf(0)
        private set

    fun bump() { revision++ }
}
