package com.materialkolor.hct;

import com.materialkolor.utils.ColorUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Hct.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0007J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u0013\u0010\u001c\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001e\u001a\u00020\u0003H\u0016J\b\u0010\u001f\u001a\u00020 H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\""}, d2 = {"Lcom/materialkolor/hct/Hct;", "", "argb", "", "<init>", "(I)V", "hue", "", "getHue", "()D", "chroma", "getChroma", "tone", "getTone", "toInt", "withHue", "newHue", "withChroma", "newChroma", "withTone", "newTone", "inViewingConditions", "vc", "Lcom/materialkolor/hct/ViewingConditions;", "isBlue", "", "isYellow", "isCyan", "equals", "other", "hashCode", "toString", "", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Hct {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int argb;
    private final double chroma;
    private final double hue;
    private final double tone;

    public /* synthetic */ Hct(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Hct) && this.argb == ((Hct) other).argb;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public int getArgb() {
        return this.argb;
    }

    public String toString() {
        return "Hct(argb=" + this.argb + ")";
    }

    private Hct(int i) {
        this.argb = i;
        Cam16 cam16FromInt = Cam16.INSTANCE.fromInt(i);
        this.hue = cam16FromInt.getHue();
        this.chroma = cam16FromInt.getChroma();
        this.tone = ColorUtils.INSTANCE.lstarFromArgb(i);
    }

    public final double getHue() {
        return this.hue;
    }

    public final double getChroma() {
        return this.chroma;
    }

    public final double getTone() {
        return this.tone;
    }

    public final int toInt() {
        return this.argb;
    }

    public final Hct withHue(double newHue) {
        return new Hct(HctSolver.INSTANCE.solveToInt(newHue, this.chroma, this.tone));
    }

    public final Hct withChroma(double newChroma) {
        return new Hct(HctSolver.INSTANCE.solveToInt(this.hue, newChroma, this.tone));
    }

    public final Hct withTone(double newTone) {
        return new Hct(HctSolver.INSTANCE.solveToInt(this.hue, this.chroma, newTone));
    }

    public final Hct inViewingConditions(ViewingConditions vc) {
        Intrinsics.checkNotNullParameter(vc, "vc");
        double[] dArrXyzInViewingConditions = Cam16.INSTANCE.fromInt(toInt()).xyzInViewingConditions(vc, null);
        Cam16 cam16FromXyzInViewingConditions = Cam16.INSTANCE.fromXyzInViewingConditions(dArrXyzInViewingConditions[0], dArrXyzInViewingConditions[1], dArrXyzInViewingConditions[2], ViewingConditions.INSTANCE.getDEFAULT());
        return INSTANCE.from(cam16FromXyzInViewingConditions.getHue(), cam16FromXyzInViewingConditions.getChroma(), ColorUtils.INSTANCE.lstarFromY(dArrXyzInViewingConditions[1]));
    }

    public final boolean isBlue() {
        return INSTANCE.isBlue(this.hue);
    }

    public final boolean isYellow() {
        return INSTANCE.isYellow(this.hue);
    }

    public final boolean isCyan() {
        return INSTANCE.isCyan(this.hue);
    }

    /* JADX INFO: compiled from: Hct.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u0011"}, d2 = {"Lcom/materialkolor/hct/Hct$Companion;", "", "<init>", "()V", "from", "Lcom/materialkolor/hct/Hct;", "hue", "", "chroma", "tone", "fromInt", "argb", "", "isBlue", "", "isYellow", "isCyan", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isBlue(double hue) {
            return hue >= 250.0d && hue < 270.0d;
        }

        public final boolean isCyan(double hue) {
            return hue >= 170.0d && hue < 207.0d;
        }

        public final boolean isYellow(double hue) {
            return hue >= 105.0d && hue < 125.0d;
        }

        private Companion() {
        }

        public final Hct from(double hue, double chroma, double tone) {
            return new Hct(HctSolver.INSTANCE.solveToInt(hue, chroma, tone), null);
        }

        public final Hct fromInt(int argb) {
            return new Hct(argb, null);
        }
    }
}
