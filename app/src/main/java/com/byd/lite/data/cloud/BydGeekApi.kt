package com.byd.lite.data.cloud

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import java.util.Locale
import java.util.concurrent.ThreadLocalRandom

/**
 * BYD 云端（DiLink Super App 协议）HTTP 客户端。
 *
 * 契约强耦合，改任何 URL / 请求头 / JSON 键名 / 加密参数都会导致云端拒绝：
 * - 外层信封：`Wbsk.encryptEnvelope`（请求体整体套 `{"request": "..."}`），响应取 `response` 再 `decryptEnvelope`
 * - 内层业务体：`encryData` = AES-CBC 十六进制（key 视接口而定）× 明文 JSON
 * - 签名：`sign` = `sha1Mixed("k1=v1&k2=v2…&password=signKey")`，参与键见各接口方法
 */
class BydGeekApi(private val config: CloudConfig) {

    private val appChannel: String = config.appChannel.ifBlank { "99" }
    private val innerVersion: String = config.innerVersion.ifBlank { "502" }
    private val appVersion: String = config.appVersion.ifBlank { "9.10.2" }
    private val imei: String = config.imei.ifBlank { "BANGCLE01234" }
    private val imeiMd5: String = config.imeiMd5
    // 设备信息默认用本机真实值（与官方 App 同机共存登录：真实品牌/型号/系统 + 独立 IMEI）
    private val mobileBrand: String = config.mobileBrand.ifBlank { android.os.Build.BRAND ?: "Xiaomi" }
    private val mobileModel: String = config.mobileModel.ifBlank { android.os.Build.MODEL ?: "24129PN74C" }
    private val osType: String = config.osType.ifBlank { "Android" }
    private val osVersion: String = config.osVersion.ifBlank { android.os.Build.VERSION.RELEASE ?: "17" }
    private var targetBrand: String = config.targetBrand.ifBlank { "1" }
    private var vehicleBrand: String = config.vehicleBrand.ifBlank { targetBrand }
    private var defaultIdentifierType: Int = config.identifierType

    /** 服务端 Set-Cookie 自动回填（登录后带 k=v; k=v）。 */
    private val cookies: LinkedHashMap<String, String> = LinkedHashMap()

    /** 异常：HTTP 非 2xx、响应缺字段、登录失败等。 */
    class ApiException(message: String) : Exception(message)

    companion object {
        /** 车辆 JSON → 车主(0) / 授权用户(1)。 */
        fun identifierTypeOf(vehicle: JSONObject): Int {
            val empowerMobile = vehicle.optString("empowerMobile", "")
            val authName: JSONArray? = vehicle.optJSONArray("authName")
            return if (empowerMobile.isNotBlank() || (authName != null && authName.length() > 0)) 1 else 0
        }
    }

    /** 车辆上下文（brand / 授权类型）由车辆列表接口返回后回填。 */
    fun setVehicleContext(targetBrand: String, vehicleBrand: String, identifierType: Int) {
        if (targetBrand.isNotBlank()) this.targetBrand = targetBrand
        if (vehicleBrand.isNotBlank()) this.vehicleBrand = vehicleBrand
        this.defaultIdentifierType = identifierType
    }

    private fun md5(s: String): String = BydCloudCrypto.md5Hex(s).uppercase(Locale.ROOT)

    /** 16 字节随机数的十六进制大写。 */
    private fun random(): String {
        val bytes = ByteArray(16)
        for (i in 0 until 16) {
            bytes[i] = ThreadLocalRandom.current().nextInt(256).toByte()
        }
        return BydCloudCrypto.bytesToHex(bytes).uppercase(Locale.ROOT)
    }

    fun sha256Hex(s: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(s.toByteArray(Charsets.UTF_8))
        return BydCloudCrypto.bytesToHex(digest)
    }

    /** `k=v&…&password=signKey` 后 sha1Mixed。参与键 = map 全部 key（不过滤）。 */
    private fun signString(map: Map<String, Any?>, signKey: String): String {
        val joined = map.keys.sorted().joinToString("&") { k -> "$k=${jsString(map[k])}" }
        return BydCloudCrypto.sha1Mixed(joined + "&password=" + signKey)
    }

    private fun jsString(v: Any?): String {
        if (v == null || v == JSONObject.NULL) return "null"
        if (v is String) return v
        if (v is Boolean) return v.toString()
        if (v !is Double) return if (v is Number) v.toString() else v.toString()
        return if (v == v.toLong().toDouble()) v.toLong().toString() else v.toString()
    }

    private fun aesEncrypt(plain: String, keyHex: String): String =
        BydCloudCrypto.aesEncryptHex(keyHex, plain).uppercase(Locale.ROOT)

    private fun aesDecrypt(cipherHex: String, keyHex: String): String =
        BydCloudCrypto.aesDecryptHex(keyHex, cipherHex)

    /** targetBrand → BrandFlag 请求头。 */
    fun brandFlag(): String = when (targetBrand) {
        "1" -> "dynasty"
        "2" -> "sea"
        "3" -> "denza"
        "4" -> "yangwang"
        "5" -> "fangchengbao"
        else -> "dynasty"
    }

    /**
     * 统一发送：补公共字段 + checkcode → Wbsk 信封 → HttpURLConnection POST → 解信封。
     * 走 Dispatchers.IO。
     */
    suspend fun postSecure(path: String, body: JSONObject): JSONObject = withContext(Dispatchers.IO) {
        body.put("ostype", "and")
        body.put("imei", imei)
        body.put("mac", "00:00:00:00:00:00")
        body.put("model", mobileModel)
        body.put("sdk", "35")
        body.put("serviceTime", System.currentTimeMillis().toString())
        body.put("mod", mobileBrand)
        body.put("checkcode", sha256Hex(body.toString()))

        val envelope = JSONObject().put("request", Wbsk.INSTANCE.encryptEnvelope(body.toString())).toString()

        val conn = URL(config.baseUrl.trimEnd('/') + path).openConnection() as HttpURLConnection
        conn.requestMethod = "POST"
        conn.connectTimeout = 10000
        conn.readTimeout = 15000
        conn.doOutput = true
        conn.setRequestProperty("accept-encoding", "identity")
        conn.setRequestProperty("content-type", "application/json; charset=UTF-8")
        conn.setRequestProperty("user-agent", "okhttp/4.12.0")
        conn.setRequestProperty("version", innerVersion)
        conn.setRequestProperty("platform", "ANDROID")
        conn.setRequestProperty("BrandFlag", brandFlag())
        if (cookies.isNotEmpty()) {
            conn.setRequestProperty("cookie", cookies.entries.joinToString("; ") { "${it.key}=${it.value}" })
        }
        try {
            conn.outputStream.use { out -> out.write(envelope.toByteArray(Charsets.UTF_8)) }

            val headers = conn.headerFields
            if (headers != null) {
                for ((key, values) in headers) {
                    if (key != null && key.equals("Set-Cookie", ignoreCase = true) && values != null) {
                        for (raw in values) {
                            val pair = raw.substringBefore(';')
                            val idx = pair.indexOf('=')
                            if (idx > 0) {
                                cookies[pair.substring(0, idx)] = pair.substring(idx + 1)
                            }
                        }
                    }
                }
            }

            val code = conn.responseCode
            val stream = if (code < 200 || code >= 300) conn.errorStream else conn.inputStream
            val text = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() } ?: ""
            if (code < 200 || code >= 300) {
                Log.w("BYDLite", "HTTP $code $path -> ${text.take(400)}")
                throw ApiException("HTTP $code $path: ${text.take(400)}")
            }
            // BYD 账号安全提醒（code:22）：密码登录后约 30 分钟内所有数据接口被挂起，
            // 提示"账号在设备XX上通过密码登录"。识别为明确异常而不是空响应。
            val outerCheck = runCatching { JSONObject(text) }.getOrNull()
            if (outerCheck != null && outerCheck.optInt("code", 0) == 22) {
                throw ApiException("账号安全提醒中：" + outerCheck.optString("message", "").take(120)
                    + " ——密码登录后约30分钟内车况暂不可用，期间请勿重复登录")
            }
            val responseField = JSONObject(text).optString("response", "")
            if (responseField.isBlank()) throw ApiException("响应缺少 response 字段")
            val json = JSONObject(Wbsk.INSTANCE.decryptEnvelope(responseField))
            if (path.contains("/control/")) {
                Log.w("BYDLite", "resp $path -> $json")
            }
            json
        } finally {
            conn.disconnect()
        }
    }

    /** 账号密码登录：encKey = MD5(MD5(pwd))，signKey = MD5(pwd)。 */
    suspend fun login(account: String, password: String): BydSession {
        val ts = System.currentTimeMillis().toString()
        val pwMd5 = md5(password)
        val pwMd5Md5 = md5(pwMd5)

        val inner = JSONObject()
            .put("appInnerVersion", innerVersion)
            .put("appVersion", appVersion)
            .put("bluetoothMac", "")
            .put("city", "")
            .put("configVersion", "10000")
            .put("deviceType", "0")
            .put("devicename", mobileBrand + mobileModel)
            .put("imeiMD5", imeiMd5)
            .put("isAuto", "0")
            .put("latitude", "")
            .put("longitude", "")
            .put("mobileBrand", mobileBrand)
            .put("mobileModel", mobileModel)
            .put("networkOperator", "无")
            .put("networkType", "wifi")
            .put("osType", "Android")
            .put("osVersion", "15")
            .put("random", random())
            .put("softType", "0")
            .put("timeStamp", ts)
        val encryData = aesEncrypt(inner.toString(), pwMd5Md5)

        val signMap = LinkedHashMap<String, Any?>()
        val keys = inner.keys()
        while (keys.hasNext()) {
            val k = keys.next()
            signMap[k] = inner.get(k)
        }
        signMap["appChannel"] = appChannel
        signMap["identifier"] = account
        signMap["loginType"] = 0
        signMap["reqTimestamp"] = ts
        signMap["targetBrand"] = targetBrand
        val sign = signString(signMap, pwMd5)

        val outer = JSONObject()
            .put("appChannel", appChannel)
            .put("encryData", encryData)
            .put("identifier", account)
            .put("imeiMD5", imeiMd5)
            .put("isAuto", "0")
            .put("loginType", 0)
            .put("reqTimestamp", ts)
            .put("sign", sign)
            .put("targetBrand", targetBrand)

        val resp = postSecure("/app/auth/login", outer)
        if (resp.optString("code") != "0") {
            throw ApiException("登录失败: code=" + resp.optString("code") + " " + resp.optString("message"))
        }
        val respondData = resp.optString("respondData", "")
        if (respondData.isBlank()) throw ApiException("登录响应缺少 respondData")
        val token = JSONObject(aesDecrypt(respondData, pwMd5Md5)).optJSONObject("token") ?: JSONObject()
        return BydSession(
            userId = token.optString("userId"),
            superId = token.optString("superId"),
            signToken = token.optString("signToken"),
            encryToken = token.optString("encryToken", token.optString("encryptToken")),
        )
    }

    /** 车辆列表：encKey = MD5(encryToken)，signKey = MD5(signToken)。 */
    suspend fun vehicleList(session: BydSession): JSONArray {
        val encKey = md5(session.encryToken)
        val signKey = md5(session.signToken)
        val ts = System.currentTimeMillis().toString()

        val inner = JSONObject()
            .put("appUiName", "")
            .put("deviceName", mobileBrand + mobileModel)
            .put("deviceType", "0")
            .put("imeiMD5", imeiMd5)
            .put("mobileBrand", mobileBrand)
            .put("mobileModel", mobileModel)
            .put("networkOperator", "无")
            .put("networkType", "wifi")
            .put("osType", "Android")
            .put("osVersion", "15")
            .put("random", random())
            .put("softType", "0")
            .put("timeStamp", ts)
            .put("version", innerVersion)
        val encryData = aesEncrypt(inner.toString(), encKey)

        val signMap = LinkedHashMap<String, Any?>()
        val keys = inner.keys()
        while (keys.hasNext()) {
            val k = keys.next()
            signMap[k] = inner.get(k)
        }
        signMap["appChannel"] = appChannel
        signMap["identifier"] = session.identifier
        signMap["identifierType"] = 2
        signMap["imeiMD5"] = imeiMd5
        signMap["reqTimestamp"] = ts
        signMap["targetBrand"] = targetBrand
        signMap["vehicleBrand"] = vehicleBrand
        val sign = signString(signMap, signKey)

        val outer = JSONObject()
            .put("appChannel", appChannel)
            .put("encryData", encryData)
            .put("identifier", session.identifier)
            .put("identifierType", 2)
            .put("imeiMD5", imeiMd5)
            .put("objective", JSONObject.NULL)
            .put("outModelTypes", JSONObject.NULL)
            .put("reqTimestamp", ts)
            .put("sign", sign)
            .put("softType", JSONObject.NULL)
            .put("targetBrand", targetBrand)
            .put("vehicleBrand", vehicleBrand)
            .put("version", JSONObject.NULL)

        val resp = postSecure("/app/auth/getAllListByUserId", outer)
        val respondData = resp.optString("respondData", "")
        if (respondData.isBlank()) return JSONArray()
        return JSONObject(aesDecrypt(respondData, encKey)).optJSONArray("diLinkAutoInfoList") ?: JSONArray()
    }

    /** 立即读车况（getStatusNow）。 */
    suspend fun getStatus(
        session: BydSession,
        vin: String,
        idType: Int = defaultIdentifierType,
    ): JSONObject {
        val encKey = md5(session.encryToken)
        val signKey = md5(session.signToken)
        val ts = System.currentTimeMillis().toString()

        val inner = JSONObject()
            .put("deviceType", "0")
            .put("imeiMD5", imeiMd5)
            .put("networkType", "wifi")
            .put("random", random())
            .put("timeStamp", ts)
            .put("version", innerVersion)
            .put("vin", vin)
        val encryData = aesEncrypt(inner.toString(), encKey)

        val signMap = LinkedHashMap<String, Any?>()
        val keys = inner.keys()
        while (keys.hasNext()) {
            val k = keys.next()
            signMap[k] = inner.get(k)
        }
        signMap["appChannel"] = appChannel
        signMap["identifier"] = session.identifier
        signMap["identifierType"] = idType
        signMap["imeiMD5"] = imeiMd5
        signMap["reqTimestamp"] = ts
        signMap["targetBrand"] = targetBrand
        signMap["vehicleBrand"] = vehicleBrand
        signMap["objective"] = vin
        val sign = signString(signMap, signKey)

        val outer = JSONObject()
            .put("appChannel", appChannel)
            .put("encryData", encryData)
            .put("identifier", session.identifier)
            .put("identifierType", idType)
            .put("imeiMD5", imeiMd5)
            .put("objective", vin)
            .put("outModelTypes", JSONObject.NULL)
            .put("reqTimestamp", ts)
            .put("sign", sign)
            .put("softType", JSONObject.NULL)
            .put("targetBrand", targetBrand)
            .put("vehicleBrand", vehicleBrand)
            .put("version", JSONObject.NULL)

        val resp = postSecure("/control/rc/getStatusNow", outer)
        val respondData = resp.optString("respondData", "")
        return if (respondData.isBlank()) JSONObject() else JSONObject(aesDecrypt(respondData, encKey))
    }

    /**
     * 通用内层 POST：补公共内层字段 → fill 追加业务字段 → 加密 + 签名 + 外层 → 解 respondData。
     * 所有 getRealtime / getGps 类接口的骨架。
     */
    suspend fun postInner(
        path: String,
        session: BydSession,
        vin: String,
        idType: Int,
        fill: (JSONObject) -> Unit = {},
    ): JSONObject {
        val encKey = md5(session.encryToken)
        val signKey = md5(session.signToken)
        val ts = System.currentTimeMillis().toString()

        val inner = JSONObject()
            .put("deviceName", mobileBrand + mobileModel)
            .put("deviceType", "0")
            .put("imeiMD5", imeiMd5)
            .put("mobileBrand", mobileBrand)
            .put("mobileModel", mobileModel)
            .put("networkOperator", "无")
            .put("networkType", "WiFi")
            .put("osType", "Android")
            .put("osVersion", osVersion)
            .put("random", random())
            .put("softType", "0")
            .put("timeStamp", ts)
            .put("version", innerVersion)
        fill(inner)
        val encryData = aesEncrypt(inner.toString(), encKey)

        val signMap = LinkedHashMap<String, Any?>()
        val keys = inner.keys()
        while (keys.hasNext()) {
            val k = keys.next()
            signMap[k] = inner.get(k)
        }
        signMap["appChannel"] = appChannel
        signMap["identifier"] = session.identifier
        signMap["identifierType"] = idType
        signMap["imeiMD5"] = imeiMd5
        signMap["reqTimestamp"] = ts
        signMap["targetBrand"] = targetBrand
        signMap["vehicleBrand"] = vehicleBrand
        if (vin.isNotBlank()) signMap["objective"] = vin
        val sign = signString(signMap, signKey)

        val outer = JSONObject()
            .put("appChannel", appChannel)
            .put("encryData", encryData)
            .put("identifier", session.identifier)
            .put("identifierType", idType)
            .put("imeiMD5", imeiMd5)
            .put("objective", if (vin.isBlank()) JSONObject.NULL else vin)
            .put("outModelTypes", JSONObject.NULL)
            .put("reqTimestamp", ts)
            .put("sign", sign)
            .put("softType", JSONObject.NULL)
            .put("targetBrand", targetBrand)
            .put("vehicleBrand", vehicleBrand)
            .put("version", JSONObject.NULL)

        val resp = postSecure(path, outer)
        val respondData = resp.optString("respondData", "")
        return if (respondData.isBlank()) JSONObject() else JSONObject(aesDecrypt(respondData, encKey))
    }

    /**
     * 实时数据：先请求 `vehicleRealTimeRequest` 拿快照 + requestSerial，
     * 若快照不够"新鲜"（isFresh），最多再轮询 maxAttempts 次 `vehicleRealTimeResult`（每次先 delay）。
     * 逻辑由 v1.1.8 smali（BydGeekApi.getRealtime）还原。
     */
    suspend fun getRealtime(
        vin: String,
        session: BydSession,
        idType: Int,
        delayMs: Long = 2000L,
        maxAttempts: Int = 4,
    ): JSONObject {
        var rt: JSONObject = postInner("/vehicleInfo/vehicle/vehicleRealTimeRequest", session, vin, idType) { o ->
            o.put("energyType", "0")
            o.put("tboxVersion", "3")
            o.put("vin", vin)
        }
        var serial: String? = rt.optString("requestSerial", "").takeIf { it.isNotBlank() }
        if (!isFresh(rt) && serial != null) {
            var attempt = 0
            while (attempt < maxAttempts) {
                delay(delayMs)
                try {
                    val s = serial
                    if (s != null) {
                        val res = postInner("/vehicleInfo/vehicle/vehicleRealTimeResult", session, vin, idType) { o ->
                            o.put("energyType", "0")
                            o.put("tboxVersion", "3")
                            o.put("vin", vin)
                            o.put("requestSerial", s)
                        }
                        if (res.length() > 0) rt = res
                        val rs = res.optString("requestSerial", "")
                        if (rs.isNotBlank()) serial = rs
                    }
                } catch (_: Throwable) {
                }
                if (!isFresh(rt)) attempt++ else break
            }
        }
        return rt
    }

    /** 实时快照是否"新鲜"：在线、任一胎压 > 0、time > 0 或 enduranceMileage > 0。 */
    private fun isFresh(o: JSONObject): Boolean {
        if (o.length() == 0) return false
        val onlineState = o.optString("onlineState").toIntOrNull()
        if (onlineState != null && onlineState == 2) return false
        val tireKeys = listOf(
            "leftFrontTirepressure",
            "rightFrontTirepressure",
            "leftRearTirepressure",
            "rightRearTirepressure",
        )
        val tireOk = tireKeys.any { k -> (o.optString(k).toDoubleOrNull() ?: 0.0) > 0.0 }
        val time = o.optString("time").toDoubleOrNull() ?: 0.0
        val endurance = o.optString("enduranceMileage").toDoubleOrNull() ?: 0.0
        return tireOk || time > 0.0 || endurance > 0.0
    }

    /** 定位：内层只多一个 vin，响应取 latitude/longitude/gpsTimeStamp。 */
    suspend fun getGps(vin: String, session: BydSession, idType: Int): JSONObject =
        postInner("/vehicleInfo/gps/locationRequestService", session, vin, idType) { o ->
            o.put("vin", vin)
        }

    /** 并发取实时 + 状态 + GPS 并合并成一份扁平车况。 */
    suspend fun getFullStatus(vin: String, session: BydSession, idType: Int): JSONObject = coroutineScope {
        val rt = async { getRealtime(vin, session, idType) }
        val st = async { getStatus(session, vin, idType) }
        val gps = async { getGps(vin, session, idType) }

        val out = JSONObject()
        val parts = arrayOf(rt.await(), st.await())
        for (part in parts) {
            val keys = part.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                out.put(k, part.get(k))
            }
        }
        val g = gps.await()
        if (g.length() > 0) {
            val lat = g.optString("latitude").takeIf { it.isNotBlank() }
            if (lat != null) out.put("gpsLatitude", lat)
            val lon = g.optString("longitude").takeIf { it.isNotBlank() }
            if (lon != null) out.put("gpsLongitude", lon)
            val ts = g.optString("gpsTimeStamp").takeIf { it.isNotBlank() }
            if (ts != null) out.put("gpsTimeStamp", ts)
            val online = g.optString("onlineStatus").takeIf { it.isNotBlank() }
            if (online != null) out.put("gpsOnlineStatus", online)
        }
        out
    }

    /** 下发控制指令。commandType = ControlCommand.type。 */
    suspend fun control(
        session: BydSession,
        vin: String,
        commandType: String,
        params: JSONObject? = null,
        commandPwd: String = "",
        autoType: String = "",
        idType: Int = defaultIdentifierType,
    ): JSONObject {
        val encKey = md5(session.encryToken)
        val signKey = md5(session.signToken)
        val ts = System.currentTimeMillis().toString()

        val inner = JSONObject()
        if (autoType.isNotBlank()) inner.put("autoType", autoType)
        inner.put("commandPwd", commandPwd)
        inner.put("commandType", commandType)
        if (params != null) inner.put("controlParamsMap", params.toString())
        inner.put("deviceName", mobileBrand + mobileModel)
        inner.put("deviceType", "0")
        inner.put("imeiMD5", imeiMd5)
        inner.put("mobileBrand", mobileBrand)
        inner.put("mobileModel", mobileModel)
        inner.put("networkOperator", "无")
        inner.put("networkType", "WiFi")
        inner.put("osType", osType)
        inner.put("osVersion", config.controlOsVersion.ifBlank { "11" })
        inner.put("random", random())
        inner.put("softType", "0")
        inner.put("tboxVersion", "3")
        inner.put("timeStamp", ts)
        inner.put("version", innerVersion)
        inner.put("vin", vin)
        inner.put(
            "requestSerial",
            ((System.currentTimeMillis() % 100000) + ThreadLocalRandom.current().nextInt(1000).toLong()).toString(),
        )
        val encryData = aesEncrypt(inner.toString(), encKey)

        val signMap = LinkedHashMap<String, Any?>()
        val keys = inner.keys()
        while (keys.hasNext()) {
            val k = keys.next()
            signMap[k] = inner.get(k)
        }
        signMap["appChannel"] = appChannel
        signMap["identifier"] = session.identifier
        signMap["identifierType"] = idType
        signMap["imeiMD5"] = imeiMd5
        signMap["reqTimestamp"] = ts
        signMap["targetBrand"] = targetBrand
        signMap["vehicleBrand"] = vehicleBrand
        signMap["objective"] = vin
        val sign = signString(signMap, signKey)

        val outer = JSONObject()
            .put("appChannel", appChannel)
            .put("encryData", encryData)
            .put("identifier", session.identifier)
            .put("identifierType", idType)
            .put("imeiMD5", imeiMd5)
            .put("objective", vin)
            .put("outModelTypes", JSONObject.NULL)
            .put("reqTimestamp", ts)
            .put("sign", sign)
            .put("softType", JSONObject.NULL)
            .put("targetBrand", targetBrand)
            .put("vehicleBrand", vehicleBrand)
            .put("version", JSONObject.NULL)

        Log.w("BYDLite", "control req $commandType inner=$inner identType=$idType")
        return postSecure("/control/rc/remoteControl", outer)
    }
}
