.class public final Lcom/byd/lite/data/SnapshotStore;
.super Ljava/lang/Object;
.source "SnapshotStore.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnapshotStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStore.kt\ncom/byd/lite/data/SnapshotStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n1#2:105\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00082\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0008J\u0018\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0008H\u0002J\u0010\u0010\u0014\u001a\u00020\u00082\u0006\u0010\u0015\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000c\u0008\u0017\u0012\u0008\u0008\u0018\u0012\u0004\u0008\u0003\u0010\u0002\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/byd/lite/data/SnapshotStore;",
        "",
        "<init>",
        "()V",
        "PREF",
        "",
        "KEY",
        "load",
        "Lcom/byd/lite/data/VehicleState;",
        "context",
        "Landroid/content/Context;",
        "save",
        "",
        "state",
        "prefs",
        "Landroid/content/SharedPreferences;",
        "kotlin.jvm.PlatformType",
        "encode",
        "Lorg/json/JSONObject;",
        "s",
        "decode",
        "o",
        "app",
        "Landroidx/compose/runtime/internal/StabilityInferred;",
        "parameters"
    }
    k = 0x1
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x0

.field public static final INSTANCE:Lcom/byd/lite/data/SnapshotStore;

.field private static final KEY:Ljava/lang/String; = "vehicle_state"

.field private static final PREF:Ljava/lang/String; = "byd_lite_state"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/byd/lite/data/SnapshotStore;

    invoke-direct {v0}, Lcom/byd/lite/data/SnapshotStore;-><init>()V

    sput-object v0, Lcom/byd/lite/data/SnapshotStore;->INSTANCE:Lcom/byd/lite/data/SnapshotStore;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final decode(Lorg/json/JSONObject;)Lcom/byd/lite/data/VehicleState;
    .locals 49

    move-object/from16 v0, p1

    .line 65
    const-string v1, "doors"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 66
    :cond_0
    new-instance v2, Lcom/byd/lite/data/VehicleState;

    .line 67
    const-string v3, "modelName"

    const-string/jumbo v4, "\u6c49 EV"

    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "optString(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    const-string v5, "plate"

    const-string v6, ""

    invoke-virtual {v0, v5, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    const-string v7, "imageUrl"

    invoke-virtual {v0, v7, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    const-string/jumbo v8, "vin"

    invoke-virtual {v0, v8, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    const-string v9, "online"

    const/4 v10, 0x1

    invoke-virtual {v0, v9, v10}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v9

    .line 72
    const-string v11, "locked"

    invoke-virtual {v0, v11, v10}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v11

    move-object v12, v5

    move-object v5, v7

    move v7, v9

    .line 73
    new-instance v9, Lcom/byd/lite/data/DoorState;

    .line 74
    const-string v13, "fl"

    invoke-virtual {v1, v13}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v13

    .line 75
    const-string v14, "fr"

    invoke-virtual {v1, v14}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v14

    .line 76
    const-string v15, "rl"

    invoke-virtual {v1, v15}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v15

    .line 77
    const-string v10, "rr"

    invoke-virtual {v1, v10}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v1

    .line 73
    invoke-direct {v9, v13, v14, v15, v1}, Lcom/byd/lite/data/DoorState;-><init>(ZZZZ)V

    .line 79
    const-string/jumbo v1, "windowsOpen"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v10

    .line 80
    const-string v1, "trunkOpen"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v1

    .line 81
    const-string v13, "skyWindowOpen"

    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v13

    .line 82
    const-string v14, "batteryPercent"

    const/16 v15, 0x52

    invoke-virtual {v0, v14, v15}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v14

    .line 83
    const-string v15, "rangeKm"

    move/from16 v16, v1

    const/16 v1, 0x200

    invoke-virtual {v0, v15, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    .line 84
    const-string v15, "charging"

    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v15

    move/from16 v17, v1

    .line 85
    const-string v1, "chargePowerKw"

    move-object/from16 v18, v2

    move-object/from16 v19, v3

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v20

    .line 86
    const-string v1, "acOn"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v1

    .line 87
    const-string v2, "acTempC"

    move/from16 v24, v7

    move-object v3, v8

    const-wide/high16 v7, 0x4038000000000000L    # 24.0

    invoke-virtual {v0, v2, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v7

    .line 88
    const-string v2, "cycleMode"

    move/from16 v25, v1

    const/4 v1, 0x0

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    .line 89
    const-string v2, "insideTempC"

    move-wide/from16 v26, v7

    const-wide/high16 v7, 0x403b000000000000L    # 27.0

    invoke-virtual {v0, v2, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v7

    .line 90
    const-string v2, "outsideTempC"

    move-wide/from16 v28, v7

    const-wide/high16 v7, 0x4035000000000000L    # 21.0

    invoke-virtual {v0, v2, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v7

    .line 91
    const-string v2, "tirePressureOk"

    move/from16 v30, v1

    const/4 v1, 0x1

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 92
    const-string v2, "tireFl"

    move-wide/from16 v31, v7

    const-wide/16 v7, 0x0

    invoke-virtual {v0, v2, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v22

    .line 93
    const-string v2, "tireFr"

    invoke-virtual {v0, v2, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v33

    .line 94
    const-string v2, "tireRl"

    invoke-virtual {v0, v2, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v35

    .line 95
    const-string v2, "tireRr"

    invoke-virtual {v0, v2, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v37

    .line 96
    const-string v2, "odometerKm"

    const/16 v7, 0x3039

    invoke-virtual {v0, v2, v7}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v2

    .line 97
    const-string v7, "location"

    invoke-virtual {v0, v7, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    const-string v4, "lat"

    const-wide/16 v7, 0x0

    invoke-virtual {v0, v4, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v39

    .line 99
    const-string v4, "lon"

    invoke-virtual {v0, v4, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v7

    .line 100
    const-string/jumbo v4, "updatedAt"

    move/from16 p0, v1

    move/from16 v41, v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0, v4, v1, v2}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v0

    move-object v4, v12

    move v12, v13

    move v13, v14

    move/from16 v14, v17

    move-object/from16 v2, v18

    move/from16 v18, v25

    move-wide/from16 v43, v26

    move/from16 v26, p0

    move-object/from16 v42, v6

    move-object v6, v3

    move-object/from16 v3, v19

    move-wide/from16 v45, v35

    move-object/from16 v36, v42

    move/from16 v35, v41

    move-wide/from16 v41, v0

    move-wide/from16 v47, v7

    move v8, v11

    move/from16 v11, v16

    move-wide/from16 v16, v20

    move/from16 v7, v24

    move-wide/from16 v19, v43

    move/from16 v21, v30

    move-wide/from16 v24, v31

    move-wide/from16 v31, v45

    move-wide/from16 v43, v39

    move-wide/from16 v39, v47

    move-wide/from16 v45, v28

    move-wide/from16 v27, v22

    move-wide/from16 v22, v45

    move-wide/from16 v29, v33

    move-wide/from16 v33, v37

    move-wide/from16 v37, v43

    .line 66
    invoke-direct/range {v2 .. v42}, Lcom/byd/lite/data/VehicleState;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJ)V

    return-object v2
.end method

.method private final encode(Lcom/byd/lite/data/VehicleState;)Lorg/json/JSONObject;
    .locals 3

    .line 24
    new-instance p0, Lorg/json/JSONObject;

    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    .line 25
    const-string v0, "modelName"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getModelName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 26
    const-string v0, "plate"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getPlate()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 27
    const-string v0, "imageUrl"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getImageUrl()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 28
    const-string/jumbo v0, "vin"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getVin()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 29
    const-string v0, "online"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getOnline()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 30
    const-string v0, "locked"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getLocked()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 31
    const-string/jumbo v0, "windowsOpen"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getWindowsOpen()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 32
    const-string v0, "trunkOpen"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTrunkOpen()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 33
    const-string v0, "skyWindowOpen"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getSkyWindowOpen()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 34
    const-string v0, "batteryPercent"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getBatteryPercent()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 35
    const-string v0, "rangeKm"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getRangeKm()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 36
    const-string v0, "charging"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getCharging()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 37
    const-string v0, "chargePowerKw"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getChargePowerKw()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 38
    const-string v0, "acOn"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getAcOn()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 39
    const-string v0, "acTempC"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getAcTempC()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 40
    const-string v0, "cycleMode"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getCycleMode()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 41
    const-string v0, "insideTempC"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getInsideTempC()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 42
    const-string v0, "outsideTempC"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getOutsideTempC()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 43
    const-string v0, "tirePressureOk"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTirePressureOk()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 44
    const-string v0, "tireFl"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTireFl()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 45
    const-string v0, "tireFr"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTireFr()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 46
    const-string v0, "tireRl"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTireRl()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 47
    const-string v0, "tireRr"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTireRr()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 48
    const-string v0, "odometerKm"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getOdometerKm()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 49
    const-string v0, "location"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getLocation()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 50
    const-string v0, "lat"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getLat()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 51
    const-string v0, "lon"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getLon()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 52
    const-string/jumbo v0, "updatedAt"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getUpdatedAt()J

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 55
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 56
    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getDoors()Lcom/byd/lite/data/DoorState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/byd/lite/data/DoorState;->getFrontLeft()Z

    move-result v1

    const-string v2, "fl"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 57
    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getDoors()Lcom/byd/lite/data/DoorState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/byd/lite/data/DoorState;->getFrontRight()Z

    move-result v1

    const-string v2, "fr"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 58
    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getDoors()Lcom/byd/lite/data/DoorState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/byd/lite/data/DoorState;->getRearLeft()Z

    move-result v1

    const-string v2, "rl"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 59
    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getDoors()Lcom/byd/lite/data/DoorState;

    move-result-object p1

    invoke-virtual {p1}, Lcom/byd/lite/data/DoorState;->getRearRight()Z

    move-result p1

    const-string v1, "rr"

    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 60
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 53
    const-string p1, "doors"

    invoke-virtual {p0, p1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object p0
.end method

.method private final prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .locals 1

    .line 22
    const-string p0, "byd_lite_state"

    const/4 v0, 0x0

    invoke-virtual {p1, p0, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final load(Landroid/content/Context;)Lcom/byd/lite/data/VehicleState;
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    invoke-direct {p0, p1}, Lcom/byd/lite/data/SnapshotStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string/jumbo v0, "vehicle_state"

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    return-object v1

    .line 14
    :cond_0
    :try_start_0
    sget-object v0, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    move-object v0, p0

    check-cast v0, Lcom/byd/lite/data/SnapshotStore;

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/byd/lite/data/SnapshotStore;->decode(Lorg/json/JSONObject;)Lcom/byd/lite/data/VehicleState;

    move-result-object p0

    invoke-static {p0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    sget-object p1, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    :goto_0
    invoke-static {p0}, Lkotlin/Result;->isFailure-impl(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    move-object v1, p0

    :goto_1
    check-cast v1, Lcom/byd/lite/data/VehicleState;

    return-object v1
.end method

.method public final save(Landroid/content/Context;Lcom/byd/lite/data/VehicleState;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "state"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    invoke-direct {p0, p1}, Lcom/byd/lite/data/SnapshotStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-direct {p0, p2}, Lcom/byd/lite/data/SnapshotStore;->encode(Lcom/byd/lite/data/VehicleState;)Lorg/json/JSONObject;

    move-result-object p0

    invoke-virtual {p0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p0

    const-string/jumbo p2, "vehicle_state"

    invoke-interface {p1, p2, p0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method
