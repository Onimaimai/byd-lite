package com.byd.lite.data;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013Ê\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, d2 = {"Lcom/byd/lite/data/DoorState;", "", "frontLeft", "", "frontRight", "rearLeft", "rearRight", "<init>", "(ZZZZ)V", "getFrontLeft", "()Z", "getFrontRight", "getRearLeft", "getRearRight", "anyOpen", "getAnyOpen", "openCount", "", "getOpenCount", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class DoorState {
    public static final int $stable = 0;
    private final boolean frontLeft;
    private final boolean frontRight;
    private final boolean rearLeft;
    private final boolean rearRight;

    public DoorState() {
        this(false, false, false, false, 15, null);
    }

    public static /* synthetic */ DoorState copy$default(DoorState doorState, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = doorState.frontLeft;
        }
        if ((i & 2) != 0) {
            z2 = doorState.frontRight;
        }
        if ((i & 4) != 0) {
            z3 = doorState.rearLeft;
        }
        if ((i & 8) != 0) {
            z4 = doorState.rearRight;
        }
        return doorState.copy(z, z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFrontLeft() {
        return this.frontLeft;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFrontRight() {
        return this.frontRight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRearLeft() {
        return this.rearLeft;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRearRight() {
        return this.rearRight;
    }

    public final DoorState copy(boolean frontLeft, boolean frontRight, boolean rearLeft, boolean rearRight) {
        return new DoorState(frontLeft, frontRight, rearLeft, rearRight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoorState)) {
            return false;
        }
        DoorState doorState = (DoorState) other;
        return this.frontLeft == doorState.frontLeft && this.frontRight == doorState.frontRight && this.rearLeft == doorState.rearLeft && this.rearRight == doorState.rearRight;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.frontLeft) * 31) + Boolean.hashCode(this.frontRight)) * 31) + Boolean.hashCode(this.rearLeft)) * 31) + Boolean.hashCode(this.rearRight);
    }

    public String toString() {
        return "DoorState(frontLeft=" + this.frontLeft + ", frontRight=" + this.frontRight + ", rearLeft=" + this.rearLeft + ", rearRight=" + this.rearRight + ")";
    }

    public DoorState(boolean z, boolean z2, boolean z3, boolean z4) {
        this.frontLeft = z;
        this.frontRight = z2;
        this.rearLeft = z3;
        this.rearRight = z4;
    }

    public /* synthetic */ DoorState(boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4);
    }

    public final boolean getFrontLeft() {
        return this.frontLeft;
    }

    public final boolean getFrontRight() {
        return this.frontRight;
    }

    public final boolean getRearLeft() {
        return this.rearLeft;
    }

    public final boolean getRearRight() {
        return this.rearRight;
    }

    public final boolean getAnyOpen() {
        return this.frontLeft || this.frontRight || this.rearLeft || this.rearRight;
    }

    public final int getOpenCount() {
        int i = 0;
        List listListOf = CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.valueOf(this.frontLeft), Boolean.valueOf(this.frontRight), Boolean.valueOf(this.rearLeft), Boolean.valueOf(this.rearRight)});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return 0;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }
}
