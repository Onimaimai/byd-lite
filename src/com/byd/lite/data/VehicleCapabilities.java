package com.byd.lite.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bÊ\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, d2 = {"Lcom/byd/lite/data/VehicleCapabilities;", "", "supportsWingDoor", "", "supportsChargePort", "supportsFrontHatch", "supportsSeat", "supportsFridge", "<init>", "(ZZZZZ)V", "getSupportsWingDoor", "()Z", "getSupportsChargePort", "getSupportsFrontHatch", "getSupportsSeat", "getSupportsFridge", "supports", "command", "Lcom/byd/lite/data/ControlCommand;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class VehicleCapabilities {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final VehicleCapabilities Default = new VehicleCapabilities(false, false, false, false, false, 31, null);
    private final boolean supportsChargePort;
    private final boolean supportsFridge;
    private final boolean supportsFrontHatch;
    private final boolean supportsSeat;
    private final boolean supportsWingDoor;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ControlCommand.values().length];
            try {
                iArr[ControlCommand.WING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ControlCommand.WING_CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ControlCommand.CHARGE_L_OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ControlCommand.CHARGE_L_CLOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ControlCommand.CHARGE_R_OPEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ControlCommand.CHARGE_R_CLOSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ControlCommand.FRONT_HATCH_OPEN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ControlCommand.FRONT_HATCH_CLOSE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ControlCommand.SEAT_HEAT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ControlCommand.SEAT_VENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VehicleCapabilities() {
        this(false, false, false, false, false, 31, null);
    }

    public static /* synthetic */ VehicleCapabilities copy$default(VehicleCapabilities vehicleCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        if ((i & 1) != 0) {
            z = vehicleCapabilities.supportsWingDoor;
        }
        if ((i & 2) != 0) {
            z2 = vehicleCapabilities.supportsChargePort;
        }
        if ((i & 4) != 0) {
            z3 = vehicleCapabilities.supportsFrontHatch;
        }
        if ((i & 8) != 0) {
            z4 = vehicleCapabilities.supportsSeat;
        }
        if ((i & 16) != 0) {
            z5 = vehicleCapabilities.supportsFridge;
        }
        boolean z6 = z5;
        boolean z7 = z3;
        return vehicleCapabilities.copy(z, z2, z7, z4, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSupportsWingDoor() {
        return this.supportsWingDoor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSupportsChargePort() {
        return this.supportsChargePort;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSupportsFrontHatch() {
        return this.supportsFrontHatch;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSupportsSeat() {
        return this.supportsSeat;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSupportsFridge() {
        return this.supportsFridge;
    }

    public final VehicleCapabilities copy(boolean supportsWingDoor, boolean supportsChargePort, boolean supportsFrontHatch, boolean supportsSeat, boolean supportsFridge) {
        return new VehicleCapabilities(supportsWingDoor, supportsChargePort, supportsFrontHatch, supportsSeat, supportsFridge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleCapabilities)) {
            return false;
        }
        VehicleCapabilities vehicleCapabilities = (VehicleCapabilities) other;
        return this.supportsWingDoor == vehicleCapabilities.supportsWingDoor && this.supportsChargePort == vehicleCapabilities.supportsChargePort && this.supportsFrontHatch == vehicleCapabilities.supportsFrontHatch && this.supportsSeat == vehicleCapabilities.supportsSeat && this.supportsFridge == vehicleCapabilities.supportsFridge;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.supportsWingDoor) * 31) + Boolean.hashCode(this.supportsChargePort)) * 31) + Boolean.hashCode(this.supportsFrontHatch)) * 31) + Boolean.hashCode(this.supportsSeat)) * 31) + Boolean.hashCode(this.supportsFridge);
    }

    public String toString() {
        return "VehicleCapabilities(supportsWingDoor=" + this.supportsWingDoor + ", supportsChargePort=" + this.supportsChargePort + ", supportsFrontHatch=" + this.supportsFrontHatch + ", supportsSeat=" + this.supportsSeat + ", supportsFridge=" + this.supportsFridge + ")";
    }

    public VehicleCapabilities(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.supportsWingDoor = z;
        this.supportsChargePort = z2;
        this.supportsFrontHatch = z3;
        this.supportsSeat = z4;
        this.supportsFridge = z5;
    }

    public /* synthetic */ VehicleCapabilities(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? true : z4, (i & 16) != 0 ? false : z5);
    }

    public final boolean getSupportsWingDoor() {
        return this.supportsWingDoor;
    }

    public final boolean getSupportsChargePort() {
        return this.supportsChargePort;
    }

    public final boolean getSupportsFrontHatch() {
        return this.supportsFrontHatch;
    }

    public final boolean getSupportsSeat() {
        return this.supportsSeat;
    }

    public final boolean getSupportsFridge() {
        return this.supportsFridge;
    }

    public final boolean supports(ControlCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
        switch (WhenMappings.$EnumSwitchMapping$0[command.ordinal()]) {
            case 1:
            case 2:
                return this.supportsWingDoor;
            case 3:
            case 4:
            case 5:
            case 6:
                return this.supportsChargePort;
            case 7:
            case 8:
                return this.supportsFrontHatch;
            case 9:
            case 10:
                return this.supportsSeat;
            default:
                return true;
        }
    }

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/byd/lite/data/VehicleCapabilities$Companion;", "", "<init>", "()V", "Default", "Lcom/byd/lite/data/VehicleCapabilities;", "getDefault", "()Lcom/byd/lite/data/VehicleCapabilities;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VehicleCapabilities getDefault() {
            return VehicleCapabilities.Default;
        }
    }
}
