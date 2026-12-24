package com.byd.lite.ui.ac;

import android.app.Activity;
import android.app.TimePickerDialog;
import android.content.Context;
import android.text.format.DateFormat;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.window.core.layout.WindowSizeClass;
import com.byd.lite.ui.AppBackKt;
import com.byd.lite.ui.components.ComponentsKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import top.yukonga.miuix.kmp.basic.ButtonKt;
import top.yukonga.miuix.kmp.theme.MiuixTheme;

/* JADX INFO: compiled from: SchedulePage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002\u001a\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002H\u0002\u001a\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0002H\u0002\u001a\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0002\u001a\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u001a\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u001a?\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0004\b&\u0010'\u001a5\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0,H\u0003¢\u0006\u0002\u0010-\u001a?\u0010.\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u00012\u0006\u00100\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u00022\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d03H\u0003¢\u0006\u0002\u00104\u001a\u0015\u00105\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0005H\u0003¢\u0006\u0002\u00106\u001a?\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u00020\u00052\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010,H\u0003¢\u0006\u0002\u0010<\u001a\u0015\u0010=\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020\u0005H\u0003¢\u0006\u0002\u00106\u001a\r\u0010?\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010@\u001a\u008d\u0001\u0010A\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010B\u001a\u00020#2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001d0320\u0010D\u001a,\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d0F\u0012\u0004\u0012\u00020\u001d0E2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001d0,2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001d0,2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001d0,H\u0003¢\u0006\u0002\u0010J\u001a)\u0010K\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020M2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\u001d03H\u0003¢\u0006\u0002\u0010N\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001X\u0082\u0004¢\u0006\u0002\n\u0000²\u0006\u0010\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00130\u0001X\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020MX\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\f\u0010Q\u001a\u0004\u0018\u00010\u0013X\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020#X\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020#X\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\u0002X\u008a\u008e\u0002"}, d2 = {"DURATIONS", "", "", "DAY_NAMES", "", "", "[Ljava/lang/String;", "REPEATS", "REPEAT_LABELS", "ACTIONS", "hhmm", "h", "m", "minuteLabel", "minOfDay", "cycleLabel", "mode", "pointsOf", "item", "Lcom/byd/lite/ui/ac/AcItem;", "withTimes", "d", "times", "dayPrefix", "at", "", "now", "nextTriggerLabel", TextFieldImplKt.LabelId, "", "text", "color", "Landroidx/compose/ui/graphics/Color;", "size", "bold", "", "modifier", "Landroidx/compose/ui/Modifier;", "Label-8V94_ZQ", "(Ljava/lang/String;JIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Chip", "label", "selected", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ChoiceGrid", "options", "selectedIndex", "perRow", "onPick", "Lkotlin/Function1;", "(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "FieldTitle", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "TitleRow", "title", "subtitle", "trailingText", "onTrailing", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ActionBadge", "action", "SchedulePage", "(Landroidx/compose/runtime/Composer;I)V", "EditView", "isNew", "onChange", "onPickTime", "Lkotlin/Function3;", "Lkotlin/Function2;", "onCancel", "onSave", "onDelete", "(Lcom/byd/lite/ui/ac/AcItem;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DefaultsView", "defaults", "Lcom/byd/lite/ui/ac/RemoteAcDefaults;", "(Lcom/byd/lite/ui/ac/RemoteAcDefaults;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "items", "editingId", "draft", "showDefaults", "diagExpanded", "diagRefresh"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SchedulePageKt {
    private static final List<Integer> DURATIONS = CollectionsKt.listOf((Object[]) new Integer[]{10, 15, 20, 25, 30});
    private static final String[] DAY_NAMES = {"一", "二", "三", "四", "五", "六", "日"};
    private static final List<String> REPEATS = CollectionsKt.listOf((Object[]) new String[]{"ONCE", "DAILY", "WEEKDAYS", "WEEKENDS", "CUSTOM"});
    private static final List<String> REPEAT_LABELS = CollectionsKt.listOf((Object[]) new String[]{"仅一次", "每天", "工作日", "周末", "自定义"});
    private static final List<String> ACTIONS = CollectionsKt.listOf((Object[]) new String[]{AcScheduleEngine.ACTION_AC_ON, AcScheduleEngine.ACTION_UNLOCK, AcScheduleEngine.ACTION_LOCK});

    static final Unit ActionBadge$lambda$22(String str, int i, Composer composer, int i2) {
        ActionBadge(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Chip$lambda$5(String str, boolean z, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        Chip(str, z, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ChoiceGrid$lambda$13(List list, int i, int i2, Function1 function1, int i3, Composer composer, int i4) {
        ChoiceGrid(list, i, i2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    static final Unit DefaultsView$lambda$83(RemoteAcDefaults remoteAcDefaults, Function1 function1, int i, Composer composer, int i2) {
        DefaultsView(remoteAcDefaults, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EditView$lambda$81(AcItem acItem, boolean z, Function1 function1, Function3 function3, Function0 function0, Function0 function2, Function0 function4, int i, Composer composer, int i2) {
        EditView(acItem, z, function1, function3, function0, function2, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FieldTitle$lambda$14(String str, int i, Composer composer, int i2) {
        FieldTitle(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Label_8V94_ZQ$lambda$1(String str, long j, int i, boolean z, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        m8612Label8V94_ZQ(str, j, i, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$62(int i, Composer composer, int i2) {
        SchedulePage(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$65(int i, Composer composer, int i2) {
        SchedulePage(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$76(int i, Composer composer, int i2) {
        SchedulePage(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TitleRow$lambda$20(String str, String str2, String str3, Function0 function0, int i, int i2, Composer composer, int i3) {
        TitleRow(str, str2, str3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final String hhmm(int i, int i2) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String minuteLabel(int i) {
        return hhmm(i / 60, i % 60);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cycleLabel(int i) {
        return i == 1 ? "外循环" : "内循环";
    }

    private static final List<Integer> pointsOf(AcItem acItem) {
        List<Integer> listEmptyList;
        try {
            listEmptyList = AcScheduleEngine.timePointsOf(acItem);
        } catch (Throwable unused) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return listEmptyList.isEmpty() ? CollectionsKt.listOf(Integer.valueOf((acItem.getHour() * 60) + acItem.getMinute())) : listEmptyList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AcItem withTimes(AcItem acItem, List<Integer> list) {
        List<Integer> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(RangesKt.coerceIn(((Number) it.next()).intValue(), 0, 1439)));
        }
        List listSorted = CollectionsKt.sorted(CollectionsKt.distinct(arrayList));
        return listSorted.isEmpty() ? acItem : AcItem.copy$default(acItem, 0, false, null, null, ((Number) listSorted.get(0)).intValue() / 60, ((Number) listSorted.get(0)).intValue() % 60, null, 0, 0, 0, listSorted, 975, null);
    }

    private static final String dayPrefix(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j2);
        boolean z = calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
        calendar2.add(6, 1);
        boolean z2 = calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
        if (z) {
            return "今天";
        }
        if (z2) {
            return "明天";
        }
        String str = new SimpleDateFormat("MM-dd", Locale.getDefault()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String nextTriggerLabel(AcItem acItem, long j) {
        try {
            List<Long> listUpcoming = AcScheduleEngine.upcoming(acItem, j);
            long jLongValue = !listUpcoming.isEmpty() ? listUpcoming.get(0).longValue() : AcScheduleEngine.INSTANCE.nextTrigger(acItem, j);
            if (jLongValue <= 0) {
                return "—";
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jLongValue);
            return dayPrefix(jLongValue, j) + " " + hhmm(calendar.get(11), calendar.get(12));
        } catch (Throwable unused) {
            return "—";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5 A[PHI: r2 r3 r5 r10
      0x00c5: PHI (r2v21 int) = (r2v16 int), (r2v22 int) binds: [B:82:0x00e4, B:71:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00c5: PHI (r3v10 long) = (r3v3 long), (r3v2 long) binds: [B:82:0x00e4, B:71:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00c5: PHI (r5v6 int) = (r5v2 int), (r5v8 int) binds: [B:82:0x00e4, B:71:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00c5: PHI (r10v7 boolean) = (r10v3 boolean), (r10v2 boolean) binds: [B:82:0x00e4, B:71:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:90:0x010b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0162  */
    /* JADX WARN: Code duplicated, block: B:97:0x0170  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: Label-8V94_ZQ, reason: not valid java name */
    public static final void m8612Label8V94_ZQ(final String str, long j, int i, boolean z, Modifier modifier, Composer composer, final int i2, final int i3) {
        String str2;
        int i4;
        long jM11031getOnBackground0d7_KjU;
        int i5;
        int i6;
        boolean z2;
        int i7;
        int i8;
        Modifier modifier2;
        int i9;
        int i10;
        long j2;
        Modifier modifier3;
        int i11;
        boolean z3;
        FontWeight.Companion companion;
        FontWeight normal;
        Composer composer2;
        final int i12;
        final Modifier modifier4;
        final boolean z4;
        final long j3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1844762504);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
            str2 = str;
        } else {
            str2 = str;
            if ((i2 & 6) == 0) {
                i4 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i2;
            } else {
                i4 = i2;
            }
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                jM11031getOnBackground0d7_KjU = j;
                int i13 = composerStartRestartGroup.changed(jM11031getOnBackground0d7_KjU) ? 32 : 16;
                i4 |= i13;
            } else {
                jM11031getOnBackground0d7_KjU = j;
            }
            i4 |= i13;
        } else {
            jM11031getOnBackground0d7_KjU = j;
        }
        int i14 = i3 & 4;
        if (i14 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= composerStartRestartGroup.changed(i5) ? 256 : 128;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & 24576) == 0) {
                        modifier2 = modifier;
                        if (composerStartRestartGroup.changed(modifier2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                            }
                            i10 = i5;
                        } else {
                            if ((i3 & 2) != 0) {
                                jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                                i4 &= -113;
                            }
                            if (i14 != 0) {
                                i10 = 14;
                            } else {
                                i10 = i5;
                            }
                            if (i6 != 0) {
                                z2 = false;
                            }
                            if (i8 != 0) {
                                j2 = jM11031getOnBackground0d7_KjU;
                                modifier3 = Modifier.INSTANCE;
                            }
                            i11 = i4;
                            z3 = z2;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                            }
                            long sp = TextUnitKt.getSp(i10);
                            companion = FontWeight.INSTANCE;
                            if (z3) {
                                normal = companion.getBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            long j4 = j2;
                            composer2 = composerStartRestartGroup;
                            BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            i12 = i10;
                            modifier4 = modifier3;
                            z4 = z3;
                            j3 = j4;
                        }
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                        i11 = i4;
                        z3 = z2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                        }
                        long sp2 = TextUnitKt.getSp(i10);
                        companion = FontWeight.INSTANCE;
                        if (z3) {
                            normal = companion.getBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        long j5 = j2;
                        composer2 = composerStartRestartGroup;
                        BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp2, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i12 = i10;
                        modifier4 = modifier3;
                        z4 = z3;
                        j3 = j5;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        composer2 = composerStartRestartGroup;
                        j3 = jM11031getOnBackground0d7_KjU;
                        i12 = i5;
                        z4 = z2;
                        modifier4 = modifier2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.22
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SchedulePageKt.Label_8V94_ZQ$lambda$1(str, j3, i12, z4, modifier4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                modifier2 = modifier;
                if ((i4 & 9363) == 9362) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    } else {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    }
                    i11 = i4;
                    z3 = z2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                    }
                    long sp3 = TextUnitKt.getSp(i10);
                    companion = FontWeight.INSTANCE;
                    if (z3) {
                        normal = companion.getBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    long j6 = j2;
                    composer2 = composerStartRestartGroup;
                    BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp3, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i12 = i10;
                    modifier4 = modifier3;
                    z4 = z3;
                    j3 = j6;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    } else {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    }
                    i11 = i4;
                    z3 = z2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                    }
                    long sp4 = TextUnitKt.getSp(i10);
                    companion = FontWeight.INSTANCE;
                    if (z3) {
                        normal = companion.getBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    long j7 = j2;
                    composer2 = composerStartRestartGroup;
                    BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp4, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i12 = i10;
                    modifier4 = modifier3;
                    z4 = z3;
                    j3 = j7;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.22
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SchedulePageKt.Label_8V94_ZQ$lambda$1(str, j3, i12, z4, modifier4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            z2 = z;
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    modifier2 = modifier;
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i4 & 9363) == 9362) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    } else {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    }
                    i11 = i4;
                    z3 = z2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                    }
                    long sp5 = TextUnitKt.getSp(i10);
                    companion = FontWeight.INSTANCE;
                    if (z3) {
                        normal = companion.getBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    long j8 = j2;
                    composer2 = composerStartRestartGroup;
                    BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp5, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i12 = i10;
                    modifier4 = modifier3;
                    z4 = z3;
                    j3 = j8;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    } else {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    }
                    i11 = i4;
                    z3 = z2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                    }
                    long sp6 = TextUnitKt.getSp(i10);
                    companion = FontWeight.INSTANCE;
                    if (z3) {
                        normal = companion.getBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    long j9 = j2;
                    composer2 = composerStartRestartGroup;
                    BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp6, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i12 = i10;
                    modifier4 = modifier3;
                    z4 = z3;
                    j3 = j9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.22
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SchedulePageKt.Label_8V94_ZQ$lambda$1(str, j3, i12, z4, modifier4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            modifier2 = modifier;
            if ((i4 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                } else {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                }
                i11 = i4;
                z3 = z2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                }
                long sp7 = TextUnitKt.getSp(i10);
                companion = FontWeight.INSTANCE;
                if (z3) {
                    normal = companion.getBold();
                } else {
                    normal = companion.getNormal();
                }
                long j10 = j2;
                composer2 = composerStartRestartGroup;
                BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp7, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i12 = i10;
                modifier4 = modifier3;
                z4 = z3;
                j3 = j10;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                } else {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                }
                i11 = i4;
                z3 = z2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                }
                long sp8 = TextUnitKt.getSp(i10);
                companion = FontWeight.INSTANCE;
                if (z3) {
                    normal = companion.getBold();
                } else {
                    normal = companion.getNormal();
                }
                long j11 = j2;
                composer2 = composerStartRestartGroup;
                BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp8, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i12 = i10;
                modifier4 = modifier3;
                z4 = z3;
                j3 = j11;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SchedulePageKt.Label_8V94_ZQ$lambda$1(str, j3, i12, z4, modifier4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        i5 = i;
        i6 = i3 & 8;
        if (i6 != 0) {
            if ((i2 & 3072) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    modifier2 = modifier;
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i4 & 9363) == 9362) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    } else {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    }
                    i11 = i4;
                    z3 = z2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                    }
                    long sp9 = TextUnitKt.getSp(i10);
                    companion = FontWeight.INSTANCE;
                    if (z3) {
                        normal = companion.getBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    long j12 = j2;
                    composer2 = composerStartRestartGroup;
                    BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp9, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i12 = i10;
                    modifier4 = modifier3;
                    z4 = z3;
                    j3 = j12;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    } else {
                        if ((i3 & 2) != 0) {
                            jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                            i4 &= -113;
                        }
                        if (i14 != 0) {
                            i10 = 14;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (i8 != 0) {
                            j2 = jM11031getOnBackground0d7_KjU;
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                            j2 = jM11031getOnBackground0d7_KjU;
                        }
                    }
                    i11 = i4;
                    z3 = z2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                    }
                    long sp10 = TextUnitKt.getSp(i10);
                    companion = FontWeight.INSTANCE;
                    if (z3) {
                        normal = companion.getBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    long j13 = j2;
                    composer2 = composerStartRestartGroup;
                    BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp10, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i12 = i10;
                    modifier4 = modifier3;
                    z4 = z3;
                    j3 = j13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.22
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SchedulePageKt.Label_8V94_ZQ$lambda$1(str, j3, i12, z4, modifier4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            modifier2 = modifier;
            if ((i4 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                } else {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                }
                i11 = i4;
                z3 = z2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                }
                long sp11 = TextUnitKt.getSp(i10);
                companion = FontWeight.INSTANCE;
                if (z3) {
                    normal = companion.getBold();
                } else {
                    normal = companion.getNormal();
                }
                long j14 = j2;
                composer2 = composerStartRestartGroup;
                BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp11, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i12 = i10;
                modifier4 = modifier3;
                z4 = z3;
                j3 = j14;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                } else {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                }
                i11 = i4;
                z3 = z2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                }
                long sp12 = TextUnitKt.getSp(i10);
                companion = FontWeight.INSTANCE;
                if (z3) {
                    normal = companion.getBold();
                } else {
                    normal = companion.getNormal();
                }
                long j15 = j2;
                composer2 = composerStartRestartGroup;
                BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp12, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i12 = i10;
                modifier4 = modifier3;
                z4 = z3;
                j3 = j15;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SchedulePageKt.Label_8V94_ZQ$lambda$1(str, j3, i12, z4, modifier4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        z2 = z;
        i8 = i3 & 16;
        if (i8 != 0) {
            if ((i2 & 24576) == 0) {
                modifier2 = modifier;
                if (composerStartRestartGroup.changed(modifier2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            if ((i4 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                } else {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                }
                i11 = i4;
                z3 = z2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                }
                long sp13 = TextUnitKt.getSp(i10);
                companion = FontWeight.INSTANCE;
                if (z3) {
                    normal = companion.getBold();
                } else {
                    normal = companion.getNormal();
                }
                long j16 = j2;
                composer2 = composerStartRestartGroup;
                BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp13, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i12 = i10;
                modifier4 = modifier3;
                z4 = z3;
                j3 = j16;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                } else {
                    if ((i3 & 2) != 0) {
                        jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                        i4 &= -113;
                    }
                    if (i14 != 0) {
                        i10 = 14;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (i8 != 0) {
                        j2 = jM11031getOnBackground0d7_KjU;
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                        j2 = jM11031getOnBackground0d7_KjU;
                    }
                }
                i11 = i4;
                z3 = z2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
                }
                long sp14 = TextUnitKt.getSp(i10);
                companion = FontWeight.INSTANCE;
                if (z3) {
                    normal = companion.getBold();
                } else {
                    normal = companion.getNormal();
                }
                long j17 = j2;
                composer2 = composerStartRestartGroup;
                BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp14, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i12 = i10;
                modifier4 = modifier3;
                z4 = z3;
                j3 = j17;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SchedulePageKt.Label_8V94_ZQ$lambda$1(str, j3, i12, z4, modifier4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        modifier2 = modifier;
        if ((i4 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if ((i3 & 2) != 0) {
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                    i4 &= -113;
                }
                if (i14 != 0) {
                    i10 = 14;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    z2 = false;
                }
                if (i8 != 0) {
                    j2 = jM11031getOnBackground0d7_KjU;
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                    j2 = jM11031getOnBackground0d7_KjU;
                }
            } else {
                if ((i3 & 2) != 0) {
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                    i4 &= -113;
                }
                if (i14 != 0) {
                    i10 = 14;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    z2 = false;
                }
                if (i8 != 0) {
                    j2 = jM11031getOnBackground0d7_KjU;
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                    j2 = jM11031getOnBackground0d7_KjU;
                }
            }
            i11 = i4;
            z3 = z2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
            }
            long sp15 = TextUnitKt.getSp(i10);
            companion = FontWeight.INSTANCE;
            if (z3) {
                normal = companion.getBold();
            } else {
                normal = companion.getNormal();
            }
            long j18 = j2;
            composer2 = composerStartRestartGroup;
            BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp15, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i12 = i10;
            modifier4 = modifier3;
            z4 = z3;
            j3 = j18;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if ((i3 & 2) != 0) {
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                    i4 &= -113;
                }
                if (i14 != 0) {
                    i10 = 14;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    z2 = false;
                }
                if (i8 != 0) {
                    j2 = jM11031getOnBackground0d7_KjU;
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                    j2 = jM11031getOnBackground0d7_KjU;
                }
            } else {
                if ((i3 & 2) != 0) {
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                    i4 &= -113;
                }
                if (i14 != 0) {
                    i10 = 14;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    z2 = false;
                }
                if (i8 != 0) {
                    j2 = jM11031getOnBackground0d7_KjU;
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                    j2 = jM11031getOnBackground0d7_KjU;
                }
            }
            i11 = i4;
            z3 = z2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1844762504, i11, -1, "com.byd.lite.ui.ac.Label (SchedulePage.kt:137)");
            }
            long sp16 = TextUnitKt.getSp(i10);
            companion = FontWeight.INSTANCE;
            if (z3) {
                normal = companion.getBold();
            } else {
                normal = companion.getNormal();
            }
            long j19 = j2;
            composer2 = composerStartRestartGroup;
            BasicTextKt.m1500BasicTextVhcvRP8(str2, modifier3, new TextStyle(j2, sp16, normal, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (ColorProducer) null, composer2, (i11 & 14) | ((i11 >> 9) & 112), 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i12 = i10;
            modifier4 = modifier3;
            z4 = z3;
            j3 = j19;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SchedulePageKt.Label_8V94_ZQ$lambda$1(str, j3, i12, z4, modifier4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:66:0x0107  */
    /* JADX WARN: Code duplicated, block: B:67:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x0110  */
    /* JADX WARN: Code duplicated, block: B:72:0x0118  */
    /* JADX WARN: Code duplicated, block: B:75:0x017f  */
    /* JADX WARN: Code duplicated, block: B:78:0x018b  */
    /* JADX WARN: Code duplicated, block: B:79:0x018f  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:87:0x0211  */
    /* JADX WARN: Code duplicated, block: B:91:0x021b  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public static final void Chip(final String str, final boolean z, Modifier modifier, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        long jM11062getSurface0d7_KjU;
        long jM11031getOnBackground0d7_KjU;
        boolean z2;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM4465constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1812037902);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1812037902, i3, -1, "com.byd.lite.ui.ac.Chip (SchedulePage.kt:155)");
                }
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(672837815);
                    jM11062getSurface0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11052getPrimary0d7_KjU();
                } else {
                    composerStartRestartGroup.startReplaceGroup(672838967);
                    jM11062getSurface0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11062getSurface0d7_KjU();
                }
                composerStartRestartGroup.endReplaceGroup();
                long j = jM11062getSurface0d7_KjU;
                composerStartRestartGroup.startReplaceGroup(672839698);
                if (z) {
                    jM11031getOnBackground0d7_KjU = Color.INSTANCE.m5382getWhite0d7_KjU();
                } else {
                    jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM286backgroundbw27NRU$default = BackgroundKt.m286backgroundbw27NRU$default(ClipKt.clip(modifier3, RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(10.0f))), j, null, 2, null);
                composerStartRestartGroup.startReplaceGroup(672845693);
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SchedulePageKt.Chip$lambda$3$lambda$2(function0);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM1049paddingVpY3zN4 = PaddingKt.m1049paddingVpY3zN4(ClickableKt.m319clickableXHw0xAI$default(modifierM286backgroundbw27NRU$default, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m8157constructorimpl(6.0f), Dp.m8157constructorimpl(10.0f));
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1049paddingVpY3zN4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                m8612Label8V94_ZQ(str, jM11031getOnBackground0d7_KjU, 14, z, null, composerStartRestartGroup, (i3 & 14) | 384 | ((i3 << 6) & 7168), 16);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SchedulePageKt.Chip$lambda$5(str, z, modifier4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) == 1170) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1812037902, i3, -1, "com.byd.lite.ui.ac.Chip (SchedulePage.kt:155)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(672837815);
                jM11062getSurface0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11052getPrimary0d7_KjU();
            } else {
                composerStartRestartGroup.startReplaceGroup(672838967);
                jM11062getSurface0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11062getSurface0d7_KjU();
            }
            composerStartRestartGroup.endReplaceGroup();
            long j2 = jM11062getSurface0d7_KjU;
            composerStartRestartGroup.startReplaceGroup(672839698);
            if (z) {
                jM11031getOnBackground0d7_KjU = Color.INSTANCE.m5382getWhite0d7_KjU();
            } else {
                jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM286backgroundbw27NRU$default2 = BackgroundKt.m286backgroundbw27NRU$default(ClipKt.clip(modifier3, RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(10.0f))), j2, null, 2, null);
            composerStartRestartGroup.startReplaceGroup(672845693);
            if ((i3 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SchedulePageKt.Chip$lambda$3$lambda$2(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SchedulePageKt.Chip$lambda$3$lambda$2(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM1049paddingVpY3zN5 = PaddingKt.m1049paddingVpY3zN4(ClickableKt.m319clickableXHw0xAI$default(modifierM286backgroundbw27NRU$default2, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m8157constructorimpl(6.0f), Dp.m8157constructorimpl(10.0f));
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1049paddingVpY3zN5);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM4465constructorimpl.getInserting()) {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            m8612Label8V94_ZQ(str, jM11031getOnBackground0d7_KjU, 14, z, null, composerStartRestartGroup, (i3 & 14) | 384 | ((i3 << 6) & 7168), 16);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1812037902, i3, -1, "com.byd.lite.ui.ac.Chip (SchedulePage.kt:155)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(672837815);
                jM11062getSurface0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11052getPrimary0d7_KjU();
            } else {
                composerStartRestartGroup.startReplaceGroup(672838967);
                jM11062getSurface0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11062getSurface0d7_KjU();
            }
            composerStartRestartGroup.endReplaceGroup();
            long j3 = jM11062getSurface0d7_KjU;
            composerStartRestartGroup.startReplaceGroup(672839698);
            if (z) {
                jM11031getOnBackground0d7_KjU = Color.INSTANCE.m5382getWhite0d7_KjU();
            } else {
                jM11031getOnBackground0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM286backgroundbw27NRU$default3 = BackgroundKt.m286backgroundbw27NRU$default(ClipKt.clip(modifier3, RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(10.0f))), j3, null, 2, null);
            composerStartRestartGroup.startReplaceGroup(672845693);
            if ((i3 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SchedulePageKt.Chip$lambda$3$lambda$2(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SchedulePageKt.Chip$lambda$3$lambda$2(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM1049paddingVpY3zN6 = PaddingKt.m1049paddingVpY3zN4(ClickableKt.m319clickableXHw0xAI$default(modifierM286backgroundbw27NRU$default3, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m8157constructorimpl(6.0f), Dp.m8157constructorimpl(10.0f));
            Alignment center3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1049paddingVpY3zN6);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM4465constructorimpl.getInserting()) {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            m8612Label8V94_ZQ(str, jM11031getOnBackground0d7_KjU, 14, z, null, composerStartRestartGroup, (i3 & 14) | 384 | ((i3 << 6) & 7168), 16);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SchedulePageKt.Chip$lambda$5(str, z, modifier4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit Chip$lambda$3$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChoiceGrid(final List<String> list, final int i, final int i2, final Function1<? super Integer, Unit> function1, Composer composer, final int i3) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1681823554);
        int i4 = (i3 & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i5 = i4;
        if ((i5 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1681823554, i5, -1, "com.byd.lite.ui.ac.ChoiceGrid (SchedulePage.kt:177)");
            }
            float f = 0.0f;
            Object obj = null;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            String str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4465constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1501853875);
            Iterator it = CollectionsKt.chunked(list, i2).iterator();
            int size = 0;
            while (it.hasNext()) {
                List list2 = (List) it.next();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, obj);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_5 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM4465constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-763810551);
                int i6 = 0;
                for (Object obj2 : list2) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str3 = (String) obj2;
                    final int i8 = i6 + size;
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Iterator it2 = it;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4465constructorimpl3 = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM4465constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM4465constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM4465constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    String str4 = str2;
                    boolean z = i8 == i;
                    Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceGroup(-1090073899);
                    boolean zChanged = ((i5 & 7168) == 2048) | composerStartRestartGroup.changed(i8);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.24
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SchedulePageKt.ChoiceGrid$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(function1, i8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Chip(str3, z, modifierFillMaxWidth$default3, (Function0) objRememberedValue, composerStartRestartGroup, 384, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    str2 = str4;
                    str = str;
                    i6 = i7;
                    it = it2;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                size += list2.size();
                str2 = str2;
                obj = null;
                f = 0.0f;
                it = it;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return SchedulePageKt.ChoiceGrid$lambda$13(list, i, i2, function1, i3, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    static final Unit ChoiceGrid$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FieldTitle(String str, Composer composer, final int i) {
        int i2;
        final String str2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-392584299);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-392584299, i2, -1, "com.byd.lite.ui.ac.FieldTitle (SchedulePage.kt:196)");
            }
            str2 = str;
            m8612Label8V94_ZQ(str2, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 13, false, null, composerStartRestartGroup, (i2 & 14) | 384, 24);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(8.0f)), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            str2 = str;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SchedulePageKt.FieldTitle$lambda$14(str2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:119:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:123:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0107  */
    /* JADX WARN: Code duplicated, block: B:69:0x010b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0130  */
    /* JADX WARN: Code duplicated, block: B:74:0x013e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:81:0x01be  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0243  */
    /* JADX WARN: Code duplicated, block: B:90:0x0275  */
    /* JADX WARN: Code duplicated, block: B:93:0x0292 A[ADDED_TO_REGION] */
    private static final void TitleRow(final String str, String str2, String str3, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        String str4;
        int i3;
        String str5;
        int i4;
        String str6;
        int i5;
        int i6;
        Function0<Unit> function1;
        int i7;
        String str7;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM4465constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM4465constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        String str8;
        String str9;
        String str10;
        final Function0<Unit> function2;
        final String str11;
        final String str12;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-102858611);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
            str4 = str;
        } else if ((i & 6) == 0) {
            str4 = str;
            i3 = (composerStartRestartGroup.changed(str4) ? 4 : 2) | i;
        } else {
            str4 = str;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                str5 = str2;
                i3 |= composerStartRestartGroup.changed(str5) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    str6 = str3;
                    if (composerStartRestartGroup.changed(str6)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function1 = function0;
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                        if (i8 != 0) {
                            str5 = null;
                        }
                        if (i4 != 0) {
                            str7 = null;
                        } else {
                            str7 = str6;
                        }
                        if (i6 != 0) {
                            function1 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                        }
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        final Function0<Unit> function3 = function1;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                        Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4465constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                        Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4465constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        str8 = str7;
                        m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                        composerStartRestartGroup.startReplaceGroup(-1148524857);
                        if (str5 != null) {
                            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                            String str13 = str5;
                            m8612Label8V94_ZQ(str13, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                            str9 = str13;
                        } else {
                            str9 = str5;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.startReplaceGroup(588086243);
                        if (str8 != null || function3 == null) {
                            str10 = str8;
                        } else {
                            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(10.0f)));
                            composerStartRestartGroup.startReplaceGroup(588091509);
                            boolean z = (i3 & 7168) == 2048;
                            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.18
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SchedulePageKt.TitleRow$lambda$19$lambda$17$lambda$16(function3);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            Modifier modifierM1049paddingVpY3zN4 = PaddingKt.m1049paddingVpY3zN4(ClickableKt.m319clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m8157constructorimpl(10.0f), Dp.m8157constructorimpl(8.0f));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1049paddingVpY3zN4);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM4465constructorimpl3 = Updater.m4465constructorimpl(composerStartRestartGroup);
                            Updater.m4473setimpl(composerM4465constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4473setimpl(composerM4465constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM4465constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM4465constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM4465constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m4473setimpl(composerM4465constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            str10 = str8;
                            m8612Label8V94_ZQ(str10, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 14, false, null, composerStartRestartGroup, ((i3 >> 6) & 14) | 384, 24);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function2 = function3;
                        str11 = str10;
                        str12 = str9;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        str12 = str5;
                        str11 = str6;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.19
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SchedulePageKt.TitleRow$lambda$20(str, str12, str11, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                function1 = function0;
                if ((i3 & 1171) == 1170) {
                    if (i8 != 0) {
                        str5 = null;
                    }
                    if (i4 != 0) {
                        str7 = null;
                    } else {
                        str7 = str6;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                    }
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    final Function0 function4 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl.getInserting()) {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    Modifier modifierWeight$default2 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl2.getInserting()) {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    str8 = str7;
                    m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                    composerStartRestartGroup.startReplaceGroup(-1148524857);
                    if (str5 != null) {
                        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                        String str14 = str5;
                        m8612Label8V94_ZQ(str14, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                        str9 = str14;
                    } else {
                        str9 = str5;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.startReplaceGroup(588086243);
                    if (str8 != null) {
                        str10 = str8;
                    } else {
                        str10 = str8;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function4;
                    str11 = str10;
                    str12 = str9;
                } else {
                    if (i8 != 0) {
                        str5 = null;
                    }
                    if (i4 != 0) {
                        str7 = null;
                    } else {
                        str7 = str6;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                    }
                    Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default3);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    final Function0 function5 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl.getInserting()) {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    Modifier modifierWeight$default3 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl2.getInserting()) {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    str8 = str7;
                    m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                    composerStartRestartGroup.startReplaceGroup(-1148524857);
                    if (str5 != null) {
                        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                        String str15 = str5;
                        m8612Label8V94_ZQ(str15, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                        str9 = str15;
                    } else {
                        str9 = str5;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.startReplaceGroup(588086243);
                    if (str8 != null) {
                        str10 = str8;
                    } else {
                        str10 = str8;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function5;
                    str11 = str10;
                    str12 = str9;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SchedulePageKt.TitleRow$lambda$20(str, str12, str11, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            str6 = str3;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) == 1170) {
                    if (i8 != 0) {
                        str5 = null;
                    }
                    if (i4 != 0) {
                        str7 = null;
                    } else {
                        str7 = str6;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                    }
                    Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    final Function0 function6 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl.getInserting()) {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    Modifier modifierWeight$default4 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default4);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl2.getInserting()) {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    str8 = str7;
                    m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                    composerStartRestartGroup.startReplaceGroup(-1148524857);
                    if (str5 != null) {
                        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                        String str16 = str5;
                        m8612Label8V94_ZQ(str16, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                        str9 = str16;
                    } else {
                        str9 = str5;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.startReplaceGroup(588086243);
                    if (str8 != null) {
                        str10 = str8;
                    } else {
                        str10 = str8;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function6;
                    str11 = str10;
                    str12 = str9;
                } else {
                    if (i8 != 0) {
                        str5 = null;
                    }
                    if (i4 != 0) {
                        str7 = null;
                    } else {
                        str7 = str6;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                    }
                    Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically5, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default5);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    final Function0 function7 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl.getInserting()) {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    Modifier modifierWeight$default5 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default5);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl2.getInserting()) {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    str8 = str7;
                    m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                    composerStartRestartGroup.startReplaceGroup(-1148524857);
                    if (str5 != null) {
                        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                        String str17 = str5;
                        m8612Label8V94_ZQ(str17, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                        str9 = str17;
                    } else {
                        str9 = str5;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.startReplaceGroup(588086243);
                    if (str8 != null) {
                        str10 = str8;
                    } else {
                        str10 = str8;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function7;
                    str11 = str10;
                    str12 = str9;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SchedulePageKt.TitleRow$lambda$20(str, str12, str11, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function1 = function0;
            if ((i3 & 1171) == 1170) {
                if (i8 != 0) {
                    str5 = null;
                }
                if (i4 != 0) {
                    str7 = null;
                } else {
                    str7 = str6;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                }
                Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically6, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default6);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                final Function0 function8 = function1;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl.getInserting()) {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifierWeight$default6 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default6);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl2.getInserting()) {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                str8 = str7;
                m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                composerStartRestartGroup.startReplaceGroup(-1148524857);
                if (str5 != null) {
                    SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                    String str18 = str5;
                    m8612Label8V94_ZQ(str18, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                    str9 = str18;
                } else {
                    str9 = str5;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(588086243);
                if (str8 != null) {
                    str10 = str8;
                } else {
                    str10 = str8;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function8;
                str11 = str10;
                str12 = str9;
            } else {
                if (i8 != 0) {
                    str5 = null;
                }
                if (i4 != 0) {
                    str7 = null;
                } else {
                    str7 = str6;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                }
                Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically7, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default7);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                final Function0 function9 = function1;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl.getInserting()) {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifierWeight$default7 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default7);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl2.getInserting()) {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                str8 = str7;
                m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                composerStartRestartGroup.startReplaceGroup(-1148524857);
                if (str5 != null) {
                    SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                    String str19 = str5;
                    m8612Label8V94_ZQ(str19, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                    str9 = str19;
                } else {
                    str9 = str5;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(588086243);
                if (str8 != null) {
                    str10 = str8;
                } else {
                    str10 = str8;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function9;
                str11 = str10;
                str12 = str9;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SchedulePageKt.TitleRow$lambda$20(str, str12, str11, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str5 = str2;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                str6 = str3;
                if (composerStartRestartGroup.changed(str6)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) == 1170) {
                    if (i8 != 0) {
                        str5 = null;
                    }
                    if (i4 != 0) {
                        str7 = null;
                    } else {
                        str7 = str6;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                    }
                    Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically8, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default8);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    final Function0 function10 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl.getInserting()) {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    Modifier modifierWeight$default8 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default8);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl2.getInserting()) {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                    str8 = str7;
                    m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                    composerStartRestartGroup.startReplaceGroup(-1148524857);
                    if (str5 != null) {
                        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                        String str110 = str5;
                        m8612Label8V94_ZQ(str110, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                        str9 = str110;
                    } else {
                        str9 = str5;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.startReplaceGroup(588086243);
                    if (str8 != null) {
                        str10 = str8;
                    } else {
                        str10 = str8;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function10;
                    str11 = str10;
                    str12 = str9;
                } else {
                    if (i8 != 0) {
                        str5 = null;
                    }
                    if (i4 != 0) {
                        str7 = null;
                    } else {
                        str7 = str6;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                    }
                    Modifier modifierFillMaxWidth$default9 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically9, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default9);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    final Function0 function11 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl.getInserting()) {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    Modifier modifierWeight$default9 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default9);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                    Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4465constructorimpl2.getInserting()) {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                    str8 = str7;
                    m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                    composerStartRestartGroup.startReplaceGroup(-1148524857);
                    if (str5 != null) {
                        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                        String str111 = str5;
                        m8612Label8V94_ZQ(str111, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                        str9 = str111;
                    } else {
                        str9 = str5;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.startReplaceGroup(588086243);
                    if (str8 != null) {
                        str10 = str8;
                    } else {
                        str10 = str8;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function11;
                    str11 = str10;
                    str12 = str9;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SchedulePageKt.TitleRow$lambda$20(str, str12, str11, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function1 = function0;
            if ((i3 & 1171) == 1170) {
                if (i8 != 0) {
                    str5 = null;
                }
                if (i4 != 0) {
                    str7 = null;
                } else {
                    str7 = str6;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                }
                Modifier modifierFillMaxWidth$default10 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically10, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default10);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                final Function0 function12 = function1;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl.getInserting()) {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifierWeight$default10 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default10);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl2.getInserting()) {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                str8 = str7;
                m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                composerStartRestartGroup.startReplaceGroup(-1148524857);
                if (str5 != null) {
                    SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                    String str112 = str5;
                    m8612Label8V94_ZQ(str112, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                    str9 = str112;
                } else {
                    str9 = str5;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(588086243);
                if (str8 != null) {
                    str10 = str8;
                } else {
                    str10 = str8;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function12;
                str11 = str10;
                str12 = str9;
            } else {
                if (i8 != 0) {
                    str5 = null;
                }
                if (i4 != 0) {
                    str7 = null;
                } else {
                    str7 = str6;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                }
                Modifier modifierFillMaxWidth$default11 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically11 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically11, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default11);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                final Function0 function13 = function1;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl.getInserting()) {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifierWeight$default11 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy11 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default11);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl2.getInserting()) {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
                str8 = str7;
                m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                composerStartRestartGroup.startReplaceGroup(-1148524857);
                if (str5 != null) {
                    SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                    String str113 = str5;
                    m8612Label8V94_ZQ(str113, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                    str9 = str113;
                } else {
                    str9 = str5;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(588086243);
                if (str8 != null) {
                    str10 = str8;
                } else {
                    str10 = str8;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function13;
                str11 = str10;
                str12 = str9;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SchedulePageKt.TitleRow$lambda$20(str, str12, str11, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str6 = str3;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function1 = function0;
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) == 1170) {
                if (i8 != 0) {
                    str5 = null;
                }
                if (i4 != 0) {
                    str7 = null;
                } else {
                    str7 = str6;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                }
                Modifier modifierFillMaxWidth$default12 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically12 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically12, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default12);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                final Function0 function14 = function1;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl.getInserting()) {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifierWeight$default12 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy12 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default12);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl2.getInserting()) {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                str8 = str7;
                m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                composerStartRestartGroup.startReplaceGroup(-1148524857);
                if (str5 != null) {
                    SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                    String str114 = str5;
                    m8612Label8V94_ZQ(str114, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                    str9 = str114;
                } else {
                    str9 = str5;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(588086243);
                if (str8 != null) {
                    str10 = str8;
                } else {
                    str10 = str8;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function14;
                str11 = str10;
                str12 = str9;
            } else {
                if (i8 != 0) {
                    str5 = null;
                }
                if (i4 != 0) {
                    str7 = null;
                } else {
                    str7 = str6;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
                }
                Modifier modifierFillMaxWidth$default13 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically13 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically13, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default13);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                final Function0 function15 = function1;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl.getInserting()) {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifierWeight$default13 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy13 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default13);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
                Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4465constructorimpl2.getInserting()) {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
                str8 = str7;
                m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
                composerStartRestartGroup.startReplaceGroup(-1148524857);
                if (str5 != null) {
                    SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                    String str115 = str5;
                    m8612Label8V94_ZQ(str115, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                    str9 = str115;
                } else {
                    str9 = str5;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(588086243);
                if (str8 != null) {
                    str10 = str8;
                } else {
                    str10 = str8;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function15;
                str11 = str10;
                str12 = str9;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SchedulePageKt.TitleRow$lambda$20(str, str12, str11, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function1 = function0;
        if ((i3 & 1171) == 1170) {
            if (i8 != 0) {
                str5 = null;
            }
            if (i4 != 0) {
                str7 = null;
            } else {
                str7 = str6;
            }
            if (i6 != 0) {
                function1 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
            }
            Modifier modifierFillMaxWidth$default14 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically14 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically14, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default14);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            final Function0 function16 = function1;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM4465constructorimpl.getInserting()) {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            Modifier modifierWeight$default14 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy14 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default14);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM4465constructorimpl2.getInserting()) {
                composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
            str8 = str7;
            m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
            composerStartRestartGroup.startReplaceGroup(-1148524857);
            if (str5 != null) {
                SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                String str116 = str5;
                m8612Label8V94_ZQ(str116, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                str9 = str116;
            } else {
                str9 = str5;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(588086243);
            if (str8 != null) {
                str10 = str8;
            } else {
                str10 = str8;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function16;
            str11 = str10;
            str12 = str9;
        } else {
            if (i8 != 0) {
                str5 = null;
            }
            if (i4 != 0) {
                str7 = null;
            } else {
                str7 = str6;
            }
            if (i6 != 0) {
                function1 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-102858611, i3, -1, "com.byd.lite.ui.ac.TitleRow (SchedulePage.kt:208)");
            }
            Modifier modifierFillMaxWidth$default15 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically15 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy15 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically15, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default15);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            final Function0 function17 = function1;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyRowMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM4465constructorimpl.getInserting()) {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            Modifier modifierWeight$default15 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy15 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default15);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM4465constructorimpl2.getInserting()) {
                composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
            str8 = str7;
            m8612Label8V94_ZQ(str4, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 20, true, null, composerStartRestartGroup, (i3 & 14) | 3456, 16);
            composerStartRestartGroup.startReplaceGroup(-1148524857);
            if (str5 != null) {
                SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composerStartRestartGroup, 6);
                String str117 = str5;
                m8612Label8V94_ZQ(str117, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 12, false, null, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 24);
                str9 = str117;
            } else {
                str9 = str5;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(588086243);
            if (str8 != null) {
                str10 = str8;
            } else {
                str10 = str8;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function17;
            str11 = str10;
            str12 = str9;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SchedulePageKt.TitleRow$lambda$20(str, str12, str11, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TitleRow$lambda$19$lambda$17$lambda$16(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ActionBadge(final String str, Composer composer, final int i) {
        int i2;
        long jM11052getPrimary0d7_KjU;
        long jM5382getWhite0d7_KjU;
        Composer composerStartRestartGroup = composer.startRestartGroup(2147224456);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2147224456, i2, -1, "com.byd.lite.ui.ac.ActionBadge (SchedulePage.kt:232)");
            }
            if (Intrinsics.areEqual(str, AcScheduleEngine.ACTION_LOCK)) {
                composerStartRestartGroup.startReplaceGroup(-699033486);
                jM11052getPrimary0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11055getSecondary0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            } else if (Intrinsics.areEqual(str, AcScheduleEngine.ACTION_UNLOCK)) {
                composerStartRestartGroup.startReplaceGroup(-699031088);
                jM11052getPrimary0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11062getSurface0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-699029584);
                jM11052getPrimary0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11052getPrimary0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            }
            long j = jM11052getPrimary0d7_KjU;
            composerStartRestartGroup.startReplaceGroup(-699028597);
            if (Intrinsics.areEqual(str, AcScheduleEngine.ACTION_UNLOCK)) {
                jM5382getWhite0d7_KjU = MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU();
            } else {
                jM5382getWhite0d7_KjU = Color.INSTANCE.m5382getWhite0d7_KjU();
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM1049paddingVpY3zN4 = PaddingKt.m1049paddingVpY3zN4(BackgroundKt.m286backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(6.0f))), j, null, 2, null), Dp.m8157constructorimpl(8.0f), Dp.m8157constructorimpl(3.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1049paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4465constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            m8612Label8V94_ZQ(AcScheduleEngine.INSTANCE.actionLabel(str), jM5382getWhite0d7_KjU, 12, true, null, composerStartRestartGroup, 3456, 16);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SchedulePageKt.ActionBadge$lambda$22(str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    public static final void SchedulePage(Composer composer, final int i) {
        int i2;
        int i3;
        ?? r3;
        final MutableState mutableState;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2015827602);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2015827602, i, -1, "com.byd.lite.ui.ac.SchedulePage (SchedulePage.kt:254)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1885982148);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AcScheduleEngine.loadAll(context), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1885984683);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AcScheduleEngine.remoteDefaults(context), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1885987436);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotIntStateKt.mutableIntStateOf(-1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1885989588);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1885991724);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1885993612);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1885995467);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final MutableIntState mutableIntState2 = (MutableIntState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1886018440);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(SchedulePageKt.SchedulePage$lambda$46$lambda$45(mutableState4, mutableIntState, mutableState5));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            AppBackKt.InstallBackHandler((Function0) objRememberedValue8, composerStartRestartGroup, 6);
            boolean z = SchedulePage$lambda$33(mutableState4) != null || SchedulePage$lambda$36(mutableState5);
            composerStartRestartGroup.startReplaceGroup(1886030064);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SchedulePageKt.SchedulePage$lambda$48$lambda$47(mutableState4, mutableIntState, mutableState5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(z, (Function0) objRememberedValue9, composerStartRestartGroup, 48, 0);
            final AcItem acItemSchedulePage$lambda$33 = SchedulePage$lambda$33(mutableState4);
            composerStartRestartGroup.startReplaceGroup(1886037520);
            if (acItemSchedulePage$lambda$33 != null) {
                boolean z2 = SchedulePage$lambda$30(mutableIntState) == 0;
                composerStartRestartGroup.startReplaceGroup(1886040184);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function1() { // from class: com.byd.lite.ui.ac.SchedulePageKt.8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SchedulePageKt.SchedulePage$lambda$50$lambda$49(mutableState4, (AcItem) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                Function1 function1 = (Function1) objRememberedValue10;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1886041528);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function3() { // from class: com.byd.lite.ui.ac.SchedulePageKt.9
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return SchedulePageKt.SchedulePage$lambda$52$lambda$51(context, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Function2) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                Function3 function3 = (Function3) objRememberedValue11;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1886043829);
                Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SchedulePageKt.SchedulePage$lambda$54$lambda$53(mutableState4, mutableIntState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                Function0 function0 = (Function0) objRememberedValue12;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1886047612);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(acItemSchedulePage$lambda$33) | composerStartRestartGroup.changedInstance(context);
                Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState4;
                    Function0 function2 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SchedulePageKt.SchedulePage$lambda$58$lambda$57(acItemSchedulePage$lambda$33, context, mutableState, mutableState2, mutableIntState, mutableIntState2);
                        }
                    };
                    mutableState2 = mutableState2;
                    composerStartRestartGroup.updateRememberedValue(function2);
                    objRememberedValue13 = function2;
                } else {
                    mutableState = mutableState4;
                }
                Function0 function4 = (Function0) objRememberedValue13;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1886071031);
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(acItemSchedulePage$lambda$33);
                Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState7 = mutableState;
                    final MutableState mutableState8 = mutableState2;
                    Function0 function5 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SchedulePageKt.SchedulePage$lambda$61$lambda$60(context, mutableState8, acItemSchedulePage$lambda$33, mutableState7, mutableIntState, mutableIntState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function5);
                    objRememberedValue14 = function5;
                }
                composerStartRestartGroup.endReplaceGroup();
                EditView(acItemSchedulePage$lambda$33, z2, function1, function3, function0, function4, (Function0) objRememberedValue14, composerStartRestartGroup, 24960);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.13
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SchedulePageKt.SchedulePage$lambda$62(i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final MutableState mutableState9 = mutableState4;
            final MutableIntState mutableIntState3 = mutableIntState;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1886079713);
            if (SchedulePage$lambda$36(mutableState5)) {
                RemoteAcDefaults remoteAcDefaultsSchedulePage$lambda$27 = SchedulePage$lambda$27(mutableState3);
                composerStartRestartGroup.startReplaceGroup(1886082720);
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(context);
                Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue15 = new Function1() { // from class: com.byd.lite.ui.ac.SchedulePageKt.14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SchedulePageKt.SchedulePage$lambda$64$lambda$63(context, mutableState3, (RemoteAcDefaults) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                }
                composerStartRestartGroup.endReplaceGroup();
                DefaultsView(remoteAcDefaultsSchedulePage$lambda$27, (Function1) objRememberedValue15, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SchedulePageKt.SchedulePage$lambda$65(i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            List<AcItem> listSchedulePage$lambda$24 = SchedulePage$lambda$24(mutableState2);
            if ((listSchedulePage$lambda$24 instanceof Collection) && listSchedulePage$lambda$24.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = listSchedulePage$lambda$24.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((AcItem) it.next()).getEnabled() && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            Modifier modifierM1051paddingqDBjuR0 = PaddingKt.m1051paddingqDBjuR0(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(24.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1051paddingqDBjuR0);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4465constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4465constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i4 = i2;
            m8612Label8V94_ZQ("空调预约", MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11031getOnBackground0d7_KjU(), 22, true, null, composerStartRestartGroup, 3462, 16);
            SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(4.0f)), composerStartRestartGroup, 6);
            boolean z3 = false;
            m8612Label8V94_ZQ(SchedulePage$lambda$24(mutableState2).isEmpty() ? "还没有预约，点下方按钮新建" : "共 " + SchedulePage$lambda$24(mutableState2).size() + " 条 · 已启用 " + i4 + " 条", MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 13, false, null, composerStartRestartGroup, 384, 24);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1174318758);
            if (SchedulePage$lambda$24(mutableState2).isEmpty()) {
                i3 = 48;
                r3 = 1;
                ComponentsKt.SectionCard(null, ComposableSingletons$SchedulePageKt.INSTANCE.m8608getLambda1$main(), composerStartRestartGroup, 48, 1);
            } else {
                i3 = 48;
                r3 = 1;
            }
            composerStartRestartGroup.endReplaceGroup();
            long jCurrentTimeMillis = System.currentTimeMillis();
            composerStartRestartGroup.startReplaceGroup(-1174302580);
            for (final AcItem acItem : SchedulePage$lambda$24(mutableState2)) {
                List<Integer> listPointsOf = pointsOf(acItem);
                Modifier.Companion companion = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1706056303);
                boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(acItem);
                Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance5 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue16 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SchedulePageKt.SchedulePage$lambda$75$lambda$70$lambda$69$lambda$68(acItem, mutableIntState3, mutableState9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                }
                composerStartRestartGroup.endReplaceGroup();
                long j = jCurrentTimeMillis;
                ComponentsKt.SectionCard(ClickableKt.m319clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue16, 7, null), ComposableLambdaKt.rememberComposableLambda(-2110069795, r3, new SchedulePageKt$SchedulePage$11$2$2(acItem, context, j, listPointsOf, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, i3, 0);
                mutableState9 = mutableState9;
                mutableIntState3 = mutableIntState3;
                z3 = false;
                jCurrentTimeMillis = j;
            }
            final MutableIntState mutableIntState4 = mutableIntState3;
            final MutableState mutableState10 = mutableState9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1174214329);
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SchedulePageKt.SchedulePage$lambda$75$lambda$72$lambda$71(mutableIntState4, mutableState3, mutableState10);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            composerStartRestartGroup.endReplaceGroup();
            ButtonKt.m10353ButtoneZJyerg((Function0) objRememberedValue17, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r3, null), false, 0.0f, 0.0f, 0.0f, null, PaddingKt.m1042PaddingValuesYgX7TsA(Dp.m8157constructorimpl(4.0f), Dp.m8157constructorimpl(12.0f)), null, null, ComposableSingletons$SchedulePageKt.INSTANCE.m8609getLambda2$main(), composerStartRestartGroup, 12582966, 6, 892);
            composerStartRestartGroup = composerStartRestartGroup;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1174187168);
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue18 = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SchedulePageKt.SchedulePage$lambda$75$lambda$74$lambda$73(mutableState5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComponentsKt.SectionCard(ClickableKt.m319clickableXHw0xAI$default(companion2, false, null, null, (Function0) objRememberedValue18, 7, null), ComposableLambdaKt.rememberComposableLambda(13999519, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.byd.lite.ui.ac.SchedulePageKt$SchedulePage$11$5
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SectionCard, Composer composer2, int i5) {
                    Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
                    if ((i5 & 17) != 16 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(13999519, i5, -1, "com.byd.lite.ui.ac.SchedulePage.<anonymous>.<anonymous> (SchedulePage.kt:479)");
                        }
                        Modifier modifierM1050paddingVpY3zN4$default = PaddingKt.m1050paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8157constructorimpl(4.0f), 1, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        MutableState<RemoteAcDefaults> mutableState11 = mutableState3;
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM1050paddingVpY3zN4$default);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4465constructorimpl3 = Updater.m4465constructorimpl(composer2);
                        Updater.m4473setimpl(composerM4465constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4473setimpl(composerM4465constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM4465constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM4465constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM4465constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m4473setimpl(composerM4465constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor4);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4465constructorimpl4 = Updater.m4465constructorimpl(composer2);
                        Updater.m4473setimpl(composerM4465constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4473setimpl(composerM4465constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM4465constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM4465constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM4465constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        Updater.m4473setimpl(composerM4465constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        SchedulePageKt.m8612Label8V94_ZQ("远程开空调默认参数", MiuixTheme.INSTANCE.getColorScheme(composer2, 0).m11031getOnBackground0d7_KjU(), 15, true, null, composer2, 3462, 16);
                        SpacerKt.Spacer(SizeKt.m1101height3ABfNKs(Modifier.INSTANCE, Dp.m8157constructorimpl(3.0f)), composer2, 6);
                        SchedulePageKt.m8612Label8V94_ZQ(SchedulePageKt.SchedulePage$lambda$27(mutableState11).getTempC() + "°C · " + SchedulePageKt.SchedulePage$lambda$27(mutableState11).getDurationMin() + " 分钟 · " + SchedulePageKt.cycleLabel(SchedulePageKt.SchedulePage$lambda$27(mutableState11).getCycleMode()), MiuixTheme.INSTANCE.getColorScheme(composer2, 0).m11032getOnBackgroundVariant0d7_KjU(), 13, false, null, composer2, 384, 24);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        SchedulePageKt.m8612Label8V94_ZQ("›", MiuixTheme.INSTANCE.getColorScheme(composer2, 0).m11032getOnBackgroundVariant0d7_KjU(), 18, false, null, composer2, 390, 24);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 0);
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(1022959240, true, new SchedulePageKt$SchedulePage$11$6(mutableState6, mutableIntState2, context), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SchedulePageKt.SchedulePage$lambda$76(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<AcItem> SchedulePage$lambda$24(MutableState<List<AcItem>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteAcDefaults SchedulePage$lambda$27(MutableState<RemoteAcDefaults> mutableState) {
        return mutableState.getValue();
    }

    private static final int SchedulePage$lambda$30(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final AcItem SchedulePage$lambda$33(MutableState<AcItem> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SchedulePage$lambda$36(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SchedulePage$lambda$37(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SchedulePage$lambda$39(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SchedulePage$lambda$40(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SchedulePage$lambda$42(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SchedulePage$persist(Context context, MutableState<List<AcItem>> mutableState, List<AcItem> list) {
        mutableState.setValue(list);
        AcScheduleEngine.saveAll(context, list);
        AcScheduleEngine.apply(context);
    }

    private static final void SchedulePage$updateDefaults(Context context, MutableState<RemoteAcDefaults> mutableState, RemoteAcDefaults remoteAcDefaults) {
        mutableState.setValue(remoteAcDefaults);
        AcScheduleEngine.saveRemoteDefaults(context, remoteAcDefaults);
    }

    private static final void SchedulePage$openTimePicker(Context context, int i, int i2, final Function2<? super Integer, ? super Integer, Unit> function2) {
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        Activity activity2 = activity;
        new TimePickerDialog(activity2, new TimePickerDialog.OnTimeSetListener() { // from class: com.byd.lite.ui.ac.SchedulePageKt.23
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public final void onTimeSet(TimePicker timePicker, int i3, int i4) {
                SchedulePageKt.SchedulePage$openTimePicker$lambda$44(function2, timePicker, i3, i4);
            }
        }, i, i2, DateFormat.is24HourFormat(activity2)).show();
    }

    static final void SchedulePage$openTimePicker$lambda$44(Function2 function2, TimePicker timePicker, int i, int i2) {
        function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
    }

    static final boolean SchedulePage$lambda$46$lambda$45(MutableState mutableState, MutableIntState mutableIntState, MutableState mutableState2) {
        if (SchedulePage$lambda$33(mutableState) == null) {
            if (!SchedulePage$lambda$36(mutableState2)) {
                return false;
            }
            SchedulePage$lambda$37(mutableState2, false);
            return true;
        }
        mutableState.setValue(null);
        mutableIntState.setIntValue(-1);
        return true;
    }

    static final Unit SchedulePage$lambda$48$lambda$47(MutableState mutableState, MutableIntState mutableIntState, MutableState mutableState2) {
        if (SchedulePage$lambda$33(mutableState) == null) {
            if (SchedulePage$lambda$36(mutableState2)) {
                SchedulePage$lambda$37(mutableState2, false);
            }
        } else {
            mutableState.setValue(null);
            mutableIntState.setIntValue(-1);
        }
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$50$lambda$49(MutableState mutableState, AcItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$52$lambda$51(Context context, int i, int i2, Function2 onSet) {
        Intrinsics.checkNotNullParameter(onSet, "onSet");
        SchedulePage$openTimePicker(context, i, i2, onSet);
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$54$lambda$53(MutableState mutableState, MutableIntState mutableIntState) {
        mutableState.setValue(null);
        mutableIntState.setIntValue(-1);
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$58$lambda$57(AcItem acItem, Context context, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
        ArrayList arrayListPlus;
        AcItem acItemSchedulePage$lambda$33 = SchedulePage$lambda$33(mutableState);
        if (acItemSchedulePage$lambda$33 == null) {
            acItemSchedulePage$lambda$33 = acItem;
        }
        AcItem acItemWithTimes = withTimes(acItemSchedulePage$lambda$33, pointsOf(acItemSchedulePage$lambda$33));
        if (acItemWithTimes.getId() == 0) {
            acItemWithTimes = AcItem.copy$default(acItemWithTimes, AcScheduleEngine.INSTANCE.newId(SchedulePage$lambda$24(mutableState2)), false, null, null, 0, 0, null, 0, 0, 0, null, 2046, null);
        }
        List<AcItem> listSchedulePage$lambda$24 = SchedulePage$lambda$24(mutableState2);
        if ((listSchedulePage$lambda$24 instanceof Collection) && listSchedulePage$lambda$24.isEmpty()) {
            arrayListPlus = CollectionsKt.plus((Collection<? extends AcItem>) SchedulePage$lambda$24(mutableState2), acItemWithTimes);
        } else {
            Iterator<T> it = listSchedulePage$lambda$24.iterator();
            while (it.hasNext()) {
                if (((AcItem) it.next()).getId() == acItemWithTimes.getId()) {
                    List<AcItem> listSchedulePage$lambda$25 = SchedulePage$lambda$24(mutableState2);
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSchedulePage$lambda$25, 10));
                    for (AcItem acItem2 : listSchedulePage$lambda$25) {
                        if (acItem2.getId() == acItemWithTimes.getId()) {
                            acItem2 = acItemWithTimes;
                        }
                        arrayList.add(acItem2);
                    }
                    arrayListPlus = arrayList;
                }
            }
            arrayListPlus = CollectionsKt.plus((Collection<? extends AcItem>) SchedulePage$lambda$24(mutableState2), acItemWithTimes);
        }
        SchedulePage$persist(context, mutableState2, arrayListPlus);
        mutableState.setValue(null);
        mutableIntState.setIntValue(-1);
        mutableIntState2.setIntValue(SchedulePage$lambda$42(mutableIntState2) + 1);
        Toast.makeText(context, "已保存", 0).show();
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$61$lambda$60(Context context, MutableState mutableState, AcItem acItem, MutableState mutableState2, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
        List<AcItem> listSchedulePage$lambda$24 = SchedulePage$lambda$24(mutableState);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSchedulePage$lambda$24) {
            if (((AcItem) obj).getId() != acItem.getId()) {
                arrayList.add(obj);
            }
        }
        SchedulePage$persist(context, mutableState, arrayList);
        mutableState2.setValue(null);
        mutableIntState.setIntValue(-1);
        mutableIntState2.setIntValue(SchedulePage$lambda$42(mutableIntState2) + 1);
        Toast.makeText(context, "已删除", 0).show();
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$64$lambda$63(Context context, MutableState mutableState, RemoteAcDefaults it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SchedulePage$updateDefaults(context, mutableState, it);
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$75$lambda$70$lambda$69$lambda$68(AcItem acItem, MutableIntState mutableIntState, MutableState mutableState) {
        mutableIntState.setIntValue(acItem.getId());
        mutableState.setValue(AcItem.copy$default(acItem, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2047, null));
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$75$lambda$72$lambda$71(MutableIntState mutableIntState, MutableState mutableState, MutableState mutableState2) {
        mutableIntState.setIntValue(0);
        mutableState2.setValue(new AcItem(0, true, "DAILY", CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7}), 8, 0, AcScheduleEngine.ACTION_AC_ON, SchedulePage$lambda$27(mutableState).getDurationMin(), SchedulePage$lambda$27(mutableState).getTempC(), SchedulePage$lambda$27(mutableState).getCycleMode(), CollectionsKt.listOf(Integer.valueOf(WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND))));
        return Unit.INSTANCE;
    }

    static final Unit SchedulePage$lambda$75$lambda$74$lambda$73(MutableState mutableState) {
        SchedulePage$lambda$37(mutableState, true);
        return Unit.INSTANCE;
    }

    private static final void EditView(final AcItem acItem, final boolean z, final Function1<? super AcItem, Unit> function1, final Function3<? super Integer, ? super Integer, ? super Function2<? super Integer, ? super Integer, Unit>, Unit> function3, final Function0<Unit> function0, final Function0<Unit> function2, final Function0<Unit> function4, Composer composer, final int i) {
        int i2;
        Function0<Unit> function5;
        Function0<Unit> function6;
        Function0<Unit> function7;
        String str;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1685876666);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(acItem) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            function5 = function2;
            i2 |= composerStartRestartGroup.changedInstance(function5) ? 131072 : 65536;
        } else {
            function5 = function2;
        }
        if ((1572864 & i) == 0) {
            function6 = function4;
            i2 |= composerStartRestartGroup.changedInstance(function6) ? 1048576 : 524288;
        } else {
            function6 = function4;
        }
        if ((599187 & i2) != 599186 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1685876666, i2, -1, "com.byd.lite.ui.ac.EditView (SchedulePage.kt:556)");
            }
            List<Integer> listPointsOf = pointsOf(acItem);
            Modifier modifierM1051paddingqDBjuR0 = PaddingKt.m1051paddingqDBjuR0(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(24.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1051paddingqDBjuR0);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4465constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String str2 = z ? "新建预约" : "编辑预约";
            String strRepeatLabel = z ? "设置后点底部保存" : AcScheduleEngine.INSTANCE.repeatLabel(acItem);
            String str3 = z ? null : "删除";
            if (z) {
                str = str3;
                function7 = null;
            } else {
                String str4 = str3;
                function7 = function6;
                str = str4;
            }
            int i3 = i2;
            TitleRow(str2, strRepeatLabel, str, function7, composerStartRestartGroup, 0, 0);
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(2011036919, true, new SchedulePageKt$EditView$1$1(acItem, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(718312032, true, new SchedulePageKt$EditView$1$2(listPointsOf, function3, function1, acItem), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(954481855, true, new SchedulePageKt$EditView$1$3(acItem, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            composerStartRestartGroup.startReplaceGroup(1722154920);
            if (Intrinsics.areEqual(acItem.getAction(), AcScheduleEngine.ACTION_AC_ON)) {
                ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(-1661078084, true, new SchedulePageKt$EditView$1$4(acItem, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            }
            composerStartRestartGroup.endReplaceGroup();
            ButtonKt.m10353ButtoneZJyerg(function5, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0.0f, 0.0f, 0.0f, null, PaddingKt.m1042PaddingValuesYgX7TsA(Dp.m8157constructorimpl(4.0f), Dp.m8157constructorimpl(14.0f)), null, null, ComposableSingletons$SchedulePageKt.INSTANCE.m8610getLambda3$main(), composerStartRestartGroup, ((i3 >> 15) & 14) | 12582960, 6, 892);
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(12.0f)));
            composerStartRestartGroup.startReplaceGroup(1722211872);
            boolean z2 = (i3 & 57344) == 16384;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.byd.lite.ui.ac.SchedulePageKt.16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SchedulePageKt.EditView$lambda$80$lambda$78$lambda$77(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM1050paddingVpY3zN4$default = PaddingKt.m1050paddingVpY3zN4$default(ClickableKt.m319clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) objRememberedValue, 7, null), 0.0f, Dp.m8157constructorimpl(12.0f), 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1050paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4465constructorimpl2 = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4465constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM4465constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM4465constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m4473setimpl(composerM4465constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            m8612Label8V94_ZQ("取消", MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m11032getOnBackgroundVariant0d7_KjU(), 15, false, null, composerStartRestartGroup, 390, 24);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SchedulePageKt.EditView$lambda$81(acItem, z, function1, function3, function0, function2, function4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit EditView$lambda$80$lambda$78$lambda$77(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final void DefaultsView(final RemoteAcDefaults remoteAcDefaults, final Function1<? super RemoteAcDefaults, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1561366648);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(remoteAcDefaults) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1561366648, i2, -1, "com.byd.lite.ui.ac.DefaultsView (SchedulePage.kt:733)");
            }
            Modifier modifierM1051paddingqDBjuR0 = PaddingKt.m1051paddingqDBjuR0(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(14.0f), Dp.m8157constructorimpl(24.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM740spacedBy0680j_4 = Arrangement.INSTANCE.m740spacedBy0680j_4(Dp.m8157constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM740spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1051paddingqDBjuR0);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4465constructorimpl = Updater.m4465constructorimpl(composerStartRestartGroup);
            Updater.m4473setimpl(composerM4465constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4473setimpl(composerM4465constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4465constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4465constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM4465constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4465constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4473setimpl(composerM4465constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TitleRow("远程开空调默认参数", null, null, null, composerStartRestartGroup, 6, 14);
            ComponentsKt.SectionCard(null, ComposableLambdaKt.rememberComposableLambda(1264089449, true, new SchedulePageKt$DefaultsView$1$1(remoteAcDefaults, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.ac.SchedulePageKt.20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SchedulePageKt.DefaultsView$lambda$83(remoteAcDefaults, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
