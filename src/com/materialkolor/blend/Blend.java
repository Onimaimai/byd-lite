package com.materialkolor.blend;

import com.materialkolor.hct.Cam16;
import com.materialkolor.hct.Hct;
import com.materialkolor.utils.ColorUtils;
import com.materialkolor.utils.MathUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Blend.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0016\u0010\u0004\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r¨\u0006\u000f"}, d2 = {"Lcom/materialkolor/blend/Blend;", "", "<init>", "()V", "harmonize", "", "designColor", "sourceColor", "Lcom/materialkolor/hct/Hct;", "hctHue", "from", "to", "amount", "", "cam16Ucs", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Blend {
    public static final Blend INSTANCE = new Blend();

    private Blend() {
    }

    public final int harmonize(int designColor, int sourceColor) {
        return harmonize(Hct.INSTANCE.fromInt(designColor), Hct.INSTANCE.fromInt(sourceColor)).toInt();
    }

    public final Hct harmonize(Hct designColor, Hct sourceColor) {
        Intrinsics.checkNotNullParameter(designColor, "designColor");
        Intrinsics.checkNotNullParameter(sourceColor, "sourceColor");
        return Hct.INSTANCE.from(MathUtils.INSTANCE.sanitizeDegrees(designColor.getHue() + (Math.min(MathUtils.INSTANCE.differenceDegrees(designColor.getHue(), sourceColor.getHue()) * 0.5d, 15.0d) * MathUtils.INSTANCE.rotationDirection(designColor.getHue(), sourceColor.getHue()))), designColor.getChroma(), designColor.getTone());
    }

    public final int hctHue(int from, int to, double amount) {
        return Hct.INSTANCE.from(Cam16.INSTANCE.fromInt(cam16Ucs(from, to, amount)).getHue(), Cam16.INSTANCE.fromInt(from).getChroma(), ColorUtils.INSTANCE.lstarFromArgb(from)).toInt();
    }

    public final int cam16Ucs(int from, int to, double amount) {
        Cam16 cam16FromInt = Cam16.INSTANCE.fromInt(from);
        Cam16 cam16FromInt2 = Cam16.INSTANCE.fromInt(to);
        return Cam16.INSTANCE.fromUcs(MathUtils.INSTANCE.lerp(cam16FromInt.getJstar(), cam16FromInt2.getJstar(), amount), MathUtils.INSTANCE.lerp(cam16FromInt.getAstar(), cam16FromInt2.getAstar(), amount), MathUtils.INSTANCE.lerp(cam16FromInt.getBstar(), cam16FromInt2.getBstar(), amount)).toInt();
    }
}
