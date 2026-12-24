.class abstract Lcom/byd/lite/trip/TripUi;
.super Ljava/lang/Object;
.source "RecentTrip.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/byd/lite/trip/TripUi$Empty;,
        Lcom/byd/lite/trip/TripUi$Failed;,
        Lcom/byd/lite/trip/TripUi$Loading;,
        Lcom/byd/lite/trip/TripUi$Ready;,
        Lcom/byd/lite/trip/TripUi$Unavailable;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u00082\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\u0008B\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\u000c\r"
    }
    d2 = {
        "Lcom/byd/lite/trip/TripUi;",
        "",
        "<init>",
        "()V",
        "Unavailable",
        "Loading",
        "Empty",
        "Failed",
        "Ready",
        "Lcom/byd/lite/trip/TripUi$Empty;",
        "Lcom/byd/lite/trip/TripUi$Failed;",
        "Lcom/byd/lite/trip/TripUi$Loading;",
        "Lcom/byd/lite/trip/TripUi$Ready;",
        "Lcom/byd/lite/trip/TripUi$Unavailable;"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 80
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .registers 2

    invoke-direct {p0}, Lcom/byd/lite/trip/TripUi;-><init>()V

    return-void
.end method
