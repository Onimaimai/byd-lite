package com.byd.lite;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;
import com.byd.lite.charge.ChargeGuard;
import com.byd.lite.data.CarController;
import com.byd.lite.data.VehicleState;
import com.byd.lite.range.RangeDisplay;
import com.byd.lite.widget.WidgetRenderer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BydLiteApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\t\u0012\b\b\n\u0012\u0004\b\u0003\u0010\u0000¨\u0006\b"}, d2 = {"Lcom/byd/lite/BydLiteApp;", "Landroid/app/Application;", "<init>", "()V", "startedActivities", "", "onCreate", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BydLiteApp extends Application {
    public static final int $stable = 8;
    private int startedActivities;

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        RangeDisplay.init(this);
        Log.w("BYDLite", "app onCreate");
        CarController.INSTANCE.ensureInit(this);
        CarController.INSTANCE.setOnStateChanged(new Function2() { // from class: com.byd.lite.BydLiteApp$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BydLiteApp.onCreate$lambda$0((Context) obj, (VehicleState) obj2);
            }
        });
        registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.byd.lite.BydLiteApp.onCreate.2
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                BydLiteApp.this.startedActivities++;
                if (BydLiteApp.this.startedActivities == 1) {
                    CarController.INSTANCE.setForeground(true);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                BydLiteApp bydLiteApp = BydLiteApp.this;
                bydLiteApp.startedActivities = RangesKt.coerceAtLeast(bydLiteApp.startedActivities - 1, 0);
                if (BydLiteApp.this.startedActivities == 0) {
                    CarController.INSTANCE.setForeground(false);
                }
            }
        });
        registerReceiver(new InternalControlReceiver(), new IntentFilter("com.byd.lite.action.INTERNAL_CONTROL"), 4);
    }

    static final Unit onCreate$lambda$0(Context context, VehicleState vehicleState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vehicleState, "<unused var>");
        ChargeGuard.onState(context, vehicleState);
        WidgetRenderer.updateAll$default(WidgetRenderer.INSTANCE, context, null, 2, null);
        return Unit.INSTANCE;
    }
}
