package com.materialkolor.quantize;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuantizerCelebi.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006¨\u0006\n"}, d2 = {"Lcom/materialkolor/quantize/QuantizerCelebi;", "", "<init>", "()V", "quantize", "", "", "pixels", "", "maxColors", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuantizerCelebi {
    public static final QuantizerCelebi INSTANCE = new QuantizerCelebi();

    private QuantizerCelebi() {
    }

    public final Map<Integer, Integer> quantize(int[] pixels, int maxColors) {
        Intrinsics.checkNotNullParameter(pixels, "pixels");
        Set<Integer> setKeySet = new QuantizerWu().mo8633quantizefcB6XJs(pixels, maxColors).keySet();
        int[] iArr = new int[setKeySet.size()];
        Iterator<Integer> it = setKeySet.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return QuantizerWsmeans.INSTANCE.quantize(pixels, iArr, maxColors);
    }
}
