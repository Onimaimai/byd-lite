package com.byd.lite.ui.ac;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.PowerManager;
import android.util.Log;
import com.byd.lite.data.CarController;
import com.byd.lite.data.ControlCommand;
import com.byd.lite.data.ControlResult;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: AcDiag.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J&\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J(\u0010\u001a\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/byd/lite/ui/ac/AcDiag;", "", "<init>", "()V", "TAG", "", "PREF_DIAG", "PREF_SCHED", "fmt", "ms", "", "put", "", "context", "Landroid/content/Context;", "key", "value", "span", "", "min", "onReceive", "receiver", "Landroid/content/BroadcastReceiver;", "context0", "intent", "Landroid/content/Intent;", "run", "pending", "Landroid/content/BroadcastReceiver$PendingResult;", "dryRun", "", "(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcDiag {
    public static final int $stable = 0;
    public static final AcDiag INSTANCE = new AcDiag();
    private static final String PREF_DIAG = "byd_lite_ac_diag";
    private static final String PREF_SCHED = "byd_lite_ac_schedule";
    private static final String TAG = "BYDLite";

    /* JADX INFO: renamed from: com.byd.lite.ui.ac.AcDiag$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AcDiag.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.byd.lite.ui.ac.AcDiag", f = "AcDiag.kt", i = {0, 0, 0, 0, 0, 0}, l = {153}, m = "run", n = {"this", "context", "pending", "wl", "completed", "t0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "J$0"})
    static final class C03481 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C03481(Continuation<? super C03481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AcDiag.this.run(null, null, false, this);
        }
    }

    private final int span(int min) {
        if (min == 15) {
            return 2;
        }
        if (min == 20) {
            return 3;
        }
        if (min != 25) {
            return min != 30 ? 1 : 5;
        }
        return 4;
    }

    private AcDiag() {
    }

    private final String fmt(long ms) {
        String str = new SimpleDateFormat("MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(ms));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void put(Context context, String key, String value) {
        try {
            context.getSharedPreferences("byd_lite_ac_diag", 0).edit().putString(key, value).apply();
        } catch (Throwable unused) {
        }
    }

    @JvmStatic
    public static final void onReceive(BroadcastReceiver receiver, Context context0, Intent intent) {
        Context applicationContext;
        boolean booleanExtra;
        BroadcastReceiver.PendingResult pendingResultGoAsync;
        if (context0 == null || (applicationContext = context0.getApplicationContext()) == null) {
            return;
        }
        if (intent != null) {
            try {
                booleanExtra = intent.getBooleanExtra("dry_run", false);
            } catch (Throwable unused) {
                booleanExtra = false;
            }
        } else {
            booleanExtra = false;
        }
        if (receiver != null) {
            try {
                pendingResultGoAsync = receiver.goAsync();
            } catch (Throwable unused2) {
                pendingResultGoAsync = null;
            }
        } else {
            pendingResultGoAsync = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AcDiag acDiag = INSTANCE;
        Log.w(TAG, "ac schedule fired " + acDiag.fmt(jCurrentTimeMillis));
        try {
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("byd_lite_ac_diag", 0);
            sharedPreferences.edit().putInt("run_count", sharedPreferences.getInt("run_count", 0) + 1).putLong("last_trigger_ms", jCurrentTimeMillis).putString("last_trigger_at", acDiag.fmt(jCurrentTimeMillis)).remove("last_error").remove("last_result").remove("last_result_at").remove("last_params").remove("last_finish_at").apply();
        } catch (Throwable unused3) {
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())), null, null, new AnonymousClass1(applicationContext, pendingResultGoAsync, booleanExtra, null), 3, null);
    }

    /* JADX INFO: renamed from: com.byd.lite.ui.ac.AcDiag$onReceive$1, reason: invalid class name */
    /* JADX INFO: compiled from: AcDiag.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.byd.lite.ui.ac.AcDiag$onReceive$1", f = "AcDiag.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $dryRun;
        final /* synthetic */ BroadcastReceiver.PendingResult $pending;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, BroadcastReceiver.PendingResult pendingResult, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$pending = pendingResult;
            this.$dryRun = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$pending, this.$dryRun, continuation);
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
                if (AcDiag.INSTANCE.run(this.$context, this.$pending, this.$dryRun, this) == coroutine_suspended) {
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
    /* JADX WARN: Code duplicated, block: B:132:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:137:0x030a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0397 A[Catch: all -> 0x03aa, TryCatch #6 {all -> 0x03aa, blocks: (B:151:0x0389, B:153:0x0397, B:154:0x03a4), top: B:244:0x0389 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x03c2 A[Catch: all -> 0x046b, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x046b, blocks: (B:162:0x03c2, B:201:0x0468), top: B:249:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0432  */
    /* JADX WARN: Code duplicated, block: B:192:0x0441 A[Catch: all -> 0x0452, TryCatch #31 {all -> 0x0452, blocks: (B:190:0x0433, B:192:0x0441, B:193:0x044c), top: B:295:0x0433 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x0468 A[Catch: all -> 0x046b, DONT_GENERATE, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x046b, blocks: (B:162:0x03c2, B:201:0x0468), top: B:249:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x04a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0463 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x04a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x02e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x03bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x0303 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object run(Context context, BroadcastReceiver.PendingResult pendingResult, boolean z, Continuation<? super Unit> continuation) {
        C03481 c03481;
        C03481 c03482;
        String str;
        PowerManager.WakeLock wakeLockNewWakeLock;
        String str2;
        int i;
        AcDiag acDiag;
        BroadcastReceiver.PendingResult pendingResult2;
        SharedPreferences sharedPreferences;
        boolean z2;
        PowerManager.WakeLock wakeLock;
        int i2;
        String str3;
        String str4;
        String strValueOf;
        String value;
        String string;
        long jCurrentTimeMillis;
        Object obj;
        SharedPreferences sharedPreferences2;
        ControlResult controlResult;
        String str5;
        Class<?> cls;
        String simpleName;
        String str6;
        String string2;
        String string3;
        String value2;
        SharedPreferences sharedPreferences3;
        Context context2 = context;
        if (continuation instanceof C03481) {
            c03481 = (C03481) continuation;
            if ((c03481.label & Integer.MIN_VALUE) != 0) {
                c03481.label -= Integer.MIN_VALUE;
            } else {
                c03481 = new C03481(continuation);
            }
        } else {
            c03481 = new C03481(continuation);
        }
        Object obj2 = c03481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c03481.label;
        String str7 = "ac schedule rearm failed";
        String str8 = "enabled";
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj2);
                try {
                    try {
                        try {
                            try {
                                try {
                                    Object systemService = context2.getSystemService("power");
                                    PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                                    if (powerManager != null) {
                                        c03482 = c03481;
                                        try {
                                            wakeLockNewWakeLock = powerManager.newWakeLock(1, "bydlite:ac_schedule");
                                        } catch (Throwable unused) {
                                            str = "last_finish_at";
                                            wakeLockNewWakeLock = null;
                                        }
                                    } else {
                                        c03482 = c03481;
                                        wakeLockNewWakeLock = null;
                                    }
                                    if (wakeLockNewWakeLock != null) {
                                        str = "last_finish_at";
                                        try {
                                            wakeLockNewWakeLock.acquire(180000L);
                                        } catch (Throwable unused2) {
                                        }
                                    } else {
                                        str = "last_finish_at";
                                    }
                                    if (wakeLockNewWakeLock != null) {
                                    }
                                } catch (Throwable unused3) {
                                    c03482 = c03481;
                                }
                                int i4 = sharedPreferences.getInt("cycleMode", 1);
                                int i5 = sharedPreferences.getInt("durationMin", 30);
                                String string4 = sharedPreferences.getString("repeat", "ONCE");
                                if (string4 == null) {
                                    string4 = "ONCE";
                                }
                                String str9 = "enabled=" + z2 + " temp=" + i2 + "C cycle=" + i4 + " dur=" + i5 + " repeat=" + string4;
                                put(context2, "last_plan", str9);
                                Log.w(TAG, "ac schedule plan " + str9);
                                if (z2) {
                                    String str10 = str2;
                                    str7 = "ac schedule rearm failed";
                                    try {
                                        CarController.INSTANCE.ensureInit(context2);
                                        try {
                                            strValueOf = String.valueOf(CarController.INSTANCE.getBusy().getValue().booleanValue());
                                        } catch (Throwable unused4) {
                                            strValueOf = "?";
                                        }
                                        put(context2, "last_busy_before", strValueOf);
                                        try {
                                            value = CarController.INSTANCE.getStatus().getValue();
                                        } catch (Throwable unused5) {
                                            value = "";
                                        }
                                        put(context2, "last_pre_status", value);
                                        try {
                                            string = CarController.INSTANCE.getState().getValue().toString();
                                        } catch (Throwable unused6) {
                                            string = "?";
                                        }
                                        put(context2, "last_state_before", string);
                                        JSONObject jSONObject = new JSONObject();
                                        str2 = str10;
                                        jSONObject.put("mainSettingTemp", RangesKt.coerceIn(i2 - 16, 1, 17));
                                        jSONObject.put("cycleMode", i4);
                                        jSONObject.put("remoteMode", 4);
                                        jSONObject.put("copilotSettingTemp", 0);
                                        jSONObject.put("timeSpan", span(i5));
                                        jSONObject.put("ventilateStatus", 2);
                                        put(context2, "last_params", jSONObject.toString());
                                        Log.w(TAG, "ac schedule send " + jSONObject);
                                        if (z) {
                                            try {
                                                put(context2, "last_result_at", fmt(System.currentTimeMillis()));
                                                put(context2, "last_result", "dry_run: skipped send");
                                                Log.w(TAG, "ac schedule dry run, skip send");
                                                try {
                                                    Unit unit = Unit.INSTANCE;
                                                    try {
                                                        SharedPreferences sharedPreferences4 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                                        if (Intrinsics.areEqual(sharedPreferences4.getString("repeat", "ONCE"), "ONCE")) {
                                                            sharedPreferences4.edit().putBoolean("enabled", false).apply();
                                                        }
                                                        AcScheduler.INSTANCE.apply(context2);
                                                    } catch (Throwable th) {
                                                        Log.w(TAG, str7, th);
                                                    }
                                                    put(context2, str2, fmt(System.currentTimeMillis()));
                                                    if (pendingResult != null) {
                                                        try {
                                                            pendingResult.finish();
                                                        } catch (Throwable unused7) {
                                                        }
                                                    }
                                                    if (wakeLock != null) {
                                                        try {
                                                            wakeLock.release();
                                                        } catch (Throwable unused8) {
                                                        }
                                                    }
                                                    return unit;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    str4 = str2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str3 = str2;
                                                String str11 = str3;
                                                acDiag = this;
                                                str8 = "enabled";
                                                str2 = str11;
                                                pendingResult2 = pendingResult;
                                                wakeLockNewWakeLock = wakeLock;
                                                i = 0;
                                                Log.w(TAG, "ac schedule exception", th);
                                                acDiag.put(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                                                if (i != 0) {
                                                    sharedPreferences2 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                                    if (Intrinsics.areEqual(sharedPreferences2.getString("repeat", "ONCE"), "ONCE")) {
                                                        sharedPreferences2.edit().putBoolean(str8, false).apply();
                                                    }
                                                }
                                                AcScheduler.INSTANCE.apply(context2);
                                                acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                                                if (pendingResult2 != null) {
                                                    pendingResult2.finish();
                                                }
                                                if (wakeLockNewWakeLock != null) {
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        } else {
                                            str10 = str2;
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            CarController carController = CarController.INSTANCE;
                                            ControlCommand controlCommand = ControlCommand.AC_ON;
                                            str2 = str10;
                                            C03481 c03483 = c03482;
                                            c03483.L$0 = this;
                                            c03483.L$1 = context2;
                                            c03483.L$2 = pendingResult;
                                            try {
                                                c03483.L$3 = wakeLock;
                                                wakeLock = wakeLock;
                                                c03483.I$0 = 0;
                                                c03483.J$0 = jCurrentTimeMillis;
                                                c03483.label = 1;
                                                Object objSend = carController.send(controlCommand, jSONObject, c03483);
                                                if (objSend == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                acDiag = this;
                                                obj = objSend;
                                                i = 0;
                                                pendingResult2 = pendingResult;
                                                controlResult = (ControlResult) obj;
                                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                str5 = "null";
                                                if (controlResult != null) {
                                                    cls = controlResult.getClass();
                                                    if (cls != null) {
                                                        str6 = "null";
                                                    } else {
                                                        str6 = "null";
                                                    }
                                                } else {
                                                    str6 = "null";
                                                }
                                                if (controlResult != null) {
                                                    string2 = controlResult.toString();
                                                    if (string2 != null) {
                                                        str5 = string2;
                                                    }
                                                }
                                                acDiag.put(context2, "last_result_at", acDiag.fmt(System.currentTimeMillis()));
                                                acDiag.put(context2, "last_result", str6 + " " + str5);
                                                acDiag.put(context2, "last_cost_ms", String.valueOf(jCurrentTimeMillis2));
                                                string3 = CarController.INSTANCE.getState().getValue().toString();
                                                acDiag.put(context2, "last_state_after", string3);
                                                value2 = CarController.INSTANCE.getStatus().getValue();
                                                acDiag.put(context2, "last_status_after", value2);
                                                Log.w(TAG, "ac schedule result " + jCurrentTimeMillis2 + "ms " + str6 + " " + str5);
                                                sharedPreferences3 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                                if (Intrinsics.areEqual(sharedPreferences3.getString("repeat", "ONCE"), "ONCE")) {
                                                    sharedPreferences3.edit().putBoolean("enabled", false).apply();
                                                }
                                                AcScheduler.INSTANCE.apply(context2);
                                                acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                                                if (pendingResult2 != 0) {
                                                    pendingResult2.finish();
                                                }
                                                if (wakeLock != null) {
                                                    wakeLock.release();
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                wakeLock = wakeLock;
                                                str2 = str2;
                                                i = 0;
                                                acDiag = this;
                                                pendingResult2 = pendingResult;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        str8 = "enabled";
                                        str2 = str10;
                                        i = 0;
                                        acDiag = this;
                                        pendingResult2 = pendingResult;
                                    }
                                    str2 = str2;
                                    i = 0;
                                    acDiag = this;
                                    pendingResult2 = pendingResult;
                                    wakeLockNewWakeLock = wakeLock;
                                    Log.w(TAG, "ac schedule exception", th);
                                    acDiag.put(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                                    if (i != 0) {
                                        sharedPreferences2 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                        if (Intrinsics.areEqual(sharedPreferences2.getString("repeat", "ONCE"), "ONCE")) {
                                            sharedPreferences2.edit().putBoolean(str8, false).apply();
                                        }
                                    }
                                    AcScheduler.INSTANCE.apply(context2);
                                    acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                                    if (pendingResult2 != null) {
                                        pendingResult2.finish();
                                    }
                                    if (wakeLockNewWakeLock != null) {
                                    }
                                } else {
                                    try {
                                        put(context2, "last_result", "skipped: enabled=false");
                                        Log.w(TAG, "ac schedule skip (disabled)");
                                        try {
                                            Unit unit2 = Unit.INSTANCE;
                                            try {
                                                SharedPreferences sharedPreferences5 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                                if (Intrinsics.areEqual(sharedPreferences5.getString("repeat", "ONCE"), "ONCE")) {
                                                    sharedPreferences5.edit().putBoolean("enabled", false).apply();
                                                }
                                                AcScheduler.INSTANCE.apply(context2);
                                            } catch (Throwable th6) {
                                                Log.w(TAG, "ac schedule rearm failed", th6);
                                            }
                                            put(context2, str2, fmt(System.currentTimeMillis()));
                                            if (pendingResult != null) {
                                                try {
                                                    pendingResult.finish();
                                                } catch (Throwable unused9) {
                                                }
                                            }
                                            if (wakeLock != null) {
                                                try {
                                                    wakeLock.release();
                                                } catch (Throwable unused10) {
                                                }
                                            }
                                            return unit2;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            str4 = str2;
                                            str7 = "ac schedule rearm failed";
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        str3 = str2;
                                        str7 = "ac schedule rearm failed";
                                        String str12 = str3;
                                        acDiag = this;
                                        str8 = "enabled";
                                        str2 = str12;
                                        pendingResult2 = pendingResult;
                                        wakeLockNewWakeLock = wakeLock;
                                        i = 0;
                                        Log.w(TAG, "ac schedule exception", th);
                                        acDiag.put(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                                        if (i != 0) {
                                            sharedPreferences2 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                            if (Intrinsics.areEqual(sharedPreferences2.getString("repeat", "ONCE"), "ONCE")) {
                                                sharedPreferences2.edit().putBoolean(str8, false).apply();
                                            }
                                        }
                                        AcScheduler.INSTANCE.apply(context2);
                                        acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                                        if (pendingResult2 != null) {
                                            pendingResult2.finish();
                                        }
                                        if (wakeLockNewWakeLock != null) {
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                                String str13 = str4;
                                acDiag = this;
                                str8 = "enabled";
                                str2 = str13;
                                pendingResult2 = pendingResult;
                                wakeLockNewWakeLock = wakeLock;
                                i = 1;
                            } catch (Throwable th9) {
                                th = th9;
                                str7 = "ac schedule rearm failed";
                            }
                            i2 = sharedPreferences.getInt("tempC", 24);
                        } catch (Throwable th10) {
                            th = th10;
                            str7 = "ac schedule rearm failed";
                        }
                        z2 = sharedPreferences.getBoolean("enabled", false);
                        wakeLock = wakeLockNewWakeLock;
                    } catch (Throwable th11) {
                        th = th11;
                        str2 = str2;
                        i = 0;
                        acDiag = this;
                        pendingResult2 = pendingResult;
                    }
                    sharedPreferences = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                    str2 = str;
                } catch (Throwable th12) {
                    th = th12;
                    str2 = str;
                }
                Log.w(TAG, "ac schedule exception", th);
                acDiag.put(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                if (i != 0) {
                    sharedPreferences2 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                    if (Intrinsics.areEqual(sharedPreferences2.getString("repeat", "ONCE"), "ONCE")) {
                        sharedPreferences2.edit().putBoolean(str8, false).apply();
                    }
                }
                AcScheduler.INSTANCE.apply(context2);
                acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j = c03481.J$0;
                int i6 = c03481.I$0;
                wakeLockNewWakeLock = (PowerManager.WakeLock) c03481.L$3;
                BroadcastReceiver.PendingResult pendingResult3 = (BroadcastReceiver.PendingResult) c03481.L$2;
                Context context3 = (Context) c03481.L$1;
                acDiag = (AcDiag) c03481.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                    obj = obj2;
                    str2 = "last_finish_at";
                    jCurrentTimeMillis = j;
                    context2 = context3;
                    i = i6;
                    wakeLock = wakeLockNewWakeLock;
                    pendingResult2 = pendingResult3;
                    str7 = "ac schedule rearm failed";
                    try {
                        controlResult = (ControlResult) obj;
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                        str5 = "null";
                        if (controlResult != null) {
                            try {
                                cls = controlResult.getClass();
                                if (cls != null || (simpleName = cls.getSimpleName()) == null) {
                                    str6 = "null";
                                } else {
                                    str6 = simpleName;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                str8 = "enabled";
                                wakeLockNewWakeLock = wakeLock;
                                str2 = str2;
                                try {
                                    Log.w(TAG, "ac schedule exception", th);
                                    acDiag.put(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                                    if (i != 0) {
                                        try {
                                            sharedPreferences2 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                            if (Intrinsics.areEqual(sharedPreferences2.getString("repeat", "ONCE"), "ONCE")) {
                                                sharedPreferences2.edit().putBoolean(str8, false).apply();
                                            }
                                        } catch (Throwable th14) {
                                            Log.w(TAG, str7, th14);
                                        }
                                    }
                                    AcScheduler.INSTANCE.apply(context2);
                                    acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                                    if (pendingResult2 != null) {
                                        try {
                                            pendingResult2.finish();
                                        } catch (Throwable unused11) {
                                        }
                                    }
                                    if (wakeLockNewWakeLock != null) {
                                    }
                                    return Unit.INSTANCE;
                                } finally {
                                    if (i != 0) {
                                        try {
                                            SharedPreferences sharedPreferences6 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                            if (Intrinsics.areEqual(sharedPreferences6.getString("repeat", "ONCE"), "ONCE")) {
                                                sharedPreferences6.edit().putBoolean(str8, false).apply();
                                            }
                                        } catch (Throwable th15) {
                                            Log.w(TAG, str7, th15);
                                            acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                                            if (pendingResult2 != null) {
                                                try {
                                                    pendingResult2.finish();
                                                } catch (Throwable unused12) {
                                                }
                                            }
                                            if (wakeLockNewWakeLock != null) {
                                                try {
                                                    wakeLockNewWakeLock.release();
                                                } catch (Throwable unused13) {
                                                }
                                            }
                                        }
                                    }
                                    AcScheduler.INSTANCE.apply(context2);
                                    acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                                    if (pendingResult2 != null) {
                                        pendingResult2.finish();
                                    }
                                    if (wakeLockNewWakeLock != null) {
                                        wakeLockNewWakeLock.release();
                                    }
                                }
                            }
                        } else {
                            str6 = "null";
                        }
                        if (controlResult != null) {
                            try {
                                string2 = controlResult.toString();
                                if (string2 != null) {
                                    str5 = string2;
                                }
                            } catch (Throwable th16) {
                                th = th16;
                                str8 = "enabled";
                                wakeLockNewWakeLock = wakeLock;
                                str2 = str2;
                                Log.w(TAG, "ac schedule exception", th);
                                acDiag.put(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                                if (i != 0) {
                                    sharedPreferences2 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                    if (Intrinsics.areEqual(sharedPreferences2.getString("repeat", "ONCE"), "ONCE")) {
                                        sharedPreferences2.edit().putBoolean(str8, false).apply();
                                    }
                                }
                                AcScheduler.INSTANCE.apply(context2);
                                acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                                if (pendingResult2 != null) {
                                    pendingResult2.finish();
                                }
                                if (wakeLockNewWakeLock != null) {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        try {
                            acDiag.put(context2, "last_result_at", acDiag.fmt(System.currentTimeMillis()));
                            acDiag.put(context2, "last_result", str6 + " " + str5);
                            acDiag.put(context2, "last_cost_ms", String.valueOf(jCurrentTimeMillis3));
                            try {
                                string3 = CarController.INSTANCE.getState().getValue().toString();
                            } catch (Throwable unused14) {
                                string3 = "?";
                            }
                            acDiag.put(context2, "last_state_after", string3);
                            try {
                                value2 = CarController.INSTANCE.getStatus().getValue();
                            } catch (Throwable unused15) {
                                value2 = "";
                            }
                            acDiag.put(context2, "last_status_after", value2);
                            Log.w(TAG, "ac schedule result " + jCurrentTimeMillis3 + "ms " + str6 + " " + str5);
                            try {
                                sharedPreferences3 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                if (Intrinsics.areEqual(sharedPreferences3.getString("repeat", "ONCE"), "ONCE")) {
                                    sharedPreferences3.edit().putBoolean("enabled", false).apply();
                                }
                                AcScheduler.INSTANCE.apply(context2);
                            } catch (Throwable th17) {
                                Log.w(TAG, str7, th17);
                            }
                            acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                            if (pendingResult2 != 0) {
                                try {
                                    pendingResult2.finish();
                                } catch (Throwable unused16) {
                                }
                            }
                            if (wakeLock != null) {
                                wakeLock.release();
                            }
                        } catch (Throwable th18) {
                            th = th18;
                            str8 = "enabled";
                            pendingResult2 = pendingResult2;
                            wakeLockNewWakeLock = wakeLock;
                            Log.w(TAG, "ac schedule exception", th);
                            acDiag.put(context2, "last_error", th.getClass().getName() + ": " + th.getMessage());
                            if (i != 0) {
                                sharedPreferences2 = context2.getSharedPreferences("byd_lite_ac_schedule", 0);
                                if (Intrinsics.areEqual(sharedPreferences2.getString("repeat", "ONCE"), "ONCE")) {
                                    sharedPreferences2.edit().putBoolean(str8, false).apply();
                                }
                            }
                            AcScheduler.INSTANCE.apply(context2);
                            acDiag.put(context2, str2, acDiag.fmt(System.currentTimeMillis()));
                            if (pendingResult2 != null) {
                                pendingResult2.finish();
                            }
                            if (wakeLockNewWakeLock != null) {
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        pendingResult2 = pendingResult2;
                        str8 = "enabled";
                    }
                } catch (Throwable th20) {
                    th = th20;
                    str8 = "enabled";
                    context2 = context3;
                    str2 = "last_finish_at";
                    i = i6;
                    pendingResult2 = pendingResult3;
                    str7 = "ac schedule rearm failed";
                }
            }
        } catch (Throwable unused17) {
        }
        return Unit.INSTANCE;
    }
}
