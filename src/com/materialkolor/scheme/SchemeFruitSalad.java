package com.materialkolor.scheme;

import com.materialkolor.dynamiccolor.ColorSpec;
import com.materialkolor.dynamiccolor.ColorSpecs;
import com.materialkolor.hct.Hct;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchemeFruitSalad.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/materialkolor/scheme/SchemeFruitSalad;", "Lcom/materialkolor/scheme/DynamicScheme;", "sourceColorHct", "Lcom/materialkolor/hct/Hct;", "isDark", "", "contrastLevel", "", "specVersion", "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "platform", "Lcom/materialkolor/scheme/DynamicScheme$Platform;", "<init>", "(Lcom/materialkolor/hct/Hct;ZDLcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/DynamicScheme$Platform;)V", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SchemeFruitSalad extends DynamicScheme {
    public /* synthetic */ SchemeFruitSalad(Hct hct, boolean z, double d, ColorSpec.SpecVersion specVersion, DynamicScheme.Platform platform, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(hct, z, d, (i & 8) != 0 ? ColorSpec.SpecVersion.INSTANCE.getDefault() : specVersion, (i & 16) != 0 ? DynamicScheme.Platform.INSTANCE.getDefault() : platform);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchemeFruitSalad(Hct sourceColorHct, boolean z, double d, ColorSpec.SpecVersion specVersion, DynamicScheme.Platform platform) {
        super(sourceColorHct, Variant.FRUIT_SALAD, z, d, platform, specVersion, ColorSpecs.INSTANCE.get(specVersion).getPrimaryPalette(Variant.FRUIT_SALAD, sourceColorHct, z, platform, d), ColorSpecs.INSTANCE.get(specVersion).getSecondaryPalette(Variant.FRUIT_SALAD, sourceColorHct, z, platform, d), ColorSpecs.INSTANCE.get(specVersion).getTertiaryPalette(Variant.FRUIT_SALAD, sourceColorHct, z, platform, d), ColorSpecs.INSTANCE.get(specVersion).getNeutralPalette(Variant.FRUIT_SALAD, sourceColorHct, z, platform, d), ColorSpecs.INSTANCE.get(specVersion).getNeutralVariantPalette(Variant.FRUIT_SALAD, sourceColorHct, z, platform, d), ColorSpecs.INSTANCE.get(specVersion).getErrorPalette(Variant.FRUIT_SALAD, sourceColorHct, z, platform, d));
        Intrinsics.checkNotNullParameter(sourceColorHct, "sourceColorHct");
        Intrinsics.checkNotNullParameter(specVersion, "specVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
    }
}
