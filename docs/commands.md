# 远程控制命令与状态字段

## 命令枚举（`data/ControlCommand`）

| id | type（下发到云端） | 含义 | 分组 |
| --- | --- | --- | --- |
| 1002 | `LOCKDOOR` | 车门上锁 | LOCKING |
| 1001 | `OPENDOOR` | 车门解锁 | LOCKING |
| 1003 | `OPENAIR` | 开启空调 | CLIMATE |
| 1030 | `CLOSEAIR` | 关闭空调 | CLIMATE |
| 1013 | `VENTILATIONHEATING` | 座椅加热 | CLIMATE |
| 1012 | `VENTILATIONHEATING` | 座椅通风 | CLIMATE |
| 1027 | `WARMBATTERY` | 电池预热 | CLIMATE |
| 1007 | `CLOSEWINDOW` | 关闭车窗 | WINDOW |
| 1028 | `DOWNWINDOW` | 开启车窗 | WINDOW |
| 1029 | `OPENAIR` | 天窗透气 | WINDOW |
| 1019 | `OPENTRUNK` | 开后备箱 | TRUNK |
| 1020 | `CLOSETRUNK` | 关后备箱 | TRUNK |
| 1031 | `CHARGINGCOVER` | 开左充电口 | CHARGE |
| 1032 | `CHARGINGCOVER` | 关左充电口 | CHARGE |
| 1033 | `CHARGINGCOVER` | 开右充电口 | CHARGE |
| 1034 | `CHARGINGCOVER` | 关右充电口 | CHARGE |
| 1043 | `BUTTERFLY_WING_DOOR` | 开蝶翼门 | WING |
| 1044 | `BUTTERFLY_WING_DOOR` | 关蝶翼门 | WING |
| 1041 | `FRONTHATCH` | 开前舱盖 | HATCH |
| 1042 | `FRONTHATCH` | 关前舱盖 | HATCH |
| 1009 | `CLOSEAIR` | 车辆熄火 | POWER |
| 1010 | `FLASHLIGHTNOWHISTLE` | 闪灯 | FIND |
| 1005 | `FINDCAR` | 闪灯鸣笛 | FIND |

注意：座椅加热/通风、左右充电口的开关是**同一个 type**，靠 `controlParamsMap` 里的额外参数区分（该 map 的具体字段尚未补齐，属于待实测项）。

## 状态字段（云端响应 → `VehicleState`）

`getStatus` / `getRealtime` 合并后读取的键包括：

- 门/窗：`doorOpenState`、`windowOpenState`、`skyWindowOpenState`、`trunkOpenState`（具体键名随固件版本变化，`CloudCarDataSource` 里对多个候选键做了 `firstNonBlank` 兼容）。
- 锁：`lockState`（映射为 `locked`）。
- 空调：`acState`、`acTemp`、`insideTemp`、`outsideTemp`。
- 电池/充电：`batteryPercent`、`charging`、`chargePowerKw`、`enduranceMileage`（续航）、`totalMileage`（里程）。
- 胎压：`leftFrontTirepressure`、`rightFrontTirepressure`、`leftRearTirepressure`、`rightRearTirepressure`。
- 在线/定位：`onlineState`、`time`、`latitude`、`longitude`、`gpsTimeStamp`。

## 应用内的调用入口

1. **UI**：首页快捷卡片 → `CarController.send(command)`。
2. **桌面小组件**：`widget.VehicleWidgetProvider` / `VehicleWidgetSmallProvider`，广播 `com.byd.lite.widget.ACTION_CONTROL`，参数 `com.byd.lite.widget.extra.COMMAND`（值为命令 id，如 `1002`）；`ACTION_REFRESH` 只刷新。
3. **快捷设置磁贴**：`CarLockTileService`（锁车）、`CarAcTileService`（空调）、`FindCarTileService`（寻车）。
4. **外部进程**：
   - `ContentProvider`：`content://com.byd.lite.remote`，`call(method, <命令id>, extras)`，返回 `Bundle` 里 `result` 字段为结果字符串。
   - `Service`：`startService(Intent(ACTION="com.byd.lite.action.REMOTE_CONTROL").putExtra("command", <命令id>))`，内部起线程执行，15 秒后自停。
   - `Activity`：`RemoteControlActivity`（透明、`noHistory`）。

以上三个组件都声明了 `android:permission="com.byd.lite.permission.REMOTE_CONTROL"`，而该权限的 `protectionLevel` 是 **signature** —— 只有与原 APK 同签名的应用才能调用。因此 `adb shell` 直接 `content call` / `am startservice` 会被 `SecurityException` 拒绝，除非把 APK 重签成与调用方同一证书（这会改变应用身份，且需要重新登录）。

## 结果模型

`ControlResult.Success` / `ControlResult.Failure(message)`，UI 与 widget 都只区分这两种，失败信息直接展示 `ApiException` 文本（含 HTTP 码或 `code=/message=`）。
