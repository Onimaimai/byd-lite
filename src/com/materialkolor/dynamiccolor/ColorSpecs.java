package com.materialkolor.dynamiccolor;

import kotlin.Metadata;

/* JADX INFO: compiled from: ColorSpecs.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/materialkolor/dynamiccolor/ColorSpecs;", "", "<init>", "()V", "SPEC_2021", "Lcom/materialkolor/dynamiccolor/ColorSpec;", "SPEC_2025", "get", "specVersion", "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ColorSpecs {
    public static final ColorSpecs INSTANCE = new ColorSpecs();
    private static final ColorSpec SPEC_2021 = new ColorSpec2021();
    private static final ColorSpec SPEC_2025 = new ColorSpec2025();

    private ColorSpecs() {
    }

    public final ColorSpec get(ColorSpec.SpecVersion specVersion) {
        return specVersion == ColorSpec.SpecVersion.SPEC_2025 ? SPEC_2025 : SPEC_2021;
    }
}
