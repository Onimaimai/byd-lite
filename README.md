# BYD Lite（`com.byd.lite`）

一个自制的比亚迪车控 App：用手机远程查看车辆状态、下发控制指令。Jetpack Compose 单 Activity 实现，重点是响应速度与可扩展的快捷入口（桌面小组件、快捷设置磁贴）。

当前分支 **v2.0**（前端完全重构版）：在 v1.1.8 预览版的基础上保留全部后端功能与交互逻辑，前端以 [Miuix](https://github.com/miuix-kotlin-multiplatform/miuix)（HyperOS 设计语言）与 [COUI](https://github.com/suqi8/coui)（ColorOS 17 设计语言）两个官方组件库重写，支持在设置中切换风格，首页采用悬浮底栏进行页面切换。

## 2.0 新特性

- **双 UI 风格**：Miuix / COUI 官方组件实现，设置页一键切换（`byd_lite_ui/style`）
- **悬浮底栏**：车辆 / 行程 / 预约 / 设置 四个主页面以悬浮胶囊底栏切换
- **完整保留 v1.1.8 功能**：云端登录、23 条车控指令、空调预约（多时间点）、充电守护、动态续航、最近行程与轨迹预览、桌面小组件（大小两套、后台刷新）、三个快捷磁贴、ContentProvider / Service / Activity 三种外部调用方式

## 功能

- **车辆状态**：车锁、四门/车窗/天窗/后备箱、空调与温度、电量与充电功率、续航、里程、四轮胎压、在线状态、GPS 位置
- **远程控制**：23 条指令，覆盖车门上锁/解锁、空调开关、座椅加热/通风、电池预热、车窗、天窗透气、后备箱、左右充电口、蝶翼门、前舱盖、熄火、闪灯、闪灯鸣笛寻车
- **快捷入口**
  - 桌面小组件两套（大/小），支持直接下发控制与刷新
  - 三个快捷设置磁贴：锁车、空调、寻车
  - `ContentProvider` / `Service` / 透明 `Activity` 三种外部调用方式，供同签名应用集成
- **空调预约**：多条预约、每条多时间点，按重复规则在指定时间开空调 / 解锁 / 上锁
- **充电守护**：在时间窗内监测充电是否停滞（SOC 长时间不变），异常时铃声 + 通知提醒
- **行程卡片**：最近行程（里程 / 耗电 / 轨迹预览，独立云端会话加密存储）
- **动态续航**：按当前电量 × 估算容量 ÷ 最近 50km 平均电耗实时估算
- **双数据源**：`Mock` 假数据用于无车调试，`Cloud` 走真实云端接口，设置页可切换

## 技术栈

| 层 | 选型 |
| --- | --- |
| 语言 | Kotlin 2.4（后端少量 Java：白盒加密 Wbsk/WbskTables） |
| UI | Jetpack Compose + Miuix 0.9.4 / COUI 2.3.0 双风格 |
| 架构 | 单 Activity，`CarController` 单例 + `StateFlow<VehicleState>` 状态中枢，`CarDataSource` 抽象数据源 |
| 网络 | `HttpURLConnection`（`user-agent` 伪装成 `okhttp/4.12.0`），协程 `Dispatchers.IO` |
| 加密 | 自研白盒 AES 信封（表驱动）+ 标准 `AES/CBC/PKCS5Padding` + SHA-1 变体签名 |
| 存储 | `SharedPreferences`（配置、会话、快照、定时与守护参数）；行程云端会话 AndroidKeyStore AES-GCM 加密 |
| 构建 | AGP 9.5.3 + Gradle 9.9.3 + GitHub Actions（`.github/workflows/build.yml`） |
| 最低 SDK | 31（compileSdk 37） |

## 目录结构

```
.
├── .github/workflows/build.yml  # CI：push 构建签名 APK
├── app/
│   ├── build.gradle.kts         # 模块构建（双 UI 库依赖、签名配置）
│   └── src/main/
│       ├── AndroidManifest.xml  # 组件与权限声明
│       ├── java/com/byd/lite/
│       │   ├── data/            # CarController、数据源、云端接口与加密
│       │   ├── ui/              # 双风格 UI（theme/kit/components + 各页面）
│       │   ├── charge/          # 充电守护
│       │   ├── range/ trip/     # 动态续航、行程
│       │   ├── widget/ qs/      # 小组件、磁贴
│       │   └── RemoteControl*.kt # 外部调用入口
│       └── res/                 # 小组件布局、图标、字符串
├── docs/                        # v1.x 技术文档（协议、指令表）
└── docs-v2/                     # 2.0 迁移规格（ui-spec.md、backend-api.md）
```

## 构建

```bash
./gradlew assembleRelease
```

签名：优先读根目录 `signing.properties`（`storeFile/storePassword/keyAlias/keyPassword`），其次环境变量 `SIGNING_*`（CI 注入）；都没有时回退 debug 签名。

## 外部调用

- Provider：`content://com.byd.lite.remote`，`call(method 任意, arg = 命令 id)`，返回 `Bundle("result")`
- Service：`startService(Intent("com.byd.lite.action.REMOTE_CONTROL").setClassName(...).putExtra("com.byd.lite.widget.extra.COMMAND", "1002"))`
- 透明 Activity：同上 extra，`startActivity` 后自动执行并消失

调用方必须与主 APK 使用同一证书签名（`com.byd.lite.permission.REMOTE_CONTROL`，signature 级）。

## 与 v1.x 的差异

- 前端全部重写：v1.x 的自绘组件体系（jadx 反编译维护）替换为 Miuix / COUI 官方组件
- 导航结构：v1.x 的「首页 + 顶栏子页」改为悬浮底栏四页
- 存储、广播、闹钟、通知等后端契约（键名、action、PendingIntent 请求码）保持不变，覆盖安装后配置无缝迁移
- 版本：versionCode 20 / versionName 2.0.0

## 已知限制（继承自 v1.x）

- 云端接口依赖会话 token，重新登录后旧的 `signToken` / `encryToken` 立即失效，需要重新拉一次车辆列表
- 状态字段名随固件版本有差异，`CloudCarDataSource` 里对多个候选键做了兼容取值，遇到新车型可能要补键名
- `SharedPreferences` 中密码与 token 为明文保存，未做二次加密
