package com.byd.lite.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/byd/lite/data/BaseCarDataSource;", "Lcom/byd/lite/data/CarDataSource;", "initial", "Lcom/byd/lite/data/VehicleState;", "<init>", "(Lcom/byd/lite/data/VehicleState;)V", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "getMutable", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "capabilities", "Lcom/byd/lite/data/VehicleCapabilities;", "getCapabilities", "()Lcom/byd/lite/data/VehicleCapabilities;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class BaseCarDataSource implements CarDataSource {
    public static final int $stable = 0;
    private final VehicleCapabilities capabilities;
    private final MutableStateFlow<VehicleState> mutable;
    private final StateFlow<VehicleState> state;

    public BaseCarDataSource(VehicleState initial) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        MutableStateFlow<VehicleState> MutableStateFlow = StateFlowKt.MutableStateFlow(initial);
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.capabilities = VehicleCapabilities.INSTANCE.getDefault();
    }

    protected final MutableStateFlow<VehicleState> getMutable() {
        return this.mutable;
    }

    @Override // com.byd.lite.data.CarDataSource
    public StateFlow<VehicleState> getState() {
        return this.state;
    }

    @Override // com.byd.lite.data.CarDataSource
    public VehicleCapabilities getCapabilities() {
        return this.capabilities;
    }
}
