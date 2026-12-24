.class public final Lcom/byd/lite/data/cloud/CloudCarDataSource;
.super Lcom/byd/lite/data/BaseCarDataSource;
.source "CloudCarDataSource.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCloudCarDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudCarDataSource.kt\ncom/byd/lite/data/cloud/CloudCarDataSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,294:1\n1#2:295\n116#3,11:296\n*S KotlinDebug\n*F\n+ 1 CloudCarDataSource.kt\ncom/byd/lite/data/cloud/CloudCarDataSource\n*L\n46#1:296,11\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0008H\u0002J\u000e\u0010 \u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010!J)\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0012\u0010%\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00160&\"\u00020\u0016H\u0002\u00a2\u0006\u0002\u0010\'J\u0016\u0010(\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0008H\u0082@\u00a2\u0006\u0002\u0010)J\u001a\u0010*\u001a\u0004\u0018\u00010$2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0016H\u0002J\u000e\u0010.\u001a\u00020/H\u0096@\u00a2\u0006\u0002\u0010!J \u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0008\u00104\u001a\u0004\u0018\u00010$H\u0096@\u00a2\u0006\u0002\u00105R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u000cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u0019R\u001e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u0019\u00ca\u0001\u000c\u00087\u0012\u0008\u00088\u0012\u0004\u0008\u0003\u0010\u0000\u00a8\u00066"
    }
    d2 = {
        "Lcom/byd/lite/data/cloud/CloudCarDataSource;",
        "Lcom/byd/lite/data/BaseCarDataSource;",
        "initial",
        "Lcom/byd/lite/data/VehicleState;",
        "context",
        "Landroid/content/Context;",
        "configProvider",
        "Lkotlin/Function0;",
        "Lcom/byd/lite/data/cloud/CloudConfig;",
        "<init>",
        "(Lcom/byd/lite/data/VehicleState;Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V",
        "mutex",
        "Lkotlinx/coroutines/sync/Mutex;",
        "api",
        "Lcom/byd/lite/data/cloud/BydGeekApi;",
        "session",
        "Lcom/byd/lite/data/cloud/BydSession;",
        "idType",
        "",
        "vehicleLoaded",
        "",
        "value",
        "",
        "lastError",
        "getLastError",
        "()Ljava/lang/String;",
        "rawStatus",
        "getRawStatus",
        "rawVehicles",
        "getRawVehicles",
        "client",
        "cfg",
        "ensureSession",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "firstNonBlank",
        "o",
        "Lorg/json/JSONObject;",
        "keys",
        "",
        "(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;",
        "ensureVehicle",
        "(Lcom/byd/lite/data/cloud/CloudConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "pickVehicle",
        "list",
        "Lorg/json/JSONArray;",
        "vin",
        "refresh",
        "",
        "send",
        "Lcom/byd/lite/data/ControlResult;",
        "command",
        "Lcom/byd/lite/data/ControlCommand;",
        "params",
        "(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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
.field public static final $stable:I = 0x8


# instance fields
.field private api:Lcom/byd/lite/data/cloud/BydGeekApi;

.field private final configProvider:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lcom/byd/lite/data/cloud/CloudConfig;",
            ">;"
        }
    .end annotation
.end field

.field private final context:Landroid/content/Context;

.field private idType:I

.field private volatile lastError:Ljava/lang/String;

.field private final mutex:Lkotlinx/coroutines/sync/Mutex;

.field private volatile rawStatus:Ljava/lang/String;

.field private volatile rawVehicles:Ljava/lang/String;

.field private session:Lcom/byd/lite/data/cloud/BydSession;

.field private vehicleLoaded:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/byd/lite/data/VehicleState;Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/VehicleState;",
            "Landroid/content/Context;",
            "Lkotlin/jvm/functions/Function0<",
            "Lcom/byd/lite/data/cloud/CloudConfig;",
            ">;)V"
        }
    .end annotation

    const-string v0, "initial"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configProvider"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    invoke-direct {p0, p1}, Lcom/byd/lite/data/BaseCarDataSource;-><init>(Lcom/byd/lite/data/VehicleState;)V

    .line 24
    iput-object p2, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->context:Landroid/content/Context;

    .line 25
    iput-object p3, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->configProvider:Lkotlin/jvm/functions/Function0;

    const/4 p1, 0x1

    const/4 p2, 0x0

    const/4 p3, 0x0

    .line 28
    invoke-static {p3, p1, p2}, Lkotlinx/coroutines/sync/MutexKt;->Mutex$default(ZILjava/lang/Object;)Lkotlinx/coroutines/sync/Mutex;

    move-result-object p1

    iput-object p1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->mutex:Lkotlinx/coroutines/sync/Mutex;

    .line 30
    sget-object p1, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfigStore;->getSession()Lcom/byd/lite/data/cloud/BydSession;

    move-result-object p1

    iput-object p1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->session:Lcom/byd/lite/data/cloud/BydSession;

    .line 31
    sget-object p1, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfigStore;->getConfig()Lcom/byd/lite/data/cloud/CloudConfig;

    move-result-object p1

    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getIdentifierType()I

    move-result p1

    iput p1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->idType:I

    .line 37
    const-string p1, ""

    iput-object p1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->rawStatus:Ljava/lang/String;

    .line 40
    iput-object p1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->rawVehicles:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$ensureSession(Lcom/byd/lite/data/cloud/CloudCarDataSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 22
    invoke-direct {p0, p1}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->ensureSession(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$ensureVehicle(Lcom/byd/lite/data/cloud/CloudCarDataSource;Lcom/byd/lite/data/cloud/CloudConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 22
    invoke-direct {p0, p1, p2}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->ensureVehicle(Lcom/byd/lite/data/cloud/CloudConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final client(Lcom/byd/lite/data/cloud/CloudConfig;)Lcom/byd/lite/data/cloud/BydGeekApi;
    .locals 1

    .line 44
    iget-object v0, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->api:Lcom/byd/lite/data/cloud/BydGeekApi;

    if-nez v0, :cond_0

    new-instance v0, Lcom/byd/lite/data/cloud/BydGeekApi;

    invoke-direct {v0, p1}, Lcom/byd/lite/data/cloud/BydGeekApi;-><init>(Lcom/byd/lite/data/cloud/CloudConfig;)V

    iput-object v0, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->api:Lcom/byd/lite/data/cloud/BydGeekApi;

    :cond_0
    return-object v0
.end method

.method private final ensureSession(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/data/cloud/BydSession;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;

    iget v1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->label:I

    const/high16 v2, -0x80000000

    and-int/2addr v1, v2

    if-eqz v1, :cond_0

    iget p1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->label:I

    sub-int/2addr p1, v2

    iput p1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;

    invoke-direct {v0, p0, p1}, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;-><init>(Lcom/byd/lite/data/cloud/CloudCarDataSource;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v1

    .line 46
    iget v2, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->L$1:Ljava/lang/Object;

    check-cast v1, Lcom/byd/lite/data/cloud/CloudConfig;

    iget-object v0, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p0

    goto/16 :goto_5

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object v2, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->mutex:Lkotlinx/coroutines/sync/Mutex;

    .line 301
    iput-object p1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->label:I

    invoke-interface {p1, v5, v0}, Lkotlinx/coroutines/sync/Mutex;->lock(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    goto :goto_2

    .line 47
    :cond_4
    :goto_1
    :try_start_1
    iget-object v2, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->configProvider:Lkotlin/jvm/functions/Function0;

    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/byd/lite/data/cloud/CloudConfig;

    .line 48
    invoke-virtual {v2}, Lcom/byd/lite/data/cloud/CloudConfig;->isComplete()Z

    move-result v4

    if-eqz v4, :cond_7

    .line 49
    iget-object v4, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->session:Lcom/byd/lite/data/cloud/BydSession;

    invoke-virtual {v4}, Lcom/byd/lite/data/cloud/BydSession;->isValid()Z

    move-result v4

    if-eqz v4, :cond_5

    iget-object p0, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->session:Lcom/byd/lite/data/cloud/BydSession;

    goto :goto_4

    .line 50
    :cond_5
    invoke-direct {p0, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->client(Lcom/byd/lite/data/cloud/CloudConfig;)Lcom/byd/lite/data/cloud/BydGeekApi;

    move-result-object v4

    invoke-virtual {v2}, Lcom/byd/lite/data/cloud/CloudConfig;->getUsername()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2}, Lcom/byd/lite/data/cloud/CloudConfig;->getPassword()Ljava/lang/String;

    move-result-object v7

    iput-object p1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->L$0:Ljava/lang/Object;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureSession$1;->label:I

    invoke-virtual {v4, v6, v7, v0}, Lcom/byd/lite/data/cloud/BydGeekApi;->login(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v0, v1, :cond_6

    :goto_2
    return-object v1

    :cond_6
    move-object v8, v0

    move-object v0, p1

    move-object p1, v8

    .line 46
    :goto_3
    :try_start_2
    check-cast p1, Lcom/byd/lite/data/cloud/BydSession;

    .line 51
    iput-object p1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->session:Lcom/byd/lite/data/cloud/BydSession;

    .line 52
    sget-object v1, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    iget-object v2, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->context:Landroid/content/Context;

    invoke-virtual {v1, v2, p1}, Lcom/byd/lite/data/cloud/CloudConfigStore;->saveSession(Landroid/content/Context;Lcom/byd/lite/data/cloud/BydSession;)V

    const/4 v1, 0x0

    .line 53
    iput-boolean v1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->vehicleLoaded:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object p0, p1

    move-object p1, v0

    .line 305
    :goto_4
    invoke-interface {p1, v5}, Lkotlinx/coroutines/sync/Mutex;->unlock(Ljava/lang/Object;)V

    return-object p0

    .line 48
    :cond_7
    :try_start_3
    const-string/jumbo p0, "\u4e91\u7aef\u672a\u914d\u7f6e\uff1a\u8bf7\u5230\u300c\u8bbe\u7f6e \u2192 \u4e91\u7aef\u767b\u5f55\u300d\u586b\u5199\u8d26\u53f7/\u5bc6\u7801/VIN"

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p0

    move-object v0, p1

    .line 305
    :goto_5
    invoke-interface {v0, v5}, Lkotlinx/coroutines/sync/Mutex;->unlock(Ljava/lang/Object;)V

    throw p0
.end method

.method private final ensureVehicle(Lcom/byd/lite/data/cloud/CloudConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 58
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/cloud/CloudConfig;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    instance-of v2, v1, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;

    iget v3, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->label:I

    const/high16 v4, -0x80000000

    and-int/2addr v3, v4

    if-eqz v3, :cond_0

    iget v1, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->label:I

    sub-int/2addr v1, v4

    iput v1, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;

    invoke-direct {v2, v0, v1}, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;-><init>(Lcom/byd/lite/data/cloud/CloudCarDataSource;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v1, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v3

    .line 66
    iget v4, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->label:I

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v5, :cond_1

    iget-object v3, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->L$2:Ljava/lang/Object;

    check-cast v3, Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object v4, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->L$1:Ljava/lang/Object;

    check-cast v4, Lcom/byd/lite/data/cloud/BydSession;

    iget-object v2, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/byd/lite/data/cloud/CloudConfig;

    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v4, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/byd/lite/data/cloud/CloudConfig;

    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object/from16 v57, v4

    move-object v4, v1

    move-object/from16 v1, v57

    goto :goto_1

    :cond_3
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object/from16 v1, p1

    .line 67
    iput-object v1, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->L$0:Ljava/lang/Object;

    iput v6, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->label:I

    invoke-direct {v0, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->ensureSession(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v3, :cond_4

    goto :goto_2

    .line 66
    :cond_4
    :goto_1
    check-cast v4, Lcom/byd/lite/data/cloud/BydSession;

    .line 68
    invoke-direct {v0, v1}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->client(Lcom/byd/lite/data/cloud/CloudConfig;)Lcom/byd/lite/data/cloud/BydGeekApi;

    move-result-object v7

    .line 69
    iget-boolean v8, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->vehicleLoaded:Z

    if-nez v8, :cond_15

    .line 70
    iput-object v1, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->L$0:Ljava/lang/Object;

    invoke-static {v4}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->L$1:Ljava/lang/Object;

    iput-object v7, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->L$2:Ljava/lang/Object;

    iput v5, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource$ensureVehicle$1;->label:I

    invoke-virtual {v7, v4, v2}, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleList(Lcom/byd/lite/data/cloud/BydSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v3, :cond_5

    :goto_2
    return-object v3

    :cond_5
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move-object v3, v7

    .line 66
    :goto_3
    check-cast v1, Lorg/json/JSONArray;

    .line 71
    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v7, "toString(...)"

    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v4, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->rawVehicles:Ljava/lang/String;

    .line 72
    invoke-virtual {v2}, Lcom/byd/lite/data/cloud/CloudConfig;->getVin()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v0, v1, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->pickVehicle(Lorg/json/JSONArray;Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_14

    .line 74
    sget-object v4, Lcom/byd/lite/data/cloud/BydGeekApi;->Companion:Lcom/byd/lite/data/cloud/BydGeekApi$Companion;

    invoke-virtual {v4, v1}, Lcom/byd/lite/data/cloud/BydGeekApi$Companion;->identifierTypeOf(Lorg/json/JSONObject;)I

    move-result v4

    iput v4, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->idType:I

    .line 75
    new-array v4, v6, [Ljava/lang/String;

    const-string v7, "channel"

    const/4 v8, 0x0

    aput-object v7, v4, v8

    invoke-direct {v0, v1, v4}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->firstNonBlank(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-virtual {v2}, Lcom/byd/lite/data/cloud/CloudConfig;->getTargetBrand()Ljava/lang/String;

    move-result-object v4

    :cond_6
    check-cast v4, Ljava/lang/String;

    .line 76
    iget v7, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->idType:I

    invoke-virtual {v3, v4, v4, v7}, Lcom/byd/lite/data/cloud/BydGeekApi;->setVehicleContext(Ljava/lang/String;Ljava/lang/String;I)V

    const/4 v3, 0x5

    .line 78
    new-array v3, v3, [Ljava/lang/String;

    const-string v4, "outModelType"

    aput-object v4, v3, v8

    const-string v4, "cCarType"

    aput-object v4, v3, v6

    const-string v4, "autoModel"

    aput-object v4, v3, v5

    const-string v4, "model"

    const/4 v7, 0x3

    aput-object v4, v3, v7

    const-string v4, "modelName"

    const/4 v9, 0x4

    aput-object v4, v3, v9

    invoke-direct {v0, v1, v3}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->firstNonBlank(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 80
    move-object v4, v3

    check-cast v4, Ljava/lang/CharSequence;

    new-instance v10, Lkotlin/text/Regex;

    const-string v11, "[0-9]+$"

    invoke-direct {v10, v11}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    const-string v11, ""

    invoke-virtual {v10, v4, v11}, Lkotlin/text/Regex;->replace(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 81
    new-array v9, v9, [Ljava/lang/String;

    const-string v10, "autoPlate"

    aput-object v10, v9, v8

    const-string v10, "plate"

    aput-object v10, v9, v6

    const-string v10, "licensePlate"

    aput-object v10, v9, v5

    const-string v10, "carPlate"

    aput-object v10, v9, v7

    invoke-direct {v0, v1, v9}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->firstNonBlank(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 82
    new-array v10, v6, [Ljava/lang/String;

    const-string v11, "autoAlias"

    aput-object v11, v10, v8

    invoke-direct {v0, v1, v10}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->firstNonBlank(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 83
    new-array v7, v7, [Ljava/lang/String;

    const-string v11, "diFansVehicleImg"

    aput-object v11, v7, v8

    const-string/jumbo v11, "vehicleImg"

    aput-object v11, v7, v6

    const-string v11, "imageUrl"

    aput-object v11, v7, v5

    invoke-direct {v0, v1, v7}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->firstNonBlank(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 84
    new-array v11, v6, [Ljava/lang/String;

    const-string/jumbo v12, "vin"

    aput-object v12, v11, v8

    invoke-direct {v0, v1, v11}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->firstNonBlank(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    check-cast v11, Ljava/lang/CharSequence;

    invoke-static {v11}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v12

    if-eqz v12, :cond_7

    invoke-virtual {v2}, Lcom/byd/lite/data/cloud/CloudConfig;->getVin()Ljava/lang/String;

    move-result-object v11

    :cond_7
    check-cast v11, Ljava/lang/String;

    .line 85
    const-string/jumbo v12, "vehicleState"

    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v12, "optString(...)"

    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v1

    .line 86
    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v12

    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v13

    invoke-interface {v13}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, Lcom/byd/lite/data/VehicleState;

    .line 87
    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v13

    if-eqz v13, :cond_8

    goto :goto_4

    :cond_8
    move-object v3, v4

    :goto_4
    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_9

    goto :goto_5

    :cond_9
    move-object v10, v3

    :goto_5
    check-cast v10, Ljava/lang/CharSequence;

    invoke-static {v10}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v3

    invoke-interface {v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/byd/lite/data/VehicleState;

    invoke-virtual {v3}, Lcom/byd/lite/data/VehicleState;->getModelName()Ljava/lang/String;

    move-result-object v10

    :cond_a
    move-object v15, v10

    check-cast v15, Ljava/lang/String;

    .line 88
    check-cast v9, Ljava/lang/CharSequence;

    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v3

    invoke-interface {v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/byd/lite/data/VehicleState;

    invoke-virtual {v3}, Lcom/byd/lite/data/VehicleState;->getPlate()Ljava/lang/String;

    move-result-object v9

    :cond_b
    move-object/from16 v16, v9

    check-cast v16, Ljava/lang/String;

    .line 89
    check-cast v7, Ljava/lang/CharSequence;

    invoke-static {v7}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v3

    invoke-interface {v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/byd/lite/data/VehicleState;

    invoke-virtual {v3}, Lcom/byd/lite/data/VehicleState;->getImageUrl()Ljava/lang/String;

    move-result-object v7

    :cond_c
    move-object/from16 v17, v7

    check-cast v17, Ljava/lang/String;

    .line 90
    check-cast v11, Ljava/lang/CharSequence;

    invoke-static {v11}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v3

    invoke-interface {v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/byd/lite/data/VehicleState;

    invoke-virtual {v3}, Lcom/byd/lite/data/VehicleState;->getVin()Ljava/lang/String;

    move-result-object v11

    :cond_d
    move-object/from16 v18, v11

    check-cast v18, Ljava/lang/String;

    if-nez v1, :cond_e

    goto :goto_7

    .line 93
    :cond_e
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-nez v3, :cond_f

    :goto_6
    move/from16 v20, v8

    goto :goto_b

    :cond_f
    :goto_7
    if-nez v1, :cond_10

    goto :goto_8

    .line 94
    :cond_10
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-eq v3, v6, :cond_13

    :goto_8
    if-nez v1, :cond_11

    goto :goto_9

    :cond_11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v1, v5, :cond_12

    goto :goto_a

    .line 95
    :cond_12
    :goto_9
    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v1

    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/byd/lite/data/VehicleState;

    invoke-virtual {v1}, Lcom/byd/lite/data/VehicleState;->getLocked()Z

    move-result v8

    goto :goto_6

    :cond_13
    :goto_a
    move/from16 v20, v6

    :goto_b
    const v55, 0x1fffffd0

    const/16 v56, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    const-wide/16 v34, 0x0

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const-wide/16 v39, 0x0

    const-wide/16 v41, 0x0

    const-wide/16 v43, 0x0

    const-wide/16 v45, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const-wide/16 v49, 0x0

    const-wide/16 v51, 0x0

    const-wide/16 v53, 0x0

    .line 86
    invoke-static/range {v14 .. v56}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v1

    invoke-interface {v12, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 99
    :cond_14
    iput-boolean v6, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->vehicleLoaded:Z

    move-object v1, v2

    .line 101
    :cond_15
    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    invoke-interface {v0}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/byd/lite/data/VehicleState;

    invoke-virtual {v0}, Lcom/byd/lite/data/VehicleState;->getVin()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_16

    invoke-virtual {v1}, Lcom/byd/lite/data/cloud/CloudConfig;->getVin()Ljava/lang/String;

    move-result-object v0

    :cond_16
    return-object v0
.end method

.method private final varargs firstNonBlank(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 58
    array-length p0, p2

    const/4 v0, 0x0

    :goto_0
    const-string v1, ""

    if-ge v0, p0, :cond_1

    aget-object v2, p2, v0

    .line 59
    invoke-virtual {p1, v2, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 60
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v2, v1

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_0

    return-object v1

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-object v1
.end method

.method private final pickVehicle(Lorg/json/JSONArray;Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 7

    .line 105
    move-object v0, p2

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_2

    .line 106
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_2

    .line 107
    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v3

    if-nez v3, :cond_0

    goto :goto_1

    :cond_0
    const/4 v4, 0x1

    .line 108
    new-array v5, v4, [Ljava/lang/String;

    const-string/jumbo v6, "vin"

    aput-object v6, v5, v1

    invoke-direct {p0, v3, v5}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->firstNonBlank(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, p2, v4}, Lkotlin/text/StringsKt;->equals(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_1

    return-object v3

    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 111
    :cond_2
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final getLastError()Ljava/lang/String;
    .locals 0

    .line 34
    iget-object p0, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->lastError:Ljava/lang/String;

    return-object p0
.end method

.method public final getRawStatus()Ljava/lang/String;
    .locals 0

    .line 37
    iget-object p0, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->rawStatus:Ljava/lang/String;

    return-object p0
.end method

.method public final getRawVehicles()Ljava/lang/String;
    .locals 0

    .line 40
    iget-object p0, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->rawVehicles:Ljava/lang/String;

    return-object p0
.end method

.method public refresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 14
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

    instance-of v0, p1, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;

    iget v1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->label:I

    const/high16 v2, -0x80000000

    and-int/2addr v1, v2

    if-eqz v1, :cond_0

    iget p1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->label:I

    sub-int/2addr p1, v2

    iput p1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;

    invoke-direct {v0, p0, p1}, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;-><init>(Lcom/byd/lite/data/cloud/CloudCarDataSource;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v1

    .line 114
    iget v2, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->label:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$2:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    move-object v13, v1

    iget-object v1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$1:Ljava/lang/Object;

    check-cast v1, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    iget-object v0, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/data/cloud/CloudConfig;

    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_4

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object v2, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$4:Ljava/lang/Object;

    check-cast v2, Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object v7, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$3:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v8, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$2:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    iget-object v9, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$1:Ljava/lang/Object;

    check-cast v9, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    iget-object v10, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$0:Ljava/lang/Object;

    check-cast v10, Lcom/byd/lite/data/cloud/CloudConfig;

    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v13, v7

    move-object v7, v2

    move-object v2, v9

    move-object v9, v8

    move-object v8, v13

    goto/16 :goto_2

    :cond_3
    iget-object v2, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$1:Ljava/lang/Object;

    check-cast v2, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    iget-object v7, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$0:Ljava/lang/Object;

    check-cast v7, Lcom/byd/lite/data/cloud/CloudConfig;

    :try_start_2
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object v10, v7

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto/16 :goto_6

    :cond_4
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 115
    iget-object p1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->configProvider:Lkotlin/jvm/functions/Function0;

    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/byd/lite/data/cloud/CloudConfig;

    .line 116
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->isComplete()Z

    move-result v2

    if-nez v2, :cond_5

    .line 117
    const-string/jumbo p1, "\u4e91\u7aef\u672a\u914d\u7f6e"

    iput-object p1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->lastError:Ljava/lang/String;

    .line 118
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0

    .line 120
    :cond_5
    :try_start_3
    sget-object v2, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    move-object v2, p0

    check-cast v2, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    .line 121
    iput-object p1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$0:Ljava/lang/Object;

    iput-object p0, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$1:Ljava/lang/Object;

    iput v5, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->label:I

    invoke-direct {p0, p1, v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->ensureVehicle(Lcom/byd/lite/data/cloud/CloudConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_6

    goto :goto_3

    :cond_6
    move-object v10, p1

    move-object p1, v2

    move-object v2, p0

    .line 114
    :goto_1
    move-object v7, p1

    check-cast v7, Ljava/lang/String;

    .line 122
    invoke-direct {v2, v10}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->client(Lcom/byd/lite/data/cloud/CloudConfig;)Lcom/byd/lite/data/cloud/BydGeekApi;

    move-result-object p1

    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$0:Ljava/lang/Object;

    iput-object v2, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$1:Ljava/lang/Object;

    invoke-static {v7}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$2:Ljava/lang/Object;

    iput-object v7, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$3:Ljava/lang/Object;

    iput-object p1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$4:Ljava/lang/Object;

    iput v4, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->label:I

    invoke-direct {v2, v0}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->ensureSession(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v1, :cond_7

    goto :goto_3

    :cond_7
    move-object v9, v7

    move-object v7, p1

    move-object p1, v8

    move-object v8, v9

    .line 114
    :goto_2
    check-cast p1, Lcom/byd/lite/data/cloud/BydSession;

    iget v11, v2, Lcom/byd/lite/data/cloud/CloudCarDataSource;->idType:I

    .line 122
    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    iput-object v10, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$0:Ljava/lang/Object;

    iput-object v2, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$1:Ljava/lang/Object;

    # Preserve exact request VIN over coroutine suspension.
    iput-object v8, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$2:Ljava/lang/Object;

    iput-object v6, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$3:Ljava/lang/Object;

    iput-object v6, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->L$4:Ljava/lang/Object;

    iput v3, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource$refresh$1;->label:I

    invoke-virtual {v7, v8, p1, v11, v0}, Lcom/byd/lite/data/cloud/BydGeekApi;->getFullStatus(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    :goto_3
    return-object v1

    :cond_8
    move-object v13, v8
    move-object v1, v2

    .line 114
    :goto_4
    check-cast p1, Lorg/json/JSONObject;

    invoke-static {p1, v13}, Lcom/byd/lite/trip/CloudObservation;->record(Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 123
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "toString(...)"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, v1, Lcom/byd/lite/data/cloud/CloudCarDataSource;->rawStatus:Ljava/lang/String;

    .line 124
    invoke-virtual {p1}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-nez v0, :cond_9

    .line 125
    const-string/jumbo p1, "\u8f66\u51b5\u8fd4\u56de\u4e3a\u7a7a"

    iput-object p1, v1, Lcom/byd/lite/data/cloud/CloudCarDataSource;->lastError:Ljava/lang/String;

    goto :goto_5

    .line 127
    :cond_9
    invoke-virtual {v1}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    invoke-virtual {v1}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v2

    invoke-interface {v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/byd/lite/data/VehicleState;

    invoke-static {p1, v2}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->access$toVehicleState(Lorg/json/JSONObject;Lcom/byd/lite/data/VehicleState;)Lcom/byd/lite/data/VehicleState;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 128
    iput-object v6, v1, Lcom/byd/lite/data/cloud/CloudCarDataSource;->lastError:Ljava/lang/String;

    .line 130
    :goto_5
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 120
    invoke-static {p1}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_7

    :goto_6
    sget-object v0, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 130
    :goto_7
    invoke-static {p1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-eqz p1, :cond_b

    .line 131
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_a

    const-string/jumbo v0, "\u5237\u65b0\u5931\u8d25"

    :cond_a
    iput-object v0, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->lastError:Ljava/lang/String;

    .line 132
    const-string v0, "BYDLite"

    const-string v1, "refresh failed"

    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 133
    instance-of v0, p1, Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;

    if-eqz v0, :cond_b

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_b

    check-cast p1, Ljava/lang/CharSequence;

    const-string/jumbo v0, "\u767b\u5f55"

    check-cast v0, Ljava/lang/CharSequence;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v4, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result p1

    if-ne p1, v5, :cond_b

    .line 134
    new-instance v6, Lcom/byd/lite/data/cloud/BydSession;

    const/16 v11, 0xf

    const/4 v12, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-direct/range {v6 .. v12}, Lcom/byd/lite/data/cloud/BydSession;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v6, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->session:Lcom/byd/lite/data/cloud/BydSession;

    .line 135
    iput-boolean v1, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->vehicleLoaded:Z

    .line 136
    sget-object p1, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    iget-object p0, p0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->context:Landroid/content/Context;

    invoke-virtual {p1, p0}, Lcom/byd/lite/data/cloud/CloudConfigStore;->clearSession(Landroid/content/Context;)V

    .line 139
    :cond_b
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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

    move-object/from16 v0, p0

    move-object/from16 v1, p3

    const-string v2, "code"

    instance-of v3, v1, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;

    if-eqz v3, :cond_0

    move-object v3, v1

    check-cast v3, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;

    iget v4, v3, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->label:I

    const/high16 v5, -0x80000000

    and-int/2addr v4, v5

    if-eqz v4, :cond_0

    iget v1, v3, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->label:I

    sub-int/2addr v1, v5

    iput v1, v3, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v3, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;

    invoke-direct {v3, v0, v1}, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;-><init>(Lcom/byd/lite/data/cloud/CloudCarDataSource;Lkotlin/coroutines/Continuation;)V

    :goto_0
    move-object v12, v3

    iget-object v1, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v3

    .line 141
    iget v4, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->label:I

    const-string v15, "BYDLite"

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    const-string v8, "control "

    if-eqz v4, :cond_4

    if-eq v4, v7, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v5, :cond_1

    iget-object v0, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$5:Ljava/lang/Object;

    check-cast v0, Lorg/json/JSONObject;

    iget-object v0, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$4:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$3:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    iget-object v0, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$2:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/data/cloud/CloudConfig;

    iget-object v0, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$1:Ljava/lang/Object;

    check-cast v0, Lorg/json/JSONObject;

    iget-object v0, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$0:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lcom/byd/lite/data/ControlCommand;

    :try_start_0
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v0, v1

    move-object v1, v8

    goto/16 :goto_6

    :catchall_0
    move-exception v0

    :goto_1
    move-object v1, v8

    goto/16 :goto_a

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$6:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object v4, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$5:Ljava/lang/Object;

    check-cast v4, Lorg/json/JSONObject;

    iget-object v6, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$4:Ljava/lang/Object;

    check-cast v6, Ljava/lang/String;

    iget-object v7, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$3:Ljava/lang/Object;

    check-cast v7, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    iget-object v9, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$2:Ljava/lang/Object;

    check-cast v9, Lcom/byd/lite/data/cloud/CloudConfig;

    iget-object v10, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$1:Ljava/lang/Object;

    check-cast v10, Lorg/json/JSONObject;

    iget-object v11, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$0:Ljava/lang/Object;

    check-cast v11, Lcom/byd/lite/data/ControlCommand;

    :try_start_1
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v16, v4

    move-object v4, v0

    move-object v0, v6

    move-object v6, v1

    move-object v1, v11

    move-object v11, v8

    move-object/from16 v8, v16

    goto/16 :goto_4

    :catchall_1
    move-exception v0

    move-object v1, v8

    move-object v3, v11

    goto/16 :goto_a

    :cond_3
    iget-object v0, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$3:Ljava/lang/Object;

    check-cast v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;

    iget-object v4, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$2:Ljava/lang/Object;

    check-cast v4, Lcom/byd/lite/data/cloud/CloudConfig;

    iget-object v7, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$1:Ljava/lang/Object;

    check-cast v7, Lorg/json/JSONObject;

    iget-object v9, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$0:Ljava/lang/Object;

    check-cast v9, Lcom/byd/lite/data/ControlCommand;

    :try_start_2
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object/from16 v16, v9

    move-object v9, v4

    move-object/from16 v4, v16

    goto :goto_2

    :catchall_2
    move-exception v0

    move-object v1, v8

    move-object v3, v9

    goto/16 :goto_a

    :cond_4
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 142
    iget-object v1, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->configProvider:Lkotlin/jvm/functions/Function0;

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/byd/lite/data/cloud/CloudConfig;

    .line 143
    invoke-virtual {v1}, Lcom/byd/lite/data/cloud/CloudConfig;->isComplete()Z

    move-result v4

    if-nez v4, :cond_5

    new-instance v0, Lcom/byd/lite/data/ControlResult$Failure;

    const-string/jumbo v1, "\u4e91\u7aef\u672a\u914d\u7f6e\uff1a\u8bf7\u5230\u300c\u8bbe\u7f6e \u2192 \u4e91\u7aef\u767b\u5f55\u300d\u586b\u5199"

    invoke-direct {v0, v1}, Lcom/byd/lite/data/ControlResult$Failure;-><init>(Ljava/lang/String;)V

    return-object v0

    .line 144
    :cond_5
    :try_start_3
    sget-object v4, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    move-object v4, v0

    check-cast v4, Lcom/byd/lite/data/cloud/CloudCarDataSource;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_9

    move-object/from16 v4, p1

    .line 145
    :try_start_4
    iput-object v4, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$0:Ljava/lang/Object;

    move-object/from16 v9, p2

    iput-object v9, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$1:Ljava/lang/Object;

    iput-object v1, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$2:Ljava/lang/Object;

    iput-object v0, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$3:Ljava/lang/Object;

    iput v7, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->label:I

    invoke-direct {v0, v1, v12}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->ensureVehicle(Lcom/byd/lite/data/cloud/CloudConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v3, :cond_6

    goto/16 :goto_5

    :cond_6
    move-object/from16 v16, v9

    move-object v9, v1

    move-object v1, v7

    move-object/from16 v7, v16

    .line 141
    :goto_2
    check-cast v1, Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_8

    if-nez v7, :cond_7

    .line 146
    :try_start_5
    iget-object v10, v0, Lcom/byd/lite/data/cloud/CloudCarDataSource;->context:Landroid/content/Context;

    invoke-static {v4, v10}, Lcom/byd/lite/data/cloud/CloudCarDataSourceKt;->access$controlParamsFor(Lcom/byd/lite/data/ControlCommand;Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object v10
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception v0

    move-object v3, v4

    goto/16 :goto_1

    :cond_7
    move-object v10, v7

    .line 147
    :goto_3
    :try_start_6
    invoke-direct {v0, v9}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->client(Lcom/byd/lite/data/cloud/CloudConfig;)Lcom/byd/lite/data/cloud/BydGeekApi;

    move-result-object v11

    iput-object v4, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$0:Ljava/lang/Object;

    invoke-static {v7}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    iput-object v13, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$1:Ljava/lang/Object;

    invoke-static {v9}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    iput-object v13, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$2:Ljava/lang/Object;

    iput-object v0, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$3:Ljava/lang/Object;

    iput-object v1, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$4:Ljava/lang/Object;

    iput-object v10, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$5:Ljava/lang/Object;

    iput-object v11, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$6:Ljava/lang/Object;

    iput v6, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->label:I

    invoke-direct {v0, v12}, Lcom/byd/lite/data/cloud/CloudCarDataSource;->ensureSession(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_8

    if-ne v6, v3, :cond_8

    goto :goto_5

    :cond_8
    move-object/from16 v16, v7

    move-object v7, v0

    move-object v0, v1

    move-object v1, v4

    move-object v4, v11

    move-object v11, v8

    move-object v8, v10

    move-object/from16 v10, v16

    :goto_4
    :try_start_7
    check-cast v6, Lcom/byd/lite/data/cloud/BydSession;

    invoke-virtual {v1}, Lcom/byd/lite/data/ControlCommand;->getType()Ljava/lang/String;

    move-result-object v13
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    move-object v14, v11

    :try_start_8
    iget v11, v7, Lcom/byd/lite/data/cloud/CloudCarDataSource;->idType:I

    iput-object v1, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$0:Ljava/lang/Object;

    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    iput-object v10, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$1:Ljava/lang/Object;

    invoke-static {v9}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    iput-object v9, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$2:Ljava/lang/Object;

    invoke-static {v7}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    iput-object v7, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$3:Ljava/lang/Object;

    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    iput-object v7, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$4:Ljava/lang/Object;

    invoke-static {v8}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    iput-object v7, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$5:Ljava/lang/Object;

    const/4 v7, 0x0

    iput-object v7, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->L$6:Ljava/lang/Object;

    iput v5, v12, Lcom/byd/lite/data/cloud/CloudCarDataSource$send$1;->label:I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v7, v13

    const/16 v13, 0x30

    move-object v5, v14

    const/4 v14, 0x0

    move-object/from16 p0, v1

    move-object v1, v5

    move-object v5, v6

    move-object v6, v0

    :try_start_9
    invoke-static/range {v4 .. v14}, Lcom/byd/lite/data/cloud/BydGeekApi;->control$default(Lcom/byd/lite/data/cloud/BydGeekApi;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    if-ne v0, v3, :cond_9

    :goto_5
    return-object v3

    :cond_9
    move-object/from16 v3, p0

    .line 141
    :goto_6
    :try_start_a
    check-cast v0, Lorg/json/JSONObject;

    .line 148
    invoke-virtual {v3}, Lcom/byd/lite/data/ControlCommand;->getType()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " -> "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v15, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 149
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "0"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_a

    .line 150
    new-instance v0, Lcom/byd/lite/data/ControlResult$Success;

    invoke-virtual {v3}, Lcom/byd/lite/data/ControlCommand;->getLabel()Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, " \u5df2\u5b8c\u6210"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/byd/lite/data/ControlResult$Success;-><init>(Ljava/lang/String;)V

    check-cast v0, Lcom/byd/lite/data/ControlResult;

    goto :goto_7

    .line 152
    :cond_a
    new-instance v4, Lcom/byd/lite/data/ControlResult$Failure;

    invoke-virtual {v3}, Lcom/byd/lite/data/ControlCommand;->getLabel()Ljava/lang/String;

    move-result-object v5

    const-string v6, "message"

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v5, " \u5931\u8d25\uff1a"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v5, " ("

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, ")"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0}, Lcom/byd/lite/data/ControlResult$Failure;-><init>(Ljava/lang/String;)V

    move-object v0, v4

    check-cast v0, Lcom/byd/lite/data/ControlResult;

    .line 144
    :goto_7
    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    goto :goto_b

    :catchall_4
    move-exception v0

    goto :goto_a

    :catchall_5
    move-exception v0

    goto :goto_8

    :catchall_6
    move-exception v0

    move-object/from16 p0, v1

    move-object v1, v14

    goto :goto_8

    :catchall_7
    move-exception v0

    move-object/from16 p0, v1

    move-object v1, v11

    :goto_8
    move-object/from16 v3, p0

    goto :goto_a

    :catchall_8
    move-exception v0

    goto :goto_9

    :catchall_9
    move-exception v0

    move-object/from16 v4, p1

    :goto_9
    move-object v1, v8

    move-object v3, v4

    :goto_a
    sget-object v2, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 154
    :goto_b
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_b

    goto :goto_c

    .line 155
    :cond_b
    invoke-virtual {v3}, Lcom/byd/lite/data/ControlCommand;->getType()Ljava/lang/String;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " exception"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v15, v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 156
    new-instance v0, Lcom/byd/lite/data/ControlResult$Failure;

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_c

    const-string/jumbo v1, "\u7f51\u7edc\u9519\u8bef"

    :cond_c
    invoke-direct {v0, v1}, Lcom/byd/lite/data/ControlResult$Failure;-><init>(Ljava/lang/String;)V

    check-cast v0, Lcom/byd/lite/data/ControlResult;

    :goto_c
    return-object v0
.end method
