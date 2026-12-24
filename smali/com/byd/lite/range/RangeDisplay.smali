.class public final Lcom/byd/lite/range/RangeDisplay;
.super Ljava/lang/Object;
.source "RangeDisplay.java"


# static fields
.field private static app:Landroid/content/Context;

.field private static listener:Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static avgFor(Ljava/lang/String;)D
    .registers 8

    .line 45
    sget-object v0, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    const-wide/high16 v1, -0x4010000000000000L    # -1.0

    if-eqz v0, :cond_3f

    invoke-static {p0}, Lcom/byd/lite/range/RangeDisplay;->vinOk(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d

    goto :goto_3f

    .line 46
    :cond_d
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->data()Landroid/content/SharedPreferences;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "_avg"

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-wide/16 v3, 0x0

    invoke-interface {v0, p0, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v3

    .line 47
    invoke-static {v3, v4}, Ljava/lang/Double;->isFinite(D)Z

    move-result p0

    if-eqz p0, :cond_3f

    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    cmpl-double p0, v3, v5

    if-ltz p0, :cond_3f

    const-wide/high16 v5, 0x4059000000000000L    # 100.0

    cmpg-double p0, v3, v5

    if-gtz p0, :cond_3f

    return-wide v3

    :cond_3f
    :goto_3f
    return-wide v1
.end method

.method public static compactText(ILjava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 136
    invoke-static {p0, p1}, Lcom/byd/lite/range/RangeDisplay;->text(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string p1, " "

    const-string v0, ""

    invoke-virtual {p0, p1, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static consumption(Ljava/lang/String;JD)V
    .registers 8

    .line 40
    sget-object v0, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    if-eqz v0, :cond_5f

    invoke-static {p0}, Lcom/byd/lite/range/RangeDisplay;->vinOk(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5f

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-lez v0, :cond_5f

    invoke-static {p3, p4}, Ljava/lang/Double;->isFinite(D)Z

    move-result v0

    if-eqz v0, :cond_5f

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    cmpg-double v0, p3, v0

    if-ltz v0, :cond_5f

    const-wide/high16 v0, 0x4059000000000000L    # 100.0

    cmpl-double v0, p3, v0

    if-lez v0, :cond_23

    goto :goto_5f

    .line 41
    :cond_23
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->data()Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "_avg"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {p3, p4}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide p3

    invoke-interface {v0, v1, p3, p4}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p3

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "_avg_t"

    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-interface {p3, p4, p1, p2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 42
    invoke-static {p0}, Lcom/byd/lite/range/RangeDisplay;->recompute(Ljava/lang/String;)V

    :cond_5f
    :goto_5f
    return-void
.end method

.method private static data()Landroid/content/SharedPreferences;
    .registers 3

    .line 23
    sget-object v0, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    const-string v1, "range_observation_v2"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0
.end method

.method public static homeText(ILjava/lang/String;)Ljava/lang/String;
    .registers 21

    move/from16 v0, p0

    move-object/from16 v1, p1

    .line 140
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " km"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 141
    sget-object v4, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    if-nez v4, :cond_29

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    .line 143
    :cond_29
    :try_start_29
    const-string v5, "byd_range_estimate"

    const/4 v6, 0x0

    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v4

    const-string v5, "use_estimated_range"

    invoke-interface {v4, v5, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v4

    if-nez v4, :cond_48

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    .line 144
    :cond_48
    invoke-static {v1}, Lcom/byd/lite/range/RangeDisplay;->vinOk(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_50

    goto/16 :goto_e1

    .line 145
    :cond_50
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->data()Landroid/content/SharedPreferences;

    move-result-object v0

    .line 146
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "_remaining"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-wide/16 v4, 0x0

    invoke-interface {v0, v3, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v17

    .line 147
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "_remaining_obs"

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v11

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "_soc"

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v7, -0x1

    invoke-interface {v0, v3, v7}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v13

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "_noncharging"

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v14

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "_result_end"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v15

    invoke-static/range {v9 .. v18}, Lcom/byd/lite/range/RangePolicy;->estimate(JJIZJD)I

    move-result v0

    if-gez v0, :cond_cf

    goto :goto_e1

    .line 148
    :cond_cf
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " km\u00b7\u52a8\u6001"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_e0
    .catch Ljava/lang/Exception; {:try_start_29 .. :try_end_e0} :catch_e1

    return-object v0

    :catch_e1
    :goto_e1
    return-object v2
.end method

.method public static init(Landroid/content/Context;)V
    .registers 3

    .line 15
    sget-object v0, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    if-eqz v0, :cond_5

    return-void

    .line 16
    :cond_5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sput-object p0, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    .line 17
    invoke-static {p0}, Lcom/byd/lite/trip/CloudObservation;->init(Landroid/content/Context;)V

    .line 18
    new-instance p0, Lcom/byd/lite/range/RangeDisplay$0;

    invoke-direct {p0}, Lcom/byd/lite/range/RangeDisplay$0;-><init>()V

    sput-object p0, Lcom/byd/lite/range/RangeDisplay;->listener:Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;

    .line 21
    sget-object p0, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    const-string v0, "byd_range_estimate"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    sget-object v0, Lcom/byd/lite/range/RangeDisplay;->listener:Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;

    invoke-interface {p0, v0}, Landroid/content/SharedPreferences;->registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    return-void
.end method

.method static synthetic lambda$init$0(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .registers 2

    .line 19
    const-string p0, "use_estimated_range"

    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_12

    const-string p0, "estimated_range_km"

    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_11

    goto :goto_12

    :cond_11
    return-void

    :cond_12
    :goto_12
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->refreshWidgets()V

    return-void
.end method

.method public static observation(Ljava/lang/String;JIZ)V
    .registers 8

    .line 26
    sget-object v0, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    if-eqz v0, :cond_58

    invoke-static {p0}, Lcom/byd/lite/range/RangeDisplay;->vinOk(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_b

    goto :goto_58

    .line 27
    :cond_b
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->data()Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "_obs"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, p1, p2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "_soc"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2, p3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "_noncharging"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2, p4}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 28
    invoke-static {p0}, Lcom/byd/lite/range/RangeDisplay;->recompute(Ljava/lang/String;)V

    :cond_58
    :goto_58
    return-void
.end method

.method private static declared-synchronized recompute(Ljava/lang/String;)V
    .registers 43

    move-object/from16 v2, p0

    const-class v9, Lcom/byd/lite/range/RangeDisplay;

    monitor-enter v9

    .line 62
    :try_start_5
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->data()Landroid/content/SharedPreferences;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "_trip_start"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-wide/16 v10, 0x0

    invoke-interface {v0, v1, v10, v11}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v3

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "_trip_end"

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, v10, v11}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v5

    cmp-long v1, v3, v10

    if-lez v1, :cond_32e

    cmp-long v1, v5, v3

    if-gtz v1, :cond_3f

    goto/16 :goto_32e

    .line 64
    :cond_3f
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "_km"

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, v10, v11}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v7

    .line 65
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, "_avg"

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, v10, v11}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v12

    invoke-static {v12, v13}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v12

    .line 66
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v14, "_avg_t"

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, v10, v11}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v14

    .line 67
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "_soc"

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v10, -0x1

    invoke-interface {v0, v1, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v10

    .line 68
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v11, "_obs"

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    move-wide/from16 v18, v3

    move-wide/from16 v20, v12

    const-wide/16 v2, 0x0

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v11
    :try_end_b7
    .catchall {:try_start_5 .. :try_end_b7} :catchall_330

    .line 69
    :try_start_b7
    new-instance v1, Lcom/byd/lite/trip/BatteryHistory;

    sget-object v2, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/byd/lite/trip/BatteryHistory;-><init>(Landroid/content/Context;)V
    :try_end_be
    .catch Ljava/lang/Exception; {:try_start_b7 .. :try_end_be} :catch_329
    .catchall {:try_start_b7 .. :try_end_be} :catchall_330

    move-object/from16 v2, p0

    move-wide/from16 v3, v18

    .line 70
    :try_start_c2
    invoke-virtual/range {v1 .. v8}, Lcom/byd/lite/trip/BatteryHistory;->estimate(Ljava/lang/String;JJD)Lcom/byd/lite/trip/RangeEstimator$Result;

    move-result-object v3

    .line 71
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    .line 72
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_d2
    .catchall {:try_start_c2 .. :try_end_d2} :catchall_31c

    move-object/from16 v18, v1

    :try_start_d4
    const-string v1, "_result_end"

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    move-wide/from16 v22, v7

    const-wide/16 v7, 0x0

    invoke-interface {v0, v1, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v24

    .line 73
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "_capacity"

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-wide/16 v7, 0x0

    invoke-interface {v0, v1, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v26

    invoke-static/range {v26 .. v27}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v7

    const-wide/high16 v26, 0x4014000000000000L    # 5.0

    cmpl-double v1, v7, v26

    const-wide/high16 v28, 0x4069000000000000L    # 200.0

    if-ltz v1, :cond_10e

    cmpg-double v1, v7, v28

    if-gtz v1, :cond_10e

    const/4 v1, 0x1

    goto :goto_10f

    :cond_10e
    const/4 v1, 0x0

    :goto_10f
    const-wide v30, 0x40a7700000000000L    # 3000.0

    const-wide/high16 v32, -0x4010000000000000L    # -1.0

    const-wide/high16 v34, 0x4059000000000000L    # 100.0

    const-wide/high16 v36, 0x3ff0000000000000L    # 1.0

    const-wide/16 v38, 0x0

    if-eqz v3, :cond_25c

    move-wide/from16 v40, v14

    .line 76
    iget-wide v13, v3, Lcom/byd/lite/trip/RangeEstimator$Result;->fullRangeKm:D

    invoke-static {v13, v14}, Ljava/lang/Double;->isFinite(D)Z

    move-result v13

    if-eqz v13, :cond_25e

    iget-wide v13, v3, Lcom/byd/lite/trip/RangeEstimator$Result;->fullRangeKm:D

    cmpl-double v13, v13, v36

    if-ltz v13, :cond_25e

    iget-wide v13, v3, Lcom/byd/lite/trip/RangeEstimator$Result;->fullRangeKm:D

    cmpg-double v13, v13, v30

    if-gtz v13, :cond_25e

    .line 77
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v14, "_result_end"

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-interface {v4, v13, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    cmp-long v5, v24, v5

    if-eqz v5, :cond_227

    .line 82
    iget v5, v3, Lcom/byd/lite/trip/RangeEstimator$Result;->socDropPercentPoints:I

    const/4 v6, 0x5

    if-lt v5, v6, :cond_227

    const-wide/high16 v5, 0x4020000000000000L    # 8.0

    cmpl-double v5, v22, v5

    if-ltz v5, :cond_227

    .line 83
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "_cal_km"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-wide/16 v13, 0x0

    invoke-interface {v0, v5, v13, v14}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v5

    .line 84
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v14, "_cal_drop"

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    move-wide/from16 v24, v5

    const-wide/16 v5, 0x0

    invoke-interface {v0, v13, v5, v6}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v5

    .line 85
    invoke-static/range {v24 .. v25}, Ljava/lang/Double;->isFinite(D)Z

    move-result v0

    if-eqz v0, :cond_1a2

    cmpg-double v0, v24, v38

    if-ltz v0, :cond_1a2

    const-wide v13, 0x40b3880000000000L    # 5000.0

    cmpl-double v0, v24, v13

    if-lez v0, :cond_1a4

    :cond_1a2
    move-wide/from16 v24, v38

    .line 86
    :cond_1a4
    invoke-static {v5, v6}, Ljava/lang/Double;->isFinite(D)Z

    move-result v0

    if-eqz v0, :cond_1b7

    cmpg-double v0, v5, v38

    if-ltz v0, :cond_1b7

    const-wide v13, 0x407f400000000000L    # 500.0

    cmpl-double v0, v5, v13

    if-lez v0, :cond_1b9

    :cond_1b7
    move-wide/from16 v5, v38

    :cond_1b9
    add-double v24, v24, v22

    .line 87
    iget v0, v3, Lcom/byd/lite/trip/RangeEstimator$Result;->socDropPercentPoints:I

    int-to-double v13, v0

    add-double/2addr v5, v13

    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, "_cal_km"

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static/range {v24 .. v25}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide v13

    invoke-interface {v4, v0, v13, v14}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 89
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, "_cal_drop"

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide v13

    invoke-interface {v4, v0, v13, v14}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 90
    invoke-static/range {v20 .. v21}, Ljava/lang/Double;->isFinite(D)Z

    move-result v0

    if-eqz v0, :cond_227

    cmpl-double v0, v20, v36

    if-ltz v0, :cond_227

    cmpg-double v0, v20, v34

    if-gtz v0, :cond_227

    cmpl-double v0, v5, v38

    if-lez v0, :cond_227

    mul-double v13, v20, v24

    div-double/2addr v13, v5

    cmpl-double v0, v13, v26

    if-ltz v0, :cond_227

    cmpg-double v0, v13, v28

    if-gtz v0, :cond_227

    .line 94
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "_capacity"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v13, v14}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide v5

    invoke-interface {v4, v0, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-wide v7, v13

    const/4 v13, 0x1

    goto :goto_228

    :cond_227
    move v13, v1

    :goto_228
    if-eqz v13, :cond_23d

    .line 98
    invoke-static/range {v20 .. v21}, Ljava/lang/Double;->isFinite(D)Z

    move-result v0

    if-eqz v0, :cond_23d

    cmpl-double v0, v20, v36

    if-ltz v0, :cond_23d

    cmpg-double v0, v20, v34

    if-gtz v0, :cond_23d

    mul-double v0, v7, v34

    div-double v0, v0, v20

    goto :goto_23f

    .line 99
    :cond_23d
    iget-wide v0, v3, Lcom/byd/lite/trip/RangeEstimator$Result;->fullRangeKm:D

    :goto_23f
    cmpl-double v3, v0, v36

    if-ltz v3, :cond_261

    .line 100
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "_full"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v1}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide v5

    invoke-interface {v4, v3, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    goto :goto_261

    :cond_25c
    move-wide/from16 v40, v14

    :cond_25e
    move v13, v1

    move-wide/from16 v0, v32

    :cond_261
    :goto_261
    if-ltz v10, :cond_284

    const/16 v3, 0x64

    if-gt v10, v3, :cond_284

    if-eqz v13, :cond_27c

    .line 107
    invoke-static/range {v20 .. v21}, Ljava/lang/Double;->isFinite(D)Z

    move-result v3

    if-eqz v3, :cond_27c

    cmpl-double v3, v20, v36

    if-ltz v3, :cond_27c

    cmpg-double v3, v20, v34

    if-gtz v3, :cond_27c

    int-to-double v0, v10

    mul-double/2addr v0, v7

    div-double v32, v0, v20

    goto :goto_284

    :cond_27c
    cmpl-double v3, v0, v36

    if-ltz v3, :cond_284

    int-to-double v5, v10

    mul-double/2addr v0, v5

    div-double v32, v0, v34

    :cond_284
    :goto_284
    cmpl-double v0, v32, v38

    if-lez v0, :cond_2d5

    cmpg-double v0, v32, v30

    if-gtz v0, :cond_2d5

    const-wide/16 v16, 0x0

    cmp-long v0, v11, v16

    if-lez v0, :cond_2d5

    .line 111
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "_remaining"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static/range {v32 .. v33}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide v5

    invoke-interface {v4, v0, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 112
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "_remaining_obs"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v4, v0, v11, v12}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 113
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "_remaining_avg_t"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-wide/from16 v1, v40

    invoke-interface {v4, v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    goto :goto_313

    .line 115
    :cond_2d5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "_remaining"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v4, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "_remaining_obs"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "_remaining_avg_t"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 117
    :goto_313
    invoke-interface {v4}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_316
    .catchall {:try_start_d4 .. :try_end_316} :catchall_31a

    .line 118
    :try_start_316
    invoke-virtual/range {v18 .. v18}, Lcom/byd/lite/trip/BatteryHistory;->close()V
    :try_end_319
    .catch Ljava/lang/Exception; {:try_start_316 .. :try_end_319} :catch_329
    .catchall {:try_start_316 .. :try_end_319} :catchall_330

    goto :goto_329

    :catchall_31a
    move-exception v0

    goto :goto_31f

    :catchall_31c
    move-exception v0

    move-object/from16 v18, v1

    :goto_31f
    move-object v1, v0

    .line 69
    :try_start_320
    invoke-virtual/range {v18 .. v18}, Lcom/byd/lite/trip/BatteryHistory;->close()V
    :try_end_323
    .catchall {:try_start_320 .. :try_end_323} :catchall_324

    goto :goto_328

    :catchall_324
    move-exception v0

    :try_start_325
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_328
    throw v1
    :try_end_329
    .catch Ljava/lang/Exception; {:try_start_325 .. :try_end_329} :catch_329
    .catchall {:try_start_325 .. :try_end_329} :catchall_330

    .line 119
    :catch_329
    :goto_329
    :try_start_329
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->refreshWidgets()V
    :try_end_32c
    .catchall {:try_start_329 .. :try_end_32c} :catchall_330

    .line 120
    monitor-exit v9

    return-void

    .line 63
    :cond_32e
    :goto_32e
    monitor-exit v9

    return-void

    :catchall_330
    move-exception v0

    :try_start_331
    monitor-exit v9
    :try_end_332
    .catchall {:try_start_331 .. :try_end_332} :catchall_330

    throw v0
.end method

.method public static refreshWidgets()V
    .registers 7

    .line 152
    sget-object v0, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    if-nez v0, :cond_5

    goto :goto_3d

    .line 153
    :cond_5
    invoke-static {v0}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    move-result-object v0

    .line 154
    const-string v1, "com.byd.lite.widget.VehicleWidgetProvider"

    const-string v2, "com.byd.lite.widget.VehicleWidgetSmallProvider"

    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :goto_12
    const/4 v3, 0x2

    if-ge v2, v3, :cond_3d

    aget-object v3, v1, v2

    .line 155
    new-instance v4, Landroid/content/ComponentName;

    sget-object v5, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    invoke-direct {v4, v5, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 156
    invoke-virtual {v0, v4}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v3

    .line 157
    array-length v5, v3

    if-nez v5, :cond_26

    goto :goto_3a

    .line 158
    :cond_26
    new-instance v5, Landroid/content/Intent;

    const-string v6, "android.appwidget.action.APPWIDGET_UPDATE"

    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 159
    invoke-virtual {v5, v4}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 160
    const-string v4, "appWidgetIds"

    invoke-virtual {v5, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[I)Landroid/content/Intent;

    .line 161
    sget-object v3, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    invoke-virtual {v3, v5}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    :goto_3a
    add-int/lit8 v2, v2, 0x1

    goto :goto_12

    :cond_3d
    :goto_3d
    return-void
.end method

.method public static remainingFor(Ljava/lang/String;)D
    .registers 9

    .line 55
    sget-object v0, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    const-wide/high16 v1, -0x4010000000000000L    # -1.0

    if-eqz v0, :cond_75

    invoke-static {p0}, Lcom/byd/lite/range/RangeDisplay;->vinOk(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d

    goto :goto_75

    .line 56
    :cond_d
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->data()Landroid/content/SharedPreferences;

    move-result-object v0

    .line 57
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "_result_end"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-wide/16 v4, 0x0

    invoke-interface {v0, v3, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v6

    cmp-long v3, v6, v4

    if-lez v3, :cond_75

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "_remaining_obs"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v6

    cmp-long v3, v6, v4

    if-gtz v3, :cond_46

    goto :goto_75

    .line 58
    :cond_46
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "_remaining"

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-interface {v0, p0, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v3

    .line 59
    invoke-static {v3, v4}, Ljava/lang/Double;->isFinite(D)Z

    move-result p0

    if-eqz p0, :cond_75

    const-wide/16 v5, 0x0

    cmpl-double p0, v3, v5

    if-lez p0, :cond_75

    const-wide v5, 0x40a7700000000000L    # 3000.0

    cmpg-double p0, v3, v5

    if-gtz p0, :cond_75

    return-wide v3

    :cond_75
    :goto_75
    return-wide v1
.end method

.method public static socFor(Ljava/lang/String;)I
    .registers 4

    .line 50
    sget-object v0, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    const/4 v1, -0x1

    if-eqz v0, :cond_2c

    invoke-static {p0}, Lcom/byd/lite/range/RangeDisplay;->vinOk(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_2c

    .line 51
    :cond_c
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->data()Landroid/content/SharedPreferences;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "_soc"

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-interface {v0, p0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    if-ltz p0, :cond_2c

    const/16 v0, 0x64

    if-gt p0, v0, :cond_2c

    return p0

    :cond_2c
    :goto_2c
    return v1
.end method

.method public static text(ILjava/lang/String;)Ljava/lang/String;
    .registers 20

    move-object/from16 v0, p1

    .line 122
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v2, p0

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " km"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 123
    sget-object v3, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    if-nez v3, :cond_1b

    goto/16 :goto_c3

    .line 125
    :cond_1b
    :try_start_1b
    const-string v4, "byd_range_estimate"

    const/4 v5, 0x0

    invoke-virtual {v3, v4, v5}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v3

    const-string v4, "use_estimated_range"

    invoke-interface {v3, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v3

    if-nez v3, :cond_2c

    goto/16 :goto_c3

    .line 126
    :cond_2c
    invoke-static {v0}, Lcom/byd/lite/range/RangeDisplay;->vinOk(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_34

    goto/16 :goto_c3

    .line 127
    :cond_34
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->data()Landroid/content/SharedPreferences;

    move-result-object v3

    .line 128
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "_result_end"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-wide/16 v6, 0x0

    invoke-interface {v3, v4, v6, v7}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v14

    .line 129
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "_remaining"

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4, v6, v7}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v16

    .line 130
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "_remaining_obs"

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4, v6, v7}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v10

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "_soc"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const/4 v6, -0x1

    invoke-interface {v3, v4, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v12

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "_noncharging"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v3, v0, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v13

    invoke-static/range {v8 .. v17}, Lcom/byd/lite/range/RangePolicy;->estimate(JJIZJD)I

    move-result v0

    if-gez v0, :cond_b3

    goto :goto_c3

    .line 131
    :cond_b3
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_c2
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_c2} :catch_c3

    return-object v0

    :catch_c3
    :goto_c3
    return-object v1
.end method

.method public static declared-synchronized trip(Landroid/content/Context;Ljava/lang/String;JJD)V
    .registers 13

    const-class v0, Lcom/byd/lite/range/RangeDisplay;

    monitor-enter v0

    .line 31
    :try_start_3
    sget-object v1, Lcom/byd/lite/range/RangeDisplay;->app:Landroid/content/Context;

    if-nez v1, :cond_a

    invoke-static {p0}, Lcom/byd/lite/range/RangeDisplay;->init(Landroid/content/Context;)V

    .line 32
    :cond_a
    invoke-static {p1}, Lcom/byd/lite/range/RangeDisplay;->vinOk(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_9d

    const-wide/16 v1, 0x0

    cmp-long p0, p2, v1

    if-lez p0, :cond_9d

    cmp-long p0, p4, p2

    if-lez p0, :cond_9d

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    cmp-long p0, p4, v3

    if-gtz p0, :cond_9d

    invoke-static {p6, p7}, Ljava/lang/Double;->isFinite(D)Z

    move-result p0

    if-eqz p0, :cond_9d

    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    cmpg-double p0, p6, v3

    if-gez p0, :cond_2f

    goto :goto_9d

    .line 33
    :cond_2f
    invoke-static {}, Lcom/byd/lite/range/RangeDisplay;->data()Landroid/content/SharedPreferences;

    move-result-object p0

    .line 34
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "_trip_end"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {p0, v3, v1, v2}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v1
    :try_end_48
    .catchall {:try_start_3 .. :try_end_48} :catchall_9f

    cmp-long v1, p4, v1

    if-gez v1, :cond_4e

    monitor-exit v0

    return-void

    .line 35
    :cond_4e
    :try_start_4e
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "_trip_start"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p0, v1, p2, p3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "_trip_end"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p0, p2, p4, p5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "_km"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p6, p7}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide p3

    invoke-interface {p0, p2, p3, p4}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 36
    invoke-static {p1}, Lcom/byd/lite/range/RangeDisplay;->recompute(Ljava/lang/String;)V
    :try_end_9b
    .catchall {:try_start_4e .. :try_end_9b} :catchall_9f

    .line 37
    monitor-exit v0

    return-void

    .line 32
    :cond_9d
    :goto_9d
    monitor-exit v0

    return-void

    :catchall_9f
    move-exception p0

    :try_start_a0
    monitor-exit v0
    :try_end_a1
    .catchall {:try_start_a0 .. :try_end_a1} :catchall_9f

    throw p0
.end method

.method private static vinOk(Ljava/lang/String;)Z
    .registers 2

    if-eqz p0, :cond_c

    .line 24
    const-string v0, "[A-HJ-NPR-Z0-9]{17}"

    invoke-virtual {p0, v0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_c

    const/4 p0, 0x1

    return p0

    :cond_c
    const/4 p0, 0x0

    return p0
.end method
