# BYD Lite 后端结构与公开 API 清单（v1.1.8 预览版基线）

> 来源：`/workspace/byd-lite/src/com/byd/lite/`（jadx Java，读得最全）、`/workspace/byd_src/charge_java/`、`/workspace/byd_src/charge_kt/`（v1.1.8 新增可编译源码）、`/workspace/byd-lite/docs/*.md`。
> 标注 `[待确认]` 的条目为反编译残缺或未读到，不得臆测。
> 反编译来源为 Kotlin 编译产物，方法名即 Kotlin 原名的 Java 化形式（`getXxx`/`isXxx`）。

## 1. 类清单

### 1.1 状态中枢与数据模型（`data/`）

| 类 | 职责 | 形态 | 线程模型 |
| --- | --- | --- | --- |
| `CarController` | 应用级状态中枢：数据源、`StateFlow<VehicleState>`、轮询、指令分发、快照持久化 | `object` | `scope = SupervisorJob() + Dispatchers.Default`；`ensureInit`/`switchSource` `synchronized` |
| `VehicleState` | 车辆状态不可变快照（29 字段 data class） | 实例 | 无 |
| `DoorState` | 四门开关状态 | 实例 | 无 |
| `ControlCommand` | 23 条指令枚举（id/type/label/group）+ `fromId` | `enum` + `Companion` | 无 |
| `ControlGroup` | 指令分组枚举（9 组，中文 label） | `enum` | 无 |
| `ControlResult` | `Success(message)` / `Failure(message)` | 密封 data class | 无 |
| `VehicleCapabilities` | 车型能力位，`supports(command)`，`Default` | `data class` + `Companion` | 无 |
| `CarDataSource` | 数据源接口（`state`/`capabilities`/`refresh`/`send`） | 接口 | refresh/send 为 suspend |
| `BaseCarDataSource` | `MutableStateFlow` + `StateFlow` 暴露 | `abstract class` | 无自有线程 |
| `MockCarDataSource` | 假数据源 | 实例 | 调用方协程内 delay |
| `SnapshotStore` | `VehicleState` JSON 存 SharedPreferences | `object` | 调用方线程 |
| `Wbsk` | 白盒信封加解密 | `object` | 同步 |
| `WbskTables` | 白盒查表常量（Base64 长串） | `object` | 运行时解码 |
| `cloud/BydGeekApi` | 云端 HTTP：登录/列表/状态/控制/GPS/实时 | `class` | `postSecure` IO；`getFullStatus` 3 async 并发 |
| `cloud/BydGeekApi.ApiException` | API/HTTP 异常 | 实例 | — |
| `cloud/BydCloudCrypto` | MD5/SHA1/AES-CBC + `sign(map, signKey)` | `object` | 同步 |
| `cloud/BydSession` | 登录会话（userId/superId/signToken/encryToken） | data class | 无 |
| `cloud/CloudConfig` | 云配置 19 字段 data class | data class | 无 |
| `cloud/CloudConfigStore` | 配置+会话+SourceMode 持久化 | `object` | init/regenerate `synchronized` |
| `cloud/SourceMode` | `Mock` / `Cloud` | `enum` | 无 |
| `cloud/CloudCarDataSource` | 云端数据源实现 | 实例 | Mutex 保护；网络 IO |
| `cloud/CloudCarDataSourceKt` | `controlParamsFor(command, context)`、`toVehicleState(JSONObject, VehicleState)` | 静态工具 | 无 |

### 1.2 充电守护 / 续航 / 行程（v1.1.8 新增后端）

| 类 | 职责 | 形态 | 线程模型 |
| --- | --- | --- | --- |
| `charge/ChargeGuard` | 守护算法（会话/时段/闹钟铃/通知/状态文本） | 全静态 | `onState` 在 CarController 协程；`playRing` 主线程 Handler 120s |
| `charge/ChargeGuardReceiver` | CHECK/STOP/SNOOZE/BOOT 广播；精确闹钟 | 全静态 | `check()` 投 `CarController.scope` |
| `widget/BgRefresh` | 小组件后台刷新闹钟 + 时间戳 | 全静态 | `refresh()` 投 scope；`stampTime` synchronized |
| `trip/RangeEstimator` | 纯函数估算（百公里电耗/满电续航/剩余续航） | 全静态 | 纯计算 |
| `trip/BatteryHistory` | SQLite 历史（`trip_battery_history.db`）+ 字符曲线 | `class extends SQLiteOpenHelper` | 调用方线程 |
| `trip/CloudObservation` | 从 getFullStatus JSON 找 elecPercent 等并落库 | 全静态 | 同步吞异常 |
| `range/RangeDisplay` | 动态续航显示层选择器 + 容量自学习 + 小组件刷新广播 | 全静态 | `recompute`/`trip` synchronized |
| `range/RangePolicy` | 回执新鲜度校验（OBS_MAX 30min / RESULT_MAX 7d） | 全静态 | 纯函数 |
| `trip/SessionVault` | 行程云会话 Keystore+AES-GCM 落盘 | `internal class` | 同步文件 IO |
| `trip/TripCloud.kt` | 行程云接口 | Kotlin | IO |
| `charge/ChargeGuardEntry.kt` | 设置页入口 Composable + `ChargeGuardRowView.describe` | Kotlin 顶层函数 + object | UI 主线程 |

### 1.3 空调预约、小组件、磁贴、外部入口

| 类 | 职责 | 形态 |
| --- | --- | --- |
| `ui/ac/AcRepeat` | 重复规则枚举 | `enum` |
| `ui/ac/AcSchedule` | 预约 data class + `effectiveWeekdays()` | data class |
| `ui/ac/AcScheduleStore` | 旧版预约 prefs 读写 + `durationToSpan` | `object` |
| `ui/ac/AcScheduler` | 旧版 AlarmManager 排程（REQ=1001） | `object` |
| `ui/ac/AcScheduleReceiver` | 预约到点广播 → send(AC_ON, params) | `BroadcastReceiver`（goAsync+IO） |
| `ui/ac/AcScheduleEngine.kt` | v1.1.8 预约引擎（`apply(ctx)` 等） | Kotlin object |
| `ui/ac/AcScheduleBootReceiver.kt` | 开机/覆盖安装重排 | `BroadcastReceiver` |
| `ui/ac/AcDiag.kt` | 旧单条预约诊断 | Kotlin |
| `widget/WidgetContract` | 广播契约常量 | `object` |
| `widget/WidgetRenderer` | 渲染大小 RemoteViews + PendingIntent | `object` |
| `widget/BaseVehicleWidgetProvider` | onUpdate/onReceive、runAsync | `abstract class`（goAsync+协程） |
| `widget/VehicleWidgetProvider` / `VehicleWidgetSmallProvider` | 空子类 | `class` |
| `qs/BaseCarTileService` | 磁贴基类：乐观切换 | `abstract class`（Main.immediate） |
| `qs/CarLockTileService` / `CarAcTileService` / `FindCarTileService` | 三个磁贴 | `class` |
| `BydLiteApp` | Application：初始化、onStateChanged、前台计数、内部广播 | `class` |
| `MainActivity` | 唯一 Compose 宿主 | `class extends ComponentActivity` |
| `InternalControlReceiver` | 内部广播 → ACTION_CONTROL | `class` |
| `RemoteControlReceiver` | 空实现 | `class` |
| `RemoteControlProvider` | ContentProvider.call(method, commandId, extras) | `class` |
| `RemoteControlService` | startService 入口，15s 自停 | `class extends Service` |
| `RemoteControlActivity` | 透明 Activity，25s 兜底 | `class extends Activity` |
| `RcLog` | 追加日志到 `/sdcard/Android/data/com.byd.lite/files/rc.log` | 全静态 |
| `RcContinuation` | 同步阻塞等待 suspend send 的 Continuation | `class` |

## 2. `CarController` 完整 API

Kotlin `object com.byd.lite.data.CarController`。

### 2.1 字段

| 字段 | 类型 | 初值 |
| --- | --- | --- |
| `scope`（public） | `CoroutineScope` | `SupervisorJob() + Dispatchers.Default` |
| `state` | `StateFlow<VehicleState>` | `VehicleState()`（全默认值） |
| `mode` | `StateFlow<SourceMode>` | `SourceMode.Mock` |
| `busy` | `StateFlow<Boolean>` | `false` |
| `status` | `StateFlow<String>` | `""` |
| `onStateChanged` | `((Context, VehicleState) -> Unit)?` | `null` |
| `source`（private） | `CarDataSource?` | `null` |
| `appContext`（private） | `Context?` | `null` |
| `foreground`（private） | `Boolean` | `true` |

### 2.2 公开方法

```kotlin
synchronized fun ensureInit(context: Context)
synchronized fun switchSource(mode: SourceMode, persist: Boolean = true)
fun setForeground(value: Boolean)
fun applyPollingConfig()
fun getCapabilities(): VehicleCapabilities
suspend fun send(command: ControlCommand, params: JSONObject? = null): ControlResult
suspend fun refresh()
suspend fun testCloud(): String
fun setAcTemp(tempC: Double)      // 仅 Mock 生效
fun cloudDebugText(): String
fun cloudDebugJson(): String
fun currentState(): VehicleState
```

### 2.3 行为细节

**`ensureInit(context)`**（synchronized，幂等）：
1. `appContext = context.applicationContext`；`CloudConfigStore.init(appContext)`。
2. `_state.value = SnapshotStore.load(appContext) ?: VehicleState()`（冷启动先显示缓存）。
3. `switchSource(CloudConfigStore.mode, false)`。

**`switchSource(mode, persist)`**（synchronized）：
1. 取消旧 collectJob。
2. `Mock` → `MockCarDataSource(_state.value)`；`Cloud` → `CloudCarDataSource(_state.value, context) { CloudConfigStore.config }`。
3. `source = 新数据源`；`_mode.value = mode`；`if (persist) CloudConfigStore.setMode(context, mode)`。
4. 收集协程：`source.state.collect { _state.value = it; SnapshotStore.save(context, it); onStateChanged?.invoke(context, it) }`。
5. Cloud 时额外 `launch { source.refresh() }`。
6. `updatePolling()`。

**`updatePolling()`**：条件 `mode == Cloud && config.pollEnabled && foreground`；循环协程 `delay(pollIntervalSec.coerceIn(1,3600) * 1000L)`；醒来后 `if (!_busy.value) try { source?.refresh() } catch (_: Throwable) {}`。

**`refresh()`**：`if (_busy.value) return`；`source?.refresh()`。

**`testCloud()`**：非 Cloud → `"当前不是云端数据源"`；记 `updatedAt` → `refresh()`；`lastError != null` → `"失败：" + lastError`；updatedAt 变了 → `"连接成功"`；否则 `"未获取到数据"`。

**`send(command, params)`**（jadx 未还原方法体，语义从局部变量表与调用方确认）：
- `src = source`；null → 失败（文案含 `"控制器未初始化"`）。
- `src.send(command, params)` 得 ControlResult；成功后用 `expectedState(command)` 判断 `_state.value` 是否达到期望（matched），未达期望重试（attempt）。
- `expectedState` 映射：LOCK→`s.locked`、UNLOCK→`!s.locked`、AC_ON→`s.acOn`、AC_OFF/SHUTDOWN→`!s.acOn`、TRUNK_OPEN→`s.trunkOpen`、TRUNK_CLOSE→`!s.trunkOpen`、WINDOW_OPEN→`s.windowsOpen`、WINDOW_CLOSE→`!s.windowsOpen`、SKY_VENT→`s.skyWindowOpen`；其余 13 条 `null`（不做状态确认）。

**`cloudDebugText()`**：非 Cloud → `"当前不是云端数据源"`；否则 `"最近错误：<e>\n\n— 车辆列表 —\n<rawVehicles 或 (空)>\n\n— 状态原始数据(getStatusNow) —\n<rawStatus 或 (空)>"`。

## 3. `VehicleState` 全部字段（29 个）

| # | 字段 | 类型 | 默认值 | 云端 JSON 来源 |
| --- | --- | --- | --- | --- |
| 1 | `modelName` | String | `"汉 EV 四驱旗舰型"` | `outModelType`/`cCarType`/`autoModel`/`model`/`modelName` → `autoAlias` |
| 2 | `plate` | String | `"粤B·D12345"` | `autoPlate`/`plate`/`licensePlate`/`carPlate` |
| 3 | `imageUrl` | String | `""` | `diFansVehicleImg`/`vehicleImg`/`imageUrl` |
| 4 | `vin` | String | `"LGXCE6CB0N0000001"` | `vin` → `CloudConfig.vin` |
| 5 | `online` | boolean | `true` | `onlineState != 2`；无则 `gpsOnlineStatus`（null/<0/==1 → true） |
| 6 | `locked` | boolean | `true` | 四门锁全 1 → 锁；否则 `vehicleState`(∈{1,2}→锁) |
| 7 | `doors` | DoorState | 全 false | `leftFrontDoor` 等 == `"1"` |
| 8 | `windowsOpen` | boolean | `false` | 四窗任一 == `2` |
| 9 | `trunkOpen` | boolean | `false` | `trunkLid` == `"1"` |
| 10 | `skyWindowOpen` | boolean | `false` | `skylight` == `2` |
| 11 | `batteryPercent` | int | `82` | `elecPercent`（0..100） |
| 12 | `rangeKm` | int | `512` | `enduranceMileage` → `evEndurance` |
| 13 | `charging` | boolean | `false` | `chargeState` == `1` |
| 14 | `chargePowerKw` | double | `0.0` | `rate` 绝对值，仅 charging 时 |
| 15 | `acOn` | boolean | `false` | `status` == `1` |
| 16 | `acTempC` | double | `24.0` | `mainSettingTemp` |
| 17 | `cycleMode` | int | `0` | `cycleChoice` |
| 18 | `insideTempC` | double | `27.0` | `tempInCar` |
| 19 | `outsideTempC` | double | `21.0` | `tempOutCar` |
| 20 | `tirePressureOk` | boolean | `true` | 四胎 `*TireStatus` 全 `0`（缺失恒 true） |
| 21 | `tireFl` | double | `0.0` | `leftFrontTirepressure` |
| 22 | `tireFr` | double | `0.0` | `rightFrontTirepressure` |
| 23 | `tireRl` | double | `0.0` | `leftRearTirepressure` |
| 24 | `tireRr` | double | `0.0` | `rightRearTirepressure` |
| 25 | `odometerKm` | int | `12345` | `totalMileage` |
| 26 | `location` | String | `"深圳市坪山区比亚迪总部"` | `"gpsLatitude, gpsLongitude"` |
| 27 | `lat` | double | `0.0` | `gpsLatitude` |
| 28 | `lon` | double | `0.0` | `gpsLongitude` |
| 29 | `updatedAt` | long | `now` | 每次写 now |

映射规则：JSON 先递归 flatten（`putIfAbsent`，同名先到先得）；`num()` 哨兵值 `<= -999.0` 或 `== -129.0` 视为无效；门/窗判定字符串比较。

`DoorState`：`frontLeft/frontRight/rearLeft/rearRight: Boolean` + `anyOpen`、`openCount`。
`VehicleCapabilities`：`supportsWingDoor`(true)/`supportsChargePort`(true)/`supportsFrontHatch`(true)/`supportsSeat`(true)/`supportsFridge`(false)；`supports(cmd)` 按 group 分发。
`BydSession`：`userId/superId/signToken/encryToken`；`identifier` = superId 非空则 superId 否则 userId；`isValid()` = 三者非空。

## 4. `ControlCommand` 完整枚举表

见 ui-spec.md §3（23 条全表）。补充：

- `AC_ON` 且 `params == null` 时 `CloudCarDataSourceKt.controlParamsFor` 自动生成：
```json
{"mainSettingTemp": 8, "cycleMode": <AcScheduleStore.load(ctx).cycleMode>, "remoteMode": 4,
 "copilotSettingTemp": 0, "timeSpan": 1, "ventilateStatus": 2}
```
（`mainSettingTemp` 源码写作 `coerceIn(8, 1, 17)` → 恒 8。）其他 22 条返回 null。
- 云端成功文案 `"<label> 已完成"`，失败 `"<label> 失败：<message> (<code>)"`。

## 5. 数据源接口

```kotlin
interface CarDataSource {
    val capabilities: VehicleCapabilities
    val state: StateFlow<VehicleState>
    suspend fun refresh()
    suspend fun send(command: ControlCommand, params: JSONObject? = null): ControlResult
}
```

### 5.1 `MockCarDataSource`

- `refresh()`：`delay(600)` → `batteryPercent = charging ? min(battery+1,100) : battery`；`rangeKm = batteryPercent * 6.24`（Int）；`chargePowerKw = charging ? 60 + Random(-5,5) : 0.0`；`insideTempC = acOn ? insideTemp + 0.3 : insideTemp`；`updatedAt = now`。
- `send(command, params)`：`delay(700)` → 本地改状态（LOCK/UNLOCK/AC_ON/AC_OFF/SHUTDOWN/WINDOW_*/SKY_VENT/TRUNK_*），其余不改；返回 `Success("<label> 已完成")`。params 忽略。
- `setAcTemp(double)`：直接改 acTempC。

### 5.2 `CloudCarDataSource`

- 公开：`lastError`、`rawStatus`、`rawVehicles`、`ensureSession()`、`ensureVehicle(cfg): String`（vin）、`refresh()`、`send(command, params)`。
- `ensureSession`：`Mutex`；`!config.isComplete()` → `IllegalArgumentException("云端未配置：请到「设置 → 云端登录」填写账号/密码/VIN")`；`!session.isValid()` → `login()` + `saveSession` + `vehicleLoaded=false`。
- `refresh()`：isComplete 否则 `lastError="云端未配置"` → ensureVehicle → ensureSession → `api.getFullStatus(vin, session, idType)` → `rawStatus`；空 JSON → `lastError="车况返回为空"`；否则 `mutable.value = toVehicleState(json, mutable.value)`。ApiException 含「登录」→ 清 session + `CloudConfigStore.clearSession`。
- `send()`：isComplete 否则 `Failure("云端未配置：请到「设置 → 云端登录」填写")` → ensureVehicle → `params ?: controlParamsFor(command, context)` → ensureSession → `api.control(session, vin, command.type, params)` → code=="0" → `Success("<label> 已完成")`，否则 `Failure("<label> 失败：<message> (<code>)")`；异常 → `Failure(message ?: "网络错误")`。

### 5.3 SourceMode

- `CarController.switchSource(mode, persist=true)`（设置页）；冷启动 `switchSource(CloudConfigStore.mode, false)`。
- 模式影响轮询（仅 Cloud）、`ChargeGuard.onState`（仅 Cloud）、`testCloud`/`cloudDebug*`。

## 6. 存储键全表

### 6.1 `SnapshotStore`（文件 `byd_lite_state`）

- 键 `vehicle_state`（JSON）。写时机：每次状态发射；读：`ensureInit` 首次。
- JSON 键：`modelName, plate, imageUrl, vin, online, locked, windowsOpen, trunkOpen, skyWindowOpen, batteryPercent, rangeKm, charging, chargePowerKw, acOn, acTempC, cycleMode, insideTempC, outsideTempC, tirePressureOk, tireFl, tireFr, tireRl, tireRr, odometerKm, location, lat, lon, updatedAt, doors{fl,fr,rl,rr}`。

### 6.2 `CloudConfigStore`（文件 `byd_lite_cloud`）

| 键 | 类型 | 默认 |
| --- | --- | --- |
| `mode` | String | `"Mock"` |
| `baseUrl` | String | `"https://dilinksuperappserver-cn.byd.auto"` |
| `username` / `password` / `vin` | String | `""` |
| `imeiMd5` | String | 空则 `MD5(imei)` 大写回写 |
| `appChannel` | String | `"99"` |
| `innerVersion` | String | `"502"` |
| `appVersion` | String | `"9.10.2"` |
| `imei` | String | 空或 `"BANGCLE01234"` → `"86" + 13位随机` 回写 |
| `mobileBrand` | String | `"HUAWEI"` |
| `mobileModel` | String | `"Mate 70"` |
| `osType` | String | `"Android"` |
| `osVersion` | String | `"15"` |
| `controlOsVersion` | String | `"11"` |
| `targetBrand` / `vehicleBrand` | String | `"1"` |
| `identifierType` | int | `0` |
| `pollEnabled` | boolean | `true` |
| `pollIntervalSec` | int | `1` |
| `userId` / `superId` / `signToken` / `encryToken` | String | `""`（会话；clearSession 删除） |

公开方法：`getConfig()`、`getSession()`、`getMode()`、`init(Context)`（幂等）、`save(Context, CloudConfig)`、`saveSession(Context, BydSession)`、`clearSession(Context)`、`setMode(Context, SourceMode)`、`regenerateDeviceIdentity(Context): CloudConfig`（新 imei+md5 → save → clearSession）。

`CloudConfig` 19 字段（构造顺序）：`baseUrl, username, password, vin, imeiMd5, appChannel, innerVersion, appVersion, imei, mobileBrand, mobileModel, osType, osVersion, controlOsVersion, targetBrand, vehicleBrand`（String）+ `identifierType: Int, pollEnabled: Boolean, pollIntervalSec: Int`。

### 6.3 `AcScheduleStore`（文件 `byd_lite_ac_schedule`）

| 键 | 类型 | 默认 |
| --- | --- | --- |
| `enabled` | boolean | `false` |
| `repeat` | String | `"DAILY"` |
| `weekdays` | String | `"1,2,3,4,5,6,7"` |
| `hour` / `minute` | int | `8` / `0` |
| `durationMin` | int | `10` |
| `tempC` | int | `24` |
| `cycleMode` | int | `2` |

方法：`load(ctx)`, `save(ctx, schedule)`, `setCycleMode(ctx, mode)`, `durationToSpan(min)`（10→1…30→5）。

### 6.4 `ChargeGuard`（`byd_lite_charge_guard`）

| 键 | 类型 | 默认 | 说明 |
| --- | --- | --- | --- |
| `enabled` | boolean | false | 总开关 |
| `window_enabled` | boolean | false | 时段开关 |
| `window_start` / `window_end` | int | 1320 / 420 | 分钟 |
| `stale_min` | int | 60 | SOC 无变化阈值 |
| `repeat_min` | int | 10 | 提醒冷却 |
| `alert_not_charging` | boolean | true | 未充电也提醒 |
| `session` | boolean | false | 充电会话中 |
| `soc` | int | -1 | 上次电量 |
| `change_at` / `seen_at` / `alert_at` / `next_at` | long | 0 | 时间戳 |
| `charging` | boolean | false | 上次充电态 |
| `power_w` | int | 0 | `round(chargePowerKw*1000)` |

### 6.5 `BgRefresh`（`byd_lite_widget`）

| 键 | 类型 | 默认 |
| --- | --- | --- |
| `bg_enabled` | boolean | true |
| `bg_min` | int | 5（夹 [5,180]） |
| `last_refresh_ms` | long | — |
| `last_refresh_hhmm` | String | `""` |

### 6.6 其他

- `byd_range_estimate`：`use_estimated_range`(false)、`estimated_range_km`（监听）。
- `range_observation_v2`（按 VIN 前缀）：`<vin>_obs/_soc/_noncharging/_trip_start/_trip_end/_km/_avg/_avg_t/_capacity/_cal_km/_cal_drop/_result_end/_full/_remaining/_remaining_obs/_remaining_avg_t`。
- SQLite `trip_battery_history.db` v1：`samples(vin TEXT NOT NULL, t INTEGER NOT NULL, soc INTEGER NOT NULL, charging INTEGER NOT NULL, trusted INTEGER NOT NULL, PRIMARY KEY(vin,t))`；保留 90 天；VIN 正则 `[A-HJ-NPR-Z0-9]{17}`。
- `SessionVault`：`noBackupFilesDir/trip_session_v1`（AtomicFile）；Keystore alias `byd_trip_session_v1`（AES/GCM/NoPadding）；格式 `[0x01][0x0C][iv 12B][ciphertext]`；`load()` 校验 size∈30..8196、明文 `byd_token=` 前缀、长度 11..4096、无 CR/LF。
- `AcScheduler.ACTION = "com.byd.lite.action.AC_SCHEDULE"`，requestCode 1001。
- `WidgetContract`：`ACTION_CONTROL="com.byd.lite.widget.ACTION_CONTROL"`、`ACTION_REFRESH`、`EXTRA_COMMAND="com.byd.lite.widget.extra.COMMAND"`。
- `InternalControlReceiver` 监听 `com.byd.lite.action.INTERNAL_CONTROL`（BydLiteApp 注册，RECEIVER_NOT_EXPORTED）。
- `BgRefresh.ACTION = "com.byd.lite.widget.BG_REFRESH"`（显式广播 → VehicleWidgetProvider），REQUEST_CODE 0x42F1。
- `RcLog`：`/sdcard/Android/data/com.byd.lite/files/rc.log`。

## 7. widget / qs / RemoteControl* 对外行为

### 7.1 小组件

`WidgetRenderer.updateAll(context, state = CarController.currentState())` → updateLarge + updateSmall；`requestCode(widgetId, slot) = widgetId * 16 + slot`；flags `FLAG_UPDATE_CURRENT | FLAG_IMMUTABLE`。

- 大组件：`btn_lock`（文案 `locked ? "解锁" : "上锁"`，发反向指令）、`btn_ac`（`acOn ? "关空调" : "开空调"`）、`btn_trunk`（`"熄火"` → SHUTDOWN）、`btn_find`（→ FIND_CAR）、`btn_refresh`（→ ACTION_REFRESH）。
- 小组件：`btn_lock` + `btn_ac`。
- `tv_range`：大 `"  ·  续航 Xkm"` / 小 `"续航 Xkm"`（动态续航 `RangeDisplay.text/compactText`）。
- `statusText`：`(locked?"已锁":"未锁") + "·" + (acOn?"空调开":"空调关")` + 后缀（charging→`·充电` else doors.anyOpen→`·车门` else windowsOpen→`·车窗`）。
- `BaseVehicleWidgetProvider.onReceive`：`ACTION_REFRESH` → `runAsync { CarController.refresh() }`；`ACTION_CONTROL` → `fromId(intent.getStringExtra(EXTRA_COMMAND))` 非空才 `runAsync { send; refresh }`。`BG_REFRESH` 显式广播同 ACTION_REFRESH 语义（`BgRefresh.refresh()` 触发）。

### 7.2 磁贴

见 ui-spec.md §11。

### 7.3 `RemoteControlProvider`（`content://com.byd.lite.remote`）

- 只重写 `call(method, commandId, extras): Bundle?`；`method`/`extras` 被忽略。
- `cmd = fromId(commandId)`；null → `"unknown command"`；否则 `RcContinuation` 阻塞等待 `send(cmd, null)` → `Bundle("result" = String.valueOf(r))`。
- 异常 → `Bundle("result" = th.toString())`。

### 7.4 `RemoteControlService`

- `onStartCommand`：读 `EXTRA_COMMAND`（键 `com.byd.lite.widget.extra.COMMAND`）；非空 → 线程 `"byd-remote"` 发指令；`Handler(main).postDelayed(stopSelf, 15000)`；返回 `START_REDELIVER_INTENT(2)`。

### 7.5 `RemoteControlActivity`

- 透明；读 EXTRA_COMMAND；线程循环最多 30 次：`send(cmd)` → 结果不含 `"控制器未初始化"` 则 break，否则 sleep(300) 重试；25s 兜底 `finishAndRemoveTask()`。

### 7.6 `MainActivity` / `BydLiteApp`

- `MainActivity.onCreate`：EdgeToEdge；`ensureInit`；`intent.getStringExtra("open")` → `AppRoot(open)`。
- `BydLiteApp.onCreate`：`ensureInit(this)`；`setOnStateChanged { ctx, state -> ChargeGuard.onState(ctx, state); WidgetRenderer.updateAll(ctx) }`；ActivityLifecycleCallbacks 前台计数（0→1 `setForeground(true)`，1→0 `setForeground(false)`）；注册 `InternalControlReceiver`（`com.byd.lite.action.INTERNAL_CONTROL`，RECEIVER_NOT_EXPORTED）。

## 8. v1.1.8 后端新增 / 修改点

### 8.1 `ChargeGuard` 守护算法

常量：`PREF="byd_lite_charge_guard"`、`CHAN="charge_guard"`、`NOTIF_ID=4101`、`RING_MS=120_000L`、`CHECK_MIN=10`、`ACTION_CHECK="com.byd.lite.charge.CHECK"`、`ACTION_STOP="com.byd.lite.charge.STOP"`、`ACTION_SNOOZE="com.byd.lite.charge.SNOOZE"`。

**`onState(ctx, s)`**（BydLiteApp 每次状态发射时调用）：
1. `mode != Cloud` → return。
2. 会话边界：`if (session && ((lastSoc >= 0 && soc < lastSoc) || soc >= 100)) { session=false; changeAt=0; }`（掉电或充满结束）；`if (charging && !session) { session=true; changeAt=now; }`。
3. `if (session) { if (charging && soc != lastSoc) { changeAt=now; stopRing(ctx); } else if (changeAt==0) changeAt=now; } else stopRing(ctx)`。
4. 写回 soc/change_at/seen_at/charging/session/power_w。
5. `if (enabled) ChargeGuardReceiver.schedule(ctx)`。
6. `inWin = inWindow(ctx)`；`alertable = session && (charging || alert_not_charging) && inWin`。
7. `if (!inWin) { stopRing; cancelNotif; }`。
8. 触发：`alertable && enabled && now - changeAt >= staleMs && now - alert_at >= repeatMs` → `alert_at = now` → `alert()`。

时段判定 `inWindow`：未启用恒 true；`start==end` 全天；`start<end` → `now in [start, end)`；否则跨天 `now >= start || now < end`。

**通知 `postNotif(ctx, soc, staleMs, charging)`**：Channel `charge_guard`（"充电守护提醒"，IMPORTANCE_HIGH，setSound(null)）；id 4101；smallIcon `android.R.drawable.ic_lock_idle_alarm`；标题 `"充电异常？电量长时间未变化"`；正文 `"电量 <soc>%，已 <N> 分钟没变化[（车端当前显示未在充电）]，请检查充电桩"`；BigTextStyle；CATEGORY_ALARM；PRIORITY_MAX；ongoing；contentIntent → MainActivity；动作 `"停止铃声"`（STOP）+ `"忽略本次"`（SNOOZE）。

**响铃 `playRing`**：默认闹钟铃声（回退铃声）；`STREAM_ALARM` 音量 < max/3 时调到 max*3/4（记 savedVol）；`USAGE_ALARM`；looping；120s 后自动停。

### 8.2 `ChargeGuardReceiver`

- `onReceive`：`STOP` → stopRing+cancelNotif；`SNOOZE` → stopRing+cancelNotif+session=false+change_at=0；`BOOT_COMPLETED` → `BgRefresh.schedule` + enabled 则 `schedule`；`CHECK` → `check(ctx)`。
- `check(ctx)`：先 `schedule`；`!enabled` return；`!inWindow` return；否则 `CarController.refresh()`（结果走 onStateChanged 闭环）。
- `schedule(ctx)`：`at = now + CHECK_MIN*60000`；`windowEnabled && !inWindow` → `at = now + max(60000, millisToWindowStart)`；写 `next_at`；`setExactAndAllowWhileIdle(RTC_WAKEUP, at, pi)`，异常回退 `setWindow(RTC_WAKEUP, at, 600_000, pi)`。

### 8.3 `BgRefresh`

- 常量：`ACTION="com.byd.lite.widget.BG_REFRESH"`、`PREF="byd_lite_widget"`、`REQUEST_CODE=0x42F1`。
- 链路：`AlarmManager.setAndAllowWhileIdle` → 显式广播 → `BgRefresh.refresh()` → `CarController.refresh()` → onStateChanged → `WidgetRenderer.updateAll()` → 末尾再排下一次。
- `schedule(ctx)`：`!isEnabled || !hasWidgets` → cancel；否则 `at = now + intervalMinutes*60000`。
- `hasWidgets(ctx)`：两个 Provider 的 `getAppWidgetIds` 任一非空。
- `stampTime(ctx)`：synchronized，按分钟缓存，`SimpleDateFormat("HH:mm")`；`stampText(ctx, short)` → `"HH:mm"` 或 `"刷新 HH:mm"`。

### 8.4 `RangeEstimator` 算法

常量：`MAX_EDGE_MS=5min`、`MAX_GAP_MS=15min`（曲线空档）、`TRIP_MAX_GAP_MS=45min`。
`estimate(start, end, km, samples)`：
1. 校验 `start>0`、`end>start`、`km>=1`、样本 ≥2、严格时间递增。
2. 边界选择（left/right，容忍 MAX_EDGE_MS）。
3. 先 `compute(strict=true)`（区间内样本 `trusted && !charging`），null 时退 `compute(strict=false)`。
4. `compute`：soc ∈ [0,100]；相邻间隔 > 45min → null；SOC 上升只容忍单步 +1 且不超过行程起始 SOC；`drop = first.soc - last.soc`；`drop < 2` → null。
5. 结果：`percentPer100Km = drop*100/km`、`fullRangeKm = km*100/drop`、`remainingRangeKm = km*last.soc/drop`、`socDropPercentPoints = drop`。

### 8.5 `BatteryHistory` / `CloudObservation` / `RangeDisplay` / `RangePolicy`

**`BatteryHistory`**：
- `recordObservation(vin, t, soc, charging)`：`trusted=0` INSERT OR IGNORE；90 天清理。
- `recordCloudObservation(vin, t, soc, charging, known)`：`trusted=known?1:0` INSERT OR REPLACE。
- `recentCurve(vin)`：最近 48h 内 trusted=1 的最近 36 条，字符曲线 `"▁▂▃▄▅▆▇█"`，间隔 >15min 插空格；尾部 `"  lo–hi%\n<起> 至 <止>（<count>次云端返回；空格表示间隔超过15分钟）"`。
- `estimate(vin, start, end, km)`：查 `[start-5min, end+5min]` 样本 → `RangeEstimator.estimate`。

**`CloudObservation`**：
- `record(response, requestVin)`（getFullStatus 完成时）：递归扫描（深度 ≤12）唯一键；`elecPercent` 0..100 必须存在；充电判定 `chargeState`（1→充电；0/15→已知未充）、`chargingState`（0/1）；`known = anyKnown`；`charging = !known || anyCharging`（未知按充电处理）；落库 + `RangeDisplay.observation(vin, received, soc, known && !charging)`；`energyConsumption`（1..100）→ `RangeDisplay.consumption(vin, now, avg)`。时间一律为设备收到响应时刻。

**`RangePolicy`**：`OBS_MAX=30min`、`RESULT_MAX=7d`；`estimate(now, observed, soc, noncharging, tripEnd, remainingKm): Int`——`observed<=0 || observed>now || now-observed>OBS_MAX || tripEnd<=0 || tripEnd>now || now-tripEnd>RESULT_MAX || observed<tripEnd || soc<0 || soc>100 || !isFinite || remainingKm<1 || remainingKm>3000` → `-1`；否则 `round(remainingKm)`。

**`RangeDisplay`**：
- `init(ctx)`（幂等）：监听 `byd_range_estimate` 的 `use_estimated_range`/`estimated_range_km` → `refreshWidgets()`。
- `observation(vin, t, soc, noncharging)` → 写 `_obs/_soc/_noncharging` → `recompute`。
- `trip(ctx, vin, start, end, km)`：校验 `end<=now`、`end > 已有 _trip_end` → 写 → recompute。
- `recompute(vin)`：`BatteryHistory.estimate` 得 r；`fullRangeKm ∈ [1,3000]` 写 `_result_end`；容量自学习（socDrop≥5 且 km≥8 时累加 `_cal_km/_cal_drop`；avg ∈ [1,100] 时 `derived = avg*sKm/sDrop`，∈[5,200] 作为 `_capacity`）；动态续航 `remaining = soc*cap/avg`（有容量）否则 `full*soc/100`；∈(0,3000] 且 obs>0 写 `_remaining/_remaining_obs/_remaining_avg_t`。
- `text(original, vin)`：开关关或 VIN 非法 → `"<original> km"`；`RangePolicy.estimate` <0 回落，否则 `"<value> km"`。
- `compactText` = `text(...).replace(" ","")`；`homeText` 成功时 `"<value> km·动态"`。
- `refreshWidgets()`：向两个 Provider 发 `ACTION_APPWIDGET_UPDATE` 显式广播。

### 8.6 v1.1.8 对基线类的修改

- `CarController`：与 v1.0.0 基线实质未改（bak 对比仅 1 字节差异）。
- `BydLiteApp`：v1.1.8 有修改（+225B，`onCreate` 接入 ChargeGuard.onState 等）。
- 新增 Kotlin/Java 类（charge/range/trip/ac engine）随 classes3.dex 打包。

## 9. AndroidManifest 组件清单（v1.1.8 必须包含）

| 组件 | 类型 | 说明 |
| --- | --- | --- |
| `charge.ChargeGuardReceiver` | receiver | CHECK/STOP/SNOOZE + BOOT_COMPLETED |
| `charge.ChargeGuardSettingsActivity` | activity | 充电守护设置页 |
| `ui.ac.AcScheduleBootReceiver` | receiver | BOOT_COMPLETED/LOCKED_BOOT_COMPLETED/MY_PACKAGE_REPLACED |
| `ui.ac.AcScheduleReceiver` | receiver | com.byd.lite.action.AC_SCHEDULE |
| `widget.VehicleWidgetProvider` / `VehicleWidgetSmallProvider` | receiver(appwidget) | 大小组件 |
| `qs.CarLockTileService` / `CarAcTileService` / `FindCarTileService` | service | BIND_QUICK_SETTINGS_TILE |
| `RemoteControlProvider` | provider | authority `com.byd.lite.remote`，permission `com.byd.lite.permission.REMOTE_CONTROL`（signature） |
| `RemoteControlService` / `RemoteControlActivity` / `InternalControlReceiver` / `RemoteControlReceiver` | service/activity/receiver | 外部与内部入口 |
| `BydLiteApp` | application | — |
| `MainActivity` | activity | singleTop LAUNCHER |

权限：`INTERNET`、`POST_NOTIFICATIONS`、`RECEIVE_BOOT_COMPLETED`、`VIBRATE`、`WAKE_LOCK`、`SCHEDULE_EXACT_ALARM`、`USE_EXACT_ALARM`、`com.byd.lite.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`、自定义 `com.byd.lite.permission.REMOTE_CONTROL`（signature）。
