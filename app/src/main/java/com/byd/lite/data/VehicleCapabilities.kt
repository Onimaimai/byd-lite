package com.byd.lite.data

/**
 * 车型能力位，决定快捷控制里哪些指令的按钮可见。
 */
data class VehicleCapabilities(
    val supportsWingDoor: Boolean = true,
    val supportsChargePort: Boolean = true,
    val supportsFrontHatch: Boolean = true,
    val supportsSeat: Boolean = true,
    val supportsFridge: Boolean = false,
) {
    fun supports(command: ControlCommand): Boolean = when (command.group) {
        ControlGroup.WING -> supportsWingDoor
        ControlGroup.CHARGE -> supportsChargePort
        ControlGroup.HATCH -> supportsFrontHatch
        ControlGroup.CLIMATE -> if (command == ControlCommand.SEAT_HEAT || command == ControlCommand.SEAT_VENT) {
            supportsSeat
        } else {
            true
        }
        else -> true
    }

    companion object {
        val Default = VehicleCapabilities()
    }
}
