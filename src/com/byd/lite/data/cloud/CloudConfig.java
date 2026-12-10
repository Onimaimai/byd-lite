package com.byd.lite.data.cloud;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CloudConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b3\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0014HÆ\u0003J\t\u0010B\u001a\u00020\u0016HÆ\u0003J\t\u0010C\u001a\u00020\u0014HÆ\u0003JÇ\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0014HÆ\u0001J\u0014\u0010E\u001a\u00020\u00162\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010G\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010H\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0017\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0011\u00100\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b0\u0010.Ê\u0001\f\bJ\u0012\b\bK\u0012\u0004\b\u0003\u0010\u0002¨\u0006I"}, d2 = {"Lcom/byd/lite/data/cloud/CloudConfig;", "", "baseUrl", "", HintConstants.AUTOFILL_HINT_USERNAME, HintConstants.AUTOFILL_HINT_PASSWORD, "vin", "imeiMd5", "appChannel", "innerVersion", "appVersion", "imei", "mobileBrand", "mobileModel", "osType", "osVersion", "controlOsVersion", "targetBrand", "vehicleBrand", "identifierType", "", "pollEnabled", "", "pollIntervalSec", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZI)V", "getBaseUrl", "()Ljava/lang/String;", "getUsername", "getPassword", "getVin", "getImeiMd5", "getAppChannel", "getInnerVersion", "getAppVersion", "getImei", "getMobileBrand", "getMobileModel", "getOsType", "getOsVersion", "getControlOsVersion", "getTargetBrand", "getVehicleBrand", "getIdentifierType", "()I", "getPollEnabled", "()Z", "getPollIntervalSec", "isComplete", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class CloudConfig {
    public static final int $stable = 0;
    private final String appChannel;
    private final String appVersion;
    private final String baseUrl;
    private final String controlOsVersion;
    private final int identifierType;
    private final String imei;
    private final String imeiMd5;
    private final String innerVersion;
    private final String mobileBrand;
    private final String mobileModel;
    private final String osType;
    private final String osVersion;
    private final String password;
    private final boolean pollEnabled;
    private final int pollIntervalSec;
    private final String targetBrand;
    private final String username;
    private final String vehicleBrand;
    private final String vin;

    public CloudConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 0, 524287, null);
    }

    public static /* synthetic */ CloudConfig copy$default(CloudConfig cloudConfig, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i, boolean z, int i2, int i3, Object obj) {
        int i4;
        boolean z2;
        String str17 = (i3 & 1) != 0 ? cloudConfig.baseUrl : str;
        String str18 = (i3 & 2) != 0 ? cloudConfig.username : str2;
        String str19 = (i3 & 4) != 0 ? cloudConfig.password : str3;
        String str20 = (i3 & 8) != 0 ? cloudConfig.vin : str4;
        String str21 = (i3 & 16) != 0 ? cloudConfig.imeiMd5 : str5;
        String str22 = (i3 & 32) != 0 ? cloudConfig.appChannel : str6;
        String str23 = (i3 & 64) != 0 ? cloudConfig.innerVersion : str7;
        String str24 = (i3 & 128) != 0 ? cloudConfig.appVersion : str8;
        String str25 = (i3 & 256) != 0 ? cloudConfig.imei : str9;
        String str26 = (i3 & 512) != 0 ? cloudConfig.mobileBrand : str10;
        String str27 = (i3 & 1024) != 0 ? cloudConfig.mobileModel : str11;
        String str28 = (i3 & 2048) != 0 ? cloudConfig.osType : str12;
        String str29 = (i3 & 4096) != 0 ? cloudConfig.osVersion : str13;
        String str30 = (i3 & 8192) != 0 ? cloudConfig.controlOsVersion : str14;
        String str31 = str17;
        String str32 = (i3 & 16384) != 0 ? cloudConfig.targetBrand : str15;
        String str33 = (i3 & 32768) != 0 ? cloudConfig.vehicleBrand : str16;
        int i5 = (i3 & 65536) != 0 ? cloudConfig.identifierType : i;
        boolean z3 = (i3 & 131072) != 0 ? cloudConfig.pollEnabled : z;
        if ((i3 & 262144) != 0) {
            z2 = z3;
            i4 = cloudConfig.pollIntervalSec;
        } else {
            i4 = i2;
            z2 = z3;
        }
        return cloudConfig.copy(str31, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str32, str33, i5, z2, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMobileBrand() {
        return this.mobileBrand;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMobileModel() {
        return this.mobileModel;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOsType() {
        return this.osType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getControlOsVersion() {
        return this.controlOsVersion;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTargetBrand() {
        return this.targetBrand;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getVehicleBrand() {
        return this.vehicleBrand;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getIdentifierType() {
        return this.identifierType;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getPollEnabled() {
        return this.pollEnabled;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getPollIntervalSec() {
        return this.pollIntervalSec;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImeiMd5() {
        return this.imeiMd5;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAppChannel() {
        return this.appChannel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInnerVersion() {
        return this.innerVersion;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getImei() {
        return this.imei;
    }

    public final CloudConfig copy(String baseUrl, String username, String password, String vin, String imeiMd5, String appChannel, String innerVersion, String appVersion, String imei, String mobileBrand, String mobileModel, String osType, String osVersion, String controlOsVersion, String targetBrand, String vehicleBrand, int identifierType, boolean pollEnabled, int pollIntervalSec) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(imeiMd5, "imeiMd5");
        Intrinsics.checkNotNullParameter(appChannel, "appChannel");
        Intrinsics.checkNotNullParameter(innerVersion, "innerVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(imei, "imei");
        Intrinsics.checkNotNullParameter(mobileBrand, "mobileBrand");
        Intrinsics.checkNotNullParameter(mobileModel, "mobileModel");
        Intrinsics.checkNotNullParameter(osType, "osType");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(controlOsVersion, "controlOsVersion");
        Intrinsics.checkNotNullParameter(targetBrand, "targetBrand");
        Intrinsics.checkNotNullParameter(vehicleBrand, "vehicleBrand");
        return new CloudConfig(baseUrl, username, password, vin, imeiMd5, appChannel, innerVersion, appVersion, imei, mobileBrand, mobileModel, osType, osVersion, controlOsVersion, targetBrand, vehicleBrand, identifierType, pollEnabled, pollIntervalSec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudConfig)) {
            return false;
        }
        CloudConfig cloudConfig = (CloudConfig) other;
        return Intrinsics.areEqual(this.baseUrl, cloudConfig.baseUrl) && Intrinsics.areEqual(this.username, cloudConfig.username) && Intrinsics.areEqual(this.password, cloudConfig.password) && Intrinsics.areEqual(this.vin, cloudConfig.vin) && Intrinsics.areEqual(this.imeiMd5, cloudConfig.imeiMd5) && Intrinsics.areEqual(this.appChannel, cloudConfig.appChannel) && Intrinsics.areEqual(this.innerVersion, cloudConfig.innerVersion) && Intrinsics.areEqual(this.appVersion, cloudConfig.appVersion) && Intrinsics.areEqual(this.imei, cloudConfig.imei) && Intrinsics.areEqual(this.mobileBrand, cloudConfig.mobileBrand) && Intrinsics.areEqual(this.mobileModel, cloudConfig.mobileModel) && Intrinsics.areEqual(this.osType, cloudConfig.osType) && Intrinsics.areEqual(this.osVersion, cloudConfig.osVersion) && Intrinsics.areEqual(this.controlOsVersion, cloudConfig.controlOsVersion) && Intrinsics.areEqual(this.targetBrand, cloudConfig.targetBrand) && Intrinsics.areEqual(this.vehicleBrand, cloudConfig.vehicleBrand) && this.identifierType == cloudConfig.identifierType && this.pollEnabled == cloudConfig.pollEnabled && this.pollIntervalSec == cloudConfig.pollIntervalSec;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((this.baseUrl.hashCode() * 31) + this.username.hashCode()) * 31) + this.password.hashCode()) * 31) + this.vin.hashCode()) * 31) + this.imeiMd5.hashCode()) * 31) + this.appChannel.hashCode()) * 31) + this.innerVersion.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.imei.hashCode()) * 31) + this.mobileBrand.hashCode()) * 31) + this.mobileModel.hashCode()) * 31) + this.osType.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.controlOsVersion.hashCode()) * 31) + this.targetBrand.hashCode()) * 31) + this.vehicleBrand.hashCode()) * 31) + Integer.hashCode(this.identifierType)) * 31) + Boolean.hashCode(this.pollEnabled)) * 31) + Integer.hashCode(this.pollIntervalSec);
    }

    public String toString() {
        return "CloudConfig(baseUrl=" + this.baseUrl + ", username=" + this.username + ", password=" + this.password + ", vin=" + this.vin + ", imeiMd5=" + this.imeiMd5 + ", appChannel=" + this.appChannel + ", innerVersion=" + this.innerVersion + ", appVersion=" + this.appVersion + ", imei=" + this.imei + ", mobileBrand=" + this.mobileBrand + ", mobileModel=" + this.mobileModel + ", osType=" + this.osType + ", osVersion=" + this.osVersion + ", controlOsVersion=" + this.controlOsVersion + ", targetBrand=" + this.targetBrand + ", vehicleBrand=" + this.vehicleBrand + ", identifierType=" + this.identifierType + ", pollEnabled=" + this.pollEnabled + ", pollIntervalSec=" + this.pollIntervalSec + ")";
    }

    public CloudConfig(String baseUrl, String username, String password, String vin, String imeiMd5, String appChannel, String innerVersion, String appVersion, String imei, String mobileBrand, String mobileModel, String osType, String osVersion, String controlOsVersion, String targetBrand, String vehicleBrand, int i, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(imeiMd5, "imeiMd5");
        Intrinsics.checkNotNullParameter(appChannel, "appChannel");
        Intrinsics.checkNotNullParameter(innerVersion, "innerVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(imei, "imei");
        Intrinsics.checkNotNullParameter(mobileBrand, "mobileBrand");
        Intrinsics.checkNotNullParameter(mobileModel, "mobileModel");
        Intrinsics.checkNotNullParameter(osType, "osType");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(controlOsVersion, "controlOsVersion");
        Intrinsics.checkNotNullParameter(targetBrand, "targetBrand");
        Intrinsics.checkNotNullParameter(vehicleBrand, "vehicleBrand");
        this.baseUrl = baseUrl;
        this.username = username;
        this.password = password;
        this.vin = vin;
        this.imeiMd5 = imeiMd5;
        this.appChannel = appChannel;
        this.innerVersion = innerVersion;
        this.appVersion = appVersion;
        this.imei = imei;
        this.mobileBrand = mobileBrand;
        this.mobileModel = mobileModel;
        this.osType = osType;
        this.osVersion = osVersion;
        this.controlOsVersion = controlOsVersion;
        this.targetBrand = targetBrand;
        this.vehicleBrand = vehicleBrand;
        this.identifierType = i;
        this.pollEnabled = z;
        this.pollIntervalSec = i2;
    }

    public /* synthetic */ CloudConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i, boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "https://dilinksuperappserver-cn.byd.auto" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "" : str5, (i3 & 32) != 0 ? "99" : str6, (i3 & 64) != 0 ? "502" : str7, (i3 & 128) != 0 ? "9.10.2" : str8, (i3 & 256) == 0 ? str9 : "", (i3 & 512) != 0 ? "HUAWEI" : str10, (i3 & 1024) != 0 ? "Mate 70" : str11, (i3 & 2048) != 0 ? "Android" : str12, (i3 & 4096) != 0 ? "15" : str13, (i3 & 8192) != 0 ? "11" : str14, (i3 & 16384) != 0 ? "1" : str15, (i3 & 32768) == 0 ? str16 : "1", (i3 & 65536) != 0 ? 0 : i, (i3 & 131072) != 0 ? true : z, (i3 & 262144) != 0 ? 30 : i2);
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getImeiMd5() {
        return this.imeiMd5;
    }

    public final String getAppChannel() {
        return this.appChannel;
    }

    public final String getInnerVersion() {
        return this.innerVersion;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getImei() {
        return this.imei;
    }

    public final String getMobileBrand() {
        return this.mobileBrand;
    }

    public final String getMobileModel() {
        return this.mobileModel;
    }

    public final String getOsType() {
        return this.osType;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getControlOsVersion() {
        return this.controlOsVersion;
    }

    public final String getTargetBrand() {
        return this.targetBrand;
    }

    public final String getVehicleBrand() {
        return this.vehicleBrand;
    }

    public final int getIdentifierType() {
        return this.identifierType;
    }

    public final boolean getPollEnabled() {
        return this.pollEnabled;
    }

    public final int getPollIntervalSec() {
        return this.pollIntervalSec;
    }

    public final boolean isComplete() {
        return (StringsKt.isBlank(this.baseUrl) || StringsKt.isBlank(this.username) || StringsKt.isBlank(this.password)) ? false : true;
    }
}
