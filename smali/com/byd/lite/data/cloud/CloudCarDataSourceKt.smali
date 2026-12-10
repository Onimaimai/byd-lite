.class public final Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;
.super Ljava/lang/Object;
.source "CloudCarDataSource.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/byd/lite/data/cloud/CloudCarDataSourceKt$WhenMappings;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCloudCarDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudCarDataSource.kt\ncom/byd/lite/data/cloud/CloudCarDataSourceKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,294:1\n1801#2,10:295\n2199#2:305\n2200#2:307\n1811#2:308\n3076#2,3:309\n1801#2,10:312\n2199#2:322\n2200#2:324\n1811#2:325\n2091#2,3:326\n1801#2,10:329\n2199#2:339\n2200#2:341\n1811#2:342\n1945#2,3:343\n1#3:306\n1#3:323\n1#3:340\n1#3:346\n*S KotlinDebug\n*F\n+ 1 CloudCarDataSource.kt\ncom/byd/lite/data/cloud/CloudCarDataSourceKt\n*L\n218#1:295,10\n218#1:305\n218#1:307\n218#1:308\n222#1:309,3\n230#1:312,10\n230#1:322\n230#1:324\n230#1:325\n231#1:326,3\n252#1:329,10\n252#1:339\n252#1:341\n252#1:342\n253#1:343,3\n218#1:306\n230#1:323\n252#1:340\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u001a\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007*\u00020\u0001H\u0002\u001a\"\u0010\n\u001a\u00020\u000b*\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u001a\u0014\u0010\n\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a8\u0006\r"
    }
    d2 = {
        "controlParamsFor",
        "Lorg/json/JSONObject;",
        "command",
        "Lcom/byd/lite/data/ControlCommand;",
        "context",
        "Landroid/content/Context;",
        "flatten",
        "",
        "",
        "",
        "toVehicleState",
        "Lcom/byd/lite/data/VehicleState;",
        "base",
        "app"
    }
    k = 0x2
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final synthetic access$controlParamsFor(Lcom/byd/lite/data/ControlCommand;Landroid/content/Context;)Lorg/json/JSONObject;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->controlParamsFor(Lcom/byd/lite/data/ControlCommand;Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$toVehicleState(Lorg/json/JSONObject;Lcom/byd/lite/data/VehicleState;)Lcom/byd/lite/data/VehicleState;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState(Lorg/json/JSONObject;Lcom/byd/lite/data/VehicleState;)Lcom/byd/lite/data/VehicleState;

    move-result-object p0

    return-object p0
.end method

.method private static final controlParamsFor(Lcom/byd/lite/data/ControlCommand;Landroid/content/Context;)Lorg/json/JSONObject;
    .locals 3

    .line 162
    sget-object v0, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x1

    if-ne p0, v0, :cond_0

    .line 166
    sget-object p0, Lcom/byd/lite/ui/ac/AcScheduleStore;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleStore;

    invoke-virtual {p0, p1}, Lcom/byd/lite/ui/ac/AcScheduleStore;->load(Landroid/content/Context;)Lcom/byd/lite/ui/ac/AcSchedule;

    move-result-object p0

    .line 167
    new-instance p1, Lorg/json/JSONObject;

    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    const/16 v1, 0x8

    const/16 v2, 0x11

    .line 168
    invoke-static {v1, v0, v2}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v1

    const-string v2, "mainSettingTemp"

    invoke-virtual {p1, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 169
    const-string v1, "cycleMode"

    invoke-virtual {p0}, Lcom/byd/lite/ui/ac/AcSchedule;->getCycleMode()I

    move-result p0

    invoke-virtual {p1, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 170
    const-string p0, "remoteMode"

    const/4 v1, 0x4

    invoke-virtual {p1, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 171
    const-string p0, "copilotSettingTemp"

    const/4 v1, 0x0

    invoke-virtual {p1, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 172
    const-string p0, "timeSpan"

    invoke-virtual {p1, p0, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 174
    const-string/jumbo p0, "ventilateStatus"

    const/4 v0, 0x2

    invoke-virtual {p1, p0, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    return-object p1

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method private static final flatten(Lorg/json/JSONObject;)Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 183
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 195
    invoke-static {v0, p0}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->flatten$walk(Ljava/util/HashMap;Lorg/json/JSONObject;)V

    .line 196
    check-cast v0, Ljava/util/Map;

    return-object v0
.end method

.method private static final flatten$walk(Ljava/util/HashMap;Lorg/json/JSONObject;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lorg/json/JSONObject;",
            ")V"
        }
    .end annotation

    .line 185
    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v0

    const-string v1, "keys(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 186
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    .line 187
    instance-of v3, v2, Lorg/json/JSONObject;

    if-eqz v3, :cond_0

    .line 188
    invoke-virtual {p0, v1, v2}, Ljava/util/HashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    check-cast v2, Lorg/json/JSONObject;

    invoke-static {p0, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->flatten$walk(Ljava/util/HashMap;Lorg/json/JSONObject;)V

    goto :goto_0

    .line 191
    :cond_0
    invoke-virtual {p0, v1, v2}, Ljava/util/HashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    return-void
.end method

.method private static final toVehicleState(Ljava/util/Map;Lcom/byd/lite/data/VehicleState;)Lcom/byd/lite/data/VehicleState;
    .locals 53
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/byd/lite/data/VehicleState;",
            ")",
            "Lcom/byd/lite/data/VehicleState;"
        }
    .end annotation

    move-object/from16 v0, p0

    const/4 v1, 0x4

    .line 217
    new-array v2, v1, [Ljava/lang/String;

    const-string v3, "leftFrontDoorLock"

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const-string v3, "rightFrontDoorLock"

    const/4 v5, 0x1

    aput-object v3, v2, v5

    const-string v3, "leftRearDoorLock"

    const/4 v6, 0x2

    aput-object v3, v2, v6

    const-string v3, "rightRearDoorLock"

    const/4 v7, 0x3

    aput-object v3, v2, v7

    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    .line 295
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    check-cast v3, Ljava/util/Collection;

    .line 305
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    const/4 v9, 0x0

    if-eqz v8, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 304
    check-cast v8, Ljava/lang/String;

    .line 218
    invoke-static {v0, v8}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_1

    invoke-static {v8}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v9

    :cond_1
    if-eqz v9, :cond_0

    .line 304
    invoke-interface {v3, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 308
    :cond_2
    check-cast v3, Ljava/util/List;

    .line 219
    const-string/jumbo v2, "vehicleState"

    invoke-static {v0, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-static {v2}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    :cond_3
    move-object v2, v9

    .line 222
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v8

    if-ne v8, v1, :cond_7

    check-cast v3, Ljava/lang/Iterable;

    .line 309
    instance-of v8, v3, Ljava/util/Collection;

    if-eqz v8, :cond_5

    move-object v8, v3

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_5

    :cond_4
    move v3, v5

    goto :goto_2

    .line 310
    :cond_5
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    if-ne v8, v5, :cond_6

    move v3, v4

    .line 311
    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    goto :goto_3

    :cond_7
    move-object v3, v9

    :goto_3
    if-eqz v3, :cond_b

    .line 224
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_a

    if-nez v2, :cond_8

    goto :goto_4

    :cond_8
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-eq v3, v5, :cond_a

    :goto_4
    if-nez v2, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v6, :cond_c

    :cond_a
    :goto_5
    move/from16 v16, v5

    goto :goto_7

    :cond_b
    if-eqz v2, :cond_d

    .line 225
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-eq v3, v5, :cond_a

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v6, :cond_c

    goto :goto_5

    :cond_c
    :goto_6
    move/from16 v16, v4

    goto :goto_7

    .line 226
    :cond_d
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getLocked()Z

    move-result v2

    move/from16 v16, v2

    .line 229
    :goto_7
    new-array v2, v1, [Ljava/lang/String;

    const-string v3, "leftFrontWindow"

    aput-object v3, v2, v4

    const-string v3, "rightFrontWindow"

    aput-object v3, v2, v5

    const-string v3, "leftRearWindow"

    aput-object v3, v2, v6

    const-string v3, "rightRearWindow"

    aput-object v3, v2, v7

    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    .line 312
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    check-cast v3, Ljava/util/Collection;

    .line 322
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_e
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_10

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 321
    check-cast v8, Ljava/lang/String;

    .line 230
    invoke-static {v0, v8}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_f

    invoke-static {v8}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v8

    goto :goto_9

    :cond_f
    move-object v8, v9

    :goto_9
    if-eqz v8, :cond_e

    .line 321
    invoke-interface {v3, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_8

    .line 325
    :cond_10
    check-cast v3, Ljava/util/List;

    .line 231
    check-cast v3, Ljava/lang/Iterable;

    .line 326
    instance-of v2, v3, Ljava/util/Collection;

    if-eqz v2, :cond_12

    move-object v2, v3

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_12

    :cond_11
    move/from16 v18, v4

    goto :goto_a

    .line 327
    :cond_12
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_13
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_11

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    if-ne v3, v6, :cond_13

    move/from16 v18, v5

    .line 232
    :goto_a
    const-string v2, "skylight"

    invoke-static {v0, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_15

    invoke-static {v2}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    if-nez v2, :cond_14

    goto :goto_b

    :cond_14
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v6, :cond_15

    move/from16 v20, v5

    goto :goto_c

    :cond_15
    :goto_b
    move/from16 v20, v4

    .line 234
    :goto_c
    const-string v2, "chargeState"

    invoke-static {v0, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_17

    invoke-static {v2}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    if-nez v2, :cond_16

    goto :goto_d

    :cond_16
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v5, :cond_17

    move/from16 v23, v5

    goto :goto_e

    :cond_17
    :goto_d
    move/from16 v23, v4

    .line 235
    :goto_e
    const-string v2, "chargeGunConnectStatus"

    invoke-static {v0, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_19

    invoke-static {v2}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    if-nez v2, :cond_18

    goto :goto_f

    :cond_18
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 236
    :cond_19
    :goto_f
    const-string v2, "status"

    invoke-static {v0, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1b

    invoke-static {v2}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    if-nez v2, :cond_1a

    goto :goto_10

    :cond_1a
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v5, :cond_1b

    move/from16 v26, v5

    goto :goto_11

    :cond_1b
    :goto_10
    move/from16 v26, v4

    .line 238
    :goto_11
    const-string v2, "gpsOnlineStatus"

    invoke-static {v0, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1c

    invoke-static {v2}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_12

    :cond_1c
    move-object v2, v9

    .line 239
    :goto_12
    const-string v3, "onlineState"

    invoke-static {v0, v3}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1d

    invoke-static {v3}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_13

    :cond_1d
    move-object v3, v9

    :goto_13
    if-eqz v3, :cond_1f

    .line 242
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-eq v2, v6, :cond_1e

    goto :goto_14

    :cond_1e
    move v15, v4

    goto :goto_15

    :cond_1f
    if-eqz v2, :cond_20

    .line 244
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ltz v3, :cond_20

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v5, :cond_1e

    :cond_20
    :goto_14
    move v15, v5

    .line 248
    :goto_15
    const-string v2, "elecPercent"

    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getBatteryPercent()I

    move-result v3

    invoke-static {v0, v2, v3}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$intOr(Ljava/util/Map;Ljava/lang/String;I)I

    move-result v2

    const/16 v3, 0x64

    invoke-static {v2, v4, v3}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v21

    .line 249
    const-string v2, "evEndurance"

    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getRangeKm()I

    move-result v3

    invoke-static {v0, v2, v3}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$intOr(Ljava/util/Map;Ljava/lang/String;I)I

    move-result v2

    const-string v3, "enduranceMileage"

    invoke-static {v0, v3, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$intOr(Ljava/util/Map;Ljava/lang/String;I)I

    move-result v22

    .line 251
    new-array v1, v1, [Ljava/lang/String;

    const-string v2, "leftFrontTireStatus"

    aput-object v2, v1, v4

    const-string v2, "rightFrontTireStatus"

    aput-object v2, v1, v5

    const-string v2, "leftRearTireStatus"

    aput-object v2, v1, v6

    const-string v2, "rightRearTireStatus"

    aput-object v2, v1, v7

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 329
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    check-cast v2, Ljava/util/Collection;

    .line 339
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_21
    :goto_16
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_23

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 338
    check-cast v3, Ljava/lang/String;

    .line 252
    invoke-static {v0, v3}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_22

    invoke-static {v3}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_17

    :cond_22
    move-object v3, v9

    :goto_17
    if-eqz v3, :cond_21

    .line 338
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_16

    .line 342
    :cond_23
    check-cast v2, Ljava/util/List;

    .line 253
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_26

    check-cast v2, Ljava/lang/Iterable;

    .line 343
    instance-of v1, v2, Ljava/util/Collection;

    if-eqz v1, :cond_24

    move-object v1, v2

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_24

    goto :goto_19

    .line 344
    :cond_24
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_18
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_26

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    if-nez v2, :cond_25

    goto :goto_18

    :cond_25
    move/from16 v34, v4

    goto :goto_1a

    :cond_26
    :goto_19
    move/from16 v34, v5

    .line 255
    :goto_1a
    const-string v1, "gpsLatitude"

    invoke-static {v0, v1}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 256
    const-string v2, "gpsLongitude"

    invoke-static {v0, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 257
    move-object v3, v1

    check-cast v3, Ljava/lang/CharSequence;

    if-eqz v3, :cond_29

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_27

    goto :goto_1b

    :cond_27
    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    if-eqz v3, :cond_29

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_28

    goto :goto_1b

    :cond_28
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, ", "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_1c

    :cond_29
    :goto_1b
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getLocation()Ljava/lang/String;

    move-result-object v3

    :goto_1c
    move-object/from16 v44, v3

    .line 262
    new-instance v3, Lcom/byd/lite/data/DoorState;

    .line 263
    const-string v4, "leftFrontDoor"

    invoke-static {v0, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$door(Ljava/util/Map;Ljava/lang/String;)Z

    move-result v4

    .line 264
    const-string v5, "rightFrontDoor"

    invoke-static {v0, v5}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$door(Ljava/util/Map;Ljava/lang/String;)Z

    move-result v5

    .line 265
    const-string v6, "leftRearDoor"

    invoke-static {v0, v6}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$door(Ljava/util/Map;Ljava/lang/String;)Z

    move-result v6

    .line 266
    const-string v7, "rightRearDoor"

    invoke-static {v0, v7}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$door(Ljava/util/Map;Ljava/lang/String;)Z

    move-result v7

    .line 262
    invoke-direct {v3, v4, v5, v6, v7}, Lcom/byd/lite/data/DoorState;-><init>(ZZZZ)V

    .line 270
    const-string v4, "trunkLid"

    invoke-static {v0, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$door(Ljava/util/Map;Ljava/lang/String;)Z

    move-result v19

    const-wide/16 v4, 0x0

    if-eqz v23, :cond_2b

    .line 274
    const-string v6, "rate"

    invoke-static {v0, v6, v4, v5}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$dblOr(Ljava/util/Map;Ljava/lang/String;D)D

    move-result-wide v6

    cmpg-double v4, v6, v4

    if-gez v4, :cond_2a

    neg-double v4, v6

    goto :goto_1d

    :cond_2a
    move-wide v4, v6

    :cond_2b
    :goto_1d
    move-wide/from16 v24, v4

    .line 276
    const-string v4, "mainSettingTemp"

    invoke-static {v0, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$num(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_2c

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_1e

    :cond_2c
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getAcTempC()D

    move-result-wide v4

    :goto_1e
    move-wide/from16 v27, v4

    .line 277
    const-string v4, "cycleChoice"

    invoke-static {v0, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$num(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_2d

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-int v4, v4

    goto :goto_1f

    :cond_2d
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getCycleMode()I

    move-result v4

    :goto_1f
    move/from16 v29, v4

    .line 278
    const-string v4, "tempInCar"

    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getInsideTempC()D

    move-result-wide v5

    invoke-static {v0, v4, v5, v6}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$dblOr(Ljava/util/Map;Ljava/lang/String;D)D

    move-result-wide v30

    .line 279
    const-string v4, "tempOutCar"

    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getOutsideTempC()D

    move-result-wide v5

    invoke-static {v0, v4, v5, v6}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$dblOr(Ljava/util/Map;Ljava/lang/String;D)D

    move-result-wide v32

    .line 281
    const-string v4, "leftFrontTirepressure"

    invoke-static {v0, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$num(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_2e

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_20

    :cond_2e
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getTireFl()D

    move-result-wide v4

    :goto_20
    move-wide/from16 v35, v4

    .line 282
    const-string v4, "rightFrontTirepressure"

    invoke-static {v0, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$num(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_2f

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_21

    :cond_2f
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getTireFr()D

    move-result-wide v4

    :goto_21
    move-wide/from16 v37, v4

    .line 283
    const-string v4, "leftRearTirepressure"

    invoke-static {v0, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$num(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_30

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_22

    :cond_30
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getTireRl()D

    move-result-wide v4

    :goto_22
    move-wide/from16 v39, v4

    .line 284
    const-string v4, "rightRearTirepressure"

    invoke-static {v0, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$num(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_31

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    goto :goto_23

    :cond_31
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getTireRr()D

    move-result-wide v4

    :goto_23
    move-wide/from16 v41, v4

    .line 285
    const-string v4, "totalMileage"

    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getOdometerKm()I

    move-result v5

    invoke-static {v0, v4, v5}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$intOr(Ljava/util/Map;Ljava/lang/String;I)I

    move-result v43

    if-eqz v1, :cond_32

    .line 287
    invoke-static {v1}, Lkotlin/text/StringsKt;->toDoubleOrNull(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v0

    if-eqz v0, :cond_32

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_24

    :cond_32
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getLat()D

    move-result-wide v0

    :goto_24
    move-wide/from16 v45, v0

    if-eqz v2, :cond_33

    .line 288
    invoke-static {v2}, Lkotlin/text/StringsKt;->toDoubleOrNull(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v0

    if-eqz v0, :cond_33

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_25

    :cond_33
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/VehicleState;->getLon()D

    move-result-wide v0

    :goto_25
    move-wide/from16 v47, v0

    .line 289
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v49

    const/16 v51, 0xf

    const/16 v52, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object/from16 v10, p1

    move-object/from16 v17, v3

    .line 259
    invoke-static/range {v10 .. v52}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v0

    return-object v0
.end method

.method private static final toVehicleState(Lorg/json/JSONObject;Lcom/byd/lite/data/VehicleState;)Lcom/byd/lite/data/VehicleState;
    .locals 0

    .line 293
    invoke-static {p0}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->flatten(Lorg/json/JSONObject;)Ljava/util/Map;

    move-result-object p0

    invoke-static {p0, p1}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState(Ljava/util/Map;Lcom/byd/lite/data/VehicleState;)Lcom/byd/lite/data/VehicleState;

    move-result-object p0

    return-object p0
.end method

.method private static final toVehicleState$dblOr(Ljava/util/Map;Ljava/lang/String;D)D
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "D)D"
        }
    .end annotation

    .line 214
    invoke-static {p0, p1}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$num(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p0

    return-wide p0

    :cond_0
    return-wide p2
.end method

.method private static final toVehicleState$door(Ljava/util/Map;Ljava/lang/String;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .line 215
    invoke-static {p0, p1}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "1"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method private static final toVehicleState$intOr(Ljava/util/Map;Ljava/lang/String;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "I)I"
        }
    .end annotation

    .line 213
    invoke-static {p0, p1}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$num(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p0

    double-to-int p0, p0

    return p0

    :cond_0
    return p2
.end method

.method private static final toVehicleState$num(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Double;"
        }
    .end annotation

    .line 208
    invoke-static {p0, p1}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/4 p1, 0x0

    if-eqz p0, :cond_1

    invoke-static {p0}, Lkotlin/text/StringsKt;->toDoubleOrNull(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    const-wide v2, -0x3f70c80000000000L    # -999.0

    cmpg-double p0, v0, v2

    if-lez p0, :cond_1

    const-wide v2, -0x3f9fe00000000000L    # -129.0

    cmpg-double p0, v0, v2

    if-nez p0, :cond_0

    goto :goto_0

    .line 210
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    return-object p1
.end method

.method private static final toVehicleState$raw(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 201
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    const/4 p1, 0x0

    if-nez p0, :cond_0

    return-object p1

    .line 202
    :cond_0
    sget-object v0, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-object p1

    .line 203
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    check-cast p0, Ljava/lang/CharSequence;

    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, p0

    :goto_0
    check-cast p1, Ljava/lang/String;

    return-object p1
.end method
