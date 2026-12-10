.class public final synthetic Lcom/byd/lite/data/CarController$WhenMappings;
.super Ljava/lang/Object;
.source "CarController.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/byd/lite/data/CarController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1019
    name = "WhenMappings"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x530
.end annotation


# static fields
.field public static final synthetic $EnumSwitchMapping$0:[I

.field public static final synthetic $EnumSwitchMapping$1:[I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    invoke-static {}, Lcom/byd/lite/data/cloud/SourceMode;->values()[Lcom/byd/lite/data/cloud/SourceMode;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    const/4 v1, 0x1

    :try_start_0
    sget-object v2, Lcom/byd/lite/data/cloud/SourceMode;->Mock:Lcom/byd/lite/data/cloud/SourceMode;

    invoke-virtual {v2}, Lcom/byd/lite/data/cloud/SourceMode;->ordinal()I

    move-result v2

    aput v1, v0, v2
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 v2, 0x2

    :try_start_1
    sget-object v3, Lcom/byd/lite/data/cloud/SourceMode;->Cloud:Lcom/byd/lite/data/cloud/SourceMode;

    invoke-virtual {v3}, Lcom/byd/lite/data/cloud/SourceMode;->ordinal()I

    move-result v3

    aput v2, v0, v3
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    sput-object v0, Lcom/byd/lite/data/CarController$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-static {}, Lcom/byd/lite/data/ControlCommand;->values()[Lcom/byd/lite/data/ControlCommand;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    :try_start_2
    sget-object v3, Lcom/byd/lite/data/ControlCommand;->LOCK:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v3}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v3

    aput v1, v0, v3
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    :try_start_3
    sget-object v1, Lcom/byd/lite/data/ControlCommand;->UNLOCK:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v1

    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    :try_start_4
    sget-object v1, Lcom/byd/lite/data/ControlCommand;->AC_ON:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    :catch_4
    :try_start_5
    sget-object v1, Lcom/byd/lite/data/ControlCommand;->AC_OFF:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    :catch_5
    :try_start_6
    sget-object v1, Lcom/byd/lite/data/ControlCommand;->SHUTDOWN:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v1

    const/4 v2, 0x5

    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    :catch_6
    :try_start_7
    sget-object v1, Lcom/byd/lite/data/ControlCommand;->TRUNK_OPEN:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v1

    const/4 v2, 0x6

    aput v2, v0, v1
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    :catch_7
    :try_start_8
    sget-object v1, Lcom/byd/lite/data/ControlCommand;->TRUNK_CLOSE:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v1

    const/4 v2, 0x7

    aput v2, v0, v1
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    :catch_8
    :try_start_9
    sget-object v1, Lcom/byd/lite/data/ControlCommand;->WINDOW_OPEN:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v1

    const/16 v2, 0x8

    aput v2, v0, v1
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    :catch_9
    :try_start_a
    sget-object v1, Lcom/byd/lite/data/ControlCommand;->WINDOW_CLOSE:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v1

    const/16 v2, 0x9

    aput v2, v0, v1
    :try_end_a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_a .. :try_end_a} :catch_a

    :catch_a
    :try_start_b
    sget-object v1, Lcom/byd/lite/data/ControlCommand;->SKY_VENT:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v1

    const/16 v2, 0xa

    aput v2, v0, v1
    :try_end_b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_b .. :try_end_b} :catch_b

    :catch_b
    sput-object v0, Lcom/byd/lite/data/CarController$WhenMappings;->$EnumSwitchMapping$1:[I

    return-void
.end method
