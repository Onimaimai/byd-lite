package com.byd.lite.trip;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.core.view.MotionEventCompat;
import java.util.List;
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

/* JADX INFO: compiled from: RoutePreview.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.byd.lite.trip.RoutePreviewKt$RoutePreview$1$1", f = "RoutePreview.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
final class RoutePreviewKt$RoutePreview$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $id;
    final /* synthetic */ RecentTripProvider $source;
    final /* synthetic */ MutableState<RouteState> $state$delegate;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RoutePreviewKt$RoutePreview$1$1(Context context, RecentTripProvider recentTripProvider, String str, MutableState<RouteState> mutableState, Continuation<? super RoutePreviewKt$RoutePreview$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$source = recentTripProvider;
        this.$id = str;
        this.$state$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RoutePreviewKt$RoutePreview$1$1(this.$context, this.$source, this.$id, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RoutePreviewKt$RoutePreview$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.byd.lite.trip.RoutePreviewKt$RoutePreview$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: RoutePreview.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/byd/lite/trip/RoutePoint;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.byd.lite.trip.RoutePreviewKt$RoutePreview$1$1$1", f = "RoutePreview.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RoutePoint>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $id;
        final /* synthetic */ RecentTripProvider $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RecentTripProvider recentTripProvider, Context context, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$source = recentTripProvider;
            this.$context = context;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$source, this.$context, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends RoutePoint>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<RoutePoint>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<RoutePoint>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RecentTripProvider recentTripProvider = this.$source;
            Context context = this.$context;
            Intrinsics.checkNotNull(context);
            this.label = 1;
            Object objLoadRoute = recentTripProvider.loadRoute(context, this.$id, this);
            return objLoadRoute == coroutine_suspended ? coroutine_suspended : objLoadRoute;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<RouteState> mutableState;
        MutableState<RouteState> mutableState2;
        RouteState.Failed ready;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableState<RouteState> mutableState3 = this.$state$delegate;
                try {
                    this.L$0 = mutableState3;
                    this.L$1 = mutableState3;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$source, this.$context, this.$id, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState2 = mutableState3;
                    obj = objWithContext;
                    mutableState = mutableState2;
                } catch (TripCloud.AuthExpired unused) {
                    mutableState = mutableState3;
                    TripCloud tripCloud = TripCloud.INSTANCE;
                    Context context = this.$context;
                    Intrinsics.checkNotNull(context);
                    tripCloud.expired(context, this.$source);
                    ready = RouteState.Failed.INSTANCE;
                    mutableState2 = mutableState;
                } catch (Exception unused2) {
                    mutableState = mutableState3;
                    ready = RouteState.Failed.INSTANCE;
                    mutableState2 = mutableState;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState2 = (MutableState) this.L$1;
                mutableState = (MutableState) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (TripCloud.AuthExpired unused3) {
                    TripCloud tripCloud2 = TripCloud.INSTANCE;
                    Context context2 = this.$context;
                    Intrinsics.checkNotNull(context2);
                    tripCloud2.expired(context2, this.$source);
                    ready = RouteState.Failed.INSTANCE;
                    mutableState2 = mutableState;
                } catch (Exception unused4) {
                    ready = RouteState.Failed.INSTANCE;
                    mutableState2 = mutableState;
                }
            }
            ready = new RouteState.Ready((List) obj);
            mutableState2.setValue(ready);
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        }
    }
}
