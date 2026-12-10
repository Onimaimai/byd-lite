package com.materialkolor.dynamiccolor;

import com.materialkolor.scheme.DynamicScheme;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: MaterialDynamicColors.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 J2\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005J\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0005J\u0006\u0010\u0015\u001a\u00020\u0005J\u0006\u0010\u0016\u001a\u00020\u0005J\u0006\u0010\u0017\u001a\u00020\u0005J\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0005J\u0006\u0010\u001b\u001a\u00020\u0005J\u0006\u0010\u001c\u001a\u00020\u0005J\u0006\u0010\u001d\u001a\u00020\u0005J\u0006\u0010\u001e\u001a\u00020\u0005J\u0006\u0010\u001f\u001a\u00020\u0005J\u0006\u0010 \u001a\u00020\u0005J\u0006\u0010!\u001a\u00020\u0005J\u0006\u0010\"\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020\u0005J\u0006\u0010$\u001a\u00020\u0005J\u0006\u0010%\u001a\u00020\u0005J\u0006\u0010&\u001a\u00020\u0005J\u0006\u0010'\u001a\u00020\u0005J\u0006\u0010(\u001a\u00020\u0005J\u0006\u0010)\u001a\u00020\u0005J\u0006\u0010*\u001a\u00020\u0005J\u0006\u0010+\u001a\u00020\u0005J\u0006\u0010,\u001a\u00020\u0005J\u0006\u0010-\u001a\u00020\u0005J\u0006\u0010.\u001a\u00020\u0005J\u0006\u0010/\u001a\u00020\u0005J\u0006\u00100\u001a\u00020\u0005J\u0006\u00101\u001a\u00020\u0005J\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u0005J\u0006\u00104\u001a\u00020\u0005J\u0006\u00105\u001a\u00020\u0005J\u0006\u00106\u001a\u00020\u0005J\u0006\u00107\u001a\u00020\u0005J\u0006\u00108\u001a\u00020\u0005J\u0006\u00109\u001a\u00020\u0005J\u0006\u0010:\u001a\u00020\u0005J\u0006\u0010;\u001a\u00020\u0005J\u0006\u0010<\u001a\u00020\u0005J\u0006\u0010=\u001a\u00020\u0005J\u0006\u0010>\u001a\u00020\u0005J\u0006\u0010?\u001a\u00020\u0005J\u0006\u0010@\u001a\u00020\u0005J\u0006\u0010A\u001a\u00020\u0005J\u0006\u0010B\u001a\u00020\u0005J\u0006\u0010C\u001a\u00020\u0005J\u0006\u0010D\u001a\u00020\u0005J\u0006\u0010E\u001a\u00020\u0005J\u0006\u0010F\u001a\u00020\u0005J\u0012\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050I0H¨\u0006K"}, d2 = {"Lcom/materialkolor/dynamiccolor/MaterialDynamicColors;", "", "<init>", "()V", "highestSurface", "Lcom/materialkolor/dynamiccolor/DynamicColor;", "scheme", "Lcom/materialkolor/scheme/DynamicScheme;", "primaryPaletteKeyColor", "secondaryPaletteKeyColor", "tertiaryPaletteKeyColor", "errorPaletteKeyColor", "neutralPaletteKeyColor", "neutralVariantPaletteKeyColor", "background", "onBackground", "surface", "surfaceDim", "surfaceBright", "surfaceContainerLowest", "surfaceContainerLow", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "onSurface", "surfaceVariant", "onSurfaceVariant", "inverseSurface", "inverseOnSurface", "outline", "outlineVariant", "shadow", "scrim", "surfaceTint", "primary", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "error", "onError", "errorContainer", "onErrorContainer", "primaryFixed", "primaryFixedDim", "onPrimaryFixed", "onPrimaryFixedVariant", "secondaryFixed", "secondaryFixedDim", "onSecondaryFixed", "onSecondaryFixedVariant", "tertiaryFixed", "tertiaryFixedDim", "onTertiaryFixed", "onTertiaryFixedVariant", "controlActivated", "controlNormal", "controlHighlight", "textPrimaryInverse", "textSecondaryAndTertiaryInverse", "textPrimaryInverseDisableOnly", "textSecondaryAndTertiaryInverseDisabled", "textHintInverse", "allDynamicColors", "", "Lkotlin/reflect/KFunction0;", "Companion", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MaterialDynamicColors {
    private static final ColorSpec2025 colorSpec = new ColorSpec2025();

    public final DynamicColor highestSurface(DynamicScheme scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        return colorSpec.highestSurface(scheme);
    }

    public final DynamicColor primaryPaletteKeyColor() {
        return colorSpec.primaryPaletteKeyColor();
    }

    public final DynamicColor secondaryPaletteKeyColor() {
        return colorSpec.secondaryPaletteKeyColor();
    }

    public final DynamicColor tertiaryPaletteKeyColor() {
        return colorSpec.tertiaryPaletteKeyColor();
    }

    public final DynamicColor errorPaletteKeyColor() {
        return colorSpec.errorPaletteKeyColor();
    }

    public final DynamicColor neutralPaletteKeyColor() {
        return colorSpec.neutralPaletteKeyColor();
    }

    public final DynamicColor neutralVariantPaletteKeyColor() {
        return colorSpec.neutralVariantPaletteKeyColor();
    }

    public final DynamicColor background() {
        return colorSpec.background();
    }

    public final DynamicColor onBackground() {
        return colorSpec.onBackground();
    }

    public final DynamicColor surface() {
        return colorSpec.surface();
    }

    public final DynamicColor surfaceDim() {
        return colorSpec.surfaceDim();
    }

    public final DynamicColor surfaceBright() {
        return colorSpec.surfaceBright();
    }

    public final DynamicColor surfaceContainerLowest() {
        return colorSpec.surfaceContainerLowest();
    }

    public final DynamicColor surfaceContainerLow() {
        return colorSpec.surfaceContainerLow();
    }

    public final DynamicColor surfaceContainer() {
        return colorSpec.surfaceContainer();
    }

    public final DynamicColor surfaceContainerHigh() {
        return colorSpec.surfaceContainerHigh();
    }

    public final DynamicColor surfaceContainerHighest() {
        return colorSpec.surfaceContainerHighest();
    }

    public final DynamicColor onSurface() {
        return colorSpec.onSurface();
    }

    public final DynamicColor surfaceVariant() {
        return colorSpec.surfaceVariant();
    }

    public final DynamicColor onSurfaceVariant() {
        return colorSpec.onSurfaceVariant();
    }

    public final DynamicColor inverseSurface() {
        return colorSpec.inverseSurface();
    }

    public final DynamicColor inverseOnSurface() {
        return colorSpec.inverseOnSurface();
    }

    public final DynamicColor outline() {
        return colorSpec.outline();
    }

    public final DynamicColor outlineVariant() {
        return colorSpec.outlineVariant();
    }

    public final DynamicColor shadow() {
        return colorSpec.shadow();
    }

    public final DynamicColor scrim() {
        return colorSpec.scrim();
    }

    public final DynamicColor surfaceTint() {
        return colorSpec.surfaceTint();
    }

    public final DynamicColor primary() {
        return colorSpec.primary();
    }

    public final DynamicColor onPrimary() {
        return colorSpec.onPrimary();
    }

    public final DynamicColor primaryContainer() {
        return colorSpec.primaryContainer();
    }

    public final DynamicColor onPrimaryContainer() {
        return colorSpec.onPrimaryContainer();
    }

    public final DynamicColor inversePrimary() {
        return colorSpec.inversePrimary();
    }

    public final DynamicColor secondary() {
        return colorSpec.secondary();
    }

    public final DynamicColor onSecondary() {
        return colorSpec.onSecondary();
    }

    public final DynamicColor secondaryContainer() {
        return colorSpec.secondaryContainer();
    }

    public final DynamicColor onSecondaryContainer() {
        return colorSpec.onSecondaryContainer();
    }

    public final DynamicColor tertiary() {
        return colorSpec.tertiary();
    }

    public final DynamicColor onTertiary() {
        return colorSpec.onTertiary();
    }

    public final DynamicColor tertiaryContainer() {
        return colorSpec.tertiaryContainer();
    }

    public final DynamicColor onTertiaryContainer() {
        return colorSpec.onTertiaryContainer();
    }

    public final DynamicColor error() {
        return colorSpec.error();
    }

    public final DynamicColor onError() {
        return colorSpec.onError();
    }

    public final DynamicColor errorContainer() {
        return colorSpec.errorContainer();
    }

    public final DynamicColor onErrorContainer() {
        return colorSpec.onErrorContainer();
    }

    public final DynamicColor primaryFixed() {
        return colorSpec.primaryFixed();
    }

    public final DynamicColor primaryFixedDim() {
        return colorSpec.primaryFixedDim();
    }

    public final DynamicColor onPrimaryFixed() {
        return colorSpec.onPrimaryFixed();
    }

    public final DynamicColor onPrimaryFixedVariant() {
        return colorSpec.onPrimaryFixedVariant();
    }

    public final DynamicColor secondaryFixed() {
        return colorSpec.secondaryFixed();
    }

    public final DynamicColor secondaryFixedDim() {
        return colorSpec.secondaryFixedDim();
    }

    public final DynamicColor onSecondaryFixed() {
        return colorSpec.onSecondaryFixed();
    }

    public final DynamicColor onSecondaryFixedVariant() {
        return colorSpec.onSecondaryFixedVariant();
    }

    public final DynamicColor tertiaryFixed() {
        return colorSpec.tertiaryFixed();
    }

    public final DynamicColor tertiaryFixedDim() {
        return colorSpec.tertiaryFixedDim();
    }

    public final DynamicColor onTertiaryFixed() {
        return colorSpec.onTertiaryFixed();
    }

    public final DynamicColor onTertiaryFixedVariant() {
        return colorSpec.onTertiaryFixedVariant();
    }

    public final DynamicColor controlActivated() {
        return colorSpec.controlActivated();
    }

    public final DynamicColor controlNormal() {
        return colorSpec.controlNormal();
    }

    public final DynamicColor controlHighlight() {
        return colorSpec.controlHighlight();
    }

    public final DynamicColor textPrimaryInverse() {
        return colorSpec.textPrimaryInverse();
    }

    public final DynamicColor textSecondaryAndTertiaryInverse() {
        return colorSpec.textSecondaryAndTertiaryInverse();
    }

    public final DynamicColor textPrimaryInverseDisableOnly() {
        return colorSpec.textPrimaryInverseDisableOnly();
    }

    public final DynamicColor textSecondaryAndTertiaryInverseDisabled() {
        return colorSpec.textSecondaryAndTertiaryInverseDisabled();
    }

    public final DynamicColor textHintInverse() {
        return colorSpec.textHintInverse();
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$1, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass1(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "primaryPaletteKeyColor", "primaryPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).primaryPaletteKeyColor();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$2, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass2(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "secondaryPaletteKeyColor", "secondaryPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).secondaryPaletteKeyColor();
        }
    }

    public final List<KFunction<DynamicColor>> allDynamicColors() {
        return CollectionsKt.listOf((Object[]) new KFunction[]{new AnonymousClass1(this), new AnonymousClass2(this), new AnonymousClass3(this), new AnonymousClass4(this), new AnonymousClass5(this), new AnonymousClass6(this), new AnonymousClass7(this), new AnonymousClass8(this), new AnonymousClass9(this), new AnonymousClass10(this), new AnonymousClass11(this), new AnonymousClass12(this), new AnonymousClass13(this), new AnonymousClass14(this), new AnonymousClass15(this), new AnonymousClass16(this), new AnonymousClass17(this), new AnonymousClass18(this), new AnonymousClass19(this), new AnonymousClass20(this), new AnonymousClass21(this), new AnonymousClass22(this), new AnonymousClass23(this), new AnonymousClass24(this), new AnonymousClass25(this), new AnonymousClass26(this), new AnonymousClass27(this), new AnonymousClass28(this), new AnonymousClass29(this), new AnonymousClass30(this), new AnonymousClass31(this), new AnonymousClass32(this), new AnonymousClass33(this), new AnonymousClass34(this), new AnonymousClass35(this), new AnonymousClass36(this), new AnonymousClass37(this), new AnonymousClass38(this), new AnonymousClass39(this), new AnonymousClass40(this), new AnonymousClass41(this), new AnonymousClass42(this), new AnonymousClass43(this), new AnonymousClass44(this), new AnonymousClass45(this), new AnonymousClass46(this), new AnonymousClass47(this), new AnonymousClass48(this), new AnonymousClass49(this), new AnonymousClass50(this), new AnonymousClass51(this), new AnonymousClass52(this), new AnonymousClass53(this), new AnonymousClass54(this), new AnonymousClass55(this), new AnonymousClass56(this), new AnonymousClass57(this), new AnonymousClass58(this), new AnonymousClass59(this), new AnonymousClass60(this), new AnonymousClass61(this), new AnonymousClass62(this), new AnonymousClass63(this)});
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$3, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass3(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "tertiaryPaletteKeyColor", "tertiaryPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).tertiaryPaletteKeyColor();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$4, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass4(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "errorPaletteKeyColor", "errorPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).errorPaletteKeyColor();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$5, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass5(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "neutralPaletteKeyColor", "neutralPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).neutralPaletteKeyColor();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$6, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass6(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "neutralVariantPaletteKeyColor", "neutralVariantPaletteKeyColor()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).neutralVariantPaletteKeyColor();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$7, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass7(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "background", "background()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).background();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$8, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass8(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onBackground", "onBackground()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onBackground();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$9, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass9(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "surface", "surface()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).surface();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$10, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass10(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "surfaceDim", "surfaceDim()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).surfaceDim();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$11, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass11(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "surfaceBright", "surfaceBright()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).surfaceBright();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$12, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass12(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "surfaceContainerLowest", "surfaceContainerLowest()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).surfaceContainerLowest();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$13, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass13(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "surfaceContainerLow", "surfaceContainerLow()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).surfaceContainerLow();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$14, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass14 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass14(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "surfaceContainer", "surfaceContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).surfaceContainer();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$15, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass15(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "surfaceContainerHigh", "surfaceContainerHigh()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).surfaceContainerHigh();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$16, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass16 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass16(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "surfaceContainerHighest", "surfaceContainerHighest()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).surfaceContainerHighest();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$17, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass17 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass17(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onSurface", "onSurface()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onSurface();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$18, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass18 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass18(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "surfaceVariant", "surfaceVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).surfaceVariant();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$19, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass19 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass19(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onSurfaceVariant", "onSurfaceVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onSurfaceVariant();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$20, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass20 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass20(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "inverseSurface", "inverseSurface()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).inverseSurface();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$21, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass21 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass21(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "inverseOnSurface", "inverseOnSurface()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).inverseOnSurface();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$22, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass22 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass22(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "outline", "outline()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).outline();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$23, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass23 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass23(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "outlineVariant", "outlineVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).outlineVariant();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$24, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass24 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass24(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "shadow", "shadow()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).shadow();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$25, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass25 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass25(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "scrim", "scrim()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).scrim();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$26, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass26 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass26(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "surfaceTint", "surfaceTint()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).surfaceTint();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$27, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass27 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass27(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "primary", "primary()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).primary();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$28, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass28 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass28(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onPrimary", "onPrimary()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onPrimary();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$29, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass29 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass29(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "primaryContainer", "primaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).primaryContainer();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$30, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass30 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass30(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onPrimaryContainer", "onPrimaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onPrimaryContainer();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$31, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass31 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass31(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "inversePrimary", "inversePrimary()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).inversePrimary();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$32, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass32 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass32(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "secondary", "secondary()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).secondary();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$33, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass33 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass33(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onSecondary", "onSecondary()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onSecondary();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$34, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass34 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass34(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "secondaryContainer", "secondaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).secondaryContainer();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$35, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass35 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass35(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onSecondaryContainer", "onSecondaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onSecondaryContainer();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$36, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass36 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass36(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "tertiary", "tertiary()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).tertiary();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$37, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass37 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass37(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onTertiary", "onTertiary()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onTertiary();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$38, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass38 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass38(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "tertiaryContainer", "tertiaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).tertiaryContainer();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$39, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass39 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass39(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onTertiaryContainer", "onTertiaryContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onTertiaryContainer();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$40, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass40 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass40(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "error", "error()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).error();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$41, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass41 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass41(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onError", "onError()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onError();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$42, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass42 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass42(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "errorContainer", "errorContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).errorContainer();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$43, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass43 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass43(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onErrorContainer", "onErrorContainer()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onErrorContainer();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$44, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass44 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass44(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "primaryFixed", "primaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).primaryFixed();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$45, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass45 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass45(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "primaryFixedDim", "primaryFixedDim()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).primaryFixedDim();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$46, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass46 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass46(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onPrimaryFixed", "onPrimaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onPrimaryFixed();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$47, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass47 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass47(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onPrimaryFixedVariant", "onPrimaryFixedVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onPrimaryFixedVariant();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$48, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass48 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass48(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "secondaryFixed", "secondaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).secondaryFixed();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$49, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass49 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass49(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "secondaryFixedDim", "secondaryFixedDim()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).secondaryFixedDim();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$50, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass50 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass50(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onSecondaryFixed", "onSecondaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onSecondaryFixed();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$51, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass51 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass51(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onSecondaryFixedVariant", "onSecondaryFixedVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onSecondaryFixedVariant();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$52, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass52 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass52(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "tertiaryFixed", "tertiaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).tertiaryFixed();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$53, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass53 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass53(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "tertiaryFixedDim", "tertiaryFixedDim()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).tertiaryFixedDim();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$54, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass54 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass54(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onTertiaryFixed", "onTertiaryFixed()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onTertiaryFixed();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$55, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass55 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass55(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "onTertiaryFixedVariant", "onTertiaryFixedVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).onTertiaryFixedVariant();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$56, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass56 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass56(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "controlActivated", "controlActivated()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).controlActivated();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$57, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass57 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass57(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "controlNormal", "controlNormal()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).controlNormal();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$58, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass58 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass58(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "controlHighlight", "controlHighlight()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).controlHighlight();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$59, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass59 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass59(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "textPrimaryInverse", "textPrimaryInverse()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).textPrimaryInverse();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$60, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass60 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass60(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "textSecondaryAndTertiaryInverse", "textSecondaryAndTertiaryInverse()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).textSecondaryAndTertiaryInverse();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$61, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass61 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass61(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "textPrimaryInverseDisableOnly", "textPrimaryInverseDisableOnly()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).textPrimaryInverseDisableOnly();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$62, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass62 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass62(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "textSecondaryAndTertiaryInverseDisabled", "textSecondaryAndTertiaryInverseDisabled()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).textSecondaryAndTertiaryInverseDisabled();
        }
    }

    /* JADX INFO: renamed from: com.materialkolor.dynamiccolor.MaterialDynamicColors$allDynamicColors$63, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialDynamicColors.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass63 extends FunctionReferenceImpl implements Function0<DynamicColor> {
        AnonymousClass63(Object obj) {
            super(0, obj, MaterialDynamicColors.class, "textHintInverse", "textHintInverse()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DynamicColor invoke() {
            return ((MaterialDynamicColors) this.receiver).textHintInverse();
        }
    }
}
