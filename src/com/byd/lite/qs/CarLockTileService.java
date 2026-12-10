package com.byd.lite.qs;

import com.byd.lite.R;
import com.byd.lite.data.CarController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: CarTileServices.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\u000e\u0010\u0006\u001a\u00020\u0005H\u0094@¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0005H\u0014Ê\u0001\f\b\n\u0012\b\b\u000b\u0012\u0004\b\u0003\u0010\u0000¨\u0006\t"}, d2 = {"Lcom/byd/lite/qs/CarLockTileService;", "Lcom/byd/lite/qs/BaseCarTileService;", "<init>", "()V", "onOptimisticToggle", "", "sendCommand", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTile", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CarLockTileService extends BaseCarTileService {
    public static final int $stable = BaseCarTileService.$stable;

    @Override // com.byd.lite.qs.BaseCarTileService
    protected void onOptimisticToggle() {
        apply(R.drawable.ic_st_car, CarController.INSTANCE.currentState().getLocked(), "车门");
    }

    @Override // com.byd.lite.qs.BaseCarTileService
    protected Object sendCommand(Continuation<? super Unit> continuation) {
        Object obj = toggleLock(continuation);
        return obj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }

    @Override // com.byd.lite.qs.BaseCarTileService
    protected void updateTile() {
        apply(R.drawable.ic_st_car, !CarController.INSTANCE.currentState().getLocked(), "车门");
    }
}
