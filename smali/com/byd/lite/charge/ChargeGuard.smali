.class public final Lcom/byd/lite/charge/ChargeGuard;
.super Ljava/lang/Object;
.source "ChargeGuard.java"


# static fields
.field static final ACTION_CHECK:Ljava/lang/String; = "com.byd.lite.charge.CHECK"

.field static final ACTION_SNOOZE:Ljava/lang/String; = "com.byd.lite.charge.SNOOZE"

.field static final ACTION_STOP:Ljava/lang/String; = "com.byd.lite.charge.STOP"

.field static final CHAN:Ljava/lang/String; = "charge_guard"

.field static final CHECK_MIN:I = 0xa

.field static final NOTIF_ID:I = 0x1005

.field static final PREF:Ljava/lang/String; = "byd_lite_charge_guard"

.field static final RING_MS:J = 0x1d4c0L

.field static final TAG:Ljava/lang/String; = "ChargeGuard"

.field static ringtone:Landroid/media/Ringtone; = null

.field static savedVol:I = -0x1


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static alert(Landroid/content/Context;IJZ)V
    .registers 9

    const-wide/32 v0, 0xea60

    .line 167
    div-long v0, p2, v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "alert soc="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " staleMin="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " charging="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ChargeGuard"

    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 168
    invoke-static {p0, p1, p2, p3, p4}, Lcom/byd/lite/charge/ChargeGuard;->postNotif(Landroid/content/Context;IJZ)V

    .line 169
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->playRing(Landroid/content/Context;)V

    return-void
.end method

.method static cancelNotif(Landroid/content/Context;)V
    .registers 2

    .line 251
    const-string v0, "notification"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/NotificationManager;

    const/16 v0, 0x1005

    invoke-virtual {p0, v0}, Landroid/app/NotificationManager;->cancel(I)V

    return-void
.end method

.method static fmt(J)Ljava/lang/String;
    .registers 5

    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    if-gtz v0, :cond_9

    .line 255
    const-string p0, "--"

    return-object p0

    :cond_9
    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "MM-dd HH:mm"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v1, Ljava/util/Date;

    invoke-direct {v1, p0, p1}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v0, v1}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static hhmm(I)Ljava/lang/String;
    .registers 3

    .line 88
    rem-int/lit16 p0, p0, 0x5a0

    add-int/lit16 p0, p0, 0x5a0

    rem-int/lit16 p0, p0, 0x5a0

    .line 89
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    div-int/lit8 v1, p0, 0x3c

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    rem-int/lit8 p0, p0, 0x3c

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {v1, p0}, [Ljava/lang/Object;

    move-result-object p0

    const-string v1, "%02d:%02d"

    invoke-static {v0, v1, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static inWindow(Landroid/content/Context;)Z
    .registers 5

    .line 69
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowEnabled(Landroid/content/Context;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_8

    return v1

    .line 70
    :cond_8
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowStart(Landroid/content/Context;)I

    move-result v0

    .line 71
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowEnd(Landroid/content/Context;)I

    move-result p0

    if-ne v0, p0, :cond_13

    return v1

    .line 73
    :cond_13
    invoke-static {}, Lcom/byd/lite/charge/ChargeGuard;->nowMinutes()I

    move-result v2

    const/4 v3, 0x0

    if-ge v0, p0, :cond_20

    if-lt v2, v0, :cond_1f

    if-ge v2, p0, :cond_1f

    return v1

    :cond_1f
    return v3

    :cond_20
    if-ge v2, v0, :cond_26

    if-ge v2, p0, :cond_25

    goto :goto_26

    :cond_25
    return v3

    :cond_26
    :goto_26
    return v1
.end method

.method static synthetic lambda$playRing$0(Landroid/content/Context;)V
    .registers 1

    .line 200
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->stopRing(Landroid/content/Context;)V

    return-void
.end method

.method static millisToWindowStart(Landroid/content/Context;)J
    .registers 5

    .line 79
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowEnabled(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_20

    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->inWindow(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_d

    goto :goto_20

    .line 80
    :cond_d
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowStart(Landroid/content/Context;)I

    move-result p0

    .line 81
    invoke-static {}, Lcom/byd/lite/charge/ChargeGuard;->nowMinutes()I

    move-result v0

    sub-int/2addr p0, v0

    if-gtz p0, :cond_1a

    add-int/lit16 p0, p0, 0x5a0

    :cond_1a
    int-to-long v0, p0

    const-wide/32 v2, 0xea60

    mul-long/2addr v0, v2

    return-wide v0

    :cond_20
    :goto_20
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method static nowMinutes()I
    .registers 3

    .line 63
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    const/16 v1, 0xb

    .line 64
    invoke-virtual {v0, v1}, Ljava/util/Calendar;->get(I)I

    move-result v1

    mul-int/lit8 v1, v1, 0x3c

    const/16 v2, 0xc

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    move-result v0

    add-int/2addr v1, v0

    return v1
.end method

.method public static onState(Landroid/content/Context;Lcom/byd/lite/data/VehicleState;)V
    .registers 20

    .line 110
    :try_start_0
    sget-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudConfigStore;->getMode()Lcom/byd/lite/data/cloud/SourceMode;

    move-result-object v0

    sget-object v1, Lcom/byd/lite/data/cloud/SourceMode;->Cloud:Lcom/byd/lite/data/cloud/SourceMode;
    :try_end_8
    .catchall {:try_start_0 .. :try_end_8} :catchall_da

    if-eq v0, v1, :cond_c

    goto/16 :goto_da

    .line 114
    :cond_c
    invoke-static/range {p0 .. p0}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 115
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    .line 116
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getCharging()Z

    move-result v3

    .line 117
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getBatteryPercent()I

    move-result v4

    .line 118
    const-string v5, "enabled"

    const/4 v6, 0x0

    invoke-interface {v0, v5, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    .line 122
    const-string v7, "session"

    invoke-interface {v0, v7, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v8

    const/4 v9, -0x1

    .line 123
    const-string v10, "soc"

    invoke-interface {v0, v10, v9}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v9

    .line 124
    const-string v11, "change_at"

    const-wide/16 v12, 0x0

    invoke-interface {v0, v11, v12, v13}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v14

    if-eqz v8, :cond_44

    if-ltz v9, :cond_3e

    if-lt v4, v9, :cond_42

    :cond_3e
    const/16 v6, 0x64

    if-lt v4, v6, :cond_44

    :cond_42
    move-wide v14, v12

    const/4 v8, 0x0

    :cond_44
    const/4 v6, 0x1

    if-eqz v3, :cond_4b

    if-nez v8, :cond_4b

    move-wide v14, v1

    move v8, v6

    :cond_4b
    if-eqz v8, :cond_5b

    if-eqz v3, :cond_55

    if-eq v4, v9, :cond_55

    .line 136
    invoke-static/range {p0 .. p0}, Lcom/byd/lite/charge/ChargeGuard;->stopRing(Landroid/content/Context;)V

    goto :goto_59

    :cond_55
    cmp-long v9, v14, v12

    if-nez v9, :cond_5e

    :goto_59
    move-wide v14, v1

    goto :goto_5e

    .line 141
    :cond_5b
    invoke-static/range {p0 .. p0}, Lcom/byd/lite/charge/ChargeGuard;->stopRing(Landroid/content/Context;)V

    .line 143
    :cond_5e
    :goto_5e
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v9

    .line 144
    invoke-interface {v9, v10, v4}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v9

    .line 145
    invoke-interface {v9, v11, v14, v15}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v9

    const-string v10, "seen_at"

    .line 146
    invoke-interface {v9, v10, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v9

    const-string v10, "charging"

    .line 147
    invoke-interface {v9, v10, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v9

    .line 148
    invoke-interface {v9, v7, v8}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v7

    .line 149
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getChargePowerKw()D

    move-result-wide v9

    const-wide v16, 0x408f400000000000L    # 1000.0

    mul-double v9, v9, v16

    invoke-static {v9, v10}, Ljava/lang/Math;->round(D)J

    move-result-wide v9

    long-to-int v9, v9

    const-string v10, "power_w"

    invoke-interface {v7, v10, v9}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v7

    if-eqz v5, :cond_95

    .line 150
    invoke-static/range {p0 .. p0}, Lcom/byd/lite/charge/ChargeGuardReceiver;->schedule(Landroid/content/Context;)V

    .line 151
    :cond_95
    invoke-static/range {p0 .. p0}, Lcom/byd/lite/charge/ChargeGuard;->inWindow(Landroid/content/Context;)Z

    move-result v9

    if-eqz v8, :cond_a8

    if-nez v3, :cond_a5

    .line 152
    const-string v8, "alert_not_charging"

    invoke-interface {v0, v8, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v8

    if-eqz v8, :cond_a8

    :cond_a5
    if-eqz v9, :cond_a8

    goto :goto_a9

    :cond_a8
    const/4 v6, 0x0

    :goto_a9
    if-nez v9, :cond_b1

    .line 155
    invoke-static/range {p0 .. p0}, Lcom/byd/lite/charge/ChargeGuard;->stopRing(Landroid/content/Context;)V

    .line 156
    invoke-static/range {p0 .. p0}, Lcom/byd/lite/charge/ChargeGuard;->cancelNotif(Landroid/content/Context;)V

    :cond_b1
    if-eqz v6, :cond_d7

    if-eqz v5, :cond_d7

    sub-long v5, v1, v14

    .line 158
    invoke-static/range {p0 .. p0}, Lcom/byd/lite/charge/ChargeGuard;->staleMs(Landroid/content/Context;)J

    move-result-wide v8

    cmp-long v8, v5, v8

    if-ltz v8, :cond_d7

    .line 159
    const-string v8, "alert_at"

    invoke-interface {v0, v8, v12, v13}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v9

    sub-long v9, v1, v9

    invoke-static/range {p0 .. p0}, Lcom/byd/lite/charge/ChargeGuard;->repeatMs(Landroid/content/Context;)J

    move-result-wide v11

    cmp-long v0, v9, v11

    if-ltz v0, :cond_d7

    .line 160
    invoke-interface {v7, v8, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-object/from16 v0, p0

    .line 161
    invoke-static {v0, v4, v5, v6, v3}, Lcom/byd/lite/charge/ChargeGuard;->alert(Landroid/content/Context;IJZ)V

    .line 163
    :cond_d7
    invoke-interface {v7}, Landroid/content/SharedPreferences$Editor;->apply()V

    :catchall_da
    :goto_da
    return-void
.end method

.method public static p(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .registers 3

    .line 46
    const-string v0, "byd_lite_charge_guard"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    return-object p0
.end method

.method static playRing(Landroid/content/Context;)V
    .registers 9

    .line 173
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->stopRing(Landroid/content/Context;)V

    const/4 v0, 0x4

    const/4 v1, 0x1

    .line 175
    filled-new-array {v0, v1}, [I

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    move v5, v4

    :goto_c
    const/4 v6, 0x2

    if-ge v5, v6, :cond_1f

    .line 176
    aget v6, v2, v5

    .line 178
    :try_start_11
    invoke-static {v6}, Landroid/media/RingtoneManager;->getDefaultUri(I)Landroid/net/Uri;

    move-result-object v6

    invoke-static {p0, v6}, Landroid/media/RingtoneManager;->getRingtone(Landroid/content/Context;Landroid/net/Uri;)Landroid/media/Ringtone;

    move-result-object v3
    :try_end_19
    .catchall {:try_start_11 .. :try_end_19} :catchall_19

    :catchall_19
    if-eqz v3, :cond_1c

    goto :goto_1f

    :cond_1c
    add-int/lit8 v5, v5, 0x1

    goto :goto_c

    :cond_1f
    :goto_1f
    if-nez v3, :cond_22

    return-void

    .line 184
    :cond_22
    const-string v2, "audio"

    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/media/AudioManager;

    .line 185
    invoke-virtual {v2, v0}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    move-result v5

    .line 186
    invoke-virtual {v2, v0}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v6

    .line 187
    div-int/lit8 v7, v5, 0x3

    if-ge v6, v7, :cond_3f

    .line 188
    sput v6, Lcom/byd/lite/charge/ChargeGuard;->savedVol:I

    mul-int/lit8 v5, v5, 0x3

    .line 189
    div-int/2addr v5, v0

    invoke-virtual {v2, v0, v5, v4}, Landroid/media/AudioManager;->setStreamVolume(III)V

    goto :goto_42

    :cond_3f
    const/4 v2, -0x1

    .line 191
    sput v2, Lcom/byd/lite/charge/ChargeGuard;->savedVol:I

    .line 193
    :goto_42
    new-instance v2, Landroid/media/AudioAttributes$Builder;

    invoke-direct {v2}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 194
    invoke-virtual {v2, v0}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    move-result-object v2

    .line 195
    invoke-virtual {v2, v0}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    move-result-object v0

    .line 196
    invoke-virtual {v0}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    move-result-object v0

    .line 193
    invoke-virtual {v3, v0}, Landroid/media/Ringtone;->setAudioAttributes(Landroid/media/AudioAttributes;)V

    .line 197
    invoke-virtual {v3, v1}, Landroid/media/Ringtone;->setLooping(Z)V

    .line 198
    sput-object v3, Lcom/byd/lite/charge/ChargeGuard;->ringtone:Landroid/media/Ringtone;

    .line 199
    invoke-virtual {v3}, Landroid/media/Ringtone;->play()V

    .line 200
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lcom/byd/lite/charge/ChargeGuard$0;

    invoke-direct {v1, p0}, Lcom/byd/lite/charge/ChargeGuard$0;-><init>(Landroid/content/Context;)V

    const-wide/32 v2, 0x1d4c0

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method static postNotif(Landroid/content/Context;IJZ)V
    .registers 16

    .line 222
    const-string v0, "notification"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    .line 223
    new-instance v1, Landroid/app/NotificationChannel;

    const-string v2, "\u5145\u7535\u5b88\u62a4\u63d0\u9192"

    const/4 v3, 0x4

    const-string v4, "charge_guard"

    invoke-direct {v1, v4, v2, v3}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    const/4 v2, 0x0

    .line 224
    invoke-virtual {v1, v2, v2}, Landroid/app/NotificationChannel;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    .line 225
    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 227
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    const-string v3, "com.byd.lite.MainActivity"

    .line 228
    invoke-virtual {v1, p0, v3}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    const/high16 v3, 0x10000000

    invoke-virtual {v1, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v1

    const/4 v3, 0x0

    const/high16 v5, 0xc000000

    .line 227
    invoke-static {p0, v3, v1, v5}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v1

    .line 229
    new-instance v3, Landroid/content/Intent;

    const-class v6, Lcom/byd/lite/charge/ChargeGuardReceiver;

    invoke-direct {v3, p0, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v6, "com.byd.lite.charge.STOP"

    .line 230
    invoke-virtual {v3, v6}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v3

    const/4 v6, 0x1

    .line 229
    invoke-static {p0, v6, v3, v5}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v3

    .line 231
    new-instance v7, Landroid/content/Intent;

    const-class v8, Lcom/byd/lite/charge/ChargeGuardReceiver;

    invoke-direct {v7, p0, v8}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v8, "com.byd.lite.charge.SNOOZE"

    .line 232
    invoke-virtual {v7, v8}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v7

    const/4 v8, 0x2

    .line 231
    invoke-static {p0, v8, v7, v5}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v5

    const-wide/32 v9, 0xea60

    .line 233
    div-long/2addr p2, v9

    if-eqz p4, :cond_5e

    .line 234
    const-string p4, ""

    goto :goto_60

    :cond_5e
    const-string p4, "\uff08\u8f66\u7aef\u5f53\u524d\u663e\u793a\u672a\u5728\u5145\u7535\uff09"

    :goto_60
    new-instance v7, Ljava/lang/StringBuilder;

    const-string v9, "\u7535\u91cf "

    invoke-direct {v7, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "%\uff0c\u5df2 "

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p1, " \u5206\u949f\u6ca1\u53d8\u5316"

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\uff0c\u8bf7\u68c0\u67e5\u5145\u7535\u6869"

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 235
    new-instance p2, Landroid/app/Notification$Builder;

    invoke-direct {p2, p0, v4}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const p0, 0x108002e

    .line 236
    invoke-virtual {p2, p0}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    move-result-object p0

    const-string p2, "\u5145\u7535\u5f02\u5e38\uff1f\u7535\u91cf\u957f\u65f6\u95f4\u672a\u53d8\u5316"

    .line 237
    invoke-virtual {p0, p2}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object p0

    .line 238
    invoke-virtual {p0, p1}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object p0

    new-instance p2, Landroid/app/Notification$BigTextStyle;

    invoke-direct {p2}, Landroid/app/Notification$BigTextStyle;-><init>()V

    .line 239
    invoke-virtual {p2, p1}, Landroid/app/Notification$BigTextStyle;->bigText(Ljava/lang/CharSequence;)Landroid/app/Notification$BigTextStyle;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    move-result-object p0

    const-string p1, "alarm"

    .line 240
    invoke-virtual {p0, p1}, Landroid/app/Notification$Builder;->setCategory(Ljava/lang/String;)Landroid/app/Notification$Builder;

    move-result-object p0

    .line 241
    invoke-virtual {p0, v8}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    move-result-object p0

    .line 242
    invoke-virtual {p0, v6}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object p0

    .line 243
    invoke-virtual {p0, v1}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object p0

    new-instance p1, Landroid/app/Notification$Action$Builder;

    const-string p2, "\u505c\u6b62\u94c3\u58f0"

    invoke-direct {p1, v2, p2, v3}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 244
    invoke-virtual {p1}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    move-result-object p0

    new-instance p1, Landroid/app/Notification$Action$Builder;

    const-string p2, "\u5ffd\u7565\u672c\u6b21"

    invoke-direct {p1, v2, p2, v5}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 245
    invoke-virtual {p1}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    move-result-object p0

    .line 246
    invoke-virtual {p0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    move-result-object p0

    const/16 p1, 0x1005

    .line 247
    invoke-virtual {v0, p1, p0}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    return-void
.end method

.method static repeatMs(Landroid/content/Context;)J
    .registers 5

    .line 105
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "repeat_min"

    const/16 v1, 0xa

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    int-to-long v0, p0

    const-wide/32 v2, 0xea60

    mul-long/2addr v0, v2

    return-wide v0
.end method

.method static staleMs(Landroid/content/Context;)J
    .registers 5

    .line 101
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "stale_min"

    const/16 v1, 0x3c

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    int-to-long v0, p0

    const-wide/32 v2, 0xea60

    mul-long/2addr v0, v2

    return-wide v0
.end method

.method public static statusText(Landroid/content/Context;)Ljava/lang/String;
    .registers 14

    .line 259
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 260
    const-string v1, "change_at"

    const-wide/16 v2, 0x0

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v4

    .line 261
    const-string v1, "seen_at"

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v6

    .line 262
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    .line 263
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v10, "\u529f\u80fd\uff1a"

    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 264
    const-string v10, "enabled"

    const/4 v11, 0x0

    invoke-interface {v0, v10, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v10

    if-eqz v10, :cond_29

    const-string v10, "\u5df2\u542f\u7528"

    goto :goto_2b

    :cond_29
    const-string v10, "\u672a\u542f\u7528"

    :goto_2b
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "\n\u5224\u5b9a\uff1a\u4e00\u6b21\u5145\u7535\u4f1a\u8bdd\u5185\u7535\u91cf "

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    const-string v10, "stale_min"

    const/16 v12, 0x3c

    invoke-interface {v0, v10, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v10

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, " \u5206\u949f\u672a\u53d8\u5316 \u2192 \u54cd\u94c3\uff0c\u6bcf "

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "repeat_min"

    const/16 v12, 0xa

    .line 266
    invoke-interface {v0, v10, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v10

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, " \u5206\u949f\u91cd\u590d\uff1b\u6389\u7535\u6216\u5145\u6ee1 100% \u7ed3\u675f\u4f1a\u8bdd\n\u5b88\u62a4\u65f6\u6bb5\uff1a"

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowText(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowEnabled(Landroid/content/Context;)Z

    move-result v10

    if-eqz v10, :cond_6e

    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->inWindow(Landroid/content/Context;)Z

    move-result p0

    if-eqz p0, :cond_69

    const-string p0, "\uff08\u5f53\u524d\u5728\u65f6\u6bb5\u5185\uff09"

    goto :goto_6b

    :cond_69
    const-string p0, "\uff08\u5f53\u524d\u4e0d\u5728\u65f6\u6bb5\u5185\uff0c\u4e0d\u4f1a\u63d0\u9192\uff09"

    :goto_6b
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    :cond_6e
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 270
    const-string p0, "alert_not_charging"

    const/4 v10, 0x1

    invoke-interface {v0, p0, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    if-nez p0, :cond_7f

    const-string p0, "\u8f66\u7aef\u663e\u793a\u672a\u5728\u5145\u7535\u65f6\u4e0d\u63d0\u9192\uff08\u5df2\u5173\u95ed\uff09\n"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_7f
    cmp-long p0, v6, v2

    if-lez p0, :cond_db

    .line 272
    const-string p0, "\u6700\u8fd1\u6570\u636e\uff1a"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v6, v7}, Lcom/byd/lite/charge/ChargeGuard;->fmt(J)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "  \u7535\u91cf "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "soc"

    const/4 v6, -0x1

    invoke-interface {v0, p0, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, "%  "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    const-string p0, "charging"

    invoke-interface {v0, p0, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    if-eqz p0, :cond_ae

    const-string p0, "\u5145\u7535\u4e2d"

    goto :goto_b0

    :cond_ae
    const-string p0, "\u672a\u5145\u7535"

    :goto_b0
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    const-string p0, "session"

    invoke-interface {v0, p0, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    if-eqz p0, :cond_be

    const-string p0, "\uff08\u5145\u7535\u4f1a\u8bdd\u8ba1\u65f6\u4e2d\uff09"

    goto :goto_c0

    :cond_be
    const-string p0, ""

    :goto_c0
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    const-string p0, "power_w"

    invoke-interface {v0, p0, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    if-lez p0, :cond_d8

    .line 276
    const-string v6, "  \u529f\u7387 "

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p0, 0x57

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 277
    :cond_d8
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_db
    cmp-long p0, v4, v2

    if-lez p0, :cond_fd

    .line 280
    const-string p0, "\u7535\u91cf\u8ba1\u65f6\u8d77\u70b9\uff1a"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v4, v5}, Lcom/byd/lite/charge/ChargeGuard;->fmt(J)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\uff08\u5df2 "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sub-long/2addr v8, v4

    const-wide/32 v4, 0xea60

    div-long/2addr v8, v4

    invoke-virtual {v1, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, " \u5206\u949f\u672a\u53d8\u5316\uff09\n"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    :cond_fd
    const-string p0, "next_at"

    invoke-interface {v0, p0, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v4

    cmp-long p0, v4, v2

    if-lez p0, :cond_116

    .line 283
    const-string p0, "\u4e0b\u6b21\u540e\u53f0\u68c0\u67e5\uff1a"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v4, v5}, Lcom/byd/lite/charge/ChargeGuard;->fmt(J)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 284
    :cond_116
    const-string p0, "alert_at"

    invoke-interface {v0, p0, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v4

    cmp-long p0, v4, v2

    if-lez p0, :cond_12f

    .line 285
    const-string p0, "\u4e0a\u6b21\u63d0\u9192\uff1a"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v4, v5}, Lcom/byd/lite/charge/ChargeGuard;->fmt(J)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 286
    :cond_12f
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static stopRing(Landroid/content/Context;)V
    .registers 4

    .line 204
    sget-object v0, Lcom/byd/lite/charge/ChargeGuard;->ringtone:Landroid/media/Ringtone;

    if-eqz v0, :cond_a

    .line 206
    :try_start_4
    invoke-virtual {v0}, Landroid/media/Ringtone;->stop()V
    :try_end_7
    .catchall {:try_start_4 .. :try_end_7} :catchall_7

    :catchall_7
    const/4 v0, 0x0

    .line 209
    sput-object v0, Lcom/byd/lite/charge/ChargeGuard;->ringtone:Landroid/media/Ringtone;

    .line 211
    :cond_a
    sget v0, Lcom/byd/lite/charge/ChargeGuard;->savedVol:I

    if-ltz v0, :cond_1f

    if-eqz p0, :cond_1f

    .line 213
    :try_start_10
    const-string v0, "audio"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/media/AudioManager;

    sget v0, Lcom/byd/lite/charge/ChargeGuard;->savedVol:I

    const/4 v1, 0x0

    const/4 v2, 0x4

    .line 214
    invoke-virtual {p0, v2, v0, v1}, Landroid/media/AudioManager;->setStreamVolume(III)V
    :try_end_1f
    .catchall {:try_start_10 .. :try_end_1f} :catchall_1f

    :catchall_1f
    :cond_1f
    const/4 p0, -0x1

    .line 218
    sput p0, Lcom/byd/lite/charge/ChargeGuard;->savedVol:I

    return-void
.end method

.method public static windowEnabled(Landroid/content/Context;)Z
    .registers 3

    .line 51
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "window_enabled"

    const/4 v1, 0x0

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method public static windowEnd(Landroid/content/Context;)I
    .registers 3

    .line 59
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "window_end"

    const/16 v1, 0x1a4

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    return p0
.end method

.method public static windowStart(Landroid/content/Context;)I
    .registers 3

    .line 55
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->p(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "window_start"

    const/16 v1, 0x528

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    return p0
.end method

.method static windowText(Landroid/content/Context;)Ljava/lang/String;
    .registers 5

    .line 93
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowEnabled(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_9

    const-string p0, "\u5168\u5929\u5b88\u62a4\uff08\u672a\u9650\u5b9a\u65f6\u95f4\u6bb5\uff09"

    return-object p0

    .line 94
    :cond_9
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowStart(Landroid/content/Context;)I

    move-result v0

    .line 95
    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->windowEnd(Landroid/content/Context;)I

    move-result p0

    if-ne v0, p0, :cond_16

    .line 96
    const-string p0, "\u5168\u5929\u5b88\u62a4\uff08\u8d77\u6b62\u76f8\u540c\uff09"

    return-object p0

    .line 97
    :cond_16
    invoke-static {v0}, Lcom/byd/lite/charge/ChargeGuard;->hhmm(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0}, Lcom/byd/lite/charge/ChargeGuard;->hhmm(I)Ljava/lang/String;

    move-result-object v2

    if-le v0, p0, :cond_23

    const-string p0, "\uff08\u8de8\u5929\uff09"

    goto :goto_25

    :cond_23
    const-string p0, ""

    :goto_25
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "\u6bcf\u5929 "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\u2013"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
