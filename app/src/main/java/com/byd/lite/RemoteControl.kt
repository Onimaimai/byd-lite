package com.byd.lite

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import com.byd.lite.data.CarController
import com.byd.lite.data.ControlCommand
import com.byd.lite.widget.WidgetContract

/**
 * 内部广播入口：com.byd.lite.action.INTERNAL_CONTROL → 转给小组件指令处理。
 */
class InternalControlReceiver : com.byd.lite.widget.BaseVehicleWidgetProvider() {
    override fun onReceive(context: Context, intent: Intent) {
        RcLog.log("receiver onReceive")
        val commandId = intent.getStringExtra(WidgetContract.EXTRA_COMMAND)
        val forward = Intent(context, InternalControlReceiver::class.java).apply {
            action = WidgetContract.ACTION_CONTROL
            putExtra(WidgetContract.EXTRA_COMMAND, commandId)
        }
        super.onReceive(context, forward)
    }
}

/** 兼容 v1.x 的占位接收器。 */
class RemoteControlReceiver : com.byd.lite.widget.BaseVehicleWidgetProvider()

/**
 * ContentProvider 外部调用入口：content://com.byd.lite.remote
 * call(method 任意, arg = 命令 id 字符串) → Bundle("result" = 结果文本)
 */
class RemoteControlProvider : android.content.ContentProvider() {
    override fun onCreate(): Boolean = true

    override fun call(method: String, arg: String?, extras: Bundle?): Bundle? {
        val context = context ?: return null
        return try {
            CarController.ensureInit(context)
            val command = ControlCommand.fromId(arg)
            val result: String = if (command == null) {
                "unknown command"
            } else {
                kotlinx.coroutines.runBlocking { CarController.send(command) }.toString()
            }
            Bundle().apply { putString("result", result) }
        } catch (t: Throwable) {
            Bundle().apply { putString("result", t.toString()) }
        }
    }

    override fun query(
        uri: android.net.Uri,
        projection: Array<out String>?,
        selection: String?,
        selectionArgs: Array<out String>?,
        sortOrder: String?,
    ): android.database.Cursor? = null

    override fun getType(uri: android.net.Uri): String? = null

    override fun insert(uri: android.net.Uri, values: android.content.ContentValues?): android.net.Uri? = null

    override fun delete(uri: android.net.Uri, selection: String?, selectionArgs: Array<out String>?): Int = 0

    override fun update(
        uri: android.net.Uri,
        values: android.content.ContentValues?,
        selection: String?,
        selectionArgs: Array<out String>?,
    ): Int = 0
}

/**
 * Service 外部调用入口：startService(Intent extra EXTRA_COMMAND = 命令 id)。
 */
class RemoteControlService : android.app.Service() {
    override fun onBind(intent: Intent?): android.os.IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        RcLog.log("svc onStartCommand")
        val commandId = intent?.getStringExtra(WidgetContract.EXTRA_COMMAND)
        if (commandId != null) {
            Thread({
                try {
                    val command = ControlCommand.fromId(commandId)
                    if (command == null) {
                        RcLog.log("unknown command")
                    } else {
                        val final = kotlinx.coroutines.runBlocking { CarController.send(command) }
                        RcLog.log("send result: $final")
                    }
                } catch (t: Throwable) {
                    RcLog.log(t.toString() ?: "error")
                }
            }, "byd-remote").start()
        }
        android.os.Handler(mainLooper).postDelayed({ stopSelf() }, 15_000)
        return START_REDELIVER_INTENT
    }
}

/**
 * 透明 Activity 外部调用入口：带 extra EXTRA_COMMAND 启动，自动发指令后消失。
 */
class RemoteControlActivity : android.app.Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val commandId = intent?.getStringExtra(WidgetContract.EXTRA_COMMAND)
        if (commandId != null) {
            Thread({
                val ctx = (applicationContext ?: this)
                try {
                    CarController.ensureInit(ctx)
                    var attempt = 0
                    while (attempt < 30) {
                        attempt++
                        val command = ControlCommand.fromId(commandId)
                        if (command != null) {
                            val final = kotlinx.coroutines.runBlocking { CarController.send(command) }
                            RcLog.log(final.toString())
                            if (!final.toString().contains("控制器未初始化")) break
                        } else {
                            break
                        }
                        Thread.sleep(300)
                    }
                } catch (t: Throwable) {
                    RcLog.log(t.toString() ?: "error")
                } finally {
                    runOnUiThread { finishAndRemoveTask() }
                }
            }, "byd-remote-act").start()
        }
        android.os.Handler(mainLooper).postDelayed({ finishAndRemoveTask() }, 25_000)
    }
}
