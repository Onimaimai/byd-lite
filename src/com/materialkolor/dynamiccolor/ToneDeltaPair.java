package com.materialkolor.dynamiccolor;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToneDeltaPair.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001 B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lcom/materialkolor/dynamiccolor/ToneDeltaPair;", "", "roleA", "Lcom/materialkolor/dynamiccolor/DynamicColor;", "roleB", "delta", "", "polarity", "Lcom/materialkolor/dynamiccolor/TonePolarity;", "stayTogether", "", "deltaConstraint", "Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;", "<init>", "(Lcom/materialkolor/dynamiccolor/DynamicColor;Lcom/materialkolor/dynamiccolor/DynamicColor;DLcom/materialkolor/dynamiccolor/TonePolarity;ZLcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;)V", "getRoleA", "()Lcom/materialkolor/dynamiccolor/DynamicColor;", "getRoleB", "getDelta", "()D", "getPolarity", "()Lcom/materialkolor/dynamiccolor/TonePolarity;", "getStayTogether", "()Z", "getDeltaConstraint", "()Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;", "equals", "other", "hashCode", "", "toString", "", "DeltaConstraint", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ToneDeltaPair {
    private final double delta;
    private final DeltaConstraint deltaConstraint;
    private final TonePolarity polarity;
    private final DynamicColor roleA;
    private final DynamicColor roleB;
    private final boolean stayTogether;

    /* JADX INFO: compiled from: ToneDeltaPair.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;", "", "<init>", "(Ljava/lang/String;I)V", "EXACT", "NEARER", "FARTHER", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum DeltaConstraint {
        EXACT,
        NEARER,
        FARTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<DeltaConstraint> getEntries() {
            return $ENTRIES;
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToneDeltaPair)) {
            return false;
        }
        ToneDeltaPair toneDeltaPair = (ToneDeltaPair) other;
        return Intrinsics.areEqual(this.roleA, toneDeltaPair.roleA) && Intrinsics.areEqual(this.roleB, toneDeltaPair.roleB) && Double.compare(this.delta, toneDeltaPair.delta) == 0 && this.polarity == toneDeltaPair.polarity && this.stayTogether == toneDeltaPair.stayTogether && this.deltaConstraint == toneDeltaPair.deltaConstraint;
    }

    public int hashCode() {
        return (((((((((this.roleA.hashCode() * 31) + this.roleB.hashCode()) * 31) + Double.hashCode(this.delta)) * 31) + this.polarity.hashCode()) * 31) + Boolean.hashCode(this.stayTogether)) * 31) + this.deltaConstraint.hashCode();
    }

    public String toString() {
        return "ToneDeltaPair(roleA=" + this.roleA + ", roleB=" + this.roleB + ", delta=" + this.delta + ", polarity=" + this.polarity + ", stayTogether=" + this.stayTogether + ", deltaConstraint=" + this.deltaConstraint + ")";
    }

    public ToneDeltaPair(DynamicColor roleA, DynamicColor roleB, double d, TonePolarity polarity, boolean z, DeltaConstraint deltaConstraint) {
        Intrinsics.checkNotNullParameter(roleA, "roleA");
        Intrinsics.checkNotNullParameter(roleB, "roleB");
        Intrinsics.checkNotNullParameter(polarity, "polarity");
        Intrinsics.checkNotNullParameter(deltaConstraint, "deltaConstraint");
        this.roleA = roleA;
        this.roleB = roleB;
        this.delta = d;
        this.polarity = polarity;
        this.stayTogether = z;
        this.deltaConstraint = deltaConstraint;
    }

    public final DynamicColor getRoleA() {
        return this.roleA;
    }

    public final DynamicColor getRoleB() {
        return this.roleB;
    }

    public final double getDelta() {
        return this.delta;
    }

    public final TonePolarity getPolarity() {
        return this.polarity;
    }

    public final boolean getStayTogether() {
        return this.stayTogether;
    }

    public /* synthetic */ ToneDeltaPair(DynamicColor dynamicColor, DynamicColor dynamicColor2, double d, TonePolarity tonePolarity, boolean z, DeltaConstraint deltaConstraint, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dynamicColor, dynamicColor2, d, tonePolarity, (i & 16) != 0 ? true : z, (i & 32) != 0 ? DeltaConstraint.EXACT : deltaConstraint);
    }

    public final DeltaConstraint getDeltaConstraint() {
        return this.deltaConstraint;
    }
}
