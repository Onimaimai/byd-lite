.class public abstract Lcom/byd/lite/data/BaseCarDataSource;
.super Ljava/lang/Object;
.source "Model.kt"

# interfaces
.implements Lcom/byd/lite/data/CarDataSource;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0007X\u0084\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u000bX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011\u00ca\u0001\u000c\u0008\u0013\u0012\u0008\u0008\u0014\u0012\u0004\u0008\u0003\u0010\u0002\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/byd/lite/data/BaseCarDataSource;",
        "Lcom/byd/lite/data/CarDataSource;",
        "initial",
        "Lcom/byd/lite/data/VehicleState;",
        "<init>",
        "(Lcom/byd/lite/data/VehicleState;)V",
        "mutable",
        "Lkotlinx/coroutines/flow/MutableStateFlow;",
        "getMutable",
        "()Lkotlinx/coroutines/flow/MutableStateFlow;",
        "state",
        "Lkotlinx/coroutines/flow/StateFlow;",
        "getState",
        "()Lkotlinx/coroutines/flow/StateFlow;",
        "capabilities",
        "Lcom/byd/lite/data/VehicleCapabilities;",
        "getCapabilities",
        "()Lcom/byd/lite/data/VehicleCapabilities;",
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


# instance fields
.field private final capabilities:Lcom/byd/lite/data/VehicleCapabilities;

.field private final mutable:Lkotlinx/coroutines/flow/MutableStateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/MutableStateFlow<",
            "Lcom/byd/lite/data/VehicleState;",
            ">;"
        }
    .end annotation
.end field

.field private final state:Lkotlinx/coroutines/flow/StateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/byd/lite/data/VehicleState;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/byd/lite/data/VehicleState;)V
    .locals 1

    const-string v0, "initial"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 153
    invoke-static {p1}, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object p1

    iput-object p1, p0, Lcom/byd/lite/data/BaseCarDataSource;->mutable:Lkotlinx/coroutines/flow/MutableStateFlow;

    .line 154
    invoke-static {p1}, Lkotlinx/coroutines/flow/FlowKt;->asStateFlow(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;

    move-result-object p1

    iput-object p1, p0, Lcom/byd/lite/data/BaseCarDataSource;->state:Lkotlinx/coroutines/flow/StateFlow;

    .line 155
    sget-object p1, Lcom/byd/lite/data/VehicleCapabilities;->Companion:Lcom/byd/lite/data/VehicleCapabilities$Companion;

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleCapabilities$Companion;->getDefault()Lcom/byd/lite/data/VehicleCapabilities;

    move-result-object p1

    iput-object p1, p0, Lcom/byd/lite/data/BaseCarDataSource;->capabilities:Lcom/byd/lite/data/VehicleCapabilities;

    return-void
.end method


# virtual methods
.method public getCapabilities()Lcom/byd/lite/data/VehicleCapabilities;
    .locals 0

    .line 155
    iget-object p0, p0, Lcom/byd/lite/data/BaseCarDataSource;->capabilities:Lcom/byd/lite/data/VehicleCapabilities;

    return-object p0
.end method

.method protected final getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/MutableStateFlow<",
            "Lcom/byd/lite/data/VehicleState;",
            ">;"
        }
    .end annotation

    .line 153
    iget-object p0, p0, Lcom/byd/lite/data/BaseCarDataSource;->mutable:Lkotlinx/coroutines/flow/MutableStateFlow;

    return-object p0
.end method

.method public getState()Lkotlinx/coroutines/flow/StateFlow;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/byd/lite/data/VehicleState;",
            ">;"
        }
    .end annotation

    .line 154
    iget-object p0, p0, Lcom/byd/lite/data/BaseCarDataSource;->state:Lkotlinx/coroutines/flow/StateFlow;

    return-object p0
.end method
