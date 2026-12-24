# BYD Lite（`com.byd.lite`）

一个自制的比亚迪车控 App：用手机远程查看车辆状态、下发控制指令。单 Activity + Jetpack Compose 实现，界面偏工具化，重点是响应速度与可扩展的快捷入口（桌面小组件、快捷设置磁贴）。

当前版本 **1.1.8**（versionCode 10），包名 `com.byd.lite`。

## 功能

- **车辆状态**：车锁、四门/车窗/天窗/后备箱、空调与温度、电量与充电功率、续航、里程、四轮胎压、在线状态、GPS 位置。
- **远程控制**：23 条指令，覆盖车门上锁/解锁、空调开关、座椅加热/通风、电池预热、车窗、天窗透气、后备箱、左右充电口、蝶翼门、前舱盖、熄火、闪灯、闪灯鸣笛寻车。
- **快捷入口**
  - 桌面小组件两套（大/小），支持直接下发控制与刷新。
  - 三个快捷设置磁贴：锁车、空调、寻车。
  - `ContentProvider` / `Service` / 透明 `Activity` 三种外部调用方式，供同签名应用集成。
- **空调预约**：支持多条预约、每条多个时间点；动作支持开启空调 / 车门解锁 / 车门上锁；可设开启时长（10–30 分钟）与内外循环（当前车型不支持远程设定具体温度，故不提供温度设置项）。远程开空调有独立默认参数。App 启动、手机重启与覆盖安装后自动重排闹钟。
- **充电守护**：在时间窗内监测充电是否停滞（SOC 长时间不变），异常时发通知提醒，支持稍后提醒与停止。
- **动态续航与行程**：按近期行程电耗估算动态续航（首页、小组件同步），最近行程卡片显示耗电百分比、预计剩余可行驶里程、50km 平均电耗与轨迹示意图；行程数据随小组件后台刷新。
- **小组件**：两套桌面小组件显示续航/刷新时间，支持直接下发控制与刷新。
- **双数据源**：`Mock` 假数据用于无车调试，`Cloud` 走真实云端接口，设置页可切换。

## 技术栈

| 层 | 选型 |
| --- | --- |
| 语言 | Kotlin 2.4 |
| UI | Jetpack Compose + Compose Resources |
| 架构 | 单 Activity，`CarController` 单例 + `StateFlow<VehicleState>` 作为状态中枢，`CarDataSource` 抽象数据源 |
| 网络 | `HttpURLConnection`（`user-agent` 伪装成 `okhttp/4.12.0`），协程 `Dispatchers.IO` |
| 加密 | 自研白盒 AES 信封（表驱动）+ 标准 `AES/CBC/PKCS5Padding` + SHA-1 变体签名 |
| 存储 | `SharedPreferences`（配置、会话、快照、定时与守护参数） |
| 最低 SDK | 依赖 Compose 与 `USE_EXACT_ALARM`，compileSdk 37 |

## 目录结构

```
.
├── AndroidManifest.xml     # 组件与权限声明
├── apktool.yml             # 资源与包信息元数据
├── res/                    # 布局、drawable、字符串、widget 配置
├── src/com/byd/            # 应用代码（Java 形式，125 个文件）
├── smali/com/byd/          # 与 src 对应的 smali，便于逐指令核对
└── docs/
    ├── architecture.md     # 组件、数据流、存储、充电守护逻辑
    ├── cloud-protocol.md   # 云端接口、加密、签名、请求头
    └── commands.md         # 控制指令表与状态字段
```

`src` 与 `smali` 两套是同一份代码的两种形态，改逻辑看 `src`，核对字节码行为看 `smali`。第三方库（AndroidX、Compose、Kotlin 运行时）体积约 220 MB，未纳入仓库。

## 代码地图

| 关注点 | 文件 |
| --- | --- |
| 状态中枢 / 指令分发 | `src/com/byd/lite/data/CarController.java` |
| 车辆状态模型 | `src/com/byd/lite/data/VehicleState.java` |
| 指令枚举（id / type / 分组） | `src/com/byd/lite/data/ControlCommand.java` |
| 云端数据源 | `src/com/byd/lite/data/cloud/CloudCarDataSource.java` |
| 接口实现（登录、列表、状态、控制、GPS） | `src/com/byd/lite/data/cloud/BydGeekApi.java` |
| 会话与配置 | `src/com/byd/lite/data/cloud/BydSession.java`、`CloudConfig.java`、`CloudConfigStore.java` |
| 白盒信封 | `src/com/byd/lite/data/cloud/Wbsk.java`、`WbskTables.java` |
| AES / MD5 / 签名工具 | `src/com/byd/lite/data/cloud/BydCloudCrypto.java` |
| 首页与快捷控制 | `src/com/byd/lite/ui/home/HomeScreenKt.java` |
| 设置页 | `src/com/byd/lite/ui/settings/SettingsScreenKt.java` |
| 空调预约 | `src/com/byd/lite/ui/ac/`（AcScheduleEngine / SchedulePageKt / AcScheduleBootReceiver） |
| 动态续航 / 行程 | `src/com/byd/lite/range/`、`src/com/byd/lite/trip/` |
| 充电守护 | `src/com/byd/lite/charge/ChargeGuard.java` |
| 小组件 | `src/com/byd/lite/widget/` |
| 快捷磁贴 | `src/com/byd/lite/qs/` |
| 外部调用入口 | `RemoteControlProvider.java`、`RemoteControlService.java`、`RemoteControlActivity.java` |

## 构建

工程未附带 Gradle 脚本，仓库内容以代码与资源为主体。若要重新打包，可用 apktool 以 `AndroidManifest.xml` + `res` + `smali` 组装后签名，或把 `src` 里的代码作为参考在新工程中重建。

签名注意：`RemoteControlProvider` / `RemoteControlService` / `RemoteControlActivity` 声明了 signature 级权限 `com.byd.lite.permission.REMOTE_CONTROL`，调用方（如配套桌面组件）必须与主 APK 使用同一证书签名，否则会被 `SecurityException` 拒绝。

## 已知限制

- 云端接口依赖会话 token，重新登录后旧的 `signToken` / `encryToken` 立即失效，需要重新拉一次车辆列表。
- 状态字段名随固件版本有差异，`CloudCarDataSource` 里对多个候选键做了兼容取值，遇到新车型可能要补键名。
- 座椅加热/通风、左右充电口共用同一 `type`，需靠 `controlParamsMap` 的额外参数区分。
- `SharedPreferences` 中密码与 token 为明文保存，未做二次加密。
- 轮询默认 1 秒一次，长时间后台运行会明显耗电，建议按需调大间隔。
