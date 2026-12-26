package com.byd.lite.data

import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothA2dp
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothHeadset
import android.bluetooth.BluetoothProfile
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * 车机蓝牙主动回连：
 * 远程开空调成功后（车辆即将上电启动），在窗口期内循环扫描经典蓝牙；
 * 发现已配对的车机蓝牙信号时，通过 A2DP/Headset 代理主动发起连接，
 * 解决「车机上电后系统不自动回连、上车需手动连蓝牙」的问题。
 */
object CarBluetoothLinker {
    private const val TAG = "CarBluetoothLinker"
    private const val WINDOW_MS = 30 * 60_000L       // 开空调后 30 分钟内扫描
    private const val SCAN_INTERVAL_MS = 15_000L    // 每 15 秒一轮发现
    private var windowJob: Job? = null
    private var receiverRegistered = false

    /** 开空调成功后调用：启动窗口期扫描。 */
    fun start(context: Context) {
        val app = context.applicationContext
        if (!hasPermissions(app)) {
            Log.w(TAG, "no BLUETOOTH_SCAN/CONNECT permission, skip")
            return
        }
        stop()
        registerReceiver(app)
        windowJob = CoroutineScope(SupervisorJob() + Dispatchers.Main).launch {
            val deadline = System.currentTimeMillis() + WINDOW_MS
            Log.w(TAG, "bluetooth link window start (${WINDOW_MS / 60000} min)")
            while (System.currentTimeMillis() < deadline) {
                try {
                    val adapter = BluetoothAdapter.getDefaultAdapter()
                    if (adapter != null && adapter.isEnabled && !adapter.isDiscovering) {
                        adapter.startDiscovery()
                    }
                } catch (_: Throwable) {
                }
                delay(SCAN_INTERVAL_MS)
            }
            Log.w(TAG, "bluetooth link window end")
            stop()
        }
    }

    fun stop() {
        windowJob?.cancel()
        windowJob = null
    }

    private fun hasPermissions(context: Context): Boolean =
        if (Build.VERSION.SDK_INT >= 31) {
            context.checkSelfPermission(Manifest.permission.BLUETOOTH_SCAN) == PackageManager.PERMISSION_GRANTED &&
                context.checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED
        } else true

    @SuppressLint("MissingPermission")
    private fun registerReceiver(app: Context) {
        if (receiverRegistered) return
        val filter = IntentFilter().apply {
            addAction(BluetoothDevice.ACTION_FOUND)
            addAction(BluetoothDevice.ACTION_ACL_CONNECTED)
        }
        app.registerReceiver(receiver, filter)
        receiverRegistered = true
    }

    private fun unregister(app: Context) {
        if (!receiverRegistered) return
        try { app.unregisterReceiver(receiver) } catch (_: Throwable) {}
        receiverRegistered = false
    }

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            when (intent.action) {
                BluetoothDevice.ACTION_FOUND -> {
                    val device = if (Build.VERSION.SDK_INT >= 33) {
                        intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE, BluetoothDevice::class.java)
                    } else {
                        @Suppress("DEPRECATION")
                        intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE)
                    } ?: return
                    handleFound(context.applicationContext, device)
                }
                BluetoothDevice.ACTION_ACL_CONNECTED -> stop()
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun handleFound(app: Context, device: BluetoothDevice) {
        try {
            if (device.bondState != BluetoothDevice.BOND_BONDED) return  // 只处理已配对设备
            val adapter = BluetoothAdapter.getDefaultAdapter() ?: return
            // 已配对且出现在发现结果中（在附近且可连接）→ 主动连 A2DP + Headset
            if (!adapter.isEnabled) return
            Log.w(TAG, "found bonded device, connecting: ${device.name}")
            connectProfile(app, adapter, device, BluetoothProfile.A2DP)
            connectProfile(app, adapter, device, BluetoothProfile.HEADSET)
        } catch (_: Throwable) {
        }
    }

    @SuppressLint("MissingPermission")
    private fun connectProfile(app: Context, adapter: BluetoothAdapter, device: BluetoothDevice, profile: Int) {
        try {
            adapter.getProfileProxy(app, object : BluetoothProfile.ServiceListener {
                override fun onServiceConnected(profileId: Int, proxy: BluetoothProfile) {
                    try {
                        val method = proxy.javaClass.getMethod("connect", BluetoothDevice::class.java)
                        method.isAccessible = true
                        method.invoke(proxy, device)
                        Log.w(TAG, "connect($profile) invoked for ${device.name}")
                    } catch (t: Throwable) {
                        Log.w(TAG, "connect($profile) reflect failed: ${t.message}")
                    } finally {
                        try { adapter.closeProfileProxy(profileId, proxy) } catch (_: Throwable) {}
                    }
                }

                override fun onServiceDisconnected(profileId: Int) {}
            }, profile)
        } catch (_: Throwable) {
        }
    }
}
