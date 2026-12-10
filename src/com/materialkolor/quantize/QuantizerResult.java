package com.materialkolor.quantize;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuantizerResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081@\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0088\u0001\u0002¨\u0006\u000f"}, d2 = {"Lcom/materialkolor/quantize/QuantizerResult;", "", "colorToCount", "", "", "constructor-impl", "(Ljava/util/Map;)Ljava/util/Map;", "getColorToCount", "()Ljava/util/Map;", "equals", "", "other", "hashCode", "toString", "", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
@JvmInline
public final class QuantizerResult {
    private final Map<Integer, Integer> colorToCount;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ QuantizerResult m8635boximpl(Map map) {
        return new QuantizerResult(map);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static Map<Integer, ? extends Integer> m8636constructorimpl(Map<Integer, Integer> colorToCount) {
        Intrinsics.checkNotNullParameter(colorToCount, "colorToCount");
        return colorToCount;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8637equalsimpl(Map<Integer, ? extends Integer> map, Object obj) {
        return (obj instanceof QuantizerResult) && Intrinsics.areEqual(map, ((QuantizerResult) obj).getColorToCount());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8638equalsimpl0(Map<Integer, ? extends Integer> map, Map<Integer, ? extends Integer> map2) {
        return Intrinsics.areEqual(map, map2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8639hashCodeimpl(Map<Integer, ? extends Integer> map) {
        return map.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8640toStringimpl(Map<Integer, ? extends Integer> map) {
        return "QuantizerResult(colorToCount=" + map + ")";
    }

    public boolean equals(Object other) {
        return m8637equalsimpl(this.colorToCount, other);
    }

    public int hashCode() {
        return m8639hashCodeimpl(this.colorToCount);
    }

    public String toString() {
        return m8640toStringimpl(this.colorToCount);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ Map getColorToCount() {
        return this.colorToCount;
    }

    private /* synthetic */ QuantizerResult(Map map) {
        this.colorToCount = map;
    }

    public final Map<Integer, Integer> getColorToCount() {
        return this.colorToCount;
    }
}
