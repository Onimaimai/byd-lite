.class abstract Lcom/byd/lite/trip/RouteState;
.super Ljava/lang/Object;
.source "RoutePreview.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/byd/lite/trip/RouteState$Failed;,
        Lcom/byd/lite/trip/RouteState$Loading;,
        Lcom/byd/lite/trip/RouteState$Ready;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u00082\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u0082\u0001\u0003\u0007\u0008\t"
    }
    d2 = {
        "Lcom/byd/lite/trip/RouteState;",
        "",
        "<init>",
        "()V",
        "Loading",
        "Failed",
        "Ready",
        "Lcom/byd/lite/trip/RouteState$Failed;",
        "Lcom/byd/lite/trip/RouteState$Loading;",
        "Lcom/byd/lite/trip/RouteState$Ready;"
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

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .registers 2

    invoke-direct {p0}, Lcom/byd/lite/trip/RouteState;-><init>()V

    return-void
.end method
