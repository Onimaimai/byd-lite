.class public final synthetic Lcom/byd/lite/data/cloud/CloudCarDataSourceKt$WhenMappings;
.super Ljava/lang/Object;
.source "CloudCarDataSource.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;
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


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lcom/byd/lite/data/ControlCommand;->values()[Lcom/byd/lite/data/ControlCommand;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    :try_start_0
    sget-object v1, Lcom/byd/lite/data/ControlCommand;->AC_ON:Lcom/byd/lite/data/ControlCommand;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    sput-object v0, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt$WhenMappings;->$EnumSwitchMapping$0:[I

    return-void
.end method
