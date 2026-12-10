package com.byd.lite.data.cloud;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: BydGeekApi.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.byd.lite.data.cloud.BydGeekApi$getFullStatus$2$rt$1", f = "BydGeekApi.kt", i = {0, 0}, l = {425}, m = "invokeSuspend", n = {"$this$async", "$this$invokeSuspend_u24lambda_u240"}, nl = {425}, s = {"L$0", "L$1"}, v = 2)
final class BydGeekApi$getFullStatus$2$rt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
    final /* synthetic */ int $idType;
    final /* synthetic */ BydSession $session;
    final /* synthetic */ String $vin;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BydGeekApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BydGeekApi$getFullStatus$2$rt$1(BydGeekApi bydGeekApi, String str, BydSession bydSession, int i, Continuation<? super BydGeekApi$getFullStatus$2$rt$1> continuation) {
        super(2, continuation);
        this.this$0 = bydGeekApi;
        this.$vin = str;
        this.$session = bydSession;
        this.$idType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BydGeekApi$getFullStatus$2$rt$1 bydGeekApi$getFullStatus$2$rt$1 = new BydGeekApi$getFullStatus$2$rt$1(this.this$0, this.$vin, this.$session, this.$idType, continuation);
        bydGeekApi$getFullStatus$2$rt$1.L$0 = obj;
        return bydGeekApi$getFullStatus$2$rt$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
        return ((BydGeekApi$getFullStatus$2$rt$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM8649constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BydGeekApi bydGeekApi = this.this$0;
                String str = this.$vin;
                BydSession bydSession = this.$session;
                int i2 = this.$idType;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                obj = BydGeekApi.getRealtime$default(bydGeekApi, str, bydSession, i2, 0L, 0, this, 24, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM8649constructorimpl = Result.m8649constructorimpl((JSONObject) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8649constructorimpl = Result.m8649constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m8655isFailureimpl(objM8649constructorimpl) ? new JSONObject() : objM8649constructorimpl;
    }
}
