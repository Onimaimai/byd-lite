.class public final Lcom/byd/lite/trip/CloudObservation;
.super Ljava/lang/Object;
.source "CloudObservation.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/byd/lite/trip/CloudObservation$Found;
    }
.end annotation


# static fields
.field private static app:Landroid/content/Context;


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static find(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/byd/lite/trip/CloudObservation$Found;
    .registers 4

    .line 24
    new-instance v0, Lcom/byd/lite/trip/CloudObservation$Found;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/byd/lite/trip/CloudObservation$Found;-><init>(Lcom/byd/lite/trip/CloudObservation-IA;)V

    const/4 v1, 0x0

    invoke-static {p0, p1, v0, v1}, Lcom/byd/lite/trip/CloudObservation;->scan(Lorg/json/JSONObject;Ljava/lang/String;Lcom/byd/lite/trip/CloudObservation$Found;I)V

    return-object v0
.end method

.method public static init(Landroid/content/Context;)V
    .registers 1

    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sput-object p0, Lcom/byd/lite/trip/CloudObservation;->app:Landroid/content/Context;

    return-void
.end method

.method private static integer(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Integer;
    .registers 4

    .line 27
    invoke-static {p0, p1}, Lcom/byd/lite/trip/CloudObservation;->find(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/byd/lite/trip/CloudObservation$Found;

    move-result-object p0

    .line 28
    iget p1, p0, Lcom/byd/lite/trip/CloudObservation$Found;->count:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-ne p1, v0, :cond_2d

    iget-object p1, p0, Lcom/byd/lite/trip/CloudObservation$Found;->value:Ljava/lang/Object;

    if-eqz p1, :cond_2d

    iget-object p1, p0, Lcom/byd/lite/trip/CloudObservation$Found;->value:Ljava/lang/Object;

    sget-object v0, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    if-ne p1, v0, :cond_15

    goto :goto_2d

    .line 29
    :cond_15
    :try_start_15
    iget-object p0, p0, Lcom/byd/lite/trip/CloudObservation$Found;->value:Ljava/lang/Object;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    const-string p1, "-?\\d{1,3}"

    invoke-virtual {p0, p1}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_28

    return-object v1

    :cond_28
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p0
    :try_end_2c
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_2c} :catch_2d

    return-object p0

    :catch_2d
    :cond_2d
    :goto_2d
    return-object v1
.end method

.method private static number(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Double;
    .registers 4

    .line 33
    invoke-static {p0, p1}, Lcom/byd/lite/trip/CloudObservation;->find(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/byd/lite/trip/CloudObservation$Found;

    move-result-object p0

    .line 34
    iget p1, p0, Lcom/byd/lite/trip/CloudObservation$Found;->count:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-ne p1, v0, :cond_2e

    iget-object p1, p0, Lcom/byd/lite/trip/CloudObservation$Found;->value:Ljava/lang/Object;

    if-eqz p1, :cond_2e

    iget-object p1, p0, Lcom/byd/lite/trip/CloudObservation$Found;->value:Ljava/lang/Object;

    sget-object v0, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    if-ne p1, v0, :cond_15

    goto :goto_2e

    .line 36
    :cond_15
    :try_start_15
    iget-object p0, p0, Lcom/byd/lite/trip/CloudObservation$Found;->value:Ljava/lang/Object;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide p0

    .line 37
    invoke-static {p0, p1}, Ljava/lang/Double;->isFinite(D)Z

    move-result v0

    if-eqz v0, :cond_2e

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0
    :try_end_2d
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_2d} :catch_2e

    return-object p0

    :catch_2e
    :cond_2e
    :goto_2e
    return-object v1
.end method

.method public static record(Lorg/json/JSONObject;Ljava/lang/String;)V
    .registers 16

    .line 43
    :try_start_0
    sget-object v0, Lcom/byd/lite/trip/CloudObservation;->app:Landroid/content/Context;

    if-eqz v0, :cond_d3

    if-eqz p0, :cond_d3

    if-eqz p1, :cond_d3

    .line 44
    const-string v1, "[A-HJ-NPR-Z0-9]{17}"

    invoke-virtual {p1, v1}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_d3

    .line 45
    :cond_12
    const-string v1, "elecPercent"

    invoke-static {p0, v1}, Lcom/byd/lite/trip/CloudObservation;->integer(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_d3

    .line 46
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ltz v2, :cond_d3

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    const/16 v3, 0x64

    if-le v2, v3, :cond_2a

    goto/16 :goto_d3

    .line 47
    :cond_2a
    const-string v2, "chargeState"

    invoke-static {p0, v2}, Lcom/byd/lite/trip/CloudObservation;->integer(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    .line 48
    const-string v3, "chargingState"

    invoke-static {p0, v3}, Lcom/byd/lite/trip/CloudObservation;->integer(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v2, :cond_4e

    .line 53
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-eqz v6, :cond_46

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v6, v5, :cond_4e

    :cond_46
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v5, :cond_58

    move v2, v5

    goto :goto_5c

    :cond_4e
    if-eqz v2, :cond_5b

    .line 54
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    const/16 v6, 0xf

    if-ne v2, v6, :cond_5b

    :cond_58
    move v6, v4

    move v2, v5

    goto :goto_5d

    :cond_5b
    move v2, v4

    :goto_5c
    move v6, v2

    :goto_5d
    if-eqz v3, :cond_76

    .line 55
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v7

    if-eqz v7, :cond_6b

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v7

    if-ne v7, v5, :cond_76

    :cond_6b
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v5, :cond_74

    move v6, v5

    move v13, v6

    goto :goto_77

    :cond_74
    move v13, v5

    goto :goto_77

    :cond_76
    move v13, v2

    :goto_77
    if-eqz v13, :cond_7e

    if-eqz v6, :cond_7c

    goto :goto_7e

    :cond_7c
    move v12, v4

    goto :goto_7f

    :cond_7e
    :goto_7e
    move v12, v5

    .line 58
    :goto_7f
    new-instance v7, Lcom/byd/lite/trip/BatteryHistory;

    invoke-direct {v7, v0}, Lcom/byd/lite/trip/BatteryHistory;-><init>(Landroid/content/Context;)V
    :try_end_84
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_84} :catch_d3

    .line 59
    :try_start_84
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    .line 60
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v11

    move-object v8, p1

    invoke-virtual/range {v7 .. v13}, Lcom/byd/lite/trip/BatteryHistory;->recordCloudObservation(Ljava/lang/String;JIZZ)V

    .line 61
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-eqz v13, :cond_99

    if-nez v12, :cond_99

    move v4, v5

    :cond_99
    invoke-static {v8, v9, v10, p1, v4}, Lcom/byd/lite/range/RangeDisplay;->observation(Ljava/lang/String;JIZ)V
    :try_end_9c
    .catchall {:try_start_84 .. :try_end_9c} :catchall_c7

    .line 62
    :try_start_9c
    invoke-virtual {v7}, Lcom/byd/lite/trip/BatteryHistory;->close()V

    .line 63
    const-string p1, "energyConsumption"

    invoke-static {p0, p1}, Lcom/byd/lite/trip/CloudObservation;->number(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p0

    if-eqz p0, :cond_d3

    .line 64
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    cmpl-double p1, v0, v2

    if-ltz p1, :cond_d3

    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    cmpg-double p1, v0, v2

    if-gtz p1, :cond_d3

    .line 65
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p0

    invoke-static {v8, v0, v1, p0, p1}, Lcom/byd/lite/range/RangeDisplay;->consumption(Ljava/lang/String;JD)V
    :try_end_c6
    .catch Ljava/lang/Exception; {:try_start_9c .. :try_end_c6} :catch_d3

    return-void

    :catchall_c7
    move-exception v0

    move-object p0, v0

    .line 58
    :try_start_c9
    invoke-virtual {v7}, Lcom/byd/lite/trip/BatteryHistory;->close()V
    :try_end_cc
    .catchall {:try_start_c9 .. :try_end_cc} :catchall_cd

    goto :goto_d2

    :catchall_cd
    move-exception v0

    move-object p1, v0

    :try_start_cf
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_d2
    throw p0
    :try_end_d3
    .catch Ljava/lang/Exception; {:try_start_cf .. :try_end_d3} :catch_d3

    :catch_d3
    :cond_d3
    :goto_d3
    return-void
.end method

.method private static scan(Lorg/json/JSONObject;Ljava/lang/String;Lcom/byd/lite/trip/CloudObservation$Found;I)V
    .registers 8

    const/16 v0, 0xc

    if-le p3, v0, :cond_8

    const/4 p0, 0x2

    .line 14
    iput p0, p2, Lcom/byd/lite/trip/CloudObservation$Found;->count:I

    return-void

    .line 15
    :cond_8
    invoke-virtual {p0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v0

    .line 16
    :cond_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_39

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    .line 18
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x1

    if-eqz v1, :cond_2a

    iget v1, p2, Lcom/byd/lite/trip/CloudObservation$Found;->count:I

    add-int/2addr v1, v3

    iput v1, p2, Lcom/byd/lite/trip/CloudObservation$Found;->count:I

    iput-object v2, p2, Lcom/byd/lite/trip/CloudObservation$Found;->value:Ljava/lang/Object;

    .line 19
    :cond_2a
    instance-of v1, v2, Lorg/json/JSONObject;

    if-eqz v1, :cond_35

    check-cast v2, Lorg/json/JSONObject;

    add-int/lit8 v1, p3, 0x1

    invoke-static {v2, p1, p2, v1}, Lcom/byd/lite/trip/CloudObservation;->scan(Lorg/json/JSONObject;Ljava/lang/String;Lcom/byd/lite/trip/CloudObservation$Found;I)V

    .line 20
    :cond_35
    iget v1, p2, Lcom/byd/lite/trip/CloudObservation$Found;->count:I

    if-le v1, v3, :cond_c

    :cond_39
    return-void
.end method
