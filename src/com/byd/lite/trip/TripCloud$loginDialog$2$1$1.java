package com.byd.lite.trip;

import android.content.Context;
import android.widget.Toast;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TripCloud.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.byd.lite.trip.TripCloud$loginDialog$2$1$1", f = "TripCloud.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
final class TripCloud$loginDialog$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $p;
    final /* synthetic */ int $ticket;
    final /* synthetic */ String $u;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TripCloud$loginDialog$2$1$1(int i, Context context, String str, String str2, Continuation<? super TripCloud$loginDialog$2$1$1> continuation) {
        super(2, continuation);
        this.$ticket = i;
        this.$context = context;
        this.$u = str;
        this.$p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripCloud$loginDialog$2$1$1(this.$ticket, this.$context, this.$u, this.$p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TripCloud$loginDialog$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new TripCloud$loginDialog$2$1$1$session$1(this.$u, this.$p, null), this);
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
            if (this.$ticket != TripCloud.generation) {
                Unit unit = Unit.INSTANCE;
                if (this.$ticket == TripCloud.generation) {
                    TripCloud tripCloud = TripCloud.INSTANCE;
                    TripCloud.busy = false;
                }
                return unit;
            }
            try {
                Context applicationContext = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                new SessionVault(applicationContext).save(str);
                TripCloud.INSTANCE.setSessionMessage(null);
            } catch (Exception unused) {
                Context applicationContext2 = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                new SessionVault(applicationContext2).clear();
                TripCloud.INSTANCE.setSessionMessage("会话无法安全保存，本次登录仅在当前进程有效");
            }
            TripCloud tripCloud2 = TripCloud.INSTANCE;
            TripCloud.cookie = str;
            RecentTripSource.install(new TripCloud.CloudProvider(str));
            Toast.makeText(this.$context, "行程云端登录成功", 0).show();
            if (this.$ticket == TripCloud.generation) {
            }
            return Unit.INSTANCE;
        } catch (Exception unused2) {
            if (this.$ticket == TripCloud.generation) {
                Toast.makeText(this.$context, "登录失败，请检查账号、密码或网络", 1).show();
            }
        } finally {
            if (this.$ticket == TripCloud.generation) {
                TripCloud tripCloud3 = TripCloud.INSTANCE;
                TripCloud.busy = false;
            }
        }
    }
}
