.class public final Lcom/byd/lite/trip/BatteryHistory;
.super Landroid/database/sqlite/SQLiteOpenHelper;
.source "BatteryHistory.java"


# static fields
.field private static final DB:Ljava/lang/String; = "trip_battery_history.db"


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 5

    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    const-string v2, "trip_battery_history.db"

    invoke-direct {p0, p1, v2, v0, v1}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    return-void
.end method


# virtual methods
.method public estimate(Ljava/lang/String;JJD)Lcom/byd/lite/trip/RangeEstimator$Result;
    .registers 18

    if-eqz p1, :cond_85

    .line 50
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x11

    if-ne v0, v1, :cond_85

    const-wide/16 v0, 0x0

    cmp-long v2, p2, v0

    if-lez v2, :cond_85

    cmp-long v2, p4, p2

    if-gtz v2, :cond_16

    goto/16 :goto_85

    .line 51
    :cond_16
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 52
    invoke-virtual {p0}, Lcom/byd/lite/trip/BatteryHistory;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object p0

    const-wide/32 v2, 0x493e0

    sub-long v4, p2, v2

    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v0

    add-long/2addr v2, p4

    invoke-static {v2, v3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v1

    filled-new-array {p1, v0, v1}, [Ljava/lang/String;

    move-result-object p1

    const-string v0, "SELECT t,soc,charging,trusted FROM samples WHERE vin=? AND t>=? AND t<=? ORDER BY t"

    invoke-virtual {p0, v0, p1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p0

    .line 53
    :goto_3b
    :try_start_3b
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    move-result p1

    if-eqz p1, :cond_69

    new-instance v0, Lcom/byd/lite/trip/RangeEstimator$Sample;

    const/4 p1, 0x0

    invoke-interface {p0, p1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v1

    const/4 v3, 0x1

    move v4, v3

    invoke-interface {p0, v4}, Landroid/database/Cursor;->getInt(I)I

    move-result v3

    const/4 v5, 0x2

    invoke-interface {p0, v5}, Landroid/database/Cursor;->getInt(I)I

    move-result v5

    if-eqz v5, :cond_57

    move v5, v4

    goto :goto_59

    :cond_57
    move v5, v4

    move v4, p1

    :goto_59
    const/4 v6, 0x3

    invoke-interface {p0, v6}, Landroid/database/Cursor;->getInt(I)I

    move-result v6

    if-eqz v6, :cond_61

    goto :goto_62

    :cond_61
    move v5, p1

    :goto_62
    invoke-direct/range {v0 .. v5}, Lcom/byd/lite/trip/RangeEstimator$Sample;-><init>(JIZZ)V

    invoke-interface {v9, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_68
    .catchall {:try_start_3b .. :try_end_68} :catchall_77

    goto :goto_3b

    :cond_69
    if-eqz p0, :cond_6e

    .line 54
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    :cond_6e
    move-wide v3, p2

    move-wide v5, p4

    move-wide/from16 v7, p6

    .line 55
    invoke-static/range {v3 .. v9}, Lcom/byd/lite/trip/RangeEstimator;->estimate(JJDLjava/util/List;)Lcom/byd/lite/trip/RangeEstimator$Result;

    move-result-object p0

    return-object p0

    :catchall_77
    move-exception v0

    move-object p1, v0

    if-eqz p0, :cond_84

    .line 52
    :try_start_7b
    invoke-interface {p0}, Landroid/database/Cursor;->close()V
    :try_end_7e
    .catchall {:try_start_7b .. :try_end_7e} :catchall_7f

    goto :goto_84

    :catchall_7f
    move-exception v0

    move-object p0, v0

    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_84
    :goto_84
    throw p1

    :cond_85
    :goto_85
    const/4 p0, 0x0

    return-object p0
.end method

.method public onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .registers 2

    .line 15
    const-string p0, "CREATE TABLE samples (vin TEXT NOT NULL, t INTEGER NOT NULL, soc INTEGER NOT NULL, charging INTEGER NOT NULL, trusted INTEGER NOT NULL, PRIMARY KEY(vin,t))"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    return-void
.end method

.method public onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .registers 4

    return-void
.end method

.method public recentCurve(Ljava/lang/String;)Ljava/lang/String;
    .registers 21

    move-object/from16 v0, p1

    if-eqz v0, :cond_f9

    .line 33
    const-string v2, "[A-HJ-NPR-Z0-9]{17}"

    invoke-virtual {v0, v2}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_e

    goto/16 :goto_f9

    .line 34
    :cond_e
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    invoke-virtual/range {p0 .. p0}, Lcom/byd/lite/trip/BatteryHistory;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v3

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    const-wide/32 v6, 0xa4cb800

    sub-long/2addr v4, v6

    invoke-static {v4, v5}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v4

    filled-new-array {v0, v4}, [Ljava/lang/String;

    move-result-object v0

    const-string v4, "SELECT t,soc FROM (SELECT t,soc FROM samples WHERE vin=? AND trusted=1 AND t>=? ORDER BY t DESC LIMIT 36) ORDER BY t"

    invoke-virtual {v3, v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v3

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, -0x1

    move v8, v4

    move-wide v10, v5

    move-wide v12, v10

    move-wide v14, v12

    const/16 v9, 0x65

    .line 36
    :cond_37
    :goto_37
    :try_start_37
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    move-result v16

    if-eqz v16, :cond_87

    .line 37
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v16

    const/16 p0, 0x65

    const/4 v0, 0x1

    invoke-interface {v3, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    const/16 v18, 0x0

    if-ltz v0, :cond_37

    const/16 v1, 0x64

    if-le v0, v1, :cond_51

    goto :goto_37

    :cond_51
    if-nez v8, :cond_55

    move-wide/from16 v10, v16

    :cond_55
    cmp-long v1, v14, v5

    if-eqz v1, :cond_67

    sub-long v12, v16, v14

    const-wide/32 v14, 0xdbba0

    cmp-long v1, v12, v14

    if-lez v1, :cond_67

    const/16 v1, 0x20

    .line 40
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    :cond_67
    const-string v1, "\u2581\u2582\u2583\u2584\u2585\u2586\u2587\u2588"

    mul-int/lit8 v12, v0, 0x8

    div-int/lit8 v12, v12, 0x65

    const/4 v13, 0x7

    invoke-static {v13, v12}, Ljava/lang/Math;->min(II)I

    move-result v12

    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    move-result v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 42
    invoke-static {v9, v0}, Ljava/lang/Math;->min(II)I

    move-result v9

    invoke-static {v7, v0}, Ljava/lang/Math;->max(II)I

    move-result v7
    :try_end_81
    .catchall {:try_start_37 .. :try_end_81} :catchall_ec

    add-int/lit8 v8, v8, 0x1

    move-wide/from16 v12, v16

    move-wide v14, v12

    goto :goto_37

    :cond_87
    const/16 v18, 0x0

    if-eqz v3, :cond_8e

    .line 44
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    :cond_8e
    if-nez v8, :cond_91

    return-object v18

    .line 46
    :cond_91
    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "MM-dd HH:mm"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v3

    invoke-direct {v0, v1, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/util/Date;

    invoke-direct {v2, v10, v11}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v0, v2}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/util/Date;

    invoke-direct {v3, v12, v13}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v0, v3}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "  "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "\u2013"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "%\n"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " \u81f3 "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\uff08"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "\u6b21\u4e91\u7aef\u8fd4\u56de\uff1b\u7a7a\u683c\u8868\u793a\u95f4\u9694\u8d85\u8fc715\u5206\u949f\uff09"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :catchall_ec
    move-exception v0

    move-object v1, v0

    if-eqz v3, :cond_f8

    .line 35
    :try_start_f0
    invoke-interface {v3}, Landroid/database/Cursor;->close()V
    :try_end_f3
    .catchall {:try_start_f0 .. :try_end_f3} :catchall_f4

    goto :goto_f8

    :catchall_f4
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_f8
    :goto_f8
    throw v1

    :cond_f9
    :goto_f9
    const/16 v18, 0x0

    return-object v18
.end method

.method public recordCloudObservation(Ljava/lang/String;JIZZ)V
    .registers 9

    if-eqz p1, :cond_4b

    .line 26
    const-string v0, "[A-HJ-NPR-Z0-9]{17}"

    invoke-virtual {p1, v0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4b

    const-wide/16 v0, 0x0

    cmp-long v0, p2, v0

    if-lez v0, :cond_4b

    if-ltz p4, :cond_4b

    const/16 v0, 0x64

    if-le p4, v0, :cond_17

    goto :goto_4b

    .line 27
    :cond_17
    invoke-virtual {p0}, Lcom/byd/lite/trip/BatteryHistory;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object p0

    .line 28
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    invoke-static {p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p5

    filled-new-array {p1, p2, p3, p4, p5}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "INSERT OR REPLACE INTO samples VALUES(?,?,?,?,?)"

    invoke-virtual {p0, p2, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    const-wide p3, 0x1cf7c5800L

    sub-long/2addr p1, p3

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "DELETE FROM samples WHERE t < ?"

    invoke-virtual {p0, p2, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_4b
    :goto_4b
    return-void
.end method

.method public recordObservation(Ljava/lang/String;JIZ)V
    .registers 8

    if-eqz p1, :cond_4b

    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x11

    if-ne v0, v1, :cond_4b

    const-wide/16 v0, 0x0

    cmp-long v0, p2, v0

    if-lez v0, :cond_4b

    if-ltz p4, :cond_4b

    const/16 v0, 0x64

    if-le p4, v0, :cond_1b

    goto :goto_4b

    .line 20
    :cond_1b
    invoke-virtual {p0}, Lcom/byd/lite/trip/BatteryHistory;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object p0

    .line 21
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    filled-new-array {p1, p2, p3, p4}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "INSERT OR IGNORE INTO samples VALUES(?,?,?,?,0)"

    invoke-virtual {p0, p2, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    const-wide p3, 0x1cf7c5800L

    sub-long/2addr p1, p3

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "DELETE FROM samples WHERE t < ?"

    invoke-virtual {p0, p2, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_4b
    :goto_4b
    return-void
.end method
