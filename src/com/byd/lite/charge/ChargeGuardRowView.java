package com.byd.lite.charge;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ChargeGuardEntry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/byd/lite/charge/ChargeGuardRowView;", "", "<init>", "()V", "PREF", "", "describe", "ctx", "Landroid/content/Context;", "hhmm", "min", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChargeGuardRowView {
    public static final int $stable = 0;
    public static final ChargeGuardRowView INSTANCE = new ChargeGuardRowView();
    private static final String PREF = "byd_lite_charge_guard";

    private ChargeGuardRowView() {
    }

    public final String describe(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(PREF, 0);
        if (!sharedPreferences.getBoolean("enabled", false)) {
            return "未启用 · 电量长时间不涨时响铃提醒";
        }
        if (!sharedPreferences.getBoolean("window_enabled", false)) {
            return "已启用 · 全天守护";
        }
        int i = sharedPreferences.getInt("window_start", 1320);
        int i2 = sharedPreferences.getInt("window_end", 420);
        String str = i > i2 ? "（跨天）" : "";
        return "已启用 · 每天 " + hhmm(i) + "–" + hhmm(i2) + str;
    }

    private final String hhmm(int min) {
        int i = ((min % 1440) + 1440) % 1440;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
