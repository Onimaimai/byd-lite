.class public final Lcom/byd/lite/ui/ac/AcScheduleEngine;
.super Ljava/lang/Object;
.source "AcScheduleEngine.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAcScheduleEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AcScheduleEngine.kt\ncom/byd/lite/ui/ac/AcScheduleEngine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,575:1\n1863#2,2:576\n1863#2,2:578\n1611#2,9:580\n1863#2:589\n1864#2:591\n1620#2:592\n1863#2,2:593\n774#2:596\n865#2,2:597\n1557#2:599\n1628#2,3:600\n1611#2,9:603\n1863#2:612\n1864#2:614\n1620#2:615\n1611#2,9:616\n1863#2:625\n1864#2:627\n1620#2:628\n1863#2:629\n1864#2:631\n295#2,2:632\n295#2,2:634\n295#2,2:636\n295#2,2:638\n1557#2:640\n1628#2,3:641\n295#2,2:644\n295#2,2:646\n1557#2:648\n1628#2,3:649\n295#2,2:652\n295#2,2:654\n1557#2:656\n1628#2,3:657\n295#2,2:660\n295#2,2:662\n1557#2:664\n1628#2,3:665\n295#2,2:668\n295#2,2:670\n1557#2:672\n1628#2,3:673\n295#2,2:676\n295#2,2:678\n1557#2:680\n1628#2,3:681\n1#3:590\n1#3:595\n1#3:613\n1#3:626\n1#3:630\n*S KotlinDebug\n*F\n+ 1 AcScheduleEngine.kt\ncom/byd/lite/ui/ac/AcScheduleEngine\n*L\n133#1:576,2\n142#1:578,2\n173#1:580,9\n173#1:589\n173#1:591\n173#1:592\n191#1:593,2\n276#1:596\n276#1:597,2\n312#1:599\n312#1:600,3\n329#1:603,9\n329#1:612\n329#1:614\n329#1:615\n333#1:616,9\n333#1:625\n333#1:627\n333#1:628\n360#1:629\n360#1:631\n456#1:632,2\n457#1:634,2\n532#1:636,2\n533#1:638,2\n535#1:640\n535#1:641,3\n532#1:644,2\n533#1:646,2\n535#1:648\n535#1:649,3\n532#1:652,2\n533#1:654,2\n535#1:656\n535#1:657,3\n532#1:660,2\n533#1:662,2\n535#1:664\n535#1:665,3\n532#1:668,2\n533#1:670,2\n535#1:672\n535#1:673,3\n532#1:676,2\n533#1:678,2\n535#1:680\n535#1:681,3\n173#1:590\n329#1:613\n333#1:626\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0007J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00052\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001eH\u0002J\u0016\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u001e0$2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u001e\u0010%\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u000c\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u001e0$H\u0007J\u0014\u0010\'\u001a\u00020\r2\u000c\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u001e0$J\u0010\u0010(\u001a\u00020)2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0018\u0010*\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020)H\u0007J \u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\rH\u0007J\u0010\u00100\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u00101\u001a\u00020\r2\u0006\u00102\u001a\u000203H\u0002J\u0016\u00104\u001a\u0008\u0012\u0004\u0012\u00020\r052\u0006\u00106\u001a\u00020\u001eH\u0002J\u0016\u00107\u001a\u0008\u0012\u0004\u0012\u00020\r0$2\u0006\u00106\u001a\u00020\u001eH\u0007J \u00108\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u00020\u0016H\u0002J\u0016\u0010;\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020\u0016J\u001e\u0010<\u001a\u0008\u0012\u0004\u0012\u00020\u00160$2\u0006\u00106\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020\u0016H\u0007J\"\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\rH\u0002J\u0018\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\r0$2\u0008\u0010B\u001a\u0004\u0018\u00010\u0005H\u0002J$\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0D0$2\u0008\u0010B\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010E\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J&\u0010F\u001a\u00020\u00182\u0008\u0010G\u001a\u0004\u0018\u00010H2\u0008\u0010I\u001a\u0004\u0018\u00010\u001a2\u0008\u0010J\u001a\u0004\u0018\u00010KH\u0007J0\u0010L\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0008\u0010=\u001a\u0004\u0018\u00010M2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010QJ\u000e\u0010R\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u001eJ\u000e\u0010S\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000"
    }
    d2 = {
        "Lcom/byd/lite/ui/ac/AcScheduleEngine;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "PREF_SCHED",
        "PREF_DIAG",
        "PREF_DEFAULTS",
        "ACTION",
        "EXTRA_ID",
        "EXTRA_SLOT",
        "LEGACY_REQ",
        "",
        "REQ_BASE",
        "ACTION_AC_ON",
        "ACTION_LOCK",
        "ACTION_UNLOCK",
        "span",
        "min",
        "fmt",
        "ms",
        "",
        "putDiag",
        "",
        "context",
        "Landroid/content/Context;",
        "key",
        "value",
        "itemFromJson",
        "Lcom/byd/lite/ui/ac/AcItem;",
        "o",
        "Lorg/json/JSONObject;",
        "itemToJson",
        "i",
        "loadAll",
        "",
        "saveAll",
        "items",
        "newId",
        "remoteDefaults",
        "Lcom/byd/lite/ui/ac/RemoteAcDefaults;",
        "saveRemoteDefaults",
        "d",
        "acOnParams",
        "tempC",
        "cycleMode",
        "durationMin",
        "remoteAcParams",
        "isoWeekday",
        "cal",
        "Ljava/util/Calendar;",
        "effectiveWeekdays",
        "",
        "item",
        "timePointsOf",
        "nextTriggerAt",
        "minuteOfDay",
        "from",
        "nextTrigger",
        "upcoming",
        "pending",
        "Landroid/app/PendingIntent;",
        "id",
        "slot",
        "parseIds",
        "raw",
        "parseArmed",
        "Lkotlin/Pair;",
        "apply",
        "onReceive",
        "receiver",
        "Landroid/content/BroadcastReceiver;",
        "context0",
        "intent",
        "Landroid/content/Intent;",
        "runItem",
        "Landroid/content/BroadcastReceiver$PendingResult;",
        "dryRun",
        "",
        "wantId",
        "(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "repeatLabel",
        "actionLabel",
        "action"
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

.field public static final ACTION:Ljava/lang/String; = "com.byd.lite.action.AC_SCHEDULE"

.field public static final ACTION_AC_ON:Ljava/lang/String; = "AC_ON"

.field public static final ACTION_LOCK:Ljava/lang/String; = "LOCK"

.field public static final ACTION_UNLOCK:Ljava/lang/String; = "UNLOCK"

.field public static final EXTRA_ID:Ljava/lang/String; = "schedule_id"

.field public static final EXTRA_SLOT:Ljava/lang/String; = "schedule_slot"

.field public static final INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

.field private static final LEGACY_REQ:I = 0x3e9

.field public static final PREF_DEFAULTS:Ljava/lang/String; = "byd_lite_ac_defaults"

.field public static final PREF_DIAG:Ljava/lang/String; = "byd_lite_ac_diag"

.field public static final PREF_SCHED:Ljava/lang/String; = "byd_lite_ac_schedule"

.field private static final REQ_BASE:I = 0x7d0

.field private static final TAG:Ljava/lang/String; = "BYDLite"


# direct methods
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/byd/lite/ui/ac/AcScheduleEngine;

    invoke-direct {v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;-><init>()V

    sput-object v0, Lcom/byd/lite/ui/ac/AcScheduleEngine;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 58
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final acOnParams(III)Lorg/json/JSONObject;
    .registers 9
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    const/16 v0, 0x20

    const/16 v1, 0x10

    .line 237
    invoke-static {p0, v1, v0}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p0

    .line 238
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 239
    const-string v2, "tempType"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 240
    const-string v2, "tempStepType"

    const/4 v4, 0x1

    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 241
    const-string v2, "mainT"

    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v2, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    sub-int/2addr p0, v1

    const/16 v1, 0x11

    .line 242
    invoke-static {p0, v4, v1}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p0

    const-string v1, "mainSettingTemp"

    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 243
    const-string p0, "copilotSettingTemp"

    invoke-virtual {v0, p0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 244
    const-string p0, "cycleMode"

    invoke-virtual {v0, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 245
    const-string p0, "remoteMode"

    const/4 p1, 0x4

    invoke-virtual {v0, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 246
    const-string p0, "timeSpan"

    invoke-static {p2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->span(I)I

    move-result p1

    invoke-virtual {v0, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 247
    const-string p0, "ventilateStatus"

    const/4 p1, 0x2

    invoke-virtual {v0, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    return-object v0
.end method

.method public static final synthetic access$runItem(Lcom/byd/lite/ui/ac/AcScheduleEngine;Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 6

    .line 58
    invoke-direct/range {p0 .. p5}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->runItem(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final declared-synchronized apply(Landroid/content/Context;)V
    .registers 19
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    move-object/from16 v0, p0

    const-class v1, Lcom/byd/lite/ui/ac/AcScheduleEngine;

    monitor-enter v1

    :try_start_5
    const-string v2, "context"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_a
    .catchall {:try_start_5 .. :try_end_a} :catchall_163

    .line 347
    :try_start_a
    const-string v2, "byd_lite_ac_schedule"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 348
    const-string v4, "alarm"

    invoke-virtual {v0, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Landroid/app/AlarmManager;

    if-eqz v5, :cond_1e

    check-cast v4, Landroid/app/AlarmManager;
    :try_end_1d
    .catchall {:try_start_a .. :try_end_1d} :catchall_159

    goto :goto_1f

    :cond_1e
    const/4 v4, 0x0

    :goto_1f
    if-nez v4, :cond_23

    monitor-exit v1

    return-void

    .line 351
    :cond_23
    :try_start_23
    new-instance v5, Landroid/content/Intent;

    const-class v6, Lcom/byd/lite/ui/ac/AcScheduleReceiver;

    invoke-direct {v5, v0, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v6, "com.byd.lite.action.AC_SCHEDULE"

    invoke-virtual {v5, v6}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v5

    const-string v6, "setAction(...)"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v6, 0x3e9

    const/high16 v7, 0xc000000

    .line 352
    invoke-static {v0, v6, v5, v7}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v5

    .line 356
    invoke-virtual {v4, v5}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V
    :try_end_40
    .catchall {:try_start_23 .. :try_end_40} :catchall_40

    .line 360
    :catchall_40
    :try_start_40
    sget-object v5, Lcom/byd/lite/ui/ac/AcScheduleEngine;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    const-string v6, "armed_ids"

    const-string v7, ""

    invoke-interface {v2, v6, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v6}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->parseArmed(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .line 629
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :catchall_54
    :cond_54
    :goto_54
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_80

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lkotlin/Pair;

    .line 360
    invoke-virtual {v6}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    invoke-virtual {v6}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6
    :try_end_74
    .catchall {:try_start_40 .. :try_end_74} :catchall_159

    .line 362
    :try_start_74
    sget-object v8, Lcom/byd/lite/ui/ac/AcScheduleEngine;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    invoke-direct {v8, v0, v7, v6}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->pending(Landroid/content/Context;II)Landroid/app/PendingIntent;

    move-result-object v6

    if-eqz v6, :cond_54

    invoke-virtual {v4, v6}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V
    :try_end_7f
    .catchall {:try_start_74 .. :try_end_7f} :catchall_54

    goto :goto_54

    .line 366
    :cond_80
    :try_start_80
    invoke-static {v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->loadAll(Landroid/content/Context;)Ljava/util/List;

    move-result-object v5

    .line 367
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    .line 368
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 369
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_91
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_136

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/byd/lite/ui/ac/AcItem;

    .line 370
    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v10

    if-eqz v10, :cond_132

    .line 371
    invoke-static {v9}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->timePointsOf(Lcom/byd/lite/ui/ac/AcItem;)Ljava/util/List;

    move-result-object v10

    .line 372
    check-cast v10, Ljava/lang/Iterable;

    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    move v11, v3

    :goto_ae
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_132

    add-int/lit8 v12, v11, 0x1

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Number;

    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    move-result v13

    const/16 v14, 0x10

    if-ge v11, v14, :cond_132

    .line 374
    sget-object v14, Lcom/byd/lite/ui/ac/AcScheduleEngine;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v15

    invoke-direct {v14, v0, v15, v11}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->pending(Landroid/content/Context;II)Landroid/app/PendingIntent;

    move-result-object v15

    if-nez v15, :cond_d2

    move v0, v3

    goto :goto_12c

    .line 375
    :cond_d2
    invoke-direct {v14, v9, v13, v6, v7}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->nextTriggerAt(Lcom/byd/lite/ui/ac/AcItem;IJ)J

    move-result-wide v13
    :try_end_d6
    .catchall {:try_start_80 .. :try_end_d6} :catchall_159

    .line 377
    :try_start_d6
    invoke-virtual {v4}, Landroid/app/AlarmManager;->canScheduleExactAlarms()Z

    move-result v16

    if-eqz v16, :cond_e0

    .line 378
    invoke-virtual {v4, v3, v13, v14, v15}, Landroid/app/AlarmManager;->setExactAndAllowWhileIdle(IJLandroid/app/PendingIntent;)V

    goto :goto_e3

    .line 380
    :cond_e0
    invoke-virtual {v4, v3, v13, v14, v15}, Landroid/app/AlarmManager;->setAndAllowWhileIdle(IJLandroid/app/PendingIntent;)V
    :try_end_e3
    .catchall {:try_start_d6 .. :try_end_e3} :catchall_106

    .line 382
    :goto_e3
    :try_start_e3
    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ":"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;
    :try_end_102
    .catchall {:try_start_e3 .. :try_end_102} :catchall_104

    const/4 v0, 0x0

    goto :goto_12c

    :catchall_104
    const/4 v0, 0x0

    goto :goto_107

    :catchall_106
    move v0, v3

    .line 385
    :goto_107
    :try_start_107
    invoke-virtual {v4, v0, v13, v14, v15}, Landroid/app/AlarmManager;->set(IJLandroid/app/PendingIntent;)V

    .line 386
    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v3

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ":"

    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;
    :try_end_129
    .catchall {:try_start_107 .. :try_end_129} :catchall_12a

    goto :goto_12c

    .line 387
    :catchall_12a
    :try_start_12a
    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :goto_12c
    move v3, v0

    move v11, v12

    move-object/from16 v0, p0

    goto/16 :goto_ae

    :cond_132
    move-object/from16 v0, p0

    goto/16 :goto_91

    .line 392
    :cond_136
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v2, "armed_ids"

    move-object v9, v8

    check-cast v9, Ljava/lang/Iterable;

    const-string v3, ","

    move-object v10, v3

    check-cast v10, Ljava/lang/CharSequence;

    const/16 v16, 0x3e

    const/16 v17, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-static/range {v9 .. v17}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_158
    .catchall {:try_start_12a .. :try_end_158} :catchall_159

    goto :goto_161

    :catchall_159
    move-exception v0

    .line 394
    :try_start_15a
    const-string v2, "BYDLite"

    const-string v3, "ac schedule apply failed"

    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_161
    .catchall {:try_start_15a .. :try_end_161} :catchall_163

    .line 396
    :goto_161
    monitor-exit v1

    return-void

    :catchall_163
    move-exception v0

    :try_start_164
    monitor-exit v1
    :try_end_165
    .catchall {:try_start_164 .. :try_end_165} :catchall_163

    throw v0
.end method

.method private final effectiveWeekdays(Lcom/byd/lite/ui/ac/AcItem;)Ljava/util/Set;
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/ui/ac/AcItem;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 265
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, 0x7

    .line 270
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/4 v1, 0x6

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/4 v1, 0x5

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 v1, 0x4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v1, 0x3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v1, 0x2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sparse-switch v0, :sswitch_data_9e

    goto :goto_95

    .line 265
    :sswitch_2f
    const-string v0, "CUSTOM"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_38

    goto :goto_95

    .line 269
    :cond_38
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getWeekdays()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_4b

    filled-new-array/range {v2 .. v8}, [Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p0}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p0

    return-object p0

    :cond_4b
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getWeekdays()Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p0

    return-object p0

    .line 265
    :sswitch_56
    const-string p1, "WEEKENDS"

    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5f

    goto :goto_95

    .line 268
    :cond_5f
    filled-new-array {v7, v8}, [Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p0}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p0

    return-object p0

    .line 265
    :sswitch_68
    const-string p1, "WEEKDAYS"

    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_71

    goto :goto_95

    .line 267
    :cond_71
    filled-new-array {v2, v3, v4, v5, v6}, [Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p0}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p0

    return-object p0

    .line 265
    :sswitch_7a
    const-string p1, "DAILY"

    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_8c

    goto :goto_95

    :sswitch_83
    const-string p1, "ONCE"

    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_8c

    goto :goto_95

    .line 266
    :cond_8c
    filled-new-array/range {v2 .. v8}, [Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p0}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p0

    return-object p0

    .line 270
    :goto_95
    filled-new-array/range {v2 .. v8}, [Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p0}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p0

    return-object p0

    :sswitch_data_9e
    .sparse-switch
        0x251681 -> :sswitch_83
        0x3dce5f9 -> :sswitch_7a
        0x993664b -> :sswitch_68
        0x99408ec -> :sswitch_56
        0x77297f71 -> :sswitch_2f
    .end sparse-switch
.end method

.method private final fmt(J)Ljava/lang/String;
    .registers 5

    .line 83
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

.method private final isoWeekday(Ljava/util/Calendar;)I
    .registers 3

    const/4 p0, 0x7

    .line 261
    invoke-virtual {p1, p0}, Ljava/util/Calendar;->get(I)I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_9

    return p0

    :cond_9
    sub-int/2addr p1, v0

    return p1
.end method

.method private final itemFromJson(Lorg/json/JSONObject;)Lcom/byd/lite/ui/ac/AcItem;
    .registers 16

    .line 96
    new-instance v0, Lcom/byd/lite/ui/ac/AcItem;

    const/16 v12, 0x7ff

    const/4 v13, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v0 .. v13}, Lcom/byd/lite/ui/ac/AcItem;-><init>(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 97
    const-string p0, "id"

    const/4 v1, 0x1

    invoke-virtual {p1, p0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v0, p0}, Lcom/byd/lite/ui/ac/AcItem;->setId(I)V

    .line 98
    const-string p0, "enabled"

    invoke-virtual {p1, p0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    invoke-virtual {v0, p0}, Lcom/byd/lite/ui/ac/AcItem;->setEnabled(Z)V

    .line 99
    const-string p0, "repeat"

    const-string v3, "DAILY"

    invoke-virtual {p1, p0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/byd/lite/ui/ac/AcItem;->setRepeat(Ljava/lang/String;)V

    .line 101
    :try_start_31
    const-string p0, "weekdays"

    invoke-virtual {p1, p0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p0

    .line 102
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    if-eqz p0, :cond_53

    .line 103
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    move-result v4

    move v5, v2

    :goto_43
    if-ge v5, v4, :cond_53

    invoke-virtual {p0, v5}, Lorg/json/JSONArray;->optInt(I)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_43

    .line 104
    :cond_53
    check-cast v3, Ljava/util/List;
    :try_end_55
    .catchall {:try_start_31 .. :try_end_55} :catchall_56

    goto :goto_5a

    .line 106
    :catchall_56
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v3

    .line 108
    :goto_5a
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result p0

    const/4 v4, 0x2

    if-eqz p0, :cond_8a

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 p0, 0x3

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/4 p0, 0x4

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/4 p0, 0x5

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 p0, 0x6

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/4 p0, 0x7

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    filled-new-array/range {v5 .. v11}, [Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    :cond_8a
    invoke-virtual {v0, v3}, Lcom/byd/lite/ui/ac/AcItem;->setWeekdays(Ljava/util/List;)V

    .line 109
    const-string p0, "hour"

    const/16 v1, 0x8

    invoke-virtual {p1, p0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result p0

    const/16 v1, 0x17

    invoke-static {p0, v2, v1}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p0

    invoke-virtual {v0, p0}, Lcom/byd/lite/ui/ac/AcItem;->setHour(I)V

    .line 110
    const-string p0, "minute"

    invoke-virtual {p1, p0, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result p0

    const/16 v1, 0x3b

    invoke-static {p0, v2, v1}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p0

    invoke-virtual {v0, p0}, Lcom/byd/lite/ui/ac/AcItem;->setMinute(I)V

    .line 111
    const-string p0, "action"

    const-string v1, "AC_ON"

    invoke-virtual {p1, p0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/byd/lite/ui/ac/AcItem;->setAction(Ljava/lang/String;)V

    .line 112
    const-string p0, "durationMin"

    const/16 v1, 0xa

    invoke-virtual {p1, p0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v0, p0}, Lcom/byd/lite/ui/ac/AcItem;->setDurationMin(I)V

    .line 113
    const-string p0, "tempC"

    const/16 v1, 0x18

    invoke-virtual {p1, p0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result p0

    const/16 v1, 0x10

    const/16 v3, 0x20

    invoke-static {p0, v1, v3}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p0

    invoke-virtual {v0, p0}, Lcom/byd/lite/ui/ac/AcItem;->setTempC(I)V

    .line 114
    const-string p0, "cycleMode"

    invoke-virtual {p1, p0, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v0, p0}, Lcom/byd/lite/ui/ac/AcItem;->setCycleMode(I)V

    .line 115
    :try_start_df
    const-string p0, "times"

    invoke-virtual {p1, p0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p0
    :try_end_e5
    .catchall {:try_start_df .. :try_end_e5} :catchall_e6

    goto :goto_e7

    :catchall_e6
    const/4 p0, 0x0

    :goto_e7
    if-eqz p0, :cond_118

    .line 117
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 118
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    move-result v1

    :goto_f2
    if-ge v2, v1, :cond_109

    const/4 v3, -0x1

    .line 119
    invoke-virtual {p0, v2, v3}, Lorg/json/JSONArray;->optInt(II)I

    move-result v3

    if-ltz v3, :cond_106

    const/16 v4, 0x5a0

    if-ge v3, v4, :cond_106

    .line 120
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_106
    add-int/lit8 v2, v2, 0x1

    goto :goto_f2

    .line 122
    :cond_109
    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/byd/lite/ui/ac/AcItem;->setTimes(Ljava/util/List;)V

    :cond_118
    return-object v0
.end method

.method private final itemToJson(Lcom/byd/lite/ui/ac/AcItem;)Lorg/json/JSONObject;
    .registers 5

    .line 128
    new-instance p0, Lorg/json/JSONObject;

    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    .line 129
    const-string v0, "id"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 130
    const-string v0, "enabled"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 131
    const-string v0, "repeat"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 132
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 133
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getWeekdays()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 576
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_35
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_49

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    .line 133
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->put(I)Lorg/json/JSONArray;

    goto :goto_35

    .line 134
    :cond_49
    const-string v1, "weekdays"

    invoke-virtual {p0, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 135
    const-string v0, "hour"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getHour()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 136
    const-string v0, "minute"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getMinute()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 137
    const-string v0, "action"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getAction()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 138
    const-string v0, "durationMin"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getDurationMin()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 139
    const-string v0, "tempC"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getTempC()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 140
    const-string v0, "cycleMode"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getCycleMode()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 141
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 142
    invoke-static {p1}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->timePointsOf(Lcom/byd/lite/ui/ac/AcItem;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    .line 578
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_93
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_a7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    .line 142
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->put(I)Lorg/json/JSONArray;

    goto :goto_93

    .line 143
    :cond_a7
    const-string p1, "times"

    invoke-virtual {p0, p1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object p0
.end method

.method public static final declared-synchronized loadAll(Landroid/content/Context;)Ljava/util/List;
    .registers 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/byd/lite/ui/ac/AcItem;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    move-object/from16 v0, p0

    const-class v1, Lcom/byd/lite/ui/ac/AcScheduleEngine;

    monitor-enter v1

    :try_start_5
    const-string v2, "context"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    const-string v2, "byd_lite_ac_schedule"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 151
    const-string v4, "items"

    const/4 v5, 0x0

    invoke-interface {v2, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4
    :try_end_18
    .catchall {:try_start_5 .. :try_end_18} :catchall_170

    if-eqz v4, :cond_4a

    .line 154
    :try_start_1a
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0, v4}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 155
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 156
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v4

    :goto_28
    if-ge v3, v4, :cond_3d

    .line 157
    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v5

    if-nez v5, :cond_31

    goto :goto_3a

    .line 158
    :cond_31
    sget-object v6, Lcom/byd/lite/ui/ac/AcScheduleEngine;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    invoke-direct {v6, v5}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->itemFromJson(Lorg/json/JSONObject;)Lcom/byd/lite/ui/ac/AcItem;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_3a
    add-int/lit8 v3, v3, 0x1

    goto :goto_28

    .line 160
    :cond_3d
    check-cast v2, Ljava/util/List;
    :try_end_3f
    .catchall {:try_start_1a .. :try_end_3f} :catchall_40

    goto :goto_48

    .line 162
    :catchall_40
    :try_start_40
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    move-object v2, v0

    check-cast v2, Ljava/util/List;
    :try_end_48
    .catchall {:try_start_40 .. :try_end_48} :catchall_170

    .line 153
    :goto_48
    monitor-exit v1

    return-object v2

    .line 166
    :cond_4a
    :try_start_4a
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 167
    const-string v5, "hour"

    invoke-interface {v2, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_67

    const-string v5, "enabled"

    invoke-interface {v2, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_67

    const-string v5, "durationMin"

    invoke-interface {v2, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_16c

    .line 168
    :cond_67
    new-instance v5, Lcom/byd/lite/ui/ac/AcItem;

    const/16 v17, 0x7ff

    const/16 v18, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-direct/range {v5 .. v18}, Lcom/byd/lite/ui/ac/AcItem;-><init>(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v6, 0x1

    .line 169
    invoke-virtual {v5, v6}, Lcom/byd/lite/ui/ac/AcItem;->setId(I)V

    .line 170
    const-string v7, "enabled"

    invoke-interface {v2, v7, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    invoke-virtual {v5, v7}, Lcom/byd/lite/ui/ac/AcItem;->setEnabled(Z)V

    .line 171
    const-string v7, "repeat"

    const-string v8, "DAILY"

    invoke-interface {v2, v7, v8}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_95

    const-string v7, "DAILY"

    :cond_95
    invoke-virtual {v5, v7}, Lcom/byd/lite/ui/ac/AcItem;->setRepeat(Ljava/lang/String;)V

    .line 172
    const-string v7, "weekdays"

    const-string v8, "1,2,3,4,5,6,7"

    invoke-interface {v2, v7, v8}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_a4

    const-string v7, "1,2,3,4,5,6,7"

    .line 173
    :cond_a4
    move-object v8, v7

    check-cast v8, Ljava/lang/CharSequence;

    const-string v7, ","

    filled-new-array {v7}, [Ljava/lang/String;

    move-result-object v9

    const/4 v12, 0x6

    const/4 v13, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v8 .. v13}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/lang/Iterable;

    .line 580
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    check-cast v8, Ljava/util/Collection;

    .line 589
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_c2
    :goto_c2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_e2

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .line 588
    check-cast v9, Ljava/lang/String;

    .line 173
    check-cast v9, Ljava/lang/CharSequence;

    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v9

    if-eqz v9, :cond_c2

    .line 588
    invoke-interface {v8, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_c2

    .line 592
    :cond_e2
    check-cast v8, Ljava/util/List;

    .line 174
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v7

    const/4 v9, 0x2

    if-eqz v7, :cond_114

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    const/4 v6, 0x3

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    const/4 v6, 0x4

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const/4 v6, 0x5

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    const/4 v6, 0x6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const/4 v6, 0x7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v16

    filled-new-array/range {v10 .. v16}, [Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    :cond_114
    invoke-virtual {v5, v8}, Lcom/byd/lite/ui/ac/AcItem;->setWeekdays(Ljava/util/List;)V

    .line 175
    const-string v6, "hour"

    const/16 v7, 0x8

    invoke-interface {v2, v6, v7}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v6

    const/16 v7, 0x17

    invoke-static {v6, v3, v7}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v6

    invoke-virtual {v5, v6}, Lcom/byd/lite/ui/ac/AcItem;->setHour(I)V

    .line 176
    const-string v6, "minute"

    invoke-interface {v2, v6, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v6

    const/16 v7, 0x3b

    invoke-static {v6, v3, v7}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v3

    invoke-virtual {v5, v3}, Lcom/byd/lite/ui/ac/AcItem;->setMinute(I)V

    .line 177
    const-string v3, "AC_ON"

    invoke-virtual {v5, v3}, Lcom/byd/lite/ui/ac/AcItem;->setAction(Ljava/lang/String;)V

    .line 178
    const-string v3, "durationMin"

    const/16 v6, 0xa

    invoke-interface {v2, v3, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v3

    invoke-virtual {v5, v3}, Lcom/byd/lite/ui/ac/AcItem;->setDurationMin(I)V

    .line 179
    const-string v3, "tempC"

    const/16 v6, 0x18

    invoke-interface {v2, v3, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v3

    const/16 v6, 0x10

    const/16 v7, 0x20

    invoke-static {v3, v6, v7}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v3

    invoke-virtual {v5, v3}, Lcom/byd/lite/ui/ac/AcItem;->setTempC(I)V

    .line 180
    const-string v3, "cycleMode"

    invoke-interface {v2, v3, v9}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    invoke-virtual {v5, v2}, Lcom/byd/lite/ui/ac/AcItem;->setCycleMode(I)V

    .line 181
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 182
    move-object v2, v4

    check-cast v2, Ljava/util/List;

    invoke-static {v0, v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->saveAll(Landroid/content/Context;Ljava/util/List;)V

    .line 184
    :cond_16c
    check-cast v4, Ljava/util/List;
    :try_end_16e
    .catchall {:try_start_4a .. :try_end_16e} :catchall_170

    monitor-exit v1

    return-object v4

    :catchall_170
    move-exception v0

    :try_start_171
    monitor-exit v1
    :try_end_172
    .catchall {:try_start_171 .. :try_end_172} :catchall_170

    throw v0
.end method

.method private final nextTriggerAt(Lcom/byd/lite/ui/ac/AcItem;IJ)J
    .registers 9

    .line 283
    invoke-direct {p0, p1}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->effectiveWeekdays(Lcom/byd/lite/ui/ac/AcItem;)Ljava/util/Set;

    move-result-object p1

    .line 284
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    .line 285
    invoke-virtual {v0, p3, p4}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 286
    div-int/lit8 v1, p2, 0x3c

    const/16 v2, 0xb

    invoke-virtual {v0, v2, v1}, Ljava/util/Calendar;->set(II)V

    const/16 v1, 0xc

    .line 287
    rem-int/lit8 p2, p2, 0x3c

    invoke-virtual {v0, v1, p2}, Ljava/util/Calendar;->set(II)V

    const/16 p2, 0xd

    const/4 v1, 0x0

    .line 288
    invoke-virtual {v0, p2, v1}, Ljava/util/Calendar;->set(II)V

    const/16 p2, 0xe

    .line 289
    invoke-virtual {v0, p2, v1}, Ljava/util/Calendar;->set(II)V

    .line 290
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v2

    cmp-long p2, v2, p3

    const/4 p3, 0x6

    const/4 p4, 0x1

    if-gtz p2, :cond_31

    invoke-virtual {v0, p3, p4}, Ljava/util/Calendar;->add(II)V

    :cond_31
    :goto_31
    const/16 p2, 0x8

    if-ge v1, p2, :cond_51

    .line 293
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {p0, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->isoWeekday(Ljava/util/Calendar;)I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {p1, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4b

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0

    .line 294
    :cond_4b
    invoke-virtual {v0, p3, p4}, Ljava/util/Calendar;->add(II)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_31

    .line 297
    :cond_51
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method

.method public static final onReceive(Landroid/content/BroadcastReceiver;Landroid/content/Context;Landroid/content/Intent;)V
    .registers 15
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .line 402
    const-string v0, "run_count"

    if-eqz p1, :cond_bd

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    if-nez v2, :cond_c

    goto/16 :goto_bd

    :cond_c
    const/4 p1, 0x0

    if-eqz p2, :cond_18

    .line 404
    :try_start_f
    const-string v1, "dry_run"

    invoke-virtual {p2, v1, p1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v1
    :try_end_15
    .catchall {:try_start_f .. :try_end_15} :catchall_16

    goto :goto_19

    :catchall_16
    move v4, p1

    goto :goto_1a

    :cond_18
    move v1, p1

    :goto_19
    move v4, v1

    :goto_1a
    const/4 v1, -0x1

    if-eqz p2, :cond_23

    .line 409
    :try_start_1d
    const-string v3, "schedule_id"

    invoke-virtual {p2, v3, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v1
    :try_end_23
    .catchall {:try_start_1d .. :try_end_23} :catchall_23

    :catchall_23
    :cond_23
    move v5, v1

    const/4 p2, 0x0

    if-eqz p0, :cond_2e

    .line 414
    :try_start_27
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object p0
    :try_end_2b
    .catchall {:try_start_27 .. :try_end_2b} :catchall_2c

    goto :goto_2f

    :catchall_2c
    move-object v3, p2

    goto :goto_30

    :cond_2e
    move-object p0, p2

    :goto_2f
    move-object v3, p0

    .line 418
    :goto_30
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    .line 419
    sget-object p0, Lcom/byd/lite/ui/ac/AcScheduleEngine;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    invoke-direct {p0, v6, v7}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->fmt(J)Ljava/lang/String;

    move-result-object v1

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "ac schedule fired "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " id="

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v8, "BYDLite"

    invoke-static {v8, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v1, 0x1

    .line 421
    :try_start_56
    const-string v8, "byd_lite_ac_diag"

    invoke-virtual {v2, v8, p1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v8

    .line 422
    invoke-interface {v8}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v9

    .line 423
    invoke-interface {v8, v0, p1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p1

    add-int/2addr p1, v1

    invoke-interface {v9, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 424
    const-string v0, "last_trigger_ms"

    invoke-interface {p1, v0, v6, v7}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 425
    const-string v0, "last_trigger_at"

    invoke-direct {p0, v6, v7}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->fmt(J)Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, v0, p0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 426
    const-string p1, "last_error"

    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 427
    const-string p1, "last_result"

    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 428
    const-string p1, "last_result_at"

    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 429
    const-string p1, "last_params"

    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 430
    const-string p1, "last_finish_at"

    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 431
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_9a
    .catchall {:try_start_56 .. :try_end_9a} :catchall_9a

    .line 434
    :catchall_9a
    invoke-static {p2, v1, p2}, Lkotlinx/coroutines/SupervisorKt;->SupervisorJob$default(Lkotlinx/coroutines/Job;ILjava/lang/Object;)Lkotlinx/coroutines/CompletableJob;

    move-result-object p0

    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object p1

    check-cast p1, Lkotlin/coroutines/CoroutineContext;

    invoke-interface {p0, p1}, Lkotlinx/coroutines/CompletableJob;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    move-result-object p0

    invoke-static {p0}, Lkotlinx/coroutines/CoroutineScopeKt;->CoroutineScope(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/CoroutineScope;

    move-result-object p0

    new-instance v1, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v6}, Lcom/byd/lite/ui/ac/AcScheduleEngine$onReceive$1;-><init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)V

    move-object v9, v1

    check-cast v9, Lkotlin/jvm/functions/Function2;

    const/4 v10, 0x3

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v6, p0

    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    :cond_bd
    :goto_bd
    return-void
.end method

.method private final parseArmed(Ljava/lang/String;)Ljava/util/List;
    .registers 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    if-eqz p1, :cond_85

    .line 333
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    const-string p0, ","

    filled-new-array {p0}, [Ljava/lang/String;

    move-result-object v1

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_85

    check-cast p0, Ljava/lang/Iterable;

    .line 616
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/Collection;

    .line 625
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_22
    :goto_22
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_82

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 624
    check-cast v0, Ljava/lang/String;

    .line 334
    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    .line 335
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v7, 0x0

    if-nez v0, :cond_43

    goto :goto_7c

    .line 336
    :cond_43
    const-string v0, ":"

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v2

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    .line 337
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_7c

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    const/4 v3, 0x1

    .line 338
    invoke-static {v0, v3}, Lkotlin/collections/CollectionsKt;->getOrNull(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_74

    invoke-static {v0}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_74

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 339
    :cond_74
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v2, v0}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v7

    :cond_7c
    :goto_7c
    if-eqz v7, :cond_22

    .line 624
    invoke-interface {p1, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_22

    .line 628
    :cond_82
    check-cast p1, Ljava/util/List;

    return-object p1

    .line 340
    :cond_85
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private final parseIds(Ljava/lang/String;)Ljava/util/List;
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    if-eqz p1, :cond_45

    .line 329
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    const-string p0, ","

    filled-new-array {p0}, [Ljava/lang/String;

    move-result-object v1

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_45

    check-cast p0, Ljava/lang/Iterable;

    .line 603
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/Collection;

    .line 612
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_22
    :goto_22
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_42

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 611
    check-cast v0, Ljava/lang/String;

    .line 329
    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_22

    .line 611
    invoke-interface {p1, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_22

    .line 615
    :cond_42
    check-cast p1, Ljava/util/List;

    return-object p1

    .line 329
    :cond_45
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private final pending(Landroid/content/Context;II)Landroid/app/PendingIntent;
    .registers 5

    .line 315
    new-instance p0, Landroid/content/Intent;

    const-class v0, Lcom/byd/lite/ui/ac/AcScheduleReceiver;

    invoke-direct {p0, p1, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 316
    const-string v0, "com.byd.lite.action.AC_SCHEDULE"

    invoke-virtual {p0, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 317
    const-string v0, "schedule_id"

    invoke-virtual {p0, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 318
    const-string v0, "schedule_slot"

    invoke-virtual {p0, v0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    mul-int/lit8 p2, p2, 0x10

    add-int/lit16 p2, p2, 0x7d0

    add-int/2addr p2, p3

    const/high16 p3, 0xc000000

    .line 322
    :try_start_1d
    invoke-static {p1, p2, p0, p3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0
    :try_end_21
    .catchall {:try_start_1d .. :try_end_21} :catchall_22

    return-object p0

    :catchall_22
    const/4 p0, 0x0

    return-object p0
.end method

.method private final putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .registers 5

    .line 87
    :try_start_0
    const-string p0, "byd_lite_ac_diag"

    const/4 v0, 0x0

    invoke-virtual {p1, p0, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 88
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

.method public static final remoteAcParams(Landroid/content/Context;)Lorg/json/JSONObject;
    .registers 3
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    const-string v0, "context"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 254
    invoke-static {p0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->remoteDefaults(Landroid/content/Context;)Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    move-result-object p0

    .line 255
    invoke-virtual {p0}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getTempC()I

    move-result v0

    invoke-virtual {p0}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getCycleMode()I

    move-result v1

    invoke-virtual {p0}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getDurationMin()I

    move-result p0

    invoke-static {v0, v1, p0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->acOnParams(III)Lorg/json/JSONObject;

    move-result-object p0

    return-object p0
.end method

.method public static final remoteDefaults(Landroid/content/Context;)Lcom/byd/lite/ui/ac/RemoteAcDefaults;
    .registers 13
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    const-string v0, "context"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 202
    const-string v0, "byd_lite_ac_defaults"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 203
    new-instance v2, Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    const/4 v6, 0x7

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;-><init>(IIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 204
    const-string v3, "tempC"

    invoke-interface {v0, v3}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v4

    const/4 v5, 0x2

    const/16 v6, 0xa

    const/16 v7, 0x20

    const/16 v8, 0x10

    const/16 v9, 0x18

    const-string v10, "cycleMode"

    const-string v11, "durationMin"

    if-nez v4, :cond_5b

    invoke-interface {v0, v11}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_5b

    invoke-interface {v0, v10}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_38

    goto :goto_5b

    .line 210
    :cond_38
    const-string v0, "byd_lite_ac_schedule"

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 211
    invoke-interface {v0, v3, v9}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    invoke-static {v1, v8, v7}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v1

    invoke-virtual {v2, v1}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->setTempC(I)V

    .line 212
    invoke-interface {v0, v11, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    invoke-virtual {v2, v1}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->setDurationMin(I)V

    .line 213
    invoke-interface {v0, v10, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v2, v0}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->setCycleMode(I)V

    .line 214
    invoke-static {p0, v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->saveRemoteDefaults(Landroid/content/Context;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)V

    return-object v2

    .line 205
    :cond_5b
    :goto_5b
    invoke-interface {v0, v3, v9}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    invoke-static {p0, v8, v7}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p0

    invoke-virtual {v2, p0}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->setTempC(I)V

    .line 206
    invoke-interface {v0, v11, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v2, p0}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->setDurationMin(I)V

    .line 207
    invoke-interface {v0, v10, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v2, p0}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->setCycleMode(I)V

    return-object v2
.end method

.method static final repeatLabel$lambda$18([Ljava/lang/String;I)Ljava/lang/CharSequence;
    .registers 3

    add-int/lit8 p1, p1, -0x1

    if-ltz p1, :cond_a

    .line 564
    array-length v0, p0

    if-ge p1, v0, :cond_a

    aget-object p0, p0, p1

    goto :goto_c

    :cond_a
    const-string p0, "?"

    :goto_c
    check-cast p0, Ljava/lang/CharSequence;

    return-object p0
.end method

.method private final runItem(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 50
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/BroadcastReceiver$PendingResult;",
            "ZI",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v4, p4

    move-object/from16 v0, p5

    instance-of v5, v0, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;

    if-eqz v5, :cond_1c

    move-object v5, v0

    check-cast v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;

    iget v6, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->label:I

    const/high16 v7, -0x80000000

    and-int/2addr v6, v7

    if-eqz v6, :cond_1c

    iget v0, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->label:I

    sub-int/2addr v0, v7

    iput v0, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->label:I

    goto :goto_21

    :cond_1c
    new-instance v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;

    invoke-direct {v5, v1, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;-><init>(Lcom/byd/lite/ui/ac/AcScheduleEngine;Lkotlin/coroutines/Continuation;)V

    :goto_21
    iget-object v0, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v6

    .line 439
    iget v7, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->label:I

    const-string v8, "last_result_at"

    const-string v9, " "

    const-string v10, "last_result"

    const-string v12, "ONCE"

    const-string v13, "last_finish_at"

    const-string v14, "ac schedule rearm failed"

    const/4 v15, 0x1

    const-string v11, "BYDLite"

    const/16 v16, 0x0

    if-eqz v7, :cond_7f

    if-ne v7, v15, :cond_77

    iget-wide v1, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->J$0:J

    iget v15, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->I$1:I

    iget v3, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->I$0:I

    iget-object v4, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->L$3:Ljava/lang/Object;

    check-cast v4, Landroid/os/PowerManager$WakeLock;

    iget-object v6, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->L$2:Ljava/lang/Object;

    check-cast v6, Landroid/content/BroadcastReceiver$PendingResult;

    iget-object v7, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->L$1:Ljava/lang/Object;

    check-cast v7, Landroid/content/Context;

    iget-object v5, v5, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->L$0:Ljava/lang/Object;

    check-cast v5, Lcom/byd/lite/ui/ac/AcScheduleEngine;

    :try_start_54
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_57
    .catchall {:try_start_54 .. :try_end_57} :catchall_6b

    move-object/from16 v20, v4

    move-object v4, v14

    move-object/from16 v41, v7

    move v7, v3

    move-object v3, v6

    move-object v6, v9

    move-object v9, v8

    move-object v8, v12

    move-wide/from16 v42, v1

    move-object v1, v5

    move-object/from16 v2, v41

    move-object v5, v13

    move-wide/from16 v12, v42

    goto/16 :goto_5a0

    :catchall_6b
    move-exception v0

    move-object/from16 v20, v4

    move-object v1, v5

    move-object v2, v7

    move-object v8, v12

    move-object v5, v13

    move-object v4, v14

    move v7, v3

    move-object v3, v6

    goto/16 :goto_740

    :cond_77
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7f
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 449
    :try_start_82
    const-string v0, "power"

    invoke-virtual {v2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v7, v0, Landroid/os/PowerManager;

    if-eqz v7, :cond_8f

    check-cast v0, Landroid/os/PowerManager;

    goto :goto_91

    :cond_8f
    move-object/from16 v0, v16

    :goto_91
    if-eqz v0, :cond_9a

    .line 450
    const-string v7, "bydlite:ac_schedule"

    invoke-virtual {v0, v15, v7}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object v0
    :try_end_99
    .catchall {:try_start_82 .. :try_end_99} :catchall_af

    goto :goto_9c

    :cond_9a
    move-object/from16 v0, v16

    :goto_9c
    if-eqz v0, :cond_ab

    move-object/from16 v18, v6

    const-wide/32 v6, 0x2bf20

    .line 451
    :try_start_a3
    invoke-virtual {v0, v6, v7}, Landroid/os/PowerManager$WakeLock;->acquire(J)V

    sget-object v6, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_a8
    .catchall {:try_start_a3 .. :try_end_a8} :catchall_a9

    goto :goto_ad

    :catchall_a9
    move-object v6, v0

    goto :goto_b3

    :cond_ab
    move-object/from16 v18, v6

    :goto_ad
    move-object v6, v0

    goto :goto_b5

    :catchall_af
    move-object/from16 v18, v6

    move-object/from16 v6, v16

    .line 452
    :goto_b3
    :try_start_b3
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_b5
    .catchall {:try_start_b3 .. :try_end_b5} :catchall_734

    .line 455
    :goto_b5
    :try_start_b5
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->loadAll(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 456
    move-object v7, v0

    check-cast v7, Ljava/lang/Iterable;

    .line 632
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_c0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v19
    :try_end_c4
    .catchall {:try_start_b5 .. :try_end_c4} :catchall_727

    if-eqz v19, :cond_e3

    :try_start_c6
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v20, v19

    check-cast v20, Lcom/byd/lite/ui/ac/AcItem;

    .line 456
    invoke-virtual/range {v20 .. v20}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v15
    :try_end_d2
    .catchall {:try_start_c6 .. :try_end_d2} :catchall_d7

    if-ne v15, v4, :cond_d5

    goto :goto_e5

    :cond_d5
    const/4 v15, 0x1

    goto :goto_c0

    :catchall_d7
    move-exception v0

    move-object/from16 v3, p2

    move v7, v4

    move-object/from16 v20, v6

    move-object v8, v12

    move-object v5, v13

    move-object v4, v14

    :goto_e0
    const/4 v15, 0x0

    goto/16 :goto_740

    :cond_e3
    move-object/from16 v19, v16

    :goto_e5
    :try_start_e5
    check-cast v19, Lcom/byd/lite/ui/ac/AcItem;
    :try_end_e7
    .catchall {:try_start_e5 .. :try_end_e7} :catchall_727

    if-nez v19, :cond_109

    .line 457
    :try_start_e9
    check-cast v0, Ljava/lang/Iterable;

    .line 634
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_ef
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_103

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v15, v7

    check-cast v15, Lcom/byd/lite/ui/ac/AcItem;

    .line 457
    invoke-virtual {v15}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v15

    if-eqz v15, :cond_ef

    goto :goto_105

    :cond_103
    move-object/from16 v7, v16

    .line 635
    :goto_105
    move-object/from16 v19, v7

    check-cast v19, Lcom/byd/lite/ui/ac/AcItem;
    :try_end_109
    .catchall {:try_start_e9 .. :try_end_109} :catchall_d7

    .line 458
    :cond_109
    const-string v0, "id="

    const-string v7, "last_plan"

    if-nez v19, :cond_20b

    .line 459
    :try_start_10f
    const-string v5, "skipped: no schedule"

    invoke-direct {v1, v2, v10, v5}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 460
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " not found"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v7, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_12b
    .catchall {:try_start_10f .. :try_end_12b} :catchall_d7

    .line 462
    :try_start_12b
    sget-object v5, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_12d
    .catchall {:try_start_12b .. :try_end_12d} :catchall_1ff

    .line 531
    :try_start_12d
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->loadAll(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 532
    move-object v7, v0

    check-cast v7, Ljava/lang/Iterable;

    .line 636
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_138
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_14c

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Lcom/byd/lite/ui/ac/AcItem;

    .line 532
    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v9

    if-ne v9, v4, :cond_138

    goto :goto_14e

    :cond_14c
    move-object/from16 v8, v16

    :goto_14e
    check-cast v8, Lcom/byd/lite/ui/ac/AcItem;

    if-nez v8, :cond_172

    .line 533
    move-object v4, v0

    check-cast v4, Ljava/lang/Iterable;

    .line 638
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_159
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_16e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lcom/byd/lite/ui/ac/AcItem;

    .line 533
    invoke-virtual {v8}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v8

    if-eqz v8, :cond_159

    move-object/from16 v16, v7

    .line 639
    :cond_16e
    move-object/from16 v8, v16

    check-cast v8, Lcom/byd/lite/ui/ac/AcItem;

    :cond_172
    if-eqz v8, :cond_1d5

    .line 534
    invoke-virtual {v8}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1d5

    invoke-virtual {v8}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v4

    if-eqz v4, :cond_1d5

    .line 535
    check-cast v0, Ljava/lang/Iterable;

    .line 640
    new-instance v4, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v0, v7}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v4, v7}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v4, Ljava/util/Collection;

    .line 641
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_197
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1d0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 642
    move-object v15, v7

    check-cast v15, Lcom/byd/lite/ui/ac/AcItem;

    .line 536
    invoke-virtual {v15}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v7

    invoke-virtual {v8}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v9

    if-ne v7, v9, :cond_1cc

    const/16 v27, 0x7fd

    const/16 v28, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v15 .. v28}, Lcom/byd/lite/ui/ac/AcItem;->copy$default(Lcom/byd/lite/ui/ac/AcItem;IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILjava/lang/Object;)Lcom/byd/lite/ui/ac/AcItem;

    move-result-object v15

    .line 642
    :cond_1cc
    invoke-interface {v4, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_197

    .line 643
    :cond_1d0
    check-cast v4, Ljava/util/List;

    .line 538
    invoke-static {v2, v4}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->saveAll(Landroid/content/Context;Ljava/util/List;)V

    .line 541
    :cond_1d5
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->apply(Landroid/content/Context;)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_1da
    .catchall {:try_start_12d .. :try_end_1da} :catchall_1db

    goto :goto_1df

    :catchall_1db
    move-exception v0

    .line 543
    invoke-static {v11, v14, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 545
    :goto_1df
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    invoke-direct {v1, v7, v8}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->fmt(J)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v13, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p2, :cond_1f4

    .line 547
    :try_start_1ec
    invoke-virtual/range {p2 .. p2}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_1f1
    .catchall {:try_start_1ec .. :try_end_1f1} :catchall_1f2

    goto :goto_1f4

    .line 548
    :catchall_1f2
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :cond_1f4
    :goto_1f4
    if-eqz v6, :cond_1fe

    .line 551
    :try_start_1f6
    invoke-virtual {v6}, Landroid/os/PowerManager$WakeLock;->release()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_1fb
    .catchall {:try_start_1f6 .. :try_end_1fb} :catchall_1fc

    goto :goto_1fe

    .line 552
    :catchall_1fc
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :cond_1fe
    :goto_1fe
    return-object v5

    :catchall_1ff
    move-exception v0

    move-object/from16 v3, p2

    move v7, v4

    move-object/from16 v20, v6

    move-object v8, v12

    move-object v5, v13

    move-object v4, v14

    :goto_208
    const/4 v15, 0x1

    goto/16 :goto_740

    .line 464
    :cond_20b
    :try_start_20b
    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v15
    :try_end_20f
    .catchall {:try_start_20b .. :try_end_20f} :catchall_727

    move-object/from16 v20, v6

    :try_start_211
    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v6

    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getAction()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v22, v5

    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getHour()I

    move-result v5

    move-object/from16 v23, v8

    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getMinute()I

    move-result v8

    move-object/from16 v24, v9

    .line 465
    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object v9
    :try_end_22b
    .catchall {:try_start_211 .. :try_end_22b} :catchall_724

    move-object/from16 v25, v13

    :try_start_22d
    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getDurationMin()I

    move-result v13
    :try_end_231
    .catchall {:try_start_22d .. :try_end_231} :catchall_71d

    move-object/from16 v26, v14

    :try_start_233
    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getTempC()I

    move-result v14
    :try_end_237
    .catchall {:try_start_233 .. :try_end_237} :catchall_715

    move-object/from16 v27, v12

    :try_start_239
    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getCycleMode()I

    move-result v12
    :try_end_23d
    .catchall {:try_start_239 .. :try_end_23d} :catchall_70c

    :try_start_23d
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " enabled="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, " action="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " time="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ":"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " repeat="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " dur="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " temp="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "C cycle="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 466
    invoke-direct {v1, v2, v7, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 467
    const-string v3, "last_item_id"

    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v2, v3, v4}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 468
    const-string v3, "last_action"

    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getAction()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v2, v3, v4}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 469
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "ac schedule plan "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 470
    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v0
    :try_end_2bd
    .catchall {:try_start_23d .. :try_end_2bd} :catchall_708

    if-nez v0, :cond_3bd

    .line 471
    :try_start_2bf
    const-string v0, "skipped: enabled=false"

    invoke-direct {v1, v2, v10, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2c4
    .catchall {:try_start_2bf .. :try_end_2c4} :catchall_3b0

    .line 473
    :try_start_2c4
    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_2c6
    .catchall {:try_start_2c4 .. :try_end_2c6} :catchall_3a3

    .line 531
    :try_start_2c6
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->loadAll(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 532
    move-object v4, v0

    check-cast v4, Ljava/lang/Iterable;

    .line 644
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2d1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2e7

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lcom/byd/lite/ui/ac/AcItem;

    .line 532
    invoke-virtual {v6}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v6

    move/from16 v7, p4

    if-ne v6, v7, :cond_2d1

    goto :goto_2e9

    :cond_2e7
    move-object/from16 v5, v16

    :goto_2e9
    check-cast v5, Lcom/byd/lite/ui/ac/AcItem;

    if-nez v5, :cond_30d

    .line 533
    move-object v4, v0

    check-cast v4, Ljava/lang/Iterable;

    .line 646
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2f4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_309

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lcom/byd/lite/ui/ac/AcItem;

    .line 533
    invoke-virtual {v6}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v6

    if-eqz v6, :cond_2f4

    move-object/from16 v16, v5

    .line 647
    :cond_309
    move-object/from16 v5, v16

    check-cast v5, Lcom/byd/lite/ui/ac/AcItem;

    :cond_30d
    if-eqz v5, :cond_375

    .line 534
    invoke-virtual {v5}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object v4

    move-object/from16 v8, v27

    invoke-static {v4, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_375

    invoke-virtual {v5}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v4

    if-eqz v4, :cond_375

    .line 535
    check-cast v0, Ljava/lang/Iterable;

    .line 648
    new-instance v4, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v0, v7}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v4, Ljava/util/Collection;

    .line 649
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_334
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_370

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 650
    move-object/from16 v27, v6

    check-cast v27, Lcom/byd/lite/ui/ac/AcItem;

    .line 536
    invoke-virtual/range {v27 .. v27}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v6

    invoke-virtual {v5}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v7

    if-ne v6, v7, :cond_36a

    const/16 v39, 0x7fd

    const/16 v40, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-static/range {v27 .. v40}, Lcom/byd/lite/ui/ac/AcItem;->copy$default(Lcom/byd/lite/ui/ac/AcItem;IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILjava/lang/Object;)Lcom/byd/lite/ui/ac/AcItem;

    move-result-object v27

    :cond_36a
    move-object/from16 v6, v27

    .line 650
    invoke-interface {v4, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_334

    .line 651
    :cond_370
    check-cast v4, Ljava/util/List;

    .line 538
    invoke-static {v2, v4}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->saveAll(Landroid/content/Context;Ljava/util/List;)V

    .line 541
    :cond_375
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->apply(Landroid/content/Context;)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_37a
    .catchall {:try_start_2c6 .. :try_end_37a} :catchall_37b

    goto :goto_381

    :catchall_37b
    move-exception v0

    move-object/from16 v4, v26

    .line 543
    invoke-static {v11, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 545
    :goto_381
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-direct {v1, v4, v5}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->fmt(J)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v5, v25

    invoke-direct {v1, v2, v5, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p2, :cond_398

    .line 547
    :try_start_390
    invoke-virtual/range {p2 .. p2}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_395
    .catchall {:try_start_390 .. :try_end_395} :catchall_396

    goto :goto_398

    .line 548
    :catchall_396
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :cond_398
    :goto_398
    if-eqz v20, :cond_3a2

    .line 551
    :try_start_39a
    invoke-virtual/range {v20 .. v20}, Landroid/os/PowerManager$WakeLock;->release()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_39f
    .catchall {:try_start_39a .. :try_end_39f} :catchall_3a0

    goto :goto_3a2

    .line 552
    :catchall_3a0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :cond_3a2
    :goto_3a2
    return-object v3

    :catchall_3a3
    move-exception v0

    move/from16 v7, p4

    move-object/from16 v5, v25

    move-object/from16 v4, v26

    move-object/from16 v8, v27

    :goto_3ac
    move-object/from16 v3, p2

    goto/16 :goto_208

    :catchall_3b0
    move-exception v0

    move/from16 v7, p4

    move-object/from16 v5, v25

    move-object/from16 v4, v26

    move-object/from16 v8, v27

    :goto_3b9
    move-object/from16 v3, p2

    goto/16 :goto_e0

    :cond_3bd
    move/from16 v7, p4

    move-object/from16 v5, v25

    move-object/from16 v4, v26

    move-object/from16 v8, v27

    .line 476
    :try_start_3c5
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v0, v2}, Lcom/byd/lite/data/CarController;->ensureInit(Landroid/content/Context;)V

    .line 477
    const-string v0, "last_busy_before"
    :try_end_3cc
    .catchall {:try_start_3c5 .. :try_end_3cc} :catchall_706

    .line 478
    :try_start_3cc
    sget-object v3, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v3}, Lcom/byd/lite/data/CarController;->getBusy()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v3

    invoke-interface {v3}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v3
    :try_end_3e0
    .catchall {:try_start_3cc .. :try_end_3e0} :catchall_3e1

    goto :goto_3e3

    .line 480
    :catchall_3e1
    :try_start_3e1
    const-string v3, "?"

    .line 477
    :goto_3e3
    invoke-direct {v1, v2, v0, v3}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 482
    const-string v0, "last_pre_status"
    :try_end_3e8
    .catchall {:try_start_3e1 .. :try_end_3e8} :catchall_706

    .line 483
    :try_start_3e8
    sget-object v3, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v3}, Lcom/byd/lite/data/CarController;->getStatus()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v3

    invoke-interface {v3}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;
    :try_end_3f4
    .catchall {:try_start_3e8 .. :try_end_3f4} :catchall_3f5

    goto :goto_3f7

    .line 485
    :catchall_3f5
    :try_start_3f5
    const-string v3, ""

    .line 482
    :goto_3f7
    invoke-direct {v1, v2, v0, v3}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 490
    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getAction()Ljava/lang/String;

    move-result-object v0

    .line 491
    const-string v3, "LOCK"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3
    :try_end_404
    .catchall {:try_start_3f5 .. :try_end_404} :catchall_706

    if-eqz v3, :cond_40d

    .line 492
    :try_start_406
    sget-object v0, Lcom/byd/lite/data/ControlCommand;->LOCK:Lcom/byd/lite/data/ControlCommand;
    :try_end_408
    .catchall {:try_start_406 .. :try_end_408} :catchall_40b

    :goto_408
    move-object/from16 v3, v16

    goto :goto_42a

    :catchall_40b
    move-exception v0

    goto :goto_3b9

    .line 495
    :cond_40d
    :try_start_40d
    const-string v3, "UNLOCK"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0
    :try_end_413
    .catchall {:try_start_40d .. :try_end_413} :catchall_706

    if-eqz v0, :cond_418

    .line 496
    :try_start_415
    sget-object v0, Lcom/byd/lite/data/ControlCommand;->UNLOCK:Lcom/byd/lite/data/ControlCommand;
    :try_end_417
    .catchall {:try_start_415 .. :try_end_417} :catchall_40b

    goto :goto_408

    .line 500
    :cond_418
    :try_start_418
    sget-object v0, Lcom/byd/lite/data/ControlCommand;->AC_ON:Lcom/byd/lite/data/ControlCommand;

    .line 501
    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getTempC()I

    move-result v3

    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getCycleMode()I

    move-result v6

    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getDurationMin()I

    move-result v9

    invoke-static {v3, v6, v9}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->acOnParams(III)Lorg/json/JSONObject;

    move-result-object v3

    .line 504
    :goto_42a
    const-string v6, "last_duration_min"

    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getDurationMin()I

    move-result v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v1, v2, v6, v9}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 505
    const-string v6, "last_time_span"

    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getDurationMin()I

    move-result v9

    invoke-static {v9}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->span(I)I

    move-result v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v1, v2, v6, v9}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 506
    const-string v6, "last_params"
    :try_end_44a
    .catchall {:try_start_418 .. :try_end_44a} :catchall_706

    const-string v9, "{}"

    if-eqz v3, :cond_454

    :try_start_44e
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v12
    :try_end_452
    .catchall {:try_start_44e .. :try_end_452} :catchall_40b

    if-nez v12, :cond_455

    :cond_454
    move-object v12, v9

    :cond_455
    :try_start_455
    invoke-direct {v1, v2, v6, v12}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 507
    invoke-virtual/range {v19 .. v19}, Lcom/byd/lite/ui/ac/AcItem;->getAction()Ljava/lang/String;

    move-result-object v6
    :try_end_45c
    .catchall {:try_start_455 .. :try_end_45c} :catchall_706

    if-eqz v3, :cond_466

    :try_start_45e
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v12
    :try_end_462
    .catchall {:try_start_45e .. :try_end_462} :catchall_40b

    if-nez v12, :cond_465

    goto :goto_466

    :cond_465
    move-object v9, v12

    :cond_466
    :goto_466
    :try_start_466
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "ac schedule send "

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v6, v24

    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v11, v9}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_482
    .catchall {:try_start_466 .. :try_end_482} :catchall_706

    if-eqz p3, :cond_570

    .line 510
    :try_start_484
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    invoke-direct {v1, v12, v13}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->fmt(J)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v9, v23

    invoke-direct {v1, v2, v9, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 511
    const-string v0, "dry_run: skipped send"

    invoke-direct {v1, v2, v10, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_496
    .catchall {:try_start_484 .. :try_end_496} :catchall_40b

    .line 513
    :try_start_496
    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_498
    .catchall {:try_start_496 .. :try_end_498} :catchall_56d

    .line 531
    :try_start_498
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->loadAll(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 532
    move-object v6, v0

    check-cast v6, Ljava/lang/Iterable;

    .line 652
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_4a3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_4b7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Lcom/byd/lite/ui/ac/AcItem;

    .line 532
    invoke-virtual {v10}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v10

    if-ne v10, v7, :cond_4a3

    goto :goto_4b9

    :cond_4b7
    move-object/from16 v9, v16

    :goto_4b9
    check-cast v9, Lcom/byd/lite/ui/ac/AcItem;

    if-nez v9, :cond_4dd

    .line 533
    move-object v6, v0

    check-cast v6, Ljava/lang/Iterable;

    .line 654
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_4c4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_4d9

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, Lcom/byd/lite/ui/ac/AcItem;

    .line 533
    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v9

    if-eqz v9, :cond_4c4

    move-object/from16 v16, v7

    .line 655
    :cond_4d9
    move-object/from16 v9, v16

    check-cast v9, Lcom/byd/lite/ui/ac/AcItem;

    :cond_4dd
    if-eqz v9, :cond_543

    .line 534
    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_543

    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v6

    if-eqz v6, :cond_543

    .line 535
    check-cast v0, Ljava/lang/Iterable;

    .line 656
    new-instance v6, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v0, v7}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v6, Ljava/util/Collection;

    .line 657
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_502
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_53e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 658
    move-object/from16 v21, v7

    check-cast v21, Lcom/byd/lite/ui/ac/AcItem;

    .line 536
    invoke-virtual/range {v21 .. v21}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v7

    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v8

    if-ne v7, v8, :cond_538

    const/16 v33, 0x7fd

    const/16 v34, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-static/range {v21 .. v34}, Lcom/byd/lite/ui/ac/AcItem;->copy$default(Lcom/byd/lite/ui/ac/AcItem;IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILjava/lang/Object;)Lcom/byd/lite/ui/ac/AcItem;

    move-result-object v21

    :cond_538
    move-object/from16 v7, v21

    .line 658
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_502

    .line 659
    :cond_53e
    check-cast v6, Ljava/util/List;

    .line 538
    invoke-static {v2, v6}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->saveAll(Landroid/content/Context;Ljava/util/List;)V

    .line 541
    :cond_543
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->apply(Landroid/content/Context;)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_548
    .catchall {:try_start_498 .. :try_end_548} :catchall_549

    goto :goto_54d

    :catchall_549
    move-exception v0

    .line 543
    invoke-static {v11, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 545
    :goto_54d
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-direct {v1, v6, v7}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->fmt(J)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v5, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p2, :cond_562

    .line 547
    :try_start_55a
    invoke-virtual/range {p2 .. p2}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_55f
    .catchall {:try_start_55a .. :try_end_55f} :catchall_560

    goto :goto_562

    .line 548
    :catchall_560
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :cond_562
    :goto_562
    if-eqz v20, :cond_56c

    .line 551
    :try_start_564
    invoke-virtual/range {v20 .. v20}, Landroid/os/PowerManager$WakeLock;->release()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_569
    .catchall {:try_start_564 .. :try_end_569} :catchall_56a

    goto :goto_56c

    .line 552
    :catchall_56a
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :cond_56c
    :goto_56c
    return-object v3

    :catchall_56d
    move-exception v0

    goto/16 :goto_3ac

    :cond_570
    move-object/from16 v9, v23

    .line 515
    :try_start_572
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    .line 516
    sget-object v14, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    move-object/from16 v15, v22

    iput-object v1, v15, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->L$0:Ljava/lang/Object;

    iput-object v2, v15, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->L$1:Ljava/lang/Object;

    move-object/from16 v1, p2

    iput-object v1, v15, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->L$2:Ljava/lang/Object;
    :try_end_582
    .catchall {:try_start_572 .. :try_end_582} :catchall_706

    move-object/from16 v1, v20

    :try_start_584
    iput-object v1, v15, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->L$3:Ljava/lang/Object;

    iput v7, v15, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->I$0:I
    :try_end_588
    .catchall {:try_start_584 .. :try_end_588} :catchall_702

    move-object/from16 v20, v1

    const/4 v1, 0x0

    :try_start_58b
    iput v1, v15, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->I$1:I

    iput-wide v12, v15, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->J$0:J

    const/4 v1, 0x1

    iput v1, v15, Lcom/byd/lite/ui/ac/AcScheduleEngine$runItem$1;->label:I

    invoke-virtual {v14, v0, v3, v15}, Lcom/byd/lite/data/CarController;->send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0
    :try_end_596
    .catchall {:try_start_58b .. :try_end_596} :catchall_706

    move-object/from16 v1, v18

    if-ne v0, v1, :cond_59b

    return-object v1

    :cond_59b
    const/4 v15, 0x0

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    .line 439
    :goto_5a0
    :try_start_5a0
    check-cast v0, Lcom/byd/lite/data/ControlResult;

    .line 517
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17
    :try_end_5a6
    .catchall {:try_start_5a0 .. :try_end_5a6} :catchall_6fe

    sub-long v12, v17, v12

    .line 518
    const-string v14, "null"

    if-eqz v0, :cond_5c1

    :try_start_5ac
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v17

    if-eqz v17, :cond_5c1

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v17

    if-nez v17, :cond_5b9

    goto :goto_5c1

    :cond_5b9
    move-object/from16 p0, v0

    move-object/from16 v0, v17

    goto :goto_5c4

    :catchall_5be
    move-exception v0

    goto/16 :goto_740

    :cond_5c1
    :goto_5c1
    move-object/from16 p0, v0

    move-object v0, v14

    :goto_5c4
    if-eqz p0, :cond_5cf

    .line 519
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v17
    :try_end_5ca
    .catchall {:try_start_5ac .. :try_end_5ca} :catchall_5be

    if-nez v17, :cond_5cd

    goto :goto_5cf

    :cond_5cd
    move-object/from16 v14, v17

    :cond_5cf
    :goto_5cf
    move-object/from16 p0, v3

    move-object/from16 v26, v4

    .line 520
    :try_start_5d3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-direct {v1, v3, v4}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->fmt(J)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v2, v9, v3}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 521
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v2, v10, v3}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 522
    const-string v3, "last_cost_ms"

    invoke-static {v12, v13}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v2, v3, v4}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 523
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "ac schedule result "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v4, "ms "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_61e
    .catchall {:try_start_5d3 .. :try_end_61e} :catchall_6f7

    .line 531
    :try_start_61e
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->loadAll(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 532
    move-object v3, v0

    check-cast v3, Ljava/lang/Iterable;

    .line 660
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_629
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_63d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Lcom/byd/lite/ui/ac/AcItem;

    .line 532
    invoke-virtual {v6}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v6

    if-ne v6, v7, :cond_629

    goto :goto_63f

    :cond_63d
    move-object/from16 v4, v16

    :goto_63f
    check-cast v4, Lcom/byd/lite/ui/ac/AcItem;

    if-nez v4, :cond_663

    .line 533
    move-object v3, v0

    check-cast v3, Ljava/lang/Iterable;

    .line 662
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_64a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_65f

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Lcom/byd/lite/ui/ac/AcItem;

    .line 533
    invoke-virtual {v6}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v6

    if-eqz v6, :cond_64a

    move-object/from16 v16, v4

    .line 663
    :cond_65f
    move-object/from16 v4, v16

    check-cast v4, Lcom/byd/lite/ui/ac/AcItem;

    :cond_663
    if-eqz v4, :cond_6c9

    .line 534
    invoke-virtual {v4}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6c9

    invoke-virtual {v4}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v3

    if-eqz v3, :cond_6c9

    .line 535
    check-cast v0, Ljava/lang/Iterable;

    .line 664
    new-instance v3, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v0, v7}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v3, Ljava/util/Collection;

    .line 665
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_688
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_6c4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 666
    move-object/from16 v27, v6

    check-cast v27, Lcom/byd/lite/ui/ac/AcItem;

    .line 536
    invoke-virtual/range {v27 .. v27}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v6

    invoke-virtual {v4}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v7

    if-ne v6, v7, :cond_6be

    const/16 v39, 0x7fd

    const/16 v40, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-static/range {v27 .. v40}, Lcom/byd/lite/ui/ac/AcItem;->copy$default(Lcom/byd/lite/ui/ac/AcItem;IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILjava/lang/Object;)Lcom/byd/lite/ui/ac/AcItem;

    move-result-object v27

    :cond_6be
    move-object/from16 v6, v27

    .line 666
    invoke-interface {v3, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_688

    .line 667
    :cond_6c4
    check-cast v3, Ljava/util/List;

    .line 538
    invoke-static {v2, v3}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->saveAll(Landroid/content/Context;Ljava/util/List;)V

    .line 541
    :cond_6c9
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->apply(Landroid/content/Context;)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_6ce
    .catchall {:try_start_61e .. :try_end_6ce} :catchall_6cf

    goto :goto_6d5

    :catchall_6cf
    move-exception v0

    move-object/from16 v4, v26

    .line 543
    invoke-static {v11, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 545
    :goto_6d5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-direct {v1, v3, v4}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->fmt(J)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v5, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p0, :cond_6ea

    .line 547
    :try_start_6e2
    invoke-virtual/range {p0 .. p0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_6e7
    .catchall {:try_start_6e2 .. :try_end_6e7} :catchall_6e8

    goto :goto_6ea

    .line 548
    :catchall_6e8
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :cond_6ea
    :goto_6ea
    if-eqz v20, :cond_83d

    .line 551
    :try_start_6ec
    invoke-virtual/range {v20 .. v20}, Landroid/os/PowerManager$WakeLock;->release()V

    :goto_6ef
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_6f1
    .catchall {:try_start_6ec .. :try_end_6f1} :catchall_6f3

    goto/16 :goto_83d

    .line 552
    :catchall_6f3
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    goto/16 :goto_83d

    :catchall_6f7
    move-exception v0

    move-object/from16 v4, v26

    move-object/from16 v3, p0

    goto/16 :goto_740

    :catchall_6fe
    move-exception v0

    move-object/from16 p0, v3

    goto :goto_740

    :catchall_702
    move-exception v0

    move-object/from16 v20, v1

    goto :goto_72e

    :catchall_706
    move-exception v0

    goto :goto_72e

    :catchall_708
    move-exception v0

    move/from16 v7, p4

    goto :goto_70e

    :catchall_70c
    move-exception v0

    move v7, v4

    :goto_70e
    move-object/from16 v5, v25

    move-object/from16 v4, v26

    move-object/from16 v8, v27

    goto :goto_72e

    :catchall_715
    move-exception v0

    move v7, v4

    move-object v8, v12

    move-object/from16 v5, v25

    move-object/from16 v4, v26

    goto :goto_72e

    :catchall_71d
    move-exception v0

    move v7, v4

    move-object v8, v12

    move-object v4, v14

    move-object/from16 v5, v25

    goto :goto_72e

    :catchall_724
    move-exception v0

    move v7, v4

    goto :goto_72b

    :catchall_727
    move-exception v0

    move v7, v4

    move-object/from16 v20, v6

    :goto_72b
    move-object v8, v12

    move-object v5, v13

    move-object v4, v14

    :goto_72e
    const/4 v15, 0x0

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    goto :goto_740

    :catchall_734
    move-exception v0

    move v7, v4

    move-object v8, v12

    move-object v5, v13

    move-object v4, v14

    const/4 v15, 0x0

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v20, v6

    .line 526
    :goto_740
    :try_start_740
    const-string v6, "ac schedule exception"

    invoke-static {v11, v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 527
    const-string v6, "last_error"

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, ": "

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v6, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_76a
    .catchall {:try_start_740 .. :try_end_76a} :catchall_840

    if-eqz v15, :cond_817

    .line 531
    :try_start_76c
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->loadAll(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 532
    move-object v6, v0

    check-cast v6, Ljava/lang/Iterable;

    .line 668
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_777
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_78b

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Lcom/byd/lite/ui/ac/AcItem;

    .line 532
    invoke-virtual {v10}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v10

    if-ne v10, v7, :cond_777

    goto :goto_78d

    :cond_78b
    move-object/from16 v9, v16

    :goto_78d
    check-cast v9, Lcom/byd/lite/ui/ac/AcItem;

    if-nez v9, :cond_7b1

    .line 533
    move-object v6, v0

    check-cast v6, Ljava/lang/Iterable;

    .line 670
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_798
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7ad

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, Lcom/byd/lite/ui/ac/AcItem;

    .line 533
    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v9

    if-eqz v9, :cond_798

    move-object/from16 v16, v7

    .line 671
    :cond_7ad
    move-object/from16 v9, v16

    check-cast v9, Lcom/byd/lite/ui/ac/AcItem;

    :cond_7b1
    if-eqz v9, :cond_817

    .line 534
    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_817

    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v6

    if-eqz v6, :cond_817

    .line 535
    check-cast v0, Ljava/lang/Iterable;

    .line 672
    new-instance v6, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v0, v7}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v6, Ljava/util/Collection;

    .line 673
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7d6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_812

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 674
    move-object/from16 v21, v7

    check-cast v21, Lcom/byd/lite/ui/ac/AcItem;

    .line 536
    invoke-virtual/range {v21 .. v21}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v7

    invoke-virtual {v9}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v8

    if-ne v7, v8, :cond_80c

    const/16 v33, 0x7fd

    const/16 v34, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-static/range {v21 .. v34}, Lcom/byd/lite/ui/ac/AcItem;->copy$default(Lcom/byd/lite/ui/ac/AcItem;IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILjava/lang/Object;)Lcom/byd/lite/ui/ac/AcItem;

    move-result-object v21

    :cond_80c
    move-object/from16 v7, v21

    .line 674
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_7d6

    .line 675
    :cond_812
    check-cast v6, Ljava/util/List;

    .line 538
    invoke-static {v2, v6}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->saveAll(Landroid/content/Context;Ljava/util/List;)V

    .line 541
    :cond_817
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->apply(Landroid/content/Context;)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_81c
    .catchall {:try_start_76c .. :try_end_81c} :catchall_81d

    goto :goto_821

    :catchall_81d
    move-exception v0

    .line 543
    invoke-static {v11, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 545
    :goto_821
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-direct {v1, v6, v7}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->fmt(J)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v5, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v3, :cond_836

    .line 547
    :try_start_82e
    invoke-virtual {v3}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_833
    .catchall {:try_start_82e .. :try_end_833} :catchall_834

    goto :goto_836

    .line 548
    :catchall_834
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :cond_836
    :goto_836
    if-eqz v20, :cond_83d

    .line 551
    :try_start_838
    invoke-virtual/range {v20 .. v20}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_83b
    .catchall {:try_start_838 .. :try_end_83b} :catchall_6f3

    goto/16 :goto_6ef

    .line 555
    :cond_83d
    :goto_83d
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    :catchall_840
    move-exception v0

    move-object v6, v0

    if-eqz v15, :cond_8ef

    .line 531
    :try_start_844
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->loadAll(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 532
    move-object v9, v0

    check-cast v9, Ljava/lang/Iterable;

    .line 676
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_84f
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_863

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    move-object v12, v10

    check-cast v12, Lcom/byd/lite/ui/ac/AcItem;

    .line 532
    invoke-virtual {v12}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v12

    if-ne v12, v7, :cond_84f

    goto :goto_865

    :cond_863
    move-object/from16 v10, v16

    :goto_865
    check-cast v10, Lcom/byd/lite/ui/ac/AcItem;

    if-nez v10, :cond_889

    .line 533
    move-object v7, v0

    check-cast v7, Ljava/lang/Iterable;

    .line 678
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_870
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_885

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Lcom/byd/lite/ui/ac/AcItem;

    .line 533
    invoke-virtual {v10}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v10

    if-eqz v10, :cond_870

    move-object/from16 v16, v9

    .line 679
    :cond_885
    move-object/from16 v10, v16

    check-cast v10, Lcom/byd/lite/ui/ac/AcItem;

    :cond_889
    if-eqz v10, :cond_8ef

    .line 534
    invoke-virtual {v10}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8ef

    invoke-virtual {v10}, Lcom/byd/lite/ui/ac/AcItem;->getEnabled()Z

    move-result v7

    if-eqz v7, :cond_8ef

    .line 535
    check-cast v0, Ljava/lang/Iterable;

    .line 680
    new-instance v7, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-static {v0, v8}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v7, Ljava/util/Collection;

    .line 681
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8ae
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_8ea

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 682
    move-object/from16 v21, v8

    check-cast v21, Lcom/byd/lite/ui/ac/AcItem;

    .line 536
    invoke-virtual/range {v21 .. v21}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v8

    invoke-virtual {v10}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v9

    if-ne v8, v9, :cond_8e4

    const/16 v33, 0x7fd

    const/16 v34, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-static/range {v21 .. v34}, Lcom/byd/lite/ui/ac/AcItem;->copy$default(Lcom/byd/lite/ui/ac/AcItem;IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILjava/lang/Object;)Lcom/byd/lite/ui/ac/AcItem;

    move-result-object v21

    :cond_8e4
    move-object/from16 v8, v21

    .line 682
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_8ae

    .line 683
    :cond_8ea
    check-cast v7, Ljava/util/List;

    .line 538
    invoke-static {v2, v7}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->saveAll(Landroid/content/Context;Ljava/util/List;)V

    .line 541
    :cond_8ef
    invoke-static {v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->apply(Landroid/content/Context;)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_8f4
    .catchall {:try_start_844 .. :try_end_8f4} :catchall_8f5

    goto :goto_8f9

    :catchall_8f5
    move-exception v0

    .line 543
    invoke-static {v11, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 545
    :goto_8f9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    invoke-direct {v1, v7, v8}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->fmt(J)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v5, v0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->putDiag(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v3, :cond_90e

    .line 547
    :try_start_906
    invoke-virtual {v3}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_90b
    .catchall {:try_start_906 .. :try_end_90b} :catchall_90c

    goto :goto_90e

    .line 548
    :catchall_90c
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :cond_90e
    :goto_90e
    if-eqz v20, :cond_918

    .line 551
    :try_start_910
    invoke-virtual/range {v20 .. v20}, Landroid/os/PowerManager$WakeLock;->release()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_915
    .catchall {:try_start_910 .. :try_end_915} :catchall_916

    goto :goto_918

    .line 552
    :catchall_916
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    :cond_918
    :goto_918
    throw v6
.end method

.method public static final declared-synchronized saveAll(Landroid/content/Context;Ljava/util/List;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/byd/lite/ui/ac/AcItem;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    const-class v0, Lcom/byd/lite/ui/ac/AcScheduleEngine;

    monitor-enter v0

    :try_start_3
    const-string v1, "context"

    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "items"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 191
    check-cast p1, Ljava/lang/Iterable;

    .line 593
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_18
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/byd/lite/ui/ac/AcItem;

    .line 191
    sget-object v3, Lcom/byd/lite/ui/ac/AcScheduleEngine;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    invoke-direct {v3, v2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->itemToJson(Lcom/byd/lite/ui/ac/AcItem;)Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_18

    .line 192
    :cond_2e
    const-string p1, "byd_lite_ac_schedule"

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 193
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p1, "items"

    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p0, p1, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_46
    .catchall {:try_start_3 .. :try_end_46} :catchall_48

    .line 194
    monitor-exit v0

    return-void

    :catchall_48
    move-exception p0

    :try_start_49
    monitor-exit v0
    :try_end_4a
    .catchall {:try_start_49 .. :try_end_4a} :catchall_48

    throw p0
.end method

.method public static final saveRemoteDefaults(Landroid/content/Context;Lcom/byd/lite/ui/ac/RemoteAcDefaults;)V
    .registers 5
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    const-string v0, "context"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "d"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    const-string v0, "byd_lite_ac_defaults"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 222
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 223
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getTempC()I

    move-result v0

    const/16 v1, 0x10

    const/16 v2, 0x20

    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v0

    const-string v1, "tempC"

    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 224
    const-string v0, "durationMin"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getDurationMin()I

    move-result v1

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 225
    const-string v0, "cycleMode"

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->getCycleMode()I

    move-result p1

    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 226
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public static final span(I)I
    .registers 2
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    const/16 v0, 0xa

    if-gt p0, v0, :cond_6

    const/4 p0, 0x1

    return p0

    :cond_6
    const/16 v0, 0xf

    if-gt p0, v0, :cond_c

    const/4 p0, 0x2

    return p0

    :cond_c
    const/16 v0, 0x14

    if-gt p0, v0, :cond_12

    const/4 p0, 0x3

    return p0

    :cond_12
    const/16 v0, 0x19

    if-gt p0, v0, :cond_18

    const/4 p0, 0x4

    return p0

    :cond_18
    const/4 p0, 0x5

    return p0
.end method

.method public static final timePointsOf(Lcom/byd/lite/ui/ac/AcItem;)Ljava/util/List;
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/ui/ac/AcItem;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    const-string v0, "item"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 276
    invoke-virtual {p0}, Lcom/byd/lite/ui/ac/AcItem;->getTimes()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 596
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    check-cast v1, Ljava/util/Collection;

    .line 597
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_16
    :goto_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_31

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    if-ltz v3, :cond_16

    const/16 v4, 0x5a0

    if-ge v3, v4, :cond_16

    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_16

    .line 598
    :cond_31
    check-cast v1, Ljava/util/List;

    .line 596
    check-cast v1, Ljava/lang/Iterable;

    .line 276
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    .line 277
    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_49

    return-object v0

    .line 278
    :cond_49
    invoke-virtual {p0}, Lcom/byd/lite/ui/ac/AcItem;->getHour()I

    move-result v0

    const/16 v1, 0x17

    const/4 v2, 0x0

    invoke-static {v0, v2, v1}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v0

    mul-int/lit8 v0, v0, 0x3c

    invoke-virtual {p0}, Lcom/byd/lite/ui/ac/AcItem;->getMinute()I

    move-result p0

    const/16 v1, 0x3b

    invoke-static {p0, v2, v1}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p0

    add-int/2addr v0, p0

    .line 279
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static final upcoming(Lcom/byd/lite/ui/ac/AcItem;J)Ljava/util/List;
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/ui/ac/AcItem;",
            "J)",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    const-string v0, "item"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 312
    invoke-static {p0}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->timePointsOf(Lcom/byd/lite/ui/ac/AcItem;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 599
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v1, Ljava/util/Collection;

    .line 600
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 601
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    .line 312
    sget-object v3, Lcom/byd/lite/ui/ac/AcScheduleEngine;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleEngine;

    invoke-direct {v3, p0, v2, p1, p2}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->nextTriggerAt(Lcom/byd/lite/ui/ac/AcItem;IJ)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    .line 601
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1c

    .line 602
    :cond_3a
    check-cast v1, Ljava/util/List;

    .line 599
    check-cast v1, Ljava/lang/Iterable;

    .line 312
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final actionLabel(Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    const-string p0, "action"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 570
    const-string p0, "LOCK"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_10

    const-string p0, "\u8f66\u95e8\u4e0a\u9501"

    return-object p0

    .line 571
    :cond_10
    const-string p0, "UNLOCK"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1b

    const-string p0, "\u8f66\u95e8\u89e3\u9501"

    return-object p0

    .line 572
    :cond_1b
    const-string p0, "\u5f00\u542f\u7a7a\u8c03"

    return-object p0
.end method

.method public final newId(Ljava/util/List;)I
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/byd/lite/ui/ac/AcItem;",
            ">;)I"
        }
    .end annotation

    const-string p0, "items"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-nez p1, :cond_13

    const/4 p0, 0x0

    goto :goto_42

    :cond_13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/byd/lite/ui/ac/AcItem;

    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    check-cast p1, Ljava/lang/Comparable;

    :cond_23
    :goto_23
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_41

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/byd/lite/ui/ac/AcItem;

    invoke-virtual {v0}, Lcom/byd/lite/ui/ac/AcItem;->getId()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    check-cast v0, Ljava/lang/Comparable;

    invoke-interface {p1, v0}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result v1

    if-gez v1, :cond_23

    move-object p1, v0

    goto :goto_23

    :cond_41
    move-object p0, p1

    :goto_42
    check-cast p0, Ljava/lang/Integer;

    if-eqz p0, :cond_4b

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    goto :goto_4c

    :cond_4b
    const/4 p0, 0x0

    :goto_4c
    add-int/lit8 p0, p0, 0x1

    return p0
.end method

.method public final nextTrigger(Lcom/byd/lite/ui/ac/AcItem;J)J
    .registers 12

    const-string v0, "item"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 302
    invoke-static {p1}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->timePointsOf(Lcom/byd/lite/ui/ac/AcItem;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-wide v1, 0x7fffffffffffffffL

    move-wide v3, v1

    :cond_13
    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    .line 303
    invoke-direct {p0, p1, v5, p2, p3}, Lcom/byd/lite/ui/ac/AcScheduleEngine;->nextTriggerAt(Lcom/byd/lite/ui/ac/AcItem;IJ)J

    move-result-wide v5

    cmp-long v7, v5, v3

    if-gez v7, :cond_13

    move-wide v3, v5

    goto :goto_13

    :cond_2d
    cmp-long p0, v3, v1

    if-nez p0, :cond_32

    return-wide p2

    :cond_32
    return-wide v3
.end method

.method public final repeatLabel(Lcom/byd/lite/ui/ac/AcItem;)Ljava/lang/String;
    .registers 11

    const-string p0, "item"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 557
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_94

    goto/16 :goto_8f

    :sswitch_12
    const-string v0, "CUSTOM"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1c

    goto/16 :goto_8f

    .line 563
    :cond_1c
    const-string v5, "\u516d"

    const-string v6, "\u65e5"

    const-string v0, "\u4e00"

    const-string v1, "\u4e8c"

    const-string v2, "\u4e09"

    const-string v3, "\u56db"

    const-string v4, "\u4e94"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    move-result-object p0

    .line 564
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getWeekdays()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    move-object v0, p1

    check-cast v0, Ljava/lang/Iterable;

    const-string p1, ""

    move-object v1, p1

    check-cast v1, Ljava/lang/CharSequence;

    new-instance v6, Lcom/byd/lite/ui/ac/AcScheduleEngine$0;

    invoke-direct {v6, p0}, Lcom/byd/lite/ui/ac/AcScheduleEngine$0;-><init>([Ljava/lang/String;)V

    const/16 v7, 0x1e

    const/4 v8, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v0 .. v8}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "\u6bcf\u5468 "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 557
    :sswitch_5f
    const-string v0, "WEEKENDS"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_68

    goto :goto_8f

    .line 561
    :cond_68
    const-string p0, "\u5468\u672b"

    return-object p0

    .line 557
    :sswitch_6b
    const-string v0, "WEEKDAYS"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_74

    goto :goto_8f

    .line 560
    :cond_74
    const-string p0, "\u5de5\u4f5c\u65e5"

    return-object p0

    .line 557
    :sswitch_77
    const-string v0, "DAILY"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_80

    goto :goto_8f

    .line 559
    :cond_80
    const-string p0, "\u6bcf\u5929"

    return-object p0

    .line 557
    :sswitch_83
    const-string v0, "ONCE"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_8c

    goto :goto_8f

    .line 558
    :cond_8c
    const-string p0, "\u4ec5\u4e00\u6b21"

    return-object p0

    .line 566
    :goto_8f
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcItem;->getRepeat()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :sswitch_data_94
    .sparse-switch
        0x251681 -> :sswitch_83
        0x3dce5f9 -> :sswitch_77
        0x993664b -> :sswitch_6b
        0x99408ec -> :sswitch_5f
        0x77297f71 -> :sswitch_12
    .end sparse-switch
.end method
