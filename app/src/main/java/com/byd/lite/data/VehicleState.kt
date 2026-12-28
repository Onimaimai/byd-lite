package com.byd.lite.data

/**
 * 四门开关状态。
 */
data class DoorState(
    val frontLeft: Boolean = false,
    val frontRight: Boolean = false,
    val rearLeft: Boolean = false,
    val rearRight: Boolean = false,
) {
    val anyOpen: Boolean
        get() = frontLeft || frontRight || rearLeft || rearRight

    val openCount: Int
        get() = listOf(frontLeft, frontRight, rearLeft, rearRight).count { it }
}

/**
 * 车辆状态不可变快照（29 字段，字段顺序即 copy/component 顺序，勿调整）。
 */
data class VehicleState(
    val modelName: String = "汉 EV 四驱旗舰型",
    val plate: String = "粤B·D12345",
    val imageUrl: String = "",
    val vin: String = "LGXCE6CB0N0000001",
    val online: Boolean = true,
    val locked: Boolean = true,
    val doors: DoorState = DoorState(),
    val windowsOpen: Boolean = false,
    val trunkOpen: Boolean = false,
    val skyWindowOpen: Boolean = false,
    val batteryPercent: Int = 82,
    val rangeKm: Int = 512,
    val charging: Boolean = false,
    val chargePowerKw: Double = 0.0,
    /** 充电剩余分钟（remainingHours*60+remainingMinutes，云端字段；-1 = 无效/未上报） */
    val chargeRemainMin: Int = -1,
    /** 电源档位（云端 powerGear：3=上电、1=熄火、0=关闭；-1 = 未上报） */
    val powerGear: Int = -1,
    val acOn: Boolean = false,
    val acTempC: Double = 24.0,
    val cycleMode: Int = 0,
    val insideTempC: Double = 27.0,
    val outsideTempC: Double = 21.0,
    val tirePressureOk: Boolean = true,
    val tireFl: Double = 0.0,
    val tireFr: Double = 0.0,
    val tireRl: Double = 0.0,
    val tireRr: Double = 0.0,
    val odometerKm: Int = 12345,
    /** 车速 km/h（云端 speed；-1 未上报） */
    val speedKmh: Int = -1,
    /** OK 灯/车辆就绪（云端 okLight：1=可挂挡就绪=上电，0=熄火） */
    val okLight: Boolean = false,
    /** 车端自报的最近平均电耗（kWh/100km，云端口径约等于最近 50km），null 表示未知。 */
    val avgConsumptionKwh: Double? = null,
    val location: String = "深圳市坪山区比亚迪总部",
    val lat: Double = 0.0,
    val lon: Double = 0.0,
    val updatedAt: Long = System.currentTimeMillis(),
) {
    /** 四门全关的便捷属性（原版用于首页头部文案）。 */
    val doorsClosed: Boolean
        get() = !doors.anyOpen
}
