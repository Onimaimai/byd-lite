package com.byd.lite.charge;

import android.content.SharedPreferences;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.profileinstaller.ProfileVerifier;
import com.byd.lite.ui.components.ComponentsKt;
import com.byd.lite.widget.BgRefresh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import top.yukonga.miuix.kmp.basic.SliderKt;

/* JADX INFO: compiled from: ChargeGuardPage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ChargeGuardPageKt$ChargeGuardPage$1$2$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableIntState $repeatMin$delegate;
    final /* synthetic */ SharedPreferences $sp;
    final /* synthetic */ MutableIntState $staleMin$delegate;

    ChargeGuardPageKt$ChargeGuardPage$1$2$3(SharedPreferences sharedPreferences, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
        this.$sp = sharedPreferences;
        this.$staleMin$delegate = mutableIntState;
        this.$repeatMin$delegate = mutableIntState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        if ((i & 17) != 16 || !composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(868639165, i, -1, "com.byd.lite.charge.ChargeGuardPage.<anonymous>.<anonymous>.<anonymous> (ChargeGuardPage.kt:193)");
            }
            ComponentsKt.m8624InfoRowfWhpE4E("电量多久未变化算异常", ChargeGuardPageKt.ChargeGuardPage$lambda$17(this.$staleMin$delegate) + " 分钟", null, 0L, null, false, composer, 6, 60);
            float fChargeGuardPage$lambda$17 = (float) ChargeGuardPageKt.ChargeGuardPage$lambda$17(this.$staleMin$delegate);
            composer.startReplaceGroup(2143692231);
            boolean zChangedInstance = composer.changedInstance(this.$sp);
            final SharedPreferences sharedPreferences = this.$sp;
            final MutableIntState mutableIntState = this.$staleMin$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$3.0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChargeGuardPageKt$ChargeGuardPage$1$2$3.invoke$lambda$1$lambda$0(sharedPreferences, mutableIntState, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            SliderKt.m10677Slider9UqVb8Q(fChargeGuardPage$lambda$17, (Function1) objRememberedValue, null, false, RangesKt.rangeTo(15.0f, 180.0f), 32, null, false, 0.0f, null, null, false, null, 0.0f, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 16332);
            ComponentsKt.m8624InfoRowfWhpE4E("重复提醒间隔", ChargeGuardPageKt.ChargeGuardPage$lambda$20(this.$repeatMin$delegate) + " 分钟", null, 0L, null, false, composer, 6, 60);
            float fChargeGuardPage$lambda$20 = (float) ChargeGuardPageKt.ChargeGuardPage$lambda$20(this.$repeatMin$delegate);
            composer.startReplaceGroup(2143710184);
            boolean zChangedInstance2 = composer.changedInstance(this.$sp);
            final SharedPreferences sharedPreferences2 = this.$sp;
            final MutableIntState mutableIntState2 = this.$repeatMin$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$3.1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChargeGuardPageKt$ChargeGuardPage$1$2$3.invoke$lambda$3$lambda$2(sharedPreferences2, mutableIntState2, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            SliderKt.m10677Slider9UqVb8Q(fChargeGuardPage$lambda$20, (Function1) objRememberedValue2, null, false, RangesKt.rangeTo(5.0f, 60.0f), 10, null, false, 0.0f, null, null, false, null, 0.0f, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 16332);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        composer.skipToGroupEnd();
    }

    static final Unit invoke$lambda$1$lambda$0(SharedPreferences sharedPreferences, MutableIntState mutableIntState, float f) {
        int iCoerceIn = RangesKt.coerceIn(((int) (f / 5.0f)) * 5, 15, BgRefresh.MAX_MIN);
        if (iCoerceIn != ChargeGuardPageKt.ChargeGuardPage$lambda$17(mutableIntState)) {
            mutableIntState.setIntValue(iCoerceIn);
            sharedPreferences.edit().putInt("stale_min", iCoerceIn).apply();
        }
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$3$lambda$2(SharedPreferences sharedPreferences, MutableIntState mutableIntState, float f) {
        int iCoerceIn = RangesKt.coerceIn(((int) (f / 5.0f)) * 5, 5, 60);
        if (iCoerceIn != ChargeGuardPageKt.ChargeGuardPage$lambda$20(mutableIntState)) {
            mutableIntState.setIntValue(iCoerceIn);
            sharedPreferences.edit().putInt("repeat_min", iCoerceIn).apply();
        }
        return Unit.INSTANCE;
    }
}
