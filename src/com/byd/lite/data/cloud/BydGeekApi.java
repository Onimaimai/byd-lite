package com.byd.lite.data.cloud;

import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.ComposerKt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BydGeekApi.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 S2\u00020\u0001:\u0002RSB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0013J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J\b\u0010\u001c\u001a\u00020\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J&\u0010\u001e\u001a\u00020\u00072\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010 2\u0006\u0010!\u001a\u00020\u0007H\u0002J\u0012\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0002J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0018\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002J\u001e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020*H\u0082@¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\u0007H\u0002J\u001e\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u00103J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u000200H\u0086@¢\u0006\u0002\u00107J(\u00108\u001a\u00020*2\u0006\u00106\u001a\u0002002\u0006\u00109\u001a\u00020\u00072\b\b\u0002\u0010:\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010;JI\u0010<\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00072\u0006\u00106\u001a\u0002002\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00132\u0019\b\u0002\u0010=\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00150>¢\u0006\u0002\b?H\u0082@¢\u0006\u0002\u0010@J:\u0010A\u001a\u00020*2\u0006\u00109\u001a\u00020\u00072\u0006\u00106\u001a\u0002002\u0006\u0010:\u001a\u00020\u00132\b\b\u0002\u0010B\u001a\u00020C2\b\b\u0002\u0010D\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010EJ\u0010\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020*H\u0002J&\u0010I\u001a\u00020*2\u0006\u00109\u001a\u00020\u00072\u0006\u00106\u001a\u0002002\u0006\u0010:\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010JJ&\u0010K\u001a\u00020*2\u0006\u00109\u001a\u00020\u00072\u0006\u00106\u001a\u0002002\u0006\u0010:\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010JJP\u0010L\u001a\u00020*2\u0006\u00106\u001a\u0002002\u0006\u00109\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\u00072\n\b\u0002\u0010N\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010O\u001a\u00020\u00072\b\b\u0002\u0010P\u001a\u00020\u00072\b\b\u0002\u0010:\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010QR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0018j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\bU\u0012\b\bV\u0012\u0004\b\u0003\u0010\u0000¨\u0006T"}, d2 = {"Lcom/byd/lite/data/cloud/BydGeekApi;", "", "config", "Lcom/byd/lite/data/cloud/CloudConfig;", "<init>", "(Lcom/byd/lite/data/cloud/CloudConfig;)V", "appChannel", "", "innerVersion", "appVersion", "imei", "imeiMd5", "mobileBrand", "mobileModel", "osType", "osVersion", "targetBrand", "vehicleBrand", "defaultIdentifierType", "", "setVehicleContext", "", "identifierType", "cookies", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "md5", "s", "random", "sha256Hex", "signString", "map", "", "signKey", "jsString", "v", "aesEncrypt", "plain", "keyHex", "aesDecrypt", "cipherHex", "postSecure", "Lorg/json/JSONObject;", "path", "body", "(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "brandFlag", "login", "Lcom/byd/lite/data/cloud/BydSession;", HintConstants.AUTOFILL_HINT_USERNAME, HintConstants.AUTOFILL_HINT_PASSWORD, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "vehicleList", "Lorg/json/JSONArray;", "session", "(Lcom/byd/lite/data/cloud/BydSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStatus", "vin", "idType", "(Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postInner", "extra", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRealtime", "pollMs", "", "attempts", "(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;IJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFresh", "", "o", "getGps", "(Ljava/lang/String;Lcom/byd/lite/data/cloud/BydSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFullStatus", "control", "commandType", "controlParamsMap", "commandPwd", "autoType", "(Lcom/byd/lite/data/cloud/BydSession;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ApiException", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BydGeekApi {
    private final String appChannel;
    private final String appVersion;
    private final CloudConfig config;
    private final LinkedHashMap<String, String> cookies;
    private int defaultIdentifierType;
    private final String imei;
    private final String imeiMd5;
    private final String innerVersion;
    private final String mobileBrand;
    private final String mobileModel;
    private final String osType;
    private final String osVersion;
    private String targetBrand;
    private String vehicleBrand;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.BydGeekApi$getRealtime$1, reason: invalid class name */
    /* JADX INFO: compiled from: BydGeekApi.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.cloud.BydGeekApi", f = "BydGeekApi.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {385, 391, 394}, m = "getRealtime", n = {"vin", "session", "data", "idType", "pollMs", "attempts", "vin", "session", "data", "serial", "idType", "pollMs", "attempts", "i", "vin", "session", "data", "serial", "$this$getRealtime_u24lambda_u242", "current", "idType", "pollMs", "attempts", "i"}, nl = {388, 392, 398}, s = {"L$0", "L$1", "L$2", "I$0", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "J$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BydGeekApi.this.getRealtime(null, null, 0, 0L, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.BydGeekApi$getStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BydGeekApi.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.cloud.BydGeekApi", f = "BydGeekApi.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {311}, m = "getStatus", n = {"session", "vin", "encKey", "signKey", "ts", "inner", "encryData", "s", "sign", "body", "idType"}, nl = {312}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0"}, v = 2)
    static final class C03341 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C03341(Continuation<? super C03341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BydGeekApi.this.getStatus(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.BydGeekApi$login$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BydGeekApi.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.cloud.BydGeekApi", f = "BydGeekApi.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {ComposerKt.providerKey}, m = "login", n = {HintConstants.AUTOFILL_HINT_USERNAME, HintConstants.AUTOFILL_HINT_PASSWORD, "ts", "pwdMd5", "innerKey", "inner", "encryData", "signMap", "sign", "body"}, nl = {ComposerKt.compositionLocalMapKey}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"}, v = 2)
    static final class C03351 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C03351(Continuation<? super C03351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BydGeekApi.this.login(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.BydGeekApi$postInner$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BydGeekApi.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.cloud.BydGeekApi", f = "BydGeekApi.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {371}, m = "postInner", n = {"path", "session", "vin", "extra", "encKey", "signKey", "ts", "inner", "encryData", "s", "sign", "body", "idType"}, nl = {372}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0"}, v = 2)
    static final class C03361 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C03361(Continuation<? super C03361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BydGeekApi.this.postInner(null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.BydGeekApi$vehicleList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BydGeekApi.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.cloud.BydGeekApi", f = "BydGeekApi.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {263}, m = "vehicleList", n = {"session", "encKey", "signKey", "ts", "inner", "encryData", "s", "sign", "body"}, nl = {264}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"}, v = 2)
    static final class C03381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C03381(Continuation<? super C03381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BydGeekApi.this.vehicleList(null, this);
        }
    }

    public BydGeekApi(CloudConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        String appChannel = config.getAppChannel();
        this.appChannel = StringsKt.isBlank(appChannel) ? "99" : appChannel;
        String innerVersion = config.getInnerVersion();
        this.innerVersion = StringsKt.isBlank(innerVersion) ? "502" : innerVersion;
        String appVersion = config.getAppVersion();
        this.appVersion = StringsKt.isBlank(appVersion) ? "9.10.2" : appVersion;
        String imei = config.getImei();
        this.imei = StringsKt.isBlank(imei) ? "BANGCLE01234" : imei;
        this.imeiMd5 = config.getImeiMd5();
        String mobileBrand = config.getMobileBrand();
        this.mobileBrand = StringsKt.isBlank(mobileBrand) ? "HUAWEI" : mobileBrand;
        String mobileModel = config.getMobileModel();
        this.mobileModel = StringsKt.isBlank(mobileModel) ? "Mate 70" : mobileModel;
        String osType = config.getOsType();
        this.osType = StringsKt.isBlank(osType) ? "Android" : osType;
        String osVersion = config.getOsVersion();
        this.osVersion = StringsKt.isBlank(osVersion) ? "15" : osVersion;
        String targetBrand = config.getTargetBrand();
        this.targetBrand = StringsKt.isBlank(targetBrand) ? "1" : targetBrand;
        String vehicleBrand = config.getVehicleBrand();
        this.vehicleBrand = StringsKt.isBlank(vehicleBrand) ? this.targetBrand : vehicleBrand;
        this.defaultIdentifierType = config.getIdentifierType();
        this.cookies = new LinkedHashMap<>();
    }

    /* JADX INFO: compiled from: BydGeekApi.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006Ê\u0001\f\b\b\u0012\b\b\t\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0007"}, d2 = {"Lcom/byd/lite/data/cloud/BydGeekApi$ApiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ApiException extends Exception {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApiException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public final void setVehicleContext(String targetBrand, String vehicleBrand, int identifierType) {
        Intrinsics.checkNotNullParameter(targetBrand, "targetBrand");
        Intrinsics.checkNotNullParameter(vehicleBrand, "vehicleBrand");
        if (!StringsKt.isBlank(targetBrand)) {
            this.targetBrand = targetBrand;
        }
        if (!StringsKt.isBlank(vehicleBrand)) {
            this.vehicleBrand = vehicleBrand;
        }
        this.defaultIdentifierType = identifierType;
    }

    private final String md5(String s) {
        String upperCase = BydCloudCrypto.INSTANCE.md5Hex(s).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    private final String random() {
        BydCloudCrypto bydCloudCrypto = BydCloudCrypto.INSTANCE;
        byte[] bArr = new byte[16];
        for (int i = 0; i < 16; i++) {
            bArr[i] = (byte) ThreadLocalRandom.current().nextInt(256);
        }
        String upperCase = bydCloudCrypto.bytesToHex(bArr).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String sha256Hex(String s) throws NoSuchAlgorithmException {
        BydCloudCrypto bydCloudCrypto = BydCloudCrypto.INSTANCE;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = s.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bydCloudCrypto.bytesToHex(bArrDigest);
    }

    private final String signString(final Map<String, ? extends Object> map, String signKey) {
        return BydCloudCrypto.INSTANCE.sha1Mixed(CollectionsKt.joinToString$default(CollectionsKt.sorted(map.keySet()), "&", null, null, 0, null, new Function1() { // from class: com.byd.lite.data.cloud.BydGeekApi$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BydGeekApi.signString$lambda$0(this.f$0, map, (String) obj);
            }
        }, 30, null) + "&password=" + signKey);
    }

    static final CharSequence signString$lambda$0(BydGeekApi bydGeekApi, Map map, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it + "=" + bydGeekApi.jsString(map.get(it));
    }

    private final String jsString(Object v) {
        if (v == null || Intrinsics.areEqual(v, JSONObject.NULL)) {
            return "null";
        }
        if (v instanceof String) {
            return (String) v;
        }
        if (v instanceof Boolean) {
            return String.valueOf(((Boolean) v).booleanValue());
        }
        if (!(v instanceof Double)) {
            return v instanceof Number ? ((Number) v).toString() : v.toString();
        }
        Double d = (Double) v;
        Number number = (Number) v;
        return Intrinsics.areEqual(d, (double) ((long) number.doubleValue())) ? String.valueOf((long) number.doubleValue()) : String.valueOf(number.doubleValue());
    }

    private final String aesEncrypt(String plain, String keyHex) {
        String upperCase = BydCloudCrypto.INSTANCE.aesEncryptHex(keyHex, plain).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    private final String aesDecrypt(String cipherHex, String keyHex) {
        return BydCloudCrypto.INSTANCE.aesDecryptHex(keyHex, cipherHex);
    }

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.BydGeekApi$postSecure$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BydGeekApi.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.byd.lite.data.cloud.BydGeekApi$postSecure$2", f = "BydGeekApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C03372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ JSONObject $body;
        final /* synthetic */ String $path;
        int label;
        final /* synthetic */ BydGeekApi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03372(JSONObject jSONObject, BydGeekApi bydGeekApi, String str, Continuation<? super C03372> continuation) {
            super(2, continuation);
            this.$body = jSONObject;
            this.this$0 = bydGeekApi;
            this.$path = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03372(this.$body, this.this$0, this.$path, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return ((C03372) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException, IOException {
            String text;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$body.put("ostype", "and");
            this.$body.put("imei", this.this$0.imei);
            this.$body.put("mac", "00:00:00:00:00:00");
            this.$body.put("model", this.this$0.mobileModel);
            this.$body.put("sdk", "35");
            this.$body.put("serviceTime", String.valueOf(System.currentTimeMillis()));
            this.$body.put("mod", this.this$0.mobileBrand);
            JSONObject jSONObject = this.$body;
            BydGeekApi bydGeekApi = this.this$0;
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            jSONObject.put("checkcode", bydGeekApi.sha256Hex(string));
            Wbsk wbsk = Wbsk.INSTANCE;
            String string2 = this.$body.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            String string3 = new JSONObject().put("request", wbsk.encryptEnvelope(string2)).toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            URLConnection uRLConnectionOpenConnection = new URL(StringsKt.trimEnd(this.this$0.config.getBaseUrl(), '/') + this.$path).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            BydGeekApi bydGeekApi2 = this.this$0;
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(15000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("accept-encoding", "identity");
            httpURLConnection.setRequestProperty("content-type", "application/json; charset=UTF-8");
            httpURLConnection.setRequestProperty("user-agent", "okhttp/4.12.0");
            httpURLConnection.setRequestProperty("version", bydGeekApi2.innerVersion);
            httpURLConnection.setRequestProperty("platform", "ANDROID");
            httpURLConnection.setRequestProperty("BrandFlag", bydGeekApi2.brandFlag());
            if (!bydGeekApi2.cookies.isEmpty()) {
                Set setEntrySet = bydGeekApi2.cookies.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                httpURLConnection.setRequestProperty("cookie", CollectionsKt.joinToString$default(setEntrySet, "; ", null, null, 0, null, new Function1() { // from class: com.byd.lite.data.cloud.BydGeekApi$postSecure$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BydGeekApi.C03372.invokeSuspend$lambda$0$0((Map.Entry) obj2);
                    }
                }, 30, null));
            }
            try {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    byte[] bytes = string3.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    outputStream.write(bytes);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    if (headerFields != null) {
                        BydGeekApi bydGeekApi3 = this.this$0;
                        for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                            String key = entry.getKey();
                            List<String> value = entry.getValue();
                            if (key != null && StringsKt.equals(key, "Set-Cookie", true)) {
                                Intrinsics.checkNotNull(value);
                                for (String str : value) {
                                    Intrinsics.checkNotNull(str);
                                    String strSubstringBefore$default = StringsKt.substringBefore$default(str, ';', (String) null, 2, (Object) null);
                                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strSubstringBefore$default, '=', 0, false, 6, (Object) null);
                                    if (iIndexOf$default > 0) {
                                        LinkedHashMap linkedHashMap = bydGeekApi3.cookies;
                                        String strSubstring = strSubstringBefore$default.substring(0, iIndexOf$default);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        String strSubstring2 = strSubstringBefore$default.substring(iIndexOf$default + 1);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                        linkedHashMap.put(strSubstring, strSubstring2);
                                    }
                                }
                            }
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                    if (errorStream != null) {
                        Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
                        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                        try {
                            text = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th2;
                            }
                        }
                    } else {
                        text = null;
                    }
                    if (text == null) {
                        text = "";
                    }
                    if (200 > responseCode || responseCode >= 300) {
                        Log.w("BYDLite", "HTTP " + responseCode + " " + this.$path + " -> " + StringsKt.take(text, 400));
                        throw new ApiException("HTTP " + responseCode + " " + this.$path + ": " + StringsKt.take(text, ComposerKt.invocationKey));
                    }
                    String strOptString = new JSONObject(text).optString("response", "");
                    Intrinsics.checkNotNull(strOptString);
                    if (StringsKt.isBlank(strOptString)) {
                        throw new ApiException("响应缺少 response 字段");
                    }
                    JSONObject jSONObject2 = new JSONObject(Wbsk.INSTANCE.decryptEnvelope(strOptString));
                    if (StringsKt.contains$default((CharSequence) this.$path, (CharSequence) "/control/", false, 2, (Object) null)) {
                        Log.w("BYDLite", "resp " + this.$path + " -> " + jSONObject2);
                    }
                    httpURLConnection.disconnect();
                    return jSONObject2;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(outputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                httpURLConnection.disconnect();
                throw th5;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$0$0(Map.Entry entry) {
            return entry.getKey() + "=" + entry.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object postSecure(String str, JSONObject jSONObject, Continuation<? super JSONObject> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C03372(jSONObject, this, str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String brandFlag() {
        String str = this.targetBrand;
        switch (str.hashCode()) {
            case 49:
                str.equals("1");
                return "dynasty";
            case 50:
                return !str.equals("2") ? "dynasty" : "sea";
            case 51:
                return !str.equals("3") ? "dynasty" : "denza";
            case 52:
                return !str.equals("4") ? "dynasty" : "yangwang";
            case 53:
                return !str.equals("5") ? "dynasty" : "fangchengbao";
            default:
                return "dynasty";
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object login(String str, String str2, Continuation<? super BydSession> continuation) throws JSONException, ApiException {
        C03351 c03351;
        String str3;
        if (continuation instanceof C03351) {
            c03351 = (C03351) continuation;
            if ((c03351.label & Integer.MIN_VALUE) != 0) {
                c03351.label -= Integer.MIN_VALUE;
            } else {
                c03351 = new C03351(continuation);
            }
        } else {
            c03351 = new C03351(continuation);
        }
        Object objPostSecure = c03351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03351.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPostSecure);
            Object objValueOf = String.valueOf(System.currentTimeMillis());
            String strMd5 = md5(str2);
            String strMd6 = md5(strMd5);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appInnerVersion", this.innerVersion);
            jSONObject.put("appVersion", this.appVersion);
            jSONObject.put("bluetoothMac", "");
            jSONObject.put("city", "");
            jSONObject.put("configVersion", "10000");
            jSONObject.put("deviceType", "0");
            jSONObject.put("devicename", this.mobileBrand + this.mobileModel);
            jSONObject.put("imeiMD5", this.imeiMd5);
            jSONObject.put("isAuto", "0");
            jSONObject.put("latitude", "");
            jSONObject.put("longitude", "");
            jSONObject.put("mobileBrand", this.mobileBrand);
            jSONObject.put("mobileModel", this.mobileModel);
            jSONObject.put("networkOperator", "无");
            jSONObject.put("networkType", "wifi");
            jSONObject.put("osType", "Android");
            jSONObject.put("osVersion", "15");
            jSONObject.put("random", random());
            jSONObject.put("softType", "0");
            jSONObject.put("timeStamp", objValueOf);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strAesEncrypt = aesEncrypt(string, strMd6);
            Map<String, ? extends Object> linkedHashMap = new LinkedHashMap<>();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.get(next));
                itKeys = itKeys;
                linkedHashMap = linkedHashMap;
            }
            Map<String, ? extends Object> map = linkedHashMap;
            Map<String, ? extends Object> map2 = map;
            map2.put("appChannel", this.appChannel);
            map2.put("identifier", str);
            map2.put("loginType", Boxing.boxInt(0));
            map2.put("reqTimestamp", objValueOf);
            map2.put("targetBrand", this.targetBrand);
            String strSignString = signString(map2, strMd5);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appChannel", this.appChannel);
            jSONObject2.put("encryData", strAesEncrypt);
            jSONObject2.put("identifier", str);
            jSONObject2.put("imeiMD5", this.imeiMd5);
            jSONObject2.put("isAuto", "0");
            jSONObject2.put("loginType", 0);
            jSONObject2.put("reqTimestamp", objValueOf);
            jSONObject2.put("sign", strSignString);
            jSONObject2.put("targetBrand", this.targetBrand);
            c03351.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c03351.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c03351.L$2 = SpillingKt.nullOutSpilledVariable(objValueOf);
            c03351.L$3 = SpillingKt.nullOutSpilledVariable(strMd5);
            str3 = strMd6;
            c03351.L$4 = str3;
            c03351.L$5 = SpillingKt.nullOutSpilledVariable(jSONObject);
            c03351.L$6 = SpillingKt.nullOutSpilledVariable(strAesEncrypt);
            c03351.L$7 = SpillingKt.nullOutSpilledVariable(map);
            c03351.L$8 = SpillingKt.nullOutSpilledVariable(strSignString);
            c03351.L$9 = SpillingKt.nullOutSpilledVariable(jSONObject2);
            c03351.label = 1;
            objPostSecure = postSecure("/app/auth/login", jSONObject2, c03351);
            if (objPostSecure == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c03351.L$4;
            ResultKt.throwOnFailure(objPostSecure);
        }
        JSONObject jSONObject3 = (JSONObject) objPostSecure;
        if (!Intrinsics.areEqual(jSONObject3.optString("code"), "0")) {
            throw new ApiException("登录失败: code=" + jSONObject3.optString("code") + " " + jSONObject3.optString("message"));
        }
        String strOptString = jSONObject3.optString("respondData", "");
        Intrinsics.checkNotNull(strOptString);
        if (StringsKt.isBlank(strOptString)) {
            throw new ApiException("登录响应缺少 respondData");
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(aesDecrypt(strOptString, str3)).optJSONObject("token");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        String strOptString2 = jSONObjectOptJSONObject.optString("userId");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = jSONObjectOptJSONObject.optString("superId");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strOptString4 = jSONObjectOptJSONObject.optString("signToken");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String strOptString5 = jSONObjectOptJSONObject.optString("encryToken", jSONObjectOptJSONObject.optString("encryptToken"));
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        return new BydSession(strOptString2, strOptString3, strOptString4, strOptString5);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object vehicleList(BydSession bydSession, Continuation<? super JSONArray> continuation) throws JSONException {
        C03381 c03381;
        String str;
        JSONArray jSONArrayOptJSONArray;
        if (continuation instanceof C03381) {
            c03381 = (C03381) continuation;
            if ((c03381.label & Integer.MIN_VALUE) != 0) {
                c03381.label -= Integer.MIN_VALUE;
            } else {
                c03381 = new C03381(continuation);
            }
        } else {
            c03381 = new C03381(continuation);
        }
        Object obj = c03381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03381.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strMd5 = md5(bydSession.getEncryToken());
            String strMd6 = md5(bydSession.getSignToken());
            Object objValueOf = String.valueOf(System.currentTimeMillis());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appUiName", "");
            jSONObject.put("deviceName", this.mobileBrand + this.mobileModel);
            jSONObject.put("deviceType", "0");
            jSONObject.put("imeiMD5", this.imeiMd5);
            jSONObject.put("mobileBrand", this.mobileBrand);
            jSONObject.put("mobileModel", this.mobileModel);
            jSONObject.put("networkOperator", "无");
            jSONObject.put("networkType", "wifi");
            jSONObject.put("osType", "Android");
            jSONObject.put("osVersion", "15");
            jSONObject.put("random", random());
            jSONObject.put("softType", "0");
            jSONObject.put("timeStamp", objValueOf);
            jSONObject.put("version", this.innerVersion);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strAesEncrypt = aesEncrypt(string, strMd5);
            Map<String, ? extends Object> linkedHashMap = new LinkedHashMap<>();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.get(next));
                linkedHashMap = linkedHashMap;
            }
            Map<String, ? extends Object> map = linkedHashMap;
            Map<String, ? extends Object> map2 = map;
            map2.put("appChannel", this.appChannel);
            map2.put("identifier", bydSession.getIdentifier());
            map2.put("identifierType", Boxing.boxInt(2));
            map2.put("imeiMD5", this.imeiMd5);
            map2.put("reqTimestamp", objValueOf);
            map2.put("targetBrand", this.targetBrand);
            map2.put("vehicleBrand", this.vehicleBrand);
            String strSignString = signString(map2, strMd6);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appChannel", this.appChannel);
            jSONObject2.put("encryData", strAesEncrypt);
            jSONObject2.put("identifier", bydSession.getIdentifier());
            jSONObject2.put("identifierType", 2);
            jSONObject2.put("imeiMD5", this.imeiMd5);
            jSONObject2.put("objective", JSONObject.NULL);
            jSONObject2.put("outModelTypes", JSONObject.NULL);
            jSONObject2.put("reqTimestamp", objValueOf);
            jSONObject2.put("sign", strSignString);
            jSONObject2.put("softType", JSONObject.NULL);
            jSONObject2.put("targetBrand", this.targetBrand);
            jSONObject2.put("vehicleBrand", this.vehicleBrand);
            jSONObject2.put("version", JSONObject.NULL);
            c03381.L$0 = SpillingKt.nullOutSpilledVariable(bydSession);
            c03381.L$1 = strMd5;
            c03381.L$2 = SpillingKt.nullOutSpilledVariable(strMd6);
            c03381.L$3 = SpillingKt.nullOutSpilledVariable(objValueOf);
            c03381.L$4 = SpillingKt.nullOutSpilledVariable(jSONObject);
            c03381.L$5 = SpillingKt.nullOutSpilledVariable(strAesEncrypt);
            c03381.L$6 = SpillingKt.nullOutSpilledVariable(map);
            c03381.L$7 = SpillingKt.nullOutSpilledVariable(strSignString);
            c03381.L$8 = SpillingKt.nullOutSpilledVariable(jSONObject2);
            c03381.label = 1;
            Object objPostSecure = postSecure("/app/auth/getAllListByUserId", jSONObject2, c03381);
            if (objPostSecure == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strMd5;
            obj = objPostSecure;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c03381.L$1;
            ResultKt.throwOnFailure(obj);
        }
        String strOptString = ((JSONObject) obj).optString("respondData", "");
        Intrinsics.checkNotNull(strOptString);
        return (StringsKt.isBlank(strOptString) || (jSONArrayOptJSONArray = new JSONObject(aesDecrypt(strOptString, str)).optJSONArray("diLinkAutoInfoList")) == null) ? new JSONArray() : jSONArrayOptJSONArray;
    }

    public static /* synthetic */ Object getStatus$default(BydGeekApi bydGeekApi, BydSession bydSession, String str, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = bydGeekApi.defaultIdentifierType;
        }
        return bydGeekApi.getStatus(bydSession, str, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object getStatus(BydSession bydSession, String str, int i, Continuation<? super JSONObject> continuation) throws JSONException {
        C03341 c03341;
        String str2;
        if (continuation instanceof C03341) {
            c03341 = (C03341) continuation;
            if ((c03341.label & Integer.MIN_VALUE) != 0) {
                c03341.label -= Integer.MIN_VALUE;
            } else {
                c03341 = new C03341(continuation);
            }
        } else {
            c03341 = new C03341(continuation);
        }
        Object objPostSecure = c03341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03341.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPostSecure);
            String strMd5 = md5(bydSession.getEncryToken());
            String strMd6 = md5(bydSession.getSignToken());
            Object objValueOf = String.valueOf(System.currentTimeMillis());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceType", "0");
            jSONObject.put("imeiMD5", this.imeiMd5);
            jSONObject.put("networkType", "wifi");
            jSONObject.put("random", random());
            jSONObject.put("timeStamp", objValueOf);
            jSONObject.put("version", this.innerVersion);
            jSONObject.put("vin", str);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strAesEncrypt = aesEncrypt(string, strMd5);
            Map<String, ? extends Object> linkedHashMap = new LinkedHashMap<>();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.get(next));
                linkedHashMap = linkedHashMap;
            }
            Map<String, ? extends Object> map = linkedHashMap;
            Map<String, ? extends Object> map2 = map;
            map2.put("appChannel", this.appChannel);
            map2.put("identifier", bydSession.getIdentifier());
            map2.put("identifierType", Boxing.boxInt(i));
            map2.put("imeiMD5", this.imeiMd5);
            map2.put("reqTimestamp", objValueOf);
            map2.put("targetBrand", this.targetBrand);
            C03341 c03342 = c03341;
            map2.put("vehicleBrand", this.vehicleBrand);
            map2.put("objective", str);
            String strSignString = signString(map2, strMd6);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appChannel", this.appChannel);
            jSONObject2.put("encryData", strAesEncrypt);
            jSONObject2.put("identifier", bydSession.getIdentifier());
            jSONObject2.put("identifierType", i);
            jSONObject2.put("imeiMD5", this.imeiMd5);
            jSONObject2.put("objective", str);
            jSONObject2.put("outModelTypes", JSONObject.NULL);
            jSONObject2.put("reqTimestamp", objValueOf);
            jSONObject2.put("sign", strSignString);
            jSONObject2.put("softType", JSONObject.NULL);
            jSONObject2.put("targetBrand", this.targetBrand);
            jSONObject2.put("vehicleBrand", this.vehicleBrand);
            jSONObject2.put("version", JSONObject.NULL);
            c03342.L$0 = SpillingKt.nullOutSpilledVariable(bydSession);
            c03342.L$1 = SpillingKt.nullOutSpilledVariable(str);
            str2 = strMd5;
            c03342.L$2 = str2;
            c03342.L$3 = SpillingKt.nullOutSpilledVariable(strMd6);
            c03342.L$4 = SpillingKt.nullOutSpilledVariable(objValueOf);
            c03342.L$5 = SpillingKt.nullOutSpilledVariable(jSONObject);
            c03342.L$6 = SpillingKt.nullOutSpilledVariable(strAesEncrypt);
            c03342.L$7 = SpillingKt.nullOutSpilledVariable(map);
            c03342.L$8 = SpillingKt.nullOutSpilledVariable(strSignString);
            c03342.L$9 = SpillingKt.nullOutSpilledVariable(jSONObject2);
            c03342.I$0 = i;
            c03342.label = 1;
            objPostSecure = postSecure("/control/rc/getStatusNow", jSONObject2, c03342);
            if (objPostSecure == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c03341.I$0;
            str2 = (String) c03341.L$2;
            ResultKt.throwOnFailure(objPostSecure);
        }
        String strOptString = ((JSONObject) objPostSecure).optString("respondData", "");
        Intrinsics.checkNotNull(strOptString);
        return StringsKt.isBlank(strOptString) ? new JSONObject() : new JSONObject(aesDecrypt(strOptString, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object postInner(String str, BydSession bydSession, String str2, int i, Function1<? super JSONObject, Unit> function1, Continuation<? super JSONObject> continuation) throws JSONException {
        C03361 c03361;
        String str3;
        if (continuation instanceof C03361) {
            c03361 = (C03361) continuation;
            if ((c03361.label & Integer.MIN_VALUE) != 0) {
                c03361.label -= Integer.MIN_VALUE;
            } else {
                c03361 = new C03361(continuation);
            }
        } else {
            c03361 = new C03361(continuation);
        }
        Object obj = c03361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03361.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String strMd5 = md5(bydSession.getEncryToken());
            String strMd6 = md5(bydSession.getSignToken());
            Object objValueOf = String.valueOf(System.currentTimeMillis());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceName", this.mobileBrand + this.mobileModel);
            jSONObject.put("deviceType", "0");
            jSONObject.put("imeiMD5", this.imeiMd5);
            jSONObject.put("mobileBrand", this.mobileBrand);
            jSONObject.put("mobileModel", this.mobileModel);
            jSONObject.put("networkOperator", "无");
            jSONObject.put("networkType", "WiFi");
            jSONObject.put("osType", "Android");
            jSONObject.put("osVersion", this.osVersion);
            jSONObject.put("random", random());
            jSONObject.put("softType", "0");
            jSONObject.put("timeStamp", objValueOf);
            jSONObject.put("version", this.innerVersion);
            function1.invoke(jSONObject);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strAesEncrypt = aesEncrypt(string, strMd5);
            Map<String, ? extends Object> linkedHashMap = new LinkedHashMap<>();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.get(next));
                itKeys = itKeys;
                linkedHashMap = linkedHashMap;
            }
            Map<String, ? extends Object> map = linkedHashMap;
            Map<String, ? extends Object> map2 = map;
            map2.put("appChannel", this.appChannel);
            map2.put("identifier", bydSession.getIdentifier());
            map2.put("identifierType", Boxing.boxInt(i));
            map2.put("imeiMD5", this.imeiMd5);
            map2.put("reqTimestamp", objValueOf);
            C03361 c03362 = c03361;
            map2.put("targetBrand", this.targetBrand);
            map2.put("vehicleBrand", this.vehicleBrand);
            String str4 = str2;
            if (!StringsKt.isBlank(str4)) {
                map2.put("objective", str2);
            }
            String strSignString = signString(map2, strMd6);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appChannel", this.appChannel);
            jSONObject2.put("encryData", strAesEncrypt);
            jSONObject2.put("identifier", bydSession.getIdentifier());
            jSONObject2.put("identifierType", i);
            jSONObject2.put("imeiMD5", this.imeiMd5);
            jSONObject2.put("objective", StringsKt.isBlank(str4) ? JSONObject.NULL : str2);
            jSONObject2.put("outModelTypes", JSONObject.NULL);
            jSONObject2.put("reqTimestamp", objValueOf);
            jSONObject2.put("sign", strSignString);
            jSONObject2.put("softType", JSONObject.NULL);
            jSONObject2.put("targetBrand", this.targetBrand);
            jSONObject2.put("vehicleBrand", this.vehicleBrand);
            jSONObject2.put("version", JSONObject.NULL);
            c03362.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c03362.L$1 = SpillingKt.nullOutSpilledVariable(bydSession);
            c03362.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            c03362.L$3 = SpillingKt.nullOutSpilledVariable(function1);
            c03362.L$4 = strMd5;
            c03362.L$5 = SpillingKt.nullOutSpilledVariable(strMd6);
            c03362.L$6 = SpillingKt.nullOutSpilledVariable(objValueOf);
            c03362.L$7 = SpillingKt.nullOutSpilledVariable(jSONObject);
            c03362.L$8 = SpillingKt.nullOutSpilledVariable(strAesEncrypt);
            c03362.L$9 = SpillingKt.nullOutSpilledVariable(map);
            c03362.L$10 = SpillingKt.nullOutSpilledVariable(strSignString);
            c03362.L$11 = SpillingKt.nullOutSpilledVariable(jSONObject2);
            c03362.I$0 = i;
            c03362.label = 1;
            Object objPostSecure = postSecure(str, jSONObject2, c03362);
            if (objPostSecure == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objPostSecure;
            str3 = strMd5;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c03361.I$0;
            str3 = (String) c03361.L$4;
            ResultKt.throwOnFailure(obj);
        }
        String strOptString = ((JSONObject) obj).optString("respondData", "");
        Intrinsics.checkNotNull(strOptString);
        return StringsKt.isBlank(strOptString) ? new JSONObject() : new JSONObject(aesDecrypt(strOptString, str3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object postInner$default(BydGeekApi bydGeekApi, String str, BydSession bydSession, String str2, int i, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            function1 = new Function1() { // from class: com.byd.lite.data.cloud.BydGeekApi$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BydGeekApi.postInner$lambda$0((JSONObject) obj2);
                }
            };
        }
        return bydGeekApi.postInner(str, bydSession, str2, i, function1, continuation);
    }

    static final Unit postInner$lambda$0(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object getRealtime$default(BydGeekApi bydGeekApi, String str, BydSession bydSession, int i, long j, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            j = 2000;
        }
        return bydGeekApi.getRealtime(str, bydSession, i, j, (i3 & 16) != 0 ? 4 : i2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0113  */
    /* JADX WARN: Code duplicated, block: B:39:0x0133  */
    /* JADX WARN: Code duplicated, block: B:42:0x0147  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0147 -> B:62:0x01b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0197 -> B:88:0x019a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01e0 -> B:75:0x01e9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object getRealtime(final java.lang.String r22, com.byd.lite.data.cloud.BydSession r23, int r24, long r25, int r27, kotlin.coroutines.Continuation<? super org.json.JSONObject> r28) {
        /*
            Method dump skipped, instruction units count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byd.lite.data.cloud.BydGeekApi.getRealtime(java.lang.String, com.byd.lite.data.cloud.BydSession, int, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final Unit getRealtime$lambda$0(String str, JSONObject postInner) throws JSONException {
        Intrinsics.checkNotNullParameter(postInner, "$this$postInner");
        postInner.put("energyType", "0");
        postInner.put("tboxVersion", "3");
        postInner.put("vin", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getRealtime$lambda$2$0(String str, String str2, JSONObject postInner) throws JSONException {
        Intrinsics.checkNotNullParameter(postInner, "$this$postInner");
        postInner.put("energyType", "0");
        postInner.put("tboxVersion", "3");
        postInner.put("vin", str);
        postInner.put("requestSerial", str2);
        return Unit.INSTANCE;
    }

    private final boolean isFresh(JSONObject o) {
        boolean z;
        if (o.length() == 0) {
            return false;
        }
        String strOptString = o.optString("onlineState");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        Integer intOrNull = StringsKt.toIntOrNull(strOptString);
        if (intOrNull != null && intOrNull.intValue() == 2) {
            return false;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"leftFrontTirepressure", "rightFrontTirepressure", "leftRearTirepressure", "rightRearTirepressure"});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                String strOptString2 = o.optString((String) it.next());
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                Double doubleOrNull = StringsKt.toDoubleOrNull(strOptString2);
                if ((doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d) > 0.0d) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        String strOptString3 = o.optString("time");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        Double doubleOrNull2 = StringsKt.toDoubleOrNull(strOptString3);
        double dDoubleValue = doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d;
        String strOptString4 = o.optString("enduranceMileage");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        Double doubleOrNull3 = StringsKt.toDoubleOrNull(strOptString4);
        return z || dDoubleValue > 0.0d || (doubleOrNull3 != null ? doubleOrNull3.doubleValue() : 0.0d) > 0.0d;
    }

    static final Unit getGps$lambda$0(String str, JSONObject postInner) throws JSONException {
        Intrinsics.checkNotNullParameter(postInner, "$this$postInner");
        postInner.put("vin", str);
        return Unit.INSTANCE;
    }

    public final Object getGps(final String str, BydSession bydSession, int i, Continuation<? super JSONObject> continuation) {
        return postInner("/vehicleInfo/gps/locationRequestService", bydSession, str, i, new Function1() { // from class: com.byd.lite.data.cloud.BydGeekApi$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BydGeekApi.getGps$lambda$0(str, (JSONObject) obj);
            }
        }, continuation);
    }

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.BydGeekApi$getFullStatus$2, reason: invalid class name */
    /* JADX INFO: compiled from: BydGeekApi.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.byd.lite.data.cloud.BydGeekApi$getFullStatus$2", f = "BydGeekApi.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {429, 429, 432}, m = "invokeSuspend", n = {"$this$coroutineScope", "rt", "st", "gps", "out", "$this$coroutineScope", "rt", "st", "gps", "out", "$this$coroutineScope", "rt", "st", "gps", "out"}, nl = {429, 520, 433}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ int $idType;
        final /* synthetic */ BydSession $session;
        final /* synthetic */ String $vin;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, BydSession bydSession, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$vin = str;
            this.$session = bydSession;
            this.$idType = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = BydGeekApi.this.new AnonymousClass2(this.$vin, this.$session, this.$idType, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0150  */
        /* JADX WARN: Code duplicated, block: B:26:0x0165 A[LOOP:1: B:24:0x015f->B:26:0x0165, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:30:0x019d  */
        /* JADX WARN: Code duplicated, block: B:33:0x01a6  */
        /* JADX WARN: Code duplicated, block: B:36:0x01b9  */
        /* JADX WARN: Code duplicated, block: B:38:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:42:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:44:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:48:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:50:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:53:0x0207  */
        /* JADX WARN: Code duplicated, block: B:55:0x020a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Deferred deferredAsync$default;
            Object[] objArr;
            Object objAwait;
            Deferred deferred;
            int i;
            Deferred deferred2;
            JSONObject jSONObject;
            Object[] objArr2;
            Object objAwait2;
            Object[] objArr3;
            JSONObject jSONObject2;
            Deferred deferred3;
            Object objAwait3;
            JSONObject jSONObject3;
            Iterator<String> itKeys;
            JSONObject jSONObject4;
            String strOptString;
            String strOptString2;
            String strOptString3;
            String str;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            int i3 = 1;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new BydGeekApi$getFullStatus$2$rt$1(BydGeekApi.this, this.$vin, this.$session, this.$idType, null), 3, null);
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new BydGeekApi$getFullStatus$2$st$1(BydGeekApi.this, this.$session, this.$vin, this.$idType, null), 3, null);
                Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new BydGeekApi$getFullStatus$2$gps$1(BydGeekApi.this, this.$vin, this.$session, this.$idType, null), 3, null);
                JSONObject jSONObject5 = new JSONObject();
                objArr = new JSONObject[2];
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
                this.L$2 = deferredAsync$default;
                this.L$3 = deferredAsync$default3;
                this.L$4 = jSONObject5;
                this.L$5 = objArr;
                this.L$6 = objArr;
                this.I$0 = 0;
                this.label = 1;
                objAwait = deferredAsync$default2.await(this);
                if (objAwait != coroutine_suspended) {
                    deferred = deferredAsync$default3;
                    i = 0;
                    deferred2 = deferredAsync$default2;
                    jSONObject = jSONObject5;
                    objArr2 = objArr;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                i = this.I$0;
                JSONObject[] jSONObjectArr = (JSONObject[]) this.L$6;
                JSONObject[] jSONObjectArr2 = (JSONObject[]) this.L$5;
                JSONObject jSONObject6 = (JSONObject) this.L$4;
                deferred = (Deferred) this.L$3;
                Deferred deferred4 = (Deferred) this.L$2;
                Deferred deferred5 = (Deferred) this.L$1;
                ResultKt.throwOnFailure(obj);
                deferred2 = deferred5;
                deferredAsync$default = deferred4;
                jSONObject = jSONObject6;
                objArr2 = jSONObjectArr;
                objArr = jSONObjectArr2;
                objAwait = obj;
            } else {
                if (i2 == 2) {
                    i3 = this.I$0;
                    JSONObject[] jSONObjectArr3 = (JSONObject[]) this.L$6;
                    JSONObject[] jSONObjectArr4 = (JSONObject[]) this.L$5;
                    jSONObject2 = (JSONObject) this.L$4;
                    Deferred deferred6 = (Deferred) this.L$3;
                    Deferred deferred7 = (Deferred) this.L$2;
                    deferred3 = (Deferred) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    deferredAsync$default = deferred7;
                    deferred = deferred6;
                    objArr3 = jSONObjectArr4;
                    objArr = jSONObjectArr3;
                    objAwait2 = obj;
                    objArr[i3] = objAwait2;
                    for (JSONObject jSONObject7 : CollectionsKt.listOf(objArr3)) {
                        itKeys = jSONObject7.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.put(next, jSONObject7.get(next));
                        }
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred);
                    this.L$4 = jSONObject2;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.label = 3;
                    objAwait3 = deferred.await(this);
                    if (objAwait3 != coroutine_suspended) {
                        jSONObject3 = jSONObject2;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONObject3 = (JSONObject) this.L$4;
                ResultKt.throwOnFailure(obj);
                objAwait3 = obj;
            }
            jSONObject4 = (JSONObject) objAwait3;
            if (jSONObject4.length() > 0) {
                strOptString = jSONObject4.optString("latitude");
                Intrinsics.checkNotNull(strOptString);
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    jSONObject3.put("gpsLatitude", strOptString);
                }
                strOptString2 = jSONObject4.optString("longitude");
                Intrinsics.checkNotNull(strOptString2);
                if (StringsKt.isBlank(strOptString2)) {
                    strOptString2 = null;
                }
                if (strOptString2 != null) {
                    jSONObject3.put("gpsLongitude", strOptString2);
                }
                strOptString3 = jSONObject4.optString("gpsTimeStamp");
                Intrinsics.checkNotNull(strOptString3);
                if (StringsKt.isBlank(strOptString3)) {
                    strOptString3 = null;
                }
                if (strOptString3 != null) {
                    jSONObject3.put("gpsTimeStamp", strOptString3);
                }
                String strOptString4 = jSONObject4.optString("onlineStatus");
                Intrinsics.checkNotNull(strOptString4);
                str = StringsKt.isBlank(strOptString4) ? null : strOptString4;
                if (str != null) {
                    jSONObject3.put("gpsOnlineStatus", str);
                }
            }
            return jSONObject3;
            objArr2[i] = objAwait;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$3 = deferred;
            this.L$4 = jSONObject;
            this.L$5 = objArr;
            this.L$6 = objArr;
            this.I$0 = 1;
            this.label = 2;
            objAwait2 = deferredAsync$default.await(this);
            if (objAwait2 != coroutine_suspended) {
                objArr3 = objArr;
                jSONObject2 = jSONObject;
                deferred3 = deferred2;
                objArr[i3] = objAwait2;
                while (r3.hasNext()) {
                    itKeys = jSONObject7.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next2 = itKeys.next();
                        jSONObject2.put(next2, jSONObject7.get(next2));
                    }
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred);
                this.L$4 = jSONObject2;
                this.L$5 = null;
                this.L$6 = null;
                this.label = 3;
                objAwait3 = deferred.await(this);
                if (objAwait3 != coroutine_suspended) {
                    jSONObject3 = jSONObject2;
                    jSONObject4 = (JSONObject) objAwait3;
                    if (jSONObject4.length() > 0) {
                        strOptString = jSONObject4.optString("latitude");
                        Intrinsics.checkNotNull(strOptString);
                        if (StringsKt.isBlank(strOptString)) {
                            strOptString = null;
                        }
                        if (strOptString != null) {
                            jSONObject3.put("gpsLatitude", strOptString);
                        }
                        strOptString2 = jSONObject4.optString("longitude");
                        Intrinsics.checkNotNull(strOptString2);
                        if (StringsKt.isBlank(strOptString2)) {
                            strOptString2 = null;
                        }
                        if (strOptString2 != null) {
                            jSONObject3.put("gpsLongitude", strOptString2);
                        }
                        strOptString3 = jSONObject4.optString("gpsTimeStamp");
                        Intrinsics.checkNotNull(strOptString3);
                        if (StringsKt.isBlank(strOptString3)) {
                            strOptString3 = null;
                        }
                        if (strOptString3 != null) {
                            jSONObject3.put("gpsTimeStamp", strOptString3);
                        }
                        String strOptString5 = jSONObject4.optString("onlineStatus");
                        Intrinsics.checkNotNull(strOptString5);
                        if (StringsKt.isBlank(strOptString5)) {
                        }
                        if (str != null) {
                            jSONObject3.put("gpsOnlineStatus", str);
                        }
                    }
                    return jSONObject3;
                }
            }
            return coroutine_suspended;
        }
    }

    public final Object getFullStatus(String str, BydSession bydSession, int i, Continuation<? super JSONObject> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(str, bydSession, i, null), continuation);
    }

    public static /* synthetic */ Object control$default(BydGeekApi bydGeekApi, BydSession bydSession, String str, String str2, JSONObject jSONObject, String str3, String str4, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            jSONObject = null;
        }
        return bydGeekApi.control(bydSession, str, str2, jSONObject, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? bydGeekApi.defaultIdentifierType : i, continuation);
    }

    public final Object control(BydSession bydSession, String str, String str2, JSONObject jSONObject, String str3, String str4, int i, Continuation<? super JSONObject> continuation) throws JSONException {
        String strMd5 = md5(bydSession.getEncryToken());
        String strMd6 = md5(bydSession.getSignToken());
        String strValueOf = String.valueOf(System.currentTimeMillis());
        JSONObject jSONObject2 = new JSONObject();
        if (!StringsKt.isBlank(str4)) {
            jSONObject2.put("autoType", str4);
        }
        jSONObject2.put("commandPwd", str3);
        jSONObject2.put("commandType", str2);
        if (jSONObject != null) {
            jSONObject2.put("controlParamsMap", jSONObject.toString());
        }
        jSONObject2.put("deviceName", this.mobileBrand + this.mobileModel);
        jSONObject2.put("deviceType", "0");
        jSONObject2.put("imeiMD5", this.imeiMd5);
        jSONObject2.put("mobileBrand", this.mobileBrand);
        jSONObject2.put("mobileModel", this.mobileModel);
        jSONObject2.put("networkOperator", "无");
        jSONObject2.put("networkType", "WiFi");
        jSONObject2.put("osType", this.osType);
        String controlOsVersion = this.config.getControlOsVersion();
        if (StringsKt.isBlank(controlOsVersion)) {
            controlOsVersion = "11";
        }
        jSONObject2.put("osVersion", controlOsVersion);
        jSONObject2.put("random", random());
        jSONObject2.put("softType", "0");
        jSONObject2.put("tboxVersion", "3");
        jSONObject2.put("timeStamp", strValueOf);
        jSONObject2.put("version", this.innerVersion);
        jSONObject2.put("vin", str);
        jSONObject2.put("requestSerial", String.valueOf((System.currentTimeMillis() % 100000) + ((long) ThreadLocalRandom.current().nextInt(1000))));
        String string = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strAesEncrypt = aesEncrypt(string, strMd5);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, jSONObject2.get(next));
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        linkedHashMap2.put("appChannel", this.appChannel);
        linkedHashMap2.put("identifier", bydSession.getIdentifier());
        linkedHashMap2.put("identifierType", Boxing.boxInt(i));
        linkedHashMap2.put("imeiMD5", this.imeiMd5);
        linkedHashMap2.put("reqTimestamp", strValueOf);
        linkedHashMap2.put("targetBrand", this.targetBrand);
        linkedHashMap2.put("vehicleBrand", this.vehicleBrand);
        linkedHashMap2.put("objective", str);
        String strSignString = signString(linkedHashMap2, strMd6);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("appChannel", this.appChannel);
        jSONObject3.put("encryData", strAesEncrypt);
        jSONObject3.put("identifier", bydSession.getIdentifier());
        jSONObject3.put("identifierType", i);
        jSONObject3.put("imeiMD5", this.imeiMd5);
        jSONObject3.put("objective", str);
        jSONObject3.put("outModelTypes", JSONObject.NULL);
        jSONObject3.put("reqTimestamp", strValueOf);
        jSONObject3.put("sign", strSignString);
        jSONObject3.put("softType", JSONObject.NULL);
        jSONObject3.put("targetBrand", this.targetBrand);
        jSONObject3.put("vehicleBrand", this.vehicleBrand);
        jSONObject3.put("version", JSONObject.NULL);
        Log.w("BYDLite", "control req " + str2 + " inner=" + jSONObject2 + " identType=" + i);
        return postSecure("/control/rc/remoteControl", jSONObject3, continuation);
    }

    /* JADX INFO: compiled from: BydGeekApi.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/byd/lite/data/cloud/BydGeekApi$Companion;", "", "<init>", "()V", "identifierTypeOf", "", "vehicle", "Lorg/json/JSONObject;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int identifierTypeOf(JSONObject vehicle) {
            Intrinsics.checkNotNullParameter(vehicle, "vehicle");
            String strOptString = vehicle.optString("empowerMobile", "");
            JSONArray jSONArrayOptJSONArray = vehicle.optJSONArray("authName");
            Intrinsics.checkNotNull(strOptString);
            return (!StringsKt.isBlank(strOptString) || (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0)) ? 1 : 0;
        }
    }
}
