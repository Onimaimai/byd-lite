package com.byd.lite.ui.ac

import android.app.Activity
import android.app.TimePickerDialog
import android.content.Context
import android.text.format.DateFormat
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.byd.lite.ui.theme.LocalAppColors
import com.byd.lite.ui.InstallBackHandler
import com.byd.lite.ui.components.InfoRow
import com.byd.lite.ui.components.CardTitle
import com.byd.lite.ui.components.SectionCard
import com.byd.lite.ui.kit.KitButton
import com.byd.lite.ui.kit.KitTextField
import com.byd.lite.ui.kit.KitSwitch
import com.byd.lite.ui.kit.KitText
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/*
 * 空调预约页（清晰分层版）
 *
 *   概览页  = 标题 + 统计行
 *             → 预约卡片列表（时间点 / 动作徽标 / 重复 / 空调参数 / 下次触发 + 右侧开关）
 *             → 「＋ 新建预约」
 *             → 「远程开空调默认参数」入口
 *             → 默认收起的「运行状态」
 *   编辑页  = 标题（+ 编辑态右侧「删除」，无自绘返回按钮，AppRoot 已有）
 *             → 动作 / 时间点（可增删）/ 重复 / 空调参数 → 保存 · 取消
 *   默认页  = 远程开空调默认参数（时长 / 循环；温度不在 UI 中设置）
 *
 * 只改前端呈现；持久化格式与引擎逻辑不变。
 */

private val DURATIONS = listOf(10, 15, 20, 25, 30)
private val DAY_NAMES = arrayOf("一", "二", "三", "四", "五", "六", "日")
private val REPEATS = listOf("ONCE", "DAILY", "WEEKDAYS", "WEEKENDS", "CUSTOM")
private val REPEAT_LABELS = listOf("仅一次", "每天", "工作日", "周末", "自定义")
private val ACTIONS = listOf(
    AcScheduleEngine.ACTION_AC_ON,
    AcScheduleEngine.ACTION_AC_OFF,
    AcScheduleEngine.ACTION_UNLOCK,
    AcScheduleEngine.ACTION_LOCK,
    AcScheduleEngine.ACTION_FIND_CAR,
    AcScheduleEngine.ACTION_SHUTDOWN
)

private fun hhmm(h: Int, m: Int): String = String.format(Locale.getDefault(), "%02d:%02d", h, m)

private fun minuteLabel(minOfDay: Int): String = hhmm(minOfDay / 60, minOfDay % 60)

private fun cycleLabel(mode: Int): String = if (mode == 1) "外循环" else "内循环"

/** 该预约的全部时间点（分钟），至少一个。 */
private fun pointsOf(item: AcItem): List<Int> {
    val p = try {
        AcScheduleEngine.timePointsOf(item)
    } catch (_: Throwable) {
        emptyList()
    }
    return if (p.isEmpty()) listOf(item.hour * 60 + item.minute) else p
}

/** 写入时间点：升序去重，并同步 hour/minute 兼容旧字段。 */
private fun withTimes(d: AcItem, times: List<Int>): AcItem {
    val t = times.map { it.coerceIn(0, 1439) }.distinct().sorted()
    if (t.isEmpty()) return d
    return d.copy(times = t, hour = t[0] / 60, minute = t[0] % 60)
}

private fun dayPrefix(at: Long, now: Long): String {
    val c = Calendar.getInstance()
    c.timeInMillis = at
    val t = Calendar.getInstance()
    t.timeInMillis = now
    val sameDay = c.get(Calendar.YEAR) == t.get(Calendar.YEAR) &&
        c.get(Calendar.DAY_OF_YEAR) == t.get(Calendar.DAY_OF_YEAR)
    t.add(Calendar.DAY_OF_YEAR, 1)
    val tomorrow = c.get(Calendar.YEAR) == t.get(Calendar.YEAR) &&
        c.get(Calendar.DAY_OF_YEAR) == t.get(Calendar.DAY_OF_YEAR)
    return when {
        sameDay -> "今天"
        tomorrow -> "明天"
        else -> SimpleDateFormat("MM-dd", Locale.getDefault()).format(Date(at))
    }
}

/** 下一次触发时间的友好文案：今天 / 明天 / MM-dd + HH:mm。 */
private fun nextTriggerLabel(item: AcItem, now: Long): String {
    return try {
        val list = AcScheduleEngine.upcoming(item, now)
        val at = if (list.isNotEmpty()) list[0] else AcScheduleEngine.nextTrigger(item, now)
        if (at <= 0L) return "—"
        val c = Calendar.getInstance()
        c.timeInMillis = at
        dayPrefix(at, now) + " " + hhmm(c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE))
    } catch (_: Throwable) {
        "—"
    }
}

@Composable
private fun Label(
    text: String,
    color: Color = LocalAppColors.current.onBackground,
    size: Int = 14,
    bold: Boolean = false,
    modifier: Modifier = Modifier
) {
    BasicText(
        text,
        modifier = modifier,
        style = TextStyle(
            color = color,
            fontSize = size.sp,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal
        )
    )
}

@Composable
private fun Chip(
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val bg = if (selected) LocalAppColors.current.primary else LocalAppColors.current.surface
    val fg = if (selected) Color.White else LocalAppColors.current.onBackground
    Box(
        modifier
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .clickable { onClick() }
            .padding(horizontal = 6.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Label(label, fg, 14, selected)
    }
}

/** 等宽选项网格：每行 perRow 个。 */
@Composable
private fun ChoiceGrid(
    options: List<String>,
    selectedIndex: Int,
    perRow: Int,
    onPick: (Int) -> Unit
) {
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        var base = 0
        options.chunked(perRow).forEach { rowItems ->
            val rowStart = base
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                rowItems.forEachIndexed { i, label ->
                    val idx = rowStart + i
                    Box(Modifier.weight(1f)) {
                        Chip(label, idx == selectedIndex, Modifier.fillMaxWidth()) { onPick(idx) }
                    }
                }
            }
            base += rowItems.size
        }
    }
}

@Composable
private fun FieldTitle(text: String) {
    Label(text, LocalAppColors.current.onBackgroundVariant, 13)
    Spacer(Modifier.height(8.dp))
}

/** 子页顶部一行：标题 + 右侧可选文字按钮（无返回按钮）。 */
@Composable
private fun TitleRow(
    title: String,
    subtitle: String? = null,
    trailingText: String? = null,
    onTrailing: (() -> Unit)? = null
) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Label(title, LocalAppColors.current.onBackground, 20, true)
            if (subtitle != null) {
                Spacer(Modifier.height(3.dp))
                Label(subtitle, LocalAppColors.current.onBackgroundVariant, 12)
            }
        }
        if (trailingText != null && onTrailing != null) {
            Box(
                Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onTrailing() }
                    .padding(horizontal = 10.dp, vertical = 8.dp)
            ) {
                Label(trailingText, LocalAppColors.current.onBackgroundVariant, 14)
            }
        }
    }
}

/** 动作徽标：三种动作用不同底色区分。 */
@Composable
private fun ActionBadge(action: String) {
    val bg = when (action) {
        AcScheduleEngine.ACTION_LOCK -> LocalAppColors.current.secondary
        AcScheduleEngine.ACTION_UNLOCK -> LocalAppColors.current.surface
        AcScheduleEngine.ACTION_AC_OFF, AcScheduleEngine.ACTION_SHUTDOWN -> LocalAppColors.current.onBackgroundVariant
        else -> LocalAppColors.current.primary
    }
    val fg = if (action == AcScheduleEngine.ACTION_UNLOCK || action == AcScheduleEngine.ACTION_AC_OFF || action == AcScheduleEngine.ACTION_SHUTDOWN) {
        LocalAppColors.current.onBackground
    } else {
        Color.White
    }
    Box(
        Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(bg)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Label(AcScheduleEngine.actionLabel(action), fg, 12, true)
    }
}

@Composable
fun SchedulePage() {
    val ctx = LocalContext.current
    var items by remember { mutableStateOf(AcScheduleEngine.loadAll(ctx)) }
    var defaults by remember { mutableStateOf(AcScheduleEngine.remoteDefaults(ctx)) }
    var editingId by remember { mutableIntStateOf(-1) } // -1 无编辑；0 新增
    var draft by remember { mutableStateOf<AcItem?>(null) }
    var showDefaults by remember { mutableStateOf(false) }
    var diagExpanded by remember { mutableStateOf(false) }
    var diagRefresh by remember { mutableIntStateOf(0) }

    fun persist(list: List<AcItem>) {
        items = list
        AcScheduleEngine.saveAll(ctx, list)
        AcScheduleEngine.apply(ctx)
    }

    fun updateDefaults(d: RemoteAcDefaults) {
        defaults = d
        AcScheduleEngine.saveRemoteDefaults(ctx, d)
    }

    fun openTimePicker(initHour: Int, initMinute: Int, onSet: (Int, Int) -> Unit) {
        val act = ctx as? Activity ?: return
        TimePickerDialog(
            act,
            { _, h, m -> onSet(h, m) },
            initHour,
            initMinute,
            DateFormat.is24HourFormat(act)
        ).show()
    }

    // 内层返回：编辑页 / 默认参数页 → 返回预约列表；列表层再返回则交给 AppRoot 回首页
    InstallBackHandler {
        when {
            draft != null -> {
                draft = null
                editingId = -1
                true
            }
            showDefaults -> {
                showDefaults = false
                true
            }
            else -> false
        }
    }
    // 系统返回键/手势同样按层级回退
    BackHandler(enabled = draft != null || showDefaults) {
        if (draft != null) {
            draft = null
            editingId = -1
        } else if (showDefaults) {
            showDefaults = false
        }
    }

    val editing = draft
    if (editing != null) {
        EditView(
            d = editing,
            isNew = editingId == 0,
            onChange = { draft = it },
            onPickTime = { h, m, onSet -> openTimePicker(h, m, onSet) },
            onCancel = {
                draft = null
                editingId = -1
            },
            onSave = {
                val cur = draft ?: editing
                val fixed = withTimes(cur, pointsOf(cur))
                val newItem = if (fixed.id == 0) {
                    fixed.copy(id = AcScheduleEngine.newId(items))
                } else {
                    fixed
                }
                val newList = if (items.none { it.id == newItem.id }) {
                    items + newItem
                } else {
                    items.map { if (it.id == newItem.id) newItem else it }
                }
                persist(newList)
                draft = null
                editingId = -1
                diagRefresh++
                Toast.makeText(ctx, "已保存", Toast.LENGTH_SHORT).show()
            },
            onDelete = {
                persist(items.filter { it.id != editing.id })
                draft = null
                editingId = -1
                diagRefresh++
                Toast.makeText(ctx, "已删除", Toast.LENGTH_SHORT).show()
            }
        )
        return
    }

    if (showDefaults) {
        DefaultsView(
            defaults = defaults,
            onChange = { updateDefaults(it) }
        )
        return
    }

    // ---------------- 概览页 ----------------
    val enabledCount = items.count { it.enabled }
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 14.dp, end = 14.dp, top = 14.dp, bottom = 130.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(Modifier.fillMaxWidth()) {
            Label("指令预约", LocalAppColors.current.onBackground, 22, true)
            Spacer(Modifier.height(4.dp))
            Label(
                if (items.isEmpty()) "还没有预约，点下方按钮新建"
                else "共 " + items.size + " 条 · 已启用 " + enabledCount + " 条",
                LocalAppColors.current.onBackgroundVariant,
                13
            )
        }

        KitButton(
            onClick = {
                editingId = 0
                draft = AcItem(
                    id = 0,
                    enabled = true,
                    repeat = "DAILY",
                    weekdays = listOf(1, 2, 3, 4, 5, 6, 7),
                    hour = 8,
                    minute = 0,
                    action = AcScheduleEngine.ACTION_AC_ON,
                    durationMin = defaults.durationMin,
                    tempC = defaults.tempC,
                    cycleMode = defaults.cycleMode,
                    times = listOf(8 * 60)
                )
            },
            modifier = Modifier.fillMaxWidth(),
            insideMargin = PaddingValues(horizontal = 4.dp, vertical = 12.dp)
        ) { KitText("＋ 新建预约", fontSize = 15.sp, maxLines = 1, softWrap = false) }

        // -------- 远程开空调默认参数（入口） --------
        SectionCard(Modifier.clickable { showDefaults = true }) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Label("远程开空调默认参数", LocalAppColors.current.onBackground, 15, true)
                    Spacer(Modifier.height(3.dp))
                    Label(
                        defaults.durationMin.toString() + " 分钟 · " + cycleLabel(defaults.cycleMode),
                        LocalAppColors.current.onBackgroundVariant,
                        13
                    )
                }
                Label("›", LocalAppColors.current.onBackgroundVariant, 18)
            }
        }


        if (items.isEmpty()) {
            SectionCard {
                Label("暂无预约", LocalAppColors.current.onBackground, 15, true)
                Spacer(Modifier.height(4.dp))
                Label(
                    "可以设置每天固定时间自动开空调、解锁或上锁。",
                    LocalAppColors.current.onBackgroundVariant,
                    13
                )
            }
        }

        val now = System.currentTimeMillis()
        items.forEach { item ->
            val current = item
            val points = pointsOf(current)
            SectionCard(
                Modifier.clickable {
                    editingId = current.id
                    draft = current.copy()
                }
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Label(
                                points.joinToString(" · ") { minuteLabel(it) },
                                LocalAppColors.current.onBackground,
                                if (points.size > 1) 22 else 28,
                                true,
                                Modifier.weight(1f, fill = false)
                            )
                            Spacer(Modifier.padding(horizontal = 3.dp))
                            ActionBadge(current.action)
                        }
                        Spacer(Modifier.height(4.dp))
                        Label(
                            AcScheduleEngine.repeatLabel(current),
                            LocalAppColors.current.onBackgroundVariant,
                            13
                        )
                        if (current.action == AcScheduleEngine.ACTION_AC_ON) {
                            Spacer(Modifier.height(2.dp))
                            Label(
                                current.durationMin.toString() + " 分钟 · " + cycleLabel(current.cycleMode),
                                LocalAppColors.current.onBackgroundVariant,
                                13
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        if (current.enabled) {
                            Label(
                                "下次 " + nextTriggerLabel(current, now),
                                LocalAppColors.current.primary,
                                12
                            )
                        } else {
                            Label("已关闭", LocalAppColors.current.onBackgroundVariant, 12)
                        }
                    }
                    KitSwitch(
                        checked = current.enabled,
                        onCheckedChange = { on ->
                            persist(items.map { if (it.id == current.id) it.copy(enabled = on) else it })
                        }
                    )
                }
            }
        }

        // -------- 运行状态（默认收起） --------
        SectionCard {
            Row(
                Modifier
                    .fillMaxWidth()
                    .clickable { diagExpanded = !diagExpanded }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Label(
                    "运行状态",
                    LocalAppColors.current.onBackground,
                    15,
                    true,
                    Modifier.weight(1f)
                )
                Label(
                    if (diagExpanded) "收起 ▲" else "展开 ▼",
                    LocalAppColors.current.onBackgroundVariant,
                    13
                )
            }
            if (diagExpanded) {
                Spacer(Modifier.height(6.dp))
                val diag = remember(diagRefresh) {
                    ctx.getSharedPreferences(AcScheduleEngine.PREF_DIAG, Context.MODE_PRIVATE)
                }
                InfoRow("上次触发", diag.getString("last_trigger_at", "—") ?: "—")
                InfoRow("预约动作", diag.getString("last_action", "—") ?: "—")
                InfoRow("上次结果", diag.getString("last_result", "—") ?: "—")
                val finish = diag.getString("last_finish_at", null)
                if (!finish.isNullOrEmpty()) InfoRow("完成时间", finish)
                val err = diag.getString("last_error", null)
                if (!err.isNullOrEmpty()) InfoRow("上次异常", err)
                Spacer(Modifier.height(4.dp))
                Label("原始参数", LocalAppColors.current.onBackgroundVariant, 12)
                Label(
                    diag.getString("last_params", "—") ?: "—",
                    LocalAppColors.current.onBackgroundVariant,
                    11
                )
            }
        }
    }
}

// ---------------- 新建 / 编辑子页 ----------------

@Composable
private fun EditView(
    d: AcItem,
    isNew: Boolean,
    onChange: (AcItem) -> Unit,
    onPickTime: (Int, Int, (Int, Int) -> Unit) -> Unit,
    onCancel: () -> Unit,
    onSave: () -> Unit,
    onDelete: () -> Unit
) {
    val points = pointsOf(d)
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 14.dp, end = 14.dp, top = 14.dp, bottom = 130.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 顶栏：只有标题 + 编辑态「删除」（返回由 AppRoot 左上角负责）
        TitleRow(
            title = if (isNew) "新建预约" else "编辑预约",
            subtitle = if (isNew) "设置后点底部保存" else AcScheduleEngine.repeatLabel(d),
            trailingText = if (isNew) null else "删除",
            onTrailing = if (isNew) null else onDelete
        )

        // ① 动作
        SectionCard {
            FieldTitle("动作")
            ChoiceGrid(
                ACTIONS.map { AcScheduleEngine.actionLabel(it) },
                ACTIONS.indexOf(d.action).coerceAtLeast(0),
                3
            ) { idx -> onChange(d.copy(action = ACTIONS[idx])) }
        }

        // ② 时间点
        SectionCard {
            FieldTitle("启动时间（可多个）")
            points.forEachIndexed { index, minOfDay ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                onPickTime(minOfDay / 60, minOfDay % 60) { h, m ->
                                    val updated = points.toMutableList()
                                    updated[index] = h * 60 + m
                                    onChange(withTimes(d, updated))
                                }
                            }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Label(
                            minuteLabel(minOfDay),
                            LocalAppColors.current.onBackground,
                            26,
                            true,
                            Modifier.weight(1f)
                        )
                        Label("点击修改", LocalAppColors.current.primary, 13)
                    }
                    if (points.size > 1) {
                        Box(
                            Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .clickable {
                                    onChange(withTimes(d, points.filterIndexed { i, _ -> i != index }))
                                }
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Label("✕", LocalAppColors.current.onBackgroundVariant, 15)
                        }
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
            Chip("＋ 添加时间点", false, Modifier.fillMaxWidth()) {
                val last = points.lastOrNull() ?: (8 * 60)
                onPickTime(((last + 60) % 1440) / 60, ((last + 60) % 1440) % 60) { h, m ->
                    val candidate = h * 60 + m
                    if (!points.contains(candidate)) {
                        onChange(withTimes(d, points + candidate))
                    }
                }
            }
        }

        // ③ 重复
        SectionCard {
            FieldTitle("重复")
            ChoiceGrid(
                REPEAT_LABELS,
                REPEATS.indexOf(d.repeat).coerceAtLeast(0),
                3
            ) { idx ->
                val r = REPEATS[idx]
                val wd = when (r) {
                    "WEEKDAYS" -> listOf(1, 2, 3, 4, 5)
                    "WEEKENDS" -> listOf(6, 7)
                    "CUSTOM" -> d.weekdays.ifEmpty { listOf(1, 2, 3, 4, 5, 6, 7) }
                    else -> listOf(1, 2, 3, 4, 5, 6, 7)
                }
                onChange(d.copy(repeat = r, weekdays = wd))
            }
            if (d.repeat == "CUSTOM") {
                Spacer(Modifier.height(10.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    for (day in 1..7) {
                        val on = d.weekdays.contains(day)
                        Box(Modifier.weight(1f)) {
                            Chip(DAY_NAMES[day - 1], on, Modifier.fillMaxWidth()) {
                                val next = if (on) d.weekdays - day else d.weekdays + day
                                // 至少保留一天
                                onChange(d.copy(weekdays = if (next.isEmpty()) d.weekdays else next.sorted()))
                            }
                        }
                    }
                }
            }
        }

        // ④ 空调参数（仅开空调）
        if (d.action == AcScheduleEngine.ACTION_AC_ON) {
            SectionCard {
                FieldTitle("开启时长")
                ChoiceGrid(
                    DURATIONS.map { "$it 分" },
                    DURATIONS.indexOf(d.durationMin).let { if (it < 0) 0 else it },
                    5
                ) { idx -> onChange(d.copy(durationMin = DURATIONS[idx])) }
                Spacer(Modifier.height(14.dp))
                FieldTitle("循环模式")
                ChoiceGrid(
                    listOf("外循环", "内循环"),
                    if (d.cycleMode == 1) 0 else 1,
                    2
                ) { idx -> onChange(d.copy(cycleMode = if (idx == 0) 1 else 2)) }
            }
        }

        KitButton(
            onClick = onSave,
            modifier = Modifier.fillMaxWidth(),
            insideMargin = PaddingValues(horizontal = 4.dp, vertical = 14.dp)
        ) { KitText("保存", fontSize = 16.sp, maxLines = 1, softWrap = false) }

        Box(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .clickable { onCancel() }
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Label("取消", LocalAppColors.current.onBackgroundVariant, 15)
        }
    }
}

// ---------------- 远程开空调默认参数子页 ----------------

@Composable
private fun DefaultsView(
    defaults: RemoteAcDefaults,
    onChange: (RemoteAcDefaults) -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 14.dp, end = 14.dp, top = 14.dp, bottom = 130.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TitleRow(title = "远程开空调默认参数")

        SectionCard {
            Label(
                "在 App 内直接点「远程开空调」时使用的参数；修改后立即生效。",
                LocalAppColors.current.onBackgroundVariant,
                13
            )
            Spacer(Modifier.height(12.dp))
            FieldTitle("开启时长")
            ChoiceGrid(
                DURATIONS.map { "$it 分" },
                DURATIONS.indexOf(defaults.durationMin).let { if (it < 0) 0 else it },
                5
            ) { idx -> onChange(defaults.copy(durationMin = DURATIONS[idx])) }
            Spacer(Modifier.height(14.dp))
            FieldTitle("循环模式")
            ChoiceGrid(
                listOf("外循环", "内循环"),
                if (defaults.cycleMode == 1) 0 else 1,
                2
            ) { idx -> onChange(defaults.copy(cycleMode = if (idx == 0) 1 else 2)) }
        }

        SectionCard {
            CardTitle("自定义参数（可多选）")
            Label(
                "选择要附加到开空调指令的参数，可同时设置多个；选「默认」表示不发送该参数。",
                LocalAppColors.current.onBackgroundVariant,
                13
            )
            Spacer(Modifier.height(8.dp))

            fun pick(key: String, value: String) {
                val m = defaults.custom.toMutableMap()
                if (value.isBlank()) m.remove(key) else m[key] = value
                onChange(defaults.copy(custom = m))
            }

            listOf(
                Triple("空调总开关 status", "status", listOf("开" to "1", "关" to "2")),
                Triple("A/C 压缩机 acSwitch", "acSwitch", listOf("只吹风" to "1", "开压缩机" to "2")),
                Triple("出风方向 windMode", "windMode", listOf(
                    "吹脸" to "1", "脸+脚" to "2", "吹脚" to "3",
                    "脚+前窗" to "4", "前窗除雾" to "5", "全开" to "6"
                )),
                Triple("内外循环 cycleMode 覆盖", "cycleMode", listOf("外循环" to "1", "内循环" to "2")),
                Triple("前除霜 airDefrost", "airDefrost", listOf("开" to "2", "关" to "1")),
                Triple("后除霜 edefrost", "edefrost", listOf("开" to "1", "关" to "0")),
                Triple("快速升温 fastTempUp", "fastTempUp", listOf("开" to "1", "关" to "0")),
                Triple("快速降温 fastTempDown", "fastTempDown", listOf("开" to "1", "关" to "0")),
                Triple("空气净化 airSelfCleanMode", "airSelfCleanMode", listOf("开" to "1", "关" to "0")),
                Triple("通风 airVentilate", "airVentilate", listOf("开" to "1", "关" to "0")),
            ).forEach { (title, key, options) ->
                FieldTitle(title)
                val labels = listOf("默认") + options.map { it.first }
                val currentVal = defaults.custom[key] ?: ""
                val sel = if (currentVal.isBlank()) 0
                    else options.indexOfFirst { it.second == currentVal }.let { if (it < 0) 0 else it + 1 }
                ChoiceGrid(labels, sel, 3) { idx ->
                    pick(key, if (idx == 0) "" else options[idx - 1].second)
                }
                Spacer(Modifier.height(4.dp))
            }

            FieldTitle("风速 windPosition（0=关）")
            val windLabels = listOf("默认") + (0..7).map { if (it == 0) "关" else "$it 档" }
            val windVal = defaults.custom["windPosition"] ?: ""
            val windSel = if (windVal.isBlank()) 0 else (windVal.toIntOrNull() ?: -1).let { if (it in 0..7) it + 1 else 0 }
            ChoiceGrid(windLabels, windSel, 4) { idx ->
                pick("windPosition", if (idx == 0) "" else (idx - 1).toString())
            }
        }
    }
}


