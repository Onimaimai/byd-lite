package com.byd.lite.widget;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.byd.lite.data.CarController;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes3.dex */
public final class BgRefresh {
    public static final String ACTION = "com.byd.lite.widget.BG_REFRESH";
    public static final int DEFAULT_MIN = 5;
    public static final String KEY_ENABLED = "bg_enabled";
    public static final String KEY_LAST_MS = "last_refresh_ms";
    public static final String KEY_LAST_TEXT = "last_refresh_hhmm";
    public static final String KEY_MIN = "bg_min";
    public static final int MAX_MIN = 180;
    public static final int MIN_MIN = 5;
    public static final String PREF = "byd_lite_widget";
    private static final String PROVIDER = "com.byd.lite.widget.VehicleWidgetProvider";
    private static final String PROVIDER_SMALL = "com.byd.lite.widget.VehicleWidgetSmallProvider";
    private static final int REQUEST_CODE = 17137;
    private static final String TAG = "BYDLite";
    private static String stampCache = "";
    private static long stampMinute;

    private BgRefresh() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREF, 0);
    }

    public static boolean isEnabled(Context context) {
        return prefs(context).getBoolean(KEY_ENABLED, true);
    }

    public static void setEnabled(Context context, boolean z) {
        prefs(context).edit().putBoolean(KEY_ENABLED, z).apply();
        if (z) {
            schedule(context);
        } else {
            cancel(context);
        }
    }

    public static int intervalMinutes(Context context) {
        int i = prefs(context).getInt(KEY_MIN, 5);
        if (i < 5) {
            return 5;
        }
        return i > 180 ? MAX_MIN : i;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003 A[PHI: r0
      0x0003: PHI (r0v4 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0001, B:6:0x0007] A[DONT_GENERATE, DONT_INLINE]] */
    public static void setIntervalMinutes(Context context, int i) {
        int i2 = 5;
        if (i < 5) {
            i = i2;
        } else {
            i2 = MAX_MIN;
            if (i > 180) {
                i = i2;
            }
        }
        prefs(context).edit().putInt(KEY_MIN, i).apply();
        schedule(context);
    }

    private static boolean hasWidgets(Context context) {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager == null) {
            return false;
        }
        String packageName = context.getPackageName();
        String[] strArr = {PROVIDER, PROVIDER_SMALL};
        for (int i = 0; i < 2; i++) {
            try {
                int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(packageName, strArr[i]));
                if (appWidgetIds != null && appWidgetIds.length > 0) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private static PendingIntent alarmIntent(Context context) {
        Intent intent = new Intent(ACTION);
        intent.setClassName(context.getPackageName(), PROVIDER);
        return PendingIntent.getBroadcast(context, REQUEST_CODE, intent, 201326592);
    }

    public static void schedule(Context context) {
        if (context == null) {
            return;
        }
        if (!isEnabled(context) || !hasWidgets(context)) {
            cancel(context);
            return;
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null) {
            return;
        }
        try {
            alarmManager.setAndAllowWhileIdle(0, System.currentTimeMillis() + (((long) intervalMinutes(context)) * DurationKt.MILLIS_IN_MINUTE), alarmIntent(context));
            Log.w(TAG, "bg refresh armed in " + intervalMinutes(context) + "min");
        } catch (Throwable th) {
            Log.w(TAG, "bg refresh arm failed", th);
        }
    }

    public static void cancel(Context context) {
        AlarmManager alarmManager;
        if (context == null || (alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM)) == null) {
            return;
        }
        try {
            alarmManager.cancel(alarmIntent(context));
        } catch (Throwable unused) {
        }
    }

    private static synchronized String stampTime(Context context) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis / DurationKt.MILLIS_IN_MINUTE;
        if (j == stampMinute && stampCache.length() > 0) {
            return stampCache;
        }
        stampMinute = j;
        try {
            str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date(jCurrentTimeMillis));
        } catch (Throwable unused) {
            str = "--:--";
        }
        stampCache = str;
        Log.w(TAG, "widget stamp " + str);
        try {
            prefs(context).edit().putLong(KEY_LAST_MS, jCurrentTimeMillis).putString(KEY_LAST_TEXT, str).apply();
        } catch (Throwable unused2) {
        }
        return str;
    }

    public static String stampText(Context context, boolean z) {
        String strStampTime = stampTime(context);
        if (z) {
            return strStampTime;
        }
        return "刷新 " + strStampTime;
    }

    public static String lastStamp(Context context) {
        String string = prefs(context).getString(KEY_LAST_TEXT, "");
        return string == null ? "" : string;
    }

    public static void refresh(Context context) {
        if (context == null) {
            return;
        }
        try {
            CarController.INSTANCE.ensureInit(context);
            BuildersKt.launch(CarController.scope, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new Function2() { // from class: com.byd.lite.widget.BgRefresh.0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BgRefresh.lambda$refresh$0((CoroutineScope) obj, (Continuation) obj2);
                }
            });
        } catch (Throwable th) {
            Log.w(TAG, "bg refresh failed", th);
        }
    }

    static /* synthetic */ Object lambda$refresh$0(CoroutineScope coroutineScope, Continuation continuation) {
        return CarController.INSTANCE.refresh(continuation);
    }
}
