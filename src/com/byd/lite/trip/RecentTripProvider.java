package com.byd.lite.trip;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RecentTrip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\f"}, d2 = {"Lcom/byd/lite/trip/RecentTripProvider;", "", "loadLatest", "Lcom/byd/lite/trip/RecentTrip;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRoute", "", "Lcom/byd/lite/trip/RoutePoint;", "tripId", "", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RecentTripProvider {
    Object loadLatest(Context context, Continuation<? super RecentTrip> continuation);

    Object loadRoute(Context context, String str, Continuation<? super List<RoutePoint>> continuation);

    /* JADX INFO: compiled from: RecentTrip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object loadRoute(RecentTripProvider recentTripProvider, Context context, String str, Continuation<? super List<RoutePoint>> continuation) {
            return CollectionsKt.emptyList();
        }
    }
}
