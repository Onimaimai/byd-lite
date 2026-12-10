package com.byd.lite.ui.ac;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.byd.lite.data.CarController;
import com.byd.lite.data.ControlCommand;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* JADX INFO: compiled from: AcScheduleReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016Ê\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\n"}, d2 = {"Lcom/byd/lite/ui/ac/AcScheduleReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AcScheduleReceiver extends BroadcastReceiver {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.byd.lite.ui.ac.AcScheduleReceiver$onReceive$1, reason: invalid class name */
    /* JADX INFO: compiled from: AcScheduleReceiver.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.byd.lite.ui.ac.AcScheduleReceiver$onReceive$1", f = "AcScheduleReceiver.kt", i = {0, 0}, l = {30}, m = "invokeSuspend", n = {"s", "params"}, nl = {32}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ BroadcastReceiver.PendingResult $pending;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, BroadcastReceiver.PendingResult pendingResult, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$pending = pendingResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$pending, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AcSchedule acSchedule;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CarController.INSTANCE.ensureInit(this.$context);
                    AcSchedule acScheduleLoad = AcScheduleStore.INSTANCE.load(this.$context);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("mainSettingTemp", RangesKt.coerceIn(acScheduleLoad.getTempC() - 16, 1, 17));
                    jSONObject.put("cycleMode", acScheduleLoad.getCycleMode());
                    jSONObject.put("remoteMode", 4);
                    jSONObject.put("copilotSettingTemp", 0);
                    jSONObject.put("timeSpan", AcScheduleStore.INSTANCE.durationToSpan(acScheduleLoad.getDurationMin()));
                    jSONObject.put("ventilateStatus", 2);
                    this.L$0 = acScheduleLoad;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(jSONObject);
                    this.label = 1;
                    if (CarController.INSTANCE.send(ControlCommand.AC_ON, jSONObject, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    acSchedule = acScheduleLoad;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AcSchedule acSchedule2 = (AcSchedule) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    acSchedule = acSchedule2;
                }
                if (acSchedule.getRepeat() == AcRepeat.ONCE) {
                    AcScheduleStore.INSTANCE.save(this.$context, AcSchedule.copy$default(acSchedule, false, null, null, 0, 0, 0, 0, 0, 254, null));
                }
                AcScheduler.INSTANCE.apply(this.$context);
                this.$pending.finish();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                AcScheduler.INSTANCE.apply(this.$context);
                this.$pending.finish();
                throw th;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(context, goAsync(), null), 3, null);
    }
}
