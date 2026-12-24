package com.byd.lite.charge;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ChargeGuardPage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ChargeGuardPageKt$ChargeGuardPage$1$2$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<Boolean> $enabled$delegate;
    final /* synthetic */ MutableIntState $endMin$delegate;
    final /* synthetic */ SharedPreferences $sp;
    final /* synthetic */ MutableIntState $startMin$delegate;
    final /* synthetic */ MutableState<Boolean> $windowOn$delegate;

    ChargeGuardPageKt$ChargeGuardPage$1$2$2(SharedPreferences sharedPreferences, Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
        this.$sp = sharedPreferences;
        this.$ctx = context;
        this.$windowOn$delegate = mutableState;
        this.$enabled$delegate = mutableState2;
        this.$startMin$delegate = mutableIntState;
        this.$endMin$delegate = mutableIntState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r18v1 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final void invoke(androidx.compose.foundation.layout.ColumnScope r47, androidx.compose.runtime.Composer r48, int r49) {
        /*
            Method dump skipped, instruction units count: 1442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byd.lite.charge.ChargeGuardPageKt$ChargeGuardPage$1$2$2.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit invoke$lambda$1$lambda$0(SharedPreferences sharedPreferences, Context context, MutableState mutableState, MutableState mutableState2, boolean z) {
        ChargeGuardPageKt.ChargeGuardPage$lambda$9(mutableState, z);
        sharedPreferences.edit().putBoolean("window_enabled", z).apply();
        ChargeGuardPageKt.ChargeGuardPage$resetSession(sharedPreferences);
        if (!z) {
            ChargeGuard.stopRing(context);
        }
        if (ChargeGuardPageKt.ChargeGuardPage$lambda$2(mutableState2)) {
            ChargeGuardReceiver.schedule(context);
        }
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$11$lambda$4$lambda$3$lambda$2(Context context, MutableIntState mutableIntState, MutableIntState mutableIntState2, SharedPreferences sharedPreferences, MutableState mutableState) {
        ChargeGuardPageKt.ChargeGuardPage$openPicker(context, mutableIntState, mutableIntState2, sharedPreferences, mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$11$lambda$7$lambda$6$lambda$5(Context context, MutableIntState mutableIntState, MutableIntState mutableIntState2, SharedPreferences sharedPreferences, MutableState mutableState) {
        ChargeGuardPageKt.ChargeGuardPage$openPicker(context, mutableIntState, mutableIntState2, sharedPreferences, mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$11$lambda$10$lambda$9$lambda$8(SharedPreferences sharedPreferences, Context context, MutableState mutableState, MutableState mutableState2) {
        ChargeGuardPageKt.ChargeGuardPage$lambda$9(mutableState, false);
        sharedPreferences.edit().putBoolean("window_enabled", false).apply();
        ChargeGuardPageKt.ChargeGuardPage$resetSession(sharedPreferences);
        if (ChargeGuardPageKt.ChargeGuardPage$lambda$2(mutableState2)) {
            ChargeGuardReceiver.schedule(context);
        }
        return Unit.INSTANCE;
    }
}
