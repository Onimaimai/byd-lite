.class public final Lcom/byd/lite/charge/ChargeGuardReceiver;
.super Landroid/content/BroadcastReceiver;
.source "ChargeGuardReceiver.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 16
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method static cancel(Landroid/content/Context;)V
    .locals 4

    .line 75
    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    .line 76
    new-instance v1, Landroid/content/Intent;

    const-class v2, Lcom/byd/lite/charge/ChargeGuardReceiver;

    invoke-direct {v1, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "com.byd.lite.charge.CHECK"

    .line 77
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    const/high16 v2, 0xc000000

    const/4 v3, 0x0

    .line 76
    invoke-static {p0, v3, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    .line 79
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "next_at"

    invoke-interface {p0, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method static check(Landroid/content/Context;)V
    .locals 7

    .line 43
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuardReceiver;->schedule(Landroid/content/Context;)V

    .line 44
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "enabled"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 46
    :cond_0
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->inWindow(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    return-void

    .line 48
    :cond_1
    :try_start_0
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v0, p0}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 49
    sget-object v1, Lcom/byd/lite/data/CarController;->scope:Lkotlinx/coroutines/CoroutineScope;

    new-instance v4, Lcom/byd/lite/charge/ChargeGuardReceiver$0;

    invoke-direct {v4}, Lcom/byd/lite/charge/ChargeGuardReceiver$0;-><init>()V

    const/4 v5, 0x3

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/BuildersKt__Builders_commonKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    move-object p0, v0

    .line 52
    const-string v0, "ChargeGuard"

    const-string v1, "check failed"

    invoke-static {v0, v1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method static synthetic lambda$check$0(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 50
    sget-object p0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {p0, p1}, Lcom/byd/lite/data/CarController;->refresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static schedule(Landroid/content/Context;)V
    .locals 12

    .line 57
    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Landroid/app/AlarmManager;

    .line 58
    new-instance v0, Landroid/content/Intent;

    const-class v2, Lcom/byd/lite/charge/ChargeGuardReceiver;

    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "com.byd.lite.charge.CHECK"

    .line 59
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    const/high16 v2, 0xc000000

    const/4 v3, 0x0

    .line 58
    invoke-static {p0, v3, v0, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v7

    .line 61
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    const-wide/32 v8, 0x927c0

    add-long/2addr v4, v8

    .line 62
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowEnabled(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->inWindow(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 64
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    const-wide/32 v8, 0xea60

    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->millisToWindowStart(Landroid/content/Context;)J

    move-result-wide v10

    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v8

    add-long/2addr v4, v8

    .line 66
    :cond_0
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "next_at"

    invoke-interface {p0, v0, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 68
    :try_start_0
    invoke-virtual {v1, v3, v4, v5, v7}, Landroid/app/AlarmManager;->setExactAndAllowWhileIdle(IJLandroid/app/PendingIntent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    const/4 v2, 0x0

    move-wide v3, v4

    const-wide/32 v5, 0x927c0

    .line 70
    invoke-virtual/range {v1 .. v7}, Landroid/app/AlarmManager;->setWindow(IJJLandroid/app/PendingIntent;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    if-nez p2, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p0

    :goto_0
    if-nez p0, :cond_1

    goto :goto_2

    .line 21
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result p2

    const/4 v0, 0x0

    const/4 v1, -0x1

    sparse-switch p2, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string p2, "com.byd.lite.charge.STOP"

    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_1

    :cond_2
    const/4 v1, 0x3

    goto :goto_1

    :sswitch_1
    const-string p2, "com.byd.lite.charge.CHECK"

    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_1

    :cond_3
    const/4 v1, 0x2

    goto :goto_1

    :sswitch_2
    const-string p2, "android.intent.action.BOOT_COMPLETED"

    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_1

    :cond_4
    const/4 v1, 0x1

    goto :goto_1

    :sswitch_3
    const-string p2, "com.byd.lite.charge.SNOOZE"

    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    goto :goto_1

    :cond_5
    move v1, v0

    :goto_1
    packed-switch v1, :pswitch_data_0

    goto :goto_2

    .line 23
    :pswitch_0
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuard;->stopRing(Landroid/content/Context;)V

    .line 24
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuard;->cancelNotif(Landroid/content/Context;)V

    return-void

    .line 36
    :pswitch_1
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuardReceiver;->check(Landroid/content/Context;)V

    return-void

    .line 33
    :pswitch_2
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string p2, "enabled"

    invoke-interface {p0, p2, v0}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    if-eqz p0, :cond_6

    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuardReceiver;->schedule(Landroid/content/Context;)V

    :cond_6
    :goto_2
    return-void

    .line 27
    :pswitch_3
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuard;->stopRing(Landroid/content/Context;)V

    .line 28
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuard;->cancelNotif(Landroid/content/Context;)V

    .line 30
    invoke-static {p1}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p1, "session"

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p1, "change_at"

    const-wide/16 v0, 0x0

    invoke-interface {p0, p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void

    :sswitch_data_0
    .sparse-switch
        0x16a124ce -> :sswitch_3
        0x2f94f923 -> :sswitch_2
        0x62ef4d00 -> :sswitch_1
        0x66513cea -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
