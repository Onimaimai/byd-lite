package com.materialkolor.quantize;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuantizerMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/materialkolor/quantize/QuantizerMap;", "Lcom/materialkolor/quantize/Quantizer;", "<init>", "()V", "colorToCount", "", "", "quantize", "Lcom/materialkolor/quantize/QuantizerResult;", "pixels", "", "maxColors", "quantize-2cFl40w", "([II)Ljava/util/Map;", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuantizerMap implements Quantizer {
    private Map<Integer, Integer> colorToCount;

    @Override // com.materialkolor.quantize.Quantizer
    /* JADX INFO: renamed from: quantize-2cFl40w, reason: not valid java name and merged with bridge method [inline-methods] */
    public Map<Integer, ? extends Integer> mo8633quantizefcB6XJs(int[] pixels, int maxColors) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNull(pixels);
        for (int i : pixels) {
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i));
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            linkedHashMap.put(Integer.valueOf(i), Integer.valueOf(iIntValue));
        }
        this.colorToCount = linkedHashMap;
        return QuantizerResult.m8636constructorimpl(linkedHashMap);
    }
}
