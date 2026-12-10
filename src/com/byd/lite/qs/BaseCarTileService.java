package com.byd.lite.qs;

import android.graphics.drawable.Icon;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import androidx.core.view.MotionEventCompat;
import com.byd.lite.data.CarController;
import com.byd.lite.data.ControlCommand;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: BaseCarTileService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH$J\u000e\u0010\r\u001a\u00020\tH¤@¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\tH$J \u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0004J\u000e\u0010\u0017\u001a\u00020\tH\u0084@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0018\u001a\u00020\tH\u0084@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0019\u001a\u00020\tH\u0084@¢\u0006\u0002\u0010\u000eJ\b\u0010\u001a\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001b"}, d2 = {"Lcom/byd/lite/qs/BaseCarTileService;", "Landroid/service/quicksettings/TileService;", "<init>", "()V", "job", "Lkotlinx/coroutines/CompletableJob;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onStartListening", "", "onTileAdded", "onClick", "onOptimisticToggle", "sendCommand", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTile", "apply", "id", "", "active", "", "label", "", "toggleLock", "toggleAc", "findCar", "onDestroy", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class BaseCarTileService extends TileService {
    public static final int $stable = 8;
    private final CompletableJob job;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: com.byd.lite.qs.BaseCarTileService$findCar$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseCarTileService.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.qs.BaseCarTileService", f = "BaseCarTileService.kt", i = {}, l = {79}, m = "findCar", n = {}, nl = {80}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseCarTileService.this.findCar(this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.qs.BaseCarTileService$toggleAc$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseCarTileService.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.qs.BaseCarTileService", f = "BaseCarTileService.kt", i = {0}, l = {75}, m = "toggleAc", n = {DebugKt.DEBUG_PROPERTY_VALUE_ON}, nl = {76}, s = {"Z$0"}, v = 2)
    static final class C03431 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C03431(Continuation<? super C03431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseCarTileService.this.toggleAc(this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.qs.BaseCarTileService$toggleLock$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseCarTileService.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.qs.BaseCarTileService", f = "BaseCarTileService.kt", i = {0}, l = {70}, m = "toggleLock", n = {"locked"}, nl = {71}, s = {"Z$0"}, v = 2)
    static final class C03441 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C03441(Continuation<? super C03441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseCarTileService.this.toggleLock(this);
        }
    }

    protected abstract void onOptimisticToggle();

    protected abstract Object sendCommand(Continuation<? super Unit> continuation);

    protected abstract void updateTile();

    public BaseCarTileService() {
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.job = completableJobSupervisorJob$default;
        this.scope = CoroutineScopeKt.CoroutineScope(completableJobSupervisorJob$default.plus(Dispatchers.getMain().getImmediate()));
    }

    @Override // android.service.quicksettings.TileService
    public void onStartListening() {
        super.onStartListening();
        CarController.INSTANCE.ensureInit(this);
        updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public void onTileAdded() {
        super.onTileAdded();
        CarController.INSTANCE.ensureInit(this);
        updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public void onClick() {
        super.onClick();
        CarController.INSTANCE.ensureInit(this);
        if (CarController.INSTANCE.getBusy().getValue().booleanValue()) {
            return;
        }
        onOptimisticToggle();
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C03421(null), 3, null);
    }

    /* JADX INFO: renamed from: com.byd.lite.qs.BaseCarTileService$onClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseCarTileService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.byd.lite.qs.BaseCarTileService$onClick$1", f = "BaseCarTileService.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, nl = {MotionEventCompat.AXIS_GENERIC_16}, s = {}, v = 2)
    static final class C03421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C03421(Continuation<? super C03421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseCarTileService.this.new C03421(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BaseCarTileService.this.sendCommand(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseCarTileService.this.updateTile();
            return Unit.INSTANCE;
        }
    }

    protected final void apply(int id, boolean active, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            return;
        }
        qsTile.setState(active ? 2 : 1);
        qsTile.setLabel(label);
        qsTile.setIcon(Icon.createWithResource(this, id));
        qsTile.updateTile();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    protected final Object toggleLock(Continuation<? super Unit> continuation) {
        C03441 c03441;
        if (continuation instanceof C03441) {
            c03441 = (C03441) continuation;
            if ((c03441.label & Integer.MIN_VALUE) != 0) {
                c03441.label -= Integer.MIN_VALUE;
            } else {
                c03441 = new C03441(continuation);
            }
        } else {
            c03441 = new C03441(continuation);
        }
        C03441 c03442 = c03441;
        Object obj = c03442.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03442.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean locked = CarController.INSTANCE.currentState().getLocked();
            CarController carController = CarController.INSTANCE;
            ControlCommand controlCommand = locked ? ControlCommand.UNLOCK : ControlCommand.LOCK;
            c03442.Z$0 = locked;
            c03442.label = 1;
            if (CarController.send$default(carController, controlCommand, null, c03442, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z = c03442.Z$0;
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    protected final Object toggleAc(Continuation<? super Unit> continuation) {
        C03431 c03431;
        if (continuation instanceof C03431) {
            c03431 = (C03431) continuation;
            if ((c03431.label & Integer.MIN_VALUE) != 0) {
                c03431.label -= Integer.MIN_VALUE;
            } else {
                c03431 = new C03431(continuation);
            }
        } else {
            c03431 = new C03431(continuation);
        }
        C03431 c03432 = c03431;
        Object obj = c03432.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03432.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean acOn = CarController.INSTANCE.currentState().getAcOn();
            CarController carController = CarController.INSTANCE;
            ControlCommand controlCommand = acOn ? ControlCommand.AC_OFF : ControlCommand.AC_ON;
            c03432.Z$0 = acOn;
            c03432.label = 1;
            if (CarController.send$default(carController, controlCommand, null, c03432, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z = c03432.Z$0;
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    protected final Object findCar(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CarController carController = CarController.INSTANCE;
            ControlCommand controlCommand = ControlCommand.FIND_CAR;
            anonymousClass2.label = 1;
            if (CarController.send$default(carController, controlCommand, null, anonymousClass2, 2, null) == coroutine_suspended) {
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

    @Override // android.service.quicksettings.TileService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        Job.DefaultImpls.cancel$default((Job) this.job, (CancellationException) null, 1, (Object) null);
    }
}
