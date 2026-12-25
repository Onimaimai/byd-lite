package com.byd.lite.data

/**
 * 指令分组。
 */
enum class ControlGroup(val label: String) {
    LOCKING("车锁"),
    CLIMATE("空调"),
    WINDOW("车窗"),
    TRUNK("后备箱"),
    CHARGE("充电口"),
    WING("蝶翼门"),
    HATCH("前舱盖"),
    POWER("动力"),
    FIND("寻车"),
}

/**
 * 23 条车控指令。id 与 type 字符串被外部调用方（小组件 / 磁贴 / RemoteControlProvider）依赖，不可改动。
 */
enum class ControlCommand(
    val id: String,
    val type: String,
    val label: String,
    val group: ControlGroup,
) {
    LOCK("1002", "LOCKDOOR", "车门上锁", ControlGroup.LOCKING),
    UNLOCK("1001", "OPENDOOR", "车门解锁", ControlGroup.LOCKING),
    AC_ON("1003", "OPENAIR", "开启空调", ControlGroup.CLIMATE),
    AC_OFF("1030", "CLOSEAIR", "关闭空调", ControlGroup.CLIMATE),
    SEAT_HEAT("1013", "VENTILATIONHEATING", "座椅加热", ControlGroup.CLIMATE),
    SEAT_VENT("1012", "VENTILATIONHEATING", "座椅通风", ControlGroup.CLIMATE),
    WARM_BATTERY("1027", "WARMBATTERY", "电池预热", ControlGroup.CLIMATE),
    WINDOW_CLOSE("1007", "CLOSEWINDOW", "关闭车窗", ControlGroup.WINDOW),
    WINDOW_OPEN("1028", "DOWNWINDOW", "开启车窗", ControlGroup.WINDOW),
    SKY_VENT("1029", "OPENAIR", "天窗透气", ControlGroup.WINDOW),
    TRUNK_OPEN("1019", "OPENTRUNK", "开后备箱", ControlGroup.TRUNK),
    TRUNK_CLOSE("1020", "CLOSETRUNK", "关后备箱", ControlGroup.TRUNK),
    CHARGE_L_OPEN("1031", "CHARGINGCOVER", "开左充电口", ControlGroup.CHARGE),
    CHARGE_L_CLOSE("1032", "CHARGINGCOVER", "关左充电口", ControlGroup.CHARGE),
    CHARGE_R_OPEN("1033", "CHARGINGCOVER", "开右充电口", ControlGroup.CHARGE),
    CHARGE_R_CLOSE("1034", "CHARGINGCOVER", "关右充电口", ControlGroup.CHARGE),
    WING_OPEN("1043", "BUTTERFLY_WING_DOOR", "开蝶翼门", ControlGroup.WING),
    WING_CLOSE("1044", "BUTTERFLY_WING_DOOR", "关蝶翼门", ControlGroup.WING),
    FRONT_HATCH_OPEN("1041", "FRONTHATCH", "开前舱盖", ControlGroup.HATCH),
    FRONT_HATCH_CLOSE("1042", "FRONTHATCH", "关前舱盖", ControlGroup.HATCH),
    SHUTDOWN("1009", "CLOSEAIR", "车辆熄火", ControlGroup.POWER),
    FLASH("1010", "FLASHLIGHTNOWHISTLE", "闪灯", ControlGroup.FIND),
    FIND_CAR("1005", "FINDCAR", "闪灯鸣笛", ControlGroup.FIND);

    companion object {
        private val byId: Map<String, ControlCommand> = entries.associateBy { it.id }

        fun fromId(id: String?): ControlCommand? = id?.let { byId[it] }
    }
}

/**
 * 指令执行结果。
 */
sealed class ControlResult {
    data class Success(val message: String) : ControlResult()
    data class Failure(val message: String) : ControlResult()

    override fun toString(): String = when (this) {
        is Success -> "Success(message=$message)"
        is Failure -> "Failure(message=$message)"
    }
}
