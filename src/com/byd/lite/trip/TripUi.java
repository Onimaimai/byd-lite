package com.byd.lite.trip;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentTrip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lcom/byd/lite/trip/TripUi;", "", "<init>", "()V", "Unavailable", "Loading", "Empty", "Failed", "Ready", "Lcom/byd/lite/trip/TripUi$Empty;", "Lcom/byd/lite/trip/TripUi$Failed;", "Lcom/byd/lite/trip/TripUi$Loading;", "Lcom/byd/lite/trip/TripUi$Ready;", "Lcom/byd/lite/trip/TripUi$Unavailable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
abstract class TripUi {
    public /* synthetic */ TripUi(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: RecentTrip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/byd/lite/trip/TripUi$Unavailable;", "Lcom/byd/lite/trip/TripUi;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Unavailable extends TripUi {
        public static final int $stable = 0;
        public static final Unavailable INSTANCE = new Unavailable();

        private Unavailable() {
            super(null);
        }
    }

    private TripUi() {
    }

    /* JADX INFO: compiled from: RecentTrip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/byd/lite/trip/TripUi$Loading;", "Lcom/byd/lite/trip/TripUi;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends TripUi {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RecentTrip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/byd/lite/trip/TripUi$Empty;", "Lcom/byd/lite/trip/TripUi;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends TripUi {
        public static final int $stable = 0;
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RecentTrip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/byd/lite/trip/TripUi$Failed;", "Lcom/byd/lite/trip/TripUi;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Failed extends TripUi {
        public static final int $stable = 0;
        public static final Failed INSTANCE = new Failed();

        private Failed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RecentTrip.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/byd/lite/trip/TripUi$Ready;", "Lcom/byd/lite/trip/TripUi;", "trip", "Lcom/byd/lite/trip/RecentTrip;", "<init>", "(Lcom/byd/lite/trip/RecentTrip;)V", "getTrip", "()Lcom/byd/lite/trip/RecentTrip;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Ready extends TripUi {
        public static final int $stable = 8;
        private final RecentTrip trip;

        public static /* synthetic */ Ready copy$default(Ready ready, RecentTrip recentTrip, int i, Object obj) {
            if ((i & 1) != 0) {
                recentTrip = ready.trip;
            }
            return ready.copy(recentTrip);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RecentTrip getTrip() {
            return this.trip;
        }

        public final Ready copy(RecentTrip trip) {
            Intrinsics.checkNotNullParameter(trip, "trip");
            return new Ready(trip);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ready) && Intrinsics.areEqual(this.trip, ((Ready) other).trip);
        }

        public int hashCode() {
            return this.trip.hashCode();
        }

        public String toString() {
            return "Ready(trip=" + this.trip + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ready(RecentTrip trip) {
            super(null);
            Intrinsics.checkNotNullParameter(trip, "trip");
            this.trip = trip;
        }

        public final RecentTrip getTrip() {
            return this.trip;
        }
    }
}
