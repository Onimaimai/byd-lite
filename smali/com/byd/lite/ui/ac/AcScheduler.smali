.class public final Lcom/byd/lite/ui/ac/AcScheduler;
.super Ljava/lang/Object;
.source "AcSchedule.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000c\u0008\u0017\u0012\u0008\u0008\u0018\u0012\u0004\u0008\u0003\u0010\u0002\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/byd/lite/ui/ac/AcScheduler;",
        "",
        "<init>",
        "()V",
        "ACTION",
        "",
        "REQ",
        "",
        "apply",
        "",
        "context",
        "Landroid/content/Context;",
        "nextTrigger",
        "",
        "s",
        "Lcom/byd/lite/ui/ac/AcSchedule;",
        "from",
        "isoWeekday",
        "cal",
        "Ljava/util/Calendar;",
        "pending",
        "Landroid/app/PendingIntent;",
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

.field public static final ACTION:Ljava/lang/String; = "com.byd.lite.action.AC_SCHEDULE"

.field public static final INSTANCE:Lcom/byd/lite/ui/ac/AcScheduler;

.field private static final REQ:I = 0x3e9


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/byd/lite/ui/ac/AcScheduler;

    invoke-direct {v0}, Lcom/byd/lite/ui/ac/AcScheduler;-><init>()V

    sput-object v0, Lcom/byd/lite/ui/ac/AcScheduler;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduler;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 85
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final isoWeekday(Ljava/util/Calendar;)I
    .locals 1

    const/4 p0, 0x7

    .line 124
    invoke-virtual {p1, p0}, Ljava/util/Calendar;->get(I)I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    return p0

    :cond_0
    sub-int/2addr p1, v0

    return p1
.end method

.method private final pending(Landroid/content/Context;)Landroid/app/PendingIntent;
    .locals 2

    .line 129
    new-instance p0, Landroid/content/Intent;

    const-class v0, Lcom/byd/lite/ui/ac/AcScheduleReceiver;

    invoke-direct {p0, p1, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "com.byd.lite.action.AC_SCHEDULE"

    invoke-virtual {p0, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p0

    const-string v0, "setAction(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x3e9

    const/high16 v1, 0xc000000

    .line 130
    invoke-static {p1, v0, p0, v1}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    const-string p1, "getBroadcast(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method


# virtual methods
.method public final apply(Landroid/content/Context;)V
    .locals 4

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    const-class v0, Landroid/app/AlarmManager;

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    .line 91
    invoke-direct {p0, p1}, Lcom/byd/lite/ui/ac/AcScheduler;->pending(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object v1

    .line 92
    invoke-virtual {v0, v1}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    .line 93
    sget-object v2, Lcom/byd/lite/ui/ac/AcScheduleStore;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduleStore;

    invoke-virtual {v2, p1}, Lcom/byd/lite/ui/ac/AcScheduleStore;->load(Landroid/content/Context;)Lcom/byd/lite/ui/ac/AcSchedule;

    move-result-object p1

    .line 94
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcSchedule;->getEnabled()Z

    move-result v2

    if-nez v2, :cond_0

    return-void

    .line 95
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {p0, p1, v2, v3}, Lcom/byd/lite/ui/ac/AcScheduler;->nextTrigger(Lcom/byd/lite/ui/ac/AcSchedule;J)J

    move-result-wide p0

    .line 96
    invoke-virtual {v0}, Landroid/app/AlarmManager;->canScheduleExactAlarms()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    .line 97
    invoke-virtual {v0, v3, p0, p1, v1}, Landroid/app/AlarmManager;->setExactAndAllowWhileIdle(IJLandroid/app/PendingIntent;)V

    return-void

    .line 99
    :cond_1
    invoke-virtual {v0, v3, p0, p1, v1}, Landroid/app/AlarmManager;->set(IJLandroid/app/PendingIntent;)V

    return-void
.end method

.method public final nextTrigger(Lcom/byd/lite/ui/ac/AcSchedule;J)J
    .locals 4

    const-string p0, "s"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcSchedule;->effectiveWeekdays()Ljava/util/Set;

    move-result-object p0

    .line 106
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    .line 107
    invoke-virtual {v0, p2, p3}, Ljava/util/Calendar;->setTimeInMillis(J)V

    const/16 v1, 0xb

    .line 108
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcSchedule;->getHour()I

    move-result v2

    invoke-virtual {v0, v1, v2}, Ljava/util/Calendar;->set(II)V

    const/16 v1, 0xc

    .line 109
    invoke-virtual {p1}, Lcom/byd/lite/ui/ac/AcSchedule;->getMinute()I

    move-result p1

    invoke-virtual {v0, v1, p1}, Ljava/util/Calendar;->set(II)V

    const/16 p1, 0xd

    const/4 v1, 0x0

    .line 110
    invoke-virtual {v0, p1, v1}, Ljava/util/Calendar;->set(II)V

    const/16 p1, 0xe

    .line 111
    invoke-virtual {v0, p1, v1}, Ljava/util/Calendar;->set(II)V

    .line 113
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v2

    cmp-long p1, v2, p2

    const/4 p2, 0x6

    const/4 p3, 0x1

    if-gtz p1, :cond_0

    invoke-virtual {v0, p2, p3}, Ljava/util/Calendar;->add(II)V

    :cond_0
    :goto_0
    const/16 p1, 0x8

    if-ge v1, p1, :cond_2

    .line 116
    sget-object p1, Lcom/byd/lite/ui/ac/AcScheduler;->INSTANCE:Lcom/byd/lite/ui/ac/AcScheduler;

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {p1, v0}, Lcom/byd/lite/ui/ac/AcScheduler;->isoWeekday(Ljava/util/Calendar;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0

    .line 117
    :cond_1
    invoke-virtual {v0, p2, p3}, Ljava/util/Calendar;->add(II)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 119
    :cond_2
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method
