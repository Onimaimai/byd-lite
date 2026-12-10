package com.byd.lite.ui.settings;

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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.byd.lite.ui.settings.SettingsScreenKt$SettingsScreen$1$1$3$1$8$1$1$1", f = "SettingsScreen.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, nl = {175}, s = {}, v = 2)
final class SettingsScreenKt$SettingsScreen$1$1$3$1$8$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $statusText$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsScreenKt$SettingsScreen$1$1$3$1$8$1$1$1(Context context, MutableState<String> mutableState, Continuation<? super SettingsScreenKt$SettingsScreen$1$1$3$1$8$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$statusText$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsScreenKt$SettingsScreen$1$1$3$1$8$1$1$1(this.$context, this.$statusText$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsScreenKt$SettingsScreen$1$1$3$1$8$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<String> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableState<String> mutableState2 = this.$statusText$delegate;
            this.L$0 = mutableState2;
            this.label = 1;
            Object objTestCloud = CarController.INSTANCE.testCloud(this);
            if (objTestCloud == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableState = mutableState2;
            obj = objTestCloud;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue((String) obj);
        Toast.makeText(this.$context, SettingsScreenKt.SettingsScreen$lambda$8(this.$statusText$delegate), 0).show();
        return Unit.INSTANCE;
    }
}
