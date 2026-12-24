package com.byd.lite.data.cloud;

import android.content.Context;
import android.util.Log;
import com.byd.lite.data.BaseCarDataSource;
import com.byd.lite.data.ControlCommand;
import com.byd.lite.data.ControlResult;
import com.byd.lite.data.VehicleState;
import com.byd.lite.trip.CloudObservation;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CloudCarDataSource.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\bH\u0002J\u000e\u0010 \u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010!J)\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160&\"\u00020\u0016H\u0002¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010)J\u001a\u0010*\u001a\u0004\u0018\u00010$2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0016H\u0002J\u000e\u0010.\u001a\u00020/H\u0096@¢\u0006\u0002\u0010!J \u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010$H\u0096@¢\u0006\u0002\u00105R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u001e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019Ê\u0001\f\b7\u0012\b\b8\u0012\u0004\b\u0003\u0010\u0000¨\u00066"}, d2 = {"Lcom/byd/lite/data/cloud/CloudCarDataSource;", "Lcom/byd/lite/data/BaseCarDataSource;", "initial", "Lcom/byd/lite/data/VehicleState;", "context", "Landroid/content/Context;", "configProvider", "Lkotlin/Function0;", "Lcom/byd/lite/data/cloud/CloudConfig;", "<init>", "(Lcom/byd/lite/data/VehicleState;Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "api", "Lcom/byd/lite/data/cloud/BydGeekApi;", "session", "Lcom/byd/lite/data/cloud/BydSession;", "idType", "", "vehicleLoaded", "", "value", "", "lastError", "getLastError", "()Ljava/lang/String;", "rawStatus", "getRawStatus", "rawVehicles", "getRawVehicles", "client", "cfg", "ensureSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "firstNonBlank", "o", "Lorg/json/JSONObject;", "keys", "", "(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;", "ensureVehicle", "(Lcom/byd/lite/data/cloud/CloudConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pickVehicle", "list", "Lorg/json/JSONArray;", "vin", "refresh", "", "send", "Lcom/byd/lite/data/ControlResult;", "command", "Lcom/byd/lite/data/ControlCommand;", "params", "(Lcom/byd/lite/data/ControlCommand;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CloudCarDataSource extends BaseCarDataSource {
    public static final int $stable = 8;
    private BydGeekApi api;
    private final Function0<CloudConfig> configProvider;
    private final Context context;
    private int idType;
    private volatile String lastError;
    private final Mutex mutex;
    private volatile String rawStatus;
    private volatile String rawVehicles;
    private BydSession session;
    private boolean vehicleLoaded;

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.CloudCarDataSource$ensureSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: CloudCarDataSource.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.cloud.CloudCarDataSource", f = "CloudCarDataSource.kt", i = {0, 1, 1}, l = {300, 50}, m = "ensureSession", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "cfg"}, nl = {301, 51}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CloudCarDataSource.this.ensureSession(this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.CloudCarDataSource$ensureVehicle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CloudCarDataSource.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.cloud.CloudCarDataSource", f = "CloudCarDataSource.kt", i = {0, 1, 1, 1}, l = {67, 70}, m = "ensureVehicle", n = {"cfg", "cfg", "s", "c"}, nl = {68, 71}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 2)
    static final class C03411 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03411(Continuation<? super C03411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CloudCarDataSource.this.ensureVehicle(null, this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.CloudCarDataSource$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CloudCarDataSource.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.cloud.CloudCarDataSource", f = "CloudCarDataSource.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {121, 122, 122}, m = "refresh", n = {"cfg", "$this$refresh_u24lambda_u240", "cfg", "$this$refresh_u24lambda_u240", "vin", "cfg", "$this$refresh_u24lambda_u240", "vin"}, nl = {122, 122, 123}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
    static final class C03421 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C03421(Continuation<? super C03421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CloudCarDataSource.this.refresh(this);
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.data.cloud.CloudCarDataSource$send$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CloudCarDataSource.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.byd.lite.data.cloud.CloudCarDataSource", f = "CloudCarDataSource.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {145, 147, 147}, m = "send", n = {"command", "params", "cfg", "$this$send_u24lambda_u240", "command", "params", "cfg", "$this$send_u24lambda_u240", "vin", "controlParams", "command", "params", "cfg", "$this$send_u24lambda_u240", "vin", "controlParams"}, nl = {146, 147, 148}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
    static final class C03431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C03431(Continuation<? super C03431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CloudCarDataSource.this.send(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudCarDataSource(VehicleState initial, Context context, Function0<CloudConfig> configProvider) {
        super(initial);
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        this.context = context;
        this.configProvider = configProvider;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.session = CloudConfigStore.INSTANCE.getSession();
        this.idType = CloudConfigStore.INSTANCE.getConfig().getIdentifierType();
        this.rawStatus = "";
        this.rawVehicles = "";
    }

    public final String getLastError() {
        return this.lastError;
    }

    public final String getRawStatus() {
        return this.rawStatus;
    }

    public final String getRawVehicles() {
        return this.rawVehicles;
    }

    private final BydGeekApi client(CloudConfig cfg) {
        BydGeekApi bydGeekApi = this.api;
        if (bydGeekApi != null) {
            return bydGeekApi;
        }
        BydGeekApi bydGeekApi2 = new BydGeekApi(cfg);
        this.api = bydGeekApi2;
        return bydGeekApi2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object ensureSession(Continuation<? super BydSession> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        Mutex mutex2;
        BydSession bydSession;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.mutex;
                anonymousClass1.L$0 = mutex;
                anonymousClass1.label = 1;
                if (mutex.lock(null, anonymousClass1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    BydSession bydSession2 = (BydSession) obj;
                    this.session = bydSession2;
                    CloudConfigStore.INSTANCE.saveSession(this.context, bydSession2);
                    this.vehicleLoaded = false;
                    bydSession = bydSession2;
                    mutex = mutex2;
                    mutex.unlock(null);
                    return bydSession;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            CloudConfig cloudConfigInvoke = this.configProvider.invoke();
            if (!cloudConfigInvoke.isComplete()) {
                throw new IllegalArgumentException("云端未配置：请到「设置 → 云端登录」填写账号/密码/VIN".toString());
            }
            if (!this.session.isValid()) {
                BydGeekApi bydGeekApiClient = client(cloudConfigInvoke);
                String username = cloudConfigInvoke.getUsername();
                String password = cloudConfigInvoke.getPassword();
                anonymousClass1.L$0 = mutex;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cloudConfigInvoke);
                anonymousClass1.label = 2;
                Object objLogin = bydGeekApiClient.login(username, password, anonymousClass1);
                if (objLogin != coroutine_suspended) {
                    mutex2 = mutex;
                    obj = objLogin;
                    BydSession bydSession3 = (BydSession) obj;
                    this.session = bydSession3;
                    CloudConfigStore.INSTANCE.saveSession(this.context, bydSession3);
                    this.vehicleLoaded = false;
                    bydSession = bydSession3;
                    mutex = mutex2;
                }
                return coroutine_suspended;
            }
            bydSession = this.session;
            mutex.unlock(null);
            return bydSession;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    private final String firstNonBlank(JSONObject o, String... keys) {
        for (String str : keys) {
            String strOptString = o.optString(str, "");
            Intrinsics.checkNotNull(strOptString);
            if (!StringsKt.isBlank(strOptString)) {
                return strOptString;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:32:0x013d  */
    /* JADX WARN: Code duplicated, block: B:36:0x016b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0175  */
    /* JADX WARN: Code duplicated, block: B:43:0x017e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0197  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:52:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0262  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object ensureVehicle(CloudConfig cloudConfig, Continuation<? super String> continuation) throws Throwable {
        C03411 c03411;
        CloudConfig cloudConfig2;
        Object objEnsureSession;
        CloudConfig cloudConfig3;
        BydGeekApi bydGeekApi;
        String vin;
        JSONObject jSONObjectPickVehicle;
        boolean locked;
        String strFirstNonBlank;
        String strFirstNonBlank2;
        String strFirstNonBlank3;
        String strFirstNonBlank4;
        Integer intOrNull;
        String str;
        String str2;
        String modelName;
        String plate;
        String imageUrl;
        String vin2;
        boolean z;
        if (continuation instanceof C03411) {
            c03411 = (C03411) continuation;
            if ((c03411.label & Integer.MIN_VALUE) != 0) {
                c03411.label -= Integer.MIN_VALUE;
            } else {
                c03411 = new C03411(continuation);
            }
        } else {
            c03411 = new C03411(continuation);
        }
        Object obj = c03411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03411.label;
        if (i != 0) {
            if (i == 1) {
                CloudConfig cloudConfig4 = (CloudConfig) c03411.L$0;
                ResultKt.throwOnFailure(obj);
                objEnsureSession = obj;
                cloudConfig2 = cloudConfig4;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bydGeekApi = (BydGeekApi) c03411.L$2;
                cloudConfig3 = (CloudConfig) c03411.L$0;
                ResultKt.throwOnFailure(obj);
            }
            JSONArray jSONArray = (JSONArray) obj;
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.rawVehicles = string;
            jSONObjectPickVehicle = pickVehicle(jSONArray, cloudConfig3.getVin());
            if (jSONObjectPickVehicle != null) {
                this.idType = BydGeekApi.INSTANCE.identifierTypeOf(jSONObjectPickVehicle);
                locked = false;
                strFirstNonBlank = firstNonBlank(jSONObjectPickVehicle, "channel");
                if (StringsKt.isBlank(strFirstNonBlank)) {
                    strFirstNonBlank = cloudConfig3.getTargetBrand();
                }
                String str3 = strFirstNonBlank;
                bydGeekApi.setVehicleContext(str3, str3, this.idType);
                strFirstNonBlank2 = firstNonBlank(jSONObjectPickVehicle, "outModelType", "cCarType", "autoModel", "model", "modelName");
                String string2 = StringsKt.trim((CharSequence) new Regex("[0-9]+$").replace(strFirstNonBlank2, "")).toString();
                String strFirstNonBlank5 = firstNonBlank(jSONObjectPickVehicle, "autoPlate", "plate", "licensePlate", "carPlate");
                strFirstNonBlank3 = firstNonBlank(jSONObjectPickVehicle, "autoAlias");
                String strFirstNonBlank6 = firstNonBlank(jSONObjectPickVehicle, "diFansVehicleImg", "vehicleImg", "imageUrl");
                strFirstNonBlank4 = firstNonBlank(jSONObjectPickVehicle, "vin");
                if (StringsKt.isBlank(strFirstNonBlank4)) {
                    strFirstNonBlank4 = cloudConfig3.getVin();
                }
                String str4 = strFirstNonBlank4;
                String strOptString = jSONObjectPickVehicle.optString("vehicleState");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                intOrNull = StringsKt.toIntOrNull(strOptString);
                MutableStateFlow<VehicleState> mutable = getMutable();
                VehicleState value = getMutable().getValue();
                str = string2;
                if (!StringsKt.isBlank(str)) {
                    strFirstNonBlank2 = str;
                }
                str2 = strFirstNonBlank2;
                if (!StringsKt.isBlank(str2)) {
                    strFirstNonBlank3 = str2;
                }
                modelName = strFirstNonBlank3;
                if (StringsKt.isBlank(modelName)) {
                    modelName = getMutable().getValue().getModelName();
                }
                String str5 = modelName;
                plate = strFirstNonBlank5;
                if (StringsKt.isBlank(plate)) {
                    plate = getMutable().getValue().getPlate();
                }
                String str6 = plate;
                imageUrl = strFirstNonBlank6;
                if (StringsKt.isBlank(imageUrl)) {
                    imageUrl = getMutable().getValue().getImageUrl();
                }
                String str7 = imageUrl;
                vin2 = str4;
                if (StringsKt.isBlank(vin2)) {
                    vin2 = getMutable().getValue().getVin();
                }
                String str8 = vin2;
                if (intOrNull == null && intOrNull.intValue() == 0) {
                    z = locked;
                } else if ((intOrNull == null && intOrNull.intValue() == 1) || (intOrNull != null && intOrNull.intValue() == 2)) {
                    z = true;
                } else {
                    locked = getMutable().getValue().getLocked();
                    z = locked;
                }
                mutable.setValue(VehicleState.copy$default(value, str5, str6, str7, str8, false, z, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870864, null));
            }
            this.vehicleLoaded = true;
            cloudConfig2 = cloudConfig3;
            vin = getMutable().getValue().getVin();
            if (StringsKt.isBlank(vin)) {
                return cloudConfig2.getVin();
            }
            return vin;
        }
        ResultKt.throwOnFailure(obj);
        cloudConfig2 = cloudConfig;
        c03411.L$0 = cloudConfig2;
        c03411.label = 1;
        objEnsureSession = ensureSession(c03411);
        if (objEnsureSession != coroutine_suspended) {
        }
        return coroutine_suspended;
        BydSession bydSession = (BydSession) objEnsureSession;
        BydGeekApi bydGeekApiClient = client(cloudConfig2);
        if (!this.vehicleLoaded) {
            c03411.L$0 = cloudConfig2;
            c03411.L$1 = SpillingKt.nullOutSpilledVariable(bydSession);
            c03411.L$2 = bydGeekApiClient;
            c03411.label = 2;
            Object objVehicleList = bydGeekApiClient.vehicleList(bydSession, c03411);
            if (objVehicleList != coroutine_suspended) {
                cloudConfig3 = cloudConfig2;
                obj = objVehicleList;
                bydGeekApi = bydGeekApiClient;
                JSONArray jSONArray2 = (JSONArray) obj;
                String string3 = jSONArray2.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                this.rawVehicles = string3;
                jSONObjectPickVehicle = pickVehicle(jSONArray2, cloudConfig3.getVin());
                if (jSONObjectPickVehicle != null) {
                    this.idType = BydGeekApi.INSTANCE.identifierTypeOf(jSONObjectPickVehicle);
                    locked = false;
                    strFirstNonBlank = firstNonBlank(jSONObjectPickVehicle, "channel");
                    if (StringsKt.isBlank(strFirstNonBlank)) {
                        strFirstNonBlank = cloudConfig3.getTargetBrand();
                    }
                    String str9 = strFirstNonBlank;
                    bydGeekApi.setVehicleContext(str9, str9, this.idType);
                    strFirstNonBlank2 = firstNonBlank(jSONObjectPickVehicle, "outModelType", "cCarType", "autoModel", "model", "modelName");
                    String string4 = StringsKt.trim((CharSequence) new Regex("[0-9]+$").replace(strFirstNonBlank2, "")).toString();
                    String strFirstNonBlank7 = firstNonBlank(jSONObjectPickVehicle, "autoPlate", "plate", "licensePlate", "carPlate");
                    strFirstNonBlank3 = firstNonBlank(jSONObjectPickVehicle, "autoAlias");
                    String strFirstNonBlank8 = firstNonBlank(jSONObjectPickVehicle, "diFansVehicleImg", "vehicleImg", "imageUrl");
                    strFirstNonBlank4 = firstNonBlank(jSONObjectPickVehicle, "vin");
                    if (StringsKt.isBlank(strFirstNonBlank4)) {
                        strFirstNonBlank4 = cloudConfig3.getVin();
                    }
                    String str10 = strFirstNonBlank4;
                    String strOptString2 = jSONObjectPickVehicle.optString("vehicleState");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    intOrNull = StringsKt.toIntOrNull(strOptString2);
                    MutableStateFlow<VehicleState> mutable2 = getMutable();
                    VehicleState value2 = getMutable().getValue();
                    str = string4;
                    if (!StringsKt.isBlank(str)) {
                        strFirstNonBlank2 = str;
                    }
                    str2 = strFirstNonBlank2;
                    if (!StringsKt.isBlank(str2)) {
                        strFirstNonBlank3 = str2;
                    }
                    modelName = strFirstNonBlank3;
                    if (StringsKt.isBlank(modelName)) {
                        modelName = getMutable().getValue().getModelName();
                    }
                    String str11 = modelName;
                    plate = strFirstNonBlank7;
                    if (StringsKt.isBlank(plate)) {
                        plate = getMutable().getValue().getPlate();
                    }
                    String str12 = plate;
                    imageUrl = strFirstNonBlank8;
                    if (StringsKt.isBlank(imageUrl)) {
                        imageUrl = getMutable().getValue().getImageUrl();
                    }
                    String str13 = imageUrl;
                    vin2 = str10;
                    if (StringsKt.isBlank(vin2)) {
                        vin2 = getMutable().getValue().getVin();
                    }
                    String str14 = vin2;
                    if (intOrNull == null) {
                        if (intOrNull == null) {
                        }
                        z = true;
                    } else {
                        z = locked;
                    }
                    mutable2.setValue(VehicleState.copy$default(value2, str11, str12, str13, str14, false, z, null, false, false, false, 0, 0, false, 0.0d, false, 0.0d, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, 0.0d, 0.0d, 0L, 536870864, null));
                }
                this.vehicleLoaded = true;
                cloudConfig2 = cloudConfig3;
            }
            return coroutine_suspended;
        }
        vin = getMutable().getValue().getVin();
        if (StringsKt.isBlank(vin)) {
            return cloudConfig2.getVin();
        }
        return vin;
    }

    private final JSONObject pickVehicle(JSONArray list, String vin) {
        if (!StringsKt.isBlank(vin)) {
            int length = list.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = list.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && StringsKt.equals(firstNonBlank(jSONObjectOptJSONObject, "vin"), vin, true)) {
                    return jSONObjectOptJSONObject;
                }
            }
        }
        return list.optJSONObject(0);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fd A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:14:0x003a, B:42:0x00e7, B:44:0x00fd, B:46:0x011a, B:45:0x0103, B:19:0x005b, B:38:0x00ca, B:22:0x006d, B:34:0x00a4, B:30:0x008f), top: B:63:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0103 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:14:0x003a, B:42:0x00e7, B:44:0x00fd, B:46:0x011a, B:45:0x0103, B:19:0x005b, B:38:0x00ca, B:22:0x006d, B:34:0x00a4, B:30:0x008f), top: B:63:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.byd.lite.data.CarDataSource
    public Object refresh(Continuation<? super Unit> continuation) {
        C03421 c03421;
        Object objM8661constructorimpl;
        Throwable thM8664exceptionOrNullimpl;
        String message;
        String message2;
        CloudConfig cloudConfig;
        CloudCarDataSource cloudCarDataSource;
        BydGeekApi bydGeekApi;
        String str;
        String str2;
        CloudCarDataSource cloudCarDataSource2;
        JSONObject jSONObject;
        if (continuation instanceof C03421) {
            c03421 = (C03421) continuation;
            if ((c03421.label & Integer.MIN_VALUE) != 0) {
                c03421.label -= Integer.MIN_VALUE;
            } else {
                c03421 = new C03421(continuation);
            }
        } else {
            c03421 = new C03421(continuation);
        }
        Object fullStatus = c03421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03421.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(fullStatus);
                CloudConfig cloudConfigInvoke = this.configProvider.invoke();
                if (!cloudConfigInvoke.isComplete()) {
                    this.lastError = "云端未配置";
                    return Unit.INSTANCE;
                }
                Result.Companion companion = Result.INSTANCE;
                CloudCarDataSource cloudCarDataSource3 = this;
                c03421.L$0 = cloudConfigInvoke;
                c03421.L$1 = this;
                c03421.label = 1;
                Object objEnsureVehicle = ensureVehicle(cloudConfigInvoke, c03421);
                if (objEnsureVehicle != coroutine_suspended) {
                    cloudConfig = cloudConfigInvoke;
                    fullStatus = objEnsureVehicle;
                    cloudCarDataSource = this;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                cloudCarDataSource = (CloudCarDataSource) c03421.L$1;
                CloudConfig cloudConfig2 = (CloudConfig) c03421.L$0;
                ResultKt.throwOnFailure(fullStatus);
                cloudConfig = cloudConfig2;
            } else {
                if (i == 2) {
                    BydGeekApi bydGeekApi2 = (BydGeekApi) c03421.L$4;
                    String str3 = (String) c03421.L$3;
                    CloudCarDataSource cloudCarDataSource4 = (CloudCarDataSource) c03421.L$1;
                    cloudConfig = (CloudConfig) c03421.L$0;
                    ResultKt.throwOnFailure(fullStatus);
                    bydGeekApi = bydGeekApi2;
                    cloudCarDataSource = cloudCarDataSource4;
                    str = str3;
                    int i2 = cloudCarDataSource.idType;
                    c03421.L$0 = SpillingKt.nullOutSpilledVariable(cloudConfig);
                    c03421.L$1 = cloudCarDataSource;
                    c03421.L$2 = str;
                    c03421.L$3 = null;
                    c03421.L$4 = null;
                    c03421.label = 3;
                    fullStatus = bydGeekApi.getFullStatus(str, (BydSession) fullStatus, i2, c03421);
                    if (fullStatus != coroutine_suspended) {
                        str2 = str;
                        cloudCarDataSource2 = cloudCarDataSource;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c03421.L$2;
                cloudCarDataSource2 = (CloudCarDataSource) c03421.L$1;
                ResultKt.throwOnFailure(fullStatus);
            }
            jSONObject = (JSONObject) fullStatus;
            CloudObservation.record(jSONObject, str2);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            cloudCarDataSource2.rawStatus = string;
            if (jSONObject.length() == 0) {
                cloudCarDataSource2.lastError = "车况返回为空";
            } else {
                cloudCarDataSource2.getMutable().setValue(CloudCarDataSourceKt.toVehicleState(jSONObject, cloudCarDataSource2.getMutable().getValue()));
                cloudCarDataSource2.lastError = null;
            }
            objM8661constructorimpl = Result.m8661constructorimpl(Unit.INSTANCE);
            thM8664exceptionOrNullimpl = Result.m8664exceptionOrNullimpl(objM8661constructorimpl);
            if (thM8664exceptionOrNullimpl != null) {
                message = thM8664exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "刷新失败";
                }
                this.lastError = message;
                Log.w("BYDLite", "refresh failed", thM8664exceptionOrNullimpl);
                if ((thM8664exceptionOrNullimpl instanceof BydGeekApi.ApiException) && (message2 = thM8664exceptionOrNullimpl.getMessage()) != null && StringsKt.contains$default((CharSequence) message2, (CharSequence) "登录", false, 2, (Object) null)) {
                    this.session = new BydSession(null, null, null, null, 15, null);
                    this.vehicleLoaded = false;
                    CloudConfigStore.INSTANCE.clearSession(this.context);
                }
            }
            return Unit.INSTANCE;
            String str4 = (String) fullStatus;
            BydGeekApi bydGeekApiClient = cloudCarDataSource.client(cloudConfig);
            c03421.L$0 = SpillingKt.nullOutSpilledVariable(cloudConfig);
            c03421.L$1 = cloudCarDataSource;
            c03421.L$2 = SpillingKt.nullOutSpilledVariable(str4);
            c03421.L$3 = str4;
            c03421.L$4 = bydGeekApiClient;
            c03421.label = 2;
            Object objEnsureSession = cloudCarDataSource.ensureSession(c03421);
            if (objEnsureSession != coroutine_suspended) {
                bydGeekApi = bydGeekApiClient;
                fullStatus = objEnsureSession;
                str = str4;
                int i3 = cloudCarDataSource.idType;
                c03421.L$0 = SpillingKt.nullOutSpilledVariable(cloudConfig);
                c03421.L$1 = cloudCarDataSource;
                c03421.L$2 = str;
                c03421.L$3 = null;
                c03421.L$4 = null;
                c03421.label = 3;
                fullStatus = bydGeekApi.getFullStatus(str, (BydSession) fullStatus, i3, c03421);
                if (fullStatus != coroutine_suspended) {
                    str2 = str;
                    cloudCarDataSource2 = cloudCarDataSource;
                    jSONObject = (JSONObject) fullStatus;
                    CloudObservation.record(jSONObject, str2);
                    String string2 = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    cloudCarDataSource2.rawStatus = string2;
                    if (jSONObject.length() == 0) {
                        cloudCarDataSource2.lastError = "车况返回为空";
                    } else {
                        cloudCarDataSource2.getMutable().setValue(CloudCarDataSourceKt.toVehicleState(jSONObject, cloudCarDataSource2.getMutable().getValue()));
                        cloudCarDataSource2.lastError = null;
                    }
                    objM8661constructorimpl = Result.m8661constructorimpl(Unit.INSTANCE);
                    thM8664exceptionOrNullimpl = Result.m8664exceptionOrNullimpl(objM8661constructorimpl);
                    if (thM8664exceptionOrNullimpl != null) {
                        message = thM8664exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "刷新失败";
                        }
                        this.lastError = message;
                        Log.w("BYDLite", "refresh failed", thM8664exceptionOrNullimpl);
                        if (thM8664exceptionOrNullimpl instanceof BydGeekApi.ApiException) {
                            this.session = new BydSession(null, null, null, null, 15, null);
                            this.vehicleLoaded = false;
                            CloudConfigStore.INSTANCE.clearSession(this.context);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8661constructorimpl = Result.m8661constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0169  */
    /* JADX WARN: Code duplicated, block: B:61:0x0197 A[Catch: all -> 0x01f8, TryCatch #4 {all -> 0x01f8, blocks: (B:59:0x016b, B:61:0x0197, B:63:0x01f3, B:62:0x01b6), top: B:96:0x016b }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01b6 A[Catch: all -> 0x01f8, TryCatch #4 {all -> 0x01f8, blocks: (B:59:0x016b, B:61:0x0197, B:63:0x01f3, B:62:0x01b6), top: B:96:0x016b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0220  */
    /* JADX WARN: Code duplicated, block: B:85:0x0242  */
    @Override // com.byd.lite.data.CarDataSource
    public Object send(ControlCommand controlCommand, JSONObject jSONObject, Continuation<? super ControlResult> continuation) {
        C03431 c03431;
        ControlCommand controlCommand2;
        CloudConfig cloudConfig;
        JSONObject jSONObject2;
        String str;
        ControlCommand controlCommand3;
        JSONObject jSONObjectControlParamsFor;
        Object objEnsureSession;
        CloudCarDataSource cloudCarDataSource;
        String str2;
        ControlCommand controlCommand4;
        BydGeekApi bydGeekApi;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        ControlCommand controlCommand5;
        Object objControl$default;
        Object objM8661constructorimpl;
        Throwable thM8664exceptionOrNullimpl;
        String message;
        JSONObject jSONObject5;
        ControlResult.Failure failure;
        CloudCarDataSource cloudCarDataSource2 = this;
        if (continuation instanceof C03431) {
            c03431 = (C03431) continuation;
            if ((c03431.label & Integer.MIN_VALUE) != 0) {
                c03431.label -= Integer.MIN_VALUE;
            } else {
                c03431 = cloudCarDataSource2.new C03431(continuation);
            }
        } else {
            c03431 = cloudCarDataSource2.new C03431(continuation);
        }
        C03431 c03432 = c03431;
        Object obj = c03432.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03432.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CloudConfig cloudConfigInvoke = cloudCarDataSource2.configProvider.invoke();
            if (!cloudConfigInvoke.isComplete()) {
                return new ControlResult.Failure("云端未配置：请到「设置 → 云端登录」填写");
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                controlCommand2 = controlCommand;
                try {
                    c03432.L$0 = controlCommand2;
                    c03432.L$1 = jSONObject;
                    c03432.L$2 = cloudConfigInvoke;
                    c03432.L$3 = cloudCarDataSource2;
                    c03432.label = 1;
                    Object objEnsureVehicle = cloudCarDataSource2.ensureVehicle(cloudConfigInvoke, c03432);
                    if (objEnsureVehicle != coroutine_suspended) {
                        cloudConfig = cloudConfigInvoke;
                        obj = objEnsureVehicle;
                        jSONObject2 = jSONObject;
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    th = th;
                    str = "control ";
                    controlCommand3 = controlCommand2;
                }
            } catch (Throwable th2) {
                th = th2;
                controlCommand2 = controlCommand;
                str = "control ";
                controlCommand3 = controlCommand2;
            }
        } else {
            if (i == 1) {
                cloudCarDataSource2 = (CloudCarDataSource) c03432.L$3;
                CloudConfig cloudConfig2 = (CloudConfig) c03432.L$2;
                jSONObject2 = (JSONObject) c03432.L$1;
                ControlCommand controlCommand6 = (ControlCommand) c03432.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    cloudConfig = cloudConfig2;
                    controlCommand2 = controlCommand6;
                } catch (Throwable th3) {
                    th = th3;
                    str = "control ";
                    controlCommand3 = controlCommand6;
                }
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    controlCommand3 = (ControlCommand) c03432.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objControl$default = obj;
                        str = "control ";
                        try {
                            jSONObject5 = (JSONObject) objControl$default;
                            Log.w("BYDLite", str + controlCommand3.getType() + " -> " + jSONObject5);
                            if (Intrinsics.areEqual(jSONObject5.optString("code"), "0")) {
                                failure = new ControlResult.Success(controlCommand3.getLabel() + " 已完成");
                            } else {
                                failure = new ControlResult.Failure(controlCommand3.getLabel() + " 失败：" + jSONObject5.optString("message") + " (" + jSONObject5.optString("code") + ")");
                            }
                            objM8661constructorimpl = Result.m8661constructorimpl(failure);
                        } catch (Throwable th4) {
                            th = th4;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM8661constructorimpl = Result.m8661constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str = "control ";
                    }
                    thM8664exceptionOrNullimpl = Result.m8664exceptionOrNullimpl(objM8661constructorimpl);
                    if (thM8664exceptionOrNullimpl == null) {
                        return objM8661constructorimpl;
                    }
                    Log.w("BYDLite", str + controlCommand3.getType() + " exception", thM8664exceptionOrNullimpl);
                    message = thM8664exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = "网络错误";
                    }
                    return new ControlResult.Failure(message);
                }
                BydGeekApi bydGeekApi2 = (BydGeekApi) c03432.L$6;
                JSONObject jSONObject6 = (JSONObject) c03432.L$5;
                String str3 = (String) c03432.L$4;
                cloudCarDataSource = (CloudCarDataSource) c03432.L$3;
                cloudConfig = (CloudConfig) c03432.L$2;
                jSONObject4 = (JSONObject) c03432.L$1;
                ControlCommand controlCommand7 = (ControlCommand) c03432.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    bydGeekApi = bydGeekApi2;
                    str2 = str3;
                    objEnsureSession = obj;
                    controlCommand4 = controlCommand7;
                    jSONObject3 = jSONObject6;
                    try {
                        BydSession bydSession = (BydSession) objEnsureSession;
                        String type = controlCommand4.getType();
                        try {
                            int i2 = cloudCarDataSource.idType;
                            c03432.L$0 = controlCommand4;
                            c03432.L$1 = SpillingKt.nullOutSpilledVariable(jSONObject4);
                            c03432.L$2 = SpillingKt.nullOutSpilledVariable(cloudConfig);
                            c03432.L$3 = SpillingKt.nullOutSpilledVariable(cloudCarDataSource);
                            c03432.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                            c03432.L$5 = SpillingKt.nullOutSpilledVariable(jSONObject3);
                            c03432.L$6 = null;
                            c03432.label = 3;
                            controlCommand5 = controlCommand4;
                            str = "control ";
                            try {
                                objControl$default = BydGeekApi.control$default(bydGeekApi, bydSession, str2, type, jSONObject3, null, null, i2, c03432, 48, null);
                                if (objControl$default != coroutine_suspended) {
                                    controlCommand3 = controlCommand5;
                                    jSONObject5 = (JSONObject) objControl$default;
                                    Log.w("BYDLite", str + controlCommand3.getType() + " -> " + jSONObject5);
                                    if (Intrinsics.areEqual(jSONObject5.optString("code"), "0")) {
                                        failure = new ControlResult.Success(controlCommand3.getLabel() + " 已完成");
                                    } else {
                                        failure = new ControlResult.Failure(controlCommand3.getLabel() + " 失败：" + jSONObject5.optString("message") + " (" + jSONObject5.optString("code") + ")");
                                    }
                                    objM8661constructorimpl = Result.m8661constructorimpl(failure);
                                    thM8664exceptionOrNullimpl = Result.m8664exceptionOrNullimpl(objM8661constructorimpl);
                                    if (thM8664exceptionOrNullimpl == null) {
                                        return objM8661constructorimpl;
                                    }
                                    Log.w("BYDLite", str + controlCommand3.getType() + " exception", thM8664exceptionOrNullimpl);
                                    message = thM8664exceptionOrNullimpl.getMessage();
                                    if (message == null) {
                                        message = "网络错误";
                                    }
                                    return new ControlResult.Failure(message);
                                }
                                return coroutine_suspended;
                            } catch (Throwable th6) {
                                th = th6;
                                controlCommand3 = controlCommand5;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            controlCommand5 = controlCommand4;
                            str = "control ";
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        controlCommand5 = controlCommand4;
                        str = r8;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    str = "control ";
                    controlCommand3 = controlCommand7;
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            objM8661constructorimpl = Result.m8661constructorimpl(ResultKt.createFailure(th));
            thM8664exceptionOrNullimpl = Result.m8664exceptionOrNullimpl(objM8661constructorimpl);
            if (thM8664exceptionOrNullimpl == null) {
                return objM8661constructorimpl;
            }
            Log.w("BYDLite", str + controlCommand3.getType() + " exception", thM8664exceptionOrNullimpl);
            message = thM8664exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "网络错误";
            }
            return new ControlResult.Failure(message);
        }
        String str4 = (String) obj;
        if (jSONObject2 == null) {
            try {
                jSONObjectControlParamsFor = CloudCarDataSourceKt.controlParamsFor(controlCommand2, cloudCarDataSource2.context);
            } catch (Throwable th10) {
                th = th10;
                controlCommand3 = controlCommand2;
                str = "control ";
            }
        } else {
            jSONObjectControlParamsFor = jSONObject2;
        }
        BydGeekApi bydGeekApiClient = cloudCarDataSource2.client(cloudConfig);
        c03432.L$0 = controlCommand2;
        c03432.L$1 = SpillingKt.nullOutSpilledVariable(jSONObject2);
        c03432.L$2 = SpillingKt.nullOutSpilledVariable(cloudConfig);
        c03432.L$3 = cloudCarDataSource2;
        c03432.L$4 = str4;
        c03432.L$5 = jSONObjectControlParamsFor;
        c03432.L$6 = bydGeekApiClient;
        c03432.label = 2;
        objEnsureSession = cloudCarDataSource2.ensureSession(c03432);
        if (objEnsureSession != coroutine_suspended) {
            JSONObject jSONObject7 = jSONObject2;
            cloudCarDataSource = cloudCarDataSource2;
            str2 = str4;
            controlCommand4 = controlCommand2;
            bydGeekApi = bydGeekApiClient;
            jSONObject3 = jSONObjectControlParamsFor;
            jSONObject4 = jSONObject7;
            BydSession bydSession2 = (BydSession) objEnsureSession;
            String type2 = controlCommand4.getType();
            int i3 = cloudCarDataSource.idType;
            c03432.L$0 = controlCommand4;
            c03432.L$1 = SpillingKt.nullOutSpilledVariable(jSONObject4);
            c03432.L$2 = SpillingKt.nullOutSpilledVariable(cloudConfig);
            c03432.L$3 = SpillingKt.nullOutSpilledVariable(cloudCarDataSource);
            c03432.L$4 = SpillingKt.nullOutSpilledVariable(str2);
            c03432.L$5 = SpillingKt.nullOutSpilledVariable(jSONObject3);
            c03432.L$6 = null;
            c03432.label = 3;
            controlCommand5 = controlCommand4;
            str = "control ";
            objControl$default = BydGeekApi.control$default(bydGeekApi, bydSession2, str2, type2, jSONObject3, null, null, i3, c03432, 48, null);
            if (objControl$default != coroutine_suspended) {
                controlCommand3 = controlCommand5;
                jSONObject5 = (JSONObject) objControl$default;
                Log.w("BYDLite", str + controlCommand3.getType() + " -> " + jSONObject5);
                if (Intrinsics.areEqual(jSONObject5.optString("code"), "0")) {
                    failure = new ControlResult.Success(controlCommand3.getLabel() + " 已完成");
                } else {
                    failure = new ControlResult.Failure(controlCommand3.getLabel() + " 失败：" + jSONObject5.optString("message") + " (" + jSONObject5.optString("code") + ")");
                }
                objM8661constructorimpl = Result.m8661constructorimpl(failure);
                thM8664exceptionOrNullimpl = Result.m8664exceptionOrNullimpl(objM8661constructorimpl);
                if (thM8664exceptionOrNullimpl == null) {
                    return objM8661constructorimpl;
                }
                Log.w("BYDLite", str + controlCommand3.getType() + " exception", thM8664exceptionOrNullimpl);
                message = thM8664exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "网络错误";
                }
                return new ControlResult.Failure(message);
            }
        }
        return coroutine_suspended;
    }
}
