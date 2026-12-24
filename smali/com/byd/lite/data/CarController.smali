.class public final Lcom/byd/lite/data/CarController;
.super Ljava/lang/Object;
.source "CarController.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/byd/lite/data/CarController$WhenMappings;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCarController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarController.kt\ncom/byd/lite/data/CarController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0006\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020\u0007J\u0018\u0010*\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00172\u0008\u0008\u0002\u0010+\u001a\u00020\u000eJ\u000e\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\u000eJ\u0006\u0010.\u001a\u00020#J\u0008\u0010/\u001a\u00020#H\u0002J\"\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\n\u0008\u0002\u00108\u001a\u0004\u0018\u000109H\u0086@\u00a2\u0006\u0002\u0010:J\u001e\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e\u0018\u00010<2\u0006\u00106\u001a\u000207H\u0002J\u000e\u0010=\u001a\u00020#H\u0086@\u00a2\u0006\u0002\u0010>J\u000e\u0010?\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010>J\u000e\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u00020BJ\u0006\u0010C\u001a\u00020\u001eJ\u0006\u0010D\u001a\u00020\u001eJ\u0010\u0010E\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\u001eH\u0002J\u0010\u0010G\u001a\u0002092\u0006\u0010H\u001a\u00020\u0011H\u0002J\u0006\u0010I\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000c\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0013\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0013\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0013\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u0015R\u0014\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u0013\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010\u0015R.\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R\u0011\u00100\u001a\u0002018F\u00a2\u0006\u0006\u001a\u0004\u00082\u00103\u00ca\u0001\u000c\u0008K\u0012\u0008\u0008L\u0012\u0004\u0008\u0003\u0010\u0002\u00a8\u0006J"
    }
    d2 = {
        "Lcom/byd/lite/data/CarController;",
        "",
        "<init>",
        "()V",
        "scope",
        "Lkotlinx/coroutines/CoroutineScope;",
        "appContext",
        "Landroid/content/Context;",
        "source",
        "Lcom/byd/lite/data/CarDataSource;",
        "collectJob",
        "Lkotlinx/coroutines/Job;",
        "pollJob",
        "foreground",
        "",
        "_state",
        "Lkotlinx/coroutines/flow/MutableStateFlow;",
        "Lcom/byd/lite/data/VehicleState;",
        "state",
        "Lkotlinx/coroutines/flow/StateFlow;",
        "getState",
        "()Lkotlinx/coroutines/flow/StateFlow;",
        "_mode",
        "Lcom/byd/lite/data/cloud/SourceMode;",
        "mode",
        "getMode",
        "_busy",
        "busy",
        "getBusy",
        "_status",
        "",
        "status",
        "getStatus",
        "onStateChanged",
        "Lkotlin/Function2;",
        "",
        "getOnStateChanged",
        "()Lkotlin/jvm/functions/Function2;",
        "setOnStateChanged",
        "(Lkotlin/jvm/functions/Function2;)V",
        "ensureInit",
        "context",
        "switchSource",
        "persist",
        "setForeground",
        "value",
        "applyPollingConfig",
        "updatePolling",
        "capabilities",
        "Lcom/byd/lite/data/VehicleCapabilities;",
        "getCapabilities",
        "()Lcom/byd/lite/data/VehicleCapabilities;",
        "send",
        "Lcom/byd/lite/data/ControlResult;",
        "command",
        "Lcom/byd/lite/data/ControlCommand;",
        "params",
        "Lorg/json/JSONObject;",
        "(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "expectedState",
        "Lkotlin/Function1;",
        "refresh",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "testCloud",
        "setAcTemp",
        "tempC",
        "",
        "cloudDebugText",
        "cloudDebugJson",
        "parseOrRaw",
        "text",
        "snapshotJson",
        "s",
        "currentState",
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

.field public static final INSTANCE:Lcom/byd/lite/data/CarController;

.field private static final _busy:Lkotlinx/coroutines/flow/MutableStateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/MutableStateFlow<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private static final _mode:Lkotlinx/coroutines/flow/MutableStateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/MutableStateFlow<",
            "Lcom/byd/lite/data/cloud/SourceMode;",
            ">;"
        }
    .end annotation
.end field

.field private static final _state:Lkotlinx/coroutines/flow/MutableStateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/MutableStateFlow<",
            "Lcom/byd/lite/data/VehicleState;",
            ">;"
        }
    .end annotation
.end field

.field private static final _status:Lkotlinx/coroutines/flow/MutableStateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/MutableStateFlow<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static appContext:Landroid/content/Context;

.field private static final busy:Lkotlinx/coroutines/flow/StateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private static collectJob:Lkotlinx/coroutines/Job;

.field private static foreground:Z

.field private static final mode:Lkotlinx/coroutines/flow/StateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/byd/lite/data/cloud/SourceMode;",
            ">;"
        }
    .end annotation
.end field

.field private static onStateChanged:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroid/content/Context;",
            "-",
            "Lcom/byd/lite/data/VehicleState;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private static pollJob:Lkotlinx/coroutines/Job;

.field public static final scope:Lkotlinx/coroutines/CoroutineScope;

.field private static source:Lcom/byd/lite/data/CarDataSource;

.field private static final state:Lkotlinx/coroutines/flow/StateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/byd/lite/data/VehicleState;",
            ">;"
        }
    .end annotation
.end field

.field private static final status:Lkotlinx/coroutines/flow/StateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 45

    new-instance v0, Lcom/byd/lite/data/CarController;

    invoke-direct {v0}, Lcom/byd/lite/data/CarController;-><init>()V

    sput-object v0, Lcom/byd/lite/data/CarController;->INSTANCE:Lcom/byd/lite/data/CarController;

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 28
    invoke-static {v0, v1, v0}, Lkotlinx/coroutines/SupervisorKt;->SupervisorJob$default(Lkotlinx/coroutines/Job;ILjava/lang/Object;)Lkotlinx/coroutines/CompletableJob;

    move-result-object v0

    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getDefault()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object v2

    check-cast v2, Lkotlin/coroutines/CoroutineContext;

    invoke-interface {v0, v2}, Lkotlinx/coroutines/CompletableJob;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    move-result-object v0

    invoke-static {v0}, Lkotlinx/coroutines/CoroutineScopeKt;->CoroutineScope(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/CoroutineScope;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/CarController;->scope:Lkotlinx/coroutines/CoroutineScope;

    .line 33
    sput-boolean v1, Lcom/byd/lite/data/CarController;->foreground:Z

    .line 35
    new-instance v2, Lcom/byd/lite/data/VehicleState;

    const v43, 0x1fffffff

    const/16 v44, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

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

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const-wide/16 v29, 0x0

    const-wide/16 v31, 0x0

    const-wide/16 v33, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const-wide/16 v39, 0x0

    const-wide/16 v41, 0x0

    invoke-direct/range {v2 .. v44}, Lcom/byd/lite/data/VehicleState;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-static {v2}, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/CarController;->_state:Lkotlinx/coroutines/flow/MutableStateFlow;

    .line 36
    invoke-static {v0}, Lkotlinx/coroutines/flow/FlowKt;->asStateFlow(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/CarController;->state:Lkotlinx/coroutines/flow/StateFlow;

    .line 38
    sget-object v0, Lcom/byd/lite/data/cloud/SourceMode;->Mock:Lcom/byd/lite/data/cloud/SourceMode;

    invoke-static {v0}, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/CarController;->_mode:Lkotlinx/coroutines/flow/MutableStateFlow;

    .line 39
    invoke-static {v0}, Lkotlinx/coroutines/flow/FlowKt;->asStateFlow(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/CarController;->mode:Lkotlinx/coroutines/flow/StateFlow;

    const/4 v0, 0x0

    .line 42
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0}, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/CarController;->_busy:Lkotlinx/coroutines/flow/MutableStateFlow;

    .line 43
    invoke-static {v0}, Lkotlinx/coroutines/flow/FlowKt;->asStateFlow(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/CarController;->busy:Lkotlinx/coroutines/flow/StateFlow;

    .line 46
    const-string v0, ""

    invoke-static {v0}, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/CarController;->_status:Lkotlinx/coroutines/flow/MutableStateFlow;

    .line 47
    invoke-static {v0}, Lkotlinx/coroutines/flow/FlowKt;->asStateFlow(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/CarController;->status:Lkotlinx/coroutines/flow/StateFlow;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$getSource$p()Lcom/byd/lite/data/CarDataSource;
    .locals 1

    .line 26
    sget-object v0, Lcom/byd/lite/data/CarController;->source:Lcom/byd/lite/data/CarDataSource;

    return-object v0
.end method

.method public static final synthetic access$get_busy$p()Lkotlinx/coroutines/flow/MutableStateFlow;
    .locals 1

    .line 26
    sget-object v0, Lcom/byd/lite/data/CarController;->_busy:Lkotlinx/coroutines/flow/MutableStateFlow;

    return-object v0
.end method

.method public static final synthetic access$get_state$p()Lkotlinx/coroutines/flow/MutableStateFlow;
    .locals 1

    .line 26
    sget-object v0, Lcom/byd/lite/data/CarController;->_state:Lkotlinx/coroutines/flow/MutableStateFlow;

    return-object v0
.end method

.method private final expectedState(Lcom/byd/lite/data/ControlCommand;)Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/ControlCommand;",
            ")",
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/byd/lite/data/VehicleState;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 153
    sget-object p0, Lcom/byd/lite/data/CarController$WhenMappings;->$EnumSwitchMapping$1:[I

    invoke-virtual {p1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result p1

    aget p0, p0, p1

    packed-switch p0, :pswitch_data_0

    const/4 p0, 0x0

    return-object p0

    .line 163
    :pswitch_0
    new-instance p0, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda10;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda10;-><init>()V

    return-object p0

    .line 162
    :pswitch_1
    new-instance p0, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda9;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda9;-><init>()V

    return-object p0

    .line 161
    :pswitch_2
    new-instance p0, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda8;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda8;-><init>()V

    return-object p0

    .line 160
    :pswitch_3
    new-instance p0, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda7;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda7;-><init>()V

    return-object p0

    .line 159
    :pswitch_4
    new-instance p0, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda6;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda6;-><init>()V

    return-object p0

    .line 158
    :pswitch_5
    new-instance p0, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda5;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda5;-><init>()V

    return-object p0

    .line 157
    :pswitch_6
    new-instance p0, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda4;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda4;-><init>()V

    return-object p0

    .line 156
    :pswitch_7
    new-instance p0, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda3;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda3;-><init>()V

    return-object p0

    .line 155
    :pswitch_8
    new-instance p0, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda2;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda2;-><init>()V

    return-object p0

    .line 154
    :pswitch_9
    new-instance p0, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda0;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda0;-><init>()V

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method static final expectedState$lambda$0(Lcom/byd/lite/data/VehicleState;)Z
    .locals 1

    const-string v0, "s"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getLocked()Z

    move-result p0

    return p0
.end method

.method static final expectedState$lambda$1(Lcom/byd/lite/data/VehicleState;)Z
    .locals 1

    const-string v0, "s"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getLocked()Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method static final expectedState$lambda$2(Lcom/byd/lite/data/VehicleState;)Z
    .locals 1

    const-string v0, "s"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getAcOn()Z

    move-result p0

    return p0
.end method

.method static final expectedState$lambda$3(Lcom/byd/lite/data/VehicleState;)Z
    .locals 1

    const-string v0, "s"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getAcOn()Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method static final expectedState$lambda$4(Lcom/byd/lite/data/VehicleState;)Z
    .locals 1

    const-string v0, "s"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getAcOn()Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method static final expectedState$lambda$5(Lcom/byd/lite/data/VehicleState;)Z
    .locals 1

    const-string v0, "s"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getTrunkOpen()Z

    move-result p0

    return p0
.end method

.method static final expectedState$lambda$6(Lcom/byd/lite/data/VehicleState;)Z
    .locals 1

    const-string v0, "s"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getTrunkOpen()Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method static final expectedState$lambda$7(Lcom/byd/lite/data/VehicleState;)Z
    .locals 1

    const-string v0, "s"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getWindowsOpen()Z

    move-result p0

    return p0
.end method

.method static final expectedState$lambda$8(Lcom/byd/lite/data/VehicleState;)Z
    .locals 1

    const-string v0, "s"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getWindowsOpen()Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method static final expectedState$lambda$9(Lcom/byd/lite/data/VehicleState;)Z
    .locals 1

    const-string v0, "s"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getSkyWindowOpen()Z

    move-result p0

    return p0
.end method

.method private final parseOrRaw(Ljava/lang/String;)Ljava/lang/Object;
    .locals 4

    .line 217
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    .line 218
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-nez v1, :cond_0

    sget-object p0, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    const-string p1, "NULL"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    .line 219
    :cond_0
    :try_start_0
    sget-object v1, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    check-cast p0, Lcom/byd/lite/data/CarController;

    .line 220
    const-string p0, "["

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static {v0, p0, v3, v1, v2}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    new-instance p0, Lorg/json/JSONArray;

    invoke-direct {p0, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    new-instance p0, Lorg/json/JSONObject;

    invoke-direct {p0, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 219
    :goto_0
    invoke-static {p0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    sget-object v0, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 221
    :goto_1
    invoke-static {p0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_2

    move-object p1, p0

    :cond_2
    return-object p1
.end method

.method public static synthetic send$default(Lcom/byd/lite/data/CarController;Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const/4 p2, 0x0

    .line 117
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/byd/lite/data/CarController;->send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final snapshotJson(Lcom/byd/lite/data/VehicleState;)Lorg/json/JSONObject;
    .locals 3

    .line 225
    new-instance p0, Lorg/json/JSONObject;

    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    .line 226
    const-string v0, "modelName"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getModelName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 227
    const-string v0, "plate"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getPlate()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 228
    const-string/jumbo v0, "vin"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getVin()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 229
    const-string v0, "online"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getOnline()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 230
    const-string v0, "locked"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getLocked()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 231
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 232
    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getDoors()Lcom/byd/lite/data/DoorState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/byd/lite/data/DoorState;->getFrontLeft()Z

    move-result v1

    const-string v2, "frontLeft"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 233
    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getDoors()Lcom/byd/lite/data/DoorState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/byd/lite/data/DoorState;->getFrontRight()Z

    move-result v1

    const-string v2, "frontRight"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 234
    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getDoors()Lcom/byd/lite/data/DoorState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/byd/lite/data/DoorState;->getRearLeft()Z

    move-result v1

    const-string v2, "rearLeft"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 235
    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getDoors()Lcom/byd/lite/data/DoorState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/byd/lite/data/DoorState;->getRearRight()Z

    move-result v1

    const-string v2, "rearRight"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 236
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 231
    const-string v1, "doors"

    invoke-virtual {p0, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 237
    const-string/jumbo v0, "windowsOpen"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getWindowsOpen()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 238
    const-string v0, "trunkOpen"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTrunkOpen()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 239
    const-string v0, "skyWindowOpen"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getSkyWindowOpen()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 240
    const-string v0, "batteryPercent"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getBatteryPercent()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 241
    const-string v0, "rangeKm"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getRangeKm()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 242
    const-string v0, "charging"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getCharging()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 243
    const-string v0, "acOn"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getAcOn()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 244
    const-string v0, "acTempC"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getAcTempC()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 245
    const-string v0, "cycleMode"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getCycleMode()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 246
    const-string v0, "insideTempC"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getInsideTempC()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 247
    const-string v0, "outsideTempC"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getOutsideTempC()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 248
    const-string v0, "tireFl"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTireFl()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 249
    const-string v0, "tireFr"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTireFr()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 250
    const-string v0, "tireRl"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTireRl()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 251
    const-string v0, "tireRr"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getTireRr()D

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 252
    const-string v0, "odometerKm"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getOdometerKm()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 253
    const-string/jumbo v0, "updatedAt"

    invoke-virtual {p1}, Lcom/byd/lite/data/VehicleState;->getUpdatedAt()J

    move-result-wide v1

    invoke-virtual {p0, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    return-object p0
.end method

.method public static synthetic switchSource$default(Lcom/byd/lite/data/CarController;Lcom/byd/lite/data/cloud/SourceMode;ZILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x1

    .line 64
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/data/CarController;->switchSource(Lcom/byd/lite/data/cloud/SourceMode;Z)V

    return-void
.end method

.method static final switchSource$lambda$0()Lcom/byd/lite/data/cloud/CloudConfig;
    .locals 1

    .line 69
    sget-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudConfigStore;->getConfig()Lcom/byd/lite/data/cloud/CloudConfig;

    move-result-object v0

    return-object v0
.end method

.method private final updatePolling()V
    .locals 10

    .line 97
    sget-object p0, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    invoke-virtual {p0}, Lcom/byd/lite/data/cloud/CloudConfigStore;->getConfig()Lcom/byd/lite/data/cloud/CloudConfig;

    move-result-object p0

    .line 98
    sget-object v0, Lcom/byd/lite/data/CarController;->_mode:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {v0}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/byd/lite/data/cloud/SourceMode;->Cloud:Lcom/byd/lite/data/cloud/SourceMode;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-ne v0, v1, :cond_1

    invoke-virtual {p0}, Lcom/byd/lite/data/cloud/CloudConfig;->getPollEnabled()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-boolean v0, Lcom/byd/lite/data/CarController;->foreground:Z

    if-eqz v0, :cond_1

    .line 100
    sget-object v0, Lcom/byd/lite/data/CarController;->pollJob:Lkotlinx/coroutines/Job;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lkotlinx/coroutines/Job;->isActive()Z

    move-result v0

    if-ne v0, v2, :cond_0

    return-void

    .line 101
    :cond_0
    invoke-virtual {p0}, Lcom/byd/lite/data/cloud/CloudConfig;->getPollIntervalSec()I

    move-result p0

    const/4 v0, 0x1

    const/16 v1, 0xe10

    invoke-static {p0, v0, v1}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result p0

    int-to-long v0, p0

    const-wide/16 v4, 0x3e8

    mul-long/2addr v0, v4

    .line 102
    sget-object v4, Lcom/byd/lite/data/CarController;->scope:Lkotlinx/coroutines/CoroutineScope;

    new-instance p0, Lcom/byd/lite/data/CarController$updatePolling$1;

    invoke-direct {p0, v0, v1, v3}, Lcom/byd/lite/data/CarController$updatePolling$1;-><init>(JLkotlin/coroutines/Continuation;)V

    move-object v7, p0

    check-cast v7, Lkotlin/jvm/functions/Function2;

    const/4 v8, 0x3

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    move-result-object p0

    sput-object p0, Lcom/byd/lite/data/CarController;->pollJob:Lkotlinx/coroutines/Job;

    return-void

    .line 109
    :cond_1
    sget-object p0, Lcom/byd/lite/data/CarController;->pollJob:Lkotlinx/coroutines/Job;

    if-eqz p0, :cond_2

    invoke-static {p0, v3, v2, v3}, Lkotlinx/coroutines/Job$DefaultImpls;->cancel$default(Lkotlinx/coroutines/Job;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 110
    :cond_2
    sput-object v3, Lcom/byd/lite/data/CarController;->pollJob:Lkotlinx/coroutines/Job;

    return-void
.end method


# virtual methods
.method public final applyPollingConfig()V
    .locals 4

    .line 94
    sget-object v0, Lcom/byd/lite/data/CarController;->pollJob:Lkotlinx/coroutines/Job;

    const/4 v1, 0x0

    if-eqz v0, :cond_restart

    const/4 v2, 0x1

    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/Job$DefaultImpls;->cancel$default(Lkotlinx/coroutines/Job;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    :cond_restart
    sput-object v1, Lcom/byd/lite/data/CarController;->pollJob:Lkotlinx/coroutines/Job;

    invoke-direct {p0}, Lcom/byd/lite/data/CarController;->updatePolling()V

    return-void
.end method

.method public final cloudDebugJson()Ljava/lang/String;
    .locals 7

    .line 199
    sget-object v0, Lcom/byd/lite/data/CarController;->source:Lcom/byd/lite/data/CarDataSource;

    instance-of v1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 200
    :goto_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 201
    const-string v2, "app"

    const-string v3, "byd-lite"

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 202
    const-string v2, "exportedAt"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual {v1, v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 203
    new-instance v2, Ljava/text/SimpleDateFormat;

    const-string/jumbo v3, "yyyy-MM-dd HH:mm:ss"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v4

    invoke-direct {v2, v3, v4}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v3, Ljava/util/Date;

    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    invoke-virtual {v2, v3}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "exportedAtText"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 204
    const-string v2, "toString(...)"

    const/4 v3, 0x2

    const-string v4, "snapshot"

    if-nez v0, :cond_1

    .line 205
    const-string v0, "note"

    const-string/jumbo v5, "\u5f53\u524d\u4e0d\u662f\u4e91\u7aef\u6570\u636e\u6e90"

    invoke-virtual {v1, v0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 206
    invoke-virtual {p0}, Lcom/byd/lite/data/CarController;->currentState()Lcom/byd/lite/data/VehicleState;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/byd/lite/data/CarController;->snapshotJson(Lcom/byd/lite/data/VehicleState;)Lorg/json/JSONObject;

    move-result-object p0

    invoke-virtual {v1, v4, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 207
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->toString(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    .line 209
    :cond_1
    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getLastError()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_2

    sget-object v5, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    :cond_2
    const-string v6, "lastError"

    invoke-virtual {v1, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 210
    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getRawVehicles()Ljava/lang/String;

    move-result-object v5

    invoke-direct {p0, v5}, Lcom/byd/lite/data/CarController;->parseOrRaw(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    const-string/jumbo v6, "vehicleList"

    invoke-virtual {v1, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 211
    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getRawStatus()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/byd/lite/data/CarController;->parseOrRaw(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v5, "status"

    invoke-virtual {v1, v5, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 212
    invoke-virtual {p0}, Lcom/byd/lite/data/CarController;->currentState()Lcom/byd/lite/data/VehicleState;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/byd/lite/data/CarController;->snapshotJson(Lcom/byd/lite/data/VehicleState;)Lorg/json/JSONObject;

    move-result-object p0

    invoke-virtual {v1, v4, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 213
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->toString(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final cloudDebugText()Ljava/lang/String;
    .locals 5

    .line 189
    sget-object p0, Lcom/byd/lite/data/CarController;->source:Lcom/byd/lite/data/CarDataSource;

    instance-of v0, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-nez p0, :cond_1

    const-string/jumbo p0, "\u5f53\u524d\u4e0d\u662f\u4e91\u7aef\u6570\u636e\u6e90"

    return-object p0

    .line 190
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    invoke-virtual {p0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getLastError()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    const-string/jumbo v2, "\u6700\u8fd1\u9519\u8bef\uff1a"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "\n\n"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    :cond_2
    const-string/jumbo v1, "\u2014 \u8f66\u8f86\u5217\u8868 \u2014\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {p0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getRawVehicles()Ljava/lang/String;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    const-string v4, "(\u7a7a)"

    if-eqz v3, :cond_3

    move-object v2, v4

    :cond_3
    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "\n\n\u2014 \u72b6\u6001\u539f\u59cb\u6570\u636e(getStatusNow) \u2014\n"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    invoke-virtual {p0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getRawStatus()Ljava/lang/String;

    move-result-object p0

    check-cast p0, Ljava/lang/CharSequence;

    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    :cond_4
    move-object v4, p0

    :goto_1
    check-cast v4, Ljava/lang/String;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public final currentState()Lcom/byd/lite/data/VehicleState;
    .locals 0

    .line 257
    sget-object p0, Lcom/byd/lite/data/CarController;->_state:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {p0}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/data/VehicleState;

    return-object p0
.end method

.method public final declared-synchronized ensureInit(Landroid/content/Context;)V
    .locals 46

    move-object/from16 v1, p0

    monitor-enter p0

    :try_start_0
    const-string v0, "context"

    move-object/from16 v2, p1

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    sget-object v0, Lcom/byd/lite/data/CarController;->source:Lcom/byd/lite/data/CarDataSource;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    .line 55
    :cond_0
    :try_start_1
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 56
    sput-object v0, Lcom/byd/lite/data/CarController;->appContext:Landroid/content/Context;

    .line 57
    sget-object v2, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v2, v0}, Lcom/byd/lite/data/cloud/CloudConfigStore;->init(Landroid/content/Context;)V

    .line 58
    sget-object v2, Lcom/byd/lite/data/CarController;->_state:Lkotlinx/coroutines/flow/MutableStateFlow;

    sget-object v3, Lcom/byd/lite/data/SnapshotStore;->INSTANCE:Lcom/byd/lite/data/SnapshotStore;

    invoke-virtual {v3, v0}, Lcom/byd/lite/data/SnapshotStore;->load(Landroid/content/Context;)Lcom/byd/lite/data/VehicleState;

    move-result-object v0

    if-nez v0, :cond_1

    new-instance v3, Lcom/byd/lite/data/VehicleState;

    const v44, 0x1fffffff

    const/16 v45, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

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

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const-wide/16 v30, 0x0

    const-wide/16 v32, 0x0

    const-wide/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const-wide/16 v40, 0x0

    const-wide/16 v42, 0x0

    invoke-direct/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v0, v3

    :cond_1
    invoke-interface {v2, v0}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 59
    sget-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudConfigStore;->getMode()Lcom/byd/lite/data/cloud/SourceMode;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Lcom/byd/lite/data/CarController;->switchSource(Lcom/byd/lite/data/cloud/SourceMode;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final getBusy()Lkotlinx/coroutines/flow/StateFlow;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 43
    sget-object p0, Lcom/byd/lite/data/CarController;->busy:Lkotlinx/coroutines/flow/StateFlow;

    return-object p0
.end method

.method public final getCapabilities()Lcom/byd/lite/data/VehicleCapabilities;
    .locals 0

    .line 115
    sget-object p0, Lcom/byd/lite/data/CarController;->source:Lcom/byd/lite/data/CarDataSource;

    if-eqz p0, :cond_1

    invoke-interface {p0}, Lcom/byd/lite/data/CarDataSource;->getCapabilities()Lcom/byd/lite/data/VehicleCapabilities;

    move-result-object p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    return-object p0

    :cond_1
    :goto_0
    sget-object p0, Lcom/byd/lite/data/VehicleCapabilities;->Companion:Lcom/byd/lite/data/VehicleCapabilities$Companion;

    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleCapabilities$Companion;->getDefault()Lcom/byd/lite/data/VehicleCapabilities;

    move-result-object p0

    return-object p0
.end method

.method public final getMode()Lkotlinx/coroutines/flow/StateFlow;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/byd/lite/data/cloud/SourceMode;",
            ">;"
        }
    .end annotation

    .line 39
    sget-object p0, Lcom/byd/lite/data/CarController;->mode:Lkotlinx/coroutines/flow/StateFlow;

    return-object p0
.end method

.method public final getOnStateChanged()Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroid/content/Context;",
            "Lcom/byd/lite/data/VehicleState;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 50
    sget-object p0, Lcom/byd/lite/data/CarController;->onStateChanged:Lkotlin/jvm/functions/Function2;

    return-object p0
.end method

.method public final getState()Lkotlinx/coroutines/flow/StateFlow;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/byd/lite/data/VehicleState;",
            ">;"
        }
    .end annotation

    .line 36
    sget-object p0, Lcom/byd/lite/data/CarController;->state:Lkotlinx/coroutines/flow/StateFlow;

    return-object p0
.end method

.method public final getStatus()Lkotlinx/coroutines/flow/StateFlow;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 47
    sget-object p0, Lcom/byd/lite/data/CarController;->status:Lkotlinx/coroutines/flow/StateFlow;

    return-object p0
.end method

.method public final refresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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

    .line 168
    sget-object p0, Lcom/byd/lite/data/CarController;->_busy:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {p0}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_0

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0

    .line 169
    :cond_0
    sget-object p0, Lcom/byd/lite/data/CarController;->source:Lcom/byd/lite/data/CarDataSource;

    if-eqz p0, :cond_2

    invoke-interface {p0, p1}, Lcom/byd/lite/data/CarDataSource;->refresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object p1

    if-ne p0, p1, :cond_1

    return-object p0

    :cond_1
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0

    .line 170
    :cond_2
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public final send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/ControlCommand;",
            "Lorg/json/JSONObject;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/data/ControlResult;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    const-string/jumbo v3, "\u6b63\u5728\u4e0b\u53d1\uff1a"

    instance-of v4, v2, Lcom/byd/lite/data/CarController$send$1;

    if-eqz v4, :cond_0

    move-object v4, v2

    check-cast v4, Lcom/byd/lite/data/CarController$send$1;

    iget v5, v4, Lcom/byd/lite/data/CarController$send$1;->label:I

    const/high16 v6, -0x80000000

    and-int/2addr v5, v6

    if-eqz v5, :cond_0

    iget v2, v4, Lcom/byd/lite/data/CarController$send$1;->label:I

    sub-int/2addr v2, v6

    iput v2, v4, Lcom/byd/lite/data/CarController$send$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v4, Lcom/byd/lite/data/CarController$send$1;

    invoke-direct {v4, v1, v2}, Lcom/byd/lite/data/CarController$send$1;-><init>(Lcom/byd/lite/data/CarController;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v2, v4, Lcom/byd/lite/data/CarController$send$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v5

    .line 117
    iget v6, v4, Lcom/byd/lite/data/CarController$send$1;->label:I

    const/4 v7, 0x4

    const/4 v8, 0x2

    const/4 v9, 0x3

    const/4 v10, 0x0

    const/4 v11, 0x1

    if-eqz v6, :cond_5

    if-eq v6, v11, :cond_4

    if-eq v6, v8, :cond_3

    if-eq v6, v9, :cond_2

    if-ne v6, v7, :cond_1

    iget v3, v4, Lcom/byd/lite/data/CarController$send$1;->I$0:I

    iget-boolean v0, v4, Lcom/byd/lite/data/CarController$send$1;->Z$0:Z

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$6:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/data/CarController;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$5:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lkotlin/jvm/functions/Function1;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$4:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Ljava/lang/String;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$3:Ljava/lang/Object;

    move-object v11, v0

    check-cast v11, Lcom/byd/lite/data/ControlResult;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$2:Ljava/lang/Object;

    move-object v12, v0

    check-cast v12, Lcom/byd/lite/data/CarDataSource;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$1:Ljava/lang/Object;

    move-object v13, v0

    check-cast v13, Lorg/json/JSONObject;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$0:Ljava/lang/Object;

    move-object v14, v0

    check-cast v14, Lcom/byd/lite/data/ControlCommand;

    :try_start_0
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_8

    :catchall_0
    move-exception v0

    goto/16 :goto_9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget v0, v4, Lcom/byd/lite/data/CarController$send$1;->I$0:I

    iget-boolean v3, v4, Lcom/byd/lite/data/CarController$send$1;->Z$0:Z

    iget-object v6, v4, Lcom/byd/lite/data/CarController$send$1;->L$5:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/functions/Function1;

    iget-object v8, v4, Lcom/byd/lite/data/CarController$send$1;->L$4:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    iget-object v11, v4, Lcom/byd/lite/data/CarController$send$1;->L$3:Ljava/lang/Object;

    check-cast v11, Lcom/byd/lite/data/ControlResult;

    iget-object v12, v4, Lcom/byd/lite/data/CarController$send$1;->L$2:Ljava/lang/Object;

    check-cast v12, Lcom/byd/lite/data/CarDataSource;

    iget-object v13, v4, Lcom/byd/lite/data/CarController$send$1;->L$1:Ljava/lang/Object;

    check-cast v13, Lorg/json/JSONObject;

    iget-object v14, v4, Lcom/byd/lite/data/CarController$send$1;->L$0:Ljava/lang/Object;

    check-cast v14, Lcom/byd/lite/data/ControlCommand;

    :try_start_1
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    move-object v2, v13

    move v13, v0

    goto/16 :goto_6

    :cond_3
    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$6:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/data/CarController;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$5:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$4:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$3:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lcom/byd/lite/data/ControlResult;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$2:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/data/CarDataSource;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$1:Ljava/lang/Object;

    check-cast v0, Lorg/json/JSONObject;

    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/data/ControlCommand;

    :try_start_2
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto/16 :goto_2

    :catchall_1
    move-exception v0

    goto/16 :goto_3

    :cond_4
    iget-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$2:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/data/CarDataSource;

    iget-object v3, v4, Lcom/byd/lite/data/CarController$send$1;->L$1:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    iget-object v6, v4, Lcom/byd/lite/data/CarController$send$1;->L$0:Ljava/lang/Object;

    check-cast v6, Lcom/byd/lite/data/ControlCommand;

    :try_start_3
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    move-object/from16 v16, v2

    move-object v2, v0

    move-object v0, v6

    move-object/from16 v6, v16

    goto/16 :goto_1

    :catchall_2
    move-exception v0

    goto/16 :goto_c

    :cond_5
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 118
    invoke-virtual {v0}, Lcom/byd/lite/data/ControlCommand;->getLabel()Ljava/lang/String;

    move-result-object v2

    sget-object v6, Lcom/byd/lite/data/CarController;->_busy:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {v6}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v12

    new-instance v13, Ljava/lang/StringBuilder;

    const-string v14, "send "

    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v13, " busy="

    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v12, "BYDLite"

    invoke-static {v12, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    invoke-interface {v6}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_6

    new-instance v0, Lcom/byd/lite/data/ControlResult$Failure;

    const-string/jumbo v1, "\u64cd\u4f5c\u8fdb\u884c\u4e2d\uff0c\u8bf7\u7a0d\u5019"

    invoke-direct {v0, v1}, Lcom/byd/lite/data/ControlResult$Failure;-><init>(Ljava/lang/String;)V

    return-object v0

    .line 120
    :cond_6
    sget-object v2, Lcom/byd/lite/data/CarController;->source:Lcom/byd/lite/data/CarDataSource;

    if-nez v2, :cond_7

    new-instance v0, Lcom/byd/lite/data/ControlResult$Failure;

    const-string/jumbo v1, "\u63a7\u5236\u5668\u672a\u521d\u59cb\u5316"

    invoke-direct {v0, v1}, Lcom/byd/lite/data/ControlResult$Failure;-><init>(Ljava/lang/String;)V

    return-object v0

    .line 121
    :cond_7
    invoke-static {v11}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v12

    invoke-interface {v6, v12}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 123
    :try_start_4
    sget-object v6, Lcom/byd/lite/data/CarController;->_status:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-virtual {v0}, Lcom/byd/lite/data/ControlCommand;->getLabel()Ljava/lang/String;

    move-result-object v12

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string/jumbo v12, "\u2026"

    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v6, v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 124
    iput-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$0:Ljava/lang/Object;

    invoke-static/range {p2 .. p2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/CarController$send$1;->L$1:Ljava/lang/Object;

    iput-object v2, v4, Lcom/byd/lite/data/CarController$send$1;->L$2:Ljava/lang/Object;

    iput v11, v4, Lcom/byd/lite/data/CarController$send$1;->label:I

    move-object/from16 v3, p2

    invoke-interface {v2, v0, v3, v4}, Lcom/byd/lite/data/CarDataSource;->send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v5, :cond_8

    goto/16 :goto_7

    .line 117
    :cond_8
    :goto_1
    check-cast v6, Lcom/byd/lite/data/ControlResult;

    .line 125
    instance-of v11, v6, Lcom/byd/lite/data/ControlResult$Failure;

    if-eqz v11, :cond_9

    .line 126
    sget-object v0, Lcom/byd/lite/data/CarController;->_status:Lkotlinx/coroutines/flow/MutableStateFlow;

    move-object v1, v6

    check-cast v1, Lcom/byd/lite/data/ControlResult$Failure;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlResult$Failure;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 148
    sget-object v0, Lcom/byd/lite/data/CarController;->_busy:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    return-object v6

    .line 129
    :cond_9
    :try_start_5
    const-string v11, "null cannot be cast to non-null type com.byd.lite.data.ControlResult.Success"

    invoke-static {v6, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v11, v6

    check-cast v11, Lcom/byd/lite/data/ControlResult$Success;

    invoke-virtual {v11}, Lcom/byd/lite/data/ControlResult$Success;->getMessage()Ljava/lang/String;

    move-result-object v11

    .line 131
    sget-object v12, Lcom/byd/lite/data/CarController;->_status:Lkotlinx/coroutines/flow/MutableStateFlow;

    const-string/jumbo v13, "\u6b63\u5728\u5237\u65b0\u8f66\u51b5\u2026"

    invoke-interface {v12, v13}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 132
    invoke-direct {v1, v0}, Lcom/byd/lite/data/CarController;->expectedState(Lcom/byd/lite/data/ControlCommand;)Lkotlin/jvm/functions/Function1;

    move-result-object v12
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    if-nez v12, :cond_b

    .line 134
    :try_start_6
    sget-object v7, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    move-object v7, v1

    check-cast v7, Lcom/byd/lite/data/CarController;

    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$0:Ljava/lang/Object;

    invoke-static {v3}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$1:Ljava/lang/Object;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$2:Ljava/lang/Object;

    iput-object v6, v4, Lcom/byd/lite/data/CarController$send$1;->L$3:Ljava/lang/Object;

    iput-object v11, v4, Lcom/byd/lite/data/CarController$send$1;->L$4:Ljava/lang/Object;

    invoke-static {v12}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$5:Ljava/lang/Object;

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$6:Ljava/lang/Object;

    iput v8, v4, Lcom/byd/lite/data/CarController$send$1;->label:I

    invoke-interface {v2, v4}, Lcom/byd/lite/data/CarDataSource;->refresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    if-ne v0, v5, :cond_a

    goto/16 :goto_7

    :cond_a
    move-object v3, v6

    move-object v1, v11

    :goto_2
    :try_start_7
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    goto :goto_4

    :catchall_3
    move-exception v0

    move-object v3, v6

    move-object v1, v11

    :goto_3
    :try_start_8
    sget-object v2, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_4
    invoke-static {v0}, Lkotlin/Result;->box-impl(Ljava/lang/Object;)Lkotlin/Result;

    goto/16 :goto_b

    .line 136
    :cond_b
    invoke-interface {v2}, Lcom/byd/lite/data/CarDataSource;->getState()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v8

    invoke-interface {v8}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v8

    invoke-interface {v12, v8}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    move-object v13, v4

    move-object v4, v3

    move v3, v8

    move-object v8, v6

    move-object v6, v13

    move v13, v10

    :goto_5
    if-nez v3, :cond_e

    if-ge v13, v9, :cond_e

    add-int/lit8 v13, v13, 0x1

    .line 140
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    iput-object v14, v6, Lcom/byd/lite/data/CarController$send$1;->L$0:Ljava/lang/Object;

    invoke-static {v4}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    iput-object v14, v6, Lcom/byd/lite/data/CarController$send$1;->L$1:Ljava/lang/Object;

    iput-object v2, v6, Lcom/byd/lite/data/CarController$send$1;->L$2:Ljava/lang/Object;

    iput-object v8, v6, Lcom/byd/lite/data/CarController$send$1;->L$3:Ljava/lang/Object;

    iput-object v11, v6, Lcom/byd/lite/data/CarController$send$1;->L$4:Ljava/lang/Object;

    iput-object v12, v6, Lcom/byd/lite/data/CarController$send$1;->L$5:Ljava/lang/Object;

    const/4 v14, 0x0

    iput-object v14, v6, Lcom/byd/lite/data/CarController$send$1;->L$6:Ljava/lang/Object;

    iput-boolean v3, v6, Lcom/byd/lite/data/CarController$send$1;->Z$0:Z

    iput v13, v6, Lcom/byd/lite/data/CarController$send$1;->I$0:I

    iput v9, v6, Lcom/byd/lite/data/CarController$send$1;->label:I

    const-wide/16 v14, 0x5dc

    invoke-static {v14, v15, v6}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v14
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    if-ne v14, v5, :cond_c

    goto :goto_7

    :cond_c
    move-object v14, v12

    move-object v12, v2

    move-object v2, v4

    move-object v4, v6

    move-object v6, v14

    move-object v14, v11

    move-object v11, v8

    move-object v8, v14

    move-object v14, v0

    .line 141
    :goto_6
    :try_start_9
    sget-object v0, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    move-object v0, v1

    check-cast v0, Lcom/byd/lite/data/CarController;

    invoke-static {v14}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$0:Ljava/lang/Object;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$1:Ljava/lang/Object;

    iput-object v12, v4, Lcom/byd/lite/data/CarController$send$1;->L$2:Ljava/lang/Object;

    iput-object v11, v4, Lcom/byd/lite/data/CarController$send$1;->L$3:Ljava/lang/Object;

    iput-object v8, v4, Lcom/byd/lite/data/CarController$send$1;->L$4:Ljava/lang/Object;

    iput-object v6, v4, Lcom/byd/lite/data/CarController$send$1;->L$5:Ljava/lang/Object;

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v4, Lcom/byd/lite/data/CarController$send$1;->L$6:Ljava/lang/Object;

    iput-boolean v3, v4, Lcom/byd/lite/data/CarController$send$1;->Z$0:Z

    iput v13, v4, Lcom/byd/lite/data/CarController$send$1;->I$0:I

    iput v7, v4, Lcom/byd/lite/data/CarController$send$1;->label:I

    invoke-interface {v12, v4}, Lcom/byd/lite/data/CarDataSource;->refresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    if-ne v0, v5, :cond_d

    :goto_7
    return-object v5

    :cond_d
    move v3, v13

    move-object v13, v2

    :goto_8
    :try_start_a
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    goto :goto_a

    :catchall_4
    move-exception v0

    move v3, v13

    move-object v13, v2

    :goto_9
    :try_start_b
    sget-object v2, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_a
    move-object v0, v11

    move-object v11, v8

    move-object v8, v0

    move-object v2, v12

    move-object v0, v14

    move-object v12, v6

    move-object v6, v4

    move-object v4, v13

    move v13, v3

    .line 142
    invoke-interface {v2}, Lcom/byd/lite/data/CarDataSource;->getState()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v3

    invoke-interface {v3}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v12, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    goto/16 :goto_5

    :cond_e
    move-object v3, v8

    move-object v1, v11

    .line 145
    :goto_b
    sget-object v0, Lcom/byd/lite/data/CarController;->_status:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {v0, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 148
    sget-object v0, Lcom/byd/lite/data/CarController;->_busy:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    return-object v3

    :goto_c
    sget-object v1, Lcom/byd/lite/data/CarController;->_busy:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {v1, v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    throw v0
.end method

.method public final setAcTemp(D)V
    .locals 1

    .line 184
    sget-object p0, Lcom/byd/lite/data/CarController;->source:Lcom/byd/lite/data/CarDataSource;

    instance-of v0, p0, Lcom/byd/lite/data/MockCarDataSource;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/byd/lite/data/MockCarDataSource;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/data/MockCarDataSource;->setAcTemp(D)V

    :cond_1
    return-void
.end method

.method public final setForeground(Z)V
    .locals 0

    .line 89
    sput-boolean p1, Lcom/byd/lite/data/CarController;->foreground:Z

    .line 90
    invoke-direct {p0}, Lcom/byd/lite/data/CarController;->updatePolling()V

    return-void
.end method

.method public final setOnStateChanged(Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroid/content/Context;",
            "-",
            "Lcom/byd/lite/data/VehicleState;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 50
    sput-object p1, Lcom/byd/lite/data/CarController;->onStateChanged:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public final declared-synchronized switchSource(Lcom/byd/lite/data/cloud/SourceMode;Z)V
    .locals 10

    monitor-enter p0

    :try_start_0
    const-string v0, "mode"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    sget-object v0, Lcom/byd/lite/data/CarController;->appContext:Landroid/content/Context;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    .line 66
    :cond_0
    :try_start_1
    sget-object v1, Lcom/byd/lite/data/CarController;->collectJob:Lkotlinx/coroutines/Job;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    invoke-static {v1, v3, v2, v3}, Lkotlinx/coroutines/Job$DefaultImpls;->cancel$default(Lkotlinx/coroutines/Job;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 67
    :cond_1
    sget-object v1, Lcom/byd/lite/data/CarController$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/SourceMode;->ordinal()I

    move-result v4

    aget v1, v1, v4

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    .line 69
    new-instance v1, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    sget-object v2, Lcom/byd/lite/data/CarController;->_state:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/byd/lite/data/VehicleState;

    new-instance v4, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda1;

    invoke-direct {v4}, Lcom/byd/lite/data/CarController$$ExternalSyntheticLambda1;-><init>()V

    invoke-direct {v1, v2, v0, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSource;-><init>(Lcom/byd/lite/data/VehicleState;Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V

    check-cast v1, Lcom/byd/lite/data/CarDataSource;

    goto :goto_0

    .line 67
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 68
    :cond_3
    new-instance v1, Lcom/byd/lite/data/MockCarDataSource;

    sget-object v2, Lcom/byd/lite/data/CarController;->_state:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/byd/lite/data/VehicleState;

    invoke-direct {v1, v2}, Lcom/byd/lite/data/MockCarDataSource;-><init>(Lcom/byd/lite/data/VehicleState;)V

    check-cast v1, Lcom/byd/lite/data/CarDataSource;

    .line 71
    :goto_0
    sput-object v1, Lcom/byd/lite/data/CarController;->source:Lcom/byd/lite/data/CarDataSource;

    .line 72
    sget-object v2, Lcom/byd/lite/data/CarController;->_mode:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {v2, p1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    if-eqz p2, :cond_4

    .line 73
    sget-object p2, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    invoke-virtual {p2, v0, p1}, Lcom/byd/lite/data/cloud/CloudConfigStore;->setMode(Landroid/content/Context;Lcom/byd/lite/data/cloud/SourceMode;)V

    .line 74
    :cond_4
    sget-object v4, Lcom/byd/lite/data/CarController;->scope:Lkotlinx/coroutines/CoroutineScope;

    new-instance p2, Lcom/byd/lite/data/CarController$switchSource$1;

    invoke-direct {p2, v1, v0, v3}, Lcom/byd/lite/data/CarController$switchSource$1;-><init>(Lcom/byd/lite/data/CarDataSource;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    move-object v7, p2

    check-cast v7, Lkotlin/jvm/functions/Function2;

    const/4 v8, 0x3

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    move-result-object p2

    move-object v0, v4

    sput-object p2, Lcom/byd/lite/data/CarController;->collectJob:Lkotlinx/coroutines/Job;

    .line 81
    sget-object p2, Lcom/byd/lite/data/cloud/SourceMode;->Cloud:Lcom/byd/lite/data/cloud/SourceMode;

    if-ne p1, p2, :cond_5

    .line 82
    new-instance p1, Lcom/byd/lite/data/CarController$switchSource$2;

    invoke-direct {p1, v1, v3}, Lcom/byd/lite/data/CarController$switchSource$2;-><init>(Lcom/byd/lite/data/CarDataSource;Lkotlin/coroutines/Continuation;)V

    move-object v3, p1

    check-cast v3, Lkotlin/jvm/functions/Function2;

    const/4 v4, 0x3

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    .line 84
    :cond_5
    invoke-direct {p0}, Lcom/byd/lite/data/CarController;->updatePolling()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final testCloud(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/byd/lite/data/CarController$testCloud$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/byd/lite/data/CarController$testCloud$1;

    iget v1, v0, Lcom/byd/lite/data/CarController$testCloud$1;->label:I

    const/high16 v2, -0x80000000

    and-int/2addr v1, v2

    if-eqz v1, :cond_0

    iget p0, v0, Lcom/byd/lite/data/CarController$testCloud$1;->label:I

    sub-int/2addr p0, v2

    iput p0, v0, Lcom/byd/lite/data/CarController$testCloud$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/byd/lite/data/CarController$testCloud$1;

    invoke-direct {v0, p0, p1}, Lcom/byd/lite/data/CarController$testCloud$1;-><init>(Lcom/byd/lite/data/CarController;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p0, v0, Lcom/byd/lite/data/CarController$testCloud$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object p1

    .line 173
    iget v1, v0, Lcom/byd/lite/data/CarController$testCloud$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v2, :cond_1

    iget-wide v1, v0, Lcom/byd/lite/data/CarController$testCloud$1;->J$0:J

    iget-object p1, v0, Lcom/byd/lite/data/CarController$testCloud$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/byd/lite/data/CarDataSource;

    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 174
    sget-object p0, Lcom/byd/lite/data/CarController;->source:Lcom/byd/lite/data/CarDataSource;

    .line 175
    instance-of v1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    if-nez v1, :cond_3

    const-string/jumbo p0, "\u5f53\u524d\u4e0d\u662f\u4e91\u7aef\u6570\u636e\u6e90"

    return-object p0

    .line 176
    :cond_3
    move-object v1, p0

    check-cast v1, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    invoke-virtual {v1}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getState()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v3

    invoke-interface {v3}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/byd/lite/data/VehicleState;

    invoke-virtual {v3}, Lcom/byd/lite/data/VehicleState;->getUpdatedAt()J

    move-result-wide v3

    .line 177
    iput-object p0, v0, Lcom/byd/lite/data/CarController$testCloud$1;->L$0:Ljava/lang/Object;

    iput-wide v3, v0, Lcom/byd/lite/data/CarController$testCloud$1;->J$0:J

    iput v2, v0, Lcom/byd/lite/data/CarController$testCloud$1;->label:I

    invoke-virtual {v1, v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->refresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, p1, :cond_4

    return-object p1

    :cond_4
    move-object p1, p0

    move-wide v1, v3

    .line 178
    :goto_1
    check-cast p1, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getLastError()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_5

    .line 179
    new-instance p1, Ljava/lang/StringBuilder;

    const-string/jumbo v0, "\u5931\u8d25\uff1a"

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 180
    :cond_5
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getState()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object p0

    invoke-interface {p0}, Lkotlinx/coroutines/flow/StateFlow;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/data/VehicleState;

    invoke-virtual {p0}, Lcom/byd/lite/data/VehicleState;->getUpdatedAt()J

    move-result-wide p0

    cmp-long p0, p0, v1

    if-eqz p0, :cond_6

    const-string/jumbo p0, "\u8fde\u63a5\u6210\u529f"

    return-object p0

    :cond_6
    const-string/jumbo p0, "\u672a\u83b7\u53d6\u5230\u6570\u636e"

    return-object p0
.end method
