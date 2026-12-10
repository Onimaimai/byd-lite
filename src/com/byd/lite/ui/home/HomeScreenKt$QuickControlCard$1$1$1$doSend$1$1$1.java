package com.byd.lite.ui.home;

import android.content.Context;
import android.widget.Toast;
import com.byd.lite.data.CarController;
import com.byd.lite.data.ControlCommand;
import com.byd.lite.data.ControlResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.byd.lite.ui.home.HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1", f = "HomeScreen.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, nl = {308}, s = {}, v = 2)
final class HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ControlCommand $command;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1(ControlCommand controlCommand, Context context, Continuation<? super HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1> continuation) {
        super(2, continuation);
        this.$command = controlCommand;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1(this.$command, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeScreenKt$QuickControlCard$1$1$1$doSend$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String message;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = CarController.send$default(CarController.INSTANCE, this.$command, null, this, 2, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ControlResult controlResult = (ControlResult) obj;
        if (controlResult instanceof ControlResult.Success) {
            message = ((ControlResult.Success) controlResult).getMessage();
        } else {
            if (!(controlResult instanceof ControlResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            message = ((ControlResult.Failure) controlResult).getMessage();
        }
        Toast.makeText(this.$context, message, 0).show();
        return Unit.INSTANCE;
    }
}
