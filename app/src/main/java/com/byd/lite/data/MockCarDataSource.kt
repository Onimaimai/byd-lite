package com.byd.lite.data

import kotlinx.coroutines.delay
import org.json.JSONObject
import kotlin.random.Random

/**
 * Mock 假数据源：无车/无账号演示用。
 */
class MockCarDataSource(initial: VehicleState) : BaseCarDataSource(initial) {

    override suspend fun refresh() {
        delay(600)
        val s = mutable.value
        val charging = s.charging
        val battery = if (charging) (s.batteryPercent + 1).coerceAtMost(100) else s.batteryPercent
        mutable.value = s.copy(
            batteryPercent = battery,
            rangeKm = (battery * 6.24).toInt(),
            charging = charging,
            chargePowerKw = if (charging) 60.0 + Random.nextDouble(-5.0, 5.0) else 0.0,
            insideTempC = if (s.acOn) s.acTempC + 0.3 else s.insideTempC,
            updatedAt = System.currentTimeMillis(),
        )
    }

    override suspend fun send(command: ControlCommand, params: JSONObject?): ControlResult {
        delay(700)
        val s = mutable.value
        val next = when (command) {
            ControlCommand.LOCK -> s.copy(locked = true)
            ControlCommand.UNLOCK -> s.copy(locked = false)
            ControlCommand.AC_ON -> s.copy(acOn = true)
            ControlCommand.AC_OFF, ControlCommand.SHUTDOWN -> s.copy(acOn = false)
            ControlCommand.WINDOW_CLOSE -> s.copy(windowsOpen = false)
            ControlCommand.WINDOW_OPEN -> s.copy(windowsOpen = true)
            ControlCommand.SKY_VENT -> s.copy(skyWindowOpen = true)
            ControlCommand.TRUNK_OPEN -> s.copy(trunkOpen = true)
            ControlCommand.TRUNK_CLOSE -> s.copy(trunkOpen = false)
            // 座椅加热/通风、电池预热、充电口、蝶翼门、前舱盖、闪灯、寻车：不改本地状态
            else -> s
        }
        mutable.value = next.copy(updatedAt = System.currentTimeMillis())
        return ControlResult.Success(command.label + " 已完成")
    }

    fun setAcTemp(temp: Double) {
        mutable.value = mutable.value.copy(acTempC = temp, updatedAt = System.currentTimeMillis())
    }
}
