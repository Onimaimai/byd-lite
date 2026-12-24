package com.byd.lite.data.cloud

/**
 * 登录会话。
 */
data class BydSession(
    val userId: String = "",
    val superId: String = "",
    val signToken: String = "",
    val encryToken: String = "",
) {
    val identifier: String
        get() = if (superId.isNotEmpty()) superId else userId

    fun isValid(): Boolean = identifier.isNotEmpty() && signToken.isNotEmpty() && encryToken.isNotEmpty()
}

/**
 * 数据源模式。
 */
enum class SourceMode { Mock, Cloud }

/**
 * 云端配置（19 字段，与 byd_lite_cloud 的存储键一一对应）。
 */
data class CloudConfig(
    var baseUrl: String = "https://dilinksuperappserver-cn.byd.auto",
    var username: String = "",
    var password: String = "",
    var vin: String = "",
    var imeiMd5: String = "",
    var appChannel: String = "99",
    var innerVersion: String = "502",
    var appVersion: String = "9.10.2",
    var imei: String = "",
    var mobileBrand: String = "HUAWEI",
    var mobileModel: String = "Mate 70",
    var osType: String = "Android",
    var osVersion: String = "15",
    var controlOsVersion: String = "11",
    var targetBrand: String = "1",
    var vehicleBrand: String = "1",
    var identifierType: Int = 0,
    var pollEnabled: Boolean = true,
    var pollIntervalSec: Int = 1,
) {
    fun isComplete(): Boolean =
        baseUrl.isNotBlank() && username.isNotBlank() && password.isNotBlank()
}
