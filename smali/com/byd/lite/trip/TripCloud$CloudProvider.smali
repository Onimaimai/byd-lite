.class final Lcom/byd/lite/trip/TripCloud$CloudProvider;
.super Ljava/lang/Object;
.source "TripCloud.kt"

# interfaces
.implements Lcom/byd/lite/trip/RecentTripProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/byd/lite/trip/TripCloud;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "CloudProvider"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTripCloud.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TripCloud.kt\ncom/byd/lite/trip/TripCloud$CloudProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,279:1\n1557#2:280\n1628#2,3:281\n1053#2:284\n1971#2,14:285\n1782#2,4:300\n1#3:299\n*S KotlinDebug\n*F\n+ 1 TripCloud.kt\ncom/byd/lite/trip/TripCloud$CloudProvider\n*L\n185#1:280\n185#1:281,3\n188#1:284\n195#1:285,14\n232#1:300,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0008\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000"
    }
    d2 = {
        "Lcom/byd/lite/trip/TripCloud$CloudProvider;",
        "Lcom/byd/lite/trip/RecentTripProvider;",
        "session",
        "",
        "<init>",
        "(Ljava/lang/String;)V",
        "loadLatest",
        "Lcom/byd/lite/trip/RecentTrip;",
        "context",
        "Landroid/content/Context;",
        "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "loadRoute",
        "",
        "Lcom/byd/lite/trip/RoutePoint;",
        "tripId",
        "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final session:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    const-string v0, "session"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/trip/TripCloud$CloudProvider;->session:Ljava/lang/String;

    return-void
.end method

.method private static final loadRoute$point(Lorg/json/JSONArray;I)Lcom/byd/lite/trip/RoutePoint;
    .registers 9

    .line 228
    invoke-virtual {p0, p1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object p0

    const/4 p1, 0x0

    if-nez p0, :cond_8

    return-object p1

    .line 229
    :cond_8
    const-string v0, "lat"

    const-wide/high16 v1, 0x7ff8000000000000L    # Double.NaN

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v3

    const-string v0, "lng"

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v0

    .line 230
    invoke-static {v3, v4}, Ljava/lang/Double;->isInfinite(D)Z

    move-result p0

    if-nez p0, :cond_63

    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    move-result p0

    if-nez p0, :cond_63

    invoke-static {v0, v1}, Ljava/lang/Double;->isInfinite(D)Z

    move-result p0

    if-nez p0, :cond_63

    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    move-result p0

    if-nez p0, :cond_63

    const-wide v5, -0x3fa9800000000000L    # -90.0

    cmpg-double p0, v5, v3

    if-gtz p0, :cond_63

    const-wide v5, 0x4056800000000000L    # 90.0

    cmpg-double p0, v3, v5

    if-gtz p0, :cond_63

    const-wide v5, -0x3f99800000000000L    # -180.0

    cmpg-double p0, v5, v0

    if-gtz p0, :cond_63

    const-wide v5, 0x4066800000000000L    # 180.0

    cmpg-double p0, v0, v5

    if-gtz p0, :cond_63

    const-wide/16 v5, 0x0

    cmpg-double p0, v3, v5

    if-nez p0, :cond_5d

    cmpg-double p0, v0, v5

    if-nez p0, :cond_5d

    goto :goto_63

    :cond_5d
    new-instance p0, Lcom/byd/lite/trip/RoutePoint;

    invoke-direct {p0, v3, v4, v0, v1}, Lcom/byd/lite/trip/RoutePoint;-><init>(DD)V

    return-object p0

    :cond_63
    :goto_63
    return-object p1
.end method


# virtual methods
.method public loadLatest(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 50
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/trip/RecentTrip;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    .line 176
    const-string v2, "point_count"

    const-string v0, "max_speed"

    sget-object v3, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    const-string v4, "/api/trips?limit=3&offset=0"

    # invokes: Lcom/byd/lite/trip/TripCloud;->connection(Ljava/lang/String;)Ljava/net/HttpURLConnection;
    invoke-static {v3, v4}, Lcom/byd/lite/trip/TripCloud;->access$connection(Lcom/byd/lite/trip/TripCloud;Ljava/lang/String;)Ljava/net/HttpURLConnection;

    move-result-object v3

    .line 178
    :try_start_e
    const-string v4, "GET"

    invoke-virtual {v3, v4}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 179
    const-string v4, "Cookie"

    iget-object v5, v1, Lcom/byd/lite/trip/TripCloud$CloudProvider;->session:Ljava/lang/String;

    invoke-virtual {v3, v4, v5}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 180
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v4

    const/16 v5, 0x191

    if-eq v4, v5, :cond_3ab

    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v4

    const/16 v5, 0x193

    if-eq v4, v5, :cond_3ab

    .line 181
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v4

    const/16 v5, 0xc8

    if-gt v5, v4, :cond_3a3

    const/16 v5, 0x12c

    if-ge v4, v5, :cond_3a3

    .line 182
    new-instance v4, Lorg/json/JSONObject;

    sget-object v5, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    # invokes: Lcom/byd/lite/trip/TripCloud;->body(Ljava/net/HttpURLConnection;)Ljava/lang/String;
    invoke-static {v5, v3}, Lcom/byd/lite/trip/TripCloud;->access$body(Lcom/byd/lite/trip/TripCloud;Ljava/net/HttpURLConnection;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v5, "trips"

    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v4

    .line 183
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v5
    :try_end_4b
    .catchall {:try_start_e .. :try_end_4b} :catchall_3b1

    const/4 v6, 0x0

    if-nez v5, :cond_52

    .line 215
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object v6

    .line 185
    :cond_52
    :try_start_52
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v5

    const/4 v7, 0x0

    invoke-static {v7, v5}, Lkotlin/ranges/RangesKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .line 280
    new-instance v8, Ljava/util/ArrayList;

    const/16 v9, 0xa

    invoke-static {v5, v9}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v8, Ljava/util/Collection;

    .line 281
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_6e
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_83

    move-object v9, v5

    check-cast v9, Lkotlin/collections/IntIterator;

    invoke-virtual {v9}, Lkotlin/collections/IntIterator;->nextInt()I

    move-result v9

    .line 185
    invoke-virtual {v4, v9}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v9

    .line 282
    invoke-interface {v8, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_6e

    .line 283
    :cond_83
    check-cast v8, Ljava/util/List;

    .line 188
    move-object v4, v8

    check-cast v4, Ljava/lang/Iterable;

    .line 284
    new-instance v5, Lcom/byd/lite/trip/TripCloud$CloudProvider$loadLatest$$inlined$sortedBy$1;

    invoke-direct {v5}, Lcom/byd/lite/trip/TripCloud$CloudProvider$loadLatest$$inlined$sortedBy$1;-><init>()V

    check-cast v5, Ljava/util/Comparator;

    invoke-static {v4, v5}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v4

    .line 188
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_97
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5
    :try_end_9b
    .catchall {:try_start_52 .. :try_end_9b} :catchall_3b1

    const-string v11, "optString(...)"

    const-string v12, "vin"

    const-wide/high16 v13, 0x7ff8000000000000L    # Double.NaN

    const-string v15, "distance_m"

    const-string v7, ""

    const-wide v16, 0x408f400000000000L    # 1000.0

    const-string v9, "end_at"

    const-string v10, "start_at"

    if-eqz v5, :cond_100

    :try_start_b0
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lorg/json/JSONObject;

    .line 189
    invoke-virtual {v5, v12, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/CharSequence;

    invoke-static {v7}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v19

    .line 190
    sget-object v7, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v10

    # invokes: Lcom/byd/lite/trip/TripCloud;->parseTime(Ljava/lang/Object;)Ljava/lang/Long;
    invoke-static {v7, v10}, Lcom/byd/lite/trip/TripCloud;->access$parseTime(Lcom/byd/lite/trip/TripCloud;Ljava/lang/Object;)Ljava/lang/Long;

    move-result-object v7

    sget-object v10, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v9

    # invokes: Lcom/byd/lite/trip/TripCloud;->parseTime(Ljava/lang/Object;)Ljava/lang/Long;
    invoke-static {v10, v9}, Lcom/byd/lite/trip/TripCloud;->access$parseTime(Lcom/byd/lite/trip/TripCloud;Ljava/lang/Object;)Ljava/lang/Long;

    move-result-object v9

    .line 191
    invoke-virtual {v5, v15, v13, v14}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v10

    div-double v24, v10, v16

    if-eqz v7, :cond_fe

    if-eqz v9, :cond_fe

    .line 192
    invoke-static/range {v24 .. v25}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v5

    if-nez v5, :cond_fe

    invoke-static/range {v24 .. v25}, Ljava/lang/Double;->isNaN(D)Z

    move-result v5

    if-nez v5, :cond_fe

    .line 193
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    move-result-wide v20

    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    move-result-wide v22

    move-object/from16 v18, p1

    invoke-static/range {v18 .. v25}, Lcom/byd/lite/range/RangeDisplay;->trip(Landroid/content/Context;Ljava/lang/String;JJD)V

    :cond_fe
    const/4 v7, 0x0

    goto :goto_97

    .line 195
    :cond_100
    check-cast v8, Ljava/lang/Iterable;

    .line 285
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    .line 286
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_110

    move-object v5, v6

    move-object/from16 v18, v5

    goto :goto_15e

    .line 287
    :cond_110
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .line 288
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-nez v8, :cond_11d

    move-object/from16 v18, v6

    goto :goto_15e

    .line 289
    :cond_11d
    move-object v8, v5

    check-cast v8, Lorg/json/JSONObject;

    move-object/from16 v18, v6

    .line 195
    sget-object v6, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-virtual {v8, v10}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v8

    # invokes: Lcom/byd/lite/trip/TripCloud;->parseTime(Ljava/lang/Object;)Ljava/lang/Long;
    invoke-static {v6, v8}, Lcom/byd/lite/trip/TripCloud;->access$parseTime(Lcom/byd/lite/trip/TripCloud;Ljava/lang/Object;)Ljava/lang/Long;

    move-result-object v6

    const-wide/high16 v19, -0x8000000000000000L

    if-eqz v6, :cond_135

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v21

    goto :goto_137

    :cond_135
    move-wide/from16 v21, v19

    .line 291
    :goto_137
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 292
    move-object v8, v6

    check-cast v8, Lorg/json/JSONObject;

    .line 195
    sget-object v13, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-virtual {v8, v10}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v8

    # invokes: Lcom/byd/lite/trip/TripCloud;->parseTime(Ljava/lang/Object;)Ljava/lang/Long;
    invoke-static {v13, v8}, Lcom/byd/lite/trip/TripCloud;->access$parseTime(Lcom/byd/lite/trip/TripCloud;Ljava/lang/Object;)Ljava/lang/Long;

    move-result-object v8

    if-eqz v8, :cond_14f

    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    goto :goto_151

    :cond_14f
    move-wide/from16 v13, v19

    :goto_151
    cmp-long v8, v21, v13

    if-gez v8, :cond_158

    move-object v5, v6

    move-wide/from16 v21, v13

    .line 297
    :cond_158
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-nez v6, :cond_39d

    .line 195
    :goto_15e
    check-cast v5, Lorg/json/JSONObject;
    :try_end_160
    .catchall {:try_start_b0 .. :try_end_160} :catchall_3b1

    if-nez v5, :cond_166

    .line 215
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object v18

    .line 196
    :cond_166
    :try_start_166
    sget-object v4, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    # invokes: Lcom/byd/lite/trip/TripCloud;->parseTime(Ljava/lang/Object;)Ljava/lang/Long;
    invoke-static {v4, v6}, Lcom/byd/lite/trip/TripCloud;->access$parseTime(Lcom/byd/lite/trip/TripCloud;Ljava/lang/Object;)Ljava/lang/Long;

    move-result-object v26

    sget-object v4, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    # invokes: Lcom/byd/lite/trip/TripCloud;->parseTime(Ljava/lang/Object;)Ljava/lang/Long;
    invoke-static {v4, v6}, Lcom/byd/lite/trip/TripCloud;->access$parseTime(Lcom/byd/lite/trip/TripCloud;Ljava/lang/Object;)Ljava/lang/Long;

    move-result-object v27

    .line 197
    invoke-virtual {v5, v15}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_185

    move-object/from16 v4, v18

    const-wide/16 v19, 0x0

    goto :goto_1ab

    :cond_185
    const-wide/high16 v13, 0x7ff8000000000000L    # Double.NaN

    const-wide/16 v19, 0x0

    invoke-virtual {v5, v15, v13, v14}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v21

    invoke-static/range {v21 .. v22}, Lkotlin/coroutines/jvm/internal/Boxing;->boxDouble(D)Ljava/lang/Double;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v6

    if-nez v6, :cond_1a9

    invoke-static {v13, v14}, Ljava/lang/Double;->isNaN(D)Z

    move-result v6

    if-nez v6, :cond_1a9

    cmpl-double v6, v13, v19

    if-ltz v6, :cond_1a9

    goto :goto_1ab

    :cond_1a9
    move-object/from16 v4, v18

    :goto_1ab
    if-eqz v26, :cond_1e5

    if-eqz v27, :cond_1e5

    .line 198
    invoke-virtual/range {v27 .. v27}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    invoke-virtual/range {v26 .. v26}, Ljava/lang/Long;->longValue()J

    move-result-wide v21

    cmp-long v6, v13, v21

    if-ltz v6, :cond_1e5

    invoke-virtual/range {v27 .. v27}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    invoke-virtual/range {v26 .. v26}, Ljava/lang/Long;->longValue()J

    move-result-wide v21

    sub-long v13, v13, v21

    const-wide/32 v21, 0xea60

    div-long v13, v13, v21

    const-wide/32 v28, 0x7fffffff

    cmp-long v6, v13, v28

    if-gtz v6, :cond_1e5

    invoke-virtual/range {v27 .. v27}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    invoke-virtual/range {v26 .. v26}, Ljava/lang/Long;->longValue()J

    move-result-wide v28

    sub-long v13, v13, v28

    div-long v13, v13, v21

    long-to-int v6, v13

    invoke-static {v6}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v6

    move-object/from16 v29, v6

    goto :goto_1e7

    :cond_1e5
    move-object/from16 v29, v18

    .line 199
    :goto_1e7
    invoke-virtual {v5, v12, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/CharSequence;

    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    move-object v8, v6

    check-cast v8, Ljava/lang/CharSequence;

    new-instance v10, Lkotlin/text/Regex;

    const-string v11, "[A-HJ-NPR-Z0-9]{17}"

    invoke-direct {v10, v11}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v8}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_20b

    move-object/from16 v31, v6

    goto :goto_20d

    :cond_20b
    move-object/from16 v31, v18

    :goto_20d
    if-eqz v4, :cond_21c

    .line 200
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v10

    div-double v10, v10, v16

    invoke-static {v10, v11}, Lkotlin/coroutines/jvm/internal/Boxing;->boxDouble(D)Ljava/lang/Double;

    move-result-object v4

    move-object/from16 v28, v4

    goto :goto_21e

    :cond_21c
    move-object/from16 v28, v18

    .line 201
    :goto_21e
    invoke-virtual {v5, v0}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_227

    :cond_224
    move-object/from16 v42, v18

    goto :goto_24a

    :cond_227
    const-wide/high16 v13, 0x7ff8000000000000L    # Double.NaN

    invoke-virtual {v5, v0, v13, v14}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v10

    invoke-static {v10, v11}, Lkotlin/coroutines/jvm/internal/Boxing;->boxDouble(D)Ljava/lang/Double;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v10

    invoke-static {v10, v11}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v4

    if-nez v4, :cond_224

    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    move-result v4

    if-nez v4, :cond_224

    cmpl-double v4, v10, v19

    if-ltz v4, :cond_224

    move-object/from16 v42, v0

    :goto_24a
    if-eqz v31, :cond_2a4

    if-eqz v26, :cond_2a4

    if-eqz v27, :cond_2a4

    .line 202
    invoke-virtual/range {v27 .. v27}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    invoke-virtual/range {v26 .. v26}, Ljava/lang/Long;->longValue()J

    move-result-wide v12

    cmp-long v0, v10, v12

    if-lez v0, :cond_2a4

    invoke-virtual/range {v27 .. v27}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12
    :try_end_264
    .catchall {:try_start_166 .. :try_end_264} :catchall_3b1

    cmp-long v0, v10, v12

    if-gtz v0, :cond_2a4

    if-eqz v28, :cond_2a4

    .line 203
    :try_start_26a
    new-instance v0, Lcom/byd/lite/trip/BatteryHistory;

    move-object/from16 v6, p1

    invoke-direct {v0, v6}, Lcom/byd/lite/trip/BatteryHistory;-><init>(Landroid/content/Context;)V

    move-object v4, v0

    check-cast v4, Ljava/lang/AutoCloseable;
    :try_end_274
    .catch Ljava/lang/Exception; {:try_start_26a .. :try_end_274} :catch_29c
    .catchall {:try_start_26a .. :try_end_274} :catchall_3b1

    :try_start_274
    move-object/from16 v30, v4

    check-cast v30, Lcom/byd/lite/trip/BatteryHistory;

    invoke-virtual/range {v26 .. v26}, Ljava/lang/Long;->longValue()J

    move-result-wide v32

    invoke-virtual/range {v27 .. v27}, Ljava/lang/Long;->longValue()J

    move-result-wide v34

    invoke-virtual/range {v28 .. v28}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v36

    invoke-virtual/range {v30 .. v37}, Lcom/byd/lite/trip/BatteryHistory;->estimate(Ljava/lang/String;JJD)Lcom/byd/lite/trip/RangeEstimator$Result;

    move-result-object v0
    :try_end_288
    .catchall {:try_start_274 .. :try_end_288} :catchall_290

    move-object/from16 v6, v31

    move-object/from16 v8, v18

    :try_start_28c
    invoke-static {v4, v8}, Lkotlin/jdk7/AutoCloseableKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_28f
    .catch Ljava/lang/Exception; {:try_start_28c .. :try_end_28f} :catch_2a0
    .catchall {:try_start_28c .. :try_end_28f} :catchall_3b1

    goto :goto_2a1

    :catchall_290
    move-exception v0

    move-object/from16 v8, v18

    move-object/from16 v6, v31

    move-object v10, v0

    :try_start_296
    throw v10
    :try_end_297
    .catchall {:try_start_296 .. :try_end_297} :catchall_297

    :catchall_297
    move-exception v0

    :try_start_298
    invoke-static {v4, v10}, Lkotlin/jdk7/AutoCloseableKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0
    :try_end_29c
    .catch Ljava/lang/Exception; {:try_start_298 .. :try_end_29c} :catch_2a0
    .catchall {:try_start_298 .. :try_end_29c} :catchall_3b1

    :catch_29c
    move-object/from16 v8, v18

    move-object/from16 v6, v31

    :catch_2a0
    move-object v0, v8

    :goto_2a1
    move-object/from16 v36, v0

    goto :goto_2aa

    :cond_2a4
    move-object/from16 v8, v18

    move-object/from16 v6, v31

    move-object/from16 v36, v8

    :goto_2aa
    if-eqz v6, :cond_2c2

    .line 205
    :try_start_2ac
    invoke-static {v6}, Lcom/byd/lite/range/RangeDisplay;->avgFor(Ljava/lang/String;)D

    move-result-wide v10

    invoke-static {v10, v11}, Lkotlin/coroutines/jvm/internal/Boxing;->boxDouble(D)Ljava/lang/Double;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v10

    cmpl-double v4, v10, v19

    if-lez v4, :cond_2c2

    move-object/from16 v37, v0

    goto :goto_2c4

    :cond_2c2
    move-object/from16 v37, v8

    :goto_2c4
    if-eqz v6, :cond_2dc

    .line 206
    invoke-static {v6}, Lcom/byd/lite/range/RangeDisplay;->remainingFor(Ljava/lang/String;)D

    move-result-wide v10

    invoke-static {v10, v11}, Lkotlin/coroutines/jvm/internal/Boxing;->boxDouble(D)Ljava/lang/Double;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v10

    cmpl-double v4, v10, v19

    if-lez v4, :cond_2dc

    move-object/from16 v38, v0

    goto :goto_2de

    :cond_2dc
    move-object/from16 v38, v8

    :goto_2de
    if-eqz v6, :cond_2f4

    .line 207
    invoke-static {v6}, Lcom/byd/lite/range/RangeDisplay;->socFor(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    if-ltz v4, :cond_2f4

    move-object/from16 v39, v0

    goto :goto_2f6

    :cond_2f4
    move-object/from16 v39, v8

    .line 208
    :goto_2f6
    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2ff

    :cond_2fc
    move-object/from16 v43, v8

    goto :goto_313

    :cond_2ff
    const/4 v0, -0x1

    invoke-virtual {v5, v2, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    if-ltz v2, :cond_2fc

    move-object/from16 v43, v0

    :goto_313
    if-eqz v6, :cond_338

    .line 211
    sget-object v0, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    iget-object v1, v1, Lcom/byd/lite/trip/TripCloud$CloudProvider;->session:Ljava/lang/String;

    # invokes: Lcom/byd/lite/trip/TripCloud;->vehicleName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    invoke-static {v0, v1, v6}, Lcom/byd/lite/trip/TripCloud;->access$vehicleName(Lcom/byd/lite/trip/TripCloud;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_335

    const/4 v0, 0x6

    invoke-static {v6, v0}, Lkotlin/text/StringsKt;->takeLast(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "\u2026"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_335
    move-object/from16 v33, v0

    goto :goto_33a

    :cond_338
    move-object/from16 v33, v8

    .line 212
    :goto_33a
    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_34a

    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_34a

    const/4 v0, 0x1

    move/from16 v40, v0

    goto :goto_34c

    :cond_34a
    const/16 v40, 0x0

    .line 213
    :goto_34c
    const-string v0, "end_reason"

    invoke-virtual {v5, v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_361

    move-object/from16 v41, v0

    goto :goto_363

    :cond_361
    move-object/from16 v41, v8

    .line 214
    :goto_363
    const-string v0, "id"

    invoke-virtual {v5, v0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_384

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_384

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    new-instance v2, Lkotlin/text/Regex;

    const-string v4, "[0-9]{1,19}"

    invoke-direct {v2, v4}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_384

    move-object/from16 v44, v0

    goto :goto_386

    :cond_384
    move-object/from16 v44, v8

    .line 209
    :goto_386
    new-instance v25, Lcom/byd/lite/trip/RecentTrip;

    const/16 v45, 0x270

    const/16 v46, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v35, 0x0

    move-object/from16 v34, v6

    invoke-direct/range {v25 .. v46}, Lcom/byd/lite/trip/RecentTrip;-><init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_399
    .catchall {:try_start_2ac .. :try_end_399} :catchall_3b1

    .line 215
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object v25

    :cond_39d
    move-object/from16 v6, p1

    const-wide/high16 v13, 0x7ff8000000000000L    # Double.NaN

    goto/16 :goto_137

    .line 181
    :cond_3a3
    :try_start_3a3
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "trip query failed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 180
    :cond_3ab
    new-instance v0, Lcom/byd/lite/trip/TripCloud$AuthExpired;

    invoke-direct {v0}, Lcom/byd/lite/trip/TripCloud$AuthExpired;-><init>()V

    throw v0
    :try_end_3b1
    .catchall {:try_start_3a3 .. :try_end_3b1} :catchall_3b1

    :catchall_3b1
    move-exception v0

    .line 209
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    throw v0
.end method

.method public loadRoute(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/byd/lite/trip/RoutePoint;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 218
    move-object p1, p2

    check-cast p1, Ljava/lang/CharSequence;

    new-instance p3, Lkotlin/text/Regex;

    const-string v0, "[0-9]{1,19}"

    invoke-direct {p3, v0}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_f5

    .line 219
    sget-object p1, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "/api/trips/"

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    # invokes: Lcom/byd/lite/trip/TripCloud;->connection(Ljava/lang/String;)Ljava/net/HttpURLConnection;
    invoke-static {p1, p2}, Lcom/byd/lite/trip/TripCloud;->access$connection(Lcom/byd/lite/trip/TripCloud;Ljava/lang/String;)Ljava/net/HttpURLConnection;

    move-result-object p1

    .line 221
    :try_start_24
    const-string p2, "GET"

    invoke-virtual {p1, p2}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 222
    const-string p2, "Cookie"

    iget-object p0, p0, Lcom/byd/lite/trip/TripCloud$CloudProvider;->session:Ljava/lang/String;

    invoke-virtual {p1, p2, p0}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 223
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result p0

    const/16 p2, 0x191

    if-eq p0, p2, :cond_ea

    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result p0

    const/16 p2, 0x193

    if-eq p0, p2, :cond_ea

    .line 224
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result p0

    const/16 p2, 0xc8

    if-gt p2, p0, :cond_e2

    const/16 p2, 0x12c

    if-ge p0, p2, :cond_e2

    .line 225
    new-instance p0, Lorg/json/JSONObject;

    sget-object p2, Lcom/byd/lite/trip/TripCloud;->INSTANCE:Lcom/byd/lite/trip/TripCloud;

    # invokes: Lcom/byd/lite/trip/TripCloud;->body(Ljava/net/HttpURLConnection;)Ljava/lang/String;
    invoke-static {p2, p1}, Lcom/byd/lite/trip/TripCloud;->access$body(Lcom/byd/lite/trip/TripCloud;Ljava/net/HttpURLConnection;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p2, "points"

    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p0

    .line 232
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    move-result p2

    const/4 p3, 0x0

    invoke-static {p3, p2}, Lkotlin/ranges/RangesKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    .line 300
    instance-of v0, p2, Ljava/util/Collection;

    if-eqz v0, :cond_77

    move-object v0, p2

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_77

    move v0, p3

    goto :goto_97

    .line 302
    :cond_77
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    move v0, p3

    :cond_7c
    :goto_7c
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_97

    move-object v1, p2

    check-cast v1, Lkotlin/collections/IntIterator;

    invoke-virtual {v1}, Lkotlin/collections/IntIterator;->nextInt()I

    move-result v1

    .line 232
    invoke-static {p0, v1}, Lcom/byd/lite/trip/TripCloud$CloudProvider;->loadRoute$point(Lorg/json/JSONArray;I)Lcom/byd/lite/trip/RoutePoint;

    move-result-object v1

    if-eqz v1, :cond_7c

    add-int/lit8 v0, v0, 0x1

    if-gez v0, :cond_7c

    .line 302
    invoke-static {}, Lkotlin/collections/CollectionsKt;->throwCountOverflow()V

    goto :goto_7c

    :cond_97
    :goto_97
    const/16 p2, 0x3e8

    .line 233
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    if-nez p2, :cond_a7

    .line 234
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object p0
    :try_end_a3
    .catchall {:try_start_24 .. :try_end_a3} :catchall_f0

    .line 244
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object p0

    .line 235
    :cond_a7
    :try_start_a7
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 237
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    move-result v2

    move v3, p3

    move v4, v3

    :goto_b2
    if-ge v3, v2, :cond_de

    .line 238
    invoke-static {p0, v3}, Lcom/byd/lite/trip/TripCloud$CloudProvider;->loadRoute$point(Lorg/json/JSONArray;I)Lcom/byd/lite/trip/RoutePoint;

    move-result-object v5

    if-nez v5, :cond_bb

    goto :goto_db

    :cond_bb
    const/4 v6, 0x1

    if-ne p2, v6, :cond_c0

    move v6, p3

    goto :goto_ce

    .line 239
    :cond_c0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v7

    int-to-long v7, v7

    add-int/lit8 v6, v0, -0x1

    int-to-long v9, v6

    mul-long/2addr v7, v9

    add-int/lit8 v6, p2, -0x1

    int-to-long v9, v6

    div-long/2addr v7, v9

    long-to-int v6, v7

    .line 240
    :goto_ce
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-ge v7, p2, :cond_d9

    if-ne v4, v6, :cond_d9

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_d9
    .catchall {:try_start_a7 .. :try_end_d9} :catchall_f0

    :cond_d9
    add-int/lit8 v4, v4, 0x1

    :goto_db
    add-int/lit8 v3, v3, 0x1

    goto :goto_b2

    .line 244
    :cond_de
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object v1

    .line 224
    :cond_e2
    :try_start_e2
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p2, "route query failed"

    invoke-direct {p0, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 223
    :cond_ea
    new-instance p0, Lcom/byd/lite/trip/TripCloud$AuthExpired;

    invoke-direct {p0}, Lcom/byd/lite/trip/TripCloud$AuthExpired;-><init>()V

    throw p0
    :try_end_f0
    .catchall {:try_start_e2 .. :try_end_f0} :catchall_f0

    :catchall_f0
    move-exception p0

    .line 243
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->disconnect()V

    throw p0

    .line 218
    :cond_f5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Failed requirement."

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
