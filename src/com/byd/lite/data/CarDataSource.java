package com.byd.lite.data;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONObject;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H¦@¢\u0006\u0002\u0010\u0014R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/byd/lite/data/CarDataSource;", "", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/byd/lite/data/VehicleState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "capabilities", "Lcom/byd/lite/data/VehicleCapabilities;", "getCapabilities", "()Lcom/byd/lite/data/VehicleCapabilities;", "refresh", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "send", "Lcom/byd/lite/data/ControlResult;", "command", "Lcom/byd/lite/data/ControlCommand;", "params", "Lorg/json/JSONObject;", "(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface CarDataSource {
    VehicleCapabilities getCapabilities();

    StateFlow<VehicleState> getState();

    Object refresh(Continuation<? super Unit> continuation);

    Object send(ControlCommand controlCommand, JSONObject jSONObject, Continuation<? super ControlResult> continuation);

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 816)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object send$default(CarDataSource carDataSource, ControlCommand controlCommand, JSONObject jSONObject, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: send");
        }
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        return carDataSource.send(controlCommand, jSONObject, continuation);
    }
}
