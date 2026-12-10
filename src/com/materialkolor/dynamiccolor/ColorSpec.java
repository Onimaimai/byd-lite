package com.materialkolor.dynamiccolor;

import com.materialkolor.hct.Hct;
import com.materialkolor.palettes.TonalPalette;
import com.materialkolor.scheme.DynamicScheme;
import com.materialkolor.scheme.Variant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ColorSpec.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0001^J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\n\u0010$\u001a\u0004\u0018\u00010\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\n\u0010)\u001a\u0004\u0018\u00010\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&J\b\u0010,\u001a\u00020\u0003H&J\b\u0010-\u001a\u00020\u0003H&J\n\u0010.\u001a\u0004\u0018\u00010\u0003H&J\b\u0010/\u001a\u00020\u0003H&J\b\u00100\u001a\u00020\u0003H&J\b\u00101\u001a\u00020\u0003H&J\b\u00102\u001a\u00020\u0003H&J\b\u00103\u001a\u00020\u0003H&J\b\u00104\u001a\u00020\u0003H&J\b\u00105\u001a\u00020\u0003H&J\b\u00106\u001a\u00020\u0003H&J\b\u00107\u001a\u00020\u0003H&J\b\u00108\u001a\u00020\u0003H&J\b\u00109\u001a\u00020\u0003H&J\b\u0010:\u001a\u00020\u0003H&J\b\u0010;\u001a\u00020\u0003H&J\b\u0010<\u001a\u00020\u0003H&J\b\u0010=\u001a\u00020\u0003H&J\b\u0010>\u001a\u00020\u0003H&J\b\u0010?\u001a\u00020\u0003H&J\b\u0010@\u001a\u00020\u0003H&J\b\u0010A\u001a\u00020\u0003H&J\b\u0010B\u001a\u00020\u0003H&J\b\u0010C\u001a\u00020\u0003H&J\b\u0010D\u001a\u00020\u0003H&J\b\u0010E\u001a\u00020\u0003H&J\u0010\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020HH&J\u0018\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020\u0003H&J\u0018\u0010M\u001a\u00020N2\u0006\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020\u0003H&J0\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&J0\u0010Y\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&J0\u0010Z\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&J0\u0010[\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&J0\u0010\\\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&J2\u0010]\u001a\u0004\u0018\u00010P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020NH&¨\u0006_À\u0006\u0003"}, d2 = {"Lcom/materialkolor/dynamiccolor/ColorSpec;", "", "primaryPaletteKeyColor", "Lcom/materialkolor/dynamiccolor/DynamicColor;", "secondaryPaletteKeyColor", "tertiaryPaletteKeyColor", "neutralPaletteKeyColor", "neutralVariantPaletteKeyColor", "errorPaletteKeyColor", "background", "onBackground", "surface", "surfaceDim", "surfaceBright", "surfaceContainerLowest", "surfaceContainerLow", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "onSurface", "surfaceVariant", "onSurfaceVariant", "inverseSurface", "inverseOnSurface", "outline", "outlineVariant", "shadow", "scrim", "surfaceTint", "primary", "primaryDim", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "secondaryDim", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "tertiaryDim", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "error", "errorDim", "onError", "errorContainer", "onErrorContainer", "primaryFixed", "primaryFixedDim", "onPrimaryFixed", "onPrimaryFixedVariant", "secondaryFixed", "secondaryFixedDim", "onSecondaryFixed", "onSecondaryFixedVariant", "tertiaryFixed", "tertiaryFixedDim", "onTertiaryFixed", "onTertiaryFixedVariant", "controlActivated", "controlNormal", "controlHighlight", "textPrimaryInverse", "textSecondaryAndTertiaryInverse", "textPrimaryInverseDisableOnly", "textSecondaryAndTertiaryInverseDisabled", "textHintInverse", "highestSurface", "s", "Lcom/materialkolor/scheme/DynamicScheme;", "getHct", "Lcom/materialkolor/hct/Hct;", "scheme", "color", "getTone", "", "getPrimaryPalette", "Lcom/materialkolor/palettes/TonalPalette;", "variant", "Lcom/materialkolor/scheme/Variant;", "sourceColorHct", "isDark", "", "platform", "Lcom/materialkolor/scheme/DynamicScheme$Platform;", "contrastLevel", "getSecondaryPalette", "getTertiaryPalette", "getNeutralPalette", "getNeutralVariantPalette", "getErrorPalette", "SpecVersion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ColorSpec {
    DynamicColor background();

    DynamicColor controlActivated();

    DynamicColor controlHighlight();

    DynamicColor controlNormal();

    DynamicColor error();

    DynamicColor errorContainer();

    DynamicColor errorDim();

    DynamicColor errorPaletteKeyColor();

    TonalPalette getErrorPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel);

    Hct getHct(DynamicScheme scheme, DynamicColor color);

    TonalPalette getNeutralPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel);

    TonalPalette getNeutralVariantPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel);

    TonalPalette getPrimaryPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel);

    TonalPalette getSecondaryPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel);

    TonalPalette getTertiaryPalette(Variant variant, Hct sourceColorHct, boolean isDark, DynamicScheme.Platform platform, double contrastLevel);

    double getTone(DynamicScheme scheme, DynamicColor color);

    DynamicColor highestSurface(DynamicScheme s);

    DynamicColor inverseOnSurface();

    DynamicColor inversePrimary();

    DynamicColor inverseSurface();

    DynamicColor neutralPaletteKeyColor();

    DynamicColor neutralVariantPaletteKeyColor();

    DynamicColor onBackground();

    DynamicColor onError();

    DynamicColor onErrorContainer();

    DynamicColor onPrimary();

    DynamicColor onPrimaryContainer();

    DynamicColor onPrimaryFixed();

    DynamicColor onPrimaryFixedVariant();

    DynamicColor onSecondary();

    DynamicColor onSecondaryContainer();

    DynamicColor onSecondaryFixed();

    DynamicColor onSecondaryFixedVariant();

    DynamicColor onSurface();

    DynamicColor onSurfaceVariant();

    DynamicColor onTertiary();

    DynamicColor onTertiaryContainer();

    DynamicColor onTertiaryFixed();

    DynamicColor onTertiaryFixedVariant();

    DynamicColor outline();

    DynamicColor outlineVariant();

    DynamicColor primary();

    DynamicColor primaryContainer();

    DynamicColor primaryDim();

    DynamicColor primaryFixed();

    DynamicColor primaryFixedDim();

    DynamicColor primaryPaletteKeyColor();

    DynamicColor scrim();

    DynamicColor secondary();

    DynamicColor secondaryContainer();

    DynamicColor secondaryDim();

    DynamicColor secondaryFixed();

    DynamicColor secondaryFixedDim();

    DynamicColor secondaryPaletteKeyColor();

    DynamicColor shadow();

    DynamicColor surface();

    DynamicColor surfaceBright();

    DynamicColor surfaceContainer();

    DynamicColor surfaceContainerHigh();

    DynamicColor surfaceContainerHighest();

    DynamicColor surfaceContainerLow();

    DynamicColor surfaceContainerLowest();

    DynamicColor surfaceDim();

    DynamicColor surfaceTint();

    DynamicColor surfaceVariant();

    DynamicColor tertiary();

    DynamicColor tertiaryContainer();

    DynamicColor tertiaryDim();

    DynamicColor tertiaryFixed();

    DynamicColor tertiaryFixedDim();

    DynamicColor tertiaryPaletteKeyColor();

    DynamicColor textHintInverse();

    DynamicColor textPrimaryInverse();

    DynamicColor textPrimaryInverseDisableOnly();

    DynamicColor textSecondaryAndTertiaryInverse();

    DynamicColor textSecondaryAndTertiaryInverseDisabled();

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.materialkolor.dynamiccolor.ColorSpec$SpecVersion, still in use, count: 1, list:
      (r0v0 com.materialkolor.dynamiccolor.ColorSpec$SpecVersion) from 0x002a: SPUT (r0v0 com.materialkolor.dynamiccolor.ColorSpec$SpecVersion) (LINE:21) com.materialkolor.dynamiccolor.ColorSpec.SpecVersion.Default com.materialkolor.dynamiccolor.ColorSpec$SpecVersion
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: ColorSpec.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "", "<init>", "(Ljava/lang/String;I)V", "SPEC_2021", "SPEC_2025", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SpecVersion {
        SPEC_2021,
        SPEC_2025;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final SpecVersion Default = new SpecVersion();

        public static EnumEntries<SpecVersion> getEntries() {
            return $ENTRIES;
        }

        public static SpecVersion valueOf(String str) {
            return (SpecVersion) Enum.valueOf(SpecVersion.class, str);
        }

        public static SpecVersion[] values() {
            return (SpecVersion[]) $VALUES.clone();
        }

        private SpecVersion() {
            super(str, i);
        }

        static {
        }

        /* JADX INFO: compiled from: ColorSpec.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion$Companion;", "", "<init>", "()V", "Default", "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "getDefault", "()Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final SpecVersion getDefault() {
                return SpecVersion.Default;
            }
        }
    }
}
