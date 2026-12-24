package com.byd.lite.trip;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.util.concurrent.CancellationException;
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

/* JADX INFO: compiled from: RecentTrip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.byd.lite.trip.RecentTripKt$RecentTripCard$2$1", f = "RecentTrip.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
final class RecentTripKt$RecentTripCard$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ RecentTripProvider $source;
    final /* synthetic */ MutableState<TripUi> $ui$delegate;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecentTripKt$RecentTripCard$2$1(RecentTripProvider recentTripProvider, Context context, MutableState<TripUi> mutableState, Continuation<? super RecentTripKt$RecentTripCard$2$1> continuation) {
        super(2, continuation);
        this.$source = recentTripProvider;
        this.$context = context;
        this.$ui$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecentTripKt$RecentTripCard$2$1(this.$source, this.$context, this.$ui$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecentTripKt$RecentTripCard$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a A[Catch: Exception -> 0x0069, AuthExpired -> 0x0070, CancellationException -> 0x0086, TryCatch #4 {CancellationException -> 0x0086, blocks: (B:6:0x0013, B:17:0x0056, B:19:0x005a, B:20:0x005f, B:13:0x0031), top: B:34:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f A[Catch: Exception -> 0x0069, AuthExpired -> 0x0070, CancellationException -> 0x0086, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0086, blocks: (B:6:0x0013, B:17:0x0056, B:19:0x005a, B:20:0x005f, B:13:0x0031), top: B:34:0x0007 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<TripUi> mutableState;
        MutableState<TripUi> mutableState2;
        TripUi.Failed ready;
        RecentTrip recentTrip;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$source != null) {
                    this.$ui$delegate.setValue(TripUi.Loading.INSTANCE);
                    MutableState<TripUi> mutableState3 = this.$ui$delegate;
                    try {
                        this.L$0 = mutableState3;
                        this.L$1 = mutableState3;
                        this.label = 1;
                        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RecentTripKt$RecentTripCard$2$1$trip$1(this.$source, this.$context, null), this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState2 = mutableState3;
                        obj = objWithContext;
                        recentTrip = (RecentTrip) obj;
                        if (recentTrip == null) {
                            ready = TripUi.Empty.INSTANCE;
                        } else {
                            ready = new TripUi.Ready(recentTrip);
                        }
                        mutableState2.setValue(ready);
                    } catch (TripCloud.AuthExpired unused) {
                        mutableState = mutableState3;
                        TripCloud tripCloud = TripCloud.INSTANCE;
                        Context context = this.$context;
                        Intrinsics.checkNotNull(context);
                        tripCloud.expired(context, this.$source);
                        ready = TripUi.Unavailable.INSTANCE;
                        mutableState2 = mutableState;
                    } catch (Exception unused2) {
                        mutableState = mutableState3;
                        ready = TripUi.Failed.INSTANCE;
                        mutableState2 = mutableState;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState2 = (MutableState) this.L$1;
                mutableState = (MutableState) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    recentTrip = (RecentTrip) obj;
                    if (recentTrip == null) {
                        ready = TripUi.Empty.INSTANCE;
                    } else {
                        ready = new TripUi.Ready(recentTrip);
                    }
                } catch (TripCloud.AuthExpired unused3) {
                    TripCloud tripCloud2 = TripCloud.INSTANCE;
                    Context context2 = this.$context;
                    Intrinsics.checkNotNull(context2);
                    tripCloud2.expired(context2, this.$source);
                    ready = TripUi.Unavailable.INSTANCE;
                    mutableState2 = mutableState;
                } catch (Exception unused4) {
                    ready = TripUi.Failed.INSTANCE;
                    mutableState2 = mutableState;
                }
                mutableState2.setValue(ready);
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        }
    }
}
