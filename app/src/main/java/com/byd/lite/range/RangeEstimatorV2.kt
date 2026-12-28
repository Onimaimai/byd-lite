package com.byd.lite.range

import android.content.Context
import android.content.SharedPreferences

/**
 * 动态续航 v2（2026-12-28 重构）：不依赖行程功能。
 *
 * 数据源（全部来自云端车况刷新）：
 *  - elecPercent：电量百分比（整数）
 *  - energyConsumption：近期电耗（kWh/100km，车端"近 50km"口径）
 *  - totalConsumption：总电耗（kWh/100km，车端长期累计口径）
 *  - speed：车速（行驶中线性递减用）
 *
 * 固定设计参数：容量 42 kWh、续航 305 km（对应设计电耗 42/305*100 ≈ 13.8 kWh/100km）。
 *
 * 短期估算：remaining = SOC% × 容量 ÷ 近期电耗 —— 每轮车况刷新即时计算；
 *           行驶中（speed>0）按车速线性递减，SOC 变化时校正。
 * 长期校准：以"SOC 每 1% 对应的里程"为观测量——SOC 变化时，结合该区间平均电耗
 *           反推可用容量（kWh = 里程×电耗/100/ΔSOC%），EMA（α=0.05）收敛到真实容量。
 *           初始值 = 设计容量 42；校准仅在有效观测（里程差与电量差同号且电耗有效）时进行。
 */
object RangeEstimatorV2 {
    private const val DESIGN_CAPACITY_KWH = 42.0
    private const val DESIGN_RANGE_KM = 305.0
    private const val PREFS = "range_v2"
    private const val CAL_ALPHA = 0.05       // 容量校准 EMA 步长
    private const val MIN_DROP_PCT = 3       // 最小可校准的 SOC 变化（量化噪声保护）
    private const val KMH_100 = 100.0

    private fun prefs(ctx: Context): SharedPreferences = ctx.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    private fun k(vin: String, key: String) = "${vin}_$key"

    /** 每轮车况刷新调用：喂 SOC、近期电耗、总电耗、车速。 */
    fun observe(ctx: Context, vin: String, socPct: Int, recentKwhPer100km: Double, totalKwhPer100km: Double, speedKmh: Int, odometerKm: Int) {
        if (vin.isBlank()) return
        val p = prefs(ctx)
        val now = System.currentTimeMillis()
        val lastSoc = p.getInt(k(vin, "soc"), -1)
        val lastOdo = p.getLong(k(vin, "odo"), -1L)
        val lastT = p.getLong(k(vin, "t"), 0L)

        // 容量长期校准：SOC 变化 + 里程变化（同向、有效电耗）→ 反推容量，EMA 收敛
        if (lastSoc in 0..100 && lastOdo >= 0 && socPct in 0..100 && odometerKm > 0) {
            val dSoc = lastSoc - socPct                 // 电量下降为正
            val dKm = odometerKm - lastOdo              // 里程增加为正
            if (dSoc >= MIN_DROP_PCT && dKm > 0 && recentKwhPer100km > 1 && recentKwhPer100km < 100) {
                // 该区间耗电 = dKm × 电耗/100；对应容量 = 耗电 / (dSoc/100)
                val implied = dKm * recentKwhPer100km / KMH_100 / (dSoc / 100.0)
                if (implied in 10.0..80.0) {            // 物理合理界（元EV 42kWh，冬夏 ±40%）
                    val cur = p.getFloat(k(vin, "cap"), DESIGN_CAPACITY_KWH.toFloat()).toDouble()
                    val next = cur + (implied - cur) * CAL_ALPHA
                    p.edit().putFloat(k(vin, "cap"), next.toFloat()).putLong(k(vin, "cap_t"), now).apply()
                }
            }
        }

        // 状态推进；SOC/容量/电耗变化时重置行驶递减基准（重算校正点）
        val capNow = p.getFloat(k(vin, "cap"), DESIGN_CAPACITY_KWH.toFloat()).toDouble()
        var recentNow = recentKwhPer100km
        if (recentNow !in 1.0..100.0) recentNow = DESIGN_CAPACITY_KWH / DESIGN_RANGE_KM * KMH_100
        val baseChanged = lastSoc != socPct || lastT == 0L
        if (baseChanged) {
            val base = (socPct * capNow / recentNow)
            p.edit().putFloat(k(vin, "base"), base.toFloat())
                .putFloat(k(vin, "driven"), 0f).apply()
        }
        p.edit()
            .putInt(k(vin, "soc"), socPct)
            .putLong(k(vin, "odo"), odometerKm.toLong())
            .putLong(k(vin, "t"), now)
            .putFloat(k(vin, "recent"), recentKwhPer100km.toFloat())
            .putFloat(k(vin, "total"), totalKwhPer100km.toFloat())
            .apply()
    }

    /** 行驶中实时递减：车速>0 时按速度×间隔累计里程，从基准续航中扣减。 */
    fun tick(ctx: Context, vin: String, speedKmh: Int) {
        if (vin.isBlank() || speedKmh <= 0 || speedKmh > 200) return
        val p = prefs(ctx)
        val now = System.currentTimeMillis()
        val last = p.getLong(k(vin, "tick_t"), 0L)
        if (last <= 0 || now <= last || now - last > 10 * 60_000L) {
            p.edit().putLong(k(vin, "tick_t"), now).apply(); return
        }
        val driven = p.getFloat(k(vin, "driven"), 0f) + (speedKmh * (now - last) / 3600_000.0).toFloat()
        p.edit().putFloat(k(vin, "driven"), driven).putLong(k(vin, "tick_t"), now).apply()
    }

    /** 短期估算：动态续航 km；-1 表示数据不足。 */
    fun estimate(ctx: Context, vin: String): Int {
        if (vin.isBlank()) return -1
        val p = prefs(ctx)
        val soc = p.getInt(k(vin, "soc"), -1)
        if (soc !in 0..100) return -1
        val cap = p.getFloat(k(vin, "cap"), DESIGN_CAPACITY_KWH.toFloat()).toDouble()
        val recent = p.getFloat(k(vin, "recent"), 0f).toDouble().takeIf { it in 1.0..100.0 }
            ?: (DESIGN_CAPACITY_KWH / DESIGN_RANGE_KM * KMH_100)
        // 无基准（旧数据/刚重置）：即时算
        var base = p.getFloat(k(vin, "base"), 0f).toDouble()
        if (base <= 0) {
            base = soc * cap / recent
            p.edit().putFloat(k(vin, "base"), base.toFloat()).putFloat(k(vin, "driven"), 0f).apply()
        }
        val driven = p.getFloat(k(vin, "driven"), 0f).toDouble()
        val out = (base - driven).coerceAtLeast(1.0)
        return out.toInt()
    }

    /** 学习状态摘要（续航学习卡显示）。 */
    fun summary(ctx: Context, vin: String): String {
        if (vin.isBlank()) return ""
        val p = prefs(ctx)
        val cap = p.getFloat(k(vin, "cap"), DESIGN_CAPACITY_KWH.toFloat()).toDouble()
        val recent = p.getFloat(k(vin, "recent"), 0f).toDouble()
        val total = p.getFloat(k(vin, "total"), 0f).toDouble()
        val soc = p.getInt(k(vin, "soc"), -1)
        val sb = StringBuilder()
        sb.append("容量: ").append(String.format(java.util.Locale.US, "%.1f", cap)).append(" kWh（设计 42）\n")
        if (recent in 1.0..100.0) sb.append("近期电耗: ").append(String.format(java.util.Locale.US, "%.1f", recent)).append(" kWh/100km\n")
        if (total in 1.0..100.0) sb.append("总电耗: ").append(String.format(java.util.Locale.US, "%.1f", total)).append(" kWh/100km")
        if (soc in 0..100) sb.append("\n电量: ").append(soc).append("%")
        return sb.toString().trim()
    }

    /** 手动校准：单次覆盖可用容量（10-80 kWh）；0 清除恢复自学习。 */
    fun setManualCapacity(ctx: Context, vin: String, kwh: Double) {
        val p = prefs(ctx)
        if (kwh in 10.0..80.0) {
            p.edit().putFloat(k(vin, "cap"), kwh.toFloat()).apply()
        }
    }

    /** 重置学习（容量回设计值）。 */
    fun reset(ctx: Context, vin: String) {
        prefs(ctx).edit().remove(k(vin, "cap")).remove(k(vin, "soc")).remove(k(vin, "odo"))
            .remove(k(vin, "t")).remove(k(vin, "recent")).remove(k(vin, "total")).remove(k(vin, "cap_t"))
            .remove(k(vin, "base")).remove(k(vin, "driven")).remove(k(vin, "tick_t")).apply()
    }
}
