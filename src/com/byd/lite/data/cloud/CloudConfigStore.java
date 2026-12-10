package com.byd.lite.data.cloud;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CloudConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\tJ\u0016\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\rJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0011J\u0018\u0010 \u001a\n \"*\u0004\u0018\u00010!0!2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010#\u001a\u00020\u0005H\u0002J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J\u000e\u0010&\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014Ê\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0002¨\u0006'"}, d2 = {"Lcom/byd/lite/data/cloud/CloudConfigStore;", "", "<init>", "()V", "PREF", "", "initialized", "", "value", "Lcom/byd/lite/data/cloud/CloudConfig;", "config", "getConfig", "()Lcom/byd/lite/data/cloud/CloudConfig;", "Lcom/byd/lite/data/cloud/BydSession;", "session", "getSession", "()Lcom/byd/lite/data/cloud/BydSession;", "Lcom/byd/lite/data/cloud/SourceMode;", "mode", "getMode", "()Lcom/byd/lite/data/cloud/SourceMode;", "init", "", "context", "Landroid/content/Context;", "save", "newConfig", "saveSession", "newSession", "clearSession", "setMode", "newMode", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "randomImei", "imeiMd5Of", "imei", "regenerateDeviceIdentity", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CloudConfigStore {
    public static final int $stable = 0;
    private static final String PREF = "byd_lite_cloud";
    private static CloudConfig config;
    private static boolean initialized;
    private static BydSession session;
    public static final CloudConfigStore INSTANCE = new CloudConfigStore();
    private static SourceMode mode = SourceMode.Mock;

    private CloudConfigStore() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        config = new CloudConfig(null, str, str2, str3, str4, null, null, null, null, null, null, null, null, null, null, null, 0, false, 0, 524287, null);
        session = new BydSession(str, str2, str3, str4, 15, 0 == true ? 1 : 0);
    }

    public final CloudConfig getConfig() {
        return config;
    }

    public final BydSession getSession() {
        return session;
    }

    public final SourceMode getMode() {
        return mode;
    }

    public final synchronized void init(Context context) {
        Object objM8649constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        if (initialized) {
            return;
        }
        initialized = true;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREF, 0);
        try {
            Result.Companion companion = Result.INSTANCE;
            CloudConfigStore cloudConfigStore = this;
            String string = sharedPreferences.getString("mode", "Mock");
            Intrinsics.checkNotNull(string);
            objM8649constructorimpl = Result.m8649constructorimpl(SourceMode.valueOf(string));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8649constructorimpl = Result.m8649constructorimpl(ResultKt.createFailure(th));
        }
        SourceMode sourceMode = SourceMode.Mock;
        if (Result.m8655isFailureimpl(objM8649constructorimpl)) {
            objM8649constructorimpl = sourceMode;
        }
        mode = (SourceMode) objM8649constructorimpl;
        String string2 = sharedPreferences.getString("baseUrl", "https://dilinksuperappserver-cn.byd.auto");
        Intrinsics.checkNotNull(string2);
        String string3 = sharedPreferences.getString(HintConstants.AUTOFILL_HINT_USERNAME, "");
        Intrinsics.checkNotNull(string3);
        String string4 = sharedPreferences.getString(HintConstants.AUTOFILL_HINT_PASSWORD, "");
        Intrinsics.checkNotNull(string4);
        String string5 = sharedPreferences.getString("vin", "");
        Intrinsics.checkNotNull(string5);
        String string6 = sharedPreferences.getString("imeiMd5", "");
        Intrinsics.checkNotNull(string6);
        String string7 = sharedPreferences.getString("appChannel", "99");
        Intrinsics.checkNotNull(string7);
        String string8 = sharedPreferences.getString("innerVersion", "502");
        Intrinsics.checkNotNull(string8);
        String string9 = sharedPreferences.getString("appVersion", "9.10.2");
        Intrinsics.checkNotNull(string9);
        String string10 = sharedPreferences.getString("imei", "");
        Intrinsics.checkNotNull(string10);
        String string11 = sharedPreferences.getString("mobileBrand", "HUAWEI");
        Intrinsics.checkNotNull(string11);
        String string12 = sharedPreferences.getString("mobileModel", "Mate 70");
        Intrinsics.checkNotNull(string12);
        String string13 = sharedPreferences.getString("osType", "Android");
        Intrinsics.checkNotNull(string13);
        String string14 = sharedPreferences.getString("osVersion", "15");
        Intrinsics.checkNotNull(string14);
        String string15 = sharedPreferences.getString("controlOsVersion", "11");
        Intrinsics.checkNotNull(string15);
        String string16 = sharedPreferences.getString("targetBrand", "1");
        Intrinsics.checkNotNull(string16);
        String string17 = sharedPreferences.getString("vehicleBrand", "1");
        Intrinsics.checkNotNull(string17);
        CloudConfig cloudConfig = new CloudConfig(string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, sharedPreferences.getInt("identifierType", 0), sharedPreferences.getBoolean("pollEnabled", true), sharedPreferences.getInt("pollIntervalSec", 1));
        config = cloudConfig;
        if (StringsKt.isBlank(cloudConfig.getImei()) || Intrinsics.areEqual(config.getImei(), "BANGCLE01234")) {
            config = CloudConfig.copy$default(config, null, null, null, null, null, null, null, null, randomImei(), null, null, null, null, null, null, null, 0, false, 0, 524031, null);
            sharedPreferences.edit().putString("imei", config.getImei()).apply();
        }
        if (StringsKt.isBlank(config.getImeiMd5())) {
            CloudConfig cloudConfig2 = config;
            config = CloudConfig.copy$default(cloudConfig2, null, null, null, null, imeiMd5Of(cloudConfig2.getImei()), null, null, null, null, null, null, null, null, null, null, null, 0, false, 0, 524271, null);
            sharedPreferences.edit().putString("imeiMd5", config.getImeiMd5()).apply();
        }
        String string18 = sharedPreferences.getString("userId", "");
        Intrinsics.checkNotNull(string18);
        String string19 = sharedPreferences.getString("superId", "");
        Intrinsics.checkNotNull(string19);
        String string20 = sharedPreferences.getString("signToken", "");
        Intrinsics.checkNotNull(string20);
        String string21 = sharedPreferences.getString("encryToken", "");
        Intrinsics.checkNotNull(string21);
        session = new BydSession(string18, string19, string20, string21);
    }

    public final void save(Context context, CloudConfig newConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        config = newConfig;
        prefs(context).edit().putString("baseUrl", newConfig.getBaseUrl()).putString(HintConstants.AUTOFILL_HINT_USERNAME, newConfig.getUsername()).putString(HintConstants.AUTOFILL_HINT_PASSWORD, newConfig.getPassword()).putString("vin", newConfig.getVin()).putString("imeiMd5", newConfig.getImeiMd5()).putString("appChannel", newConfig.getAppChannel()).putString("innerVersion", newConfig.getInnerVersion()).putString("appVersion", newConfig.getAppVersion()).putString("imei", newConfig.getImei()).putString("mobileBrand", newConfig.getMobileBrand()).putString("mobileModel", newConfig.getMobileModel()).putString("osType", newConfig.getOsType()).putString("osVersion", newConfig.getOsVersion()).putString("controlOsVersion", newConfig.getControlOsVersion()).putString("targetBrand", newConfig.getTargetBrand()).putString("vehicleBrand", newConfig.getVehicleBrand()).putInt("identifierType", newConfig.getIdentifierType()).putBoolean("pollEnabled", newConfig.getPollEnabled()).putInt("pollIntervalSec", newConfig.getPollIntervalSec()).apply();
    }

    public final void saveSession(Context context, BydSession newSession) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newSession, "newSession");
        session = newSession;
        prefs(context).edit().putString("userId", newSession.getUserId()).putString("superId", newSession.getSuperId()).putString("signToken", newSession.getSignToken()).putString("encryToken", newSession.getEncryToken()).apply();
    }

    public final void clearSession(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        session = new BydSession(null, null, null, null, 15, null);
        prefs(context).edit().remove("userId").remove("superId").remove("signToken").remove("encryToken").apply();
    }

    public final void setMode(Context context, SourceMode newMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newMode, "newMode");
        mode = newMode;
        prefs(context).edit().putString("mode", mode.name()).apply();
    }

    private final SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREF, 0);
    }

    private final String randomImei() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        StringBuilder sb = new StringBuilder("86");
        for (int i = 0; i < 13; i++) {
            sb.append(threadLocalRandomCurrent.nextInt(10));
        }
        return sb.toString();
    }

    private final String imeiMd5Of(String imei) {
        String upperCase = BydCloudCrypto.INSTANCE.md5Hex(imei).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final CloudConfig regenerateDeviceIdentity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strRandomImei = randomImei();
        CloudConfig cloudConfigCopy$default = CloudConfig.copy$default(config, null, null, null, null, imeiMd5Of(strRandomImei), null, null, null, strRandomImei, null, null, null, null, null, null, null, 0, false, 0, 524015, null);
        config = cloudConfigCopy$default;
        save(context, cloudConfigCopy$default);
        clearSession(context);
        return config;
    }
}
