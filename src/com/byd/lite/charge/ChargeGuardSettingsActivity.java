package com.byd.lite.charge;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.byd.lite.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChargeGuardSettingsActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014"}, d2 = {"Lcom/byd/lite/charge/ChargeGuardSettingsActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChargeGuardSettingsActivity extends ComponentActivity {
    public static final int $stable = 0;

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1798561614, true, new Function2<Composer, Integer, Unit>() { // from class: com.byd.lite.charge.ChargeGuardSettingsActivity.onCreate.1

            /* JADX INFO: renamed from: com.byd.lite.charge.ChargeGuardSettingsActivity$onCreate$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ChargeGuardSettingsActivity.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C00771 implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ ChargeGuardSettingsActivity this$0;

                C00771(ChargeGuardSettingsActivity chargeGuardSettingsActivity) {
                    this.this$0 = chargeGuardSettingsActivity;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                static final Unit invoke$lambda$1$lambda$0(ChargeGuardSettingsActivity chargeGuardSettingsActivity) {
                    chargeGuardSettingsActivity.finish();
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i) {
                    if ((i & 3) == 2 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1352442218, i, -1, "com.byd.lite.charge.ChargeGuardSettingsActivity.onCreate.<anonymous>.<anonymous> (ChargeGuardSettingsActivity.kt:14)");
                    }
                    composer.startReplaceGroup(2117520248);
                    boolean zChanged = composer.changed(this.this$0);
                    final ChargeGuardSettingsActivity chargeGuardSettingsActivity = this.this$0;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.byd.lite.charge.ChargeGuardSettingsActivity.onCreate.1.1.0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C00771.invoke$lambda$1$lambda$0(chargeGuardSettingsActivity);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    ChargeGuardPageKt.ChargeGuardPage((Function0) objRememberedValue, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) != 2 || !composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1798561614, i, -1, "com.byd.lite.charge.ChargeGuardSettingsActivity.onCreate.<anonymous> (ChargeGuardSettingsActivity.kt:13)");
                    }
                    ThemeKt.BydLiteTheme(false, ComposableLambdaKt.rememberComposableLambda(-1352442218, true, new C00771(ChargeGuardSettingsActivity.this), composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer.skipToGroupEnd();
            }
        }), 1, null);
    }
}
