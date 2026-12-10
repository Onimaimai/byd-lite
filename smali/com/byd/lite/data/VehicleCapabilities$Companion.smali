.class public final Lcom/byd/lite/data/VehicleCapabilities$Companion;
.super Ljava/lang/Object;
.source "Model.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/byd/lite/data/VehicleCapabilities;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/byd/lite/data/VehicleCapabilities$Companion;",
        "",
        "<init>",
        "()V",
        "Default",
        "Lcom/byd/lite/data/VehicleCapabilities;",
        "getDefault",
        "()Lcom/byd/lite/data/VehicleCapabilities;",
        "app"
    }
    k = 0x1
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 138
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/byd/lite/data/VehicleCapabilities$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getDefault()Lcom/byd/lite/data/VehicleCapabilities;
    .locals 0

    .line 139
    invoke-static {}, Lcom/byd/lite/data/VehicleCapabilities;->access$getDefault$cp()Lcom/byd/lite/data/VehicleCapabilities;

    move-result-object p0

    return-object p0
.end method
