package com.materialkolor.quantize;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: Quantizer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/materialkolor/quantize/Quantizer;", "", "quantize", "Lcom/materialkolor/quantize/QuantizerResult;", "pixels", "", "maxColors", "", "quantize-fcB6XJs", "([II)Ljava/util/Map;", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Quantizer {
    /* JADX INFO: renamed from: quantize-fcB6XJs, reason: not valid java name */
    Map<Integer, ? extends Integer> mo8633quantizefcB6XJs(int[] pixels, int maxColors);
}
