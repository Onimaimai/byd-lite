package com.byd.lite.data;

import android.content.Context;
import androidx.compose.runtime.GapComposerKt;
import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import com.byd.lite.data.cloud.CloudCarDataSource;
import com.byd.lite.data.cloud.CloudConfig;
import com.byd.lite.data.cloud.CloudConfigStore;
import com.byd.lite.data.cloud.SourceMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CarController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020\u0007J\u0018\u0010*\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020\u000eJ\u000e\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\u000eJ\u0006\u0010.\u001a\u00020#J\b\u0010/\u001a\u00020#H\u0002J\"\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\n\b\u0002\u00108\u001a\u0004\u0018\u000109H\u0086@¢\u0006\u0002\u0010:J\u001e\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e\u0018\u00010<2\u0006\u00106\u001a\u000207H\u0002J\u000e\u0010=\u001a\u00020#H\u0086@¢\u0006\u0002\u0010>J\u000e\u0010?\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010>J\u000e\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u00020BJ\u0006\u0010C\u001a\u00020\u001eJ\u0006\u0010D\u001a\u00020\u001eJ\u0010\u0010E\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\u001eH\u0002J\u0010\u0010G\u001a\u0002092\u0006\u0010H\u001a\u00020\u0011H\u0002J\u0006\u0010I\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0013¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R.\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0011\u00100\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b2\u00103Ê\u0001\f\bK\u0012\b\bL\u0012\u0004\b\u0003\u0010\u0002¨\u0006J"}, d2 = {"Lcom/byd/lite/data/CarController;", "", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "appContext", "Landroid/content/Context;", "source", "Lcom/byd/lite/data/CarDataSource;", "collectJob", "Lkotlinx/coroutines/Job;", "pollJob", "foreground", "", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/byd/lite/data/VehicleState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_mode", "Lcom/byd/lite/data/cloud/SourceMode;", "mode", "getMode", "_busy", "busy", "getBusy", "_status", "", NotificationCompat.CATEGORY_STATUS, "getStatus", "onStateChanged", "Lkotlin/Function2;", "", "getOnStateChanged", "()Lkotlin/jvm/functions/Function2;", "setOnStateChanged", "(Lkotlin/jvm/functions/Function2;)V", "ensureInit", "context", "switchSource", "persist", "setForeground", "value", "applyPollingConfig", "updatePolling", "capabilities", "Lcom/byd/lite/data/VehicleCapabilities;", "getCapabilities", "()Lcom/byd/lite/data/VehicleCapabilities;", "send", "Lcom/byd/lite/data/ControlResult;", "command", "Lcom/byd/lite/data/ControlCommand;", "params", "Lorg/json/JSONObject;", "(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expectedState", "Lkotlin/Function1;", "refresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testCloud", "setAcTemp", "tempC", "", "cloudDebugText", "cloudDebugJson", "parseOrRaw", "text", "snapshotJson", "s", "currentState", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CarController {
    public static final int $stable = 0;
    private static final MutableStateFlow<Boolean> _busy;
    private static final MutableStateFlow<SourceMode> _mode;
    private static final MutableStateFlow<VehicleState> _state;
    private static final MutableStateFlow<String> _status;
    private static Context appContext;
    private static final StateFlow<Boolean> busy;
    private static Job collectJob;
    private static final StateFlow<SourceMode> mode;
    private static Function2<? super Context, ? super VehicleState, Unit> onStateChanged;
    private static Job pollJob;
    private static CarDataSource source;
    private static final StateFlow<VehicleState> state;
    private static final StateFlow<String> status;
    public static final CarController INSTANCE = new CarController();
    public static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    private static boolean foreground = true;

    /* JADX INFO: compiled from: CarController.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SourceMode.values().length];
            try {
                iArr[SourceMode.Mock.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SourceMode.Cloud.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ControlCommand.values().length];
            try {
                iArr2[ControlCommand.LOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ControlCommand.UNLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ControlCommand.AC_ON.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ControlCommand.AC_OFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ControlCommand.SHUTDOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ControlCommand.TRUNK_OPEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ControlCommand.TRUNK_CLOSE.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ControlCommand.WINDOW_OPEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ControlCommand.WINDOW_CLOSE.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ControlCommand.SKY_VENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.CarController$send$1, reason: invalid class name */
    /* JADX INFO: compiled from: CarController.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.CarController", f = "CarController.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {124, 134, 140, 141}, m = "send", n = {"command", "params", "src", "command", "params", "src", "result", "successMessage", "expect", "$this$send_u24lambda_u240", "command", "params", "src", "result", "successMessage", "expect", "matched", "attempt", "command", "params", "src", "result", "successMessage", "expect", "$this$send_u24lambda_u241", "matched", "attempt"}, nl = {GapComposerKt.nodeKey, 134, 141, 141}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CarController.this.send(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.CarController$testCloud$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CarController.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.CarController", f = "CarController.kt", i = {0, 0}, l = {177}, m = "testCloud", n = {"src", "before"}, nl = {178}, s = {"L$0", "J$0"}, v = 2)
    static final class C03311 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03311(Continuation<? super C03311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CarController.this.testCloud(this);
        }
    }

    private CarController() {
    }

    static {
        MutableStateFlow<VehicleState> MutableStateFlow = StateFlowKt.MutableStateFlow(new VehicleState(null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870911, null));
        _state = MutableStateFlow;
        state = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<SourceMode> MutableStateFlow2 = StateFlowKt.MutableStateFlow(SourceMode.Mock);
        _mode = MutableStateFlow2;
        mode = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<Boolean> MutableStateFlow3 = StateFlowKt.MutableStateFlow(false);
        _busy = MutableStateFlow3;
        busy = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow<String> MutableStateFlow4 = StateFlowKt.MutableStateFlow("");
        _status = MutableStateFlow4;
        status = FlowKt.asStateFlow(MutableStateFlow4);
    }

    public final StateFlow<VehicleState> getState() {
        return state;
    }

    public final StateFlow<SourceMode> getMode() {
        return mode;
    }

    public final StateFlow<Boolean> getBusy() {
        return busy;
    }

    public final StateFlow<String> getStatus() {
        return status;
    }

    public final Function2<Context, VehicleState, Unit> getOnStateChanged() {
        return onStateChanged;
    }

    public final void setOnStateChanged(Function2<? super Context, ? super VehicleState, Unit> function2) {
        onStateChanged = function2;
    }

    public final synchronized void ensureInit(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (source != null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        appContext = applicationContext;
        CloudConfigStore cloudConfigStore = CloudConfigStore.INSTANCE;
        Intrinsics.checkNotNull(applicationContext);
        cloudConfigStore.init(applicationContext);
        MutableStateFlow<VehicleState> mutableStateFlow = _state;
        VehicleState vehicleStateLoad = SnapshotStore.INSTANCE.load(applicationContext);
        if (vehicleStateLoad == null) {
            vehicleStateLoad = new VehicleState(null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870911, null);
        }
        mutableStateFlow.setValue(vehicleStateLoad);
        switchSource(CloudConfigStore.INSTANCE.getMode(), false);
    }

    public static /* synthetic */ void switchSource$default(CarController carController, SourceMode sourceMode, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        carController.switchSource(sourceMode, z);
    }

    public final synchronized void switchSource(SourceMode mode2, boolean persist) {
        MockCarDataSource mockCarDataSource;
        Intrinsics.checkNotNullParameter(mode2, "mode");
        Context context = appContext;
        if (context == null) {
            return;
        }
        Job job = collectJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[mode2.ordinal()];
        if (i == 1) {
            mockCarDataSource = new MockCarDataSource(_state.getValue());
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            mockCarDataSource = new CloudCarDataSource(_state.getValue(), context, new Function0() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CloudConfigStore.INSTANCE.getConfig();
                }
            });
        }
        source = mockCarDataSource;
        _mode.setValue(mode2);
        if (persist) {
            CloudConfigStore.INSTANCE.setMode(context, mode2);
        }
        CoroutineScope coroutineScope = scope;
        collectJob = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C03301(mockCarDataSource, context, null), 3, null);
        if (mode2 == SourceMode.Cloud) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(mockCarDataSource, null), 3, null);
        }
        updatePolling();
    }

    /* JADX INFO: renamed from: com.byd.lite.data.CarController$switchSource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CarController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.byd.lite.data.CarController$switchSource$1", f = "CarController.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C03301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ CarDataSource $src;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03301(CarDataSource carDataSource, Context context, Continuation<? super C03301> continuation) {
            super(2, continuation);
            this.$src = carDataSource;
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03301(this.$src, this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<VehicleState> state = this.$src.getState();
                final Context context = this.$app;
                this.label = 1;
                if (state.collect(new FlowCollector() { // from class: com.byd.lite.data.CarController.switchSource.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((VehicleState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(VehicleState vehicleState, Continuation<? super Unit> continuation) {
                        CarController._state.setValue(vehicleState);
                        SnapshotStore.INSTANCE.save(context, vehicleState);
                        Function2<Context, VehicleState, Unit> onStateChanged = CarController.INSTANCE.getOnStateChanged();
                        if (onStateChanged != null) {
                            onStateChanged.invoke(context, vehicleState);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.CarController$switchSource$2, reason: invalid class name */
    /* JADX INFO: compiled from: CarController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.byd.lite.data.CarController$switchSource$2", f = "CarController.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarDataSource $src;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CarDataSource carDataSource, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$src = carDataSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$src, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$src.refresh(this) == coroutine_suspended) {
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

    public final void setForeground(boolean value) {
        foreground = value;
        updatePolling();
    }

    public final void applyPollingConfig() {
        Job job = pollJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        pollJob = null;
        updatePolling();
    }

    private final void updatePolling() {
        CloudConfig config = CloudConfigStore.INSTANCE.getConfig();
        if (_mode.getValue() == SourceMode.Cloud && config.getPollEnabled() && foreground) {
            Job job = pollJob;
            if (job == null || !job.isActive()) {
                pollJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C03321(((long) RangesKt.coerceIn(config.getPollIntervalSec(), 1, 3600)) * 1000, null), 3, null);
                return;
            }
            return;
        }
        Job job2 = pollJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        pollJob = null;
    }

    /* JADX INFO: renamed from: com.byd.lite.data.CarController$updatePolling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CarController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.byd.lite.data.CarController$updatePolling$1", f = "CarController.kt", i = {0, 1, 1}, l = {LocationRequestCompat.QUALITY_LOW_POWER, 105}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$invokeSuspend_u24lambda_u240"}, nl = {105, 105}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C03321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $interval;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03321(long j, Continuation<? super C03321> continuation) {
            super(2, continuation);
            this.$interval = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03321 c03321 = new C03321(this.$interval, continuation);
            c03321.L$0 = obj;
            return c03321;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003e  */
        /* JADX WARN: Code duplicated, block: B:20:0x004e A[Catch: all -> 0x001b, TRY_ENTER, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0017, B:25:0x0067, B:27:0x006b, B:20:0x004e, B:22:0x0056), top: B:30:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0056 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0017, B:25:0x0067, B:27:0x006b, B:20:0x004e, B:22:0x0056), top: B:30:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x006a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004c -> B:15:0x002c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x006a -> B:27:0x006b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r8.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L29
                if (r2 == r5) goto L25
                if (r2 != r4) goto L1d
                java.lang.Object r2 = r8.L$1
                kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1b
                goto L67
            L1b:
                r9 = move-exception
                goto L6f
            L1d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L25:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L3e
            L29:
                kotlin.ResultKt.throwOnFailure(r9)
            L2c:
                long r6 = r8.$interval
                r9 = r8
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                r8.L$0 = r0
                r8.L$1 = r3
                r8.label = r5
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r9)
                if (r9 != r1) goto L3e
                goto L66
            L3e:
                kotlinx.coroutines.flow.MutableStateFlow r9 = com.byd.lite.data.CarController.access$get_busy$p()
                java.lang.Object r9 = r9.getValue()
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 != 0) goto L2c
                kotlin.Result$Companion r9 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L1b
                com.byd.lite.data.CarDataSource r9 = com.byd.lite.data.CarController.access$getSource$p()     // Catch: java.lang.Throwable -> L1b
                if (r9 == 0) goto L6a
                r8.L$0 = r0     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L1b
                r8.L$1 = r2     // Catch: java.lang.Throwable -> L1b
                r8.label = r4     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r9 = r9.refresh(r8)     // Catch: java.lang.Throwable -> L1b
                if (r9 != r1) goto L67
            L66:
                return r1
            L67:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1b
                goto L6b
            L6a:
                r9 = r3
            L6b:
                kotlin.Result.m8649constructorimpl(r9)     // Catch: java.lang.Throwable -> L1b
                goto L2c
            L6f:
                kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
                java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
                kotlin.Result.m8649constructorimpl(r9)
                goto L2c
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byd.lite.data.CarController.C03321.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final VehicleCapabilities getCapabilities() {
        VehicleCapabilities capabilities;
        CarDataSource carDataSource = source;
        return (carDataSource == null || (capabilities = carDataSource.getCapabilities()) == null) ? VehicleCapabilities.INSTANCE.getDefault() : capabilities;
    }

    public static /* synthetic */ Object send$default(CarController carController, ControlCommand controlCommand, JSONObject jSONObject, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        return carController.send(controlCommand, jSONObject, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:21|22|23|92|70|(1:73)|72) */
    /* JADX WARN: Code duplicated, block: B:65:0x01f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x0254  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x025c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x025d, code lost:
    
        r3 = r13;
        r13 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x025f, code lost:
    
        r2 = kotlin.Result.INSTANCE;
        kotlin.Result.m8649constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0254 -> B:74:0x0256). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object send(com.byd.lite.data.ControlCommand r18, org.json.JSONObject r19, kotlin.coroutines.Continuation<? super com.byd.lite.data.ControlResult> r20) {
        /*
            Method dump skipped, instruction units count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byd.lite.data.CarController.send(com.byd.lite.data.ControlCommand, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Function1<VehicleState, Boolean> expectedState(ControlCommand command) {
        switch (WhenMappings.$EnumSwitchMapping$1[command.ordinal()]) {
            case 1:
                return new Function1() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CarController.expectedState$lambda$0((VehicleState) obj));
                    }
                };
            case 2:
                return new Function1() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CarController.expectedState$lambda$1((VehicleState) obj));
                    }
                };
            case 3:
                return new Function1() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CarController.expectedState$lambda$2((VehicleState) obj));
                    }
                };
            case 4:
                return new Function1() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CarController.expectedState$lambda$3((VehicleState) obj));
                    }
                };
            case 5:
                return new Function1() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CarController.expectedState$lambda$4((VehicleState) obj));
                    }
                };
            case 6:
                return new Function1() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CarController.expectedState$lambda$5((VehicleState) obj));
                    }
                };
            case 7:
                return new Function1() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CarController.expectedState$lambda$6((VehicleState) obj));
                    }
                };
            case 8:
                return new Function1() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CarController.expectedState$lambda$7((VehicleState) obj));
                    }
                };
            case 9:
                return new Function1() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CarController.expectedState$lambda$8((VehicleState) obj));
                    }
                };
            case 10:
                return new Function1() { // from class: com.byd.lite.data.CarController$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CarController.expectedState$lambda$9((VehicleState) obj));
                    }
                };
            default:
                return null;
        }
    }

    static final boolean expectedState$lambda$0(VehicleState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getLocked();
    }

    static final boolean expectedState$lambda$1(VehicleState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return !s.getLocked();
    }

    static final boolean expectedState$lambda$2(VehicleState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getAcOn();
    }

    static final boolean expectedState$lambda$3(VehicleState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return !s.getAcOn();
    }

    static final boolean expectedState$lambda$4(VehicleState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return !s.getAcOn();
    }

    static final boolean expectedState$lambda$5(VehicleState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getTrunkOpen();
    }

    static final boolean expectedState$lambda$6(VehicleState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return !s.getTrunkOpen();
    }

    static final boolean expectedState$lambda$7(VehicleState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getWindowsOpen();
    }

    static final boolean expectedState$lambda$8(VehicleState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return !s.getWindowsOpen();
    }

    static final boolean expectedState$lambda$9(VehicleState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getSkyWindowOpen();
    }

    public final Object refresh(Continuation<? super Unit> continuation) {
        if (_busy.getValue().booleanValue()) {
            return Unit.INSTANCE;
        }
        CarDataSource carDataSource = source;
        if (carDataSource == null) {
            return Unit.INSTANCE;
        }
        Object objRefresh = carDataSource.refresh(continuation);
        return objRefresh == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRefresh : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object testCloud(Continuation<? super String> continuation) {
        C03311 c03311;
        CarDataSource carDataSource;
        long j;
        if (continuation instanceof C03311) {
            c03311 = (C03311) continuation;
            if ((c03311.label & Integer.MIN_VALUE) != 0) {
                c03311.label -= Integer.MIN_VALUE;
            } else {
                c03311 = new C03311(continuation);
            }
        } else {
            c03311 = new C03311(continuation);
        }
        Object obj = c03311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03311.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CarDataSource carDataSource2 = source;
            if (!(carDataSource2 instanceof CloudCarDataSource)) {
                return "当前不是云端数据源";
            }
            CloudCarDataSource cloudCarDataSource = (CloudCarDataSource) carDataSource2;
            long updatedAt = cloudCarDataSource.getState().getValue().getUpdatedAt();
            c03311.L$0 = carDataSource2;
            c03311.J$0 = updatedAt;
            c03311.label = 1;
            if (cloudCarDataSource.refresh(c03311) == coroutine_suspended) {
                return coroutine_suspended;
            }
            carDataSource = carDataSource2;
            j = updatedAt;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c03311.J$0;
            carDataSource = (CarDataSource) c03311.L$0;
            ResultKt.throwOnFailure(obj);
        }
        CloudCarDataSource cloudCarDataSource2 = (CloudCarDataSource) carDataSource;
        String lastError = cloudCarDataSource2.getLastError();
        if (lastError != null) {
            return "失败：" + lastError;
        }
        return cloudCarDataSource2.getState().getValue().getUpdatedAt() != j ? "连接成功" : "未获取到数据";
    }

    public final void setAcTemp(double tempC) {
        CarDataSource carDataSource = source;
        MockCarDataSource mockCarDataSource = carDataSource instanceof MockCarDataSource ? (MockCarDataSource) carDataSource : null;
        if (mockCarDataSource != null) {
            mockCarDataSource.setAcTemp(tempC);
        }
    }

    public final String cloudDebugText() {
        CarDataSource carDataSource = source;
        CloudCarDataSource cloudCarDataSource = carDataSource instanceof CloudCarDataSource ? (CloudCarDataSource) carDataSource : null;
        if (cloudCarDataSource == null) {
            return "当前不是云端数据源";
        }
        StringBuilder sb = new StringBuilder();
        String lastError = cloudCarDataSource.getLastError();
        if (lastError != null) {
            sb.append("最近错误：").append(lastError).append("\n\n");
        }
        StringBuilder sbAppend = sb.append("— 车辆列表 —\n");
        String rawVehicles = cloudCarDataSource.getRawVehicles();
        if (StringsKt.isBlank(rawVehicles)) {
            rawVehicles = "(空)";
        }
        sbAppend.append(rawVehicles).append("\n\n— 状态原始数据(getStatusNow) —\n");
        String rawStatus = cloudCarDataSource.getRawStatus();
        sb.append(StringsKt.isBlank(rawStatus) ? "(空)" : rawStatus);
        return sb.toString();
    }

    public final String cloudDebugJson() throws JSONException {
        CarDataSource carDataSource = source;
        CloudCarDataSource cloudCarDataSource = carDataSource instanceof CloudCarDataSource ? (CloudCarDataSource) carDataSource : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("app", "byd-lite");
        jSONObject.put("exportedAt", System.currentTimeMillis());
        jSONObject.put("exportedAtText", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()));
        if (cloudCarDataSource == null) {
            jSONObject.put("note", "当前不是云端数据源");
            jSONObject.put("snapshot", snapshotJson(currentState()));
            String string = jSONObject.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        Object lastError = cloudCarDataSource.getLastError();
        if (lastError == null) {
            lastError = JSONObject.NULL;
        }
        jSONObject.put("lastError", lastError);
        jSONObject.put("vehicleList", parseOrRaw(cloudCarDataSource.getRawVehicles()));
        jSONObject.put(NotificationCompat.CATEGORY_STATUS, parseOrRaw(cloudCarDataSource.getRawStatus()));
        jSONObject.put("snapshot", snapshotJson(currentState()));
        String string2 = jSONObject.toString(2);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    private final Object parseOrRaw(String text) {
        Object objM8649constructorimpl;
        String string = StringsKt.trim((CharSequence) text).toString();
        if (string.length() == 0) {
            Object NULL = JSONObject.NULL;
            Intrinsics.checkNotNullExpressionValue(NULL, "NULL");
            return NULL;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            CarController carController = this;
            objM8649constructorimpl = Result.m8649constructorimpl(StringsKt.startsWith$default(string, "[", false, 2, (Object) null) ? new JSONArray(string) : new JSONObject(string));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8649constructorimpl = Result.m8649constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m8652exceptionOrNullimpl(objM8649constructorimpl) == null ? objM8649constructorimpl : text;
    }

    private final JSONObject snapshotJson(VehicleState s) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("modelName", s.getModelName());
        jSONObject.put("plate", s.getPlate());
        jSONObject.put("vin", s.getVin());
        jSONObject.put("online", s.getOnline());
        jSONObject.put("locked", s.getLocked());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("frontLeft", s.getDoors().getFrontLeft());
        jSONObject2.put("frontRight", s.getDoors().getFrontRight());
        jSONObject2.put("rearLeft", s.getDoors().getRearLeft());
        jSONObject2.put("rearRight", s.getDoors().getRearRight());
        Unit unit = Unit.INSTANCE;
        jSONObject.put("doors", jSONObject2);
        jSONObject.put("windowsOpen", s.getWindowsOpen());
        jSONObject.put("trunkOpen", s.getTrunkOpen());
        jSONObject.put("skyWindowOpen", s.getSkyWindowOpen());
        jSONObject.put("batteryPercent", s.getBatteryPercent());
        jSONObject.put("rangeKm", s.getRangeKm());
        jSONObject.put("charging", s.getCharging());
        jSONObject.put("acOn", s.getAcOn());
        jSONObject.put("acTempC", s.getAcTempC());
        jSONObject.put("cycleMode", s.getCycleMode());
        jSONObject.put("insideTempC", s.getInsideTempC());
        jSONObject.put("outsideTempC", s.getOutsideTempC());
        jSONObject.put("tireFl", s.getTireFl());
        jSONObject.put("tireFr", s.getTireFr());
        jSONObject.put("tireRl", s.getTireRl());
        jSONObject.put("tireRr", s.getTireRr());
        jSONObject.put("odometerKm", s.getOdometerKm());
        jSONObject.put("updatedAt", s.getUpdatedAt());
        return jSONObject;
    }

    public final VehicleState currentState() {
        return _state.getValue();
    }
}
