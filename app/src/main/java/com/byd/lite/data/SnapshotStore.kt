package com.byd.lite.data

import android.content.Context
import org.json.JSONObject

/**
 * 把最后一次 VehicleState 以 JSON 存入 SharedPreferences（byd_lite_state / vehicle_state）。
 */
object SnapshotStore {
    private const val PREF = "byd_lite_state"
    private const val KEY = "vehicle_state"

    private fun prefs(context: Context) = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)

    fun load(context: Context): VehicleState? {
        val raw = prefs(context).getString(KEY, null) ?: return null
        return try {
            decode(JSONObject(raw))
        } catch (_: Throwable) {
            null
        }
    }

    fun save(context: Context, state: VehicleState) {
        prefs(context).edit().putString(KEY, encode(state).toString()).apply()
    }

    private fun encode(s: VehicleState): JSONObject {
        val doors = JSONObject()
            .put("fl", s.doors.frontLeft)
            .put("fr", s.doors.frontRight)
            .put("rl", s.doors.rearLeft)
            .put("rr", s.doors.rearRight)
        return JSONObject()
            .put("modelName", s.modelName)
            .put("plate", s.plate)
            .put("imageUrl", s.imageUrl)
            .put("vin", s.vin)
            .put("online", s.online)
            .put("locked", s.locked)
            .put("windowsOpen", s.windowsOpen)
            .put("trunkOpen", s.trunkOpen)
            .put("skyWindowOpen", s.skyWindowOpen)
            .put("batteryPercent", s.batteryPercent)
            .put("rangeKm", s.rangeKm)
            .put("charging", s.charging)
            .put("powerGear", s.powerGear)
            .put("speedKmh", s.speedKmh)
            .put("okLight", s.okLight)
            .put("chargePowerKw", s.chargePowerKw)
            .put("acOn", s.acOn)
            .put("acTempC", s.acTempC)
            .put("cycleMode", s.cycleMode)
            .put("insideTempC", s.insideTempC)
            .put("outsideTempC", s.outsideTempC)
            .put("tirePressureOk", s.tirePressureOk)
            .put("tireFl", s.tireFl)
            .put("tireFr", s.tireFr)
            .put("tireRl", s.tireRl)
            .put("tireRr", s.tireRr)
            .put("odometerKm", s.odometerKm)
            .put("location", s.location)
            .put("lat", s.lat)
            .put("lon", s.lon)
            .put("updatedAt", s.updatedAt)
            .put("avgConsumptionKwh", s.avgConsumptionKwh ?: JSONObject.NULL)
            .put("doors", doors)
    }

    private fun decode(o: JSONObject): VehicleState {
        val d = o.optJSONObject("doors") ?: JSONObject()
        return VehicleState(
            modelName = o.optString("modelName", "汉 EV"),
            plate = o.optString("plate", ""),
            imageUrl = o.optString("imageUrl", ""),
            vin = o.optString("vin", ""),
            online = o.optBoolean("online", true),
            locked = o.optBoolean("locked", true),
            doors = DoorState(
                frontLeft = d.optBoolean("fl"),
                frontRight = d.optBoolean("fr"),
                rearLeft = d.optBoolean("rl"),
                rearRight = d.optBoolean("rr"),
            ),
            windowsOpen = o.optBoolean("windowsOpen"),
            trunkOpen = o.optBoolean("trunkOpen"),
            skyWindowOpen = o.optBoolean("skyWindowOpen"),
            batteryPercent = o.optInt("batteryPercent", 82),
            rangeKm = o.optInt("rangeKm", 512),
            charging = o.optBoolean("charging"),
            chargePowerKw = o.optDouble("chargePowerKw", 0.0),
            powerGear = o.optInt("powerGear", -1),
            speedKmh = o.optInt("speedKmh", -1),
            okLight = o.optBoolean("okLight", false),
            acOn = o.optBoolean("acOn"),
            acTempC = o.optDouble("acTempC", 24.0),
            cycleMode = o.optInt("cycleMode", 0),
            insideTempC = o.optDouble("insideTempC", 27.0),
            outsideTempC = o.optDouble("outsideTempC", 21.0),
            tirePressureOk = o.optBoolean("tirePressureOk", true),
            tireFl = o.optDouble("tireFl", 0.0),
            tireFr = o.optDouble("tireFr", 0.0),
            tireRl = o.optDouble("tireRl", 0.0),
            tireRr = o.optDouble("tireRr", 0.0),
            odometerKm = o.optInt("odometerKm", 12345),
            location = o.optString("location", ""),
            lat = o.optDouble("lat", 0.0),
            lon = o.optDouble("lon", 0.0),
            updatedAt = o.optLong("updatedAt", System.currentTimeMillis()),
            avgConsumptionKwh = if (o.isNull("avgConsumptionKwh")) null else o.optDouble("avgConsumptionKwh", Double.NaN).takeIf { it.isFinite() && it >= 1.0 && it <= 100.0 },
        )
    }
}
