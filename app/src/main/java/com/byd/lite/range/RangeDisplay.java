package com.byd.lite.range;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/** Display-only selection. Never changes the vehicle snapshot or sends commands. */
public final class RangeDisplay {
    private static Context app;
    private static SharedPreferences.OnSharedPreferenceChangeListener listener;
    private RangeDisplay() {}
    public static void init(Context context) {
        if (app != null) return;
        app = context.getApplicationContext();
        com.byd.lite.trip.CloudObservation.init(app);
        listener = (sp, key) -> {
            if ("use_estimated_range".equals(key) || "estimated_range_km".equals(key)) refreshWidgets();
        };
        app.getSharedPreferences("byd_range_estimate", 0).registerOnSharedPreferenceChangeListener(listener);
    }
    private static SharedPreferences data() { return app.getSharedPreferences("range_observation_v2", 0); }
    private static boolean vinOk(String v) { return v != null && v.matches("[A-HJ-NPR-Z0-9]{17}"); }
    public static void observation(String vin, long t, int soc, boolean noncharging) {
        if (app == null || !vinOk(vin)) return;
        data().edit().putLong(vin+"_obs", t).putInt(vin+"_soc", soc).putBoolean(vin+"_noncharging", noncharging).apply();
        recompute(vin);
    }
    public static synchronized void trip(Context context, String vin, long start, long end, double km) {
        if (app == null) init(context);
        if (!vinOk(vin) || start<=0 || end<=start || end>System.currentTimeMillis() || !Double.isFinite(km) || km<1) return;
        SharedPreferences p=data();
        long prevEnd=p.getLong(vin+"_trip_end",0);
        if (end < prevEnd) return; // 只接受更新的行程
        p.edit().putLong(vin+"_trip_start",start).putLong(vin+"_trip_end",end).putLong(vin+"_km",Double.doubleToRawLongBits(km)).apply();
        recompute(vin);
    }
    /**
     * 行程对齐：用户删除云端行程后，本地 _trip_* 仍残留着比现存最新行程更新的数据
     * （trip() 只接受更新的行程，永远不会被旧数据覆盖），导致动态续航继续使用被删行程。
     * 本方法在拉取行程列表后调用：若本地残留 _trip_end 比 latestEnd 更新则清除，
     * 随后正常喂入现存的行程即可重建估算链路。
     */
    public static void dropTripsAfter(String vin, long latestEnd) {
        if (app == null || !vinOk(vin) || latestEnd <= 0) return;
        SharedPreferences p = data();
        long stored = p.getLong(vin+"_trip_end", 0);
        if (stored > latestEnd) {
            // 行程被删除：连同学习累积一起清（无法从累积中拆分该行程的贡献）
            p.edit().remove(vin+"_trip_start").remove(vin+"_trip_end").remove(vin+"_km")
                .remove(vin+"_cal_km").remove(vin+"_cal_drop").remove(vin+"_capacity")
                .remove(vin+"_result_end").remove(vin+"_full").remove(vin+"_charge_t").remove(vin+"_replay_from")
            .remove(vin+"_pool_km").remove(vin+"_pool_drop").remove(vin+"_pool_t").remove(vin+"_tick_t").apply();
        }
    }

    /** 手动指定电池容量（kWh，5-200）；0 表示恢复自学习。 */
    public static void setManualCapacity(String vin, double kwh) {
        if (app == null || !vinOk(vin)) return;
        SharedPreferences.Editor e = data().edit();
        if (kwh >= 5 && kwh <= 200) e.putLong(vin+"_cap_manual", Double.doubleToRawLongBits(kwh));
        else e.remove(vin+"_cap_manual");
        e.apply();
        recompute(vin);
    }

    public static double manualCapacity(String vin) {
        if (app == null || !vinOk(vin)) return 0;
        double v = Double.longBitsToDouble(data().getLong(vin+"_cap_manual", 0));
        return v >= 5 && v <= 200 ? v : 0;
    }

    /** 重置学习数据（行程/容量/电耗累积全部清除，从零重新学习）。 */
    public static void resetLearning(String vin) {
        if (app == null || !vinOk(vin)) return;
        data().edit()
            .remove(vin+"_trip_start").remove(vin+"_trip_end").remove(vin+"_km")
            .remove(vin+"_cal_km").remove(vin+"_cal_drop").remove(vin+"_capacity")
            .remove(vin+"_avg").remove(vin+"_avg_t")
            .remove(vin+"_remaining").remove(vin+"_remaining_obs").remove(vin+"_remaining_avg_t")
            .remove(vin+"_result_end").remove(vin+"_full").remove(vin+"_charge_t").remove(vin+"_replay_from")
            .remove(vin+"_pool_km").remove(vin+"_pool_drop").remove(vin+"_pool_t").remove(vin+"_tick_t")
            // 记录重置时刻：下次行程列表刷新时，把这些"重置前已见过"的行程按其样本
            // 一次性重建进池（rebuild 模式）——重置不是丢数据，而是从头再学一遍。
            .putLong(vin+"_pool_reset", System.currentTimeMillis())
            .apply();
        try { com.byd.lite.range.RangeEstimatorV2.INSTANCE.reset(app, vin); } catch(Throwable ignored) {}
        refreshWidgets();
    }

    /** 学习数据诊断（设置页展示用）。 */
    public static String learningSummary(String vin) {
        // v2 摘要优先
        try {
            String s2=com.byd.lite.range.RangeEstimatorV2.INSTANCE.summary(app, vin);
            if (!s2.isEmpty()) return s2;
        } catch(Throwable ignored) {}
        if (app == null || !vinOk(vin)) return "";
        SharedPreferences p = data();
        double cap = Double.longBitsToDouble(p.getLong(vin+"_capacity", 0));
        double avg = Double.longBitsToDouble(p.getLong(vin+"_avg", 0));
        double sKm = Double.longBitsToDouble(p.getLong(vin+"_cal_km", 0));
        double sDrop = Double.longBitsToDouble(p.getLong(vin+"_cal_drop", 0));
        StringBuilder sb = new StringBuilder();
        double manual = manualCapacity(vin);
        if (manual > 0) sb.append("容量（手动）: ").append(round1(manual)).append(" kWh\n");
        else if (cap >= 5 && cap <= 200) sb.append("容量（学习）: ").append(round1(cap)).append(" kWh\n");
        if (avg >= 1 && avg <= 100) {
            double avgBase=Double.longBitsToDouble(p.getLong(vin+"_avg_base",0));
            double avgLong=Double.longBitsToDouble(p.getLong(vin+"_avg_long",0));
            sb.append("车端电耗: ").append(round1(avg)).append(" kWh/100km");
            if (avgBase >= 1 && avgBase <= 100) sb.append("（总电耗基准 ").append(round1(avgBase)).append("）");
            else if (avgLong >= 1 && avgLong <= 100) sb.append("（长期 ").append(round1(avgLong)).append("）");
            sb.append("\n");
        }
        if (sKm > 0) sb.append("样本: ").append(round1(sKm)).append(" km / ").append(round1(sDrop)).append("%");
        return sb.toString().trim();
    }

    private static String round1(double v) { return String.format(java.util.Locale.US, "%.1f", v); }
    /**
     * 充电事件：只记录充电节点时间，不清数据——充电后若暂无新行程，
     * 沿用充电前的行程数据继续计算；充电后的第一段新行程到来时（trip()）才切换重学。
     * 无法获取充电节点（App 未运行期间充电）时同样沿用最后一段行程数据。
     */
    public static void chargeEvent(String vin, long t) {
        if (app == null || !vinOk(vin) || t <= 0) return;
        data().edit().putLong(vin+"_charge_t", t).apply();
    }

    /**
     * 电量下降窗口：由调用方（行程拉取）从最新窗口往回选出的第一个可用窗口。
     * 窗口整体写入行程记录与样本（总里程 / 总掉电），容量与续航据此推导。
     */
    public static synchronized void tripWindow(Context context, String vin, long firstStart, long lastEnd, double totalKm, int totalDrop) {
        if (app == null) init(context);
        if (!vinOk(vin) || firstStart <= 0 || lastEnd <= firstStart || lastEnd > System.currentTimeMillis()) return;
        if (!Double.isFinite(totalKm) || totalKm < 1 || totalDrop < 2) return;
        // 样本平滑：行程列表每次刷新会因窗口进出导致 km/drop 跳变（容量随之抖动，如 38.7↔29.4）。
        // 对 km/drop 做有界缓动：每次最多向新值移动 10%（且首 Oriented 次直接采纳），
        // 压平显示波动，同时多轮刷新后仍能收敛到新样本。
        // 2026-12-27：cal 样本由 tripPool（90 天 EMA 按段累积）维护，tripWindow 只更新
        // 估算链路的时间戳（_trip_start/_trip_end/_km），不再触碰 cal——避免窗口进出覆盖池。
        data().edit()
            .putLong(vin+"_trip_start", firstStart)
            .putLong(vin+"_trip_end", lastEnd)
            .putLong(vin+"_km", Double.doubleToRawLongBits(totalKm))
            .remove(vin+"_replay_from")
            .apply();
        recompute(vin);
    }

    /**
     * 车端总电耗（kWh/100km，如「16.3度/百公里」）：长期基准水平，
     * 用于行程与当前电耗不同步时的容量推导锚定，优先于本地平滑值。
     */
    public static void baseConsumption(String vin, double base) {
        if (app == null || !vinOk(vin) || !Double.isFinite(base) || base < 1 || base > 100) return;
        data().edit().putLong(vin+"_avg_base", Double.doubleToRawLongBits(base)).apply();
    }

        /**
     * 空调会话记录：acOn false→true 记开始；true→false 记结束并保存上次会话（时间段与时长）。
     */
    public static void acObservation(String vin, long t, boolean acOn) {
        if (app == null || !vinOk(vin)) return;
        SharedPreferences p = data();
        long t0 = p.getLong(vin+"_ac_t0", 0);
        boolean on = p.getBoolean(vin+"_ac_on", false);
        if (acOn) {
            if (!on) {
                p.edit().putLong(vin+"_ac_t0", t).putBoolean(vin+"_ac_on", true).apply();
            }
        } else if (on) {
            if (t0 > 0 && t > t0) {
                p.edit()
                    .putLong(vin+"_ac_last_t0", t0)
                    .putLong(vin+"_ac_last_t1", t)
                    .apply();
            }
            p.edit().putLong(vin+"_ac_t0", 0).putBoolean(vin+"_ac_on", false).apply();
        }
    }

    /**
     * 行驶中实时递减（2026-12-28）：每次车况刷新（约 5 秒）时若车速 > 0，
     * 按速度 × 实际间隔扣减动态续航（写入 _remaining），SOC 变化时 recompute 重算校正。
     * 递减系数用电耗换算：行驶 X km 消耗电耗 avg → 续航（km）恰好也应降 X km
     * （remaining=soc*cap/avg 的定义下，里程与续航等比例），直接线性扣即可。
     */
    public static void tickDriving(Context context, String vin, int speedKmh) {
        if (app == null) init(context);
        if (!vinOk(vin)) return;
        SharedPreferences p = data();
        long now = System.currentTimeMillis();
        long lastTick = p.getLong(vin+"_tick_t", 0);
        double rem = Double.longBitsToDouble(p.getLong(vin+"_remaining", 0));
        if (rem <= 0) { p.edit().putLong(vin+"_tick_t", now).apply(); return; }
        if (lastTick <= 0 || now <= lastTick || now - lastTick > 10 * 60_000L) {
            p.edit().putLong(vin+"_tick_t", now).apply(); return;
        }
        // 里程来源优先用真实感更高的车速积分（轮询间隔内速度基本恒定；
        // 显示卡顿的真实原因是扣减值被四舍五入吞掉——remaining 是 double，
        // UI 每轮刷新都会读新值，5 秒 0.07km 的变化在整数显示下不可见。
        // 放大策略：扣减量按车速计算后不额外放大，改为 1 分钟内至少累计出可见变化
        // ——直接扣 double，UI 显示用 round，60km/h 下每分钟 -1km 可见。
        if (speedKmh <= 0 || speedKmh > 200) {
            p.edit().putLong(vin+"_tick_t", now).apply(); return;
        }
        double driven = speedKmh * (now - lastTick) / 3600_000.0;
        double next = rem - driven;
        if (next < 1) next = 1;
        p.edit()
            .putLong(vin+"_remaining", Double.doubleToRawLongBits(next))
            .putLong(vin+"_remaining_obs", p.getLong(vin+"_obs", now))
            .putLong(vin+"_tick_t", now)
            .apply();
    }

    /**
     * 容量学习样本池（2026-12-27）：按段累积"信息完整"的行程样本（km + 行程内 SOC 掉电）。
     * 每段样本做 90 天滚动 EMA 衰减（半衰期 30 天）：样本越攒越多越准、
     * 单段异常（静置损耗、SOC 量化噪声）被稀释，容量随季节/驾驶习惯缓慢演进。
     * cal（_cal_km/_cal_drop）即池的加权和，容量推导公式不变（anchor × sKm / sDrop）。
     */
    /**
     * 2026-12-27 修复重复累加：行程列表每次刷新都会带回同 20 条行程，必须按 tripId 去重——
     * 只有"池里没见过"的行程才累加（seen 集合存已累计的 tripId），并周期性清理 90 天前的旧 ID。
     */
    public static void tripPool(Context context, String vin, java.util.List<String[]> trips) {
        if (app == null || !vinOk(vin) || trips == null || trips.isEmpty()) return;
        init(context);
        SharedPreferences p = data();
        double km0 = Double.longBitsToDouble(p.getLong(vin+"_pool_km", 0));
        double drop0 = Double.longBitsToDouble(p.getLong(vin+"_pool_drop", 0));
        long lastT = p.getLong(vin+"_pool_t", 0);
        long now = System.currentTimeMillis();
        java.util.Set<String> seen = new java.util.HashSet<>(java.util.Arrays.asList(p.getString(vin+"_pool_ids", "").split(",")));
        seen.removeIf(s -> s.isEmpty());
        // 重置后重建模式：reset 之后，seen 里的"老行程"允许重新入池一次
        // （其样本本来就在，重置的意义是从头推导，而不是丢弃历史）
        long resetAt = p.getLong(vin+"_pool_reset", 0);
        boolean rebuild = resetAt > 0 && km0 <= 0 && drop0 <= 0;
        double decay = (lastT > 0 && now > lastT && !rebuild) ? Math.pow(0.5, (now - lastT) / (30.0 * 24 * 3600_000L)) : 0.0;
        double km = km0 * decay, drop = drop0 * decay;
        java.util.List<String> added = new java.util.ArrayList<>();
        for (String[] t : trips) {
            if (t.length < 3) continue;
            String id = t[0];
            if (id == null || id.isEmpty()) continue;
            if (seen.contains(id)) {
                if (rebuild) {
                    // rebuild：把该行程的样本从它的缓存副本重建（rebuild 用完后清除 reset 标记）
                    double tk, td;
                    try { tk = Double.parseDouble(t[1]); td = Double.parseDouble(t[2]); } catch (Exception e) { continue; }
                    if (tk >= 3 && tk <= 5000 && td >= 2 && td <= 100) { km += tk; drop += td; added.add(id); }
                }
                continue;
            }
            seen.add(id);
            double tk, td;
            try { tk = Double.parseDouble(t[1]); td = Double.parseDouble(t[2]); } catch (Exception e) { continue; }
            if (!(tk >= 3 && tk <= 5000 && td >= 2 && td <= 100)) { seen.remove(id); continue; }
            km += tk; drop += td;
            added.add(id);
        }
        if (rebuild && !added.isEmpty()) p.edit().remove(vin+"_pool_reset").apply();
        if (!added.isEmpty()) {
            // 保留 seen 最多 500 个 ID（最近的在前，简单 LRU：超限时丢最旧的——按加入顺序不可得，直接全量截断）
            String ids = String.join(",", seen);
            if (seen.size() > 500) {
                java.util.List<String> list = new java.util.ArrayList<>(seen);
                ids = String.join(",", list.subList(list.size() - 500, list.size()));
            }
            p.edit()
                .putLong(vin+"_pool_km", Double.doubleToRawLongBits(km))
                .putLong(vin+"_pool_drop", Double.doubleToRawLongBits(drop))
                .putLong(vin+"_pool_t", now)
                .putString(vin+"_pool_ids", ids)
                // cal 即池（容量推导/学习卡直接读这两个键）
                .putLong(vin+"_cal_km", Double.doubleToRawLongBits(km))
                .putLong(vin+"_cal_drop", Double.doubleToRawLongBits(drop))
                .apply();
            recompute(vin);
        }
    }

    /** 上次空调会话摘要："19:50 - 20:05（15 分钟）"；无记录返回空串。 */
    public static String lastAcSession(String vin) {
        if (app == null || !vinOk(vin)) return "";
        SharedPreferences p = data();
        long t0 = p.getLong(vin+"_ac_last_t0", 0);
        long t1 = p.getLong(vin+"_ac_last_t1", 0);
        if (t0 <= 0 || t1 <= t0) return "";
        java.text.SimpleDateFormat hm = new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault());
        long min = (t1 - t0) / 60000L;
        return hm.format(new java.util.Date(t0)) + " - " + hm.format(new java.util.Date(t1)) + "（" + min + " 分钟）";
    }

    /**
     * 充电功率积分：估算最近一次充电的充入电量（kWh = kW × 小时）。
     * 充电开始（false→true）清零累计；充电期间按上次功率 × 间隔累加；结束（true→false）保存为最近一次。
     */
    public static void chargeObservation(String vin, long t, boolean charging, double powerKw) {
        if (app == null || !vinOk(vin)) return;
        SharedPreferences p = data();
        double lastP = Double.longBitsToDouble(p.getLong(vin+"_chg_p", 0));
        long lastT = p.getLong(vin+"_chg_t", 0);
        double acc = Double.longBitsToDouble(p.getLong(vin+"_chg_acc", 0));
        boolean lastCharging = p.getBoolean(vin+"_chg_on", false);
        if (charging) {
            if (!lastCharging) acc = 0;  // 新充电会话
            if (lastT > 0 && lastP > 0 && t > lastT && t - lastT < 6 * 3600_000L) {
                acc += lastP * (t - lastT) / 3600_000.0;
            }
            p.edit()
                .putLong(vin+"_chg_p", Double.doubleToRawLongBits(powerKw))
                .putLong(vin+"_chg_t", t)
                .putLong(vin+"_chg_acc", Double.doubleToRawLongBits(acc))
                .putBoolean(vin+"_chg_on", true)
                .apply();
        } else if (lastCharging) {
            // 结束前补最后一段
            if (lastT > 0 && lastP > 0 && t > lastT && t - lastT < 6 * 3600_000L) {
                acc += lastP * (t - lastT) / 3600_000.0;
            }
            if (acc > 0.1) {
                p.edit().putLong(vin+"_chg_last", Double.doubleToRawLongBits(acc)).apply();
            }
            p.edit()
                .putLong(vin+"_chg_p", 0)
                .putLong(vin+"_chg_t", 0)
                .putLong(vin+"_chg_acc", 0)
                .putBoolean(vin+"_chg_on", false)
                .apply();
        }
    }

    /** 最近一次充入电量（kWh）；正在充电时返回当前会话累计。 */
    public static double lastChargeKwh(String vin) {
        if (app == null || !vinOk(vin)) return -1;
        SharedPreferences p = data();
        if (p.getBoolean(vin+"_chg_on", false)) {
            return Double.longBitsToDouble(p.getLong(vin+"_chg_acc", 0));
        }
        return Double.longBitsToDouble(p.getLong(vin+"_chg_last", 0));
    }

    /** Recent-50km average consumption (kWh/100km) from the same cloud status response. */
    public static void consumption(String vin, long t, double avg) {
        if (app == null || !vinOk(vin) || t<=0 || !Double.isFinite(avg) || avg<1 || avg>100) return;
        // 滚动平均：车端“最近50km”本身是滑动窗口，单次值受短期工况（暖风高峰/拥堵）影响波动大。
        // 取最近 5 次上报的均值作为 avg，平滑尖峰；容量推导（avg*sKm/sDrop）也随之更稳。
        SharedPreferences p=data();
        String hist=p.getString(vin+"_avg_hist","");
        java.util.List<Double> samples=new java.util.ArrayList<Double>();
        if (hist!=null && !hist.isEmpty()) {
            for (String s : hist.split(",")) {
                try { double v=Double.parseDouble(s); if (v>=1 && v<=100) samples.add(v); } catch (Exception ignored) {}
            }
        }
        samples.add(avg);
        while (samples.size()>5) samples.remove(0);
        double sum=0; for (double v : samples) sum+=v;
        double smooth=sum/samples.size();
        StringBuilder sb=new StringBuilder();
        for (double v : samples) { if (sb.length()>0) sb.append(','); sb.append(v); }
        // 长期电耗（慢速平滑，用于容量推导锚定）：冬夏短期工况尖峰不虚增容量
        double prevLong=Double.longBitsToDouble(data().getLong(vin+"_avg_long",0));
        double longAvg=(!Double.isFinite(prevLong)||prevLong<1||prevLong>100)?smooth:(prevLong*0.95+smooth*0.05);
        data().edit().putLong(vin+"_avg",Double.doubleToRawLongBits(smooth))
            .putLong(vin+"_avg_t",t)
            .putLong(vin+"_avg_long",Double.doubleToRawLongBits(longAvg))
            .putString(vin+"_avg_hist",sb.toString()).apply();
        recompute(vin);
    }
    public static double avgFor(String vin) {
        if (app == null || !vinOk(vin)) return -1;
        double avg=Double.longBitsToDouble(data().getLong(vin+"_avg",0));
        return Double.isFinite(avg) && avg>=1 && avg<=100 ? avg : -1;
    }
    public static int socFor(String vin) {
        if (app == null || !vinOk(vin)) return -1;
        int soc=data().getInt(vin+"_soc",-1);
        return soc>=0 && soc<=100 ? soc : -1;
    }
    public static double remainingFor(String vin) {
        if (app == null || !vinOk(vin)) return -1;
        SharedPreferences p=data();
        if (p.getLong(vin+"_result_end",0)<=0 || p.getLong(vin+"_remaining_obs",0)<=0) return -1;
        double v=Double.longBitsToDouble(p.getLong(vin+"_remaining",0));
        return Double.isFinite(v) && v>0 && v<=3000 ? v : -1;
    }
    private static synchronized void recompute(String vin) {
        SharedPreferences p=data(); long start=p.getLong(vin+"_trip_start",0), end=p.getLong(vin+"_trip_end",0);
        if (start<=0 || end<=start) return;
        double km=Double.longBitsToDouble(p.getLong(vin+"_km",0));
        double avg=Double.longBitsToDouble(p.getLong(vin+"_avg",0));
        long avgT=p.getLong(vin+"_avg_t",0);
        int soc=p.getInt(vin+"_soc",-1);
        long obs=p.getLong(vin+"_obs",0);
        try (com.byd.lite.trip.BatteryHistory h=new com.byd.lite.trip.BatteryHistory(app)) {
            com.byd.lite.trip.RangeEstimator.Result r=h.estimate(vin,start,end,km);
            SharedPreferences.Editor e=p.edit();
            long prevEnd=p.getLong(vin+"_result_end",0);
            double cap=Double.longBitsToDouble(p.getLong(vin+"_capacity",0));
            boolean capValid=cap>=5 && cap<=200;
            double manual=manualCapacity(vin);
            if (manual>0) { cap=manual; capValid=true; }
            double full=-1;
            // 容量推导：只依赖 tripWindow 维护的样本（sKm/sDrop）与长期电耗锚定（avgBase/avgLong）。
            // 2026-12-27 修复：此前嵌在 estimate(r)!=null 分支内——重置学习后云端重放的历史窗口
            // （如跨两天的行程）样本间隔超过 TRIP_MAX_GAP_MS 导致 estimate 返回 null，容量被跳过，
            // 学习卡一直显示不出容量。样本本身有效即可推导，与本段行程的 estimate 是否有效无关。
            double sKm=Double.longBitsToDouble(p.getLong(vin+"_cal_km",0));
            double sDrop=Double.longBitsToDouble(p.getLong(vin+"_cal_drop",0));
            double avgBase=Double.longBitsToDouble(p.getLong(vin+"_avg_base",0));
            double avgLong=Double.longBitsToDouble(p.getLong(vin+"_avg_long",0));
            // 2026-12-27 调整：锚定电耗优先近期值（avg）→ 本地慢速平滑（avg_long）→ 车端总电耗（avg_base）。
            // 实测车端"总电耗"(avg_base=16.3) 口径比真实行驶电耗低（元EV 冬季实际约 20-23），
            // 把 42kWh 车的容量压到 32；用近期电耗锚定推导的容量更接近真值。
            double anchor=(avg>=1&&avg<=100)?avg:((avgLong>=1&&avgLong<=100)?avgLong:avgBase);
            if (Double.isFinite(sKm) && sKm>=1 && sKm<=5000 &&
                Double.isFinite(sDrop) && sDrop>=2 && sDrop<=500 &&
                Double.isFinite(anchor) && anchor>=1 && anchor<=100 && sDrop>0) {
                double derived=anchor*sKm/sDrop;
                if (derived>=5 && derived<=200) {
                    cap=derived; capValid=true;
                    e.putLong(vin+"_capacity",Double.doubleToRawLongBits(cap));
                    // 样本有效即视为学习结果有效：RangePolicy 的 tripEnd 判断需要 _result_end，
                    // 之前只在 estimate 有效的分支写（跨天窗口 estimate null 时不写），
                    // 导致首页/小组件回退到原车续航。
                    e.putLong(vin+"_result_end",end);
                }
            }
            if (r!=null && Double.isFinite(r.fullRangeKm) && r.fullRangeKm>=1 && r.fullRangeKm<=3000) {
                e.putLong(vin+"_result_end",end);
                if (capValid && Double.isFinite(avg) && avg>=1 && avg<=100) full=cap*100.0/avg;
                else full=r.fullRangeKm;
                if (full>=1) e.putLong(vin+"_full",Double.doubleToRawLongBits(full));
            }
            // Dynamic range: current SOC * capacity / latest 50km average consumption.
            // Updated on every cloud status refresh (also while driving), using only the
            // last completed trip to learn capacity and the latest SOC/average for projection.
            double remaining=-1;
            if (soc>=0 && soc<=100) {
                if (capValid && Double.isFinite(avg) && avg>=1 && avg<=100) remaining=soc*cap/avg;
                else if (full>=1) remaining=full*soc/100.0;
            }
            if (remaining>0 && remaining<=3000 && obs>0) {
                e.putLong(vin+"_remaining",Double.doubleToRawLongBits(remaining));
                e.putLong(vin+"_remaining_obs",obs);
                e.putLong(vin+"_remaining_avg_t",avgT);
            } else {
                e.remove(vin+"_remaining").remove(vin+"_remaining_obs").remove(vin+"_remaining_avg_t");
            }
            e.apply();
        } catch (Exception ignored) { /* Keep last valid result until its own expiry. */ }
        refreshWidgets();
    }
    public static String text(int original, String vin) {
        String fallback=original+" km";
        if(app==null) return fallback;
        try {
            if (!app.getSharedPreferences("byd_range_estimate",0).getBoolean("use_estimated_range",false)) return fallback;
            if (!vinOk(vin)) return fallback;
            SharedPreferences p=data();
            long end=p.getLong(vin+"_result_end",0);
            double remaining=Double.longBitsToDouble(p.getLong(vin+"_remaining",0));
            int value=RangePolicy.estimate(System.currentTimeMillis(),p.getLong(vin+"_remaining_obs",0),p.getInt(vin+"_soc",-1),p.getBoolean(vin+"_noncharging",false),end,remaining);
            return value<0 ? fallback : value+" km";
        } catch (Exception ignored) { return fallback; }
    }
    /** Widget variant: no space between number and unit, matching the widget's "82%" battery style. */
    public static String compactText(int original, String vin) {
        return text(original, vin).replace(" ", "");
    }
    /** Compact single-line variant used only by the fixed-height home vehicle card. */
    public static String homeText(int original, String vin) {
        // v2：优先用独立估算器（不依赖行程）；数据不足回退旧链路/原车值
        try {
            int v2=com.byd.lite.range.RangeEstimatorV2.INSTANCE.estimate(app, vin);
            if (v2 >= 1) {
                boolean enabled=app.getSharedPreferences("byd_range_estimate",0).getBoolean("use_estimated_range",false);
                if (enabled) return v2+" km·动态";
            }
        } catch(Throwable ignored) {}
        String fallback=original+" km";
        if(app==null) return original+" km";
        try {
            if (!app.getSharedPreferences("byd_range_estimate",0).getBoolean("use_estimated_range",false)) return original+" km";
            if (!vinOk(vin)) return fallback;
            SharedPreferences p=data();
            double remaining=Double.longBitsToDouble(p.getLong(vin+"_remaining",0));
            int value=RangePolicy.estimate(System.currentTimeMillis(),p.getLong(vin+"_remaining_obs",0),p.getInt(vin+"_soc",-1),p.getBoolean(vin+"_noncharging",false),p.getLong(vin+"_result_end",0),remaining);
            return value<0 ? fallback : value+" km·动态";
        } catch (Exception ignored) { return fallback; }
    }
    public static void refreshWidgets() {
        if (app == null) return;
        AppWidgetManager mgr = AppWidgetManager.getInstance(app);
        for (String name : new String[]{"com.byd.lite.widget.VehicleWidgetProvider", "com.byd.lite.widget.VehicleWidgetSmallProvider"}) {
            ComponentName component = new ComponentName(app, name);
            int[] ids = mgr.getAppWidgetIds(component);
            if (ids.length == 0) continue;
            Intent i = new Intent(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
            i.setComponent(component);
            i.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids);
            app.sendBroadcast(i);
        }
    }
}
