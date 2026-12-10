package com.byd.lite.data;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\bJ\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B©\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001a\u001a\u00020\b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0010\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0014\u0012\b\b\u0002\u0010\"\u001a\u00020\u0014\u0012\b\b\u0002\u0010#\u001a\u00020$¢\u0006\u0004\b%\u0010&J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\bHÆ\u0003J\t\u0010Q\u001a\u00020\bHÆ\u0003J\t\u0010R\u001a\u00020\u000bHÆ\u0003J\t\u0010S\u001a\u00020\bHÆ\u0003J\t\u0010T\u001a\u00020\bHÆ\u0003J\t\u0010U\u001a\u00020\bHÆ\u0003J\t\u0010V\u001a\u00020\u0010HÆ\u0003J\t\u0010W\u001a\u00020\u0010HÆ\u0003J\t\u0010X\u001a\u00020\bHÆ\u0003J\t\u0010Y\u001a\u00020\u0014HÆ\u0003J\t\u0010Z\u001a\u00020\bHÆ\u0003J\t\u0010[\u001a\u00020\u0014HÆ\u0003J\t\u0010\\\u001a\u00020\u0010HÆ\u0003J\t\u0010]\u001a\u00020\u0014HÆ\u0003J\t\u0010^\u001a\u00020\u0014HÆ\u0003J\t\u0010_\u001a\u00020\bHÆ\u0003J\t\u0010`\u001a\u00020\u0014HÆ\u0003J\t\u0010a\u001a\u00020\u0014HÆ\u0003J\t\u0010b\u001a\u00020\u0014HÆ\u0003J\t\u0010c\u001a\u00020\u0014HÆ\u0003J\t\u0010d\u001a\u00020\u0010HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0014HÆ\u0003J\t\u0010g\u001a\u00020\u0014HÆ\u0003J\t\u0010h\u001a\u00020$HÆ\u0003J«\u0002\u0010i\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010\u001f\u001a\u00020\u00102\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00142\b\b\u0002\u0010\"\u001a\u00020\u00142\b\b\u0002\u0010#\u001a\u00020$HÆ\u0001J\u0014\u0010j\u001a\u00020\b2\b\u0010k\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010l\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010m\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010-R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0011\u0010\u0012\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0015\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u0011\u0010\u0016\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b;\u00109R\u0011\u0010\u0017\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b<\u00105R\u0011\u0010\u0018\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b=\u00109R\u0011\u0010\u0019\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b>\u00109R\u0011\u0010\u001a\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010-R\u0011\u0010\u001b\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b@\u00109R\u0011\u0010\u001c\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bA\u00109R\u0011\u0010\u001d\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bB\u00109R\u0011\u0010\u001e\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bC\u00109R\u0011\u0010\u001f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\bD\u00105R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010(R\u0011\u0010!\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bF\u00109R\u0011\u0010\"\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bG\u00109R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0011\u0010J\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bK\u0010-Ê\u0001\f\bo\u0012\b\bp\u0012\u0004\b\u0003\u0010\u0002¨\u0006n"}, d2 = {"Lcom/byd/lite/data/VehicleState;", "", "modelName", "", "plate", "imageUrl", "vin", "online", "", "locked", "doors", "Lcom/byd/lite/data/DoorState;", "windowsOpen", "trunkOpen", "skyWindowOpen", "batteryPercent", "", "rangeKm", "charging", "chargePowerKw", "", "acOn", "acTempC", "cycleMode", "insideTempC", "outsideTempC", "tirePressureOk", "tireFl", "tireFr", "tireRl", "tireRr", "odometerKm", "location", "lat", "lon", "updatedAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJ)V", "getModelName", "()Ljava/lang/String;", "getPlate", "getImageUrl", "getVin", "getOnline", "()Z", "getLocked", "getDoors", "()Lcom/byd/lite/data/DoorState;", "getWindowsOpen", "getTrunkOpen", "getSkyWindowOpen", "getBatteryPercent", "()I", "getRangeKm", "getCharging", "getChargePowerKw", "()D", "getAcOn", "getAcTempC", "getCycleMode", "getInsideTempC", "getOutsideTempC", "getTirePressureOk", "getTireFl", "getTireFr", "getTireRl", "getTireRr", "getOdometerKm", "getLocation", "getLat", "getLon", "getUpdatedAt", "()J", "doorsClosed", "getDoorsClosed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "copy", "equals", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class VehicleState {
    public static final int $stable = 0;
    private final boolean acOn;
    private final double acTempC;
    private final int batteryPercent;
    private final double chargePowerKw;
    private final boolean charging;
    private final int cycleMode;
    private final DoorState doors;
    private final String imageUrl;
    private final double insideTempC;
    private final double lat;
    private final String location;
    private final boolean locked;
    private final double lon;
    private final String modelName;
    private final int odometerKm;
    private final boolean online;
    private final double outsideTempC;
    private final String plate;
    private final int rangeKm;
    private final boolean skyWindowOpen;
    private final double tireFl;
    private final double tireFr;
    private final boolean tirePressureOk;
    private final double tireRl;
    private final double tireRr;
    private final boolean trunkOpen;
    private final long updatedAt;
    private final String vin;
    private final boolean windowsOpen;

    public VehicleState() {
        this(null, null, null, null, false, false, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870911, null);
    }

    public static /* synthetic */ VehicleState copy$default(VehicleState vehicleState, String str, String str2, String str3, String str4, boolean z, boolean z2, DoorState doorState, boolean z3, boolean z4, boolean z5, int i, int i2, boolean z6, double d, boolean z7, double d2, int i3, double d3, double d4, boolean z8, double d5, double d6, double d7, double d8, int i4, String str5, double d9, double d10, long j, int i5, Object obj) {
        long j2;
        double d11;
        String str6 = (i5 & 1) != 0 ? vehicleState.modelName : str;
        String str7 = (i5 & 2) != 0 ? vehicleState.plate : str2;
        String str8 = (i5 & 4) != 0 ? vehicleState.imageUrl : str3;
        String str9 = (i5 & 8) != 0 ? vehicleState.vin : str4;
        boolean z9 = (i5 & 16) != 0 ? vehicleState.online : z;
        boolean z10 = (i5 & 32) != 0 ? vehicleState.locked : z2;
        DoorState doorState2 = (i5 & 64) != 0 ? vehicleState.doors : doorState;
        boolean z11 = (i5 & 128) != 0 ? vehicleState.windowsOpen : z3;
        boolean z12 = (i5 & 256) != 0 ? vehicleState.trunkOpen : z4;
        boolean z13 = (i5 & 512) != 0 ? vehicleState.skyWindowOpen : z5;
        int i6 = (i5 & 1024) != 0 ? vehicleState.batteryPercent : i;
        int i7 = (i5 & 2048) != 0 ? vehicleState.rangeKm : i2;
        boolean z14 = (i5 & 4096) != 0 ? vehicleState.charging : z6;
        String str10 = str6;
        String str11 = str7;
        double d12 = (i5 & 8192) != 0 ? vehicleState.chargePowerKw : d;
        boolean z15 = (i5 & 16384) != 0 ? vehicleState.acOn : z7;
        double d13 = d12;
        double d14 = (i5 & 32768) != 0 ? vehicleState.acTempC : d2;
        int i8 = (i5 & 65536) != 0 ? vehicleState.cycleMode : i3;
        double d15 = d14;
        double d16 = (i5 & 131072) != 0 ? vehicleState.insideTempC : d3;
        double d17 = (i5 & 262144) != 0 ? vehicleState.outsideTempC : d4;
        boolean z16 = (i5 & 524288) != 0 ? vehicleState.tirePressureOk : z8;
        double d18 = (i5 & 1048576) != 0 ? vehicleState.tireFl : d5;
        double d19 = (i5 & 2097152) != 0 ? vehicleState.tireFr : d6;
        double d20 = (i5 & 4194304) != 0 ? vehicleState.tireRl : d7;
        double d21 = (i5 & 8388608) != 0 ? vehicleState.tireRr : d8;
        int i9 = (i5 & 16777216) != 0 ? vehicleState.odometerKm : i4;
        String str12 = (i5 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? vehicleState.location : str5;
        double d22 = (i5 & 67108864) != 0 ? vehicleState.lat : d9;
        double d23 = (i5 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? vehicleState.lon : d10;
        if ((i5 & GroupFlagsKt.IsMovableContentFlag) != 0) {
            d11 = d23;
            j2 = vehicleState.updatedAt;
        } else {
            j2 = j;
            d11 = d23;
        }
        return vehicleState.copy(str10, str11, str8, str9, z9, z10, doorState2, z11, z12, z13, i6, i7, z14, d13, z15, d15, i8, d16, d17, z16, d18, d19, d20, d21, i9, str12, d22, d11, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getSkyWindowOpen() {
        return this.skyWindowOpen;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getBatteryPercent() {
        return this.batteryPercent;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getRangeKm() {
        return this.rangeKm;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getCharging() {
        return this.charging;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final double getChargePowerKw() {
        return this.chargePowerKw;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getAcOn() {
        return this.acOn;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final double getAcTempC() {
        return this.acTempC;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getCycleMode() {
        return this.cycleMode;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final double getInsideTempC() {
        return this.insideTempC;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final double getOutsideTempC() {
        return this.outsideTempC;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlate() {
        return this.plate;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getTirePressureOk() {
        return this.tirePressureOk;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final double getTireFl() {
        return this.tireFl;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final double getTireFr() {
        return this.tireFr;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final double getTireRl() {
        return this.tireRl;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final double getTireRr() {
        return this.tireRr;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getOdometerKm() {
        return this.odometerKm;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final double getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final double getLon() {
        return this.lon;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getOnline() {
        return this.online;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getLocked() {
        return this.locked;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DoorState getDoors() {
        return this.doors;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getWindowsOpen() {
        return this.windowsOpen;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getTrunkOpen() {
        return this.trunkOpen;
    }

    public final VehicleState copy(String modelName, String plate, String imageUrl, String vin, boolean online, boolean locked, DoorState doors, boolean windowsOpen, boolean trunkOpen, boolean skyWindowOpen, int batteryPercent, int rangeKm, boolean charging, double chargePowerKw, boolean acOn, double acTempC, int cycleMode, double insideTempC, double outsideTempC, boolean tirePressureOk, double tireFl, double tireFr, double tireRl, double tireRr, int odometerKm, String location, double lat, double lon, long updatedAt) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(plate, "plate");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(doors, "doors");
        Intrinsics.checkNotNullParameter(location, "location");
        return new VehicleState(modelName, plate, imageUrl, vin, online, locked, doors, windowsOpen, trunkOpen, skyWindowOpen, batteryPercent, rangeKm, charging, chargePowerKw, acOn, acTempC, cycleMode, insideTempC, outsideTempC, tirePressureOk, tireFl, tireFr, tireRl, tireRr, odometerKm, location, lat, lon, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleState)) {
            return false;
        }
        VehicleState vehicleState = (VehicleState) other;
        return Intrinsics.areEqual(this.modelName, vehicleState.modelName) && Intrinsics.areEqual(this.plate, vehicleState.plate) && Intrinsics.areEqual(this.imageUrl, vehicleState.imageUrl) && Intrinsics.areEqual(this.vin, vehicleState.vin) && this.online == vehicleState.online && this.locked == vehicleState.locked && Intrinsics.areEqual(this.doors, vehicleState.doors) && this.windowsOpen == vehicleState.windowsOpen && this.trunkOpen == vehicleState.trunkOpen && this.skyWindowOpen == vehicleState.skyWindowOpen && this.batteryPercent == vehicleState.batteryPercent && this.rangeKm == vehicleState.rangeKm && this.charging == vehicleState.charging && Double.compare(this.chargePowerKw, vehicleState.chargePowerKw) == 0 && this.acOn == vehicleState.acOn && Double.compare(this.acTempC, vehicleState.acTempC) == 0 && this.cycleMode == vehicleState.cycleMode && Double.compare(this.insideTempC, vehicleState.insideTempC) == 0 && Double.compare(this.outsideTempC, vehicleState.outsideTempC) == 0 && this.tirePressureOk == vehicleState.tirePressureOk && Double.compare(this.tireFl, vehicleState.tireFl) == 0 && Double.compare(this.tireFr, vehicleState.tireFr) == 0 && Double.compare(this.tireRl, vehicleState.tireRl) == 0 && Double.compare(this.tireRr, vehicleState.tireRr) == 0 && this.odometerKm == vehicleState.odometerKm && Intrinsics.areEqual(this.location, vehicleState.location) && Double.compare(this.lat, vehicleState.lat) == 0 && Double.compare(this.lon, vehicleState.lon) == 0 && this.updatedAt == vehicleState.updatedAt;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((this.modelName.hashCode() * 31) + this.plate.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.vin.hashCode()) * 31) + Boolean.hashCode(this.online)) * 31) + Boolean.hashCode(this.locked)) * 31) + this.doors.hashCode()) * 31) + Boolean.hashCode(this.windowsOpen)) * 31) + Boolean.hashCode(this.trunkOpen)) * 31) + Boolean.hashCode(this.skyWindowOpen)) * 31) + Integer.hashCode(this.batteryPercent)) * 31) + Integer.hashCode(this.rangeKm)) * 31) + Boolean.hashCode(this.charging)) * 31) + Double.hashCode(this.chargePowerKw)) * 31) + Boolean.hashCode(this.acOn)) * 31) + Double.hashCode(this.acTempC)) * 31) + Integer.hashCode(this.cycleMode)) * 31) + Double.hashCode(this.insideTempC)) * 31) + Double.hashCode(this.outsideTempC)) * 31) + Boolean.hashCode(this.tirePressureOk)) * 31) + Double.hashCode(this.tireFl)) * 31) + Double.hashCode(this.tireFr)) * 31) + Double.hashCode(this.tireRl)) * 31) + Double.hashCode(this.tireRr)) * 31) + Integer.hashCode(this.odometerKm)) * 31) + this.location.hashCode()) * 31) + Double.hashCode(this.lat)) * 31) + Double.hashCode(this.lon)) * 31) + Long.hashCode(this.updatedAt);
    }

    public String toString() {
        return "VehicleState(modelName=" + this.modelName + ", plate=" + this.plate + ", imageUrl=" + this.imageUrl + ", vin=" + this.vin + ", online=" + this.online + ", locked=" + this.locked + ", doors=" + this.doors + ", windowsOpen=" + this.windowsOpen + ", trunkOpen=" + this.trunkOpen + ", skyWindowOpen=" + this.skyWindowOpen + ", batteryPercent=" + this.batteryPercent + ", rangeKm=" + this.rangeKm + ", charging=" + this.charging + ", chargePowerKw=" + this.chargePowerKw + ", acOn=" + this.acOn + ", acTempC=" + this.acTempC + ", cycleMode=" + this.cycleMode + ", insideTempC=" + this.insideTempC + ", outsideTempC=" + this.outsideTempC + ", tirePressureOk=" + this.tirePressureOk + ", tireFl=" + this.tireFl + ", tireFr=" + this.tireFr + ", tireRl=" + this.tireRl + ", tireRr=" + this.tireRr + ", odometerKm=" + this.odometerKm + ", location=" + this.location + ", lat=" + this.lat + ", lon=" + this.lon + ", updatedAt=" + this.updatedAt + ")";
    }

    public VehicleState(String modelName, String plate, String imageUrl, String vin, boolean z, boolean z2, DoorState doors, boolean z3, boolean z4, boolean z5, int i, int i2, boolean z6, double d, boolean z7, double d2, int i3, double d3, double d4, boolean z8, double d5, double d6, double d7, double d8, int i4, String location, double d9, double d10, long j) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(plate, "plate");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(doors, "doors");
        Intrinsics.checkNotNullParameter(location, "location");
        this.modelName = modelName;
        this.plate = plate;
        this.imageUrl = imageUrl;
        this.vin = vin;
        this.online = z;
        this.locked = z2;
        this.doors = doors;
        this.windowsOpen = z3;
        this.trunkOpen = z4;
        this.skyWindowOpen = z5;
        this.batteryPercent = i;
        this.rangeKm = i2;
        this.charging = z6;
        this.chargePowerKw = d;
        this.acOn = z7;
        this.acTempC = d2;
        this.cycleMode = i3;
        this.insideTempC = d3;
        this.outsideTempC = d4;
        this.tirePressureOk = z8;
        this.tireFl = d5;
        this.tireFr = d6;
        this.tireRl = d7;
        this.tireRr = d8;
        this.odometerKm = i4;
        this.location = location;
        this.lat = d9;
        this.lon = d10;
        this.updatedAt = j;
    }

    public /* synthetic */ VehicleState(String str, String str2, String str3, String str4, boolean z, boolean z2, DoorState doorState, boolean z3, boolean z4, boolean z5, int i, int i2, boolean z6, double d, boolean z7, double d2, int i3, double d3, double d4, boolean z8, double d5, double d6, double d7, double d8, int i4, String str5, double d9, double d10, long j, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "汉 EV 四驱旗舰型" : str, (i5 & 2) != 0 ? "粤B·D12345" : str2, (i5 & 4) != 0 ? "" : str3, (i5 & 8) != 0 ? "LGXCE6CB0N0000001" : str4, (i5 & 16) != 0 ? true : z, (i5 & 32) != 0 ? true : z2, (i5 & 64) != 0 ? new DoorState(false, false, false, false, 15, null) : doorState, (i5 & 128) != 0 ? false : z3, (i5 & 256) != 0 ? false : z4, (i5 & 512) != 0 ? false : z5, (i5 & 1024) != 0 ? 82 : i, (i5 & 2048) != 0 ? 512 : i2, (i5 & 4096) != 0 ? false : z6, (i5 & 8192) != 0 ? 0.0d : d, (i5 & 16384) != 0 ? false : z7, (i5 & 32768) != 0 ? 24.0d : d2, (i5 & 65536) == 0 ? i3 : 0, (i5 & 131072) != 0 ? 27.0d : d3, (i5 & 262144) != 0 ? 21.0d : d4, (i5 & 524288) != 0 ? true : z8, (i5 & 1048576) != 0 ? 0.0d : d5, (i5 & 2097152) != 0 ? 0.0d : d6, (i5 & 4194304) != 0 ? 0.0d : d7, (i5 & 8388608) != 0 ? 0.0d : d8, (i5 & 16777216) != 0 ? 12345 : i4, (i5 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? "深圳市坪山区比亚迪总部" : str5, (i5 & 67108864) != 0 ? 0.0d : d9, (i5 & GroupFlagsKt.HasRecompositionRequiredFlag) == 0 ? d10 : 0.0d, (i5 & GroupFlagsKt.IsMovableContentFlag) != 0 ? System.currentTimeMillis() : j);
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getPlate() {
        return this.plate;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getVin() {
        return this.vin;
    }

    public final boolean getOnline() {
        return this.online;
    }

    public final boolean getLocked() {
        return this.locked;
    }

    public final DoorState getDoors() {
        return this.doors;
    }

    public final boolean getWindowsOpen() {
        return this.windowsOpen;
    }

    public final boolean getTrunkOpen() {
        return this.trunkOpen;
    }

    public final boolean getSkyWindowOpen() {
        return this.skyWindowOpen;
    }

    public final int getBatteryPercent() {
        return this.batteryPercent;
    }

    public final int getRangeKm() {
        return this.rangeKm;
    }

    public final boolean getCharging() {
        return this.charging;
    }

    public final double getChargePowerKw() {
        return this.chargePowerKw;
    }

    public final boolean getAcOn() {
        return this.acOn;
    }

    public final double getAcTempC() {
        return this.acTempC;
    }

    public final int getCycleMode() {
        return this.cycleMode;
    }

    public final double getInsideTempC() {
        return this.insideTempC;
    }

    public final double getOutsideTempC() {
        return this.outsideTempC;
    }

    public final boolean getTirePressureOk() {
        return this.tirePressureOk;
    }

    public final double getTireFl() {
        return this.tireFl;
    }

    public final double getTireFr() {
        return this.tireFr;
    }

    public final double getTireRl() {
        return this.tireRl;
    }

    public final double getTireRr() {
        return this.tireRr;
    }

    public final int getOdometerKm() {
        return this.odometerKm;
    }

    public final String getLocation() {
        return this.location;
    }

    public final double getLat() {
        return this.lat;
    }

    public final double getLon() {
        return this.lon;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final boolean getDoorsClosed() {
        return !this.doors.getAnyOpen();
    }
}
