package com.byd.lite.ui.ac

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import android.util.Log
import com.byd.lite.data.CarController
import com.byd.lite.data.ControlCommand
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 预约开空调的执行与自诊断。
 *
 * 原实现完全静默：成功、失败（云端返回非 0、网络异常、busy 被占用）都不留任何记录，
 * 无从判断“为什么没生效”。这里接管 AcScheduleReceiver：
 *
 *  - 把每次触发的时间、参数、发送耗时、云端返回结果 / 异常写进 byd_lite_ac_diag
 *    偏好文件并打日志；
 *  - 持有一小段 PARTIAL_WAKE_LOCK，避免发命令途中进程被冻结；
 *  - 执行完再调 AcScheduler.apply 重排下一次（与原实现一致）；
 *  - 一次性预约执行完自动关闭 enabled（与原实现一致）。
 */
object AcDiag {
    private const val TAG = "BYDLite"
    private const val PREF_DIAG = "byd_lite_ac_diag"
    private const val PREF_SCHED = "byd_lite_ac_schedule"

    private fun fmt(ms: Long): String =
        SimpleDateFormat("MM-dd HH:mm:ss", Locale.getDefault()).format(Date(ms))

    private fun put(context: Context, key: String, value: String?) {
        try {
            context.getSharedPreferences(PREF_DIAG, Context.MODE_PRIVATE)
                .edit().putString(key, value).apply()
        } catch (_: Throwable) {
        }
    }

    /** 时长档位 → 云端 timeSpan（10→1, 15→2, 20→3, 25→4, 30→5）。 */
    private fun span(min: Int): Int = when (min) {
        15 -> 2
        20 -> 3
        25 -> 4
        30 -> 5
        else -> 1
    }

    /** 由 AcScheduleReceiver.onReceive 直接转入（smali 已改）。 */
    @JvmStatic
    fun onReceive(receiver: BroadcastReceiver?, context0: Context?, intent: Intent?) {
        val context = context0?.applicationContext ?: return
        val dryRun = try {
            intent?.getBooleanExtra("dry_run", false) ?: false
        } catch (_: Throwable) {
            false
        }
        val pending = try {
            receiver?.goAsync()
        } catch (_: Throwable) {
            null
        }
        val now = System.currentTimeMillis()
        Log.w(TAG, "ac schedule fired " + fmt(now))
        try {
            val p = context.getSharedPreferences(PREF_DIAG, Context.MODE_PRIVATE)
            p.edit()
                .putInt("run_count", p.getInt("run_count", 0) + 1)
                .putLong("last_trigger_ms", now)
                .putString("last_trigger_at", fmt(now))
                .remove("last_error")
                .remove("last_result")
                .remove("last_result_at")
                .remove("last_params")
                .remove("last_finish_at")
                .apply()
        } catch (_: Throwable) {
        }
        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            run(context, pending, dryRun)
        }
    }

    private suspend fun run(context: Context, pending: BroadcastReceiver.PendingResult?, dryRun: Boolean) {
        var wl: PowerManager.WakeLock? = null
        var completed = false
        try {
            try {
                val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
                wl = pm?.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "bydlite:ac_schedule")
                wl?.acquire(3 * 60_000L)
            } catch (_: Throwable) {
            }

            val sp = context.getSharedPreferences(PREF_SCHED, Context.MODE_PRIVATE)
            val enabled = sp.getBoolean("enabled", false)
            val tempC = sp.getInt("tempC", 24)
            val cycleMode = sp.getInt("cycleMode", 1)
            val durationMin = sp.getInt("durationMin", 30)
            val repeat = sp.getString("repeat", "ONCE") ?: "ONCE"
            val plan = "enabled=$enabled temp=${tempC}C cycle=$cycleMode dur=$durationMin repeat=$repeat"
            put(context, "last_plan", plan)
            Log.w(TAG, "ac schedule plan " + plan)
            if (!enabled) {
                put(context, "last_result", "skipped: enabled=false")
                Log.w(TAG, "ac schedule skip (disabled)")
                completed = true
                return
            }

            CarController.ensureInit(context)
            put(context, "last_busy_before", try {
                CarController.busy.value.toString()
            } catch (_: Throwable) {
                "?"
            })
            put(context, "last_pre_status", try {
                CarController.status.value
            } catch (_: Throwable) {
                ""
            })
            put(context, "last_state_before", try {
                CarController.state.value.toString()
            } catch (_: Throwable) {
                "?"
            })

            val params = JSONObject()
            params.put("mainSettingTemp", (tempC - 16).coerceIn(1, 17))
            params.put("cycleMode", cycleMode)
            params.put("remoteMode", 4)
            params.put("copilotSettingTemp", 0)
            params.put("timeSpan", span(durationMin))
            params.put("ventilateStatus", 2)
            put(context, "last_params", params.toString())
            Log.w(TAG, "ac schedule send " + params)

            if (dryRun) {
                put(context, "last_result_at", fmt(System.currentTimeMillis()))
                put(context, "last_result", "dry_run: skipped send")
                Log.w(TAG, "ac schedule dry run, skip send")
                completed = true
                return
            }
            val t0 = System.currentTimeMillis()
            val result = CarController.send(ControlCommand.AC_ON, params)
            val cost = System.currentTimeMillis() - t0
            val rClass = result?.javaClass?.simpleName ?: "null"
            val rText = result?.toString() ?: "null"
            put(context, "last_result_at", fmt(System.currentTimeMillis()))
            put(context, "last_result", rClass + " " + rText)
            put(context, "last_cost_ms", cost.toString())
            put(context, "last_state_after", try {
                CarController.state.value.toString()
            } catch (_: Throwable) {
                "?"
            })
            put(context, "last_status_after", try {
                CarController.status.value
            } catch (_: Throwable) {
                ""
            })
            Log.w(TAG, "ac schedule result " + cost + "ms " + rClass + " " + rText)
            completed = true
        } catch (t: Throwable) {
            Log.w(TAG, "ac schedule exception", t)
            put(context, "last_error", t.javaClass.name + ": " + t.message)
        } finally {
            try {
                if (completed) {
                    val sp = context.getSharedPreferences(PREF_SCHED, Context.MODE_PRIVATE)
                    if (sp.getString("repeat", "ONCE") == "ONCE") {
                        sp.edit().putBoolean("enabled", false).apply()
                    }
                }
                AcScheduler.apply(context)
            } catch (t: Throwable) {
                Log.w(TAG, "ac schedule rearm failed", t)
            }
            put(context, "last_finish_at", fmt(System.currentTimeMillis()))
            try {
                pending?.finish()
            } catch (_: Throwable) {
            }
            try {
                wl?.release()
            } catch (_: Throwable) {
            }
        }
    }
}
