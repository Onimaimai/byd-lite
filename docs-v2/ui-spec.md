# BYD Lite（com.byd.lite）v1.1.8 预览版 UI 与交互规格

> 证据基线：`/workspace/byd_src/charge_kt/**`（v1.1.8 Kotlin 源码，最高可信）、`/workspace/byd_src/smali_classes2/com/byd/lite/ui/**`（v1.1.8 最终字节码）、`/workspace/byd-lite/src/**`（v1.0.0 jadx 还原）。
> 标注 **[待确认]** 的条目未被逐行读到，未做推测。

## 1. 页面清单与导航结构

### 1.1 页面清单

| # | 页面 | 载体 | 入口 | v1.1.8 状态 |
|---|---|---|---|---|
| 1 | 首页（车辆状态 + 快捷控制 + 空调设置 + 最近行程） | `HomeScreen(onOpenSchedule)` | AppRoot 初始 | 沿用 v1.0，新增行程卡片与动态续航展示 |
| 2 | 空调预约页（概览 / 编辑 / 默认参数 三层） | `SchedulePage()` | 首页「预约设置」按钮 | v1.1.8 全新重写 |
| 3 | 设置页 | `SettingsScreen()` | AppRoot 顶栏右侧图标按钮（仅首页可见） | 沿用 v1.0，注入「使用动态续航」「充电守护」两个条目 |
| 4 | 充电守护设置页 | 独立 Activity `ChargeGuardSettingsActivity`（`ComponentActivity` + `setContent { ChargeGuardPage(onBack={finish()}) }`） | 设置页「充电守护」卡片 | v1.1.8 新增 |
| 5 | 首启登录弹窗 | `FirstLaunchLoginDialog(onDismiss)`（Compose `Dialog` 包 `Card`） | `AppRoot` 自动判定 | 沿用 v1.0 |

### 1.2 `AppRoot` 导航模型（已核对 v1.1.8 `AppRootKt.smali`）

```kotlin
AppRoot(open: String? = null)
var sub by remember { mutableStateOf(when (open) { "schedule" -> SubPage.Schedule; "settings" -> SubPage.Settings; else -> null }) }
var showLogin by remember { mutableStateOf(CloudConfigStore.config.username.isBlank()) }
```

- `SubPage` 枚举：`Schedule("预约设置")`、`Settings("设置")`；`title` 即顶栏标题。
- 结构：`Scaffold(topBar = SmallTopAppBar(title, navigationIcon, actions), content = { Box(fillMaxSize().padding(innerPadding)) { <页面> } })`
  - 标题：`sub?.title ?: "首页"`。
  - **左侧按钮**：仅 `sub != null` 时出现，`TextButton("返回")`：先 `if (AppBack.handle()) return`，否则 `sub = null`。
  - **右侧按钮**：仅 `sub == null` 时出现，`IconButton` → `sub = SubPage.Settings`。
  - **系统返回键**：`BackHandler(enabled = sub != null) { sub = null }`。
  - 内容分发：`null` → `HomeScreen(onOpenSchedule = { sub = SubPage.Schedule })`；`Schedule` → `SchedulePage()`；`Settings` → `SettingsScreen()`
- 首启弹窗：`if (showLogin) FirstLaunchLoginDialog(onDismiss = { showLogin = false })`。
- `open` 参数来源：`MainActivity` 读 `intent.getStringExtra("open")`。

### 1.3 `AppBack`（页面内层返回分发，`ui/AppBack.kt`，v1.1.8 新增）

```kotlin
object AppBack {
    @Volatile private var handler: (() -> Boolean)? = null
    @JvmStatic fun install(h: (() -> Boolean)?) { handler = h }
    @JvmStatic fun handle(): Boolean = try { handler?.invoke() ?: false } catch (_: Throwable) { false }
}
@Composable fun InstallBackHandler(handler: () -> Boolean) {
    SideEffect { AppBack.install(handler) }
    DisposableEffect(Unit) { onDispose { AppBack.install(null) } }
}
```

用途：AppRoot 顶栏「返回」先把返回交给当前子页；返回 `true` = 已消费，`false` = 交给 AppRoot 回首页。当前唯一使用者：`SchedulePage`。

## 2. 首页 HomeScreen

### 2.1 数据与刷新

- 状态：`CarController.state`（`StateFlow<VehicleState>`）经 `collectAsState`；能力集 `CarController.capabilities`。
- 外层 `PullToRefresh(refreshing, onRefresh, Modifier.fillMaxSize())`：`onRefresh`：`refreshing = true` → `launch { CarController.refresh() }` → `refreshing = false`。
- 列表：`LazyColumn(fillMaxWidth, contentPadding = PaddingValues(horizontal=14.dp, vertical=10.dp), verticalArrangement = spacedBy(10.dp))`。
- 列表项：`VehicleHeader(state)`、`RealtimeStatusCard(state)`、`QuickControlCard(state, scope, capabilities)`、`AcSettingsCard(state, onOpenSchedule)`；v1.1.8 注入「最近行程」卡片（`trip.registerRecentTripItem(scope)`，key `recent_trip_card`）。

### 2.2 头部 `VehicleHeader(state)` / `OnlineBadge(online)`

- `OnlineBadge(online)`：在线/离线徽标。
- `MiniMetric(iconRes, value, highlight, trailingIconRes)`：图标 + 数值单行指标。
- **v1.1.8 动态续航展示 `HeaderRangeMetric(icon, text, flag, tint)`**：
  ```kotlin
  val estimated = text.endsWith("·动态")
  val value = text.substringBefore('·')
  if (!estimated) MiniMetric(icon, value, flag, tint)
  else Row { Image(vectorResource(icon), 16.dp, tint = Color(0xFF34C759))
             BasicText(value, padding(start=6.dp),
                       TextStyle(Color(0xFF34C759), 14.sp, FontWeight.SemiBold), maxLines = 1) }
  ```
  - 续航文本带后缀 `·动态` 表示估算值；展示时去掉后缀，用估算色 `#34C759`（图标与数值同色）。
  - 来源：`RangeDisplay.homeText(original, vin)` → `"<value> km·动态"` 或 `"<original> km"`。

### 2.3 实时状态 `RealtimeStatusCard(state)` → `StatusRow(items: List<StatusItem>)`

- 格式化助手：
  - `tireValue(v)`：`<= 0` → `"—"`；整数 → `"<int> kPa"`；否则 `"%.1f kPa"`。
  - `doorText(doors)`：`openCount == 4` → `"全开"`；`0` → `"已关闭"`；否则 `"开{n}扇"`。
  - `cycleLabel(mode)`：`1` → `"外循环"`，其它 → `"内循环"`。

### 2.4 空调设置卡 `AcSettingsCard(state, onOpenSchedule)`

- 标题行：图标 `ic_tile_ac`（20dp，primary）+ `"空调设置"`（15sp SemiBold）。
- 右侧状态文本：`acOn ? "已开启 ${acTempC.toInt()}°C" : "已关闭"`（13sp Medium；acOn 时 primary 否则 onBackgroundVariant）。
- 循环模式区：大号 `cycleLabel(cycleMode)`（26sp Bold）+ `"循环模式"`（12sp variant）。
- 操作行（两个等宽 Button）：
  | 按钮文案 | 行为 |
  |---|---|
  | `循环模式` | `cycleMode` 在 1↔2 切换并持久化 `AcScheduleStore.setCycleMode(context, mode)` |
  | `预约设置` | `onOpenSchedule()` → `sub = SubPage.Schedule` |

### 2.5 快捷控制 `QuickControlCard(state, scope, capabilities)`

- 内部 `doSend` 协程；`labelFor` / `iconFor` 决定按钮文案与图标；`capabilities.supports(cmd)` 决定按钮可见性。
- 按钮 `labelFor` 覆盖表：

  | ControlCommand | 首页按钮文案 | 图标 |
  |---|---|---|
  | LOCK | 上锁 | `ic_tile_lock` |
  | UNLOCK | 解锁 | `ic_act_unlock` |
  | AC_ON | 开空调 | `ic_tile_ac` |
  | AC_OFF | 关空调 | `ic_tile_ac` |
  | SHUTDOWN | 熄火 | `ic_act_power` |
  | FIND_CAR | 闪灯鸣笛 | `ic_tile_find` |
  | 其它 | `command.label` | `ic_st_car` |

## 3. 快捷控制 23 条指令（完整表）

| 序 | 枚举 | id | type | label | 分组 |
|---|---|---|---|---|---|
| 1 | LOCK | 1002 | LOCKDOOR | 车门上锁 | LOCKING（车锁） |
| 2 | UNLOCK | 1001 | OPENDOOR | 车门解锁 | LOCKING |
| 3 | AC_ON | 1003 | OPENAIR | 开启空调 | CLIMATE（空调） |
| 4 | AC_OFF | 1030 | CLOSEAIR | 关闭空调 | CLIMATE |
| 5 | SEAT_HEAT | 1013 | VENTILATIONHEATING | 座椅加热 | CLIMATE |
| 6 | SEAT_VENT | 1012 | VENTILATIONHEATING | 座椅通风 | CLIMATE |
| 7 | WARM_BATTERY | 1027 | WARMBATTERY | 电池预热 | CLIMATE |
| 8 | WINDOW_CLOSE | 1007 | CLOSEWINDOW | 关闭车窗 | WINDOW（车窗） |
| 9 | WINDOW_OPEN | 1028 | DOWNWINDOW | 开启车窗 | WINDOW |
| 10 | SKY_VENT | 1029 | OPENAIR | 天窗透气 | WINDOW |
| 11 | TRUNK_OPEN | 1019 | OPENTRUNK | 开后备箱 | TRUNK（后备箱） |
| 12 | TRUNK_CLOSE | 1020 | CLOSETRUNK | 关后备箱 | TRUNK |
| 13 | CHARGE_L_OPEN | 1031 | CHARGINGCOVER | 开左充电口 | CHARGE（充电口） |
| 14 | CHARGE_L_CLOSE | 1032 | CHARGINGCOVER | 关左充电口 | CHARGE |
| 15 | CHARGE_R_OPEN | 1033 | CHARGINGCOVER | 开右充电口 | CHARGE |
| 16 | CHARGE_R_CLOSE | 1034 | CHARGINGCOVER | 关右充电口 | CHARGE |
| 17 | WING_OPEN | 1043 | BUTTERFLY_WING_DOOR | 开蝶翼门 | WING（蝶翼门） |
| 18 | WING_CLOSE | 1044 | BUTTERFLY_WING_DOOR | 关蝶翼门 | WING |
| 19 | FRONT_HATCH_OPEN | 1041 | FRONTHATCH | 开前舱盖 | HATCH（前舱盖） |
| 20 | FRONT_HATCH_CLOSE | 1042 | FRONTHATCH | 关前舱盖 | HATCH |
| 21 | SHUTDOWN | 1009 | CLOSEAIR | 车辆熄火 | POWER（动力） |
| 22 | FLASH | 1010 | FLASHLIGHTNOWHISTLE | 闪灯 | FIND（寻车） |
| 23 | FIND_CAR | 1005 | FINDCAR | 闪灯鸣笛 | FIND |

- `ControlCommand.Companion.fromId(id: String)`（widget/磁贴用 id 字符串查表）。
- 结果模型：`ControlResult.Success(message)` / `ControlResult.Failure(message)`。
- 全局互斥：`CarController.busy`（StateFlow&lt;Boolean&gt;）为 true 时磁贴直接 return。

## 4. 首启登录弹窗 `FirstLaunchLoginDialog(onDismiss)`

- 触发：`CloudConfigStore.config.username` 为空白。
- 载体：`Dialog` → `Card(fillMaxWidth, contentPadding = 20.dp)`。
- 控件（自上而下）：
  1. 标题 `"登录比亚迪账号"`（18sp Bold）
  2. 说明 `"只需账号与密码，IMEI / imeiMD5 / 车架号将自动生成或获取"`（12sp variant）
  3. 输入框 1：值 `config.username`，placeholder `"账号（手机号）"`，singleLine
  4. 输入框 2：值 `config.password`，placeholder `"密码"`，`PasswordVisualTransformation()`
  5. 按钮行：主按钮 `busy ? "登录中…" : "登录"`（enabled = !busy）；次按钮 `"稍后"` → `onDismiss()`
- 「登录」点击链：
  ```kotlin
  if (config.username.isBlank() || config.password.isBlank()) { Toast("请填写账号和密码"); return }
  CloudConfigStore.save(context, config)
  config = CloudConfigStore.regenerateDeviceIdentity(context)
  CarController.switchSource(SourceMode.Cloud)
  busy = true
  launch {
      val msg: String = CarController.testCloud()
      busy = false
      Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
      if (!msg.startsWith("失败")) onDismiss()
  }
  ```
- 弹窗关闭（`Dialog(onDismissRequest)`）：`if (!busy) onDismiss()`。

## 5. 空调预约页 `SchedulePage`（v1.1.8 全新，已全文核对）

### 5.1 常量

```kotlin
DURATIONS   = listOf(10, 15, 20, 25, 30)
DAY_NAMES   = arrayOf("一","二","三","四","五","六","日")  // weekdays 1..7
REPEATS     = listOf("ONCE","DAILY","WEEKDAYS","WEEKENDS","CUSTOM")
REPEAT_LABELS = listOf("仅一次","每天","工作日","周末","自定义")
ACTIONS     = listOf("AC_ON", "UNLOCK", "LOCK")
```
- `hhmm(h,m)` → `"%02d:%02d"`；`cycleLabel(mode)`：`1`→`"外循环"`，否则 `"内循环"`。
- `pointsOf(item)`：`AcScheduleEngine.timePointsOf(item)`，异常或空回退 `listOf(hour*60+minute)`。
- `withTimes(d, times)`：每项 `coerceIn(0,1439)` → `distinct()` → `sorted()`；空则原样；写入 `times` 且同步 `hour/minute`。
- `dayPrefix(at, now)`：同日→`"今天"`，次日→`"明天"`，否则 `MM-dd`。
- `nextTriggerLabel(item, now)`：`upcoming(item, now).firstOrNull() ?: nextTrigger(item, now)`；`<=0` → `"—"`。

### 5.2 页面内状态

```kotlin
var items        by remember { mutableStateOf(AcScheduleEngine.loadAll(ctx)) }
var defaults     by remember { mutableStateOf(AcScheduleEngine.remoteDefaults(ctx)) }
var editingId    by remember { mutableIntStateOf(-1) }   // -1 无；0 新增；>0 编辑
var draft        by remember { mutableStateOf<AcItem?>(null) }
var showDefaults by remember { mutableStateOf(false) }
var diagExpanded by remember { mutableStateOf(false) }
var diagRefresh  by remember { mutableIntStateOf(0) }
```
- `persist(list)`：`items = list; AcScheduleEngine.saveAll(ctx, list); AcScheduleEngine.apply(ctx)`（每次改动都重排闹钟）。
- `updateDefaults(d)`：`defaults = d; AcScheduleEngine.saveRemoteDefaults(ctx, d)`。
- `openTimePicker(h, m, onSet)`：原生 `TimePickerDialog`，24h 跟随系统；`ctx !is Activity` 直接 return。

### 5.3 返回层级（两层）

```kotlin
InstallBackHandler {
    when {
        draft != null        -> { draft = null; editingId = -1; true }
        showDefaults         -> { showDefaults = false; true }
        else -> false
    }
}
BackHandler(enabled = draft != null || showDefaults) { /* 同语义 */ }
```
渲染顺序：`draft != null` → 编辑页；否则 `showDefaults` → 默认参数页；否则概览页。

### 5.4 概览页

| 区块 | 内容与行为 |
|---|---|
| 标题列 | `"空调预约"` 22sp Bold；副标题：空 → `"还没有预约，点下方按钮新建"`，否则 `"共 {items.size} 条 · 已启用 {enabledCount} 条"` |
| 空态卡 | `"暂无预约"` + `"可以设置每天固定时间自动开空调、解锁或上锁。"` |
| 预约卡 | clickable 进入编辑（`editingId = item.id; draft = item.copy()`）：时间行 `points.joinToString(" · ")`（多点 22sp / 单点 28sp Bold）+ 右侧 `ActionBadge(action)`；`repeatLabel(item)`；仅 AC_ON：`"{durationMin} 分钟 · {cycleLabel(cycleMode)}"`；enabled → `"下次 {nextTriggerLabel}"`（12sp primary）否则 `"已关闭"`；右侧 Switch 切 enabled → `persist(...)` |
| 新建按钮 | 全宽 `"＋ 新建预约"`；`draft = AcItem(id=0, enabled=true, repeat="DAILY", weekdays=[1..7], hour=8, minute=0, action="AC_ON", durationMin/tempC/cycleMode=defaults, times=[480])` |
| 默认参数入口卡 | `"远程开空调默认参数"` + `"{defaults.durationMin} 分钟 · {cycleLabel}"` + `"›"`；clickable → `showDefaults = true` |
| 运行状态卡 | 头行 clickable 切换展开 `"运行状态"` + `"收起 ▲"/"展开 ▼"`；展开读 `byd_lite_ac_diag`：`上次触发/预约动作/上次结果/完成时间(非空)/上次异常(非空)/原始参数` |

`ActionBadge(action)`：LOCK 底 secondary；UNLOCK 底 surface（前景 onBackground）；AC_ON 底 primary（前景 White）；圆角 6dp，12sp Bold。
`repeatLabel(item)`：ONCE→仅一次、DAILY→每天、WEEKDAYS→工作日、WEEKENDS→周末、CUSTOM→`"每周 " + 星期`。
`actionLabel(action)`：LOCK→车门上锁、UNLOCK→车门解锁、其它→开启空调。

### 5.5 编辑子页 `EditView`

顶栏：标题 `isNew ? "新建预约" : "编辑预约"`（20sp Bold）；副标题 `isNew ? "设置后点底部保存" : repeatLabel(d)`；右上 `"删除"`（仅编辑态，14sp variant）。

| 区块 | 控件 | 行为 |
|---|---|---|
| ① 动作 | `FieldTitle("动作")` + `ChoiceGrid(actionLabels, idx, perRow=3)` | `d.copy(action = ACTIONS[idx])` |
| ② 启动时间 | `FieldTitle("启动时间（可多个）")`；每点一行 `hh:mm`（26sp Bold）+ `"点击修改"`（13sp primary）整行 clickable 弹 TimePicker；多点时右侧 `"✕"` 删除 | 改：`withTimes(d, points.also{ it[index] = h*60+m })`；删：过滤掉该 index |
| ② 追加时间 | `Chip("＋ 添加时间点", fillMaxWidth)` | 初值 `(last + 60) % 1440`；`!points.contains(candidate)` 才追加；重复静默忽略 |
| ③ 重复 | `FieldTitle("重复")` + `ChoiceGrid(REPEAT_LABELS, perRow=3)` | WEEKDAYS→[1..5]、WEEKENDS→[6,7]、CUSTOM→保留、其它→[1..7] |
| ③ 自定义星期 | 仅 CUSTOM：一行 7 Chip（一…日） | `next = if(on) weekdays - day else weekdays + day`；空则保留原值 |
| ④ 空调参数 | 仅 AC_ON：`"开启时长"` ChoiceGrid(["10 分".."30 分"], perRow=5)；`"循环模式"` ChoiceGrid(["外循环","内循环"], perRow=2) | 时长 → `durationMin = DURATIONS[idx]`；循环 → `cycleMode = idx==0 ? 1 : 2` |
| 保存 | 全宽 `"保存"`（16sp） | `fixed = withTimes(draft, pointsOf(draft))`；id==0 → 最大 id+1；追加或替换；`persist`；Toast `"已保存"` |
| 取消 | 全宽文本按钮 `"取消"` | `draft = null; editingId = -1` |
| 删除 | 顶栏 `"删除"` | `persist(items.filter { it.id != editing.id })`；Toast `"已删除"`；无二次确认 |

### 5.6 默认参数子页 `DefaultsView`

- `"远程开空调默认参数"`；说明 `"在 App 内直接点「远程开空调」时使用的参数；修改后立即生效。"`。
- `"开启时长"` ChoiceGrid（10-30 分，perRow=5）；`"循环模式"` ChoiceGrid（perRow=2）；改动立即 `saveRemoteDefaults`。
- **温度不在 UI 中设置**。

### 5.7 数据模型与存储（`AcScheduleEngine.kt`）

```kotlin
data class AcItem(
  var id: Int = 0, var enabled: Boolean = true, var repeat: String = "DAILY",
  var weekdays: List<Int> = listOf(1..7), var hour: Int = 8, var minute: Int = 0,
  var action: String = "AC_ON", var durationMin: Int = 10, var tempC: Int = 24,
  var cycleMode: Int = 2, var times: List<Int> = emptyList()
)
data class RemoteAcDefaults(var tempC: Int = 24, var durationMin: Int = 10, var cycleMode: Int = 2)
```

| prefs 文件 | 键 | 说明 |
|---|---|---|
| `byd_lite_ac_schedule` | `items` | JSON 数组 |
| 同上 | `armed_ids` | `"id:slot,..."` 已登记闹钟 |
| `byd_lite_ac_diag` | 诊断键 | 见 §5.9 |
| `byd_lite_ac_defaults` | `tempC/durationMin/cycleMode` | 远程开空调默认参数 |

- 常量：`ACTION = "com.byd.lite.action.AC_SCHEDULE"`、`EXTRA_ID="schedule_id"`、`EXTRA_SLOT="schedule_slot"`、`LEGACY_REQ=0x3e9`、`REQ_BASE=2000`。
- `span(min)`：`<=10→1, <=15→2, <=20→3, <=25→4, else→5`。
- `acOnParams(tempC, cycleMode, durationMin)` → JSON：`{"tempType":0,"tempStepType":1,"mainT":"<24>","mainSettingTemp":<(t-16) clamp 1..17>,"copilotSettingTemp":0,"cycleMode":<1|2>,"remoteMode":4,"timeSpan":<1..5>,"ventilateStatus":2}`，`t = tempC.coerceIn(16,32)`。
- 调度 `apply(ctx)`：取消 legacy 与 armed_ids → 对每个 enabled item 每时间点（slot &lt; 16）登记 `PendingIntent(requestCode = 2000 + id*16 + slot, FLAG_UPDATE_CURRENT or FLAG_IMMUTABLE)`；`canScheduleExactAlarms()` → `setExactAndAllowWhileIdle`，否则 `setAndAllowWhileIdle`，再退 `set`。
- 触发执行 `runItem`：`LOCK → ControlCommand.LOCK(null)`、`UNLOCK → UNLOCK(null)`、其它 → `AC_ON + acOnParams(...)`；`ensureInit` → `send(cmd, params)`；`finally`：`repeat=="ONCE"` 且仍 enabled → `enabled=false` + 重排；持 `PARTIAL_WAKE_LOCK("bydlite:ac_schedule", 3 分钟)`；`dry_run` extra 只记诊断。
- `AcScheduleBootReceiver`：`BOOT_COMPLETED` / `LOCKED_BOOT_COMPLETED` / `MY_PACKAGE_REPLACED` → `apply(ctx)`。

### 5.9 诊断键（`byd_lite_ac_diag`）

`run_count`、`last_trigger_ms`、`last_trigger_at`（MM-dd HH:mm:ss）、`last_plan`、`last_item_id`、`last_action`、`last_result`、`last_result_at`、`last_params`、`last_cost_ms`、`last_duration_min`、`last_time_span`、`last_error`、`last_finish_at`、`last_busy_before`、`last_pre_status`、`last_state_before`、`last_state_after`、`last_status_after`。

## 6. 充电守护（v1.1.8 新增）

### 6.1 设置页入口卡 `ChargeGuardEntryCard`

- `registerChargeGuardItem(scope)` → `item(key = "charge_guard_entry")`。
- 整行 clickable → `Intent().setClassName(ctx, "com.byd.lite.charge.ChargeGuardSettingsActivity")`（非 Activity 加 NEW_TASK）。
- `CardTitle("充电守护", weight 1)` + `"›"`（22sp variant）；下行摘要（ON_RESUME 刷新）：
  | 条件 | 文案 |
  |---|---|
  | `!enabled` | `未启用 · 电量长时间不涨时响铃提醒` |
  | `enabled && !window_enabled` | `已启用 · 全天守护` |
  | `enabled && window_enabled` | `已启用 · 每天 {hhmm(start)}–{hhmm(end)}{跨天标注}` |

### 6.2 页面 `ChargeGuardPage(onBack)`

prefs `byd_lite_charge_guard`。状态：

| 变量 | 键 | 默认 | 控件 |
|---|---|---|---|
| `enabled` | `enabled` | `false` | Switch |
| `alertNotCharging` | `alert_not_charging` | `true` | Switch |
| `windowOn` | `window_enabled` | `false` | Switch |
| `startMin` | `window_start` | `1320`（22:00） | TimePicker |
| `endMin` | `window_end` | `420`（07:00） | TimePicker |
| `staleMin` | `stale_min` | `60` | Slider 15..180（5 步进） |
| `repeatMin` | `repeat_min` | `10` | Slider 5..60（5 步进） |

`resetSession()` → `session=false; change_at=0; alert_at=0`。

**顶栏**：居中 `"充电守护"`（16sp Bold）；CenterStart `Button(onBack) { Text("返回") }`。

**内容**（verticalScroll，padding 14/6/24，spacedBy 8dp）：

1. `CardTitle("守护总开关")`
   - `ToggleRow("电量长时间不涨时响铃提醒", enabled)`：开 → `resetSession()` + `ChargeGuardReceiver.schedule(ctx)`；关 → `cancel(ctx)` + `stopRing(ctx)` + `cancelNotif(ctx)`。
   - `ToggleRow("车端显示未在充电时也提醒", alertNotCharging)`：仅写键。
2. `CardTitle("守护时间段")`
   - `ToggleRow("仅在指定时间段内守护", windowOn)`：写键；`resetSession()`；关时 `stopRing`；若 enabled 则 `schedule`。
   - `InfoRow("生效时段", ...)`：`!on → "全天守护"`；`start == end → "全天守护（起止相同）"`；否则 `"每天 HH:mm–HH:mm"` +（跨天）。
   - `InfoRow("当前状态", ...)`：`"全天守护"` / `"在时段内，正常守护"` / `"不在时段内，不会响铃"`。
   - 三按钮一行：`"开始 {hh:mm}"`、`"结束 {hh:mm}"`、`"全天"`（windowOn=false + 写键 + resetSession + schedule）。
3. `CardTitle("提醒条件")`
   - `InfoRow("电量多久未变化算异常", "{staleMin} 分钟")` + Slider（变化才写）。
   - `InfoRow("重复提醒间隔", "{repeatMin} 分钟")` + Slider。
4. `CardTitle("手动操作")`
   - 三按钮：`"立即检查"`（发 CHECK 广播 + Toast `"已触发刷新"`）、`"试听铃声"`（`playRing` + `postNotif`）、`"停止铃声"`（`stopRing` + `cancelNotif`）。
   - 全宽 `"电池优化设置"` → `Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS`。
5. `CardTitle("运行状态")`（只读，同 prefs）
   - `InfoRow("功能", enabled ? "已启用" : "未启用")`
   - `seen_at > 0` → `InfoRow("最近数据", "{MM-dd HH:mm}  {soc}%  {充电中|未充电}")`
   - `change_at > 0` → `InfoRow("计时起点", "{MM-dd HH:mm} · {n} 分钟未变化")`
   - `next_at > 0` → `InfoRow("下次后台检查", fmt)`；`alert_at > 0` → `InfoRow("上次提醒", fmt)`

## 7. 动态续航（v1.1.8 新增）

### 7.1 设置页开关卡 `RangeSwitchCard`

- `registerRangeSettings(scope)` → `item(key = "range_display_settings")`。
- prefs：`byd_range_estimate` / `use_estimated_range`（默认 false）。
- `SectionCard { Row(SpaceBetween) { Column(weight 1){ CardTitle("使用动态续航"); 说明 } Switch } }`
- 说明：`"按当前电量 × 估算容量 ÷ 最近50km平均电耗实时估算，不可用时显示原车续航。"`
- Switch 行为：写键 → 找 Activity → **`Activity.recreate()`**。

### 7.2 首页展示

续航文本以 `"·动态"` 结尾时按估算值渲染（去后缀、`#34C759`），否则原样式。来源 `RangeDisplay.homeText(original, vin)`。

## 8. 行程卡片（v1.1.8 新增，`trip/`）

### 8.1 挂载

- `registerRecentTripItem(scope)` → `item(key = "recent_trip_card") { RecentTripCard() }`。
- `RecentTripSource`：`provider + revision`；`install`/`refresh` 使 `revision++`。
- 首次组合：`LaunchedEffect(Unit) { TripCloud.restore(context) }`。

### 8.2 数据模型

```kotlin
data class RecentTrip(startedAtMs, endedAtMs, distanceKm, durationMinutes, energyKwh, startLabel, endLabel,
  vehicle, vehicleVin, batteryCurve, estimate: RangeEstimator.Result?, avgKwhPer100Km, estimatedRemainingKm,
  currentSoc, ongoing: Boolean, endReason, maxSpeed, pointCount, tripId)
```

### 8.3 状态机与展示

状态 `TripUi`：`Unavailable / Loading / Empty / Failed / Ready(trip)`。
`LaunchedEffect(source, revision)` 中 `withContext(Dispatchers.IO){ source.loadLatest(context) }`；`AuthExpired` → `TripCloud.expired(ctx, source)`。

卡片：`SectionCard { CardTitle("最近行程"); sessionMessage?; 状态; 操作按钮区 }`

Ready 字段（缺失不显示）：
- `InfoRow("出发时间", yyyy-MM-dd HH:mm)`；`ongoing` → `InfoRow("行程状态", "进行中")`；否则 `InfoRow("结束时间", …)`；endReason：`"lock"→"已锁车"`、`"timeout"→"超时结束"`
- `InfoRow("时长", …)`：进行中按 `(now - startedAt)/60000` 每 30s 刷新；`< 60` → `"{n} 分钟"`，否则 `"{n/60} 小时 {n%60} 分"`
- `InfoRow("里程", "%.2f km")`、`InfoRow("耗电百分比", "${estimate.socDropPercentPoints}%")`、`InfoRow("预计剩余里程", "%.0f km")`、`InfoRow("50km平均电耗", "%.1f kWh/100km")`、`InfoRow("最高速度", "${round(maxSpeed)} km/h")`
- `tripId != null` → `RoutePreview(source, revision, tripId)`

操作按钮（`compact = maxWidth >= 380.dp`）：
- `source == null` → `Button("登录行程云端")` → `TripCloud.loginDialog(activityContext, scope)`
- 否则 `"刷新行程"`（`RecentTripSource.refresh()`）+ `"退出行程云端"`（`TripCloud.logout(context)`）

### 8.4 轨迹预览 `RoutePreview`

- `Loading` → `InfoRow("轨迹", "加载中")`；`Failed` → `"加载失败，请刷新行程重试"`；`< 2 点` → `"有效轨迹点不足"`。
- `Canvas(fillMaxWidth().height(160.dp))`：经纬度等距投影（经度 ±180 环绕修正、cos(平均纬度) 压缩），pad 12dp，等比缩放居中；路径 `#ff4285f4`、`Stroke(3dp, Round)`；起点 `#16a34a`（5dp）、终点 `#dc2626`（5dp）。

### 8.5 行程云端（`TripCloud` + `SessionVault`）

- Base URL：`https://byd.qiyork.icu`；connect 12s / read 15s；响应体上限 1 MiB。
- 登录弹窗（原生 AlertDialog）：标题 `"登录行程云端"`；说明 `"账号和密码仅用于登录，不保存在本机；登录会话加密保存在本机，会话失效后需重新登录。"`；EditText hint `"云端账号"` / `"云端密码"`；按钮 `"取消"` / `"登录"`。
  - 空 → Toast `"请输入账号和密码"`；`POST /api/auth/login {"username","password"}` → Set-Cookie 取 `byd_token=`；成功 → `SessionVault.save` → `install(CloudProvider)` → Toast `"行程云端登录成功"`；失败 → Toast(LONG) `"登录失败，请检查账号、密码或网络"`。
- 请求：`GET /api/trips?limit=3&offset=0`（Cookie）；401/403 → `AuthExpired`；`GET /api/trips/{id}` 取 `points[]`（≤1000 点保留首尾）；`GET /api/vehicles` 取车名（plate → model → label，否则 vin 后 6 位）。
- 会话存储 `SessionVault`：`noBackupFilesDir/trip_session_v1`（AtomicFile），AES-GCM（AndroidKeyStore 别名 `byd_trip_session_v1`），格式 `[1, 12, iv(12), ciphertext]`。
- `logout(ctx)`：清会话 + `RecentTripSource.install(null)`。

## 9. 设置页 `SettingsScreen`（v1.1.8）

- `LazyColumn(fillMaxWidth, contentPadding 14dp/12dp, spacedBy 12dp)`，items 顺序：
  1. 页首文本/标题
  2. 数据源卡片（读 `CarController.mode`，切换 Mock/Cloud）
  3. `registerRangeSettings` → key `range_display_settings`
  4. `registerChargeGuardItem` → key `charge_guard_entry`
  5. 登录相关字段（`LoginField(label, value, …)` + `CloudConfig` 状态 + busy + toast 文本状态）
- 已知交互（v1.0 基线）：切换 `Mock`/`Cloud`（`CarController.switchSource`）；`pollEnabled` / `pollIntervalSec` 设置。

## 10. 桌面小组件（两套）

### 10.1 布局

**大组件 `widget_vehicle_large.xml`**（根 `FrameLayout @id/widget_root`，背景 `widget_card_bg`，padding 4dp；内层 LinearLayout vertical padding 16dp）：

| id | 类型/样式 | 默认文本 |
|---|---|---|
| `tv_car_name` | 13sp `widget_text_secondary` | 汉 EV |
| `tv_battery` | 34sp Bold `widget_text_primary` | 82 |
| （固定后缀） | 18sp | ` %` |
| `tv_range` | 34sp Bold paddingStart 8dp | 512 km |
| `tv_status` | 13sp `widget_accent` | 已上锁 · 空调关闭 |
| `btn_refresh` | 13sp `widget_btn_text` `widget_btn_bg` | 刷新 |
| `tv_refresh_time` | 10sp secondary gravity end | --:-- |
| `btn_lock` | 4 等分按钮 15sp `widget_btn_bg` | 解锁 |
| `btn_ac` | 15sp | 空调 |
| `btn_trunk` | 15sp | 熄火 |
| `btn_find` | 15sp `widget_btn_primary_bg` | 寻车 |

**小组件 `widget_vehicle_small.xml`**（内层 padding 8dp）：`tv_car_name`（12sp）、`tv_refresh_time`（9sp）、`tv_battery`（18sp "82%"）、`tv_range`（18sp 自动缩放 12-18sp）、`tv_status`（10sp）、`btn_lock` + `btn_ac`（两个等宽按钮）。

### 10.2 广播契约（`widget/WidgetContract.java`）

```java
ACTION_CONTROL = "com.byd.lite.widget.ACTION_CONTROL";   // extra: EXTRA_COMMAND
ACTION_REFRESH = "com.byd.lite.widget.ACTION_REFRESH";
EXTRA_COMMAND  = "com.byd.lite.widget.extra.COMMAND";    // 命令 id 字符串，如 "1002"
```

### 10.3 渲染与点击行为（WidgetRenderer）

- `updateAll(context, state)` → `updateLarge` + `updateSmall`；`requestCode(widgetId, slot) = widgetId * 16 + slot`；flags `FLAG_UPDATE_CURRENT | FLAG_IMMUTABLE`。
- 大组件：`btn_lock` 文案 `locked ? "解锁" : "上锁"`（发反向指令 slot 1）；`btn_ac` 文案 `acOn ? "关空调" : "开空调"`（slot 2）；`btn_trunk` 固定 `"熄火"` → SHUTDOWN（slot 3）；`btn_find` → FIND_CAR（slot 4）；`btn_refresh` → ACTION_REFRESH（slot 0）。
- 小组件：`btn_lock` / `btn_ac`（slot 1/2）。
- `tv_range` 大组件 `"  ·  续航 " + rangeKm + "km"`（动态续航走 `RangeDisplay.text/compactText`）；`tv_status`：`(locked?"已锁":"未锁") + "·" + (acOn?"空调开":"空调关")` + 优先级后缀（charging→`·充电` else doors.anyOpen→`·车门` else windowsOpen→`·车窗`）。
- `tv_refresh_time`：`BgRefresh.stampText(ctx, short)`（"HH:mm" / "刷新 HH:mm"）。
- `BaseVehicleWidgetProvider.onReceive`：`ACTION_REFRESH` → `runAsync { CarController.refresh() }`；`ACTION_CONTROL` / `BG_REFRESH` → `fromId` 校验后 `runAsync { send; refresh }`。

## 11. 三个 QS 磁贴（已核对）

基类 `qs/BaseCarTileService`：

| 回调 | 行为 |
|---|---|
| `onStartListening()` / `onTileAdded()` | `ensureInit(this)` → `updateTile()` |
| `onClick()` | `ensureInit` → 若 `busy.value == true` 直接 return → `onOptimisticToggle()` → `launch { sendCommand(); updateTile() }` |
| `onDestroy()` | `scope.cancel()` + `job.cancel()` |
| `apply(id, active, label)` | `setState(active?2:1)`；`setLabel`；`setIcon`；`updateTile()` |
| `toggleLock()` | `locked ? UNLOCK : LOCK` |
| `toggleAc()` | `acOn ? AC_OFF : AC_ON` |
| `findCar()` | `FIND_CAR` |

| 磁贴 | label | 图标 | 指令 |
|---|---|---|---|
| 车门 | `车门` | `ic_st_car` | `toggleLock` |
| 空调 | `空调` | `ic_tile_ac` | `toggleAc` |
| 寻车 | `寻车` | `ic_tile_find` | `findCar` |

## 12. 存储键汇总（UI 相关）

| prefs 文件 | 键 | 默认 |
|---|---|---|
| `byd_lite_charge_guard` | `enabled/alert_not_charging/window_enabled/window_start/window_end/stale_min/repeat_min` | false/true/false/1320/420/60/10 |
| `byd_lite_ac_schedule` | `items`(JSON) / `armed_ids` | — |
| `byd_lite_ac_defaults` | `tempC/durationMin/cycleMode` | 24/10/2 |
| `byd_lite_ac_diag` | 见 §5.9 | — |
| `byd_range_estimate` | `use_estimated_range` | false |
| `byd_lite_cloud` | username/password/vin/imei/imeiMd5/mode/pollEnabled/pollIntervalSec/… | 见 backend-api.md |
| `byd_lite_state` | `vehicle_state`(JSON) | — |
| `byd_lite_widget` | `bg_enabled/bg_min/last_refresh_ms/last_refresh_hhmm` | true/5/—/"" |
| `noBackupFilesDir/trip_session_v1` | 密文会话（非 prefs） | — |

## 13. 文案速查（已核对原文）

- 导航：`首页`、`返回`、`预约设置`、`设置`
- 首启弹窗：`登录比亚迪账号` / `只需账号与密码，IMEI / imeiMD5 / 车架号将自动生成或获取` / `账号（手机号）` / `密码` / `登录` / `登录中…` / `稍后` / Toast `请填写账号和密码`
- 首页：`空调设置` / `已开启 {N}°C` / `已关闭` / `循环模式` / `预约设置` / `开空调` `关空调` `上锁` `解锁` `熄火` `闪灯鸣笛` / `全开` `已关闭` `开{n}扇` / `{v} kPa` / `外循环` `内循环`
- 预约页：`空调预约` / `还没有预约，点下方按钮新建` / `共 {n} 条 · 已启用 {m} 条` / `暂无预约` / `＋ 新建预约` / `远程开空调默认参数` / `运行状态` / `下次 {…}` / `已关闭` / `新建预约` `编辑预约` / `删除` / `动作` / `启动时间（可多个）` / `点击修改` / `＋ 添加时间点` / `重复` / `仅一次` `每天` `工作日` `周末` `自定义` / `开启时长` / `保存` `取消` / Toast `已保存` `已删除`
- 充电守护：见 §6.2 全部文案
- 动态续航：`使用动态续航` / `按当前电量 × 估算容量 ÷ 最近50km平均电耗实时估算，不可用时显示原车续航。`
- 行程：`最近行程` / `请登录行程云端` `正在加载` `暂无行程` `加载失败，请刷新或重新登录` / `登录行程云端` `刷新行程` `退出行程云端`
- 磁贴/组件：`车门` `空调` `寻车` / `比亚迪轻控` / `车辆控制（大）` `车辆控制（小）`
