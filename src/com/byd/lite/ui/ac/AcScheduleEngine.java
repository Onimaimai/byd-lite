package com.byd.lite.ui.ac;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.PowerManager;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.byd.lite.data.CarController;
import com.byd.lite.data.ControlCommand;
import com.byd.lite.data.ControlResult;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AcScheduleEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0007J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001eH\u0002J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u001e\u0010%\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0$H\u0007J\u0014\u0010'\u001a\u00020\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0$J\u0010\u0010(\u001a\u00020)2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0018\u0010*\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020)H\u0007J \u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\rH\u0007J\u0010\u00100\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u00101\u001a\u00020\r2\u0006\u00102\u001a\u000203H\u0002J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\r052\u0006\u00106\u001a\u00020\u001eH\u0002J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020\r0$2\u0006\u00106\u001a\u00020\u001eH\u0007J \u00108\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u00020\u0016H\u0002J\u0016\u0010;\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020\u0016J\u001e\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00160$2\u0006\u00106\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020\u0016H\u0007J\"\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\rH\u0002J\u0018\u0010A\u001a\b\u0012\u0004\u0012\u00020\r0$2\b\u0010B\u001a\u0004\u0018\u00010\u0005H\u0002J$\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0D0$2\b\u0010B\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010E\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J&\u0010F\u001a\u00020\u00182\b\u0010G\u001a\u0004\u0018\u00010H2\b\u0010I\u001a\u0004\u0018\u00010\u001a2\b\u0010J\u001a\u0004\u0018\u00010KH\u0007J0\u0010L\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010=\u001a\u0004\u0018\u00010M2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010QJ\u000e\u0010R\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u001eJ\u000e\u0010S\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/byd/lite/ui/ac/AcScheduleEngine;", "", "<init>", "()V", "TAG", "", "PREF_SCHED", "PREF_DIAG", "PREF_DEFAULTS", "ACTION", "EXTRA_ID", "EXTRA_SLOT", "LEGACY_REQ", "", "REQ_BASE", "ACTION_AC_ON", "ACTION_LOCK", "ACTION_UNLOCK", "span", "min", "fmt", "ms", "", "putDiag", "", "context", "Landroid/content/Context;", "key", "value", "itemFromJson", "Lcom/byd/lite/ui/ac/AcItem;", "o", "Lorg/json/JSONObject;", "itemToJson", "i", "loadAll", "", "saveAll", "items", "newId", "remoteDefaults", "Lcom/byd/lite/ui/ac/RemoteAcDefaults;", "saveRemoteDefaults", "d", "acOnParams", "tempC", "cycleMode", "durationMin", "remoteAcParams", "isoWeekday", "cal", "Ljava/util/Calendar;", "effectiveWeekdays", "", "item", "timePointsOf", "nextTriggerAt", "minuteOfDay", "from", "nextTrigger", "upcoming", "pending", "Landroid/app/PendingIntent;", "id", "slot", "parseIds", "raw", "parseArmed", "Lkotlin/Pair;", "apply", "onReceive", "receiver", "Landroid/content/BroadcastReceiver;", "context0", "intent", "Landroid/content/Intent;", "runItem", "Landroid/content/BroadcastReceiver$PendingResult;", "dryRun", "", "wantId", "(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "repeatLabel", "actionLabel", "action"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcScheduleEngine {
    public static final int $stable = 0;
    public static final String ACTION = "com.byd.lite.action.AC_SCHEDULE";
    public static final String ACTION_AC_ON = "AC_ON";
    public static final String ACTION_LOCK = "LOCK";
    public static final String ACTION_UNLOCK = "UNLOCK";
    public static final String EXTRA_ID = "schedule_id";
    public static final String EXTRA_SLOT = "schedule_slot";
    public static final AcScheduleEngine INSTANCE = new AcScheduleEngine();
    private static final int LEGACY_REQ = 1001;
    public static final String PREF_DEFAULTS = "byd_lite_ac_defaults";
    public static final String PREF_DIAG = "byd_lite_ac_diag";
    public static final String PREF_SCHED = "byd_lite_ac_schedule";
    private static final int REQ_BASE = 2000;
    private static final String TAG = "BYDLite";

    /* JADX INFO: renamed from: com.byd.lite.ui.ac.AcScheduleEngine$runItem$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AcScheduleEngine.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.byd.lite.ui.ac.AcScheduleEngine", f = "AcScheduleEngine.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {516}, m = "runItem", n = {"this", "context", "pending", "wl", "wantId", "completed", "t0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "J$0"})
    static final class C03491 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C03491(Continuation<? super C03491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AcScheduleEngine.this.runItem(null, null, false, 0, this);
        }
    }

    @JvmStatic
    public static final int span(int min) {
        if (min <= 10) {
            return 1;
        }
        if (min <= 15) {
            return 2;
        }
        if (min <= 20) {
            return 3;
        }
        return min <= 25 ? 4 : 5;
    }

    private AcScheduleEngine() {
    }

    private final String fmt(long ms) {
        String str = new SimpleDateFormat("MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(ms));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void putDiag(Context context, String key, String value) {
        try {
            context.getSharedPreferences(PREF_DIAG, 0).edit().putString(key, value).apply();
        } catch (Throwable unused) {
        }
    }

    private final AcItem itemFromJson(JSONObject o) {
        ArrayList arrayListEmptyList;
        JSONArray jSONArrayOptJSONArray;
        AcItem acItem = new AcItem(0, false, null, null, 0, 0, null, 0, 0, 0, null, 2047, null);
        acItem.setId(o.optInt("id", 1));
        acItem.setEnabled(o.optBoolean("enabled", false));
        acItem.setRepeat(o.optString("repeat", "DAILY"));
        try {
            JSONArray jSONArrayOptJSONArray2 = o.optJSONArray("weekdays");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray2 != null) {
                int length = jSONArrayOptJSONArray2.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i)));
                }
            }
            arrayListEmptyList = arrayList;
        } catch (Throwable unused) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        if (arrayListEmptyList.isEmpty()) {
            arrayListEmptyList = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
        }
        acItem.setWeekdays(arrayListEmptyList);
        acItem.setHour(RangesKt.coerceIn(o.optInt("hour", 8), 0, 23));
        acItem.setMinute(RangesKt.coerceIn(o.optInt("minute", 0), 0, 59));
        acItem.setAction(o.optString("action", ACTION_AC_ON));
        acItem.setDurationMin(o.optInt("durationMin", 10));
        acItem.setTempC(RangesKt.coerceIn(o.optInt("tempC", 24), 16, 32));
        acItem.setCycleMode(o.optInt("cycleMode", 2));
        try {
            jSONArrayOptJSONArray = o.optJSONArray("times");
        } catch (Throwable unused2) {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList2 = new ArrayList();
            int length2 = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                int iOptInt = jSONArrayOptJSONArray.optInt(i2, -1);
                if (iOptInt >= 0 && iOptInt < 1440) {
                    arrayList2.add(Integer.valueOf(iOptInt));
                }
            }
            acItem.setTimes(CollectionsKt.sorted(CollectionsKt.distinct(arrayList2)));
        }
        return acItem;
    }

    private final JSONObject itemToJson(AcItem i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", i.getId());
        jSONObject.put("enabled", i.getEnabled());
        jSONObject.put("repeat", i.getRepeat());
        JSONArray jSONArray = new JSONArray();
        Iterator it = CollectionsKt.sorted(i.getWeekdays()).iterator();
        while (it.hasNext()) {
            jSONArray.put(((Number) it.next()).intValue());
        }
        jSONObject.put("weekdays", jSONArray);
        jSONObject.put("hour", i.getHour());
        jSONObject.put("minute", i.getMinute());
        jSONObject.put("action", i.getAction());
        jSONObject.put("durationMin", i.getDurationMin());
        jSONObject.put("tempC", i.getTempC());
        jSONObject.put("cycleMode", i.getCycleMode());
        JSONArray jSONArray2 = new JSONArray();
        Iterator<T> it2 = timePointsOf(i).iterator();
        while (it2.hasNext()) {
            jSONArray2.put(((Number) it2.next()).intValue());
        }
        jSONObject.put("times", jSONArray2);
        return jSONObject;
    }

    @JvmStatic
    public static final synchronized List<AcItem> loadAll(Context context) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_SCHED, 0);
        String string = sharedPreferences.getString("items", null);
        if (string != null) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                ArrayList arrayList2 = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList2.add(INSTANCE.itemFromJson(jSONObjectOptJSONObject));
                    }
                }
                arrayList = arrayList2;
            } catch (Throwable unused) {
                arrayList = new ArrayList();
            }
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        if (sharedPreferences.contains("hour") || sharedPreferences.contains("enabled") || sharedPreferences.contains("durationMin")) {
            AcItem acItem = new AcItem(0, false, null, null, 0, 0, null, 0, 0, 0, null, 2047, null);
            acItem.setId(1);
            acItem.setEnabled(sharedPreferences.getBoolean("enabled", false));
            String string2 = sharedPreferences.getString("repeat", "DAILY");
            if (string2 == null) {
                string2 = "DAILY";
            }
            acItem.setRepeat(string2);
            String string3 = sharedPreferences.getString("weekdays", "1,2,3,4,5,6,7");
            if (string3 == null) {
                string3 = "1,2,3,4,5,6,7";
            }
            List listSplit$default = StringsKt.split$default((CharSequence) string3, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList4 = new ArrayList();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it.next()).toString());
                if (intOrNull != null) {
                    arrayList4.add(intOrNull);
                }
            }
            ArrayList arrayListListOf = arrayList4;
            if (arrayListListOf.isEmpty()) {
                arrayListListOf = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
            }
            acItem.setWeekdays(arrayListListOf);
            acItem.setHour(RangesKt.coerceIn(sharedPreferences.getInt("hour", 8), 0, 23));
            acItem.setMinute(RangesKt.coerceIn(sharedPreferences.getInt("minute", 0), 0, 59));
            acItem.setAction(ACTION_AC_ON);
            acItem.setDurationMin(sharedPreferences.getInt("durationMin", 10));
            acItem.setTempC(RangesKt.coerceIn(sharedPreferences.getInt("tempC", 24), 16, 32));
            acItem.setCycleMode(sharedPreferences.getInt("cycleMode", 2));
            arrayList3.add(acItem);
            saveAll(context, arrayList3);
        }
        return arrayList3;
    }

    @JvmStatic
    public static final synchronized void saveAll(Context context, List<AcItem> items) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            jSONArray.put(INSTANCE.itemToJson((AcItem) it.next()));
        }
        context.getSharedPreferences(PREF_SCHED, 0).edit().putString("items", jSONArray.toString()).apply();
    }

    public final int newId(List<AcItem> items) {
        Integer num;
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator<T> it = items.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((AcItem) it.next()).getId());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((AcItem) it.next()).getId());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        Integer num2 = num;
        return (num2 != null ? num2.intValue() : 0) + 1;
    }

    @JvmStatic
    public static final RemoteAcDefaults remoteDefaults(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_DEFAULTS, 0);
        RemoteAcDefaults remoteAcDefaults = new RemoteAcDefaults(0, 0, 0, 7, null);
        if (sharedPreferences.contains("tempC") || sharedPreferences.contains("durationMin") || sharedPreferences.contains("cycleMode")) {
            remoteAcDefaults.setTempC(RangesKt.coerceIn(sharedPreferences.getInt("tempC", 24), 16, 32));
            remoteAcDefaults.setDurationMin(sharedPreferences.getInt("durationMin", 10));
            remoteAcDefaults.setCycleMode(sharedPreferences.getInt("cycleMode", 2));
            return remoteAcDefaults;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(PREF_SCHED, 0);
        remoteAcDefaults.setTempC(RangesKt.coerceIn(sharedPreferences2.getInt("tempC", 24), 16, 32));
        remoteAcDefaults.setDurationMin(sharedPreferences2.getInt("durationMin", 10));
        remoteAcDefaults.setCycleMode(sharedPreferences2.getInt("cycleMode", 2));
        saveRemoteDefaults(context, remoteAcDefaults);
        return remoteAcDefaults;
    }

    @JvmStatic
    public static final void saveRemoteDefaults(Context context, RemoteAcDefaults d) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(d, "d");
        context.getSharedPreferences(PREF_DEFAULTS, 0).edit().putInt("tempC", RangesKt.coerceIn(d.getTempC(), 16, 32)).putInt("durationMin", d.getDurationMin()).putInt("cycleMode", d.getCycleMode()).apply();
    }

    @JvmStatic
    public static final JSONObject acOnParams(int tempC, int cycleMode, int durationMin) throws JSONException {
        int iCoerceIn = RangesKt.coerceIn(tempC, 16, 32);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tempType", 0);
        jSONObject.put("tempStepType", 1);
        jSONObject.put("mainT", String.valueOf(iCoerceIn));
        jSONObject.put("mainSettingTemp", RangesKt.coerceIn(iCoerceIn - 16, 1, 17));
        jSONObject.put("copilotSettingTemp", 0);
        jSONObject.put("cycleMode", cycleMode);
        jSONObject.put("remoteMode", 4);
        jSONObject.put("timeSpan", span(durationMin));
        jSONObject.put("ventilateStatus", 2);
        return jSONObject;
    }

    @JvmStatic
    public static final JSONObject remoteAcParams(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RemoteAcDefaults remoteAcDefaultsRemoteDefaults = remoteDefaults(context);
        return acOnParams(remoteAcDefaultsRemoteDefaults.getTempC(), remoteAcDefaultsRemoteDefaults.getCycleMode(), remoteAcDefaultsRemoteDefaults.getDurationMin());
    }

    private final int isoWeekday(Calendar cal) {
        int i = cal.get(7);
        if (i == 1) {
            return 7;
        }
        return i - 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
    
        if (r9.equals("DAILY") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
    
        if (r9.equals("ONCE") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0094, code lost:
    
        return kotlin.collections.SetsKt.setOf((java.lang.Object[]) new java.lang.Integer[]{1, 2, 3, 4, 5, 6, 7});
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Set<java.lang.Integer> effectiveWeekdays(com.byd.lite.ui.ac.AcItem r10) {
        /*
            r9 = this;
            java.lang.String r9 = r10.getRepeat()
            int r0 = r9.hashCode()
            r1 = 7
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            r1 = 6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            r1 = 5
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            r1 = 4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r1 = 3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            r1 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r1 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            switch(r0) {
                case 2430593: goto L83;
                case 64808441: goto L7a;
                case 160654923: goto L68;
                case 160696556: goto L56;
                case 1999208305: goto L2f;
                default: goto L2e;
            }
        L2e:
            goto L95
        L2f:
            java.lang.String r0 = "CUSTOM"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L38
            goto L95
        L38:
            java.util.List r9 = r10.getWeekdays()
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L4b
            java.lang.Integer[] r9 = new java.lang.Integer[]{r2, r3, r4, r5, r6, r7, r8}
            java.util.Set r9 = kotlin.collections.SetsKt.setOf(r9)
            return r9
        L4b:
            java.util.List r9 = r10.getWeekdays()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Set r9 = kotlin.collections.CollectionsKt.toSet(r9)
            return r9
        L56:
            java.lang.String r10 = "WEEKENDS"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L5f
            goto L95
        L5f:
            java.lang.Integer[] r9 = new java.lang.Integer[]{r7, r8}
            java.util.Set r9 = kotlin.collections.SetsKt.setOf(r9)
            return r9
        L68:
            java.lang.String r10 = "WEEKDAYS"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L71
            goto L95
        L71:
            java.lang.Integer[] r9 = new java.lang.Integer[]{r2, r3, r4, r5, r6}
            java.util.Set r9 = kotlin.collections.SetsKt.setOf(r9)
            return r9
        L7a:
            java.lang.String r10 = "DAILY"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L8c
            goto L95
        L83:
            java.lang.String r10 = "ONCE"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L8c
            goto L95
        L8c:
            java.lang.Integer[] r9 = new java.lang.Integer[]{r2, r3, r4, r5, r6, r7, r8}
            java.util.Set r9 = kotlin.collections.SetsKt.setOf(r9)
            return r9
        L95:
            java.lang.Integer[] r9 = new java.lang.Integer[]{r2, r3, r4, r5, r6, r7, r8}
            java.util.Set r9 = kotlin.collections.SetsKt.setOf(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byd.lite.ui.ac.AcScheduleEngine.effectiveWeekdays(com.byd.lite.ui.ac.AcItem):java.util.Set");
    }

    @JvmStatic
    public static final List<Integer> timePointsOf(AcItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<Integer> times = item.getTimes();
        ArrayList arrayList = new ArrayList();
        for (Object obj : times) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue < 1440) {
                arrayList.add(obj);
            }
        }
        List<Integer> listSorted = CollectionsKt.sorted(CollectionsKt.distinct(arrayList));
        return !listSorted.isEmpty() ? listSorted : CollectionsKt.listOf(Integer.valueOf((RangesKt.coerceIn(item.getHour(), 0, 23) * 60) + RangesKt.coerceIn(item.getMinute(), 0, 59)));
    }

    private final long nextTriggerAt(AcItem item, int minuteOfDay, long from) {
        Set<Integer> setEffectiveWeekdays = effectiveWeekdays(item);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(from);
        calendar.set(11, minuteOfDay / 60);
        calendar.set(12, minuteOfDay % 60);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= from) {
            calendar.add(6, 1);
        }
        for (int i = 0; i < 8; i++) {
            Intrinsics.checkNotNull(calendar);
            if (setEffectiveWeekdays.contains(Integer.valueOf(isoWeekday(calendar)))) {
                return calendar.getTimeInMillis();
            }
            calendar.add(6, 1);
        }
        return calendar.getTimeInMillis();
    }

    public final long nextTrigger(AcItem item, long from) {
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<Integer> it = timePointsOf(item).iterator();
        long j = Long.MAX_VALUE;
        while (it.hasNext()) {
            long jNextTriggerAt = nextTriggerAt(item, it.next().intValue(), from);
            if (jNextTriggerAt < j) {
                j = jNextTriggerAt;
            }
        }
        return j == Long.MAX_VALUE ? from : j;
    }

    @JvmStatic
    public static final List<Long> upcoming(AcItem item, long from) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<Integer> listTimePointsOf = timePointsOf(item);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTimePointsOf, 10));
        Iterator<T> it = listTimePointsOf.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(INSTANCE.nextTriggerAt(item, ((Number) it.next()).intValue(), from)));
        }
        return CollectionsKt.sorted(arrayList);
    }

    private final PendingIntent pending(Context context, int id, int slot) {
        Intent intent = new Intent(context, (Class<?>) AcScheduleReceiver.class);
        intent.setAction("com.byd.lite.action.AC_SCHEDULE");
        intent.putExtra(EXTRA_ID, id);
        intent.putExtra(EXTRA_SLOT, slot);
        try {
            return PendingIntent.getBroadcast(context, (id * 16) + REQ_BASE + slot, intent, 201326592);
        } catch (Throwable unused) {
            return null;
        }
    }

    private final List<Integer> parseIds(String raw) {
        List listSplit$default;
        if (raw == null || (listSplit$default = StringsKt.split$default((CharSequence) raw, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it.next()).toString());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        return arrayList;
    }

    private final List<Pair<Integer, Integer>> parseArmed(String raw) {
        List listSplit$default;
        Integer intOrNull;
        if (raw == null || (listSplit$default = StringsKt.split$default((CharSequence) raw, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            String string = StringsKt.trim((CharSequence) it.next()).toString();
            Pair pair = null;
            if (string.length() != 0) {
                List listSplit$default2 = StringsKt.split$default((CharSequence) string, new String[]{":"}, false, 0, 6, (Object) null);
                int iIntValue = 0;
                Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default2.get(0));
                if (intOrNull2 != null) {
                    intOrNull2.intValue();
                    String str = (String) CollectionsKt.getOrNull(listSplit$default2, 1);
                    if (str != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                        iIntValue = intOrNull.intValue();
                    }
                    pair = TuplesKt.to(intOrNull2, Integer.valueOf(iIntValue));
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final synchronized void apply(Context context) {
        int i;
        Context context2 = context;
        synchronized (AcScheduleEngine.class) {
            try {
                Intrinsics.checkNotNullParameter(context2, "context");
                try {
                    int i2 = 0;
                    SharedPreferences sharedPreferences = context2.getSharedPreferences(PREF_SCHED, 0);
                    Object systemService = context2.getSystemService(NotificationCompat.CATEGORY_ALARM);
                    AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
                    if (alarmManager == null) {
                        return;
                    }
                    try {
                        Intent action = new Intent(context2, (Class<?>) AcScheduleReceiver.class).setAction("com.byd.lite.action.AC_SCHEDULE");
                        Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
                        alarmManager.cancel(PendingIntent.getBroadcast(context2, 1001, action, 201326592));
                    } catch (Throwable unused) {
                    }
                    Iterator<T> it = INSTANCE.parseArmed(sharedPreferences.getString("armed_ids", "")).iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        try {
                            PendingIntent pendingIntentPending = INSTANCE.pending(context2, ((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
                            if (pendingIntentPending != null) {
                                alarmManager.cancel(pendingIntentPending);
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                    List<AcItem> listLoadAll = loadAll(context2);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    for (AcItem acItem : listLoadAll) {
                        if (acItem.getEnabled()) {
                            Iterator<T> it2 = timePointsOf(acItem).iterator();
                            int i3 = i2;
                            while (it2.hasNext()) {
                                int i4 = i3 + 1;
                                int iIntValue = ((Number) it2.next()).intValue();
                                if (i3 >= 16) {
                                    break;
                                }
                                AcScheduleEngine acScheduleEngine = INSTANCE;
                                PendingIntent pendingIntentPending2 = acScheduleEngine.pending(context2, acItem.getId(), i3);
                                if (pendingIntentPending2 == null) {
                                    i = i2;
                                } else {
                                    long jNextTriggerAt = acScheduleEngine.nextTriggerAt(acItem, iIntValue, jCurrentTimeMillis);
                                    try {
                                        if (alarmManager.canScheduleExactAlarms()) {
                                            alarmManager.setExactAndAllowWhileIdle(i2, jNextTriggerAt, pendingIntentPending2);
                                        } else {
                                            alarmManager.setAndAllowWhileIdle(i2, jNextTriggerAt, pendingIntentPending2);
                                        }
                                        try {
                                            Boolean.valueOf(arrayList.add(acItem.getId() + ":" + i3));
                                            i = 0;
                                        } catch (Throwable unused3) {
                                            i = 0;
                                            try {
                                                alarmManager.set(i, jNextTriggerAt, pendingIntentPending2);
                                                Boolean.valueOf(arrayList.add(acItem.getId() + ":" + i3));
                                            } catch (Throwable unused4) {
                                                Unit unit = Unit.INSTANCE;
                                            }
                                        }
                                    } catch (Throwable unused5) {
                                        i = i2;
                                    }
                                }
                                i2 = i;
                                i3 = i4;
                                context2 = context;
                            }
                        }
                        context2 = context;
                    }
                    sharedPreferences.edit().putString("armed_ids", CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null)).apply();
                } catch (Throwable th) {
                    Log.w(TAG, "ac schedule apply failed", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JvmStatic
    public static final void onReceive(BroadcastReceiver receiver, Context context0, Intent intent) {
        Context applicationContext;
        boolean z;
        boolean booleanExtra;
        BroadcastReceiver.PendingResult pendingResult;
        BroadcastReceiver.PendingResult pendingResultGoAsync;
        if (context0 == null || (applicationContext = context0.getApplicationContext()) == null) {
            return;
        }
        if (intent != null) {
            try {
                booleanExtra = intent.getBooleanExtra("dry_run", false);
            } catch (Throwable unused) {
                z = false;
            }
        } else {
            booleanExtra = false;
        }
        z = booleanExtra;
        int intExtra = -1;
        if (intent != null) {
            try {
                intExtra = intent.getIntExtra(EXTRA_ID, -1);
            } catch (Throwable unused2) {
            }
        }
        int i = intExtra;
        if (receiver != null) {
            try {
                pendingResultGoAsync = receiver.goAsync();
            } catch (Throwable unused3) {
                pendingResult = null;
            }
        } else {
            pendingResultGoAsync = null;
        }
        pendingResult = pendingResultGoAsync;
        long jCurrentTimeMillis = System.currentTimeMillis();
        AcScheduleEngine acScheduleEngine = INSTANCE;
        Log.w(TAG, "ac schedule fired " + acScheduleEngine.fmt(jCurrentTimeMillis) + " id=" + i);
        try {
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(PREF_DIAG, 0);
            sharedPreferences.edit().putInt("run_count", sharedPreferences.getInt("run_count", 0) + 1).putLong("last_trigger_ms", jCurrentTimeMillis).putString("last_trigger_at", acScheduleEngine.fmt(jCurrentTimeMillis)).remove("last_error").remove("last_result").remove("last_result_at").remove("last_params").remove("last_finish_at").apply();
        } catch (Throwable unused4) {
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())), null, null, new AnonymousClass1(applicationContext, pendingResult, z, i, null), 3, null);
    }

    /* JADX INFO: renamed from: com.byd.lite.ui.ac.AcScheduleEngine$onReceive$1, reason: invalid class name */
    /* JADX INFO: compiled from: AcScheduleEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.byd.lite.ui.ac.AcScheduleEngine$onReceive$1", f = "AcScheduleEngine.kt", i = {}, l = {435}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $dryRun;
        final /* synthetic */ BroadcastReceiver.PendingResult $pending;
        final /* synthetic */ int $wantId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, BroadcastReceiver.PendingResult pendingResult, boolean z, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$pending = pendingResult;
            this.$dryRun = z;
            this.$wantId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$pending, this.$dryRun, this.$wantId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (AcScheduleEngine.INSTANCE.runItem(this.$context, this.$pending, this.$dryRun, this.$wantId, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:194:0x0454  */
    /* JADX WARN: Code duplicated, block: B:203:0x0484 A[Catch: all -> 0x040b, TRY_ENTER, TRY_LEAVE, TryCatch #30 {all -> 0x040b, blocks: (B:180:0x0406, B:192:0x044e, B:197:0x045e, B:203:0x0484, B:186:0x0415), top: B:498:0x0404 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x04a9 A[Catch: all -> 0x0549, TryCatch #29 {all -> 0x0549, blocks: (B:205:0x0498, B:206:0x04a3, B:208:0x04a9, B:212:0x04b9, B:214:0x04bd, B:215:0x04c4, B:217:0x04ca, B:220:0x04d9, B:222:0x04df, B:224:0x04e9, B:226:0x04ef, B:227:0x0502, B:229:0x0508, B:231:0x051a, B:232:0x0538, B:233:0x053e, B:234:0x0543), top: B:496:0x0498 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x04bd A[Catch: all -> 0x0549, TryCatch #29 {all -> 0x0549, blocks: (B:205:0x0498, B:206:0x04a3, B:208:0x04a9, B:212:0x04b9, B:214:0x04bd, B:215:0x04c4, B:217:0x04ca, B:220:0x04d9, B:222:0x04df, B:224:0x04e9, B:226:0x04ef, B:227:0x0502, B:229:0x0508, B:231:0x051a, B:232:0x0538, B:233:0x053e, B:234:0x0543), top: B:496:0x0498 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x04ca A[Catch: all -> 0x0549, TryCatch #29 {all -> 0x0549, blocks: (B:205:0x0498, B:206:0x04a3, B:208:0x04a9, B:212:0x04b9, B:214:0x04bd, B:215:0x04c4, B:217:0x04ca, B:220:0x04d9, B:222:0x04df, B:224:0x04e9, B:226:0x04ef, B:227:0x0502, B:229:0x0508, B:231:0x051a, B:232:0x0538, B:233:0x053e, B:234:0x0543), top: B:496:0x0498 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0508 A[Catch: all -> 0x0549, TryCatch #29 {all -> 0x0549, blocks: (B:205:0x0498, B:206:0x04a3, B:208:0x04a9, B:212:0x04b9, B:214:0x04bd, B:215:0x04c4, B:217:0x04ca, B:220:0x04d9, B:222:0x04df, B:224:0x04e9, B:226:0x04ef, B:227:0x0502, B:229:0x0508, B:231:0x051a, B:232:0x0538, B:233:0x053e, B:234:0x0543), top: B:496:0x0498 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x051a A[Catch: all -> 0x0549, TryCatch #29 {all -> 0x0549, blocks: (B:205:0x0498, B:206:0x04a3, B:208:0x04a9, B:212:0x04b9, B:214:0x04bd, B:215:0x04c4, B:217:0x04ca, B:220:0x04d9, B:222:0x04df, B:224:0x04e9, B:226:0x04ef, B:227:0x0502, B:229:0x0508, B:231:0x051a, B:232:0x0538, B:233:0x053e, B:234:0x0543), top: B:496:0x0498 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0570  */
    /* JADX WARN: Code duplicated, block: B:258:0x059a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:259:0x059b  */
    /* JADX WARN: Code duplicated, block: B:265:0x05b2 A[Catch: all -> 0x05be, TryCatch #22 {all -> 0x05be, blocks: (B:263:0x05ac, B:265:0x05b2, B:273:0x05c6), top: B:482:0x05ac }] */
    /* JADX WARN: Code duplicated, block: B:271:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:273:0x05c6 A[Catch: all -> 0x05be, TRY_LEAVE, TryCatch #22 {all -> 0x05be, blocks: (B:263:0x05ac, B:265:0x05b2, B:273:0x05c6), top: B:482:0x05ac }] */
    /* JADX WARN: Code duplicated, block: B:282:0x062f A[Catch: all -> 0x06cf, TryCatch #33 {all -> 0x06cf, blocks: (B:279:0x061e, B:280:0x0629, B:282:0x062f, B:286:0x063f, B:288:0x0643, B:289:0x064a, B:291:0x0650, B:294:0x065f, B:296:0x0665, B:298:0x066f, B:300:0x0675, B:301:0x0688, B:303:0x068e, B:305:0x06a0, B:306:0x06be, B:307:0x06c4, B:308:0x06c9), top: B:504:0x061e }] */
    /* JADX WARN: Code duplicated, block: B:288:0x0643 A[Catch: all -> 0x06cf, TryCatch #33 {all -> 0x06cf, blocks: (B:279:0x061e, B:280:0x0629, B:282:0x062f, B:286:0x063f, B:288:0x0643, B:289:0x064a, B:291:0x0650, B:294:0x065f, B:296:0x0665, B:298:0x066f, B:300:0x0675, B:301:0x0688, B:303:0x068e, B:305:0x06a0, B:306:0x06be, B:307:0x06c4, B:308:0x06c9), top: B:504:0x061e }] */
    /* JADX WARN: Code duplicated, block: B:291:0x0650 A[Catch: all -> 0x06cf, TryCatch #33 {all -> 0x06cf, blocks: (B:279:0x061e, B:280:0x0629, B:282:0x062f, B:286:0x063f, B:288:0x0643, B:289:0x064a, B:291:0x0650, B:294:0x065f, B:296:0x0665, B:298:0x066f, B:300:0x0675, B:301:0x0688, B:303:0x068e, B:305:0x06a0, B:306:0x06be, B:307:0x06c4, B:308:0x06c9), top: B:504:0x061e }] */
    /* JADX WARN: Code duplicated, block: B:296:0x0665 A[Catch: all -> 0x06cf, TryCatch #33 {all -> 0x06cf, blocks: (B:279:0x061e, B:280:0x0629, B:282:0x062f, B:286:0x063f, B:288:0x0643, B:289:0x064a, B:291:0x0650, B:294:0x065f, B:296:0x0665, B:298:0x066f, B:300:0x0675, B:301:0x0688, B:303:0x068e, B:305:0x06a0, B:306:0x06be, B:307:0x06c4, B:308:0x06c9), top: B:504:0x061e }] */
    /* JADX WARN: Code duplicated, block: B:303:0x068e A[Catch: all -> 0x06cf, TryCatch #33 {all -> 0x06cf, blocks: (B:279:0x061e, B:280:0x0629, B:282:0x062f, B:286:0x063f, B:288:0x0643, B:289:0x064a, B:291:0x0650, B:294:0x065f, B:296:0x0665, B:298:0x066f, B:300:0x0675, B:301:0x0688, B:303:0x068e, B:305:0x06a0, B:306:0x06be, B:307:0x06c4, B:308:0x06c9), top: B:504:0x061e }] */
    /* JADX WARN: Code duplicated, block: B:305:0x06a0 A[Catch: all -> 0x06cf, TryCatch #33 {all -> 0x06cf, blocks: (B:279:0x061e, B:280:0x0629, B:282:0x062f, B:286:0x063f, B:288:0x0643, B:289:0x064a, B:291:0x0650, B:294:0x065f, B:296:0x0665, B:298:0x066f, B:300:0x0675, B:301:0x0688, B:303:0x068e, B:305:0x06a0, B:306:0x06be, B:307:0x06c4, B:308:0x06c9), top: B:504:0x061e }] */
    /* JADX WARN: Code duplicated, block: B:318:0x06ec A[Catch: all -> 0x06f3, TRY_ENTER, TryCatch #14 {all -> 0x06f3, blocks: (B:318:0x06ec, B:319:0x06ef, B:388:0x0838), top: B:466:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:352:0x077d A[Catch: all -> 0x081d, TryCatch #40 {all -> 0x081d, blocks: (B:349:0x076c, B:350:0x0777, B:352:0x077d, B:356:0x078d, B:358:0x0791, B:359:0x0798, B:361:0x079e, B:364:0x07ad, B:366:0x07b3, B:368:0x07bd, B:370:0x07c3, B:371:0x07d6, B:373:0x07dc, B:375:0x07ee, B:376:0x080c, B:377:0x0812, B:378:0x0817), top: B:518:0x076c }] */
    /* JADX WARN: Code duplicated, block: B:358:0x0791 A[Catch: all -> 0x081d, TryCatch #40 {all -> 0x081d, blocks: (B:349:0x076c, B:350:0x0777, B:352:0x077d, B:356:0x078d, B:358:0x0791, B:359:0x0798, B:361:0x079e, B:364:0x07ad, B:366:0x07b3, B:368:0x07bd, B:370:0x07c3, B:371:0x07d6, B:373:0x07dc, B:375:0x07ee, B:376:0x080c, B:377:0x0812, B:378:0x0817), top: B:518:0x076c }] */
    /* JADX WARN: Code duplicated, block: B:361:0x079e A[Catch: all -> 0x081d, TryCatch #40 {all -> 0x081d, blocks: (B:349:0x076c, B:350:0x0777, B:352:0x077d, B:356:0x078d, B:358:0x0791, B:359:0x0798, B:361:0x079e, B:364:0x07ad, B:366:0x07b3, B:368:0x07bd, B:370:0x07c3, B:371:0x07d6, B:373:0x07dc, B:375:0x07ee, B:376:0x080c, B:377:0x0812, B:378:0x0817), top: B:518:0x076c }] */
    /* JADX WARN: Code duplicated, block: B:366:0x07b3 A[Catch: all -> 0x081d, TryCatch #40 {all -> 0x081d, blocks: (B:349:0x076c, B:350:0x0777, B:352:0x077d, B:356:0x078d, B:358:0x0791, B:359:0x0798, B:361:0x079e, B:364:0x07ad, B:366:0x07b3, B:368:0x07bd, B:370:0x07c3, B:371:0x07d6, B:373:0x07dc, B:375:0x07ee, B:376:0x080c, B:377:0x0812, B:378:0x0817), top: B:518:0x076c }] */
    /* JADX WARN: Code duplicated, block: B:373:0x07dc A[Catch: all -> 0x081d, TryCatch #40 {all -> 0x081d, blocks: (B:349:0x076c, B:350:0x0777, B:352:0x077d, B:356:0x078d, B:358:0x0791, B:359:0x0798, B:361:0x079e, B:364:0x07ad, B:366:0x07b3, B:368:0x07bd, B:370:0x07c3, B:371:0x07d6, B:373:0x07dc, B:375:0x07ee, B:376:0x080c, B:377:0x0812, B:378:0x0817), top: B:518:0x076c }] */
    /* JADX WARN: Code duplicated, block: B:375:0x07ee A[Catch: all -> 0x081d, TryCatch #40 {all -> 0x081d, blocks: (B:349:0x076c, B:350:0x0777, B:352:0x077d, B:356:0x078d, B:358:0x0791, B:359:0x0798, B:361:0x079e, B:364:0x07ad, B:366:0x07b3, B:368:0x07bd, B:370:0x07c3, B:371:0x07d6, B:373:0x07dc, B:375:0x07ee, B:376:0x080c, B:377:0x0812, B:378:0x0817), top: B:518:0x076c }] */
    /* JADX WARN: Code duplicated, block: B:388:0x0838 A[Catch: all -> 0x06f3, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x06f3, blocks: (B:318:0x06ec, B:319:0x06ef, B:388:0x0838), top: B:466:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:438:0x055a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x06e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x0564 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x082e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x05ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x0906 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:0x0910 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:518:0x076c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:521:0x078b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:524:0x07ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:? A[LOOP:1: B:359:0x0798->B:525:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:528:0x080c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:538:0x063d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x065d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:543:? A[LOOP:7: B:289:0x064a->B:543:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:546:0x06be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:0x04b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:0x04d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:566:? A[LOOP:15: B:215:0x04c4->B:566:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x0538 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object runItem(Context context, BroadcastReceiver.PendingResult pendingResult, boolean z, int i, Continuation<? super Unit> continuation) {
        C03491 c03491;
        Object obj;
        PowerManager.WakeLock wakeLock;
        Object obj2;
        String str;
        String str2;
        int i2;
        PowerManager.WakeLock wakeLock2;
        Object next;
        Object next2;
        String strValueOf;
        String value;
        ControlCommand controlCommand;
        JSONObject jSONObjectAcOnParams;
        String str3;
        String string;
        String str4;
        String str5;
        long jCurrentTimeMillis;
        Object obj3;
        List<AcItem> listLoadAll;
        Iterator<T> it;
        Object next3;
        AcItem acItem;
        ArrayList arrayList;
        String string2;
        Object next4;
        Object next5;
        Object next6;
        List<AcItem> listLoadAll2;
        Iterator<T> it2;
        Object next7;
        AcItem acItem2;
        ArrayList arrayList2;
        ControlResult controlResult;
        long jCurrentTimeMillis2;
        String str6;
        Class<?> cls;
        String simpleName;
        String str7;
        BroadcastReceiver.PendingResult pendingResult2;
        List<AcItem> listLoadAll3;
        Iterator<T> it3;
        Object next8;
        AcItem acItem3;
        ArrayList arrayList3;
        String string3;
        AcScheduleEngine acScheduleEngine = this;
        Context context2 = context;
        int i3 = i;
        if (continuation instanceof C03491) {
            c03491 = (C03491) continuation;
            if ((c03491.label & Integer.MIN_VALUE) != 0) {
                c03491.label -= Integer.MIN_VALUE;
            } else {
                c03491 = acScheduleEngine.new C03491(continuation);
            }
        } else {
            c03491 = acScheduleEngine.new C03491(continuation);
        }
        Object objSend = c03491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c03491.label;
        Object obj4 = null;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(objSend);
                try {
                    try {
                        Object systemService = context2.getSystemService("power");
                        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                        PowerManager.WakeLock wakeLockNewWakeLock = powerManager != null ? powerManager.newWakeLock(1, "bydlite:ac_schedule") : null;
                        if (wakeLockNewWakeLock != null) {
                            obj = coroutine_suspended;
                            try {
                                wakeLockNewWakeLock.acquire(180000L);
                                Unit unit = Unit.INSTANCE;
                            } catch (Throwable unused) {
                                wakeLock = wakeLockNewWakeLock;
                                try {
                                    Unit unit2 = Unit.INSTANCE;
                                } catch (Throwable th) {
                                    th = th;
                                    i3 = i3;
                                    obj2 = "ONCE";
                                    str = "last_finish_at";
                                    str2 = "ac schedule rearm failed";
                                    i2 = 0;
                                    acScheduleEngine = this;
                                    pendingResult = pendingResult;
                                    wakeLock2 = wakeLock;
                                }
                            }
                        } else {
                            obj = coroutine_suspended;
                        }
                        wakeLock = wakeLockNewWakeLock;
                        if (wakeLock2 != null) {
                            wakeLock2.release();
                            Unit unit3 = Unit.INSTANCE;
                        }
                    } catch (Throwable unused2) {
                        obj = coroutine_suspended;
                        wakeLock = null;
                    }
                    List<AcItem> listLoadAll4 = loadAll(context2);
                    Iterator<T> it4 = listLoadAll4.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        }
                        try {
                            next = it4.next();
                        } catch (Throwable th2) {
                            th = th2;
                            i3 = i3;
                            wakeLock2 = wakeLock;
                            obj2 = "ONCE";
                            str = "last_finish_at";
                            str2 = "ac schedule rearm failed";
                            i2 = 0;
                            Log.w(TAG, "ac schedule exception", th);
                            acScheduleEngine.putDiag(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                            if (i2 != 0) {
                                listLoadAll2 = loadAll(context2);
                                it2 = listLoadAll2.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next7 = null;
                                        break;
                                    }
                                    next7 = it2.next();
                                } while (((AcItem) next7).getId() != i3);
                                acItem2 = (AcItem) next7;
                                if (acItem2 == null) {
                                    for (Object obj5 : listLoadAll2) {
                                        if (((AcItem) obj5).getEnabled()) {
                                            obj4 = obj5;
                                            break;
                                        }
                                    }
                                    acItem2 = (AcItem) obj4;
                                }
                                if (acItem2 != null) {
                                    List<AcItem> list = listLoadAll2;
                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                    for (AcItem acItemCopy$default : list) {
                                        if (acItemCopy$default.getId() == acItem2.getId()) {
                                            acItemCopy$default = AcItem.copy$default(acItemCopy$default, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                        }
                                        arrayList2.add(acItemCopy$default);
                                    }
                                    saveAll(context2, arrayList2);
                                }
                            }
                            apply(context2);
                            Unit unit4 = Unit.INSTANCE;
                            acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                            if (pendingResult != null) {
                                pendingResult.finish();
                                Unit unit5 = Unit.INSTANCE;
                            }
                            if (wakeLock2 != null) {
                                wakeLock2.release();
                                Unit unit6 = Unit.INSTANCE;
                            }
                            return Unit.INSTANCE;
                        }
                    } while (((AcItem) next).getId() != i3);
                    AcItem acItem4 = (AcItem) next;
                    if (acItem4 == null) {
                        Iterator<T> it5 = listLoadAll4.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next5 = null;
                                break;
                            }
                            next5 = it5.next();
                        } while (!((AcItem) next5).getEnabled());
                        acItem4 = (AcItem) next5;
                    }
                    if (acItem4 == null) {
                        acScheduleEngine.putDiag(context2, "last_result", "skipped: no schedule");
                        acScheduleEngine.putDiag(context2, "last_plan", "id=" + i3 + " not found");
                        try {
                            Unit unit7 = Unit.INSTANCE;
                            try {
                                List<AcItem> listLoadAll5 = loadAll(context2);
                                Iterator<T> it6 = listLoadAll5.iterator();
                                do {
                                    if (!it6.hasNext()) {
                                        next4 = null;
                                        break;
                                    }
                                    next4 = it6.next();
                                } while (((AcItem) next4).getId() != i3);
                                AcItem acItem5 = (AcItem) next4;
                                if (acItem5 == null) {
                                    for (Object obj6 : listLoadAll5) {
                                        if (((AcItem) obj6).getEnabled()) {
                                            obj4 = obj6;
                                            break;
                                        }
                                    }
                                    acItem5 = (AcItem) obj4;
                                }
                                if (acItem5 != null && Intrinsics.areEqual(acItem5.getRepeat(), "ONCE") && acItem5.getEnabled()) {
                                    List<AcItem> list2 = listLoadAll5;
                                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                    for (AcItem acItemCopy$default2 : list2) {
                                        if (acItemCopy$default2.getId() == acItem5.getId()) {
                                            acItemCopy$default2 = AcItem.copy$default(acItemCopy$default2, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                        }
                                        arrayList4.add(acItemCopy$default2);
                                    }
                                    saveAll(context2, arrayList4);
                                }
                                apply(context2);
                                Unit unit8 = Unit.INSTANCE;
                            } catch (Throwable th3) {
                                Log.w(TAG, "ac schedule rearm failed", th3);
                            }
                            acScheduleEngine.putDiag(context2, "last_finish_at", acScheduleEngine.fmt(System.currentTimeMillis()));
                            if (pendingResult != null) {
                                try {
                                    pendingResult.finish();
                                    Unit unit9 = Unit.INSTANCE;
                                } catch (Throwable unused3) {
                                    Unit unit10 = Unit.INSTANCE;
                                }
                            }
                            if (wakeLock != null) {
                                try {
                                    wakeLock.release();
                                    Unit unit11 = Unit.INSTANCE;
                                } catch (Throwable unused4) {
                                    Unit unit12 = Unit.INSTANCE;
                                }
                            }
                            return unit7;
                        } catch (Throwable th4) {
                            th = th4;
                            i3 = i3;
                            wakeLock2 = wakeLock;
                            obj2 = "ONCE";
                            str = "last_finish_at";
                            str2 = "ac schedule rearm failed";
                        }
                    } else {
                        wakeLock2 = wakeLock;
                        try {
                            C03491 c03492 = c03491;
                            try {
                                try {
                                    try {
                                        try {
                                            String str8 = "id=" + acItem4.getId() + " enabled=" + acItem4.getEnabled() + " action=" + acItem4.getAction() + " time=" + acItem4.getHour() + ":" + acItem4.getMinute() + " repeat=" + acItem4.getRepeat() + " dur=" + acItem4.getDurationMin() + " temp=" + acItem4.getTempC() + "C cycle=" + acItem4.getCycleMode();
                                            acScheduleEngine.putDiag(context2, "last_plan", str8);
                                            acScheduleEngine.putDiag(context2, "last_item_id", String.valueOf(acItem4.getId()));
                                            acScheduleEngine.putDiag(context2, "last_action", acItem4.getAction());
                                            Log.w(TAG, "ac schedule plan " + str8);
                                            if (acItem4.getEnabled()) {
                                                i3 = i;
                                                str = "last_finish_at";
                                                str2 = "ac schedule rearm failed";
                                                obj2 = "ONCE";
                                                try {
                                                    CarController.INSTANCE.ensureInit(context2);
                                                    try {
                                                        strValueOf = String.valueOf(CarController.INSTANCE.getBusy().getValue().booleanValue());
                                                    } catch (Throwable unused5) {
                                                        strValueOf = "?";
                                                    }
                                                    acScheduleEngine.putDiag(context2, "last_busy_before", strValueOf);
                                                    try {
                                                        value = CarController.INSTANCE.getStatus().getValue();
                                                    } catch (Throwable unused6) {
                                                        value = "";
                                                    }
                                                    acScheduleEngine.putDiag(context2, "last_pre_status", value);
                                                    String action = acItem4.getAction();
                                                    try {
                                                        if (Intrinsics.areEqual(action, ACTION_LOCK)) {
                                                            controlCommand = ControlCommand.LOCK;
                                                        } else {
                                                            if (Intrinsics.areEqual(action, ACTION_UNLOCK)) {
                                                                controlCommand = ControlCommand.UNLOCK;
                                                            } else {
                                                                controlCommand = ControlCommand.AC_ON;
                                                                jSONObjectAcOnParams = acOnParams(acItem4.getTempC(), acItem4.getCycleMode(), acItem4.getDurationMin());
                                                            }
                                                            acScheduleEngine.putDiag(context2, "last_duration_min", String.valueOf(acItem4.getDurationMin()));
                                                            acScheduleEngine.putDiag(context2, "last_time_span", String.valueOf(span(acItem4.getDurationMin())));
                                                            str3 = "{}";
                                                            if (jSONObjectAcOnParams != null || (string = jSONObjectAcOnParams.toString()) == null) {
                                                                string = "{}";
                                                            }
                                                            acScheduleEngine.putDiag(context2, "last_params", string);
                                                            String action2 = acItem4.getAction();
                                                            if (jSONObjectAcOnParams != null && (string2 = jSONObjectAcOnParams.toString()) != null) {
                                                                str3 = string2;
                                                            }
                                                            StringBuilder sb = new StringBuilder();
                                                            sb.append("ac schedule send ");
                                                            sb.append(action2);
                                                            str4 = " ";
                                                            sb.append(str4);
                                                            sb.append(str3);
                                                            Log.w(TAG, sb.toString());
                                                            if (z) {
                                                                acScheduleEngine.putDiag(context2, "last_result_at", acScheduleEngine.fmt(System.currentTimeMillis()));
                                                                acScheduleEngine.putDiag(context2, "last_result", "dry_run: skipped send");
                                                                try {
                                                                    Unit unit13 = Unit.INSTANCE;
                                                                    try {
                                                                        listLoadAll = loadAll(context2);
                                                                        it = listLoadAll.iterator();
                                                                        do {
                                                                            if (it.hasNext()) {
                                                                                next3 = null;
                                                                                break;
                                                                            }
                                                                            next3 = it.next();
                                                                        } while (((AcItem) next3).getId() != i3);
                                                                        acItem = (AcItem) next3;
                                                                        if (acItem == null) {
                                                                            for (Object obj7 : listLoadAll) {
                                                                                if (((AcItem) obj7).getEnabled()) {
                                                                                    obj4 = obj7;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            acItem = (AcItem) obj4;
                                                                        }
                                                                        if (acItem != null && Intrinsics.areEqual(acItem.getRepeat(), obj2) && acItem.getEnabled()) {
                                                                            List<AcItem> list3 = listLoadAll;
                                                                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                                                                            for (AcItem acItemCopy$default3 : list3) {
                                                                                if (acItemCopy$default3.getId() == acItem.getId()) {
                                                                                    acItemCopy$default3 = AcItem.copy$default(acItemCopy$default3, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                                                }
                                                                                arrayList.add(acItemCopy$default3);
                                                                            }
                                                                            saveAll(context2, arrayList);
                                                                        }
                                                                        apply(context2);
                                                                        Unit unit14 = Unit.INSTANCE;
                                                                    } catch (Throwable th5) {
                                                                        Log.w(TAG, str2, th5);
                                                                    }
                                                                    acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                                    if (pendingResult != null) {
                                                                        try {
                                                                            pendingResult.finish();
                                                                            Unit unit15 = Unit.INSTANCE;
                                                                        } catch (Throwable unused7) {
                                                                            Unit unit16 = Unit.INSTANCE;
                                                                        }
                                                                    }
                                                                    if (wakeLock2 != null) {
                                                                        try {
                                                                            wakeLock2.release();
                                                                            Unit unit17 = Unit.INSTANCE;
                                                                        } catch (Throwable unused8) {
                                                                            Unit unit18 = Unit.INSTANCE;
                                                                        }
                                                                    }
                                                                    return unit13;
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                }
                                                            } else {
                                                                str5 = "last_result_at";
                                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                                CarController carController = CarController.INSTANCE;
                                                                c03492.L$0 = acScheduleEngine;
                                                                c03492.L$1 = context2;
                                                                c03492.L$2 = pendingResult;
                                                                try {
                                                                    c03492.L$3 = wakeLock2;
                                                                    c03492.I$0 = i3;
                                                                    wakeLock2 = wakeLock2;
                                                                    c03492.I$1 = 0;
                                                                    c03492.J$0 = jCurrentTimeMillis;
                                                                    c03492.label = 1;
                                                                    objSend = carController.send(controlCommand, jSONObjectAcOnParams, c03492);
                                                                    obj3 = obj;
                                                                    if (objSend == obj3) {
                                                                        return obj3;
                                                                    }
                                                                    i2 = 0;
                                                                    acScheduleEngine = this;
                                                                    pendingResult = pendingResult;
                                                                    controlResult = (ControlResult) objSend;
                                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                    str6 = "null";
                                                                    if (controlResult != null) {
                                                                        cls = controlResult.getClass();
                                                                        if (cls != null) {
                                                                            str7 = "null";
                                                                        } else {
                                                                            str7 = "null";
                                                                        }
                                                                        if (controlResult != 0) {
                                                                            str6 = string3;
                                                                        }
                                                                        pendingResult2 = pendingResult;
                                                                        String str9 = str2;
                                                                        acScheduleEngine.putDiag(context2, str5, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                                        acScheduleEngine.putDiag(context2, "last_result", str7 + str4 + str6);
                                                                        acScheduleEngine.putDiag(context2, "last_cost_ms", String.valueOf(jCurrentTimeMillis2));
                                                                        Log.w(TAG, "ac schedule result " + jCurrentTimeMillis2 + "ms " + str7 + str4 + str6);
                                                                        listLoadAll3 = loadAll(context2);
                                                                        it3 = listLoadAll3.iterator();
                                                                        do {
                                                                            if (it3.hasNext()) {
                                                                                next8 = null;
                                                                                break;
                                                                            }
                                                                            next8 = it3.next();
                                                                        } while (((AcItem) next8).getId() != i3);
                                                                        acItem3 = (AcItem) next8;
                                                                        if (acItem3 == null) {
                                                                            for (Object obj8 : listLoadAll3) {
                                                                                if (((AcItem) obj8).getEnabled()) {
                                                                                    obj4 = obj8;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            acItem3 = (AcItem) obj4;
                                                                        }
                                                                        if (acItem3 != null) {
                                                                            List<AcItem> list4 = listLoadAll3;
                                                                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                                                                            for (AcItem acItemCopy$default4 : list4) {
                                                                                if (acItemCopy$default4.getId() == acItem3.getId()) {
                                                                                    acItemCopy$default4 = AcItem.copy$default(acItemCopy$default4, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                                                }
                                                                                arrayList3.add(acItemCopy$default4);
                                                                            }
                                                                            saveAll(context2, arrayList3);
                                                                        }
                                                                        apply(context2);
                                                                        Unit unit19 = Unit.INSTANCE;
                                                                        acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                                        if (pendingResult2 != null) {
                                                                            pendingResult2.finish();
                                                                            Unit unit20 = Unit.INSTANCE;
                                                                        }
                                                                        if (wakeLock2 != null) {
                                                                            wakeLock2.release();
                                                                            Unit unit21 = Unit.INSTANCE;
                                                                        }
                                                                    } else {
                                                                        str7 = "null";
                                                                        if (controlResult != 0) {
                                                                            str6 = string3;
                                                                        }
                                                                        pendingResult2 = pendingResult;
                                                                        String str10 = str2;
                                                                        acScheduleEngine.putDiag(context2, str5, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                                        acScheduleEngine.putDiag(context2, "last_result", str7 + str4 + str6);
                                                                        acScheduleEngine.putDiag(context2, "last_cost_ms", String.valueOf(jCurrentTimeMillis2));
                                                                        Log.w(TAG, "ac schedule result " + jCurrentTimeMillis2 + "ms " + str7 + str4 + str6);
                                                                        listLoadAll3 = loadAll(context2);
                                                                        it3 = listLoadAll3.iterator();
                                                                        do {
                                                                            if (it3.hasNext()) {
                                                                                next8 = null;
                                                                                break;
                                                                            }
                                                                            next8 = it3.next();
                                                                        } while (((AcItem) next8).getId() != i3);
                                                                        acItem3 = (AcItem) next8;
                                                                        if (acItem3 == null) {
                                                                            while (r3.hasNext()) {
                                                                                if (((AcItem) obj8).getEnabled()) {
                                                                                    obj4 = obj8;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            acItem3 = (AcItem) obj4;
                                                                        }
                                                                        if (acItem3 != null) {
                                                                            List<AcItem> list5 = listLoadAll3;
                                                                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                                                                            while (r0.hasNext()) {
                                                                                if (acItemCopy$default4.getId() == acItem3.getId()) {
                                                                                    acItemCopy$default4 = AcItem.copy$default(acItemCopy$default4, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                                                }
                                                                                arrayList3.add(acItemCopy$default4);
                                                                            }
                                                                            saveAll(context2, arrayList3);
                                                                        }
                                                                        apply(context2);
                                                                        Unit unit110 = Unit.INSTANCE;
                                                                        acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                                        if (pendingResult2 != null) {
                                                                            pendingResult2.finish();
                                                                            Unit unit22 = Unit.INSTANCE;
                                                                        }
                                                                        if (wakeLock2 != null) {
                                                                            wakeLock2.release();
                                                                            Unit unit23 = Unit.INSTANCE;
                                                                        }
                                                                    }
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    wakeLock2 = wakeLock2;
                                                                    i2 = 0;
                                                                    acScheduleEngine = this;
                                                                    pendingResult = pendingResult;
                                                                }
                                                            }
                                                            i2 = 0;
                                                            acScheduleEngine = this;
                                                            pendingResult = pendingResult;
                                                            Log.w(TAG, "ac schedule exception", th);
                                                            acScheduleEngine.putDiag(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                                                            if (i2 != 0) {
                                                                listLoadAll2 = loadAll(context2);
                                                                it2 = listLoadAll2.iterator();
                                                                do {
                                                                    if (it2.hasNext()) {
                                                                        next7 = null;
                                                                        break;
                                                                    }
                                                                    next7 = it2.next();
                                                                } while (((AcItem) next7).getId() != i3);
                                                                acItem2 = (AcItem) next7;
                                                                if (acItem2 == null) {
                                                                    while (r6.hasNext()) {
                                                                        if (((AcItem) obj5).getEnabled()) {
                                                                            obj4 = obj5;
                                                                            break;
                                                                        }
                                                                    }
                                                                    acItem2 = (AcItem) obj4;
                                                                }
                                                                if (acItem2 != null && Intrinsics.areEqual(acItem2.getRepeat(), obj2) && acItem2.getEnabled()) {
                                                                    List<AcItem> list6 = listLoadAll2;
                                                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                                                                    while (r0.hasNext()) {
                                                                        if (acItemCopy$default.getId() == acItem2.getId()) {
                                                                            acItemCopy$default = AcItem.copy$default(acItemCopy$default, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                                        }
                                                                        arrayList2.add(acItemCopy$default);
                                                                    }
                                                                    saveAll(context2, arrayList2);
                                                                }
                                                            }
                                                            apply(context2);
                                                            Unit unit24 = Unit.INSTANCE;
                                                            acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                            if (pendingResult != null) {
                                                                pendingResult.finish();
                                                                Unit unit25 = Unit.INSTANCE;
                                                            }
                                                            if (wakeLock2 != null) {
                                                                wakeLock2.release();
                                                                Unit unit26 = Unit.INSTANCE;
                                                            }
                                                        }
                                                        jSONObjectAcOnParams = null;
                                                        acScheduleEngine.putDiag(context2, "last_duration_min", String.valueOf(acItem4.getDurationMin()));
                                                        acScheduleEngine.putDiag(context2, "last_time_span", String.valueOf(span(acItem4.getDurationMin())));
                                                        str3 = "{}";
                                                        if (jSONObjectAcOnParams != null) {
                                                            string = "{}";
                                                        } else {
                                                            string = "{}";
                                                        }
                                                        acScheduleEngine.putDiag(context2, "last_params", string);
                                                        String action3 = acItem4.getAction();
                                                        if (jSONObjectAcOnParams != null) {
                                                            str3 = string2;
                                                        }
                                                        StringBuilder sb2 = new StringBuilder();
                                                        sb2.append("ac schedule send ");
                                                        sb2.append(action3);
                                                        str4 = " ";
                                                        sb2.append(str4);
                                                        sb2.append(str3);
                                                        Log.w(TAG, sb2.toString());
                                                        if (z) {
                                                            acScheduleEngine.putDiag(context2, "last_result_at", acScheduleEngine.fmt(System.currentTimeMillis()));
                                                            acScheduleEngine.putDiag(context2, "last_result", "dry_run: skipped send");
                                                            Unit unit111 = Unit.INSTANCE;
                                                            listLoadAll = loadAll(context2);
                                                            it = listLoadAll.iterator();
                                                            do {
                                                                if (it.hasNext()) {
                                                                    next3 = null;
                                                                    break;
                                                                }
                                                                next3 = it.next();
                                                            } while (((AcItem) next3).getId() != i3);
                                                            acItem = (AcItem) next3;
                                                            if (acItem == null) {
                                                                while (r6.hasNext()) {
                                                                    if (((AcItem) obj7).getEnabled()) {
                                                                        obj4 = obj7;
                                                                        break;
                                                                    }
                                                                }
                                                                acItem = (AcItem) obj4;
                                                            }
                                                            if (acItem != null) {
                                                                List<AcItem> list7 = listLoadAll;
                                                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                                                                while (r0.hasNext()) {
                                                                    if (acItemCopy$default3.getId() == acItem.getId()) {
                                                                        acItemCopy$default3 = AcItem.copy$default(acItemCopy$default3, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                                    }
                                                                    arrayList.add(acItemCopy$default3);
                                                                }
                                                                saveAll(context2, arrayList);
                                                            }
                                                            apply(context2);
                                                            Unit unit112 = Unit.INSTANCE;
                                                            acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                            if (pendingResult != null) {
                                                                pendingResult.finish();
                                                                Unit unit113 = Unit.INSTANCE;
                                                            }
                                                            if (wakeLock2 != null) {
                                                                wakeLock2.release();
                                                                Unit unit114 = Unit.INSTANCE;
                                                            }
                                                            return unit111;
                                                        }
                                                        str5 = "last_result_at";
                                                        jCurrentTimeMillis = System.currentTimeMillis();
                                                        CarController carController2 = CarController.INSTANCE;
                                                        c03492.L$0 = acScheduleEngine;
                                                        c03492.L$1 = context2;
                                                        c03492.L$2 = pendingResult;
                                                        c03492.L$3 = wakeLock2;
                                                        c03492.I$0 = i3;
                                                        wakeLock2 = wakeLock2;
                                                        c03492.I$1 = 0;
                                                        c03492.J$0 = jCurrentTimeMillis;
                                                        c03492.label = 1;
                                                        objSend = carController2.send(controlCommand, jSONObjectAcOnParams, c03492);
                                                        obj3 = obj;
                                                        if (objSend == obj3) {
                                                            return obj3;
                                                        }
                                                        i2 = 0;
                                                        acScheduleEngine = this;
                                                        pendingResult = pendingResult;
                                                        controlResult = (ControlResult) objSend;
                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                        str6 = "null";
                                                        if (controlResult != null) {
                                                            cls = controlResult.getClass();
                                                            if (cls != null) {
                                                                str7 = "null";
                                                            } else {
                                                                str7 = "null";
                                                            }
                                                            if (controlResult != 0) {
                                                                str6 = string3;
                                                            }
                                                            pendingResult2 = pendingResult;
                                                            String str11 = str2;
                                                            acScheduleEngine.putDiag(context2, str5, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                            acScheduleEngine.putDiag(context2, "last_result", str7 + str4 + str6);
                                                            acScheduleEngine.putDiag(context2, "last_cost_ms", String.valueOf(jCurrentTimeMillis2));
                                                            Log.w(TAG, "ac schedule result " + jCurrentTimeMillis2 + "ms " + str7 + str4 + str6);
                                                            listLoadAll3 = loadAll(context2);
                                                            it3 = listLoadAll3.iterator();
                                                            do {
                                                                if (it3.hasNext()) {
                                                                    next8 = null;
                                                                    break;
                                                                }
                                                                next8 = it3.next();
                                                            } while (((AcItem) next8).getId() != i3);
                                                            acItem3 = (AcItem) next8;
                                                            if (acItem3 == null) {
                                                                while (r3.hasNext()) {
                                                                    if (((AcItem) obj8).getEnabled()) {
                                                                        obj4 = obj8;
                                                                        break;
                                                                    }
                                                                }
                                                                acItem3 = (AcItem) obj4;
                                                            }
                                                            if (acItem3 != null) {
                                                                List<AcItem> list8 = listLoadAll3;
                                                                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
                                                                while (r0.hasNext()) {
                                                                    if (acItemCopy$default4.getId() == acItem3.getId()) {
                                                                        acItemCopy$default4 = AcItem.copy$default(acItemCopy$default4, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                                    }
                                                                    arrayList3.add(acItemCopy$default4);
                                                                }
                                                                saveAll(context2, arrayList3);
                                                            }
                                                            apply(context2);
                                                            Unit unit115 = Unit.INSTANCE;
                                                            acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                            if (pendingResult2 != null) {
                                                                pendingResult2.finish();
                                                                Unit unit27 = Unit.INSTANCE;
                                                            }
                                                            if (wakeLock2 != null) {
                                                                wakeLock2.release();
                                                                Unit unit28 = Unit.INSTANCE;
                                                            }
                                                        } else {
                                                            str7 = "null";
                                                            if (controlResult != 0) {
                                                                str6 = string3;
                                                            }
                                                            pendingResult2 = pendingResult;
                                                            String str12 = str2;
                                                            acScheduleEngine.putDiag(context2, str5, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                            acScheduleEngine.putDiag(context2, "last_result", str7 + str4 + str6);
                                                            acScheduleEngine.putDiag(context2, "last_cost_ms", String.valueOf(jCurrentTimeMillis2));
                                                            Log.w(TAG, "ac schedule result " + jCurrentTimeMillis2 + "ms " + str7 + str4 + str6);
                                                            listLoadAll3 = loadAll(context2);
                                                            it3 = listLoadAll3.iterator();
                                                            do {
                                                                if (it3.hasNext()) {
                                                                    next8 = null;
                                                                    break;
                                                                }
                                                                next8 = it3.next();
                                                            } while (((AcItem) next8).getId() != i3);
                                                            acItem3 = (AcItem) next8;
                                                            if (acItem3 == null) {
                                                                while (r3.hasNext()) {
                                                                    if (((AcItem) obj8).getEnabled()) {
                                                                        obj4 = obj8;
                                                                        break;
                                                                    }
                                                                }
                                                                acItem3 = (AcItem) obj4;
                                                            }
                                                            if (acItem3 != null) {
                                                                List<AcItem> list9 = listLoadAll3;
                                                                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list9, 10));
                                                                while (r0.hasNext()) {
                                                                    if (acItemCopy$default4.getId() == acItem3.getId()) {
                                                                        acItemCopy$default4 = AcItem.copy$default(acItemCopy$default4, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                                    }
                                                                    arrayList3.add(acItemCopy$default4);
                                                                }
                                                                saveAll(context2, arrayList3);
                                                            }
                                                            apply(context2);
                                                            Unit unit116 = Unit.INSTANCE;
                                                            acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                            if (pendingResult2 != null) {
                                                                pendingResult2.finish();
                                                                Unit unit29 = Unit.INSTANCE;
                                                            }
                                                            if (wakeLock2 != null) {
                                                                wakeLock2.release();
                                                                Unit unit210 = Unit.INSTANCE;
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        i2 = 0;
                                                    }
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                }
                                                i2 = 0;
                                                acScheduleEngine = this;
                                                pendingResult = pendingResult;
                                                Log.w(TAG, "ac schedule exception", th);
                                                acScheduleEngine.putDiag(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                                                if (i2 != 0) {
                                                    listLoadAll2 = loadAll(context2);
                                                    it2 = listLoadAll2.iterator();
                                                    do {
                                                        if (it2.hasNext()) {
                                                            next7 = null;
                                                            break;
                                                        }
                                                        next7 = it2.next();
                                                    } while (((AcItem) next7).getId() != i3);
                                                    acItem2 = (AcItem) next7;
                                                    if (acItem2 == null) {
                                                        while (r6.hasNext()) {
                                                            if (((AcItem) obj5).getEnabled()) {
                                                                obj4 = obj5;
                                                                break;
                                                            }
                                                        }
                                                        acItem2 = (AcItem) obj4;
                                                    }
                                                    if (acItem2 != null) {
                                                        List<AcItem> list10 = listLoadAll2;
                                                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list10, 10));
                                                        while (r0.hasNext()) {
                                                            if (acItemCopy$default.getId() == acItem2.getId()) {
                                                                acItemCopy$default = AcItem.copy$default(acItemCopy$default, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                            }
                                                            arrayList2.add(acItemCopy$default);
                                                        }
                                                        saveAll(context2, arrayList2);
                                                    }
                                                }
                                                apply(context2);
                                                Unit unit211 = Unit.INSTANCE;
                                                acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                if (pendingResult != null) {
                                                    pendingResult.finish();
                                                    Unit unit212 = Unit.INSTANCE;
                                                }
                                                if (wakeLock2 != null) {
                                                    wakeLock2.release();
                                                    Unit unit213 = Unit.INSTANCE;
                                                }
                                            } else {
                                                try {
                                                    acScheduleEngine.putDiag(context2, "last_result", "skipped: enabled=false");
                                                    try {
                                                        Unit unit30 = Unit.INSTANCE;
                                                        try {
                                                            List<AcItem> listLoadAll6 = loadAll(context2);
                                                            Iterator<T> it7 = listLoadAll6.iterator();
                                                            do {
                                                                if (!it7.hasNext()) {
                                                                    next2 = null;
                                                                    break;
                                                                }
                                                                next2 = it7.next();
                                                            } while (((AcItem) next2).getId() != i);
                                                            AcItem acItem6 = (AcItem) next2;
                                                            if (acItem6 == null) {
                                                                for (Object obj9 : listLoadAll6) {
                                                                    if (((AcItem) obj9).getEnabled()) {
                                                                        obj4 = obj9;
                                                                        break;
                                                                    }
                                                                }
                                                                acItem6 = (AcItem) obj4;
                                                            }
                                                            if (acItem6 != null && Intrinsics.areEqual(acItem6.getRepeat(), "ONCE") && acItem6.getEnabled()) {
                                                                List<AcItem> list11 = listLoadAll6;
                                                                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list11, 10));
                                                                for (AcItem acItemCopy$default5 : list11) {
                                                                    if (acItemCopy$default5.getId() == acItem6.getId()) {
                                                                        acItemCopy$default5 = AcItem.copy$default(acItemCopy$default5, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                                    }
                                                                    arrayList5.add(acItemCopy$default5);
                                                                }
                                                                saveAll(context2, arrayList5);
                                                            }
                                                            apply(context2);
                                                            Unit unit31 = Unit.INSTANCE;
                                                        } catch (Throwable th10) {
                                                            Log.w(TAG, "ac schedule rearm failed", th10);
                                                        }
                                                        acScheduleEngine.putDiag(context2, "last_finish_at", acScheduleEngine.fmt(System.currentTimeMillis()));
                                                        if (pendingResult != null) {
                                                            try {
                                                                pendingResult.finish();
                                                                Unit unit32 = Unit.INSTANCE;
                                                            } catch (Throwable unused9) {
                                                                Unit unit33 = Unit.INSTANCE;
                                                            }
                                                        }
                                                        if (wakeLock2 != null) {
                                                            try {
                                                                wakeLock2.release();
                                                                Unit unit34 = Unit.INSTANCE;
                                                            } catch (Throwable unused10) {
                                                                Unit unit35 = Unit.INSTANCE;
                                                            }
                                                        }
                                                        return unit30;
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        i3 = i;
                                                        str = "last_finish_at";
                                                        str2 = "ac schedule rearm failed";
                                                        obj2 = "ONCE";
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    i3 = i;
                                                    str = "last_finish_at";
                                                    str2 = "ac schedule rearm failed";
                                                    obj2 = "ONCE";
                                                    i2 = 0;
                                                    Log.w(TAG, "ac schedule exception", th);
                                                    acScheduleEngine.putDiag(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                                                    if (i2 != 0) {
                                                        listLoadAll2 = loadAll(context2);
                                                        it2 = listLoadAll2.iterator();
                                                        do {
                                                            if (it2.hasNext()) {
                                                                next7 = null;
                                                                break;
                                                            }
                                                            next7 = it2.next();
                                                        } while (((AcItem) next7).getId() != i3);
                                                        acItem2 = (AcItem) next7;
                                                        if (acItem2 == null) {
                                                            while (r6.hasNext()) {
                                                                if (((AcItem) obj5).getEnabled()) {
                                                                    obj4 = obj5;
                                                                    break;
                                                                }
                                                            }
                                                            acItem2 = (AcItem) obj4;
                                                        }
                                                        if (acItem2 != null) {
                                                            List<AcItem> list12 = listLoadAll2;
                                                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list12, 10));
                                                            while (r0.hasNext()) {
                                                                if (acItemCopy$default.getId() == acItem2.getId()) {
                                                                    acItemCopy$default = AcItem.copy$default(acItemCopy$default, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                                }
                                                                arrayList2.add(acItemCopy$default);
                                                            }
                                                            saveAll(context2, arrayList2);
                                                        }
                                                    }
                                                    apply(context2);
                                                    Unit unit214 = Unit.INSTANCE;
                                                    acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                    if (pendingResult != null) {
                                                        pendingResult.finish();
                                                        Unit unit215 = Unit.INSTANCE;
                                                    }
                                                    if (wakeLock2 != null) {
                                                        wakeLock2.release();
                                                        Unit unit216 = Unit.INSTANCE;
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            i3 = i;
                                            str = "last_finish_at";
                                            str2 = "ac schedule rearm failed";
                                            obj2 = "ONCE";
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        i3 = i3;
                                    }
                                } catch (Throwable th15) {
                                    th = th15;
                                    i3 = i3;
                                    obj2 = "ONCE";
                                    str = "last_finish_at";
                                    str2 = "ac schedule rearm failed";
                                }
                            } catch (Throwable th16) {
                                th = th16;
                                i3 = i3;
                                obj2 = "ONCE";
                                str2 = "ac schedule rearm failed";
                                str = "last_finish_at";
                            }
                        } catch (Throwable th17) {
                            th = th17;
                            obj2 = "ONCE";
                            str = "last_finish_at";
                            str2 = "ac schedule rearm failed";
                        }
                    }
                    i2 = 1;
                } catch (Throwable th18) {
                    th = th18;
                    wakeLock2 = wakeLock;
                }
                Log.w(TAG, "ac schedule exception", th);
                acScheduleEngine.putDiag(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                if (i2 != 0) {
                    listLoadAll2 = loadAll(context2);
                    it2 = listLoadAll2.iterator();
                    do {
                        if (it2.hasNext()) {
                            next7 = null;
                            break;
                        }
                        next7 = it2.next();
                    } while (((AcItem) next7).getId() != i3);
                    acItem2 = (AcItem) next7;
                    if (acItem2 == null) {
                        while (r6.hasNext()) {
                            if (((AcItem) obj5).getEnabled()) {
                                obj4 = obj5;
                                break;
                            }
                        }
                        acItem2 = (AcItem) obj4;
                    }
                    if (acItem2 != null) {
                        List<AcItem> list13 = listLoadAll2;
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list13, 10));
                        while (r0.hasNext()) {
                            if (acItemCopy$default.getId() == acItem2.getId()) {
                                acItemCopy$default = AcItem.copy$default(acItemCopy$default, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                            }
                            arrayList2.add(acItemCopy$default);
                        }
                        saveAll(context2, arrayList2);
                    }
                }
                apply(context2);
                Unit unit217 = Unit.INSTANCE;
                acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                if (pendingResult != null) {
                    pendingResult.finish();
                    Unit unit218 = Unit.INSTANCE;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j = c03491.J$0;
                i2 = c03491.I$1;
                int i5 = c03491.I$0;
                PowerManager.WakeLock wakeLock3 = (PowerManager.WakeLock) c03491.L$3;
                BroadcastReceiver.PendingResult pendingResult3 = (BroadcastReceiver.PendingResult) c03491.L$2;
                Context context3 = (Context) c03491.L$1;
                AcScheduleEngine acScheduleEngine2 = (AcScheduleEngine) c03491.L$0;
                try {
                    ResultKt.throwOnFailure(objSend);
                    wakeLock2 = wakeLock3;
                    str2 = "ac schedule rearm failed";
                    i3 = i5;
                    pendingResult = pendingResult3;
                    str4 = " ";
                    str5 = "last_result_at";
                    obj2 = "ONCE";
                    acScheduleEngine = acScheduleEngine2;
                    context2 = context3;
                    str = "last_finish_at";
                    jCurrentTimeMillis = j;
                    try {
                        controlResult = (ControlResult) objSend;
                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        str6 = "null";
                        if (controlResult != null) {
                            try {
                                cls = controlResult.getClass();
                                if (cls != null || (simpleName = cls.getSimpleName()) == null) {
                                    str7 = "null";
                                } else {
                                    str7 = simpleName;
                                }
                                if (controlResult != 0 && (string3 = controlResult.toString()) != null) {
                                    str6 = string3;
                                }
                                pendingResult2 = pendingResult;
                                String str13 = str2;
                                try {
                                    acScheduleEngine.putDiag(context2, str5, acScheduleEngine.fmt(System.currentTimeMillis()));
                                    acScheduleEngine.putDiag(context2, "last_result", str7 + str4 + str6);
                                    acScheduleEngine.putDiag(context2, "last_cost_ms", String.valueOf(jCurrentTimeMillis2));
                                    Log.w(TAG, "ac schedule result " + jCurrentTimeMillis2 + "ms " + str7 + str4 + str6);
                                    try {
                                        listLoadAll3 = loadAll(context2);
                                        it3 = listLoadAll3.iterator();
                                        do {
                                            if (it3.hasNext()) {
                                                next8 = null;
                                                break;
                                            }
                                            next8 = it3.next();
                                        } while (((AcItem) next8).getId() != i3);
                                        acItem3 = (AcItem) next8;
                                        if (acItem3 == null) {
                                            while (r3.hasNext()) {
                                                if (((AcItem) obj8).getEnabled()) {
                                                    obj4 = obj8;
                                                    break;
                                                }
                                            }
                                            acItem3 = (AcItem) obj4;
                                        }
                                        if (acItem3 != null && Intrinsics.areEqual(acItem3.getRepeat(), obj2) && acItem3.getEnabled()) {
                                            List<AcItem> list14 = listLoadAll3;
                                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list14, 10));
                                            while (r0.hasNext()) {
                                                if (acItemCopy$default4.getId() == acItem3.getId()) {
                                                    acItemCopy$default4 = AcItem.copy$default(acItemCopy$default4, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                }
                                                arrayList3.add(acItemCopy$default4);
                                            }
                                            saveAll(context2, arrayList3);
                                        }
                                        apply(context2);
                                        Unit unit117 = Unit.INSTANCE;
                                    } catch (Throwable th19) {
                                        Log.w(TAG, str13, th19);
                                    }
                                    acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                    if (pendingResult2 != null) {
                                        try {
                                            pendingResult2.finish();
                                            Unit unit219 = Unit.INSTANCE;
                                        } catch (Throwable unused11) {
                                            Unit unit36 = Unit.INSTANCE;
                                        }
                                    }
                                    if (wakeLock2 != null) {
                                        wakeLock2.release();
                                        Unit unit2110 = Unit.INSTANCE;
                                    }
                                } catch (Throwable th20) {
                                    th = th20;
                                    str2 = str13;
                                    pendingResult = pendingResult2;
                                    try {
                                        Log.w(TAG, "ac schedule exception", th);
                                        acScheduleEngine.putDiag(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                                        if (i2 != 0) {
                                            try {
                                                listLoadAll2 = loadAll(context2);
                                                it2 = listLoadAll2.iterator();
                                                do {
                                                    if (it2.hasNext()) {
                                                        next7 = null;
                                                        break;
                                                    }
                                                    next7 = it2.next();
                                                } while (((AcItem) next7).getId() != i3);
                                                acItem2 = (AcItem) next7;
                                                if (acItem2 == null) {
                                                    while (r6.hasNext()) {
                                                        if (((AcItem) obj5).getEnabled()) {
                                                            obj4 = obj5;
                                                            break;
                                                        }
                                                    }
                                                    acItem2 = (AcItem) obj4;
                                                }
                                                if (acItem2 != null) {
                                                    List<AcItem> list15 = listLoadAll2;
                                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list15, 10));
                                                    while (r0.hasNext()) {
                                                        if (acItemCopy$default.getId() == acItem2.getId()) {
                                                            acItemCopy$default = AcItem.copy$default(acItemCopy$default, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                        }
                                                        arrayList2.add(acItemCopy$default);
                                                    }
                                                    saveAll(context2, arrayList2);
                                                }
                                            } catch (Throwable th21) {
                                                Log.w(TAG, str2, th21);
                                            }
                                        }
                                        apply(context2);
                                        Unit unit2111 = Unit.INSTANCE;
                                        acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                        if (pendingResult != null) {
                                            try {
                                                pendingResult.finish();
                                                Unit unit2112 = Unit.INSTANCE;
                                            } catch (Throwable unused12) {
                                                Unit unit37 = Unit.INSTANCE;
                                            }
                                        }
                                        if (wakeLock2 != null) {
                                            wakeLock2.release();
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th22) {
                                        if (i2 != 0) {
                                            try {
                                                List<AcItem> listLoadAll7 = loadAll(context2);
                                                Iterator<T> it8 = listLoadAll7.iterator();
                                                do {
                                                    if (!it8.hasNext()) {
                                                        next6 = null;
                                                        break;
                                                    }
                                                    next6 = it8.next();
                                                } while (((AcItem) next6).getId() != i3);
                                                AcItem acItem7 = (AcItem) next6;
                                                if (acItem7 == null) {
                                                    for (Object obj10 : listLoadAll7) {
                                                        if (((AcItem) obj10).getEnabled()) {
                                                            obj4 = obj10;
                                                            break;
                                                        }
                                                    }
                                                    acItem7 = (AcItem) obj4;
                                                }
                                                if (acItem7 != null && Intrinsics.areEqual(acItem7.getRepeat(), obj2) && acItem7.getEnabled()) {
                                                    List<AcItem> list16 = listLoadAll7;
                                                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list16, 10));
                                                    for (AcItem acItemCopy$default6 : list16) {
                                                        if (acItemCopy$default6.getId() == acItem7.getId()) {
                                                            acItemCopy$default6 = AcItem.copy$default(acItemCopy$default6, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                                        }
                                                        arrayList6.add(acItemCopy$default6);
                                                    }
                                                    saveAll(context2, arrayList6);
                                                }
                                            } catch (Throwable th23) {
                                                Log.w(TAG, str2, th23);
                                                acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                                if (pendingResult != null) {
                                                    try {
                                                        pendingResult.finish();
                                                        Unit unit38 = Unit.INSTANCE;
                                                    } catch (Throwable unused13) {
                                                        Unit unit39 = Unit.INSTANCE;
                                                    }
                                                }
                                                if (wakeLock2 != null) {
                                                    throw th22;
                                                }
                                                try {
                                                    wakeLock2.release();
                                                    Unit unit40 = Unit.INSTANCE;
                                                    throw th22;
                                                } catch (Throwable unused14) {
                                                    Unit unit41 = Unit.INSTANCE;
                                                    throw th22;
                                                }
                                            }
                                        }
                                        apply(context2);
                                        Unit unit42 = Unit.INSTANCE;
                                        acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                                        if (pendingResult != null) {
                                            pendingResult.finish();
                                            Unit unit310 = Unit.INSTANCE;
                                        }
                                        if (wakeLock2 != null) {
                                            throw th22;
                                        }
                                        wakeLock2.release();
                                        Unit unit43 = Unit.INSTANCE;
                                        throw th22;
                                    }
                                }
                            } catch (Throwable th24) {
                                th = th24;
                            }
                        } else {
                            str7 = "null";
                            if (controlResult != 0) {
                                str6 = string3;
                            }
                            pendingResult2 = pendingResult;
                            String str14 = str2;
                            acScheduleEngine.putDiag(context2, str5, acScheduleEngine.fmt(System.currentTimeMillis()));
                            acScheduleEngine.putDiag(context2, "last_result", str7 + str4 + str6);
                            acScheduleEngine.putDiag(context2, "last_cost_ms", String.valueOf(jCurrentTimeMillis2));
                            Log.w(TAG, "ac schedule result " + jCurrentTimeMillis2 + "ms " + str7 + str4 + str6);
                            listLoadAll3 = loadAll(context2);
                            it3 = listLoadAll3.iterator();
                            do {
                                if (it3.hasNext()) {
                                    next8 = null;
                                    break;
                                }
                                next8 = it3.next();
                            } while (((AcItem) next8).getId() != i3);
                            acItem3 = (AcItem) next8;
                            if (acItem3 == null) {
                                while (r3.hasNext()) {
                                    if (((AcItem) obj8).getEnabled()) {
                                        obj4 = obj8;
                                        break;
                                    }
                                }
                                acItem3 = (AcItem) obj4;
                            }
                            if (acItem3 != null) {
                                List<AcItem> list17 = listLoadAll3;
                                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list17, 10));
                                while (r0.hasNext()) {
                                    if (acItemCopy$default4.getId() == acItem3.getId()) {
                                        acItemCopy$default4 = AcItem.copy$default(acItemCopy$default4, 0, false, null, null, 0, 0, null, 0, 0, 0, null, 2045, null);
                                    }
                                    arrayList3.add(acItemCopy$default4);
                                }
                                saveAll(context2, arrayList3);
                            }
                            apply(context2);
                            Unit unit118 = Unit.INSTANCE;
                            acScheduleEngine.putDiag(context2, str, acScheduleEngine.fmt(System.currentTimeMillis()));
                            if (pendingResult2 != null) {
                                pendingResult2.finish();
                                Unit unit2113 = Unit.INSTANCE;
                            }
                            if (wakeLock2 != null) {
                                wakeLock2.release();
                                Unit unit2114 = Unit.INSTANCE;
                            }
                        }
                    } catch (Throwable th25) {
                        th = th25;
                    }
                } catch (Throwable th26) {
                    th = th26;
                    wakeLock2 = wakeLock3;
                    acScheduleEngine = acScheduleEngine2;
                    context2 = context3;
                    obj2 = "ONCE";
                    str = "last_finish_at";
                    str2 = "ac schedule rearm failed";
                    i3 = i5;
                    pendingResult = pendingResult3;
                }
            }
        } catch (Throwable unused15) {
            Unit unit44 = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String repeatLabel(AcItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String repeat = item.getRepeat();
        switch (repeat.hashCode()) {
            case 2430593:
                if (repeat.equals("ONCE")) {
                    return "仅一次";
                }
                break;
            case 64808441:
                if (repeat.equals("DAILY")) {
                    return "每天";
                }
                break;
            case 160654923:
                if (repeat.equals("WEEKDAYS")) {
                    return "工作日";
                }
                break;
            case 160696556:
                if (repeat.equals("WEEKENDS")) {
                    return "周末";
                }
                break;
            case 1999208305:
                if (repeat.equals("CUSTOM")) {
                    final String[] strArr = {"一", "二", "三", "四", "五", "六", "日"};
                    return "每周 " + CollectionsKt.joinToString$default(CollectionsKt.sorted(item.getWeekdays()), "", null, null, 0, null, new Function1() { // from class: com.byd.lite.ui.ac.AcScheduleEngine.0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AcScheduleEngine.repeatLabel$lambda$18(strArr, ((Integer) obj).intValue());
                        }
                    }, 30, null);
                }
                break;
        }
        return item.getRepeat();
    }

    static final CharSequence repeatLabel$lambda$18(String[] strArr, int i) {
        int i2 = i - 1;
        return (i2 < 0 || i2 >= strArr.length) ? "?" : strArr[i2];
    }

    public final String actionLabel(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(action, ACTION_LOCK)) {
            return "车门上锁";
        }
        return Intrinsics.areEqual(action, ACTION_UNLOCK) ? "车门解锁" : "开启空调";
    }
}
