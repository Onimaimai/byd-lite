.class public final Lcom/byd/lite/data/MockCarDataSource;
.super Lcom/byd/lite/data/BaseCarDataSource;
.source "MockCarDataSource.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/byd/lite/data/MockCarDataSource$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0008J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000c2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012\u00ca\u0001\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0003\u0010\u0000\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/byd/lite/data/MockCarDataSource;",
        "Lcom/byd/lite/data/BaseCarDataSource;",
        "initial",
        "Lcom/byd/lite/data/VehicleState;",
        "<init>",
        "(Lcom/byd/lite/data/VehicleState;)V",
        "refresh",
        "",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "send",
        "Lcom/byd/lite/data/ControlResult;",
        "command",
        "Lcom/byd/lite/data/ControlCommand;",
        "params",
        "Lorg/json/JSONObject;",
        "(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "setAcTemp",
        "temp",
        "",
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

    sget v0, Lcom/byd/lite/data/BaseCarDataSource;->$stable:I

    sput v0, Lcom/byd/lite/data/MockCarDataSource;->$stable:I

    return-void
.end method

.method public constructor <init>(Lcom/byd/lite/data/VehicleState;)V
    .locals 1

    const-string v0, "initial"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0, p1}, Lcom/byd/lite/data/BaseCarDataSource;-><init>(Lcom/byd/lite/data/VehicleState;)V

    return-void
.end method


# virtual methods
.method public refresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 49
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

    move-object/from16 v0, p1

    instance-of v1, v0, Lcom/byd/lite/data/MockCarDataSource$refresh$1;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lcom/byd/lite/data/MockCarDataSource$refresh$1;

    iget v2, v1, Lcom/byd/lite/data/MockCarDataSource$refresh$1;->label:I

    const/high16 v3, -0x80000000

    and-int/2addr v2, v3

    if-eqz v2, :cond_0

    iget v0, v1, Lcom/byd/lite/data/MockCarDataSource$refresh$1;->label:I

    sub-int/2addr v0, v3

    iput v0, v1, Lcom/byd/lite/data/MockCarDataSource$refresh$1;->label:I

    move-object/from16 v2, p0

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/byd/lite/data/MockCarDataSource$refresh$1;

    move-object/from16 v2, p0

    invoke-direct {v1, v2, v0}, Lcom/byd/lite/data/MockCarDataSource$refresh$1;-><init>(Lcom/byd/lite/data/MockCarDataSource;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v0, v1, Lcom/byd/lite/data/MockCarDataSource$refresh$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v3

    .line 12
    iget v4, v1, Lcom/byd/lite/data/MockCarDataSource$refresh$1;->label:I

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v5, :cond_1

    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 13
    iput v5, v1, Lcom/byd/lite/data/MockCarDataSource$refresh$1;->label:I

    const-wide/16 v6, 0x258

    invoke-static {v6, v7, v1}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_3

    return-object v3

    .line 14
    :cond_3
    :goto_1
    invoke-virtual {v2}, Lcom/byd/lite/data/MockCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    invoke-interface {v0}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lcom/byd/lite/data/VehicleState;

    .line 15
    invoke-virtual {v6}, Lcom/byd/lite/data/VehicleState;->getCharging()Z

    move-result v0

    .line 16
    invoke-virtual {v6}, Lcom/byd/lite/data/VehicleState;->getBatteryPercent()I

    move-result v1

    if-eqz v0, :cond_4

    add-int/2addr v1, v5

    const/16 v3, 0x64

    invoke-static {v1, v3}, Lkotlin/ranges/RangesKt;->coerceAtMost(II)I

    move-result v1

    .line 17
    :cond_4
    invoke-virtual {v2}, Lcom/byd/lite/data/MockCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v2

    int-to-double v3, v1

    const-wide v7, 0x4018f5c28f5c28f6L    # 6.24

    mul-double/2addr v3, v7

    double-to-int v3, v3

    if-eqz v0, :cond_5

    .line 20
    sget-object v0, Lkotlin/random/Random;->Default:Lkotlin/random/Random$Default;

    const-wide/high16 v4, -0x3fec000000000000L    # -5.0

    const-wide/high16 v7, 0x4014000000000000L    # 5.0

    invoke-virtual {v0, v4, v5, v7, v8}, Lkotlin/random/Random$Default;->nextDouble(DD)D

    move-result-wide v4

    const-wide/high16 v7, 0x404e000000000000L    # 60.0

    add-double/2addr v4, v7

    goto :goto_2

    :cond_5
    const-wide/16 v4, 0x0

    :goto_2
    move-wide/from16 v20, v4

    .line 21
    invoke-virtual {v6}, Lcom/byd/lite/data/VehicleState;->getAcOn()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v6}, Lcom/byd/lite/data/VehicleState;->getAcTempC()D

    move-result-wide v4

    const-wide v7, 0x3fd3333333333333L    # 0.3

    add-double/2addr v4, v7

    goto :goto_3

    :cond_6
    invoke-virtual {v6}, Lcom/byd/lite/data/VehicleState;->getInsideTempC()D

    move-result-wide v4

    :goto_3
    move-wide/from16 v26, v4

    .line 22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v45

    const v47, 0xffdd3ff

    const/16 v48, 0x0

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

    const/16 v19, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const-wide/16 v33, 0x0

    const-wide/16 v35, 0x0

    const-wide/16 v37, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-wide/16 v41, 0x0

    const-wide/16 v43, 0x0

    move/from16 v17, v1

    move/from16 v18, v3

    .line 17
    invoke-static/range {v6 .. v48}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v0

    invoke-interface {v2, v0}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 24
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public send(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 47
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

    move-object/from16 v0, p3

    instance-of v1, v0, Lcom/byd/lite/data/MockCarDataSource$send$1;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lcom/byd/lite/data/MockCarDataSource$send$1;

    iget v2, v1, Lcom/byd/lite/data/MockCarDataSource$send$1;->label:I

    const/high16 v3, -0x80000000

    and-int/2addr v2, v3

    if-eqz v2, :cond_0

    iget v0, v1, Lcom/byd/lite/data/MockCarDataSource$send$1;->label:I

    sub-int/2addr v0, v3

    iput v0, v1, Lcom/byd/lite/data/MockCarDataSource$send$1;->label:I

    move-object/from16 v2, p0

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/byd/lite/data/MockCarDataSource$send$1;

    move-object/from16 v2, p0

    invoke-direct {v1, v2, v0}, Lcom/byd/lite/data/MockCarDataSource$send$1;-><init>(Lcom/byd/lite/data/MockCarDataSource;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v0, v1, Lcom/byd/lite/data/MockCarDataSource$send$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v3

    .line 26
    iget v4, v1, Lcom/byd/lite/data/MockCarDataSource$send$1;->label:I

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v5, :cond_1

    iget-object v3, v1, Lcom/byd/lite/data/MockCarDataSource$send$1;->L$1:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    iget-object v1, v1, Lcom/byd/lite/data/MockCarDataSource$send$1;->L$0:Ljava/lang/Object;

    check-cast v1, Lcom/byd/lite/data/ControlCommand;

    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object v0, v1

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    .line 27
    iput-object v0, v1, Lcom/byd/lite/data/MockCarDataSource$send$1;->L$0:Ljava/lang/Object;

    invoke-static/range {p2 .. p2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    iput-object v4, v1, Lcom/byd/lite/data/MockCarDataSource$send$1;->L$1:Ljava/lang/Object;

    iput v5, v1, Lcom/byd/lite/data/MockCarDataSource$send$1;->label:I

    const-wide/16 v4, 0x2bc

    invoke-static {v4, v5, v1}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_3

    return-object v3

    .line 28
    :cond_3
    :goto_1
    invoke-virtual {v2}, Lcom/byd/lite/data/MockCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v1

    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lcom/byd/lite/data/VehicleState;

    .line 29
    sget-object v1, Lcom/byd/lite/data/MockCarDataSource$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v0}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result v4

    aget v1, v1, v4

    packed-switch v1, :pswitch_data_0

    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :pswitch_0
    const v44, 0x1fffbfff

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

    .line 46
    invoke-static/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v3

    goto/16 :goto_2

    :pswitch_1
    const v44, 0x1ffffeff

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

    .line 44
    invoke-static/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v3

    goto/16 :goto_2

    :pswitch_2
    const v44, 0x1ffffeff

    const/16 v45, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x1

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

    .line 43
    invoke-static/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v3

    goto/16 :goto_2

    :pswitch_3
    const v44, 0x1ffffdff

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

    const/4 v13, 0x1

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

    .line 41
    invoke-static/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v3

    goto/16 :goto_2

    :pswitch_4
    const v44, 0x1fffff7f

    const/16 v45, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x1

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

    .line 40
    invoke-static/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v3

    goto/16 :goto_2

    :pswitch_5
    const v44, 0x1fffff7f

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

    .line 39
    invoke-static/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v3

    goto/16 :goto_2

    :pswitch_6
    const v44, 0x1fffbfff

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

    .line 34
    invoke-static/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v3

    goto/16 :goto_2

    :pswitch_7
    const v44, 0x1fffbfff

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

    const/16 v19, 0x1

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

    .line 33
    invoke-static/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v3

    goto :goto_2

    :pswitch_8
    const v44, 0x1fffffdf    # 1.08420004E-19f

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

    .line 31
    invoke-static/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v3

    goto :goto_2

    :pswitch_9
    const v44, 0x1fffffdf    # 1.08420004E-19f

    const/16 v45, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x1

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

    .line 30
    invoke-static/range {v3 .. v45}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v3

    :goto_2
    :pswitch_a
    move-object v4, v3

    .line 55
    invoke-virtual {v2}, Lcom/byd/lite/data/MockCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v43

    const v45, 0xfffffff

    const/16 v46, 0x0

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

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const-wide/16 v31, 0x0

    const-wide/16 v33, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v39, 0x0

    const-wide/16 v41, 0x0

    invoke-static/range {v4 .. v46}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v2

    invoke-interface {v1, v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 56
    new-instance v1, Lcom/byd/lite/data/ControlResult$Success;

    invoke-virtual {v0}, Lcom/byd/lite/data/ControlCommand;->getLabel()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " \u5df2\u5b8c\u6210"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/byd/lite/data/ControlResult$Success;-><init>(Ljava/lang/String;)V

    return-object v1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
    .end packed-switch
.end method

.method public final setAcTemp(D)V
    .locals 45

    .line 60
    invoke-virtual/range {p0 .. p0}, Lcom/byd/lite/data/MockCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lcom/byd/lite/data/MockCarDataSource;->getMutable()Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v1

    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/byd/lite/data/VehicleState;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v41

    const v43, 0xfff7fff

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

    move-wide/from16 v19, p1

    invoke-static/range {v2 .. v44}, Lcom/byd/lite/data/VehicleState;->copy$default(Lcom/byd/lite/data/VehicleState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/byd/lite/data/DoorState;ZZZIIZDZDIDDZDDDDILjava/lang/String;DDJILjava/lang/Object;)Lcom/byd/lite/data/VehicleState;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    return-void
.end method
