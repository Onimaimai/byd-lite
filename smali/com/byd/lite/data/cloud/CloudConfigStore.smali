.class public final Lcom/byd/lite/data/cloud/CloudConfigStore;
.super Ljava/lang/Object;
.source "CloudConfig.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCloudConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudConfig.kt\ncom/byd/lite/data/cloud/CloudConfigStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\tJ\u0016\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\rJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0011J\u0018\u0010 \u001a\n \"*\u0004\u0018\u00010!0!2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0008\u0010#\u001a\u00020\u0005H\u0002J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J\u000e\u0010&\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\r@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0008\u001a\u00020\u0011@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014\u00ca\u0001\u000c\u0008(\u0012\u0008\u0008)\u0012\u0004\u0008\u0003\u0010\u0002\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/byd/lite/data/cloud/CloudConfigStore;",
        "",
        "<init>",
        "()V",
        "PREF",
        "",
        "initialized",
        "",
        "value",
        "Lcom/byd/lite/data/cloud/CloudConfig;",
        "config",
        "getConfig",
        "()Lcom/byd/lite/data/cloud/CloudConfig;",
        "Lcom/byd/lite/data/cloud/BydSession;",
        "session",
        "getSession",
        "()Lcom/byd/lite/data/cloud/BydSession;",
        "Lcom/byd/lite/data/cloud/SourceMode;",
        "mode",
        "getMode",
        "()Lcom/byd/lite/data/cloud/SourceMode;",
        "init",
        "",
        "context",
        "Landroid/content/Context;",
        "save",
        "newConfig",
        "saveSession",
        "newSession",
        "clearSession",
        "setMode",
        "newMode",
        "prefs",
        "Landroid/content/SharedPreferences;",
        "kotlin.jvm.PlatformType",
        "randomImei",
        "imeiMd5Of",
        "imei",
        "regenerateDeviceIdentity",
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
.field public static final $stable:I = 0x0

.field public static final INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

.field private static final PREF:Ljava/lang/String; = "byd_lite_cloud"

.field private static config:Lcom/byd/lite/data/cloud/CloudConfig;

.field private static initialized:Z

.field private static mode:Lcom/byd/lite/data/cloud/SourceMode;

.field private static session:Lcom/byd/lite/data/cloud/BydSession;


# direct methods
.method static constructor <clinit>()V
    .locals 23

    new-instance v0, Lcom/byd/lite/data/cloud/CloudConfigStore;

    invoke-direct {v0}, Lcom/byd/lite/data/cloud/CloudConfigStore;-><init>()V

    sput-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->INSTANCE:Lcom/byd/lite/data/cloud/CloudConfigStore;

    .line 46
    new-instance v1, Lcom/byd/lite/data/cloud/CloudConfig;

    const v21, 0x7ffff

    const/16 v22, 0x0

    const/4 v2, 0x0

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

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-direct/range {v1 .. v22}, Lcom/byd/lite/data/cloud/CloudConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v1, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    .line 49
    new-instance v2, Lcom/byd/lite/data/cloud/BydSession;

    const/16 v7, 0xf

    invoke-direct/range {v2 .. v8}, Lcom/byd/lite/data/cloud/BydSession;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v2, Lcom/byd/lite/data/cloud/CloudConfigStore;->session:Lcom/byd/lite/data/cloud/BydSession;

    .line 52
    sget-object v0, Lcom/byd/lite/data/cloud/SourceMode;->Mock:Lcom/byd/lite/data/cloud/SourceMode;

    sput-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->mode:Lcom/byd/lite/data/cloud/SourceMode;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 41
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final imeiMd5Of(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 162
    sget-object p0, Lcom/byd/lite/data/cloud/BydCloudCrypto;->INSTANCE:Lcom/byd/lite/data/cloud/BydCloudCrypto;

    invoke-virtual {p0, p1}, Lcom/byd/lite/data/cloud/BydCloudCrypto;->md5Hex(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, p1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "toUpperCase(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method private final prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .locals 1

    .line 149
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const-string p1, "byd_lite_cloud"

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    return-object p0
.end method

.method private final randomImei()Ljava/lang/String;
    .locals 3

    .line 153
    invoke-static {}, Ljava/util/concurrent/ThreadLocalRandom;->current()Ljava/util/concurrent/ThreadLocalRandom;

    move-result-object p0

    .line 154
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "86"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x0

    :goto_0
    const/16 v2, 0xd

    if-ge v1, v2, :cond_0

    const/16 v2, 0xa

    .line 156
    invoke-virtual {p0, v2}, Ljava/util/concurrent/ThreadLocalRandom;->nextInt(I)I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 154
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final clearSession(Landroid/content/Context;)V
    .locals 8

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    new-instance v1, Lcom/byd/lite/data/cloud/BydSession;

    const/16 v6, 0xf

    const/4 v7, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, Lcom/byd/lite/data/cloud/BydSession;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v1, Lcom/byd/lite/data/cloud/CloudConfigStore;->session:Lcom/byd/lite/data/cloud/BydSession;

    .line 139
    invoke-direct {p0, p1}, Lcom/byd/lite/data/cloud/CloudConfigStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 140
    const-string/jumbo p1, "userId"

    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p1, "superId"

    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p1, "signToken"

    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p1, "encryToken"

    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public final getConfig()Lcom/byd/lite/data/cloud/CloudConfig;
    .locals 0

    .line 46
    sget-object p0, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    return-object p0
.end method

.method public final getMode()Lcom/byd/lite/data/cloud/SourceMode;
    .locals 0

    .line 52
    sget-object p0, Lcom/byd/lite/data/cloud/CloudConfigStore;->mode:Lcom/byd/lite/data/cloud/SourceMode;

    return-object p0
.end method

.method public final getSession()Lcom/byd/lite/data/cloud/BydSession;
    .locals 0

    .line 49
    sget-object p0, Lcom/byd/lite/data/cloud/CloudConfigStore;->session:Lcom/byd/lite/data/cloud/BydSession;

    return-object p0
.end method

.method public final declared-synchronized init(Landroid/content/Context;)V
    .locals 25

    move-object/from16 v1, p0

    monitor-enter p0

    :try_start_0
    const-string v0, "context"

    move-object/from16 v2, p1

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    sget-boolean v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->initialized:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    const/4 v3, 0x1

    .line 58
    :try_start_1
    sput-boolean v3, Lcom/byd/lite/data/cloud/CloudConfigStore;->initialized:Z

    .line 59
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v2, "byd_lite_cloud"

    const/4 v4, 0x0

    invoke-virtual {v0, v2, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 60
    :try_start_2
    sget-object v0, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    move-object v0, v1

    check-cast v0, Lcom/byd/lite/data/cloud/CloudConfigStore;

    const-string v0, "mode"

    const-string v5, "Mock"

    invoke-interface {v2, v0, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/byd/lite/data/cloud/SourceMode;->valueOf(Ljava/lang/String;)Lcom/byd/lite/data/cloud/SourceMode;

    move-result-object v0

    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    :try_start_3
    sget-object v5, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 61
    :goto_0
    sget-object v5, Lcom/byd/lite/data/cloud/SourceMode;->Mock:Lcom/byd/lite/data/cloud/SourceMode;

    invoke-static {v0}, Lkotlin/Result;->isFailure-impl(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    move-object v0, v5

    :cond_1
    check-cast v0, Lcom/byd/lite/data/cloud/SourceMode;

    .line 60
    sput-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->mode:Lcom/byd/lite/data/cloud/SourceMode;

    .line 62
    new-instance v5, Lcom/byd/lite/data/cloud/CloudConfig;

    .line 63
    const-string v0, "baseUrl"

    const-string v6, "https://dilinksuperappserver-cn.byd.auto"

    invoke-interface {v2, v0, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 64
    const-string/jumbo v0, "username"

    const-string v7, ""

    invoke-interface {v2, v0, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 65
    const-string v0, "password"

    const-string v8, ""

    invoke-interface {v2, v0, v8}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 66
    const-string/jumbo v0, "vin"

    const-string v9, ""

    invoke-interface {v2, v0, v9}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 67
    const-string v0, "imeiMd5"

    const-string v10, ""

    invoke-interface {v2, v0, v10}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 68
    const-string v0, "appChannel"

    const-string v11, "99"

    invoke-interface {v2, v0, v11}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 69
    const-string v0, "innerVersion"

    const-string v12, "502"

    invoke-interface {v2, v0, v12}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 70
    const-string v0, "appVersion"

    const-string v13, "9.10.2"

    invoke-interface {v2, v0, v13}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 71
    const-string v0, "imei"

    const-string v14, ""

    invoke-interface {v2, v0, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 72
    const-string v0, "mobileBrand"

    const-string v15, "HUAWEI"

    invoke-interface {v2, v0, v15}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 73
    const-string v0, "mobileModel"

    const-string v3, "Mate 70"

    invoke-interface {v2, v0, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 74
    const-string v3, "osType"

    const-string v4, "Android"

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 75
    const-string v3, "osVersion"

    const-string v4, "15"

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 76
    const-string v3, "controlOsVersion"

    const-string v4, "11"

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    invoke-static/range {v19 .. v19}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 77
    const-string v3, "targetBrand"

    const-string v4, "1"

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v20

    invoke-static/range {v20 .. v20}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 78
    const-string/jumbo v3, "vehicleBrand"

    const-string v4, "1"

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v21

    invoke-static/range {v21 .. v21}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 79
    const-string v3, "identifierType"

    const/4 v4, 0x0

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v22

    .line 80
    const-string v3, "pollEnabled"

    const/4 v4, 0x1

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v23

    .line 81
    const-string v3, "pollIntervalSec"

    const/4 v4, 0x1

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v24

    move-object/from16 v16, v0

    .line 62
    invoke-direct/range {v5 .. v24}, Lcom/byd/lite/data/cloud/CloudConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZI)V

    sput-object v5, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    .line 84
    invoke-virtual {v5}, Lcom/byd/lite/data/cloud/CloudConfig;->getImei()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudConfig;->getImei()Ljava/lang/String;

    move-result-object v0

    const-string v3, "BANGCLE01234"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 85
    :cond_2
    sget-object v3, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    invoke-direct {v1}, Lcom/byd/lite/data/cloud/CloudConfigStore;->randomImei()Ljava/lang/String;

    move-result-object v12

    const v23, 0x7feff

    const/16 v24, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v3 .. v24}, Lcom/byd/lite/data/cloud/CloudConfig;->copy$default(Lcom/byd/lite/data/cloud/CloudConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIILjava/lang/Object;)Lcom/byd/lite/data/cloud/CloudConfig;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    .line 86
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v3, "imei"

    sget-object v4, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    invoke-virtual {v4}, Lcom/byd/lite/data/cloud/CloudConfig;->getImei()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, v3, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 89
    :cond_3
    sget-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    invoke-virtual {v0}, Lcom/byd/lite/data/cloud/CloudConfig;->getImeiMd5()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 90
    sget-object v3, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    invoke-virtual {v3}, Lcom/byd/lite/data/cloud/CloudConfig;->getImei()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/byd/lite/data/cloud/CloudConfigStore;->imeiMd5Of(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const v23, 0x7ffef

    const/16 v24, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v3 .. v24}, Lcom/byd/lite/data/cloud/CloudConfig;->copy$default(Lcom/byd/lite/data/cloud/CloudConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIILjava/lang/Object;)Lcom/byd/lite/data/cloud/CloudConfig;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    .line 91
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v3, "imeiMd5"

    sget-object v4, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    invoke-virtual {v4}, Lcom/byd/lite/data/cloud/CloudConfig;->getImeiMd5()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, v3, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 93
    :cond_4
    new-instance v0, Lcom/byd/lite/data/cloud/BydSession;

    .line 94
    const-string/jumbo v3, "userId"

    const-string v4, ""

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 95
    const-string v4, "superId"

    const-string v5, ""

    invoke-interface {v2, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 96
    const-string v5, "signToken"

    const-string v6, ""

    invoke-interface {v2, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 97
    const-string v6, "encryToken"

    const-string v7, ""

    invoke-interface {v2, v6, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 93
    invoke-direct {v0, v3, v4, v5, v2}, Lcom/byd/lite/data/cloud/BydSession;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->session:Lcom/byd/lite/data/cloud/BydSession;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 99
    monitor-exit p0

    return-void

    :catchall_1
    move-exception v0

    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw v0
.end method

.method public final regenerateDeviceIdentity(Landroid/content/Context;)Lcom/byd/lite/data/cloud/CloudConfig;
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "context"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    invoke-direct {v0}, Lcom/byd/lite/data/cloud/CloudConfigStore;->randomImei()Ljava/lang/String;

    move-result-object v12

    .line 170
    sget-object v3, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    invoke-direct {v0, v12}, Lcom/byd/lite/data/cloud/CloudConfigStore;->imeiMd5Of(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const v23, 0x7feef

    const/16 v24, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v3 .. v24}, Lcom/byd/lite/data/cloud/CloudConfig;->copy$default(Lcom/byd/lite/data/cloud/CloudConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIILjava/lang/Object;)Lcom/byd/lite/data/cloud/CloudConfig;

    move-result-object v2

    sput-object v2, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    .line 171
    invoke-virtual {v0, v1, v2}, Lcom/byd/lite/data/cloud/CloudConfigStore;->save(Landroid/content/Context;Lcom/byd/lite/data/cloud/CloudConfig;)V

    .line 172
    invoke-virtual/range {p0 .. p1}, Lcom/byd/lite/data/cloud/CloudConfigStore;->clearSession(Landroid/content/Context;)V

    .line 173
    sget-object v0, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    return-object v0
.end method

.method public final save(Landroid/content/Context;Lcom/byd/lite/data/cloud/CloudConfig;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "newConfig"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    sput-object p2, Lcom/byd/lite/data/cloud/CloudConfigStore;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    .line 104
    invoke-direct {p0, p1}, Lcom/byd/lite/data/cloud/CloudConfigStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 105
    const-string p1, "baseUrl"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getBaseUrl()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 106
    const-string/jumbo p1, "username"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getUsername()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 107
    const-string p1, "password"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getPassword()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 108
    const-string/jumbo p1, "vin"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getVin()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 109
    const-string p1, "imeiMd5"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getImeiMd5()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 110
    const-string p1, "appChannel"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getAppChannel()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 111
    const-string p1, "innerVersion"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getInnerVersion()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 112
    const-string p1, "appVersion"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getAppVersion()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 113
    const-string p1, "imei"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getImei()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 114
    const-string p1, "mobileBrand"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getMobileBrand()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 115
    const-string p1, "mobileModel"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getMobileModel()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 116
    const-string p1, "osType"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getOsType()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 117
    const-string p1, "osVersion"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getOsVersion()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 118
    const-string p1, "controlOsVersion"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getControlOsVersion()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 119
    const-string p1, "targetBrand"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getTargetBrand()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 120
    const-string/jumbo p1, "vehicleBrand"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getVehicleBrand()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 121
    const-string p1, "identifierType"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getIdentifierType()I

    move-result v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 122
    const-string p1, "pollEnabled"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getPollEnabled()Z

    move-result v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 123
    const-string p1, "pollIntervalSec"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/CloudConfig;->getPollIntervalSec()I

    move-result p2

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 124
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public final saveSession(Landroid/content/Context;Lcom/byd/lite/data/cloud/BydSession;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "newSession"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    sput-object p2, Lcom/byd/lite/data/cloud/CloudConfigStore;->session:Lcom/byd/lite/data/cloud/BydSession;

    .line 129
    invoke-direct {p0, p1}, Lcom/byd/lite/data/cloud/CloudConfigStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 130
    const-string/jumbo p1, "userId"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/BydSession;->getUserId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 131
    const-string p1, "superId"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/BydSession;->getSuperId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 132
    const-string p1, "signToken"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/BydSession;->getSignToken()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 133
    const-string p1, "encryToken"

    invoke-virtual {p2}, Lcom/byd/lite/data/cloud/BydSession;->getEncryToken()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 134
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public final setMode(Landroid/content/Context;Lcom/byd/lite/data/cloud/SourceMode;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "newMode"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    sput-object p2, Lcom/byd/lite/data/cloud/CloudConfigStore;->mode:Lcom/byd/lite/data/cloud/SourceMode;

    .line 145
    invoke-direct {p0, p1}, Lcom/byd/lite/data/cloud/CloudConfigStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    sget-object p1, Lcom/byd/lite/data/cloud/CloudConfigStore;->mode:Lcom/byd/lite/data/cloud/SourceMode;

    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/SourceMode;->name()Ljava/lang/String;

    move-result-object p1

    const-string p2, "mode"

    invoke-interface {p0, p2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method
