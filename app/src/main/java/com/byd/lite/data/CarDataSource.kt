package com.byd.lite.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONObject

/**
 * 数据源接口：状态流 + 刷新 + 指令发送。
 */
interface CarDataSource {
    val capabilities: VehicleCapabilities
    val state: StateFlow<VehicleState>

    suspend fun refresh()

    suspend fun send(command: ControlCommand, params: JSONObject?): ControlResult
}

/**
 * 抽象基类：持有一个可变状态流并对外暴露只读视图。
 */
abstract class BaseCarDataSource(initial: VehicleState) : CarDataSource {
    protected val mutable = MutableStateFlow(initial)
    override val state: StateFlow<VehicleState> = mutable.asStateFlow()
    override val capabilities: VehicleCapabilities = VehicleCapabilities.Default
}
