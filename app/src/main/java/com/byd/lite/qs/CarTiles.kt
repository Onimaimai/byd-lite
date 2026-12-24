package com.byd.lite.qs

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import com.byd.lite.R
import com.byd.lite.data.CarController
import com.byd.lite.data.ControlCommand
import kotlinx.coroutines.CompletableJob
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus

/**
 * 磁贴基类：乐观切换 + 发指令 + 回真状态。
 */
abstract class BaseCarTileService : TileService() {
    protected val job: CompletableJob = SupervisorJob()
    protected val scope = CoroutineScope(job + Dispatchers.Main.immediate)

    override fun onStartListening() {
        CarController.ensureInit(this)
        updateTile()
    }

    override fun onTileAdded() {
        CarController.ensureInit(this)
        updateTile()
    }

    override fun onClick() {
        CarController.ensureInit(this)
        if (CarController.busy.value) return
        onOptimisticToggle()
        scope.launch {
            sendCommand()
            updateTile()
        }
    }

    override fun onDestroy() {
        scope.cancel()
        job.cancel()
    }

    protected fun apply(iconRes: Int, active: Boolean, label: String) {
        val tile = qsTile ?: return
        tile.state = if (active) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.label = label
        tile.icon = android.graphics.drawable.Icon.createWithResource(this, iconRes)
        tile.updateTile()
    }

    protected fun toggleLock() {
        val locked = CarController.currentState().locked
        scope.launch { CarController.send(if (locked) ControlCommand.UNLOCK else ControlCommand.LOCK) }
    }

    protected fun toggleAc() {
        val acOn = CarController.currentState().acOn
        scope.launch { CarController.send(if (acOn) ControlCommand.AC_OFF else ControlCommand.AC_ON) }
    }

    protected fun findCar() {
        scope.launch { CarController.send(ControlCommand.FIND_CAR) }
    }

    protected abstract fun onOptimisticToggle()

    protected abstract suspend fun sendCommand()

    protected abstract fun updateTile()
}

class CarLockTileService : BaseCarTileService() {
    override fun onOptimisticToggle() {
        apply(R.drawable.ic_st_car, CarController.currentState().locked, "车门")
    }

    override suspend fun sendCommand() = toggleLock()

    override fun updateTile() {
        apply(R.drawable.ic_st_car, !CarController.currentState().locked, "车门")
    }
}

class CarAcTileService : BaseCarTileService() {
    override fun onOptimisticToggle() {
        apply(R.drawable.ic_tile_ac, !CarController.currentState().acOn, "空调")
    }

    override suspend fun sendCommand() = toggleAc()

    override fun updateTile() {
        apply(R.drawable.ic_tile_ac, CarController.currentState().acOn, "空调")
    }
}

class FindCarTileService : BaseCarTileService() {
    override fun onOptimisticToggle() {
        // 寻车为瞬时动作，不翻转状态
    }

    override suspend fun sendCommand() = findCar()

    override fun updateTile() {
        val tile = qsTile ?: return
        tile.label = "寻车"
        tile.icon = android.graphics.drawable.Icon.createWithResource(this, R.drawable.ic_tile_find)
        tile.state = Tile.STATE_INACTIVE
        tile.updateTile()
    }
}
