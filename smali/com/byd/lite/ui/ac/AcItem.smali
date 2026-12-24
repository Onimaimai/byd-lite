.class public final Lcom/byd/lite/ui/ac/AcItem;
.super Ljava/lang/Object;
.source "AcScheduleEngine.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u00087\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0008\u0002\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00030\t\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u0003\u0012\u000e\u0008\u0002\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u0005H\u00c6\u0003J\t\u00103\u001a\u00020\u0007H\u00c6\u0003J\u000f\u00104\u001a\u0008\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u0003H\u00c6\u0003J\t\u00107\u001a\u00020\u0007H\u00c6\u0003J\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\t\u0010:\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J\u0083\u0001\u0010<\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00072\u000e\u0008\u0002\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00030\t2\u0008\u0008\u0002\u0010\n\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00072\u0008\u0008\u0002\u0010\r\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u00032\u000e\u0008\u0002\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0001J\u0013\u0010=\u001a\u00020\u00052\u0008\u0010>\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010?\u001a\u00020\u0003H\u00d6\u0001J\t\u0010@\u001a\u00020\u0007H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eR \u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008#\u0010\u0014\"\u0004\u0008$\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008%\u0010\u0014\"\u0004\u0008&\u0010\u0016R\u001a\u0010\u000c\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\'\u0010\u001c\"\u0004\u0008(\u0010\u001eR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008)\u0010\u0014\"\u0004\u0008*\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008+\u0010\u0014\"\u0004\u0008,\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008-\u0010\u0014\"\u0004\u0008.\u0010\u0016R \u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008/\u0010 \"\u0004\u00080\u0010\""
    }
    d2 = {
        "Lcom/byd/lite/ui/ac/AcItem;",
        "",
        "id",
        "",
        "enabled",
        "",
        "repeat",
        "",
        "weekdays",
        "",
        "hour",
        "minute",
        "action",
        "durationMin",
        "tempC",
        "cycleMode",
        "times",
        "<init>",
        "(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;)V",
        "getId",
        "()I",
        "setId",
        "(I)V",
        "getEnabled",
        "()Z",
        "setEnabled",
        "(Z)V",
        "getRepeat",
        "()Ljava/lang/String;",
        "setRepeat",
        "(Ljava/lang/String;)V",
        "getWeekdays",
        "()Ljava/util/List;",
        "setWeekdays",
        "(Ljava/util/List;)V",
        "getHour",
        "setHour",
        "getMinute",
        "setMinute",
        "getAction",
        "setAction",
        "getDurationMin",
        "setDurationMin",
        "getTempC",
        "setTempC",
        "getCycleMode",
        "setCycleMode",
        "getTimes",
        "setTimes",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "component8",
        "component9",
        "component10",
        "component11",
        "copy",
        "equals",
        "other",
        "hashCode",
        "toString"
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
.field public static final $stable:I = 0x8


# instance fields
.field private action:Ljava/lang/String;

.field private cycleMode:I

.field private durationMin:I

.field private enabled:Z

.field private hour:I

.field private id:I

.field private minute:I

.field private repeat:Ljava/lang/String;

.field private tempC:I

.field private times:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private weekdays:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method public constructor <init>()V
    .registers 15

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

    move-object v0, p0

    invoke-direct/range {v0 .. v13}, Lcom/byd/lite/ui/ac/AcItem;-><init>(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;)V
    .registers 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;II",
            "Ljava/lang/String;",
            "III",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    const-string v0, "repeat"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "weekdays"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "action"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "times"

    invoke-static {p11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    iput p1, p0, Lcom/byd/lite/ui/ac/AcItem;->id:I

    .line 26
    iput-boolean p2, p0, Lcom/byd/lite/ui/ac/AcItem;->enabled:Z

    .line 27
    iput-object p3, p0, Lcom/byd/lite/ui/ac/AcItem;->repeat:Ljava/lang/String;

    .line 28
    iput-object p4, p0, Lcom/byd/lite/ui/ac/AcItem;->weekdays:Ljava/util/List;

    .line 29
    iput p5, p0, Lcom/byd/lite/ui/ac/AcItem;->hour:I

    .line 30
    iput p6, p0, Lcom/byd/lite/ui/ac/AcItem;->minute:I

    .line 31
    iput-object p7, p0, Lcom/byd/lite/ui/ac/AcItem;->action:Ljava/lang/String;

    .line 32
    iput p8, p0, Lcom/byd/lite/ui/ac/AcItem;->durationMin:I

    .line 33
    iput p9, p0, Lcom/byd/lite/ui/ac/AcItem;->tempC:I

    .line 34
    iput p10, p0, Lcom/byd/lite/ui/ac/AcItem;->cycleMode:I

    .line 36
    iput-object p11, p0, Lcom/byd/lite/ui/ac/AcItem;->times:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .registers 29

    move/from16 v0, p12

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x0

    if-eqz v1, :cond_9

    move v1, v2

    goto :goto_b

    :cond_9
    move/from16 v1, p1

    :goto_b
    and-int/lit8 v3, v0, 0x2

    const/4 v4, 0x1

    if-eqz v3, :cond_12

    move v3, v4

    goto :goto_14

    :cond_12
    move/from16 v3, p2

    :goto_14
    and-int/lit8 v5, v0, 0x4

    if-eqz v5, :cond_1b

    .line 27
    const-string v5, "DAILY"

    goto :goto_1d

    :cond_1b
    move-object/from16 v5, p3

    :goto_1d
    and-int/lit8 v6, v0, 0x8

    const/4 v7, 0x2

    if-eqz v6, :cond_4c

    .line 28
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v4, 0x3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/4 v4, 0x4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    const/4 v4, 0x5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    const/4 v4, 0x6

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const/4 v4, 0x7

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    filled-new-array/range {v8 .. v14}, [Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto :goto_4e

    :cond_4c
    move-object/from16 v4, p4

    :goto_4e
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_55

    const/16 v6, 0x8

    goto :goto_57

    :cond_55
    move/from16 v6, p5

    :goto_57
    and-int/lit8 v8, v0, 0x20

    if-eqz v8, :cond_5c

    goto :goto_5e

    :cond_5c
    move/from16 v2, p6

    :goto_5e
    and-int/lit8 v8, v0, 0x40

    if-eqz v8, :cond_65

    .line 31
    const-string v8, "AC_ON"

    goto :goto_67

    :cond_65
    move-object/from16 v8, p7

    :goto_67
    and-int/lit16 v9, v0, 0x80

    if-eqz v9, :cond_6e

    const/16 v9, 0xa

    goto :goto_70

    :cond_6e
    move/from16 v9, p8

    :goto_70
    and-int/lit16 v10, v0, 0x100

    if-eqz v10, :cond_77

    const/16 v10, 0x18

    goto :goto_79

    :cond_77
    move/from16 v10, p9

    :goto_79
    and-int/lit16 v11, v0, 0x200

    if-eqz v11, :cond_7e

    goto :goto_80

    :cond_7e
    move/from16 v7, p10

    :goto_80
    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_8b

    .line 36
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    move-object/from16 p12, v0

    goto :goto_8d

    :cond_8b
    move-object/from16 p12, p11

    :goto_8d
    move-object/from16 p1, p0

    move/from16 p2, v1

    move/from16 p7, v2

    move/from16 p3, v3

    move-object/from16 p5, v4

    move-object/from16 p4, v5

    move/from16 p6, v6

    move/from16 p11, v7

    move-object/from16 p8, v8

    move/from16 p9, v9

    move/from16 p10, v10

    .line 24
    invoke-direct/range {p1 .. p12}, Lcom/byd/lite/ui/ac/AcItem;-><init>(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/byd/lite/ui/ac/AcItem;IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;ILjava/lang/Object;)Lcom/byd/lite/ui/ac/AcItem;
    .registers 14

    and-int/lit8 p13, p12, 0x1

    if-eqz p13, :cond_6

    iget p1, p0, Lcom/byd/lite/ui/ac/AcItem;->id:I

    :cond_6
    and-int/lit8 p13, p12, 0x2

    if-eqz p13, :cond_c

    iget-boolean p2, p0, Lcom/byd/lite/ui/ac/AcItem;->enabled:Z

    :cond_c
    and-int/lit8 p13, p12, 0x4

    if-eqz p13, :cond_12

    iget-object p3, p0, Lcom/byd/lite/ui/ac/AcItem;->repeat:Ljava/lang/String;

    :cond_12
    and-int/lit8 p13, p12, 0x8

    if-eqz p13, :cond_18

    iget-object p4, p0, Lcom/byd/lite/ui/ac/AcItem;->weekdays:Ljava/util/List;

    :cond_18
    and-int/lit8 p13, p12, 0x10

    if-eqz p13, :cond_1e

    iget p5, p0, Lcom/byd/lite/ui/ac/AcItem;->hour:I

    :cond_1e
    and-int/lit8 p13, p12, 0x20

    if-eqz p13, :cond_24

    iget p6, p0, Lcom/byd/lite/ui/ac/AcItem;->minute:I

    :cond_24
    and-int/lit8 p13, p12, 0x40

    if-eqz p13, :cond_2a

    iget-object p7, p0, Lcom/byd/lite/ui/ac/AcItem;->action:Ljava/lang/String;

    :cond_2a
    and-int/lit16 p13, p12, 0x80

    if-eqz p13, :cond_30

    iget p8, p0, Lcom/byd/lite/ui/ac/AcItem;->durationMin:I

    :cond_30
    and-int/lit16 p13, p12, 0x100

    if-eqz p13, :cond_36

    iget p9, p0, Lcom/byd/lite/ui/ac/AcItem;->tempC:I

    :cond_36
    and-int/lit16 p13, p12, 0x200

    if-eqz p13, :cond_3c

    iget p10, p0, Lcom/byd/lite/ui/ac/AcItem;->cycleMode:I

    :cond_3c
    and-int/lit16 p12, p12, 0x400

    if-eqz p12, :cond_42

    iget-object p11, p0, Lcom/byd/lite/ui/ac/AcItem;->times:Ljava/util/List;

    :cond_42
    move p12, p10

    move-object p13, p11

    move p10, p8

    move p11, p9

    move p8, p6

    move-object p9, p7

    move-object p6, p4

    move p7, p5

    move p4, p2

    move-object p5, p3

    move-object p2, p0

    move p3, p1

    invoke-virtual/range {p2 .. p13}, Lcom/byd/lite/ui/ac/AcItem;->copy(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;)Lcom/byd/lite/ui/ac/AcItem;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()I
    .registers 1

    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->id:I

    return p0
.end method

.method public final component10()I
    .registers 1

    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->cycleMode:I

    return p0
.end method

.method public final component11()Ljava/util/List;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->times:Ljava/util/List;

    return-object p0
.end method

.method public final component2()Z
    .registers 1

    iget-boolean p0, p0, Lcom/byd/lite/ui/ac/AcItem;->enabled:Z

    return p0
.end method

.method public final component3()Ljava/lang/String;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->repeat:Ljava/lang/String;

    return-object p0
.end method

.method public final component4()Ljava/util/List;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->weekdays:Ljava/util/List;

    return-object p0
.end method

.method public final component5()I
    .registers 1

    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->hour:I

    return p0
.end method

.method public final component6()I
    .registers 1

    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->minute:I

    return p0
.end method

.method public final component7()Ljava/lang/String;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->action:Ljava/lang/String;

    return-object p0
.end method

.method public final component8()I
    .registers 1

    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->durationMin:I

    return p0
.end method

.method public final component9()I
    .registers 1

    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->tempC:I

    return p0
.end method

.method public final copy(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;)Lcom/byd/lite/ui/ac/AcItem;
    .registers 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;II",
            "Ljava/lang/String;",
            "III",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lcom/byd/lite/ui/ac/AcItem;"
        }
    .end annotation

    const-string p0, "repeat"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "weekdays"

    move-object/from16 v4, p4

    invoke-static {v4, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "action"

    move-object/from16 v7, p7

    invoke-static {v7, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "times"

    move-object/from16 v11, p11

    invoke-static {v11, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/byd/lite/ui/ac/AcItem;

    move v1, p1

    move v2, p2

    move-object v3, p3

    move/from16 v5, p5

    move/from16 v6, p6

    move/from16 v8, p8

    move/from16 v9, p9

    move/from16 v10, p10

    invoke-direct/range {v0 .. v11}, Lcom/byd/lite/ui/ac/AcItem;-><init>(IZLjava/lang/String;Ljava/util/List;IILjava/lang/String;IIILjava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 6

    const/4 v0, 0x1

    if-ne p0, p1, :cond_4

    return v0

    :cond_4
    instance-of v1, p1, Lcom/byd/lite/ui/ac/AcItem;

    const/4 v2, 0x0

    if-nez v1, :cond_a

    return v2

    :cond_a
    check-cast p1, Lcom/byd/lite/ui/ac/AcItem;

    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->id:I

    iget v3, p1, Lcom/byd/lite/ui/ac/AcItem;->id:I

    if-eq v1, v3, :cond_13

    return v2

    :cond_13
    iget-boolean v1, p0, Lcom/byd/lite/ui/ac/AcItem;->enabled:Z

    iget-boolean v3, p1, Lcom/byd/lite/ui/ac/AcItem;->enabled:Z

    if-eq v1, v3, :cond_1a

    return v2

    :cond_1a
    iget-object v1, p0, Lcom/byd/lite/ui/ac/AcItem;->repeat:Ljava/lang/String;

    iget-object v3, p1, Lcom/byd/lite/ui/ac/AcItem;->repeat:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_25

    return v2

    :cond_25
    iget-object v1, p0, Lcom/byd/lite/ui/ac/AcItem;->weekdays:Ljava/util/List;

    iget-object v3, p1, Lcom/byd/lite/ui/ac/AcItem;->weekdays:Ljava/util/List;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_30

    return v2

    :cond_30
    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->hour:I

    iget v3, p1, Lcom/byd/lite/ui/ac/AcItem;->hour:I

    if-eq v1, v3, :cond_37

    return v2

    :cond_37
    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->minute:I

    iget v3, p1, Lcom/byd/lite/ui/ac/AcItem;->minute:I

    if-eq v1, v3, :cond_3e

    return v2

    :cond_3e
    iget-object v1, p0, Lcom/byd/lite/ui/ac/AcItem;->action:Ljava/lang/String;

    iget-object v3, p1, Lcom/byd/lite/ui/ac/AcItem;->action:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_49

    return v2

    :cond_49
    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->durationMin:I

    iget v3, p1, Lcom/byd/lite/ui/ac/AcItem;->durationMin:I

    if-eq v1, v3, :cond_50

    return v2

    :cond_50
    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->tempC:I

    iget v3, p1, Lcom/byd/lite/ui/ac/AcItem;->tempC:I

    if-eq v1, v3, :cond_57

    return v2

    :cond_57
    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->cycleMode:I

    iget v3, p1, Lcom/byd/lite/ui/ac/AcItem;->cycleMode:I

    if-eq v1, v3, :cond_5e

    return v2

    :cond_5e
    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->times:Ljava/util/List;

    iget-object p1, p1, Lcom/byd/lite/ui/ac/AcItem;->times:Ljava/util/List;

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_69

    return v2

    :cond_69
    return v0
.end method

.method public final getAction()Ljava/lang/String;
    .registers 1

    .line 31
    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->action:Ljava/lang/String;

    return-object p0
.end method

.method public final getCycleMode()I
    .registers 1

    .line 34
    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->cycleMode:I

    return p0
.end method

.method public final getDurationMin()I
    .registers 1

    .line 32
    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->durationMin:I

    return p0
.end method

.method public final getEnabled()Z
    .registers 1

    .line 26
    iget-boolean p0, p0, Lcom/byd/lite/ui/ac/AcItem;->enabled:Z

    return p0
.end method

.method public final getHour()I
    .registers 1

    .line 29
    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->hour:I

    return p0
.end method

.method public final getId()I
    .registers 1

    .line 25
    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->id:I

    return p0
.end method

.method public final getMinute()I
    .registers 1

    .line 30
    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->minute:I

    return p0
.end method

.method public final getRepeat()Ljava/lang/String;
    .registers 1

    .line 27
    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->repeat:Ljava/lang/String;

    return-object p0
.end method

.method public final getTempC()I
    .registers 1

    .line 33
    iget p0, p0, Lcom/byd/lite/ui/ac/AcItem;->tempC:I

    return p0
.end method

.method public final getTimes()Ljava/util/List;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 36
    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->times:Ljava/util/List;

    return-object p0
.end method

.method public final getWeekdays()Ljava/util/List;
    .registers 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 28
    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->weekdays:Ljava/util/List;

    return-object p0
.end method

.method public hashCode()I
    .registers 3

    iget v0, p0, Lcom/byd/lite/ui/ac/AcItem;->id:I

    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/byd/lite/ui/ac/AcItem;->enabled:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/byd/lite/ui/ac/AcItem;->repeat:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/byd/lite/ui/ac/AcItem;->weekdays:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->hour:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->minute:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/byd/lite/ui/ac/AcItem;->action:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->durationMin:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->tempC:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/byd/lite/ui/ac/AcItem;->cycleMode:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->times:Ljava/util/List;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method

.method public final setAction(Ljava/lang/String;)V
    .registers 3

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcItem;->action:Ljava/lang/String;

    return-void
.end method

.method public final setCycleMode(I)V
    .registers 2

    .line 34
    iput p1, p0, Lcom/byd/lite/ui/ac/AcItem;->cycleMode:I

    return-void
.end method

.method public final setDurationMin(I)V
    .registers 2

    .line 32
    iput p1, p0, Lcom/byd/lite/ui/ac/AcItem;->durationMin:I

    return-void
.end method

.method public final setEnabled(Z)V
    .registers 2

    .line 26
    iput-boolean p1, p0, Lcom/byd/lite/ui/ac/AcItem;->enabled:Z

    return-void
.end method

.method public final setHour(I)V
    .registers 2

    .line 29
    iput p1, p0, Lcom/byd/lite/ui/ac/AcItem;->hour:I

    return-void
.end method

.method public final setId(I)V
    .registers 2

    .line 25
    iput p1, p0, Lcom/byd/lite/ui/ac/AcItem;->id:I

    return-void
.end method

.method public final setMinute(I)V
    .registers 2

    .line 30
    iput p1, p0, Lcom/byd/lite/ui/ac/AcItem;->minute:I

    return-void
.end method

.method public final setRepeat(Ljava/lang/String;)V
    .registers 3

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcItem;->repeat:Ljava/lang/String;

    return-void
.end method

.method public final setTempC(I)V
    .registers 2

    .line 33
    iput p1, p0, Lcom/byd/lite/ui/ac/AcItem;->tempC:I

    return-void
.end method

.method public final setTimes(Ljava/util/List;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcItem;->times:Ljava/util/List;

    return-void
.end method

.method public final setWeekdays(Ljava/util/List;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    iput-object p1, p0, Lcom/byd/lite/ui/ac/AcItem;->weekdays:Ljava/util/List;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 13

    iget v0, p0, Lcom/byd/lite/ui/ac/AcItem;->id:I

    iget-boolean v1, p0, Lcom/byd/lite/ui/ac/AcItem;->enabled:Z

    iget-object v2, p0, Lcom/byd/lite/ui/ac/AcItem;->repeat:Ljava/lang/String;

    iget-object v3, p0, Lcom/byd/lite/ui/ac/AcItem;->weekdays:Ljava/util/List;

    iget v4, p0, Lcom/byd/lite/ui/ac/AcItem;->hour:I

    iget v5, p0, Lcom/byd/lite/ui/ac/AcItem;->minute:I

    iget-object v6, p0, Lcom/byd/lite/ui/ac/AcItem;->action:Ljava/lang/String;

    iget v7, p0, Lcom/byd/lite/ui/ac/AcItem;->durationMin:I

    iget v8, p0, Lcom/byd/lite/ui/ac/AcItem;->tempC:I

    iget v9, p0, Lcom/byd/lite/ui/ac/AcItem;->cycleMode:I

    iget-object p0, p0, Lcom/byd/lite/ui/ac/AcItem;->times:Ljava/util/List;

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "AcItem(id="

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", enabled="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", repeat="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", weekdays="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", hour="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", minute="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", action="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", durationMin="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", tempC="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", cycleMode="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", times="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v10, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
