package com.byd.lite.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import com.byd.lite.data.CarController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FirstLaunchLoginDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.byd.lite.ui.FirstLaunchLoginDialogKt$FirstLaunchLoginDialog$2$1$3$1$1$1", f = "FirstLaunchLoginDialog.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, nl = {89}, s = {}, v = 2)
final class FirstLaunchLoginDialogKt$FirstLaunchLoginDialog$2$1$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ Function0<Unit> $onDismiss;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirstLaunchLoginDialogKt$FirstLaunchLoginDialog$2$1$3$1$1$1(Context context, Function0<Unit> function0, MutableState<Boolean> mutableState, Continuation<? super FirstLaunchLoginDialogKt$FirstLaunchLoginDialog$2$1$3$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$onDismiss = function0;
        this.$busy$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FirstLaunchLoginDialogKt$FirstLaunchLoginDialog$2$1$3$1$1$1(this.$context, this.$onDismiss, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FirstLaunchLoginDialogKt$FirstLaunchLoginDialog$2$1$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = CarController.INSTANCE.testCloud(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        FirstLaunchLoginDialogKt.FirstLaunchLoginDialog$lambda$5(this.$busy$delegate, false);
        Toast.makeText(this.$context, str, 0).show();
        if (!StringsKt.startsWith$default(str, "失败", false, 2, (Object) null)) {
            this.$onDismiss.invoke();
        }
        return Unit.INSTANCE;
    }
}
