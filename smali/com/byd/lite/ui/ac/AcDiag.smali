.class public final Lcom/byd/lite/ui/ac/AcDiag;
.super Ljava/lang/Object;
.source "AcDiag.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\"\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J&\u0010\u0014\u001a\u00020\u000c2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J(\u0010\u001a\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000e2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000"
    }
    d2 = {
        "Lcom/byd/lite/ui/ac/AcDiag;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "PREF_DIAG",
        "PREF_SCHED",
        "fmt",
        "ms",
        "",
        "put",
        "",
        "context",
        "Landroid/content/Context;",
        "key",
        "value",
        "span",
        "",
        "min",
        "onReceive",
        "receiver",
        "Landroid/content/BroadcastReceiver;",
        "context0",
        "intent",
        "Landroid/content/Intent;",
        "run",
        "pending",
        "Landroid/content/BroadcastReceiver$PendingResult;",
        "dryRun",
        "",
        "(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x0

.field public static final INSTANCE:Lcom/byd/lite/ui/ac/AcDiag;

.field private static final PREF_DIAG:Ljava/lang/String; = "byd_lite_ac_diag"

.field private static final PREF_SCHED:Ljava/lang/String; = "byd_lite_ac_schedule"

.field private static final TAG:Ljava/lang/String; = "BYDLite"


# direct methods
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/byd/lite/ui/ac/AcDiag;

    invoke-direct {v0}, Lcom/byd/lite/ui/ac/AcDiag;-><init>()V

    sput-object v0, Lcom/byd/lite/ui/ac/AcDiag;->INSTANCE:Lcom/byd/lite/ui/ac/AcDiag;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$run(Lcom/byd/lite/ui/ac/AcDiag;Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 5

    .line 31
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/byd/lite/ui/ac/AcDiag;->run(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final fmt(J)Ljava/lang/String;
    .registers 5

    .line 37
    new-instance p0, Ljava/text/SimpleDateFormat;

    const-string v0, "MM-dd HH:mm:ss"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v0, Ljava/util/Date;

    invoke-direct {v0, p1, p2}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {p0, v0}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "format(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final onReceive(Landroid/content/BroadcastReceiver;Landroid/content/Context;Landroid/content/Intent;)V
    .registers 12
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .line 59
    const-string v0, "run_count"

    if-eqz p1, :cond_a3

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    if-nez p1, :cond_c

    goto/16 :goto_a3

    :cond_c
    const/4 v1, 0x0

    if-eqz p2, :cond_16

    .line 61
    :try_start_f
    const-string v2, "dry_run"

    invoke-virtual {p2, v2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p2
    :try_end_15
    .catchall {:try_start_f .. :try_end_15} :catchall_16

    goto :goto_17

    :catchall_16
    :cond_16
    move p2, v1

    :goto_17
    const/4 v2, 0x0

    if-eqz p0, :cond_1f

    .line 66
    :try_start_1a
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object p0
    :try_end_1e
    .catchall {:try_start_1a .. :try_end_1e} :catchall_1f

    goto :goto_20

    :catchall_1f
    :cond_1f
    move-object p0, v2

    .line 70
    :goto_20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 71
    sget-object v5, Lcom/byd/lite/ui/ac/AcDiag;->INSTANCE:Lcom/byd/lite/ui/ac/AcDiag;

    invoke-direct {v5, v3, v4}, Lcom/byd/lite/ui/ac/AcDiag;->fmt(J)Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "ac schedule fired "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v7, "BYDLite"

    invoke-static {v7, v6}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v6, 0x1

    .line 73
    :try_start_3e
    const-string v7, "byd_lite_ac_diag"

    invoke-virtual {p1, v7, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v7

    .line 74
    invoke-interface {v7}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v8

    .line 75
    invoke-interface {v7, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    add-int/2addr v1, v6

    invoke-interface {v8, v0, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 76
    const-string v1, "last_trigger_ms"

    invoke-interface {v0, v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 77
    const-string v1, "last_trigger_at"

    invoke-direct {v5, v3, v4}, Lcom/byd/lite/ui/ac/AcDiag;->fmt(J)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 78
    const-string v1, "last_error"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 79
    const-string v1, "last_result"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 80
    const-string v1, "last_result_at"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 81
    const-string v1, "last_params"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 82
    const-string v1, "last_finish_at"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 83
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_82
    .catchall {:try_start_3e .. :try_end_82} :catchall_82

    .line 86
    :catchall_82
    invoke-static {v2, v6, v2}, Lkotlinx/coroutines/SupervisorKt;->SupervisorJob$default(Lkotlinx/coroutines/Job;ILjava/lang/Object;)Lkotlinx/coroutines/CompletableJob;

    move-result-object v0

    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object v1

    check-cast v1, Lkotlin/coroutines/CoroutineContext;

    invoke-interface {v0, v1}, Lkotlinx/coroutines/CompletableJob;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    move-result-object v0

    invoke-static {v0}, Lkotlinx/coroutines/CoroutineScopeKt;->CoroutineScope(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/CoroutineScope;

    move-result-object v3

    new-instance v0, Lcom/byd/lite/ui/ac/AcDiag$onReceive$1;

    invoke-direct {v0, p1, p0, p2, v2}, Lcom/byd/lite/ui/ac/AcDiag$onReceive$1;-><init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZLkotlin/coroutines/Continuation;)V

    move-object v6, v0

    check-cast v6, Lkotlin/jvm/functions/Function2;

    const/4 v7, 0x3

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    :cond_a3
    :goto_a3
    return-void
.end method

.method private final put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .registers 5

    .line 41
    :try_start_0
    const-string p0, "byd_lite_ac_diag"

    const/4 v0, 0x0

    invoke-virtual {p1, p0, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 42
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, p2, p3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_12
    .catchall {:try_start_0 .. :try_end_12} :catchall_12

    :catchall_12
    return-void
.end method

.method private final run(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 33
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/BroadcastReceiver$PendingResult;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p4

    const-string v4, " "

    const-string v5, "cycleMode"

    const-string v6, "ac schedule send "

    const-string v7, "ac schedule plan "

    const-string v8, "ac schedule result "

    const-string v9, "enabled="

    instance-of v10, v0, Lcom/byd/lite/ui/ac/AcDiag$run$1;

    if-eqz v10, :cond_26

    move-object v10, v0

    check-cast v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;

    iget v11, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->label:I

    const/high16 v12, -0x80000000

    and-int/2addr v11, v12

    if-eqz v11, :cond_26

    iget v0, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->label:I

    sub-int/2addr v0, v12

    iput v0, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->label:I

    goto :goto_2b

    :cond_26
    new-instance v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;

    invoke-direct {v10, v1, v0}, Lcom/byd/lite/ui/ac/AcDiag$run$1;-><init>(Lcom/byd/lite/ui/ac/AcDiag;Lkotlin/coroutines/Continuation;)V

    :goto_2b
    iget-object v0, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v11

    .line 91
    iget v12, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->label:I

    const-string v13, ""

    const-string v14, "last_result_at"

    const-string v15, "?"

    move-object/from16 p4, v0

    const-string v0, "last_result"

    move-object/from16 v16, v13

    const-string v13, "last_finish_at"

    move-object/from16 v17, v15

    const-string v15, "ac schedule rearm failed"

    move-object/from16 v18, v8

    const-string v8, "repeat"

    move-object/from16 v19, v4

    const-string v4, "enabled"

    move-object/from16 v20, v11

    const-string v11, "byd_lite_ac_schedule"

    const-string v3, "BYDLite"

    move-object/from16 v22, v14

    const-string v14, "ONCE"

    move-object/from16 v23, v6

    if-eqz v12, :cond_98

    const/4 v6, 0x1

    if-ne v12, v6, :cond_90

    iget-wide v1, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->J$0:J

    iget v5, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->I$0:I

    iget-object v6, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->L$3:Ljava/lang/Object;

    check-cast v6, Landroid/os/PowerManager$WakeLock;

    iget-object v7, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->L$2:Ljava/lang/Object;

    check-cast v7, Landroid/content/BroadcastReceiver$PendingResult;

    iget-object v9, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->L$1:Ljava/lang/Object;

    check-cast v9, Landroid/content/Context;

    iget-object v10, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->L$0:Ljava/lang/Object;

    check-cast v10, Lcom/byd/lite/ui/ac/AcDiag;

    :try_start_72
    invoke-static/range {p4 .. p4}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_75
    .catchall {:try_start_72 .. :try_end_75} :catchall_87

    move/from16 v25, v5

    move-object/from16 v5, p4

    move-object/from16 p4, v13

    move-wide v12, v1

    move-object v2, v9

    move/from16 v9, v25

    move-object/from16 v25, v6

    move-object v1, v7

    move-object v7, v15

    move-object/from16 v6, v22

    goto/16 :goto_2d7

    :catchall_87
    move-exception v0

    move-object v1, v4

    move-object v2, v9

    move-object v4, v13

    move v9, v5

    move-object v5, v7

    move-object v7, v15

    goto/16 :goto_406

    :cond_90
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_98
    invoke-static/range {p4 .. p4}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 96
    :try_start_9b
    const-string v12, "power"

    invoke-virtual {v2, v12}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v12

    instance-of v6, v12, Landroid/os/PowerManager;

    if-eqz v6, :cond_a8

    check-cast v12, Landroid/os/PowerManager;

    goto :goto_a9

    :cond_a8
    const/4 v12, 0x0

    :goto_a9
    if-eqz v12, :cond_b5

    .line 97
    const-string v6, "bydlite:ac_schedule"
    :try_end_ad
    .catchall {:try_start_9b .. :try_end_ad} :catchall_c4

    move-object/from16 v24, v10

    const/4 v10, 0x1

    :try_start_b0
    invoke-virtual {v12, v10, v6}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object v6
    :try_end_b4
    .catchall {:try_start_b0 .. :try_end_b4} :catchall_c6

    goto :goto_b8

    :cond_b5
    move-object/from16 v24, v10

    const/4 v6, 0x0

    :goto_b8
    if-eqz v6, :cond_c2

    move-object v10, v13

    const-wide/32 v12, 0x2bf20

    .line 98
    :try_start_be
    invoke-virtual {v6, v12, v13}, Landroid/os/PowerManager$WakeLock;->acquire(J)V
    :try_end_c1
    .catchall {:try_start_be .. :try_end_c1} :catchall_c8

    goto :goto_c8

    :cond_c2
    move-object v10, v13

    goto :goto_c8

    :catchall_c4
    move-object/from16 v24, v10

    :catchall_c6
    move-object v10, v13

    const/4 v6, 0x0

    :catchall_c8
    :goto_c8
    const/4 v12, 0x0

    .line 102
    :try_start_c9
    invoke-virtual {v2, v11, v12}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v13
    :try_end_cd
    .catchall {:try_start_c9 .. :try_end_cd} :catchall_3fb

    move-object/from16 p4, v10

    .line 103
    :try_start_cf
    invoke-interface {v13, v4, v12}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v10

    .line 104
    const-string v12, "tempC"
    :try_end_d5
    .catchall {:try_start_cf .. :try_end_d5} :catchall_3f3

    move-object/from16 v25, v6

    const/16 v6, 0x18

    :try_start_d9
    invoke-interface {v13, v12, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v6
    :try_end_dd
    .catchall {:try_start_d9 .. :try_end_dd} :catchall_3e8

    move-object/from16 v26, v15

    const/4 v12, 0x1

    .line 105
    :try_start_e0
    invoke-interface {v13, v5, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v15

    .line 106
    const-string v12, "durationMin"

    move-object/from16 v27, v5

    const/16 v5, 0x1e

    invoke-interface {v13, v12, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    .line 107
    invoke-interface {v13, v8, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    if-nez v12, :cond_f5

    move-object v12, v14

    .line 108
    :cond_f5
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v9, " temp="

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, "C cycle="

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, " dur="

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, " repeat="

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 109
    const-string v12, "last_plan"

    invoke-direct {v1, v2, v12, v9}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_135
    .catchall {:try_start_e0 .. :try_end_135} :catchall_3e3

    if-nez v10, :cond_1a1

    .line 112
    :try_start_137
    const-string v5, "skipped: enabled=false"

    invoke-direct {v1, v2, v0, v5}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    const-string v0, "ac schedule skip (disabled)"

    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_141
    .catchall {:try_start_137 .. :try_end_141} :catchall_191

    .line 115
    :try_start_141
    sget-object v5, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_143
    .catchall {:try_start_141 .. :try_end_143} :catchall_181

    const/4 v12, 0x0

    .line 178
    :try_start_144
    invoke-virtual {v2, v11, v12}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 179
    invoke-interface {v0, v8, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_15d

    .line 180
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, v4, v12}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 183
    :cond_15d
    sget-object v0, Lcom/byd/lite/ui/ac/AcScheduler;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduler;

    invoke-virtual {v0, v2}, Lcom/byd/lite/ui/ac/AcScheduler;->apply(Landroid/content/Context;)V
    :try_end_162
    .catchall {:try_start_144 .. :try_end_162} :catchall_163

    goto :goto_169

    :catchall_163
    move-exception v0

    move-object/from16 v7, v26

    .line 185
    invoke-static {v3, v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 187
    :goto_169
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-direct {v1, v3, v4}, Lcom/byd/lite/ui/ac/AcDiag;->fmt(J)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v10, p4

    invoke-direct {v1, v2, v10, v0}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p2, :cond_17b

    .line 189
    :try_start_178
    invoke-virtual/range {p2 .. p2}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_17b
    .catchall {:try_start_178 .. :try_end_17b} :catchall_17b

    :catchall_17b
    :cond_17b
    if-eqz v25, :cond_180

    .line 193
    :try_start_17d
    invoke-virtual/range {v25 .. v25}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_180
    .catchall {:try_start_17d .. :try_end_180} :catchall_180

    :catchall_180
    :cond_180
    return-object v5

    :catchall_181
    move-exception v0

    move-object/from16 v10, p4

    move-object/from16 v7, v26

    :goto_186
    move-object v5, v10

    move-object v10, v1

    move-object v1, v4

    move-object v4, v5

    move-object/from16 v5, p2

    move-object/from16 v6, v25

    const/4 v9, 0x1

    goto/16 :goto_406

    :catchall_191
    move-exception v0

    move-object/from16 v10, p4

    move-object/from16 v7, v26

    :goto_196
    move-object v5, v10

    move-object v10, v1

    move-object v1, v4

    move-object v4, v5

    move-object/from16 v5, p2

    move-object/from16 v6, v25

    const/4 v9, 0x0

    goto/16 :goto_406

    :cond_1a1
    move-object/from16 v10, p4

    move-object/from16 v7, v26

    .line 118
    :try_start_1a5
    sget-object v9, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v9, v2}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 119
    const-string v9, "last_busy_before"
    :try_end_1ac
    .catchall {:try_start_1a5 .. :try_end_1ac} :catchall_3df

    .line 120
    :try_start_1ac
    sget-object v12, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v12}, Lcom/byd/lite/data/CarController;->getBusy()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v12

    invoke-interface {v12}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Boolean;

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    invoke-static {v12}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v12
    :try_end_1c0
    .catchall {:try_start_1ac .. :try_end_1c0} :catchall_1c1

    goto :goto_1c3

    :catchall_1c1
    move-object/from16 v12, v17

    .line 119
    :goto_1c3
    :try_start_1c3
    invoke-direct {v1, v2, v9, v12}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    const-string v9, "last_pre_status"
    :try_end_1c8
    .catchall {:try_start_1c3 .. :try_end_1c8} :catchall_3df

    .line 125
    :try_start_1c8
    sget-object v12, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v12}, Lcom/byd/lite/data/CarController;->getStatus()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v12

    invoke-interface {v12}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;
    :try_end_1d4
    .catchall {:try_start_1c8 .. :try_end_1d4} :catchall_1d5

    goto :goto_1d7

    :catchall_1d5
    move-object/from16 v12, v16

    .line 124
    :goto_1d7
    :try_start_1d7
    invoke-direct {v1, v2, v9, v12}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    const-string v9, "last_state_before"
    :try_end_1dc
    .catchall {:try_start_1d7 .. :try_end_1dc} :catchall_3df

    .line 130
    :try_start_1dc
    sget-object v12, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v12}, Lcom/byd/lite/data/CarController;->getState()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v12

    invoke-interface {v12}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/byd/lite/data/VehicleState;

    invoke-virtual {v12}, Lcom/byd/lite/data/VehicleState;->toString()Ljava/lang/String;

    move-result-object v12
    :try_end_1ec
    .catchall {:try_start_1dc .. :try_end_1ec} :catchall_1ed

    goto :goto_1ef

    :catchall_1ed
    move-object/from16 v12, v17

    .line 129
    :goto_1ef
    :try_start_1ef
    invoke-direct {v1, v2, v9, v12}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    new-instance v9, Lorg/json/JSONObject;

    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V

    .line 136
    const-string v12, "mainSettingTemp"
    :try_end_1f9
    .catchall {:try_start_1ef .. :try_end_1f9} :catchall_3df

    add-int/lit8 v6, v6, -0x10

    const/16 v13, 0x11

    move-object/from16 p4, v10

    const/4 v10, 0x1

    :try_start_200
    invoke-static {v6, v10, v13}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v6

    invoke-virtual {v9, v12, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-object/from16 v6, v27

    .line 137
    invoke-virtual {v9, v6, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 138
    const-string v6, "remoteMode"

    const/4 v10, 0x4

    invoke-virtual {v9, v6, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 139
    const-string v6, "copilotSettingTemp"

    const/4 v12, 0x0

    invoke-virtual {v9, v6, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 140
    const-string v6, "timeSpan"

    invoke-direct {v1, v5}, Lcom/byd/lite/ui/ac/AcDiag;->span(I)I

    move-result v5

    invoke-virtual {v9, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 141
    const-string v5, "ventilateStatus"

    const/4 v6, 0x2

    invoke-virtual {v9, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 142
    const-string v5, "last_params"

    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v1, v2, v5, v6}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 143
    new-instance v5, Ljava/lang/StringBuilder;

    move-object/from16 v6, v23

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_241
    .catchall {:try_start_200 .. :try_end_241} :catchall_3dc

    if-eqz p3, :cond_2a2

    .line 146
    :try_start_243
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-direct {v1, v5, v6}, Lcom/byd/lite/ui/ac/AcDiag;->fmt(J)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v6, v22

    invoke-direct {v1, v2, v6, v5}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 147
    const-string v5, "dry_run: skipped send"

    invoke-direct {v1, v2, v0, v5}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    const-string v0, "ac schedule dry run, skip send"

    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_25a
    .catchall {:try_start_243 .. :try_end_25a} :catchall_29d

    .line 150
    :try_start_25a
    sget-object v5, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_25c
    .catchall {:try_start_25a .. :try_end_25c} :catchall_298

    const/4 v12, 0x0

    .line 178
    :try_start_25d
    invoke-virtual {v2, v11, v12}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 179
    invoke-interface {v0, v8, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_276

    .line 180
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, v4, v12}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 183
    :cond_276
    sget-object v0, Lcom/byd/lite/ui/ac/AcScheduler;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduler;

    invoke-virtual {v0, v2}, Lcom/byd/lite/ui/ac/AcScheduler;->apply(Landroid/content/Context;)V
    :try_end_27b
    .catchall {:try_start_25d .. :try_end_27b} :catchall_27c

    goto :goto_280

    :catchall_27c
    move-exception v0

    .line 185
    invoke-static {v3, v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 187
    :goto_280
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-direct {v1, v3, v4}, Lcom/byd/lite/ui/ac/AcDiag;->fmt(J)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v10, p4

    invoke-direct {v1, v2, v10, v0}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p2, :cond_292

    .line 189
    :try_start_28f
    invoke-virtual/range {p2 .. p2}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_292
    .catchall {:try_start_28f .. :try_end_292} :catchall_292

    :catchall_292
    :cond_292
    if-eqz v25, :cond_297

    .line 193
    :try_start_294
    invoke-virtual/range {v25 .. v25}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_297
    .catchall {:try_start_294 .. :try_end_297} :catchall_297

    :catchall_297
    :cond_297
    return-object v5

    :catchall_298
    move-exception v0

    move-object/from16 v10, p4

    goto/16 :goto_186

    :catchall_29d
    move-exception v0

    move-object/from16 v10, p4

    goto/16 :goto_196

    :cond_2a2
    move-object/from16 v10, p4

    move-object/from16 v6, v22

    .line 152
    :try_start_2a6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    .line 153
    sget-object v5, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    sget-object v15, Lcom/byd/lite/data/ControlCommand;->AC_ON:Lcom/byd/lite/data/ControlCommand;
    :try_end_2ae
    .catchall {:try_start_2a6 .. :try_end_2ae} :catchall_3df

    move-object/from16 p4, v10

    move-object/from16 v10, v24

    :try_start_2b2
    iput-object v1, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->L$0:Ljava/lang/Object;

    iput-object v2, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->L$1:Ljava/lang/Object;

    move-object/from16 v1, p2

    iput-object v1, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->L$2:Ljava/lang/Object;
    :try_end_2ba
    .catchall {:try_start_2b2 .. :try_end_2ba} :catchall_3dc

    move-object/from16 v1, v25

    :try_start_2bc
    iput-object v1, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->L$3:Ljava/lang/Object;
    :try_end_2be
    .catchall {:try_start_2bc .. :try_end_2be} :catchall_3d8

    move-object/from16 v25, v1

    const/4 v1, 0x0

    :try_start_2c1
    iput v1, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->I$0:I

    iput-wide v12, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->J$0:J

    const/4 v1, 0x1

    iput v1, v10, Lcom/byd/lite/ui/ac/AcDiag$run$1;->label:I

    invoke-virtual {v5, v15, v9, v10}, Lcom/byd/lite/data/CarController;->send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1
    :try_end_2cc
    .catchall {:try_start_2c1 .. :try_end_2cc} :catchall_3dc

    move-object/from16 v5, v20

    if-ne v1, v5, :cond_2d1

    return-object v5

    :cond_2d1
    move-object/from16 v10, p0

    move-object v5, v1

    const/4 v9, 0x0

    move-object/from16 v1, p2

    .line 91
    :goto_2d7
    :try_start_2d7
    check-cast v5, Lcom/byd/lite/data/ControlResult;

    .line 154
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v20
    :try_end_2dd
    .catchall {:try_start_2d7 .. :try_end_2dd} :catchall_3cd

    sub-long v12, v20, v12

    .line 155
    const-string v15, "null"

    if-eqz v5, :cond_2fe

    :try_start_2e3
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v20

    if-eqz v20, :cond_2fe

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v20
    :try_end_2ed
    .catchall {:try_start_2e3 .. :try_end_2ed} :catchall_2f5

    if-nez v20, :cond_2f0

    goto :goto_2fe

    :cond_2f0
    move-object/from16 p0, v1

    move-object/from16 v1, v20

    goto :goto_301

    :catchall_2f5
    move-exception v0

    move-object v5, v1

    :goto_2f7
    move-object v1, v4

    move-object/from16 v6, v25

    move-object/from16 v4, p4

    goto/16 :goto_406

    :cond_2fe
    :goto_2fe
    move-object/from16 p0, v1

    move-object v1, v15

    :goto_301
    if-eqz v5, :cond_310

    .line 156
    :try_start_303
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5
    :try_end_307
    .catchall {:try_start_303 .. :try_end_307} :catchall_30c

    if-nez v5, :cond_30a

    goto :goto_310

    :cond_30a
    move-object v15, v5

    goto :goto_310

    :catchall_30c
    move-exception v0

    move-object/from16 v5, p0

    goto :goto_2f7

    :cond_310
    :goto_310
    move-object/from16 v20, v4

    .line 157
    :try_start_312
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-direct {v10, v4, v5}, Lcom/byd/lite/ui/ac/AcDiag;->fmt(J)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v10, v2, v6, v4}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v5, v19

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v10, v2, v0, v4}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    const-string v0, "last_cost_ms"

    invoke-static {v12, v13}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v10, v2, v0, v4}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 160
    const-string v0, "last_state_after"
    :try_end_33f
    .catchall {:try_start_312 .. :try_end_33f} :catchall_3c7

    .line 161
    :try_start_33f
    sget-object v4, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v4}, Lcom/byd/lite/data/CarController;->getState()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v4

    invoke-interface {v4}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/byd/lite/data/VehicleState;

    invoke-virtual {v4}, Lcom/byd/lite/data/VehicleState;->toString()Ljava/lang/String;

    move-result-object v4
    :try_end_34f
    .catchall {:try_start_33f .. :try_end_34f} :catchall_350

    goto :goto_352

    :catchall_350
    move-object/from16 v4, v17

    .line 160
    :goto_352
    :try_start_352
    invoke-direct {v10, v2, v0, v4}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    const-string v0, "last_status_after"
    :try_end_357
    .catchall {:try_start_352 .. :try_end_357} :catchall_3c7

    .line 166
    :try_start_357
    sget-object v4, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v4}, Lcom/byd/lite/data/CarController;->getStatus()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v4

    invoke-interface {v4}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;
    :try_end_363
    .catchall {:try_start_357 .. :try_end_363} :catchall_364

    goto :goto_366

    :catchall_364
    move-object/from16 v4, v16

    .line 165
    :goto_366
    :try_start_366
    invoke-direct {v10, v2, v0, v4}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v4, v18

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v4, "ms "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_388
    .catchall {:try_start_366 .. :try_end_388} :catchall_3c7

    const/4 v12, 0x0

    .line 178
    :try_start_389
    invoke-virtual {v2, v11, v12}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 179
    invoke-interface {v0, v8, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3a4

    .line 180
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    move-object/from16 v1, v20

    invoke-interface {v0, v1, v12}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 183
    :cond_3a4
    sget-object v0, Lcom/byd/lite/ui/ac/AcScheduler;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduler;

    invoke-virtual {v0, v2}, Lcom/byd/lite/ui/ac/AcScheduler;->apply(Landroid/content/Context;)V
    :try_end_3a9
    .catchall {:try_start_389 .. :try_end_3a9} :catchall_3aa

    goto :goto_3ae

    :catchall_3aa
    move-exception v0

    .line 185
    invoke-static {v3, v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 187
    :goto_3ae
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-direct {v10, v0, v1}, Lcom/byd/lite/ui/ac/AcDiag;->fmt(J)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v4, p4

    invoke-direct {v10, v2, v4, v0}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p0, :cond_3c0

    .line 189
    :try_start_3bd
    invoke-virtual/range {p0 .. p0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_3c0
    .catchall {:try_start_3bd .. :try_end_3c0} :catchall_3c0

    :catchall_3c0
    :cond_3c0
    if-eqz v25, :cond_46b

    .line 193
    :try_start_3c2
    invoke-virtual/range {v25 .. v25}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_3c5
    .catchall {:try_start_3c2 .. :try_end_3c5} :catchall_46b

    goto/16 :goto_46b

    :catchall_3c7
    move-exception v0

    move-object/from16 v4, p4

    move-object/from16 v1, v20

    goto :goto_3d3

    :catchall_3cd
    move-exception v0

    move-object/from16 p0, v1

    move-object v1, v4

    move-object/from16 v4, p4

    :goto_3d3
    move-object/from16 v5, p0

    :goto_3d5
    move-object/from16 v6, v25

    goto :goto_406

    :catchall_3d8
    move-exception v0

    move-object/from16 v25, v1

    goto :goto_3dd

    :catchall_3dc
    move-exception v0

    :goto_3dd
    move-object v1, v4

    goto :goto_3eb

    :catchall_3df
    move-exception v0

    move-object v1, v4

    move-object v4, v10

    goto :goto_3ed

    :catchall_3e3
    move-exception v0

    move-object v1, v4

    move-object/from16 v7, v26

    goto :goto_3eb

    :catchall_3e8
    move-exception v0

    move-object v1, v4

    move-object v7, v15

    :goto_3eb
    move-object/from16 v4, p4

    :goto_3ed
    const/4 v9, 0x0

    move-object/from16 v10, p0

    move-object/from16 v5, p2

    goto :goto_3d5

    :catchall_3f3
    move-exception v0

    move-object v1, v4

    move-object/from16 v25, v6

    move-object v7, v15

    move-object/from16 v4, p4

    goto :goto_401

    :catchall_3fb
    move-exception v0

    move-object v1, v4

    move-object/from16 v25, v6

    move-object v4, v10

    move-object v7, v15

    :goto_401
    const/4 v9, 0x0

    move-object/from16 v10, p0

    move-object/from16 v5, p2

    .line 173
    :goto_406
    :try_start_406
    const-string v12, "ac schedule exception"

    invoke-static {v3, v12, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 174
    const-string v12, "last_error"

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, ": "

    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v10, v2, v12, v0}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_430
    .catchall {:try_start_406 .. :try_end_430} :catchall_46e

    if-eqz v9, :cond_44c

    const/4 v12, 0x0

    .line 178
    :try_start_433
    invoke-virtual {v2, v11, v12}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 179
    invoke-interface {v0, v8, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_44c

    .line 180
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, v1, v12}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 183
    :cond_44c
    sget-object v0, Lcom/byd/lite/ui/ac/AcScheduler;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduler;

    invoke-virtual {v0, v2}, Lcom/byd/lite/ui/ac/AcScheduler;->apply(Landroid/content/Context;)V
    :try_end_451
    .catchall {:try_start_433 .. :try_end_451} :catchall_452

    goto :goto_456

    :catchall_452
    move-exception v0

    .line 185
    invoke-static {v3, v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 187
    :goto_456
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-direct {v10, v0, v1}, Lcom/byd/lite/ui/ac/AcDiag;->fmt(J)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v10, v2, v4, v0}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v5, :cond_466

    .line 189
    :try_start_463
    invoke-virtual {v5}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_466
    .catchall {:try_start_463 .. :try_end_466} :catchall_466

    :catchall_466
    :cond_466
    if-eqz v6, :cond_46b

    .line 193
    :try_start_468
    invoke-virtual {v6}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_46b
    .catchall {:try_start_468 .. :try_end_46b} :catchall_46b

    .line 197
    :catchall_46b
    :cond_46b
    :goto_46b
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    :catchall_46e
    move-exception v0

    move-object v12, v0

    if-eqz v9, :cond_48c

    const/4 v9, 0x0

    .line 178
    :try_start_473
    invoke-virtual {v2, v11, v9}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 179
    invoke-interface {v0, v8, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_48c

    .line 180
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, v1, v9}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 183
    :cond_48c
    sget-object v0, Lcom/byd/lite/ui/ac/AcScheduler;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduler;

    invoke-virtual {v0, v2}, Lcom/byd/lite/ui/ac/AcScheduler;->apply(Landroid/content/Context;)V
    :try_end_491
    .catchall {:try_start_473 .. :try_end_491} :catchall_492

    goto :goto_496

    :catchall_492
    move-exception v0

    .line 185
    invoke-static {v3, v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 187
    :goto_496
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-direct {v10, v0, v1}, Lcom/byd/lite/ui/ac/AcDiag;->fmt(J)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v10, v2, v4, v0}, Lcom/byd/lite/ui/ac/AcDiag;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v5, :cond_4a6

    .line 189
    :try_start_4a3
    invoke-virtual {v5}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_4a6
    .catchall {:try_start_4a3 .. :try_end_4a6} :catchall_4a6

    :catchall_4a6
    :cond_4a6
    if-eqz v6, :cond_4ab

    .line 193
    :try_start_4a8
    invoke-virtual {v6}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_4ab
    .catchall {:try_start_4a8 .. :try_end_4ab} :catchall_4ab

    .line 194
    :catchall_4ab
    :cond_4ab
    throw v12
.end method

.method private final span(I)I
    .registers 2

    const/16 p0, 0xf

    if-eq p1, p0, :cond_18

    const/16 p0, 0x14

    if-eq p1, p0, :cond_16

    const/16 p0, 0x19

    if-eq p1, p0, :cond_14

    const/16 p0, 0x1e

    if-eq p1, p0, :cond_12

    const/4 p0, 0x1

    return p0

    :cond_12
    const/4 p0, 0x5

    return p0

    :cond_14
    const/4 p0, 0x4

    return p0

    :cond_16
    const/4 p0, 0x3

    return p0

    :cond_18
    const/4 p0, 0x2

    return p0
.end method
