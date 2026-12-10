.class final Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "BydGeekApi.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/byd/lite/data/cloud/BydGeekApi;->postSecure(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/CoroutineScope;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lorg/json/JSONObject;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBydGeekApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BydGeekApi.kt\ncom/byd/lite/data/cloud/BydGeekApi$postSecure$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,519:1\n1#2:520\n221#3:521\n222#3:524\n2199#4,2:522\n*S KotlinDebug\n*F\n+ 1 BydGeekApi.kt\ncom/byd/lite/data/cloud/BydGeekApi$postSecure$2\n*L\n119#1:521\n119#1:524\n121#1:522,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "Lorg/json/JSONObject;",
        "Lkotlinx/coroutines/CoroutineScope;"
    }
    k = 0x3
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x530
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.byd.lite.data.cloud.BydGeekApi$postSecure$2"
    f = "BydGeekApi.kt"
    i = {}
    l = {}
    m = "invokeSuspend"
    n = {}
    nl = {}
    s = {}
    v = 0x2
.end annotation


# instance fields
.field final synthetic $body:Lorg/json/JSONObject;

.field final synthetic $path:Ljava/lang/String;

.field label:I

.field final synthetic this$0:Lcom/byd/lite/data/cloud/BydGeekApi;


# direct methods
.method public static synthetic $r8$lambda$X6ziBHUpyPUL-cvf0BtLIDA1Khc(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;
    .locals 0

    invoke-static {p0}, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->invokeSuspend$lambda$0$0(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method

.method constructor <init>(Lorg/json/JSONObject;Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Lcom/byd/lite/data/cloud/BydGeekApi;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    iput-object p2, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iput-object p3, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$path:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method private static final invokeSuspend$lambda$0$0(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;
    .locals 2

    .line 114
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    check-cast p0, Ljava/lang/CharSequence;

    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    new-instance p1, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;

    iget-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    iget-object v1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object p0, p0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$path:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p0, p2}, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;-><init>(Lorg/json/JSONObject;Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    check-cast p1, Lkotlin/coroutines/Continuation;

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/CoroutineScope;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    const-string v1, "substring(...)"

    const-string v2, " "

    const-string v3, "HTTP "

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    .line 89
    iget v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->label:I

    if-nez v4, :cond_b

    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 90
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    const-string v5, "ostype"

    const-string v6, "and"

    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 91
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    invoke-static {v5}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$getImei$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "imei"

    invoke-virtual {v4, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 92
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    const-string v5, "mac"

    const-string v6, "00:00:00:00:00:00"

    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 93
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    invoke-static {v5}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$getMobileModel$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "model"

    invoke-virtual {v4, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 94
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    const-string v5, "sdk"

    const-string v6, "35"

    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 95
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v5

    const-string v6, "serviceTime"

    invoke-virtual {v4, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 96
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    invoke-static {v5}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$getMobileBrand$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "mod"

    invoke-virtual {v4, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 97
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    invoke-virtual {v4}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v7, "toString(...)"

    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v5, v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$sha256Hex(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "checkcode"

    invoke-virtual {v4, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 99
    sget-object v4, Lcom/byd/lite/data/cloud/Wbsk;->INSTANCE:Lcom/byd/lite/data/cloud/Wbsk;

    iget-object v5, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$body:Lorg/json/JSONObject;

    invoke-virtual {v5}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v5}, Lcom/byd/lite/data/cloud/Wbsk;->encryptEnvelope(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 100
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    const-string v6, "request"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v4

    invoke-virtual {v4}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    new-instance v5, Ljava/net/URL;

    iget-object v6, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    invoke-static {v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$getConfig$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Lcom/byd/lite/data/cloud/CloudConfig;

    move-result-object v6

    invoke-virtual {v6}, Lcom/byd/lite/data/cloud/CloudConfig;->getBaseUrl()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x1

    new-array v8, v7, [C

    const/16 v9, 0x2f

    const/4 v10, 0x0

    aput-char v9, v8, v10

    invoke-static {v6, v8}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v6

    iget-object v8, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$path:Ljava/lang/String;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v6}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v5

    const-string v6, "null cannot be cast to non-null type java.net.HttpURLConnection"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/net/HttpURLConnection;

    iget-object v6, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    .line 103
    const-string v8, "POST"

    invoke-virtual {v5, v8}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const/16 v8, 0x2710

    .line 104
    invoke-virtual {v5, v8}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    const/16 v8, 0x3a98

    .line 105
    invoke-virtual {v5, v8}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 106
    invoke-virtual {v5, v7}, Ljava/net/HttpURLConnection;->setDoOutput(Z)V

    .line 107
    const-string v8, "accept-encoding"

    const-string v9, "identity"

    invoke-virtual {v5, v8, v9}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    const-string v8, "content-type"

    const-string v9, "application/json; charset=UTF-8"

    invoke-virtual {v5, v8, v9}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    const-string/jumbo v8, "user-agent"

    const-string v9, "okhttp/4.12.0"

    invoke-virtual {v5, v8, v9}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    const-string/jumbo v8, "version"

    invoke-static {v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$getInnerVersion$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    const-string v8, "platform"

    const-string v9, "ANDROID"

    invoke-virtual {v5, v8, v9}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    const-string v8, "BrandFlag"

    invoke-static {v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$brandFlag(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    invoke-static {v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$getCookies$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/util/LinkedHashMap;

    move-result-object v8

    check-cast v8, Ljava/util/Map;

    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_0

    .line 114
    invoke-static {v6}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$getCookies$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/util/LinkedHashMap;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v6

    const-string v8, "<get-entries>(...)"

    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v11, v6

    check-cast v11, Ljava/lang/Iterable;

    const-string v6, "; "

    move-object v12, v6

    check-cast v12, Ljava/lang/CharSequence;

    new-instance v17, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2$$ExternalSyntheticLambda0;

    invoke-direct/range {v17 .. v17}, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2$$ExternalSyntheticLambda0;-><init>()V

    const/16 v18, 0x1e

    const/16 v19, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v11 .. v19}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    const-string v8, "cookie"

    invoke-virtual {v5, v8, v6}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    :cond_0
    :try_start_0
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v6

    check-cast v6, Ljava/io/Closeable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    :try_start_1
    move-object v8, v6

    check-cast v8, Ljava/io/OutputStream;

    sget-object v9, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v4, v9}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v4

    const-string v9, "getBytes(...)"

    invoke-static {v4, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v4}, Ljava/io/OutputStream;->write([B)V

    sget-object v4, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    const/4 v4, 0x0

    :try_start_2
    invoke-static {v6, v4}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 119
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getHeaderFields()Ljava/util/Map;

    move-result-object v6

    const/4 v8, 0x2

    if-eqz v6, :cond_3

    iget-object v9, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->this$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    .line 521
    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_3

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Map$Entry;

    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/List;

    if-eqz v12, :cond_1

    .line 120
    const-string v13, "Set-Cookie"

    invoke-static {v12, v13, v7}, Lkotlin/text/StringsKt;->equals(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v12

    if-eqz v12, :cond_1

    .line 121
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast v11, Ljava/lang/Iterable;

    .line 522
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_2
    :goto_0
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_1

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    .line 122
    invoke-static {v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const/16 v13, 0x3b

    invoke-static {v12, v13, v4, v8, v4}, Lkotlin/text/StringsKt;->substringBefore$default(Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    .line 123
    move-object v13, v12

    check-cast v13, Ljava/lang/CharSequence;

    const/16 v17, 0x6

    const/16 v18, 0x0

    const/16 v14, 0x3d

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v13 .. v18}, Lkotlin/text/StringsKt;->indexOf$default(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    move-result v13

    if-lez v13, :cond_2

    .line 124
    invoke-static {v9}, Lcom/byd/lite/data/cloud/BydGeekApi;->access$getCookies$p(Lcom/byd/lite/data/cloud/BydGeekApi;)Ljava/util/LinkedHashMap;

    move-result-object v14

    check-cast v14, Ljava/util/Map;

    invoke-virtual {v12, v10, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v15

    invoke-static {v15, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    add-int/lit8 v13, v13, 0x1

    invoke-virtual {v12, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v14, v15, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 128
    :cond_3
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v1

    const/16 v6, 0x12c

    const/16 v7, 0xc8

    if-gt v7, v1, :cond_4

    if-ge v1, v6, :cond_4

    .line 129
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v9

    goto :goto_1

    :cond_4
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    move-result-object v9

    :goto_1
    if-eqz v9, :cond_6

    .line 130
    sget-object v11, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    new-instance v12, Ljava/io/InputStreamReader;

    invoke-direct {v12, v9, v11}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    check-cast v12, Ljava/io/Reader;

    instance-of v9, v12, Ljava/io/BufferedReader;

    if-eqz v9, :cond_5

    check-cast v12, Ljava/io/BufferedReader;

    goto :goto_2

    :cond_5
    new-instance v9, Ljava/io/BufferedReader;

    const/16 v11, 0x2000

    invoke-direct {v9, v12, v11}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    move-object v12, v9

    .line 129
    :goto_2
    check-cast v12, Ljava/io/Closeable;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 130
    :try_start_3
    move-object v9, v12

    check-cast v9, Ljava/io/BufferedReader;

    check-cast v9, Ljava/io/Reader;

    invoke-static {v9}, Lkotlin/io/TextStreamsKt;->readText(Ljava/io/Reader;)Ljava/lang/String;

    move-result-object v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-static {v12, v4}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object v1, v0

    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :catchall_1
    move-exception v0

    :try_start_6
    invoke-static {v12, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    :cond_6
    move-object v9, v4

    :goto_3
    const-string v11, ""

    if-nez v9, :cond_7

    move-object v9, v11

    .line 131
    :cond_7
    const-string v12, " -> "

    const-string v13, "BYDLite"

    if-gt v7, v1, :cond_a

    if-ge v1, v6, :cond_a

    .line 135
    :try_start_7
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 136
    const-string v2, "response"

    invoke-virtual {v1, v2, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 137
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v2, v1

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_9

    .line 138
    new-instance v2, Lorg/json/JSONObject;

    sget-object v3, Lcom/byd/lite/data/cloud/Wbsk;->INSTANCE:Lcom/byd/lite/data/cloud/Wbsk;

    invoke-virtual {v3, v1}, Lcom/byd/lite/data/cloud/Wbsk;->decryptEnvelope(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 139
    iget-object v1, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$path:Ljava/lang/String;

    check-cast v1, Ljava/lang/CharSequence;

    const-string v3, "/control/"

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v1, v3, v10, v8, v4}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    iget-object v0, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$path:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "resp "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v13, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 142
    :cond_8
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object v2

    .line 137
    :cond_9
    :try_start_8
    new-instance v0, Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;

    const-string/jumbo v1, "\u54cd\u5e94\u7f3a\u5c11 response \u5b57\u6bb5"

    invoke-direct {v0, v1}, Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 132
    :cond_a
    iget-object v4, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$path:Ljava/lang/String;

    const/16 v6, 0x190

    invoke-static {v9, v6}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v6

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v13, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 133
    new-instance v4, Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;

    iget-object v0, v0, Lcom/byd/lite/data/cloud/BydGeekApi$postSecure$2;->$path:Ljava/lang/String;

    invoke-static {v9, v7}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0}, Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;-><init>(Ljava/lang/String;)V

    throw v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    :catchall_2
    move-exception v0

    move-object v1, v0

    .line 118
    :try_start_9
    throw v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    :catchall_3
    move-exception v0

    :try_start_a
    invoke-static {v6, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    :catchall_4
    move-exception v0

    .line 142
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    throw v0

    .line 89
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
