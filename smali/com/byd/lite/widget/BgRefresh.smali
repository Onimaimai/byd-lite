.class public final Lcom/byd/lite/widget/BgRefresh;
.super Ljava/lang/Object;
.source "BgRefresh.java"


# static fields
.field public static final ACTION:Ljava/lang/String; = "com.byd.lite.widget.BG_REFRESH"

.field public static final DEFAULT_MIN:I = 0x5

.field public static final KEY_ENABLED:Ljava/lang/String; = "bg_enabled"

.field public static final KEY_LAST_MS:Ljava/lang/String; = "last_refresh_ms"

.field public static final KEY_LAST_TEXT:Ljava/lang/String; = "last_refresh_hhmm"

.field public static final KEY_MIN:Ljava/lang/String; = "bg_min"

.field public static final MAX_MIN:I = 0xb4

.field public static final MIN_MIN:I = 0x5

.field public static final PREF:Ljava/lang/String; = "byd_lite_widget"

.field private static final PROVIDER:Ljava/lang/String; = "com.byd.lite.widget.VehicleWidgetProvider"

.field private static final PROVIDER_SMALL:Ljava/lang/String; = "com.byd.lite.widget.VehicleWidgetSmallProvider"

.field private static final REQUEST_CODE:I = 0x42f1

.field private static final TAG:Ljava/lang/String; = "BYDLite"

.field private static stampCache:Ljava/lang/String; = ""

.field private static stampMinute:J


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 52
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static alarmIntent(Landroid/content/Context;)Landroid/app/PendingIntent;
    .registers 4

    .line 103
    new-instance v0, Landroid/content/Intent;

    const-string v1, "com.byd.lite.widget.BG_REFRESH"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 104
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "com.byd.lite.widget.VehicleWidgetProvider"

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/16 v1, 0x42f1

    const/high16 v2, 0xc000000

    .line 105
    invoke-static {p0, v1, v0, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    return-object p0
.end method

.method public static cancel(Landroid/content/Context;)V
    .registers 2

    if-nez p0, :cond_3

    goto :goto_15

    .line 135
    :cond_3
    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    if-nez v0, :cond_e

    goto :goto_15

    .line 138
    :cond_e
    :try_start_e
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->alarmIntent(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V
    :try_end_15
    .catchall {:try_start_e .. :try_end_15} :catchall_15

    :catchall_15
    :goto_15
    return-void
.end method

.method private static hasWidgets(Landroid/content/Context;)Z
    .registers 7

    .line 88
    invoke-static {p0}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_8

    return v1

    .line 90
    :cond_8
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    .line 91
    const-string v2, "com.byd.lite.widget.VehicleWidgetProvider"

    const-string v3, "com.byd.lite.widget.VehicleWidgetSmallProvider"

    filled-new-array {v2, v3}, [Ljava/lang/String;

    move-result-object v2

    move v3, v1

    :goto_15
    const/4 v4, 0x2

    if-ge v3, v4, :cond_2d

    aget-object v4, v2, v3

    .line 93
    :try_start_1a
    new-instance v5, Landroid/content/ComponentName;

    invoke-direct {v5, p0, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v4

    if-eqz v4, :cond_2a

    .line 94
    array-length v4, v4
    :try_end_26
    .catchall {:try_start_1a .. :try_end_26} :catchall_2a

    if-lez v4, :cond_2a

    const/4 p0, 0x1

    return p0

    :catchall_2a
    :cond_2a
    add-int/lit8 v3, v3, 0x1

    goto :goto_15

    :cond_2d
    return v1
.end method

.method public static intervalMinutes(Landroid/content/Context;)I
    .registers 3

    .line 74
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "bg_min"

    const/4 v1, 0x5

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    if-ge p0, v1, :cond_e

    return v1

    :cond_e
    const/16 v0, 0xb4

    if-le p0, v0, :cond_13

    return v0

    :cond_13
    return p0
.end method

.method public static isEnabled(Landroid/content/Context;)Z
    .registers 3

    .line 60
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "bg_enabled"

    const/4 v1, 0x1

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method static synthetic lambda$refresh$0(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 2

    .line 199
    sget-object p0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {p0, p1}, Lcom/byd/lite/data/CarController;->refresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static lastStamp(Landroid/content/Context;)Ljava/lang/String;
    .registers 3

    .line 185
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "last_refresh_hhmm"

    const-string v1, ""

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_f

    return-object v1

    :cond_f
    return-object p0
.end method

.method private static prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .registers 3

    .line 56
    const-string v0, "byd_lite_widget"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    return-object p0
.end method

.method public static refresh(Landroid/content/Context;)V
    .registers 4

    if-nez p0, :cond_3

    return-void

    .line 196
    :cond_3
    :try_start_3
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v0, p0}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 197
    sget-object p0, Lcom/byd/lite/data/CarController;->scope:Lkotlinx/coroutines/CoroutineScope;

    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->INSTANCE:Lkotlin/coroutines/EmptyCoroutineContext;

    sget-object v1, Lkotlinx/coroutines/CoroutineStart;->DEFAULT:Lkotlinx/coroutines/CoroutineStart;

    new-instance v2, Lcom/byd/lite/widget/BgRefresh$0;

    invoke-direct {v2}, Lcom/byd/lite/widget/BgRefresh$0;-><init>()V

    invoke-static {p0, v0, v1, v2}, Lkotlinx/coroutines/BuildersKt;->launch(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;
    :try_end_16
    .catchall {:try_start_3 .. :try_end_16} :catchall_17

    return-void

    :catchall_17
    move-exception p0

    .line 202
    const-string v0, "BYDLite"

    const-string v1, "bg refresh failed"

    invoke-static {v0, v1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method public static schedule(Landroid/content/Context;)V
    .registers 10

    .line 114
    const-string v0, "BYDLite"

    .line 0
    const-string v1, "bg refresh armed in "

    if-nez p0, :cond_7

    goto :goto_1e

    .line 115
    :cond_7
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->isEnabled(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_55

    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->hasWidgets(Landroid/content/Context;)Z

    move-result v2

    if-nez v2, :cond_14

    goto :goto_55

    .line 119
    :cond_14
    const-string v2, "alarm"

    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/AlarmManager;

    if-nez v2, :cond_1f

    :goto_1e
    return-void

    .line 121
    :cond_1f
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->intervalMinutes(Landroid/content/Context;)I

    move-result v5

    int-to-long v5, v5

    const-wide/32 v7, 0xea60

    mul-long/2addr v5, v7

    add-long/2addr v3, v5

    .line 125
    :try_start_2d
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->alarmIntent(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object v5

    const/4 v6, 0x0

    invoke-virtual {v2, v6, v3, v4, v5}, Landroid/app/AlarmManager;->setAndAllowWhileIdle(IJLandroid/app/PendingIntent;)V

    .line 126
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->intervalMinutes(Landroid/content/Context;)I

    move-result p0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, "min"

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4d
    .catchall {:try_start_2d .. :try_end_4d} :catchall_4e

    return-void

    :catchall_4e
    move-exception p0

    .line 128
    const-string v1, "bg refresh arm failed"

    invoke-static {v0, v1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void

    .line 116
    :cond_55
    :goto_55
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->cancel(Landroid/content/Context;)V

    return-void
.end method

.method public static setEnabled(Landroid/content/Context;Z)V
    .registers 4

    .line 64
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "bg_enabled"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    if-eqz p1, :cond_17

    .line 66
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->schedule(Landroid/content/Context;)V

    return-void

    .line 68
    :cond_17
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->cancel(Landroid/content/Context;)V

    return-void
.end method

.method public static setIntervalMinutes(Landroid/content/Context;I)V
    .registers 4

    const/4 v0, 0x5

    if-ge p1, v0, :cond_5

    :goto_3
    move p1, v0

    goto :goto_a

    :cond_5
    const/16 v0, 0xb4

    if-le p1, v0, :cond_a

    goto :goto_3

    .line 82
    :cond_a
    :goto_a
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "bg_min"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 83
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->schedule(Landroid/content/Context;)V

    return-void
.end method

.method public static stampText(Landroid/content/Context;Z)Ljava/lang/String;
    .registers 3

    .line 179
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->stampTime(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    if-eqz p1, :cond_7

    return-object p0

    .line 180
    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "\u5237\u65b0 "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static declared-synchronized stampTime(Landroid/content/Context;)Ljava/lang/String;
    .registers 9

    const-string v0, "widget stamp "

    const-class v1, Lcom/byd/lite/widget/BgRefresh;

    monitor-enter v1

    .line 154
    :try_start_5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    const-wide/32 v4, 0xea60

    .line 155
    div-long v4, v2, v4

    .line 156
    sget-wide v6, Lcom/byd/lite/widget/BgRefresh;->stampMinute:J

    cmp-long v6, v4, v6

    if-nez v6, :cond_20

    sget-object v6, Lcom/byd/lite/widget/BgRefresh;->stampCache:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_20

    sget-object p0, Lcom/byd/lite/widget/BgRefresh;->stampCache:Ljava/lang/String;
    :try_end_1e
    .catchall {:try_start_5 .. :try_end_1e} :catchall_65

    monitor-exit v1

    return-object p0

    .line 157
    :cond_20
    :try_start_20
    sput-wide v4, Lcom/byd/lite/widget/BgRefresh;->stampMinute:J
    :try_end_22
    .catchall {:try_start_20 .. :try_end_22} :catchall_65

    .line 160
    :try_start_22
    new-instance v4, Ljava/text/SimpleDateFormat;

    const-string v5, "HH:mm"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v6

    invoke-direct {v4, v5, v6}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v5, Ljava/util/Date;

    invoke-direct {v5, v2, v3}, Ljava/util/Date;-><init>(J)V

    .line 161
    invoke-virtual {v4, v5}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v4
    :try_end_36
    .catchall {:try_start_22 .. :try_end_36} :catchall_37

    goto :goto_39

    .line 163
    :catchall_37
    :try_start_37
    const-string v4, "--:--"

    .line 165
    :goto_39
    sput-object v4, Lcom/byd/lite/widget/BgRefresh;->stampCache:Ljava/lang/String;

    .line 166
    const-string v5, "BYDLite"

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v5, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4c
    .catchall {:try_start_37 .. :try_end_4c} :catchall_65

    .line 168
    :try_start_4c
    invoke-static {p0}, Lcom/byd/lite/widget/BgRefresh;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "last_refresh_ms"

    invoke-interface {p0, v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "last_refresh_hhmm"

    invoke-interface {p0, v0, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_63
    .catchall {:try_start_4c .. :try_end_63} :catchall_63

    .line 172
    :catchall_63
    monitor-exit v1

    return-object v4

    :catchall_65
    move-exception p0

    :try_start_66
    monitor-exit v1
    :try_end_67
    .catchall {:try_start_66 .. :try_end_67} :catchall_65

    throw p0
.end method
