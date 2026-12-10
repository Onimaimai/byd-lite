# 架构与组件

## 应用骨架

- 入口：`com.byd.lite.MainActivity`（单 Activity，`singleTop`，Compose 宿主）。
- Application：`BydLiteApp`，`onCreate` 里初始化 `CarController`。
- UI：`ui/AppRootKt`（根导航 + 首次启动登录弹窗 `FirstLaunchLoginDialogKt`）、`ui/home/HomeScreenKt`、`ui/settings/SettingsScreenKt`、`ui/ac/ScheduleScreenKt`、`ui/charge/ChargeGuardPageKt`。
- 状态中枢：`data/CarController`（单例，`StateFlow<VehicleState>`），`data/BaseCarDataSource` 定义数据源接口，`MockCarDataSource` 与 `cloud/CloudCarDataSource` 两个实现，`SourceMode` 决定用哪个。

## 主要组件（AndroidManifest）

| 类型 | 类 | 说明 |
| --- | --- | --- |
| Activity | `MainActivity` | 主界面 |
| Activity | `RemoteControlActivity` | 透明、无历史栈，供外部一键调用后立即退出 |
| Activity | `charge.ChargeGuardSettingsActivity` | 充电守护设置页 |
| Service | `RemoteControlService` | 接收 `EXTRA_COMMAND`，起线程发命令，15 秒后自停 |
| Service | `qs.CarLockTileService` / `qs.CarAcTileService` / `qs.FindCarTileService` | 三个快捷设置磁贴（锁车、空调、寻车） |
| Receiver | `widget.VehicleWidgetProvider` / `widget.VehicleWidgetSmallProvider` | 桌面小组件（大/小两套），处理 `ACTION_CONTROL` / `ACTION_REFRESH` |
| Receiver | `charge.ChargeGuardReceiver` | 开机启动，注册充电守护 |
| Receiver | `ui.ac.AcScheduleReceiver` | 空调定时任务触发 |
| Receiver | `InternalControlReceiver` / `RemoteControlReceiver` | 内部广播入口 |
| Provider | `RemoteControlProvider` | `authority=com.byd.lite.remote`，通过 `call(method, commandId, extras)` 执行命令并回传 `result` |
| Provider | `androidx.startup.InitializationProvider`、`org.jetbrains.compose.resources.AndroidContextProvider` | 框架自带 |

对外三个入口统一受 signature 权限 `com.byd.lite.permission.REMOTE_CONTROL` 保护，第三方应用无法直接调用。

## 数据流

```
UI / Widget / QS Tile / 外部 Provider
        │  ControlCommand（枚举 id + type）
        ▼
   CarController.send(command, params)
        │  选中 SourceMode
        ├─ Mock：MockCarDataSource（假数据，用于无车/无账号演示）
        └─ Cloud：CloudCarDataSource
                    │ ensureSession()：配置齐全则 login 拿 BydSession
                    │ ensureVehicle()：拉车辆列表并挑第一辆（记 VIN / identifierType）
                    │ send()：BydGeekApi.control(vin, type, ...) → POST /control/rc/remoteControl
                    ▼
              BydGeekApi（签名 + 加密 + HttpURLConnection）
```

刷新（`refresh`）会并发拉三份数据：实时数据 `getRealtime`、状态 `getStatus`、GPS `getGps`，合并成 `VehicleState`。轮询默认开启，间隔默认 1 秒（`CloudConfig.pollIntervalSec`）。

## 车辆状态模型（`data/VehicleState`）

`vin`、`modelName`、`plate`、`imageUrl`、`online`、`locked`、`doors`(`DoorState`)、`windowsOpen`、`skyWindowOpen`、`trunkOpen`、`acOn`、`acTempC`、`insideTempC`、`outsideTempC`、`batteryPercent`、`charging`、`chargePowerKw`、`rangeKm`、`odometerKm`、`tireFl/Fr/Rl/Rr`、`tirePressureOk`、`lat`、`lon`、`location`、`cycleMode`、`updatedAt`。

## 存储（全部为明文 SharedPreferences）

| 文件 | 内容 |
| --- | --- |
| `CloudConfigStore` 用的 prefs | `baseUrl`、`username`、`password`、`vin`、`imei`、`imeiMd5`、`appChannel`、`innerVersion`、`appVersion`、机型字段、`targetBrand`、`vehicleBrand`、`identifierType`、`pollEnabled`、`pollIntervalSec`、`userId`、`superId`、`signToken`、`encryToken`、`mode` |
| `SnapshotStore` | 上一次 `VehicleState` 的 JSON（冷启动先显示缓存） |
| `byd_lite_charge_guard` | 充电守护：`enabled`、`window_enabled`、`window_start`(默认 1320 分=22:00)、`window_end`(默认 420 分=07:00)、`stale_min`(默认 60)、`repeat_min`(默认 10)、`soc`、`change_at`、`seen_at`、`charging`、`alert_at` |
| `AcScheduleStore` | 空调定时：重复规则与目标温度 |

`password`、`signToken`、`encryToken` 均以明文保存，未做额外加密。

## 充电守护逻辑（`charge.ChargeGuard`）

在设定时间窗内检查：如果车辆处于充电会话中，但 SOC 在 `stale_min` 分钟内没有变化，则通过通知渠道 `charge_guard` 提醒（`repeat_min` 内不重复），通知带 `CHECK` / `SNOOZE` / `STOP` 三个动作。若未在充电且 `alert_not_charging` 开启，同样会告警。
