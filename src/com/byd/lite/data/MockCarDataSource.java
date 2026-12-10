package com.byd.lite.data;

import androidx.core.view.MotionEventCompat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DelayKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: MockCarDataSource.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0013"}, d2 = {"Lcom/byd/lite/data/MockCarDataSource;", "Lcom/byd/lite/data/BaseCarDataSource;", "initial", "Lcom/byd/lite/data/VehicleState;", "<init>", "(Lcom/byd/lite/data/VehicleState;)V", "refresh", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "send", "Lcom/byd/lite/data/ControlResult;", "command", "Lcom/byd/lite/data/ControlCommand;", "params", "Lorg/json/JSONObject;", "(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAcTemp", "temp", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MockCarDataSource extends BaseCarDataSource {
    public static final int $stable = BaseCarDataSource.$stable;

    /* JADX INFO: compiled from: MockCarDataSource.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ControlCommand.values().length];
            try {
                iArr[ControlCommand.LOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ControlCommand.UNLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ControlCommand.AC_ON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ControlCommand.AC_OFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ControlCommand.SEAT_HEAT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ControlCommand.SEAT_VENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ControlCommand.WARM_BATTERY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ControlCommand.WINDOW_CLOSE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ControlCommand.WINDOW_OPEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ControlCommand.SKY_VENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ControlCommand.TRUNK_OPEN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ControlCommand.TRUNK_CLOSE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ControlCommand.SHUTDOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ControlCommand.FLASH.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ControlCommand.FIND_CAR.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[ControlCommand.CHARGE_L_OPEN.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[ControlCommand.CHARGE_L_CLOSE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[ControlCommand.CHARGE_R_OPEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[ControlCommand.CHARGE_R_CLOSE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[ControlCommand.WING_OPEN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[ControlCommand.WING_CLOSE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[ControlCommand.FRONT_HATCH_OPEN.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[ControlCommand.FRONT_HATCH_CLOSE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.MockCarDataSource$refresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: MockCarDataSource.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.MockCarDataSource", f = "MockCarDataSource.kt", i = {}, l = {13}, m = "refresh", n = {}, nl = {14}, s = {}, v = 2)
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
            return MockCarDataSource.this.refresh(this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.MockCarDataSource$send$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockCarDataSource.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.MockCarDataSource", f = "MockCarDataSource.kt", i = {0, 0}, l = {27}, m = "send", n = {"command", "params"}, nl = {MotionEventCompat.AXIS_RELATIVE_Y}, s = {"L$0", "L$1"}, v = 2)
    static final class C03331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03331(Continuation<? super C03331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockCarDataSource.this.send(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MockCarDataSource(VehicleState initial) {
        super(initial);
        Intrinsics.checkNotNullParameter(initial, "initial");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.byd.lite.data.CarDataSource
    public Object refresh(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        MockCarDataSource mockCarDataSource;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
                mockCarDataSource = this;
            } else {
                mockCarDataSource = this;
                anonymousClass1 = mockCarDataSource.new AnonymousClass1(continuation);
            }
        } else {
            mockCarDataSource = this;
            anonymousClass1 = mockCarDataSource.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.label = 1;
            if (DelayKt.delay(600L, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        VehicleState value = mockCarDataSource.getMutable().getValue();
        boolean charging = value.getCharging();
        int batteryPercent = value.getBatteryPercent();
        if (charging) {
            batteryPercent = RangesKt.coerceAtMost(batteryPercent + 1, 100);
        }
        mockCarDataSource.getMutable().setValue(VehicleState.copy$default(value, null, null, null, null, false, false, null, false, false, false, batteryPercent, (int) (((double) batteryPercent) * 6.24d), false, charging ? Random.INSTANCE.nextDouble(-5.0d, 5.0d) + 60.0d : 0.0d, false, 0.0d, 0, value.getAcOn() ? value.getAcTempC() + 0.3d : value.getInsideTempC(), 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, System.currentTimeMillis(), 268293119, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.byd.lite.data.CarDataSource
    public Object send(ControlCommand controlCommand, JSONObject jSONObject, Continuation<? super ControlResult> continuation) {
        C03331 c03331;
        MockCarDataSource mockCarDataSource;
        ControlCommand controlCommand2;
        if (continuation instanceof C03331) {
            c03331 = (C03331) continuation;
            if ((c03331.label & Integer.MIN_VALUE) != 0) {
                c03331.label -= Integer.MIN_VALUE;
                mockCarDataSource = this;
            } else {
                mockCarDataSource = this;
                c03331 = mockCarDataSource.new C03331(continuation);
            }
        } else {
            mockCarDataSource = this;
            c03331 = mockCarDataSource.new C03331(continuation);
        }
        Object obj = c03331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03331.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            controlCommand2 = controlCommand;
            c03331.L$0 = controlCommand2;
            c03331.L$1 = SpillingKt.nullOutSpilledVariable(jSONObject);
            c03331.label = 1;
            if (DelayKt.delay(700L, c03331) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ControlCommand controlCommand3 = (ControlCommand) c03331.L$0;
            ResultKt.throwOnFailure(obj);
            controlCommand2 = controlCommand3;
        }
        VehicleState value = mockCarDataSource.getMutable().getValue();
        switch (WhenMappings.$EnumSwitchMapping$0[controlCommand2.ordinal()]) {
            case 1:
                value = VehicleState.copy$default(value, null, null, null, null, false, true, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870879, null);
                break;
            case 2:
                value = VehicleState.copy$default(value, null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870879, null);
                break;
            case 3:
                value = VehicleState.copy$default(value, null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, true, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536854527, null);
                break;
            case 4:
                value = VehicleState.copy$default(value, null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536854527, null);
                break;
            case 5:
            case 6:
            case 7:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            case 8:
                value = VehicleState.copy$default(value, null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870783, null);
                break;
            case 9:
                value = VehicleState.copy$default(value, null, null, null, null, false, false, null, true, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870783, null);
                break;
            case 10:
                value = VehicleState.copy$default(value, null, null, null, null, false, false, null, false, false, true, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870399, null);
                break;
            case 11:
                value = VehicleState.copy$default(value, null, null, null, null, false, false, null, false, true, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870655, null);
                break;
            case 12:
                value = VehicleState.copy$default(value, null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870655, null);
                break;
            case 13:
                value = VehicleState.copy$default(value, null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536854527, null);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        mockCarDataSource.getMutable().setValue(VehicleState.copy$default(value, null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, System.currentTimeMillis(), 268435455, null));
        return new ControlResult.Success(controlCommand2.getLabel() + " 已完成");
    }

    public final void setAcTemp(double temp) {
        getMutable().setValue(VehicleState.copy$default(getMutable().getValue(), null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, false, temp, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, System.currentTimeMillis(), 268402687, null));
    }
}
