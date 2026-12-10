package com.materialkolor.score;

import com.materialkolor.hct.Hct;
import com.materialkolor.utils.MathUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Score.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/materialkolor/score/Score;", "", "<init>", "()V", "TARGET_CHROMA", "", "WEIGHT_PROPORTION", "WEIGHT_CHROMA_ABOVE", "WEIGHT_CHROMA_BELOW", "CUTOFF_CHROMA", "CUTOFF_EXCITED_PROPORTION", "score", "", "", "colorsToPopulation", "", "desired", "fallbackColorArgb", "filter", "", "(Ljava/util/Map;ILjava/lang/Integer;Z)Ljava/util/List;", "ScoredHCT", "ScoredComparator", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Score {
    private static final double CUTOFF_CHROMA = 5.0d;
    private static final double CUTOFF_EXCITED_PROPORTION = 0.01d;
    public static final Score INSTANCE = new Score();
    private static final double TARGET_CHROMA = 48.0d;
    private static final double WEIGHT_CHROMA_ABOVE = 0.3d;
    private static final double WEIGHT_CHROMA_BELOW = 0.1d;
    private static final double WEIGHT_PROPORTION = 0.7d;

    private Score() {
    }

    public static /* synthetic */ List score$default(Score score, Map map, int i, Integer num, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 4;
        }
        if ((i2 & 4) != 0) {
            num = -12417548;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        return score.score(map, i, num, z);
    }

    public final List<Integer> score(Map<Integer, Integer> colorsToPopulation, int desired, Integer fallbackColorArgb, boolean filter) {
        Intrinsics.checkNotNullParameter(colorsToPopulation, "colorsToPopulation");
        ArrayList<Hct> arrayList = new ArrayList();
        int[] iArr = new int[360];
        double d = 0.0d;
        for (Map.Entry<Integer, Integer> entry : colorsToPopulation.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            Hct hctFromInt = Hct.INSTANCE.fromInt(iIntValue);
            arrayList.add(hctFromInt);
            int iFloor = (int) Math.floor(hctFromInt.getHue());
            iArr[iFloor] = iArr[iFloor] + iIntValue2;
            d += (double) iIntValue2;
        }
        double[] dArr = new double[360];
        for (int i = 0; i < 360; i++) {
            double d2 = ((double) iArr[i]) / d;
            int i2 = i + 16;
            for (int i3 = i - 14; i3 < i2; i3++) {
                int iSanitizeDegrees = MathUtils.INSTANCE.sanitizeDegrees(i3);
                dArr[iSanitizeDegrees] = dArr[iSanitizeDegrees] + d2;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Hct hct : arrayList) {
            double d3 = dArr[MathUtils.INSTANCE.sanitizeDegrees((int) Math.rint(hct.getHue()))];
            if (!filter || (hct.getChroma() >= CUTOFF_CHROMA && d3 > CUTOFF_EXCITED_PROPORTION)) {
                arrayList2.add(new ScoredHCT(hct, (d3 * 100.0d * WEIGHT_PROPORTION) + ((hct.getChroma() - TARGET_CHROMA) * (hct.getChroma() < TARGET_CHROMA ? WEIGHT_CHROMA_BELOW : WEIGHT_CHROMA_ABOVE))));
            }
        }
        CollectionsKt.sortWith(arrayList2, new ScoredComparator());
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 90; 14 < i4; i4--) {
            arrayList3.clear();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Hct hct2 = ((ScoredHCT) it.next()).getHct();
                Iterator it2 = arrayList3.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList3.add(hct2);
                        break;
                    }
                } while (MathUtils.INSTANCE.differenceDegrees(hct2.getHue(), ((Hct) it2.next()).getHue()) >= i4);
                if (arrayList3.size() >= desired) {
                    break;
                }
            }
            if (arrayList3.size() >= desired) {
                break;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (arrayList3.isEmpty() && fallbackColorArgb != null) {
            arrayList4.add(fallbackColorArgb);
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(Integer.valueOf(((Hct) it3.next()).toInt()));
        }
        return arrayList4;
    }

    /* JADX INFO: compiled from: Score.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/materialkolor/score/Score$ScoredHCT;", "", "hct", "Lcom/materialkolor/hct/Hct;", "score", "", "<init>", "(Lcom/materialkolor/hct/Hct;D)V", "getHct", "()Lcom/materialkolor/hct/Hct;", "getScore", "()D", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class ScoredHCT {
        private final Hct hct;
        private final double score;

        public ScoredHCT(Hct hct, double d) {
            Intrinsics.checkNotNullParameter(hct, "hct");
            this.hct = hct;
            this.score = d;
        }

        public final Hct getHct() {
            return this.hct;
        }

        public final double getScore() {
            return this.score;
        }
    }

    /* JADX INFO: compiled from: Score.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/materialkolor/score/Score$ScoredComparator;", "Ljava/util/Comparator;", "Lcom/materialkolor/score/Score$ScoredHCT;", "Lkotlin/Comparator;", "<init>", "()V", "compare", "", "a", "b", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class ScoredComparator implements Comparator<ScoredHCT> {
        @Override // java.util.Comparator
        public int compare(ScoredHCT a, ScoredHCT b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            return ComparisonsKt.compareValues(Double.valueOf(b.getScore()), Double.valueOf(a.getScore()));
        }
    }
}
