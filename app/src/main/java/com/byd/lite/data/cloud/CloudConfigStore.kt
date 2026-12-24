package com.byd.lite.data.cloud

import android.content.Context
import java.util.Locale
import java.util.concurrent.ThreadLocalRandom

/**
 * 云配置 + 会话 + SourceMode 的 SharedPreferences 持久化（byd_lite_cloud）。
 */
object CloudConfigStore {
    private const val PREF = "byd_lite_cloud"

    @Volatile
    private var _config: CloudConfig = CloudConfig()

    @Volatile
    private var _session: BydSession = BydSession()

    @Volatile
    private var _mode: SourceMode = SourceMode.Mock

    private var initialized = false

    val config: CloudConfig get() = _config
    val session: BydSession get() = _session
    val mode: SourceMode get() = _mode

    @Synchronized
    fun init(context: Context) {
        if (initialized) return
        initialized = true
        val sp = context.applicationContext.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        _mode = try {
            SourceMode.valueOf(sp.getString("mode", "Mock") ?: "Mock")
        } catch (_: Throwable) {
            SourceMode.Mock
        }
        var cfg = CloudConfig(
            baseUrl = sp.getString("baseUrl", "https://dilinksuperappserver-cn.byd.auto") ?: "",
            username = sp.getString("username", "") ?: "",
            password = sp.getString("password", "") ?: "",
            vin = sp.getString("vin", "") ?: "",
            imeiMd5 = sp.getString("imeiMd5", "") ?: "",
            appChannel = sp.getString("appChannel", "99") ?: "99",
            innerVersion = sp.getString("innerVersion", "502") ?: "502",
            appVersion = sp.getString("appVersion", "9.10.2") ?: "9.10.2",
            imei = sp.getString("imei", "") ?: "",
            mobileBrand = sp.getString("mobileBrand", "HUAWEI") ?: "HUAWEI",
            mobileModel = sp.getString("mobileModel", "Mate 70") ?: "Mate 70",
            osType = sp.getString("osType", "Android") ?: "Android",
            osVersion = sp.getString("osVersion", "15") ?: "15",
            controlOsVersion = sp.getString("controlOsVersion", "11") ?: "11",
            targetBrand = sp.getString("targetBrand", "1") ?: "1",
            vehicleBrand = sp.getString("vehicleBrand", "1") ?: "1",
            identifierType = sp.getInt("identifierType", 0),
            pollEnabled = sp.getBoolean("pollEnabled", true),
            pollIntervalSec = sp.getInt("pollIntervalSec", 1),
        )
        if (cfg.imei.isBlank() || cfg.imei == "BANGCLE01234") {
            cfg = cfg.copy(imei = randomImei())
            sp.edit().putString("imei", cfg.imei).apply()
        }
        if (cfg.imeiMd5.isBlank()) {
            cfg = cfg.copy(imeiMd5 = imeiMd5Of(cfg.imei))
            sp.edit().putString("imeiMd5", cfg.imeiMd5).apply()
        }
        _config = cfg
        _session = BydSession(
            userId = sp.getString("userId", "") ?: "",
            superId = sp.getString("superId", "") ?: "",
            signToken = sp.getString("signToken", "") ?: "",
            encryToken = sp.getString("encryToken", "") ?: "",
        )
    }

    fun save(context: Context, newConfig: CloudConfig) {
        _config = newConfig
        prefs(context).edit()
            .putString("baseUrl", newConfig.baseUrl)
            .putString("username", newConfig.username)
            .putString("password", newConfig.password)
            .putString("vin", newConfig.vin)
            .putString("imeiMd5", newConfig.imeiMd5)
            .putString("appChannel", newConfig.appChannel)
            .putString("innerVersion", newConfig.innerVersion)
            .putString("appVersion", newConfig.appVersion)
            .putString("imei", newConfig.imei)
            .putString("mobileBrand", newConfig.mobileBrand)
            .putString("mobileModel", newConfig.mobileModel)
            .putString("osType", newConfig.osType)
            .putString("osVersion", newConfig.osVersion)
            .putString("controlOsVersion", newConfig.controlOsVersion)
            .putString("targetBrand", newConfig.targetBrand)
            .putString("vehicleBrand", newConfig.vehicleBrand)
            .putInt("identifierType", newConfig.identifierType)
            .putBoolean("pollEnabled", newConfig.pollEnabled)
            .putInt("pollIntervalSec", newConfig.pollIntervalSec)
            .apply()
    }

    fun saveSession(context: Context, newSession: BydSession) {
        _session = newSession
        prefs(context).edit()
            .putString("userId", newSession.userId)
            .putString("superId", newSession.superId)
            .putString("signToken", newSession.signToken)
            .putString("encryToken", newSession.encryToken)
            .apply()
    }

    fun clearSession(context: Context) {
        _session = BydSession()
        prefs(context).edit()
            .remove("userId")
            .remove("superId")
            .remove("signToken")
            .remove("encryToken")
            .apply()
    }

    fun setMode(context: Context, newMode: SourceMode) {
        _mode = newMode
        prefs(context).edit().putString("mode", newMode.name).apply()
    }

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREF, Context.MODE_PRIVATE)

    private fun randomImei(): String {
        val rnd = ThreadLocalRandom.current()
        val sb = StringBuilder("86")
        repeat(13) { sb.append(rnd.nextInt(10)) }
        return sb.toString()
    }

    private fun imeiMd5Of(imei: String): String =
        BydCloudCrypto.md5Hex(imei).uppercase(Locale.ROOT)

    fun regenerateDeviceIdentity(context: Context): CloudConfig {
        val imei = randomImei()
        _config = _config.copy(imei = imei, imeiMd5 = imeiMd5Of(imei))
        save(context, _config)
        clearSession(context)
        return _config
    }
}
