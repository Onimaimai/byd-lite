.class public final Lcom/byd/lite/qs/CarLockTileService;
.super Lcom/byd/lite/qs/BaseCarTileService;
.source "CarTileServices.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010\u0004\u001a\u00020\u0005H\u0014J\u000e\u0010\u0006\u001a\u00020\u0005H\u0094@\u00a2\u0006\u0002\u0010\u0007J\u0008\u0010\u0008\u001a\u00020\u0005H\u0014\u00ca\u0001\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0003\u0010\u0000\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/byd/lite/qs/CarLockTileService;",
        "Lcom/byd/lite/qs/BaseCarTileService;",
        "<init>",
        "()V",
        "onOptimisticToggle",
        "",
        "sendCommand",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "updateTile",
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
.field public static final $stable:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, Lcom/byd/lite/qs/BaseCarTileService;->$stable:I

    sput v0, Lcom/byd/lite/qs/CarLockTileService;->$stable:I

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 9
    invoke-direct {p0}, Lcom/byd/lite/qs/BaseCarTileService;-><init>()V

    return-void
.end method


# virtual methods
.method protected onOptimisticToggle()V
    .locals 3

    .line 11
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v0}, Lcom/byd/lite/data/CarController;->currentState()Lcom/byd/lite/data/VehicleState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/byd/lite/data/VehicleState;->getLocked()Z

    move-result v0

    .line 14
    sget v1, Lcom/byd/lite/R$drawable;->ic_st_car:I

    .line 16
    const-string/jumbo v2, "\u8f66\u95e8"

    .line 13
    invoke-virtual {p0, v1, v0, v2}, Lcom/byd/lite/qs/CarLockTileService;->apply(IZLjava/lang/String;)V

    return-void
.end method

.method protected sendCommand(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 20
    invoke-virtual {p0, p1}, Lcom/byd/lite/qs/CarLockTileService;->toggleLock(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object p1

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method protected updateTile()V
    .locals 3

    .line 23
    sget-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    invoke-virtual {v0}, Lcom/byd/lite/data/CarController;->currentState()Lcom/byd/lite/data/VehicleState;

    move-result-object v0

    .line 26
    sget v1, Lcom/byd/lite/R$drawable;->ic_st_car:I

    .line 27
    invoke-virtual {v0}, Lcom/byd/lite/data/VehicleState;->getLocked()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    .line 28
    const-string/jumbo v2, "\u8f66\u95e8"

    .line 25
    invoke-virtual {p0, v1, v0, v2}, Lcom/byd/lite/qs/CarLockTileService;->apply(IZLjava/lang/String;)V

    return-void
.end method
