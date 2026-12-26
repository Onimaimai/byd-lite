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
 * 车机蓝牙主动回连（状态驱动版）：
 * - 车辆状态为启动（云端 acOn=true，远程开空调后整车上电）期间持续扫描
 * - 扫描到已配置的车机蓝牙（目标设备）时通过 A2DP/Headset 反射连接
 * - 目标设备 ACL 连接成功 → 停止扫描
 * - 蓝牙断开且车辆仍为启动状态 → 恢复扫描
 * - 目标设备由用户在设置页从已配对设备中选择（prefs: car_bt_mac / car_bt_name）
 */
object CarBluetoothLinker {
    private const val TAG = "CarBluetoothLinker"
    private const val PREFS = "car_bluetooth"
    private const val KEY_MAC = "car_bt_mac"
    private const val KEY_NAME = "car_bt_name"
    private const val SCAN_INTERVAL_MS = 15_000L

    @Volatile private var vehicleActive = false
    private var scanJob: Job? = null
    private var receiverRegistered = false

    fun targetMac(context: Context): String =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_MAC, "") ?: ""

    fun targetName(context: Context): String =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_NAME, "") ?: ""

    fun setTarget(context: Context, mac: String, name: String) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putString(KEY_MAC, mac).putString(KEY_NAME, name).apply()
    }

    /** 车辆状态变化时调用：active=true（启动/空调开启）开始扫描，false 停止。 */
    fun setVehicleActive(context: Context, active: Boolean) {
        vehicleActive = active
        if (active) {
            val app = context.applicationContext
            if (targetMac(app).isBlank()) {
                Log.w(TAG, "no car bluetooth target configured, skip")
                return
            }
            if (!hasPermissions(app)) return
            registerReceiver(app)
            startScanLoop()
        } else {
            stopScanLoop()
        }
    }

    private fun startScanLoop() {
        if (scanJob?.isActive == true) return
        scanJob = CoroutineScope(SupervisorJob() + Dispatchers.Main).launch {
            Log.w(TAG, "scan loop start")
            while (vehicleActive) {
                try {
                    val adapter = BluetoothAdapter.getDefaultAdapter()
                    if (adapter != null && adapter.isEnabled && !adapter.isDiscovering) {
                        adapter.startDiscovery()
                    }
                } catch (_: Throwable) {
                }
                delay(SCAN_INTERVAL_MS)
            }
            Log.w(TAG, "scan loop end")
        }
    }

    private fun stopScanLoop() {
        scanJob?.cancel()
        scanJob = null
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
            addAction(BluetoothDevice.ACTION_ACL_DISCONNECTED)
        }
        app.registerReceiver(receiver, filter)
        receiverRegistered = true
    }

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val app = context.applicationContext
            val device = if (Build.VERSION.SDK_INT >= 33) {
                intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE, BluetoothDevice::class.java)
            } else {
                @Suppress("DEPRECATION")
                intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE)
            }
            val mac = device?.address ?: return
            when (intent.action) {
                BluetoothDevice.ACTION_FOUND -> {
                    if (mac == targetMac(app)) {
                        Log.w(TAG, "target found, connecting")
                        connectDevice(app, device)
                    }
                }
                BluetoothDevice.ACTION_ACL_CONNECTED -> {
                    if (mac == targetMac(app)) {
                        Log.w(TAG, "target connected, stop scanning")
                        stopScanLoop()
                    }
                }
                BluetoothDevice.ACTION_ACL_DISCONNECTED -> {
                    if (mac == targetMac(app) && vehicleActive) {
                        Log.w(TAG, "target disconnected while active, resume scanning")
                        startScanLoop()
                    }
                }
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun connectDevice(app: Context, device: BluetoothDevice) {
        try {
            val adapter = BluetoothAdapter.getDefaultAdapter() ?: return
            if (!adapter.isEnabled) return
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
                        Log.w(TAG, "connect($profile) invoked")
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
