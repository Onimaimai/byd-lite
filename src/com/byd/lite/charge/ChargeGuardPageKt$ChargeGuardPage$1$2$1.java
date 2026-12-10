package com.byd.lite.charge;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChargeGuardPage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ChargeGuardPageKt$ChargeGuardPage$1$2$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $alertNotCharging$delegate;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<Boolean> $enabled$delegate;
    final /* synthetic */ SharedPreferences $sp;

    ChargeGuardPageKt$ChargeGuardPage$1$2$1(SharedPreferences sharedPreferences, Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
        this.$sp = sharedPreferences;
        this.$ctx = context;
        this.$enabled$delegate = mutableState;
        this.$alertNotCharging$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionCard, "$this$SectionCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(737700341, i, -1, "com.byd.lite.charge.ChargeGuardPage.<anonymous>.<anonymous>.<anonymous> (ChargeGuardPage.kt:110)");
        }
        boolean zChargeGuardPage$lambda$2 = ChargeGuardPageKt.ChargeGuardPage$lambda$2(this.$enabled$delegate);
        composer.startReplaceGroup(2143566654);
        boolean zChangedInstance = composer.changedInstance(this.$sp) | composer.changedInstance(this.$ctx);
        final SharedPreferences sharedPreferences = this.$sp;
        final Context context = this.$ctx;
        final MutableState<Boolean> mutableState = this.$enabled$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$1.0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChargeGuardPageKt$ChargeGuardPage$1$2$1.invoke$lambda$1$lambda$0(sharedPreferences, context, mutableState, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ChargeGuardPageKt.ToggleRow("电量长时间不涨时响铃提醒", zChargeGuardPage$lambda$2, (Function1) objRememberedValue, composer, 6);
        boolean zChargeGuardPage$lambda$5 = ChargeGuardPageKt.ChargeGuardPage$lambda$5(this.$alertNotCharging$delegate);
        composer.startReplaceGroup(2143583907);
        boolean zChangedInstance2 = composer.changedInstance(this.$sp);
        final SharedPreferences sharedPreferences2 = this.$sp;
        final MutableState<Boolean> mutableState2 = this.$alertNotCharging$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$1.1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChargeGuardPageKt$ChargeGuardPage$1$2$1.invoke$lambda$3$lambda$2(sharedPreferences2, mutableState2, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ChargeGuardPageKt.ToggleRow("车端显示未在充电时也提醒", zChargeGuardPage$lambda$5, (Function1) objRememberedValue2, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    static final Unit invoke$lambda$1$lambda$0(SharedPreferences sharedPreferences, Context context, MutableState mutableState, boolean z) {
        ChargeGuardPageKt.ChargeGuardPage$lambda$3(mutableState, z);
        SharedPreferences.Editor editorPutBoolean = sharedPreferences.edit().putBoolean("enabled", z);
        if (z) {
            ChargeGuardPageKt.ChargeGuardPage$resetSession(sharedPreferences);
            ChargeGuardReceiver.schedule(context);
        } else {
            ChargeGuardReceiver.cancel(context);
            ChargeGuard.stopRing(context);
            ChargeGuard.cancelNotif(context);
        }
        editorPutBoolean.apply();
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$3$lambda$2(SharedPreferences sharedPreferences, MutableState mutableState, boolean z) {
        ChargeGuardPageKt.ChargeGuardPage$lambda$6(mutableState, z);
        sharedPreferences.edit().putBoolean("alert_not_charging", z).apply();
        return Unit.INSTANCE;
    }
}
