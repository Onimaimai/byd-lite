package com.byd.lite.charge;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ChargeGuardEntry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\tH\u0014J\u0006\u0010\r\u001a\u00020\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0003H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/byd/lite/charge/ChargeGuardRowView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "summary", "Landroid/widget/TextView;", "onWindowVisibilityChanged", "", "visibility", "", "onAttachedToWindow", "refresh", "dark", "", "argb", "v", "", "dp", "", "rounded", "Landroid/graphics/drawable/GradientDrawable;", "fill", "openSettings", "ctx", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChargeGuardRowView extends LinearLayout {
    private static final String PREF = "byd_lite_charge_guard";
    private final TextView summary;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    private final int argb(long v) {
        return (int) v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChargeGuardRowView(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(16);
        setPadding(dp(16.0f), dp(14.0f), dp(16.0f), dp(14.0f));
        setBackground(new RippleDrawable(ColorStateList.valueOf(argb(dark() ? 872415231L : 436207616L)), rounded(argb(dark() ? 4280032286L : 4294967295L)), null));
        setClickable(true);
        setFocusable(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setText("充电守护");
        textView.setTextSize(2, 16.0f);
        textView.setTextColor(argb(dark() ? 4294111991L : 4279900698L));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.summary = textView2;
        textView2.setTextSize(2, 13.0f);
        textView2.setTextColor(argb(dark() ? 4287532691L : 4287269518L));
        linearLayout.addView(textView2);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(context);
        textView3.setText("›");
        textView3.setTextSize(2, 22.0f);
        textView3.setTextColor(argb(dark() ? 4284703590L : 4291282892L));
        textView3.setGravity(16);
        addView(textView3);
        setOnClickListener(new View.OnClickListener() { // from class: com.byd.lite.charge.ChargeGuardRowView.0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChargeGuardRowView.this.openSettings(context);
            }
        });
        refresh();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == 0) {
            refresh();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        refresh();
    }

    public final void refresh() {
        TextView textView = this.summary;
        Companion companion = INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(companion.describe(context));
    }

    private final boolean dark() {
        return (getContext().getResources().getConfiguration().uiMode & 48) == 32;
    }

    private final int dp(float v) {
        return (int) ((v * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private final GradientDrawable rounded(int fill) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(18.0f));
        gradientDrawable.setColor(fill);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openSettings(Context ctx) {
        Intent className = new Intent().setClassName(ctx, "com.byd.lite.charge.ChargeGuardSettingsActivity");
        Intrinsics.checkNotNullExpressionValue(className, "setClassName(...)");
        if (!(ctx instanceof Activity)) {
            className.addFlags(GroupFlagsKt.IsMovableContentFlag);
        }
        ctx.startActivity(className);
    }

    /* JADX INFO: compiled from: ChargeGuardEntry.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/byd/lite/charge/ChargeGuardRowView$Companion;", "", "<init>", "()V", "PREF", "", "describe", "ctx", "Landroid/content/Context;", "hhmm", "min", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String describe(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            SharedPreferences sharedPreferences = ctx.getSharedPreferences(ChargeGuardRowView.PREF, 0);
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
}
