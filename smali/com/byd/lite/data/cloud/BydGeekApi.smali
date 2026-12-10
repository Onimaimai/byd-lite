.class public final Lcom/byd/lite/data/cloud/BydGeekApi;
.super Ljava/lang/Object;
.source "BydGeekApi.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;,
        Lcom/byd/lite/data/cloud/BydGeekApi$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBydGeekApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BydGeekApi.kt\ncom/byd/lite/data/cloud/BydGeekApi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,519:1\n1#2:520\n32#3,2:521\n32#3,2:523\n32#3,2:525\n32#3,2:527\n32#3,2:532\n2091#4,3:529\n*S KotlinDebug\n*F\n+ 1 BydGeekApi.kt\ncom/byd/lite/data/cloud/BydGeekApi\n*L\n182#1:521,2\n239#1:523,2\n285#1:525,2\n346#1:527,2\n479#1:532,2\n413#1:529,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u000b\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010$\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u0000 S2\u00020\u0001:\u0002RSB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0013J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J\u0008\u0010\u001c\u001a\u00020\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J&\u0010\u001e\u001a\u00020\u00072\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010 2\u0006\u0010!\u001a\u00020\u0007H\u0002J\u0012\u0010\"\u001a\u00020\u00072\u0008\u0010#\u001a\u0004\u0018\u00010\u0001H\u0002J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0018\u0010\'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002J\u001e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020*H\u0082@\u00a2\u0006\u0002\u0010-J\u0008\u0010.\u001a\u00020\u0007H\u0002J\u001e\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u00103J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u000200H\u0086@\u00a2\u0006\u0002\u00107J(\u00108\u001a\u00020*2\u0006\u00106\u001a\u0002002\u0006\u00109\u001a\u00020\u00072\u0008\u0008\u0002\u0010:\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010;JI\u0010<\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00072\u0006\u00106\u001a\u0002002\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00132\u0019\u0008\u0002\u0010=\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00150>\u00a2\u0006\u0002\u0008?H\u0082@\u00a2\u0006\u0002\u0010@J:\u0010A\u001a\u00020*2\u0006\u00109\u001a\u00020\u00072\u0006\u00106\u001a\u0002002\u0006\u0010:\u001a\u00020\u00132\u0008\u0008\u0002\u0010B\u001a\u00020C2\u0008\u0008\u0002\u0010D\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010EJ\u0010\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020*H\u0002J&\u0010I\u001a\u00020*2\u0006\u00109\u001a\u00020\u00072\u0006\u00106\u001a\u0002002\u0006\u0010:\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010JJ&\u0010K\u001a\u00020*2\u0006\u00109\u001a\u00020\u00072\u0006\u00106\u001a\u0002002\u0006\u0010:\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010JJP\u0010L\u001a\u00020*2\u0006\u00106\u001a\u0002002\u0006\u00109\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\u00072\n\u0008\u0002\u0010N\u001a\u0004\u0018\u00010*2\u0008\u0008\u0002\u0010O\u001a\u00020\u00072\u0008\u0008\u0002\u0010P\u001a\u00020\u00072\u0008\u0008\u0002\u0010:\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010QR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0018j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000c\u0008U\u0012\u0008\u0008V\u0012\u0004\u0008\u0003\u0010\u0000\u00a8\u0006T"
    }
    d2 = {
        "Lcom/byd/lite/data/cloud/BydGeekApi;",
        "",
        "config",
        "Lcom/byd/lite/data/cloud/CloudConfig;",
        "<init>",
        "(Lcom/byd/lite/data/cloud/CloudConfig;)V",
        "appChannel",
        "",
        "innerVersion",
        "appVersion",
        "imei",
        "imeiMd5",
        "mobileBrand",
        "mobileModel",
        "osType",
        "osVersion",
        "targetBrand",
        "vehicleBrand",
        "defaultIdentifierType",
        "",
        "setVehicleContext",
        "",
        "identifierType",
        "cookies",
        "Ljava/util/LinkedHashMap;",
        "Lkotlin/collections/LinkedHashMap;",
        "md5",
        "s",
        "random",
        "sha256Hex",
        "signString",
        "map",
        "",
        "signKey",
        "jsString",
        "v",
        "aesEncrypt",
        "plain",
        "keyHex",
        "aesDecrypt",
        "cipherHex",
        "postSecure",
        "Lorg/json/JSONObject;",
        "path",
        "body",
        "(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "brandFlag",
        "login",
        "Lcom/byd/lite/data/cloud/BydSession;",
        "username",
        "password",
        "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "vehicleList",
        "Lorg/json/JSONArray;",
        "session",
        "(Lcom/byd/lite/data/cloud/BydSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getStatus",
        "vin",
        "idType",
        "(Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "postInner",
        "extra",
        "Lkotlin/Function1;",
        "Lkotlin/ExtensionFunctionType;",
        "(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getRealtime",
        "pollMs",
        "",
        "attempts",
        "(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;IJILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "isFresh",
        "",
        "o",
        "getGps",
        "(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getFullStatus",
        "control",
        "commandType",
        "controlParamsMap",
        "commandPwd",
        "autoType",
        "(Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "ApiException",
        "Companion",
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

.field public static final Companion:Lcom/byd/lite/data/cloud/BydGeekApi$Companion;


# instance fields
.field private final appChannel:Ljava/lang/String;

.field private final appVersion:Ljava/lang/String;

.field private final config:Lcom/byd/lite/data/cloud/CloudConfig;

.field private final cookies:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private defaultIdentifierType:I

.field private final imei:Ljava/lang/String;

.field private final imeiMd5:Ljava/lang/String;

.field private final innerVersion:Ljava/lang/String;

.field private final mobileBrand:Ljava/lang/String;

.field private final mobileModel:Ljava/lang/String;

.field private final osType:Ljava/lang/String;

.field private final osVersion:Ljava/lang/String;

.field private targetBrand:Ljava/lang/String;

.field private vehicleBrand:Ljava/lang/String;


# direct methods
.method public static synthetic $r8$lambda$TAqVsT8EuTjQyMyaww_Ev746Iqw(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)Lkotlin/Unit;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/byd/lite/data/cloud/BydGeekApi;->getRealtime$lambda$2$0(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/byd/lite/data/cloud/BydGeekApi$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/byd/lite/data/cloud/BydGeekApi$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/byd/lite/data/cloud/BydGeekApi;->Companion:Lcom/byd/lite/data/cloud/BydGeekApi$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/byd/lite/data/cloud/BydGeekApi;->$stable:I

    return-void
.end method

.method public constructor <init>(Lcom/byd/lite/data/cloud/CloudConfig;)V
    .locals 2

    const-string v0, "config"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    .line 38
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getAppChannel()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v0, "99"

    :cond_0
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    .line 39
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getInnerVersion()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v0, "502"

    :cond_1
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->innerVersion:Ljava/lang/String;

    .line 40
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getAppVersion()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_2

    const-string v0, "9.10.2"

    :cond_2
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->appVersion:Ljava/lang/String;

    .line 41
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getImei()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_3

    const-string v0, "BANGCLE01234"

    :cond_3
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->imei:Ljava/lang/String;

    .line 42
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getImeiMd5()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    .line 43
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getMobileBrand()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_4

    const-string v0, "HUAWEI"

    :cond_4
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileBrand:Ljava/lang/String;

    .line 44
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getMobileModel()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_5

    const-string v0, "Mate 70"

    :cond_5
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileModel:Ljava/lang/String;

    .line 45
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getOsType()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_6

    const-string v0, "Android"

    :cond_6
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->osType:Ljava/lang/String;

    .line 46
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getOsVersion()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_7

    const-string v0, "15"

    :cond_7
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->osVersion:Ljava/lang/String;

    .line 47
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getTargetBrand()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_8

    const-string v0, "1"

    :cond_8
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    .line 48
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getVehicleBrand()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_9

    iget-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    :cond_9
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleBrand:Ljava/lang/String;

    .line 49
    invoke-virtual {p1}, Lcom/byd/lite/data/cloud/CloudConfig;->getIdentifierType()I

    move-result p1

    iput p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->defaultIdentifierType:I

    .line 58
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->cookies:Ljava/util/LinkedHashMap;

    return-void
.end method

.method public static final synthetic access$brandFlag(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/lang/String;
    .locals 0

    .line 34
    invoke-direct {p0}, Lcom/byd/lite/data/cloud/BydGeekApi;->brandFlag()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getConfig$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Lcom/byd/lite/data/cloud/CloudConfig;
    .locals 0

    .line 34
    iget-object p0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    return-object p0
.end method

.method public static final synthetic access$getCookies$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/util/LinkedHashMap;
    .locals 0

    .line 34
    iget-object p0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->cookies:Ljava/util/LinkedHashMap;

    return-object p0
.end method

.method public static final synthetic access$getImei$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/lang/String;
    .locals 0

    .line 34
    iget-object p0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->imei:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getInnerVersion$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/lang/String;
    .locals 0

    .line 34
    iget-object p0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->innerVersion:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getMobileBrand$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/lang/String;
    .locals 0

    .line 34
    iget-object p0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileBrand:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getMobileModel$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/lang/String;
    .locals 0

    .line 34
    iget-object p0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileModel:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$postInner(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 34
    invoke-direct/range {p0 .. p6}, Lcom/byd/lite/data/cloud/BydGeekApi;->postInner(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$postSecure(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 34
    invoke-direct {p0, p1, p2, p3}, Lcom/byd/lite/data/cloud/BydGeekApi;->postSecure(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$sha256Hex(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 34
    invoke-direct {p0, p1}, Lcom/byd/lite/data/cloud/BydGeekApi;->sha256Hex(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final aesDecrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 86
    sget-object p0, Lcom/byd/lite/data/cloud/BydCloudCrypto;->INSTANCE:Lcom/byd/lite/data/cloud/BydCloudCrypto;

    invoke-virtual {p0, p2, p1}, Lcom/byd/lite/data/cloud/BydCloudCrypto;->aesDecryptHex(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final aesEncrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 83
    sget-object p0, Lcom/byd/lite/data/cloud/BydCloudCrypto;->INSTANCE:Lcom/byd/lite/data/cloud/BydCloudCrypto;

    invoke-virtual {p0, p2, p1}, Lcom/byd/lite/data/cloud/BydCloudCrypto;->aesEncryptHex(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, p1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "toUpperCase(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method private final brandFlag()Ljava/lang/String;
    .locals 1

    .line 146
    iget-object p0, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    :pswitch_0
    const-string v0, "5"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    .line 147
    :cond_0
    const-string p0, "fangchengbao"

    return-object p0

    .line 146
    :pswitch_1
    const-string v0, "4"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    .line 147
    :cond_1
    const-string/jumbo p0, "yangwang"

    return-object p0

    .line 146
    :pswitch_2
    const-string v0, "3"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    .line 147
    :cond_2
    const-string p0, "denza"

    return-object p0

    .line 146
    :pswitch_3
    const-string v0, "2"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    .line 147
    :cond_3
    const-string p0, "sea"

    return-object p0

    .line 146
    :pswitch_4
    const-string v0, "1"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    :goto_0
    const-string p0, "dynasty"

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x31
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static synthetic control$default(Lcom/byd/lite/data/cloud/BydGeekApi;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 9

    and-int/lit8 v0, p9, 0x8

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p9, 0x10

    .line 443
    const-string v0, ""

    if-eqz p4, :cond_1

    move-object v5, v0

    goto :goto_0

    :cond_1
    move-object v5, p5

    :goto_0
    and-int/lit8 p4, p9, 0x20

    if-eqz p4, :cond_2

    move-object v6, v0

    goto :goto_1

    :cond_2
    move-object v6, p6

    :goto_1
    and-int/lit8 p4, p9, 0x40

    if-eqz p4, :cond_3

    .line 450
    iget p4, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->defaultIdentifierType:I

    move v7, p4

    goto :goto_2

    :cond_3
    move/from16 v7, p7

    :goto_2
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object/from16 v8, p8

    .line 443
    invoke-virtual/range {v0 .. v8}, Lcom/byd/lite/data/cloud/BydGeekApi;->control(Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static final getGps$lambda$0(Ljava/lang/String;Lorg/json/JSONObject;)Lkotlin/Unit;
    .locals 1

    const-string v0, "$this$postInner"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 421
    const-string/jumbo v0, "vin"

    invoke-virtual {p1, v0, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public static synthetic getRealtime$default(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;IJILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 8

    and-int/lit8 v0, p8, 0x8

    if-eqz v0, :cond_0

    const-wide/16 p4, 0x7d0

    :cond_0
    move-wide v4, p4

    and-int/lit8 p4, p8, 0x10

    if-eqz p4, :cond_1

    const/4 p4, 0x4

    move v6, p4

    goto :goto_0

    :cond_1
    move v6, p6

    :goto_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v7, p7

    .line 378
    invoke-virtual/range {v0 .. v7}, Lcom/byd/lite/data/cloud/BydGeekApi;->getRealtime(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;IJILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static final getRealtime$lambda$0(Ljava/lang/String;Lorg/json/JSONObject;)Lkotlin/Unit;
    .locals 2

    const-string v0, "$this$postInner"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 386
    const-string v0, "energyType"

    const-string v1, "0"

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "tboxVersion"

    const-string v1, "3"

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string/jumbo v0, "vin"

    invoke-virtual {p1, v0, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 387
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method private static final getRealtime$lambda$2$0(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)Lkotlin/Unit;
    .locals 2

    const-string v0, "$this$postInner"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 395
    const-string v0, "energyType"

    const-string v1, "0"

    invoke-virtual {p2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "tboxVersion"

    const-string v1, "3"

    invoke-virtual {p2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string/jumbo v0, "vin"

    invoke-virtual {p2, v0, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 396
    const-string p0, "requestSerial"

    invoke-virtual {p2, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 397
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public static synthetic getStatus$default(Lcom/byd/lite/data/cloud/BydGeekApi;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_0

    .line 270
    iget p3, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->defaultIdentifierType:I

    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/byd/lite/data/cloud/BydGeekApi;->getStatus(Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final isFresh(Lorg/json/JSONObject;)Z
    .locals 9

    .line 408
    invoke-virtual {p1}, Lorg/json/JSONObject;->length()I

    move-result p0

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    .line 409
    :cond_0
    const-string p0, "onlineState"

    invoke-virtual {p1, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "optString(...)"

    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p0

    const/4 v2, 0x2

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    if-ne p0, v2, :cond_2

    return v0

    :cond_2
    :goto_0
    const/4 p0, 0x4

    .line 411
    new-array p0, p0, [Ljava/lang/String;

    const-string v3, "leftFrontTirepressure"

    aput-object v3, p0, v0

    const-string v3, "rightFrontTirepressure"

    const/4 v4, 0x1

    aput-object v3, p0, v4

    .line 412
    const-string v3, "leftRearTirepressure"

    aput-object v3, p0, v2

    const/4 v2, 0x3

    const-string v3, "rightRearTirepressure"

    aput-object v3, p0, v2

    .line 410
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    .line 529
    instance-of v2, p0, Ljava/util/Collection;

    const-wide/16 v5, 0x0

    if-eqz v2, :cond_4

    move-object v2, p0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_4

    :cond_3
    move p0, v0

    goto :goto_2

    .line 530
    :cond_4
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 413
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lkotlin/text/StringsKt;->toDoubleOrNull(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    goto :goto_1

    :cond_6
    move-wide v2, v5

    :goto_1
    cmpl-double v2, v2, v5

    if-lez v2, :cond_5

    move p0, v4

    .line 414
    :goto_2
    const-string v2, "time"

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lkotlin/text/StringsKt;->toDoubleOrNull(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v2

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    goto :goto_3

    :cond_7
    move-wide v2, v5

    .line 415
    :goto_3
    const-string v7, "enduranceMileage"

    invoke-virtual {p1, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lkotlin/text/StringsKt;->toDoubleOrNull(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v7

    goto :goto_4

    :cond_8
    move-wide v7, v5

    :goto_4
    if-nez p0, :cond_a

    cmpl-double p0, v2, v5

    if-gtz p0, :cond_a

    cmpl-double p0, v7, v5

    if-lez p0, :cond_9

    goto :goto_5

    :cond_9
    return v0

    :cond_a
    :goto_5
    return v4
.end method

.method private final jsString(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    if-eqz p1, :cond_6

    .line 74
    sget-object p0, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    .line 75
    :cond_0
    instance-of p0, p1, Ljava/lang/String;

    if-eqz p0, :cond_1

    check-cast p1, Ljava/lang/String;

    return-object p1

    .line 76
    :cond_1
    instance-of p0, p1, Ljava/lang/Boolean;

    if-eqz p0, :cond_2

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 77
    :cond_2
    instance-of p0, p1, Ljava/lang/Double;

    if-eqz p0, :cond_4

    move-object p0, p1

    check-cast p0, Ljava/lang/Double;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    double-to-long v0, v0

    long-to-double v0, v0

    invoke-static {p0, v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Double;D)Z

    move-result p0

    if-eqz p0, :cond_3

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p0

    double-to-long p0, p0

    invoke-static {p0, p1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_3
    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 78
    :cond_4
    instance-of p0, p1, Ljava/lang/Number;

    if-eqz p0, :cond_5

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 79
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 74
    :cond_6
    :goto_0
    const-string p0, "null"

    return-object p0
.end method

.method private final md5(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 60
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

.method private final postInner(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/byd/lite/data/cloud/BydSession;",
            "Ljava/lang/String;",
            "I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lorg/json/JSONObject;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p3

    move/from16 v2, p4

    move-object/from16 v3, p6

    instance-of v4, v3, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;

    iget v5, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->label:I

    const/high16 v6, -0x80000000

    and-int/2addr v5, v6

    if-eqz v5, :cond_0

    iget v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->label:I

    sub-int/2addr v3, v6

    iput v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;

    invoke-direct {v4, v0, v3}, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v5

    .line 318
    iget v6, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->label:I

    const/4 v7, 0x1

    if-eqz v6, :cond_2

    if-ne v6, v7, :cond_1

    iget v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->I$0:I

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$11:Ljava/lang/Object;

    check-cast v1, Lorg/json/JSONObject;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$10:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$9:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$8:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$7:Ljava/lang/Object;

    check-cast v1, Lorg/json/JSONObject;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$6:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$5:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$4:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$3:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    iget-object v2, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$2:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v2, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$1:Ljava/lang/Object;

    check-cast v2, Lcom/byd/lite/data/cloud/BydSession;

    iget-object v2, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$0:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v3}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v3}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 325
    invoke-virtual/range {p2 .. p2}, Lcom/byd/lite/data/cloud/BydSession;->getEncryToken()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3}, Lcom/byd/lite/data/cloud/BydGeekApi;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 326
    invoke-virtual/range {p2 .. p2}, Lcom/byd/lite/data/cloud/BydSession;->getSignToken()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v0, v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 327
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v8

    .line 328
    new-instance v9, Lorg/json/JSONObject;

    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V

    .line 329
    iget-object v10, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileBrand:Ljava/lang/String;

    iget-object v11, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileModel:Ljava/lang/String;

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    const-string v11, "deviceName"

    invoke-virtual {v9, v11, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 330
    const-string v10, "deviceType"

    const-string v11, "0"

    invoke-virtual {v9, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 331
    iget-object v10, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    const-string v12, "imeiMD5"

    invoke-virtual {v9, v12, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 332
    const-string v10, "mobileBrand"

    iget-object v13, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileBrand:Ljava/lang/String;

    invoke-virtual {v9, v10, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 333
    const-string v10, "mobileModel"

    iget-object v13, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileModel:Ljava/lang/String;

    invoke-virtual {v9, v10, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 334
    const-string v10, "networkOperator"

    const-string/jumbo v13, "\u65e0"

    invoke-virtual {v9, v10, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 335
    const-string v10, "networkType"

    const-string v13, "WiFi"

    invoke-virtual {v9, v10, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 336
    const-string v10, "osType"

    const-string v13, "Android"

    invoke-virtual {v9, v10, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 337
    const-string v10, "osVersion"

    iget-object v13, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->osVersion:Ljava/lang/String;

    invoke-virtual {v9, v10, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 338
    const-string v10, "random"

    invoke-direct {v0}, Lcom/byd/lite/data/cloud/BydGeekApi;->random()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v10, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 339
    const-string v10, "softType"

    invoke-virtual {v9, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 340
    const-string v11, "timeStamp"

    invoke-virtual {v9, v11, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 341
    iget-object v11, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->innerVersion:Ljava/lang/String;

    const-string/jumbo v13, "version"

    invoke-virtual {v9, v13, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v11, p5

    .line 342
    invoke-interface {v11, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v14

    const-string v15, "toString(...)"

    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v14, v3}, Lcom/byd/lite/data/cloud/BydGeekApi;->aesEncrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    .line 345
    new-instance v15, Ljava/util/LinkedHashMap;

    invoke-direct {v15}, Ljava/util/LinkedHashMap;-><init>()V

    .line 346
    invoke-virtual {v9}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v7

    const-string v11, "keys(...)"

    invoke-static {v7, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 527
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_3

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    move-object/from16 v16, v7

    .line 346
    move-object v7, v15

    check-cast v7, Ljava/util/Map;

    move-object/from16 v17, v15

    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v15

    invoke-interface {v7, v11, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v7, v16

    move-object/from16 v15, v17

    goto :goto_1

    :cond_3
    move-object/from16 v17, v15

    .line 347
    move-object/from16 v15, v17

    check-cast v15, Ljava/util/Map;

    iget-object v7, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    const-string v11, "appChannel"

    invoke-interface {v15, v11, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 348
    invoke-virtual/range {p2 .. p2}, Lcom/byd/lite/data/cloud/BydSession;->getIdentifier()Ljava/lang/String;

    move-result-object v7

    move-object/from16 v16, v9

    const-string v9, "identifier"

    invoke-interface {v15, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 349
    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v7

    move-object/from16 v18, v5

    const-string v5, "identifierType"

    invoke-interface {v15, v5, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 350
    iget-object v7, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    invoke-interface {v15, v12, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    const-string v7, "reqTimestamp"

    invoke-interface {v15, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v19, v3

    .line 352
    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    move-object/from16 v20, v4

    const-string v4, "targetBrand"

    invoke-interface {v15, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 353
    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleBrand:Ljava/lang/String;

    move-object/from16 v21, v13

    const-string/jumbo v13, "vehicleBrand"

    invoke-interface {v15, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    move-object v3, v1

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v22

    move-object/from16 v23, v3

    const-string v3, "objective"

    if-nez v22, :cond_4

    invoke-interface {v15, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 355
    :cond_4
    invoke-direct {v0, v15, v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->signString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    .line 356
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v22, v6

    .line 357
    iget-object v6, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    invoke-virtual {v1, v11, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 358
    const-string v6, "encryData"

    invoke-virtual {v1, v6, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 359
    invoke-virtual/range {p2 .. p2}, Lcom/byd/lite/data/cloud/BydSession;->getIdentifier()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v9, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 360
    invoke-virtual {v1, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 361
    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    invoke-virtual {v1, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 362
    invoke-static/range {v23 .. v23}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_5

    sget-object v5, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    goto :goto_2

    :cond_5
    move-object/from16 v5, p3

    :goto_2
    invoke-virtual {v1, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 363
    const-string v3, "outModelTypes"

    sget-object v5, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v1, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 364
    invoke-virtual {v1, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 365
    const-string v3, "sign"

    invoke-virtual {v1, v3, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 366
    sget-object v3, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v1, v10, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 367
    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    invoke-virtual {v1, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 368
    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleBrand:Ljava/lang/String;

    invoke-virtual {v1, v13, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 369
    sget-object v3, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    move-object/from16 v4, v21

    invoke-virtual {v1, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 371
    invoke-static/range {p1 .. p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v20

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$0:Ljava/lang/Object;

    invoke-static/range {p2 .. p2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$1:Ljava/lang/Object;

    invoke-static/range {p3 .. p3}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$2:Ljava/lang/Object;

    invoke-static/range {p5 .. p5}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$3:Ljava/lang/Object;

    move-object/from16 v3, v19

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$4:Ljava/lang/Object;

    invoke-static/range {v22 .. v22}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$5:Ljava/lang/Object;

    invoke-static {v8}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$6:Ljava/lang/Object;

    invoke-static/range {v16 .. v16}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$7:Ljava/lang/Object;

    invoke-static {v14}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$8:Ljava/lang/Object;

    invoke-static/range {v17 .. v17}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$9:Ljava/lang/Object;

    invoke-static {v15}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$10:Ljava/lang/Object;

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->L$11:Ljava/lang/Object;

    iput v2, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->I$0:I

    const/4 v2, 0x1

    iput v2, v4, Lcom/byd/lite/data/cloud/BydGeekApi$postInner$1;->label:I

    move-object/from16 v2, p1

    invoke-direct {v0, v2, v1, v4}, Lcom/byd/lite/data/cloud/BydGeekApi;->postSecure(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v2, v18

    if-ne v1, v2, :cond_6

    return-object v2

    :cond_6
    move-object/from16 v24, v3

    move-object v3, v1

    move-object/from16 v1, v24

    .line 318
    :goto_3
    check-cast v3, Lorg/json/JSONObject;

    .line 372
    const-string v2, "respondData"

    const-string v4, ""

    invoke-virtual {v3, v2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 373
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_7

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    return-object v0

    .line 374
    :cond_7
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v0, v2, v1}, Lcom/byd/lite/data/cloud/BydGeekApi;->aesDecrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    return-object v3
.end method

.method static synthetic postInner$default(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 7

    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_0

    .line 323
    new-instance p5, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda1;

    invoke-direct {p5}, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda1;-><init>()V

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 318
    invoke-direct/range {v0 .. v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->postInner(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static final postInner$lambda$0(Lorg/json/JSONObject;)Lkotlin/Unit;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 323
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method private final postSecure(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lorg/json/JSONObject;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 89
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object v0

    check-cast v0, Lkotlin/coroutines/CoroutineContext;

    new-instance v1, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;

    const/4 v2, 0x0

    invoke-direct {v1, p2, p0, p1, v2}, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;-><init>(Lorg/json/JSONObject;Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    check-cast v1, Lkotlin/jvm/functions/Function2;

    invoke-static {v0, v1, p3}, Lkotlinx/coroutines/BuildersKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final random()Ljava/lang/String;
    .locals 5

    .line 61
    sget-object p0, Lcom/byd/lite/data/cloud/BydCloudCrypto;->INSTANCE:Lcom/byd/lite/data/cloud/BydCloudCrypto;

    const/16 v0, 0x10

    .line 62
    new-array v1, v0, [B

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    invoke-static {}, Ljava/util/concurrent/ThreadLocalRandom;->current()Ljava/util/concurrent/ThreadLocalRandom;

    move-result-object v3

    const/16 v4, 0x100

    invoke-virtual {v3, v4}, Ljava/util/concurrent/ThreadLocalRandom;->nextInt(I)I

    move-result v3

    int-to-byte v3, v3

    aput-byte v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 61
    :cond_0
    invoke-virtual {p0, v1}, Lcom/byd/lite/data/cloud/BydCloudCrypto;->bytesToHex([B)Ljava/lang/String;

    move-result-object p0

    .line 63
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toUpperCase(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method private final sha256Hex(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 66
    sget-object p0, Lcom/byd/lite/data/cloud/BydCloudCrypto;->INSTANCE:Lcom/byd/lite/data/cloud/BydCloudCrypto;

    const-string v0, "SHA-256"

    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v0

    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    const-string v1, "getBytes(...)"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->digest([B)[B

    move-result-object p1

    const-string v0, "digest(...)"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lcom/byd/lite/data/cloud/BydCloudCrypto;->bytesToHex([B)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final signString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 69
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    const-string v0, "&"

    move-object v2, v0

    check-cast v2, Ljava/lang/CharSequence;

    new-instance v7, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda0;

    invoke-direct {v7, p0, p1}, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda0;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/util/Map;)V

    const/16 v8, 0x1e

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v1 .. v9}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    .line 70
    sget-object p1, Lcom/byd/lite/data/cloud/BydCloudCrypto;->INSTANCE:Lcom/byd/lite/data/cloud/BydCloudCrypto;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, "&password="

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Lcom/byd/lite/data/cloud/BydCloudCrypto;->sha1Mixed(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static final signString$lambda$0(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 1

    const-string v0, "it"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/byd/lite/data/cloud/BydGeekApi;->jsString(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string p2, "="

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    check-cast p0, Ljava/lang/CharSequence;

    return-object p0
.end method


# virtual methods
.method public final control(Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/cloud/BydSession;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lorg/json/JSONObject;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p6

    move/from16 v4, p7

    .line 452
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getEncryToken()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v0, v5}, Lcom/byd/lite/data/cloud/BydGeekApi;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 453
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getSignToken()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v0, v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 454
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v7

    .line 455
    new-instance v8, Lorg/json/JSONObject;

    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    .line 456
    move-object v9, v3

    check-cast v9, Ljava/lang/CharSequence;

    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_0

    const-string v9, "autoType"

    invoke-virtual {v8, v9, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 457
    :cond_0
    const-string v3, "commandPwd"

    move-object/from16 v9, p5

    invoke-virtual {v8, v3, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 458
    const-string v3, "commandType"

    invoke-virtual {v8, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    if-eqz p4, :cond_1

    .line 459
    const-string v3, "controlParamsMap"

    invoke-virtual/range {p4 .. p4}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v3, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 460
    :cond_1
    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileBrand:Ljava/lang/String;

    iget-object v9, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileModel:Ljava/lang/String;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v9, "deviceName"

    invoke-virtual {v8, v9, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 461
    const-string v3, "deviceType"

    const-string v9, "0"

    invoke-virtual {v8, v3, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 462
    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    const-string v10, "imeiMD5"

    invoke-virtual {v8, v10, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 463
    const-string v3, "mobileBrand"

    iget-object v11, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileBrand:Ljava/lang/String;

    invoke-virtual {v8, v3, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 464
    const-string v3, "mobileModel"

    iget-object v11, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileModel:Ljava/lang/String;

    invoke-virtual {v8, v3, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 465
    const-string v3, "networkOperator"

    const-string/jumbo v11, "\u65e0"

    invoke-virtual {v8, v3, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 466
    const-string v3, "networkType"

    const-string v11, "WiFi"

    invoke-virtual {v8, v3, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 467
    const-string v3, "osType"

    iget-object v11, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->osType:Ljava/lang/String;

    invoke-virtual {v8, v3, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 468
    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->config:Lcom/byd/lite/data/cloud/CloudConfig;

    invoke-virtual {v3}, Lcom/byd/lite/data/cloud/CloudConfig;->getControlOsVersion()Ljava/lang/String;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_2

    const-string v3, "11"

    :cond_2
    const-string v11, "osVersion"

    invoke-virtual {v8, v11, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 469
    const-string v3, "random"

    invoke-direct {v0}, Lcom/byd/lite/data/cloud/BydGeekApi;->random()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v8, v3, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 470
    const-string v3, "softType"

    invoke-virtual {v8, v3, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 471
    const-string v9, "tboxVersion"

    const-string v11, "3"

    invoke-virtual {v8, v9, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 472
    const-string v9, "timeStamp"

    invoke-virtual {v8, v9, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 473
    iget-object v9, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->innerVersion:Ljava/lang/String;

    const-string/jumbo v11, "version"

    invoke-virtual {v8, v11, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 474
    const-string/jumbo v9, "vin"

    invoke-virtual {v8, v9, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 475
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    const-wide/32 v14, 0x186a0

    rem-long/2addr v12, v14

    invoke-static {}, Ljava/util/concurrent/ThreadLocalRandom;->current()Ljava/util/concurrent/ThreadLocalRandom;

    move-result-object v9

    const/16 v14, 0x3e8

    invoke-virtual {v9, v14}, Ljava/util/concurrent/ThreadLocalRandom;->nextInt(I)I

    move-result v9

    int-to-long v14, v9

    add-long/2addr v12, v14

    invoke-static {v12, v13}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v9

    const-string v12, "requestSerial"

    invoke-virtual {v8, v12, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 477
    invoke-virtual {v8}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v9

    const-string v12, "toString(...)"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v9, v5}, Lcom/byd/lite/data/cloud/BydGeekApi;->aesEncrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 478
    new-instance v9, Ljava/util/LinkedHashMap;

    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 479
    invoke-virtual {v8}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v12

    const-string v13, "keys(...)"

    invoke-static {v12, v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 532
    :goto_0
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_3

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    .line 479
    move-object v14, v9

    check-cast v14, Ljava/util/Map;

    invoke-virtual {v8, v13}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v15

    invoke-interface {v14, v13, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 480
    :cond_3
    check-cast v9, Ljava/util/Map;

    iget-object v12, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    const-string v13, "appChannel"

    invoke-interface {v9, v13, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 481
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getIdentifier()Ljava/lang/String;

    move-result-object v12

    const-string v14, "identifier"

    invoke-interface {v9, v14, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 482
    invoke-static {v4}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v12

    const-string v15, "identifierType"

    invoke-interface {v9, v15, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 483
    iget-object v12, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    invoke-interface {v9, v10, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 484
    const-string v12, "reqTimestamp"

    invoke-interface {v9, v12, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v16, v8

    .line 485
    iget-object v8, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    const-string v2, "targetBrand"

    invoke-interface {v9, v2, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 486
    iget-object v8, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleBrand:Ljava/lang/String;

    move-object/from16 p4, v11

    const-string/jumbo v11, "vehicleBrand"

    invoke-interface {v9, v11, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 487
    const-string v8, "objective"

    invoke-interface {v9, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 488
    invoke-direct {v0, v9, v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->signString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 490
    new-instance v9, Lorg/json/JSONObject;

    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 p5, v11

    .line 491
    iget-object v11, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    invoke-virtual {v9, v13, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 492
    const-string v11, "encryData"

    invoke-virtual {v9, v11, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 493
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getIdentifier()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v9, v14, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 494
    invoke-virtual {v9, v15, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 495
    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    invoke-virtual {v9, v10, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 496
    invoke-virtual {v9, v8, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 497
    const-string v1, "outModelTypes"

    sget-object v5, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v9, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 498
    invoke-virtual {v9, v12, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 499
    const-string v1, "sign"

    invoke-virtual {v9, v1, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 500
    sget-object v1, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v9, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 501
    iget-object v1, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    invoke-virtual {v9, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 502
    iget-object v1, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleBrand:Ljava/lang/String;

    move-object/from16 v2, p5

    invoke-virtual {v9, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 503
    sget-object v1, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    move-object/from16 v2, p4

    invoke-virtual {v9, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 505
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "control req "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v2, p3

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " inner="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    move-object/from16 v2, v16

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " identType="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "BYDLite"

    invoke-static {v2, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 506
    const-string v1, "/control/rc/remoteControl"

    move-object/from16 v2, p8

    invoke-direct {v0, v1, v9, v2}, Lcom/byd/lite/data/cloud/BydGeekApi;->postSecure(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final getFullStatus(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/byd/lite/data/cloud/BydSession;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 424
    new-instance v0, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    invoke-direct/range {v0 .. v5}, Lcom/byd/lite/data/cloud/BydGeekApi$getFullStatus$2;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/jvm/functions/Function2;

    invoke-static {v0, p4}, Lkotlinx/coroutines/CoroutineScopeKt;->coroutineScope(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final getGps(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/byd/lite/data/cloud/BydSession;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 421
    new-instance v5, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda2;

    invoke-direct {v5, p1}, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda2;-><init>(Ljava/lang/String;)V

    const-string v1, "/vehicleInfo/gps/locationRequestService"

    move-object v0, p0

    move-object v3, p1

    move-object v2, p2

    move v4, p3

    move-object v6, p4

    invoke-direct/range {v0 .. v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->postInner(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final getRealtime(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;IJILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/byd/lite/data/cloud/BydSession;",
            "IJI",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v4, p1

    move-object/from16 v0, p7

    instance-of v2, v0, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;

    iget v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->label:I

    const/high16 v5, -0x80000000

    and-int/2addr v3, v5

    if-eqz v3, :cond_0

    iget v0, v2, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->label:I

    sub-int/2addr v0, v5

    iput v0, v2, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;

    invoke-direct {v2, v1, v0}, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Lkotlin/coroutines/Continuation;)V

    :goto_0
    move-object v7, v2

    iget-object v0, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v8

    .line 378
    iget v2, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->label:I

    const-string v9, ""

    const-string v10, "requestSerial"

    const/4 v11, 0x3

    const/4 v12, 0x2

    const/4 v13, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v13, :cond_3

    if-eq v2, v12, :cond_2

    if-ne v2, v11, :cond_1

    iget v2, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$2:I

    iget v3, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$1:I

    iget-wide v4, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->J$0:J

    iget v6, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$0:I

    iget-object v15, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$5:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    iget-object v15, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$4:Ljava/lang/Object;

    check-cast v15, Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object v15, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$3:Ljava/lang/Object;

    check-cast v15, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v11, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$2:Ljava/lang/Object;

    check-cast v11, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v12, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$1:Ljava/lang/Object;

    check-cast v12, Lcom/byd/lite/data/cloud/BydSession;

    iget-object v14, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$0:Ljava/lang/Object;

    check-cast v14, Ljava/lang/String;

    :try_start_0
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move/from16 v18, v13

    move-object v13, v1

    const/4 v1, 0x3

    goto/16 :goto_7

    :catchall_0
    move-exception v0

    :goto_1
    move/from16 v18, v13

    :goto_2
    move-object v13, v1

    const/4 v1, 0x3

    goto/16 :goto_9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget v2, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$2:I

    iget v3, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$1:I

    iget-wide v4, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->J$0:J

    iget v6, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$0:I

    iget-object v11, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$3:Ljava/lang/Object;

    check-cast v11, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v12, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$2:Ljava/lang/Object;

    check-cast v12, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v14, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$1:Ljava/lang/Object;

    check-cast v14, Lcom/byd/lite/data/cloud/BydSession;

    iget-object v15, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$0:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object/from16 v19, v15

    move-object v15, v11

    move-object v11, v12

    move-object/from16 v12, v19

    goto/16 :goto_5

    :cond_3
    iget v2, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$1:I

    iget-wide v3, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->J$0:J

    iget v5, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$0:I

    iget-object v6, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$3:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v11, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$2:Ljava/lang/Object;

    check-cast v11, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v12, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$1:Ljava/lang/Object;

    check-cast v12, Lcom/byd/lite/data/cloud/BydSession;

    iget-object v14, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$0:Ljava/lang/Object;

    check-cast v14, Ljava/lang/String;

    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_3

    :cond_4
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 385
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    new-instance v6, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda3;

    invoke-direct {v6, v4}, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda3;-><init>(Ljava/lang/String;)V

    iput-object v4, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$0:Ljava/lang/Object;

    move-object/from16 v3, p2

    iput-object v3, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$1:Ljava/lang/Object;

    iput-object v0, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$2:Ljava/lang/Object;

    iput-object v0, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$3:Ljava/lang/Object;

    move/from16 v5, p3

    iput v5, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$0:I

    move-wide/from16 v11, p4

    iput-wide v11, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->J$0:J

    move/from16 v14, p6

    iput v14, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$1:I

    iput v13, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->label:I

    const-string v2, "/vehicleInfo/vehicle/vehicleRealTimeRequest"

    invoke-direct/range {v1 .. v7}, Lcom/byd/lite/data/cloud/BydGeekApi;->postInner(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v8, :cond_5

    goto/16 :goto_6

    :cond_5
    move/from16 v5, p3

    move-object v6, v0

    move-wide v3, v11

    move-object/from16 v12, p2

    move-object v11, v6

    move-object v0, v2

    move v2, v14

    move-object/from16 v14, p1

    .line 378
    :goto_3
    iput-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 388
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    iget-object v6, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast v6, Lorg/json/JSONObject;

    invoke-virtual {v6, v10, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    check-cast v6, Ljava/lang/CharSequence;

    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v15

    if-eqz v15, :cond_6

    const/4 v6, 0x0

    :cond_6
    iput-object v6, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 389
    iget-object v6, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast v6, Lorg/json/JSONObject;

    invoke-direct {v1, v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->isFresh(Lorg/json/JSONObject;)Z

    move-result v6

    if-nez v6, :cond_d

    iget-object v6, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    if-eqz v6, :cond_d

    const/4 v6, 0x0

    move-object v15, v14

    move-object v14, v12

    :goto_4
    if-ge v6, v2, :cond_d

    .line 391
    iput-object v15, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$0:Ljava/lang/Object;

    iput-object v14, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$1:Ljava/lang/Object;

    iput-object v11, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$2:Ljava/lang/Object;

    iput-object v0, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$3:Ljava/lang/Object;

    const/4 v12, 0x0

    iput-object v12, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$4:Ljava/lang/Object;

    iput-object v12, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$5:Ljava/lang/Object;

    iput v5, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$0:I

    iput-wide v3, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->J$0:J

    iput v2, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$1:I

    iput v6, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$2:I

    const/4 v12, 0x2

    iput v12, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->label:I

    invoke-static {v3, v4, v7}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v8, :cond_7

    goto/16 :goto_6

    :cond_7
    move-wide/from16 v19, v3

    move v3, v2

    move v2, v6

    move v6, v5

    move-wide/from16 v4, v19

    move-object v12, v15

    move-object v15, v0

    .line 392
    :goto_5
    :try_start_1
    sget-object v0, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    move-object v0, v1

    check-cast v0, Lcom/byd/lite/data/cloud/BydGeekApi;

    .line 393
    iget-object v0, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_8

    move-object/from16 v18, v14

    move-object v14, v12

    move-object/from16 v12, v18

    move/from16 v18, v13

    move-object v13, v1

    const/4 v1, 0x3

    goto :goto_8

    .line 394
    :cond_8
    const-string v17, "/vehicleInfo/vehicle/vehicleRealTimeResult"
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    move/from16 v18, v13

    :try_start_2
    new-instance v13, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda4;

    invoke-direct {v13, v12, v0}, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda4;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v12, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$0:Ljava/lang/Object;

    iput-object v14, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$1:Ljava/lang/Object;

    iput-object v11, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$2:Ljava/lang/Object;

    iput-object v15, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$3:Ljava/lang/Object;

    move-object/from16 p1, v0

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$4:Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->L$5:Ljava/lang/Object;

    iput v6, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$0:I

    iput-wide v4, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->J$0:J

    iput v3, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$1:I

    iput v2, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->I$2:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    const/4 v1, 0x3

    :try_start_3
    iput v1, v7, Lcom/byd/lite/data/cloud/BydGeekApi$getRealtime$1;->label:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    move-object/from16 p1, p0

    move/from16 p5, v6

    move-object/from16 p7, v7

    move-object/from16 p4, v12

    move-object/from16 p6, v13

    move-object/from16 p3, v14

    move-object/from16 p2, v17

    :try_start_4
    invoke-direct/range {p1 .. p7}, Lcom/byd/lite/data/cloud/BydGeekApi;->postInner(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    move-object/from16 v13, p1

    move-object/from16 v12, p3

    move-object/from16 v14, p4

    move/from16 v6, p5

    move-object/from16 v7, p7

    if-ne v0, v8, :cond_9

    :goto_6
    return-object v8

    .line 378
    :cond_9
    :goto_7
    :try_start_5
    check-cast v0, Lorg/json/JSONObject;

    .line 398
    invoke-virtual {v0}, Lorg/json/JSONObject;->length()I

    move-result v16

    if-lez v16, :cond_a

    iput-object v0, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 399
    :cond_a
    invoke-virtual {v0, v10, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v16

    if-eqz v16, :cond_b

    const/4 v0, 0x0

    :cond_b
    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_c

    iput-object v0, v15, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 400
    :cond_c
    :goto_8
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 392
    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_a

    :catchall_1
    move-exception v0

    goto :goto_9

    :catchall_2
    move-exception v0

    move-object/from16 v13, p1

    move-object/from16 v12, p3

    move-object/from16 v14, p4

    move/from16 v6, p5

    move-object/from16 v7, p7

    goto :goto_9

    :catchall_3
    move-exception v0

    move-object v13, v14

    move-object v14, v12

    move-object v12, v13

    move-object/from16 v13, p0

    goto :goto_9

    :catchall_4
    move-exception v0

    move-object v13, v14

    move-object v14, v12

    move-object v12, v13

    goto/16 :goto_2

    :catchall_5
    move-exception v0

    move-object/from16 v18, v14

    move-object v14, v12

    move-object/from16 v12, v18

    goto/16 :goto_1

    :goto_9
    sget-object v16, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_a
    move-object v0, v15

    move-object v15, v14

    move-object v14, v12

    .line 401
    iget-object v12, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast v12, Lorg/json/JSONObject;

    invoke-direct {v13, v12}, Lcom/byd/lite/data/cloud/BydGeekApi;->isFresh(Lorg/json/JSONObject;)Z

    move-result v12

    if-nez v12, :cond_d

    add-int/lit8 v2, v2, 0x1

    move v1, v6

    move v6, v2

    move v2, v3

    move-wide v3, v4

    move v5, v1

    move-object v1, v13

    move/from16 v13, v18

    goto/16 :goto_4

    .line 404
    :cond_d
    iget-object v0, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    return-object v0
.end method

.method public final getStatus(Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/cloud/BydSession;",
            "Ljava/lang/String;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v3, p4

    instance-of v4, v3, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;

    iget v5, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->label:I

    const/high16 v6, -0x80000000

    and-int/2addr v5, v6

    if-eqz v5, :cond_0

    iget v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->label:I

    sub-int/2addr v3, v6

    iput v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;

    invoke-direct {v4, v0, v3}, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v5

    .line 270
    iget v6, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->label:I

    const/4 v7, 0x1

    if-eqz v6, :cond_2

    if-ne v6, v7, :cond_1

    iget v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->I$0:I

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$9:Ljava/lang/Object;

    check-cast v1, Lorg/json/JSONObject;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$8:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$7:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$6:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$5:Ljava/lang/Object;

    check-cast v1, Lorg/json/JSONObject;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$4:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$3:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$2:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$1:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v2, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/byd/lite/data/cloud/BydSession;

    invoke-static {v3}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v3}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 271
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getEncryToken()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3}, Lcom/byd/lite/data/cloud/BydGeekApi;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 272
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getSignToken()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v0, v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 273
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v8

    .line 274
    new-instance v9, Lorg/json/JSONObject;

    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V

    .line 275
    const-string v10, "deviceType"

    const-string v11, "0"

    invoke-virtual {v9, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 276
    iget-object v10, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    const-string v11, "imeiMD5"

    invoke-virtual {v9, v11, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 277
    const-string v10, "networkType"

    const-string/jumbo v12, "wifi"

    invoke-virtual {v9, v10, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 278
    const-string v10, "random"

    invoke-direct {v0}, Lcom/byd/lite/data/cloud/BydGeekApi;->random()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v9, v10, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 279
    const-string v10, "timeStamp"

    invoke-virtual {v9, v10, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 280
    iget-object v10, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->innerVersion:Ljava/lang/String;

    const-string/jumbo v12, "version"

    invoke-virtual {v9, v12, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 281
    const-string/jumbo v10, "vin"

    invoke-virtual {v9, v10, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 283
    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v10

    const-string v13, "toString(...)"

    invoke-static {v10, v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v10, v3}, Lcom/byd/lite/data/cloud/BydGeekApi;->aesEncrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 284
    new-instance v13, Ljava/util/LinkedHashMap;

    invoke-direct {v13}, Ljava/util/LinkedHashMap;-><init>()V

    .line 285
    invoke-virtual {v9}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v14

    const-string v15, "keys(...)"

    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 525
    :goto_1
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_3

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/String;

    .line 285
    move-object v7, v13

    check-cast v7, Ljava/util/Map;

    move-object/from16 v16, v13

    invoke-virtual {v9, v15}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v13

    invoke-interface {v7, v15, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v13, v16

    const/4 v7, 0x1

    goto :goto_1

    :cond_3
    move-object/from16 v16, v13

    .line 286
    move-object/from16 v13, v16

    check-cast v13, Ljava/util/Map;

    iget-object v7, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    const-string v14, "appChannel"

    invoke-interface {v13, v14, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 287
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getIdentifier()Ljava/lang/String;

    move-result-object v7

    const-string v15, "identifier"

    invoke-interface {v13, v15, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 288
    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v7

    move-object/from16 v17, v9

    const-string v9, "identifierType"

    invoke-interface {v13, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    iget-object v7, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    invoke-interface {v13, v11, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    const-string v7, "reqTimestamp"

    invoke-interface {v13, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v18, v5

    .line 291
    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    move-object/from16 v19, v3

    const-string v3, "targetBrand"

    invoke-interface {v13, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleBrand:Ljava/lang/String;

    move-object/from16 v20, v4

    const-string/jumbo v4, "vehicleBrand"

    invoke-interface {v13, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    const-string v5, "objective"

    invoke-interface {v13, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    invoke-direct {v0, v13, v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->signString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    move-object/from16 v21, v6

    .line 296
    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v22, v12

    .line 297
    iget-object v12, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    invoke-virtual {v6, v14, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 298
    const-string v12, "encryData"

    invoke-virtual {v6, v12, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 299
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getIdentifier()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v6, v15, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 300
    invoke-virtual {v6, v9, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 301
    iget-object v9, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    invoke-virtual {v6, v11, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 302
    invoke-virtual {v6, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 303
    const-string v5, "outModelTypes"

    sget-object v9, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v6, v5, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 304
    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 305
    const-string v5, "sign"

    invoke-virtual {v6, v5, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 306
    const-string v5, "softType"

    sget-object v7, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v6, v5, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 307
    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    invoke-virtual {v6, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 308
    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleBrand:Ljava/lang/String;

    invoke-virtual {v6, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 309
    sget-object v3, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    move-object/from16 v4, v22

    invoke-virtual {v6, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 311
    invoke-static/range {p1 .. p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v20

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$0:Ljava/lang/Object;

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$1:Ljava/lang/Object;

    move-object/from16 v1, v19

    iput-object v1, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$2:Ljava/lang/Object;

    invoke-static/range {v21 .. v21}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$3:Ljava/lang/Object;

    invoke-static {v8}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$4:Ljava/lang/Object;

    invoke-static/range {v17 .. v17}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$5:Ljava/lang/Object;

    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$6:Ljava/lang/Object;

    invoke-static/range {v16 .. v16}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$7:Ljava/lang/Object;

    invoke-static {v13}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$8:Ljava/lang/Object;

    invoke-static {v6}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->L$9:Ljava/lang/Object;

    iput v2, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->I$0:I

    const/4 v2, 0x1

    iput v2, v4, Lcom/byd/lite/data/cloud/BydGeekApi$getStatus$1;->label:I

    const-string v2, "/control/rc/getStatusNow"

    invoke-direct {v0, v2, v6, v4}, Lcom/byd/lite/data/cloud/BydGeekApi;->postSecure(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v2, v18

    if-ne v3, v2, :cond_4

    return-object v2

    .line 270
    :cond_4
    :goto_2
    check-cast v3, Lorg/json/JSONObject;

    .line 312
    const-string v2, "respondData"

    const-string v4, ""

    invoke-virtual {v3, v2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 313
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_5

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    return-object v0

    .line 314
    :cond_5
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v0, v2, v1}, Lcom/byd/lite/data/cloud/BydGeekApi;->aesDecrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    return-object v3
.end method

.method public final login(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/data/cloud/BydSession;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p3

    instance-of v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;

    iget v4, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->label:I

    const/high16 v5, -0x80000000

    and-int/2addr v4, v5

    if-eqz v4, :cond_0

    iget v2, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->label:I

    sub-int/2addr v2, v5

    iput v2, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;

    invoke-direct {v3, v0, v2}, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v2, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v4

    .line 152
    iget v5, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->label:I

    const/4 v6, 0x1

    const-string v7, "0"

    const-string v8, ""

    if-eqz v5, :cond_2

    if-ne v5, v6, :cond_1

    iget-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$9:Ljava/lang/Object;

    check-cast v1, Lorg/json/JSONObject;

    iget-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$8:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$7:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    iget-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$6:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$5:Ljava/lang/Object;

    check-cast v1, Lorg/json/JSONObject;

    iget-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$4:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v4, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$3:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v4, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$2:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v4, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$1:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v3, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$0:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object/from16 v19, v8

    goto/16 :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 153
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v5, p2

    .line 154
    invoke-direct {v0, v5}, Lcom/byd/lite/data/cloud/BydGeekApi;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 155
    invoke-direct {v0, v9}, Lcom/byd/lite/data/cloud/BydGeekApi;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 157
    new-instance v11, Lorg/json/JSONObject;

    invoke-direct {v11}, Lorg/json/JSONObject;-><init>()V

    .line 158
    const-string v12, "appInnerVersion"

    iget-object v13, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->innerVersion:Ljava/lang/String;

    invoke-virtual {v11, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 159
    const-string v12, "appVersion"

    iget-object v13, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appVersion:Ljava/lang/String;

    invoke-virtual {v11, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 160
    const-string v12, "bluetoothMac"

    invoke-virtual {v11, v12, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 161
    const-string v12, "city"

    invoke-virtual {v11, v12, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 162
    const-string v12, "configVersion"

    const-string v13, "10000"

    invoke-virtual {v11, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 163
    const-string v12, "deviceType"

    invoke-virtual {v11, v12, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 164
    iget-object v12, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileBrand:Ljava/lang/String;

    iget-object v13, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileModel:Ljava/lang/String;

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    const-string v13, "devicename"

    invoke-virtual {v11, v13, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 165
    iget-object v12, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    const-string v13, "imeiMD5"

    invoke-virtual {v11, v13, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 166
    const-string v12, "isAuto"

    invoke-virtual {v11, v12, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 167
    const-string v14, "latitude"

    invoke-virtual {v11, v14, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 168
    const-string v14, "longitude"

    invoke-virtual {v11, v14, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 169
    const-string v14, "mobileBrand"

    iget-object v15, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileBrand:Ljava/lang/String;

    invoke-virtual {v11, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 170
    const-string v14, "mobileModel"

    iget-object v15, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileModel:Ljava/lang/String;

    invoke-virtual {v11, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 171
    const-string v14, "networkOperator"

    const-string/jumbo v15, "\u65e0"

    invoke-virtual {v11, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 172
    const-string v14, "networkType"

    const-string/jumbo v15, "wifi"

    invoke-virtual {v11, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 173
    const-string v14, "osType"

    const-string v15, "Android"

    invoke-virtual {v11, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 174
    const-string v14, "osVersion"

    const-string v15, "15"

    invoke-virtual {v11, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 175
    const-string v14, "random"

    invoke-direct {v0}, Lcom/byd/lite/data/cloud/BydGeekApi;->random()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v11, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 176
    const-string v14, "softType"

    invoke-virtual {v11, v14, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 177
    const-string v14, "timeStamp"

    invoke-virtual {v11, v14, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 179
    invoke-virtual {v11}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v14

    const-string v15, "toString(...)"

    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v14, v10}, Lcom/byd/lite/data/cloud/BydGeekApi;->aesEncrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    .line 181
    new-instance v15, Ljava/util/LinkedHashMap;

    invoke-direct {v15}, Ljava/util/LinkedHashMap;-><init>()V

    .line 182
    invoke-virtual {v11}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v6

    const-string v5, "keys(...)"

    invoke-static {v6, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 521
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    move-object/from16 v16, v6

    .line 182
    move-object v6, v15

    check-cast v6, Ljava/util/Map;

    move-object/from16 v17, v15

    invoke-virtual {v11, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v15

    invoke-interface {v6, v5, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v6, v16

    move-object/from16 v15, v17

    goto :goto_1

    :cond_3
    move-object/from16 v17, v15

    .line 183
    move-object/from16 v15, v17

    check-cast v15, Ljava/util/Map;

    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    const-string v6, "appChannel"

    invoke-interface {v15, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    const-string v5, "identifier"

    invoke-interface {v15, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v16, v11

    const/16 v18, 0x0

    .line 185
    invoke-static/range {v18 .. v18}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v11

    move-object/from16 v19, v8

    const-string v8, "loginType"

    invoke-interface {v15, v8, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    const-string v11, "reqTimestamp"

    invoke-interface {v15, v11, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v20, v4

    .line 187
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    move-object/from16 v21, v10

    const-string v10, "targetBrand"

    invoke-interface {v15, v10, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    invoke-direct {v0, v15, v9}, Lcom/byd/lite/data/cloud/BydGeekApi;->signString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 190
    new-instance v15, Lorg/json/JSONObject;

    invoke-direct {v15}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v22, v9

    .line 191
    iget-object v9, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    invoke-virtual {v15, v6, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 192
    const-string v6, "encryData"

    invoke-virtual {v15, v6, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 193
    invoke-virtual {v15, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 194
    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    invoke-virtual {v15, v13, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 195
    invoke-virtual {v15, v12, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move/from16 v5, v18

    .line 196
    invoke-virtual {v15, v8, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 197
    invoke-virtual {v15, v11, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 198
    const-string v5, "sign"

    invoke-virtual {v15, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 199
    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    invoke-virtual {v15, v10, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 201
    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$0:Ljava/lang/Object;

    invoke-static/range {p2 .. p2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$1:Ljava/lang/Object;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$2:Ljava/lang/Object;

    invoke-static/range {v22 .. v22}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$3:Ljava/lang/Object;

    move-object/from16 v1, v21

    iput-object v1, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$4:Ljava/lang/Object;

    invoke-static/range {v16 .. v16}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$5:Ljava/lang/Object;

    invoke-static {v14}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$6:Ljava/lang/Object;

    invoke-static/range {v17 .. v17}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$7:Ljava/lang/Object;

    invoke-static {v4}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$8:Ljava/lang/Object;

    invoke-static {v15}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->L$9:Ljava/lang/Object;

    const/4 v2, 0x1

    iput v2, v3, Lcom/byd/lite/data/cloud/BydGeekApi$login$1;->label:I

    const-string v2, "/app/auth/login"

    invoke-direct {v0, v2, v15, v3}, Lcom/byd/lite/data/cloud/BydGeekApi;->postSecure(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v3, v20

    if-ne v2, v3, :cond_4

    return-object v3

    .line 152
    :cond_4
    :goto_2
    check-cast v2, Lorg/json/JSONObject;

    .line 202
    const-string v3, "code"

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    .line 205
    const-string v3, "respondData"

    move-object/from16 v4, v19

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 206
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_6

    .line 207
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v0, v2, v1}, Lcom/byd/lite/data/cloud/BydGeekApi;->aesDecrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v0, "token"

    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-nez v0, :cond_5

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 208
    :cond_5
    new-instance v1, Lcom/byd/lite/data/cloud/BydSession;

    .line 209
    const-string/jumbo v2, "userId"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "optString(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    const-string v4, "superId"

    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    const-string v5, "signToken"

    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    const-string v6, "encryptToken"

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "encryToken"

    invoke-virtual {v0, v7, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    invoke-direct {v1, v2, v4, v5, v0}, Lcom/byd/lite/data/cloud/BydSession;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 206
    :cond_6
    new-instance v0, Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;

    const-string/jumbo v1, "\u767b\u5f55\u54cd\u5e94\u7f3a\u5c11 respondData"

    invoke-direct {v0, v1}, Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 203
    :cond_7
    new-instance v0, Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "message"

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string/jumbo v4, "\u767b\u5f55\u5931\u8d25: code="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, " "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final setVehicleContext(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    const-string v0, "targetBrand"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "vehicleBrand"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    .line 54
    :cond_0
    move-object p1, p2

    check-cast p1, Ljava/lang/CharSequence;

    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    iput-object p2, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleBrand:Ljava/lang/String;

    .line 55
    :cond_1
    iput p3, p0, Lcom/byd/lite/data/cloud/BydGeekApi;->defaultIdentifierType:I

    return-void
.end method

.method public final vehicleList(Lcom/byd/lite/data/cloud/BydSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/byd/lite/data/cloud/BydSession;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lorg/json/JSONArray;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    instance-of v2, v1, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;

    iget v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->label:I

    const/high16 v4, -0x80000000

    and-int/2addr v3, v4

    if-eqz v3, :cond_0

    iget v1, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->label:I

    sub-int/2addr v1, v4

    iput v1, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;

    invoke-direct {v2, v0, v1}, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;-><init>(Lcom/byd/lite/data/cloud/BydGeekApi;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v1, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v3

    .line 217
    iget v4, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->label:I

    const-string v5, ""

    const/4 v6, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v6, :cond_1

    iget-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$8:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    iget-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$7:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$6:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    iget-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$5:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$4:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    iget-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$3:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$2:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$1:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v2, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/byd/lite/data/cloud/BydSession;

    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object/from16 v19, v5

    goto/16 :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 218
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getEncryToken()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/byd/lite/data/cloud/BydGeekApi;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 219
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getSignToken()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v0, v4}, Lcom/byd/lite/data/cloud/BydGeekApi;->md5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 220
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v7

    .line 221
    new-instance v8, Lorg/json/JSONObject;

    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    .line 222
    const-string v9, "appUiName"

    invoke-virtual {v8, v9, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 223
    iget-object v9, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileBrand:Ljava/lang/String;

    iget-object v10, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileModel:Ljava/lang/String;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const-string v10, "deviceName"

    invoke-virtual {v8, v10, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 224
    const-string v9, "deviceType"

    const-string v10, "0"

    invoke-virtual {v8, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 225
    iget-object v9, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    const-string v11, "imeiMD5"

    invoke-virtual {v8, v11, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 226
    const-string v9, "mobileBrand"

    iget-object v12, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileBrand:Ljava/lang/String;

    invoke-virtual {v8, v9, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 227
    const-string v9, "mobileModel"

    iget-object v12, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->mobileModel:Ljava/lang/String;

    invoke-virtual {v8, v9, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 228
    const-string v9, "networkOperator"

    const-string/jumbo v12, "\u65e0"

    invoke-virtual {v8, v9, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 229
    const-string v9, "networkType"

    const-string/jumbo v12, "wifi"

    invoke-virtual {v8, v9, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 230
    const-string v9, "osType"

    const-string v12, "Android"

    invoke-virtual {v8, v9, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 231
    const-string v9, "osVersion"

    const-string v12, "15"

    invoke-virtual {v8, v9, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 232
    const-string v9, "random"

    invoke-direct {v0}, Lcom/byd/lite/data/cloud/BydGeekApi;->random()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v8, v9, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 233
    const-string v9, "softType"

    invoke-virtual {v8, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 234
    const-string v10, "timeStamp"

    invoke-virtual {v8, v10, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 235
    iget-object v10, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->innerVersion:Ljava/lang/String;

    const-string/jumbo v12, "version"

    invoke-virtual {v8, v12, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 237
    invoke-virtual {v8}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v10

    const-string v13, "toString(...)"

    invoke-static {v10, v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v10, v1}, Lcom/byd/lite/data/cloud/BydGeekApi;->aesEncrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 238
    new-instance v13, Ljava/util/LinkedHashMap;

    invoke-direct {v13}, Ljava/util/LinkedHashMap;-><init>()V

    .line 239
    invoke-virtual {v8}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v14

    const-string v15, "keys(...)"

    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 523
    :goto_1
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_3

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/String;

    .line 239
    move-object v6, v13

    check-cast v6, Ljava/util/Map;

    move-object/from16 v16, v13

    invoke-virtual {v8, v15}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v13

    invoke-interface {v6, v15, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v13, v16

    const/4 v6, 0x1

    goto :goto_1

    :cond_3
    move-object/from16 v16, v13

    .line 240
    move-object/from16 v13, v16

    check-cast v13, Ljava/util/Map;

    iget-object v6, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    const-string v14, "appChannel"

    invoke-interface {v13, v14, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 241
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getIdentifier()Ljava/lang/String;

    move-result-object v6

    const-string v15, "identifier"

    invoke-interface {v13, v15, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v17, 0x2

    .line 242
    invoke-static/range {v17 .. v17}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v6

    move-object/from16 v18, v8

    const-string v8, "identifierType"

    invoke-interface {v13, v8, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    iget-object v6, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    invoke-interface {v13, v11, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    const-string v6, "reqTimestamp"

    invoke-interface {v13, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v19, v5

    .line 245
    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    move-object/from16 v20, v3

    const-string v3, "targetBrand"

    invoke-interface {v13, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleBrand:Ljava/lang/String;

    move-object/from16 v21, v1

    const-string/jumbo v1, "vehicleBrand"

    invoke-interface {v13, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    invoke-direct {v0, v13, v4}, Lcom/byd/lite/data/cloud/BydGeekApi;->signString(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 248
    new-instance v13, Lorg/json/JSONObject;

    invoke-direct {v13}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v22, v4

    .line 249
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->appChannel:Ljava/lang/String;

    invoke-virtual {v13, v14, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 250
    const-string v4, "encryData"

    invoke-virtual {v13, v4, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 251
    invoke-virtual/range {p1 .. p1}, Lcom/byd/lite/data/cloud/BydSession;->getIdentifier()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v13, v15, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move/from16 v4, v17

    .line 252
    invoke-virtual {v13, v8, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 253
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->imeiMd5:Ljava/lang/String;

    invoke-virtual {v13, v11, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 254
    const-string v4, "objective"

    sget-object v8, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v13, v4, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 255
    const-string v4, "outModelTypes"

    sget-object v8, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v13, v4, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 256
    invoke-virtual {v13, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 257
    const-string v4, "sign"

    invoke-virtual {v13, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 258
    sget-object v4, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v13, v9, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 259
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->targetBrand:Ljava/lang/String;

    invoke-virtual {v13, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 260
    iget-object v3, v0, Lcom/byd/lite/data/cloud/BydGeekApi;->vehicleBrand:Ljava/lang/String;

    invoke-virtual {v13, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 261
    sget-object v1, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v13, v12, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 263
    invoke-static/range {p1 .. p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$0:Ljava/lang/Object;

    move-object/from16 v1, v21

    iput-object v1, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$1:Ljava/lang/Object;

    invoke-static/range {v22 .. v22}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$2:Ljava/lang/Object;

    invoke-static {v7}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$3:Ljava/lang/Object;

    invoke-static/range {v18 .. v18}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$4:Ljava/lang/Object;

    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$5:Ljava/lang/Object;

    invoke-static/range {v16 .. v16}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$6:Ljava/lang/Object;

    invoke-static {v5}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$7:Ljava/lang/Object;

    invoke-static {v13}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->L$8:Ljava/lang/Object;

    const/4 v3, 0x1

    iput v3, v2, Lcom/byd/lite/data/cloud/BydGeekApi$vehicleList$1;->label:I

    const-string v3, "/app/auth/getAllListByUserId"

    invoke-direct {v0, v3, v13, v2}, Lcom/byd/lite/data/cloud/BydGeekApi;->postSecure(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v3, v20

    if-ne v2, v3, :cond_4

    return-object v3

    :cond_4
    move-object v3, v1

    move-object v1, v2

    .line 217
    :goto_2
    check-cast v1, Lorg/json/JSONObject;

    .line 264
    const-string v2, "respondData"

    move-object/from16 v4, v19

    invoke-virtual {v1, v2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 265
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v2, v1

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_5

    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    return-object v0

    .line 266
    :cond_5
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v0, v1, v3}, Lcom/byd/lite/data/cloud/BydGeekApi;->aesDecrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v0, "diLinkAutoInfoList"

    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    if-nez v0, :cond_6

    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    :cond_6
    return-object v0
.end method
