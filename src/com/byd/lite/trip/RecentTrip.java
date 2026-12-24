package com.byd.lite.trip;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentTrip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b;\b\u0087\b\u0018\u00002\u00020\u0001Bé\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010<\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010>\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010E\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010F\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010%J\t\u0010G\u001a\u00020\u0016HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010J\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010%J\u000b\u0010K\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jð\u0001\u0010L\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010MJ\u0013\u0010N\u001a\u00020\u00162\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020\bHÖ\u0001J\t\u0010Q\u001a\u00020\u000bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010#\u001a\u0004\b'\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010#\u001a\u0004\b0\u0010\"R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010#\u001a\u0004\b1\u0010\"R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010&\u001a\u0004\b2\u0010%R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010#\u001a\u0004\b6\u0010\"R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010&\u001a\u0004\b7\u0010%R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010)"}, d2 = {"Lcom/byd/lite/trip/RecentTrip;", "", "startedAtMs", "", "endedAtMs", "distanceKm", "", "durationMinutes", "", "energyKwh", "startLabel", "", "endLabel", "vehicle", "vehicleVin", "batteryCurve", "estimate", "Lcom/byd/lite/trip/RangeEstimator$Result;", "avgKwhPer100Km", "estimatedRemainingKm", "currentSoc", "ongoing", "", "endReason", "maxSpeed", "pointCount", "tripId", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)V", "getStartedAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndedAtMs", "getDistanceKm", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDurationMinutes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEnergyKwh", "getStartLabel", "()Ljava/lang/String;", "getEndLabel", "getVehicle", "getVehicleVin", "getBatteryCurve", "getEstimate", "()Lcom/byd/lite/trip/RangeEstimator$Result;", "getAvgKwhPer100Km", "getEstimatedRemainingKm", "getCurrentSoc", "getOngoing", "()Z", "getEndReason", "getMaxSpeed", "getPointCount", "getTripId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)Lcom/byd/lite/trip/RecentTrip;", "equals", "other", "hashCode", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RecentTrip {
    public static final int $stable = 8;
    private final Double avgKwhPer100Km;
    private final String batteryCurve;
    private final Integer currentSoc;
    private final Double distanceKm;
    private final Integer durationMinutes;
    private final String endLabel;
    private final String endReason;
    private final Long endedAtMs;
    private final Double energyKwh;
    private final RangeEstimator.Result estimate;
    private final Double estimatedRemainingKm;
    private final Double maxSpeed;
    private final boolean ongoing;
    private final Integer pointCount;
    private final String startLabel;
    private final Long startedAtMs;
    private final String tripId;
    private final String vehicle;
    private final String vehicleVin;

    public RecentTrip() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 524287, null);
    }

    public static /* synthetic */ RecentTrip copy$default(RecentTrip recentTrip, Long l, Long l2, Double d, Integer num, Double d2, String str, String str2, String str3, String str4, String str5, RangeEstimator.Result result, Double d3, Double d4, Integer num2, boolean z, String str6, Double d5, Integer num3, String str7, int i, Object obj) {
        String str8;
        Integer num4;
        Long l3 = (i & 1) != 0 ? recentTrip.startedAtMs : l;
        Long l4 = (i & 2) != 0 ? recentTrip.endedAtMs : l2;
        Double d6 = (i & 4) != 0 ? recentTrip.distanceKm : d;
        Integer num5 = (i & 8) != 0 ? recentTrip.durationMinutes : num;
        Double d7 = (i & 16) != 0 ? recentTrip.energyKwh : d2;
        String str9 = (i & 32) != 0 ? recentTrip.startLabel : str;
        String str10 = (i & 64) != 0 ? recentTrip.endLabel : str2;
        String str11 = (i & 128) != 0 ? recentTrip.vehicle : str3;
        String str12 = (i & 256) != 0 ? recentTrip.vehicleVin : str4;
        String str13 = (i & 512) != 0 ? recentTrip.batteryCurve : str5;
        RangeEstimator.Result result2 = (i & 1024) != 0 ? recentTrip.estimate : result;
        Double d8 = (i & 2048) != 0 ? recentTrip.avgKwhPer100Km : d3;
        Double d9 = (i & 4096) != 0 ? recentTrip.estimatedRemainingKm : d4;
        Integer num6 = (i & 8192) != 0 ? recentTrip.currentSoc : num2;
        Long l5 = l3;
        boolean z2 = (i & 16384) != 0 ? recentTrip.ongoing : z;
        String str14 = (i & 32768) != 0 ? recentTrip.endReason : str6;
        Double d10 = (i & 65536) != 0 ? recentTrip.maxSpeed : d5;
        Integer num7 = (i & 131072) != 0 ? recentTrip.pointCount : num3;
        if ((i & 262144) != 0) {
            num4 = num7;
            str8 = recentTrip.tripId;
        } else {
            str8 = str7;
            num4 = num7;
        }
        return recentTrip.copy(l5, l4, d6, num5, d7, str9, str10, str11, str12, str13, result2, d8, d9, num6, z2, str14, d10, num4, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getStartedAtMs() {
        return this.startedAtMs;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBatteryCurve() {
        return this.batteryCurve;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final RangeEstimator.Result getEstimate() {
        return this.estimate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getAvgKwhPer100Km() {
        return this.avgKwhPer100Km;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getEstimatedRemainingKm() {
        return this.estimatedRemainingKm;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getCurrentSoc() {
        return this.currentSoc;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getOngoing() {
        return this.ongoing;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getEndReason() {
        return this.endReason;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Double getMaxSpeed() {
        return this.maxSpeed;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getPointCount() {
        return this.pointCount;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getEndedAtMs() {
        return this.endedAtMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getDistanceKm() {
        return this.distanceKm;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDurationMinutes() {
        return this.durationMinutes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getEnergyKwh() {
        return this.energyKwh;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStartLabel() {
        return this.startLabel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEndLabel() {
        return this.endLabel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVehicle() {
        return this.vehicle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public final RecentTrip copy(Long startedAtMs, Long endedAtMs, Double distanceKm, Integer durationMinutes, Double energyKwh, String startLabel, String endLabel, String vehicle, String vehicleVin, String batteryCurve, RangeEstimator.Result estimate, Double avgKwhPer100Km, Double estimatedRemainingKm, Integer currentSoc, boolean ongoing, String endReason, Double maxSpeed, Integer pointCount, String tripId) {
        return new RecentTrip(startedAtMs, endedAtMs, distanceKm, durationMinutes, energyKwh, startLabel, endLabel, vehicle, vehicleVin, batteryCurve, estimate, avgKwhPer100Km, estimatedRemainingKm, currentSoc, ongoing, endReason, maxSpeed, pointCount, tripId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentTrip)) {
            return false;
        }
        RecentTrip recentTrip = (RecentTrip) other;
        return Intrinsics.areEqual(this.startedAtMs, recentTrip.startedAtMs) && Intrinsics.areEqual(this.endedAtMs, recentTrip.endedAtMs) && Intrinsics.areEqual((Object) this.distanceKm, (Object) recentTrip.distanceKm) && Intrinsics.areEqual(this.durationMinutes, recentTrip.durationMinutes) && Intrinsics.areEqual((Object) this.energyKwh, (Object) recentTrip.energyKwh) && Intrinsics.areEqual(this.startLabel, recentTrip.startLabel) && Intrinsics.areEqual(this.endLabel, recentTrip.endLabel) && Intrinsics.areEqual(this.vehicle, recentTrip.vehicle) && Intrinsics.areEqual(this.vehicleVin, recentTrip.vehicleVin) && Intrinsics.areEqual(this.batteryCurve, recentTrip.batteryCurve) && Intrinsics.areEqual(this.estimate, recentTrip.estimate) && Intrinsics.areEqual((Object) this.avgKwhPer100Km, (Object) recentTrip.avgKwhPer100Km) && Intrinsics.areEqual((Object) this.estimatedRemainingKm, (Object) recentTrip.estimatedRemainingKm) && Intrinsics.areEqual(this.currentSoc, recentTrip.currentSoc) && this.ongoing == recentTrip.ongoing && Intrinsics.areEqual(this.endReason, recentTrip.endReason) && Intrinsics.areEqual((Object) this.maxSpeed, (Object) recentTrip.maxSpeed) && Intrinsics.areEqual(this.pointCount, recentTrip.pointCount) && Intrinsics.areEqual(this.tripId, recentTrip.tripId);
    }

    public int hashCode() {
        Long l = this.startedAtMs;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.endedAtMs;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Double d = this.distanceKm;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.durationMinutes;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Double d2 = this.energyKwh;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str = this.startLabel;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.endLabel;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vehicle;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.vehicleVin;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.batteryCurve;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        RangeEstimator.Result result = this.estimate;
        int iHashCode11 = (iHashCode10 + (result == null ? 0 : result.hashCode())) * 31;
        Double d3 = this.avgKwhPer100Km;
        int iHashCode12 = (iHashCode11 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.estimatedRemainingKm;
        int iHashCode13 = (iHashCode12 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Integer num2 = this.currentSoc;
        int iHashCode14 = (((iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31) + Boolean.hashCode(this.ongoing)) * 31;
        String str6 = this.endReason;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d5 = this.maxSpeed;
        int iHashCode16 = (iHashCode15 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Integer num3 = this.pointCount;
        int iHashCode17 = (iHashCode16 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str7 = this.tripId;
        return iHashCode17 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "RecentTrip(startedAtMs=" + this.startedAtMs + ", endedAtMs=" + this.endedAtMs + ", distanceKm=" + this.distanceKm + ", durationMinutes=" + this.durationMinutes + ", energyKwh=" + this.energyKwh + ", startLabel=" + this.startLabel + ", endLabel=" + this.endLabel + ", vehicle=" + this.vehicle + ", vehicleVin=" + this.vehicleVin + ", batteryCurve=" + this.batteryCurve + ", estimate=" + this.estimate + ", avgKwhPer100Km=" + this.avgKwhPer100Km + ", estimatedRemainingKm=" + this.estimatedRemainingKm + ", currentSoc=" + this.currentSoc + ", ongoing=" + this.ongoing + ", endReason=" + this.endReason + ", maxSpeed=" + this.maxSpeed + ", pointCount=" + this.pointCount + ", tripId=" + this.tripId + ")";
    }

    public RecentTrip(Long l, Long l2, Double d, Integer num, Double d2, String str, String str2, String str3, String str4, String str5, RangeEstimator.Result result, Double d3, Double d4, Integer num2, boolean z, String str6, Double d5, Integer num3, String str7) {
        this.startedAtMs = l;
        this.endedAtMs = l2;
        this.distanceKm = d;
        this.durationMinutes = num;
        this.energyKwh = d2;
        this.startLabel = str;
        this.endLabel = str2;
        this.vehicle = str3;
        this.vehicleVin = str4;
        this.batteryCurve = str5;
        this.estimate = result;
        this.avgKwhPer100Km = d3;
        this.estimatedRemainingKm = d4;
        this.currentSoc = num2;
        this.ongoing = z;
        this.endReason = str6;
        this.maxSpeed = d5;
        this.pointCount = num3;
        this.tripId = str7;
    }

    public /* synthetic */ RecentTrip(Long l, Long l2, Double d, Integer num, Double d2, String str, String str2, String str3, String str4, String str5, RangeEstimator.Result result, Double d3, Double d4, Integer num2, boolean z, String str6, Double d5, Integer num3, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? null : d, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : d2, (i & 32) != 0 ? null : str, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : result, (i & 2048) != 0 ? null : d3, (i & 4096) != 0 ? null : d4, (i & 8192) != 0 ? null : num2, (i & 16384) != 0 ? false : z, (i & 32768) != 0 ? null : str6, (i & 65536) != 0 ? null : d5, (i & 131072) != 0 ? null : num3, (i & 262144) != 0 ? null : str7);
    }

    public final Long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final Long getEndedAtMs() {
        return this.endedAtMs;
    }

    public final Double getDistanceKm() {
        return this.distanceKm;
    }

    public final Integer getDurationMinutes() {
        return this.durationMinutes;
    }

    public final Double getEnergyKwh() {
        return this.energyKwh;
    }

    public final String getStartLabel() {
        return this.startLabel;
    }

    public final String getEndLabel() {
        return this.endLabel;
    }

    public final String getVehicle() {
        return this.vehicle;
    }

    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public final String getBatteryCurve() {
        return this.batteryCurve;
    }

    public final RangeEstimator.Result getEstimate() {
        return this.estimate;
    }

    public final Double getAvgKwhPer100Km() {
        return this.avgKwhPer100Km;
    }

    public final Double getEstimatedRemainingKm() {
        return this.estimatedRemainingKm;
    }

    public final Integer getCurrentSoc() {
        return this.currentSoc;
    }

    public final boolean getOngoing() {
        return this.ongoing;
    }

    public final String getEndReason() {
        return this.endReason;
    }

    public final Double getMaxSpeed() {
        return this.maxSpeed;
    }

    public final Integer getPointCount() {
        return this.pointCount;
    }

    public final String getTripId() {
        return this.tripId;
    }
}
