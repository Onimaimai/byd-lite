package com.byd.lite.data;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SnapshotStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bJ\u0018\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bH\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/byd/lite/data/SnapshotStore;", "", "<init>", "()V", "PREF", "", "KEY", "load", "Lcom/byd/lite/data/VehicleState;", "context", "Landroid/content/Context;", "save", "", "state", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "encode", "Lorg/json/JSONObject;", "s", "decode", "o", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SnapshotStore {
    public static final int $stable = 0;
    public static final SnapshotStore INSTANCE = new SnapshotStore();
    private static final String KEY = "vehicle_state";
    private static final String PREF = "byd_lite_state";

    private SnapshotStore() {
    }

    public final VehicleState load(Context context) {
        Object objM8649constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = prefs(context).getString(KEY, null);
        if (string == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SnapshotStore snapshotStore = this;
            objM8649constructorimpl = Result.m8649constructorimpl(decode(new JSONObject(string)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8649constructorimpl = Result.m8649constructorimpl(ResultKt.createFailure(th));
        }
        return (VehicleState) (Result.m8655isFailureimpl(objM8649constructorimpl) ? null : objM8649constructorimpl);
    }

    public final void save(Context context, VehicleState state) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        prefs(context).edit().putString(KEY, encode(state).toString()).apply();
    }

    private final SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREF, 0);
    }

    private final JSONObject encode(VehicleState s) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("modelName", s.getModelName());
        jSONObject.put("plate", s.getPlate());
        jSONObject.put("imageUrl", s.getImageUrl());
        jSONObject.put("vin", s.getVin());
        jSONObject.put("online", s.getOnline());
        jSONObject.put("locked", s.getLocked());
        jSONObject.put("windowsOpen", s.getWindowsOpen());
        jSONObject.put("trunkOpen", s.getTrunkOpen());
        jSONObject.put("skyWindowOpen", s.getSkyWindowOpen());
        jSONObject.put("batteryPercent", s.getBatteryPercent());
        jSONObject.put("rangeKm", s.getRangeKm());
        jSONObject.put("charging", s.getCharging());
        jSONObject.put("chargePowerKw", s.getChargePowerKw());
        jSONObject.put("acOn", s.getAcOn());
        jSONObject.put("acTempC", s.getAcTempC());
        jSONObject.put("cycleMode", s.getCycleMode());
        jSONObject.put("insideTempC", s.getInsideTempC());
        jSONObject.put("outsideTempC", s.getOutsideTempC());
        jSONObject.put("tirePressureOk", s.getTirePressureOk());
        jSONObject.put("tireFl", s.getTireFl());
        jSONObject.put("tireFr", s.getTireFr());
        jSONObject.put("tireRl", s.getTireRl());
        jSONObject.put("tireRr", s.getTireRr());
        jSONObject.put("odometerKm", s.getOdometerKm());
        jSONObject.put("location", s.getLocation());
        jSONObject.put("lat", s.getLat());
        jSONObject.put("lon", s.getLon());
        jSONObject.put("updatedAt", s.getUpdatedAt());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("fl", s.getDoors().getFrontLeft());
        jSONObject2.put("fr", s.getDoors().getFrontRight());
        jSONObject2.put("rl", s.getDoors().getRearLeft());
        jSONObject2.put("rr", s.getDoors().getRearRight());
        Unit unit = Unit.INSTANCE;
        jSONObject.put("doors", jSONObject2);
        return jSONObject;
    }

    private final VehicleState decode(JSONObject o) {
        JSONObject jSONObjectOptJSONObject = o.optJSONObject("doors");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        String strOptString = o.optString("modelName", "汉 EV");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strOptString2 = o.optString("plate", "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = o.optString("imageUrl", "");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strOptString4 = o.optString("vin", "");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        boolean zOptBoolean = o.optBoolean("online", true);
        boolean zOptBoolean2 = o.optBoolean("locked", true);
        DoorState doorState = new DoorState(jSONObjectOptJSONObject.optBoolean("fl"), jSONObjectOptJSONObject.optBoolean("fr"), jSONObjectOptJSONObject.optBoolean("rl"), jSONObjectOptJSONObject.optBoolean("rr"));
        boolean zOptBoolean3 = o.optBoolean("windowsOpen");
        boolean zOptBoolean4 = o.optBoolean("trunkOpen");
        boolean zOptBoolean5 = o.optBoolean("skyWindowOpen");
        int iOptInt = o.optInt("batteryPercent", 82);
        int iOptInt2 = o.optInt("rangeKm", 512);
        boolean zOptBoolean6 = o.optBoolean("charging");
        double dOptDouble = o.optDouble("chargePowerKw", 0.0d);
        boolean zOptBoolean7 = o.optBoolean("acOn");
        double dOptDouble2 = o.optDouble("acTempC", 24.0d);
        int iOptInt3 = o.optInt("cycleMode", 0);
        double dOptDouble3 = o.optDouble("insideTempC", 27.0d);
        double dOptDouble4 = o.optDouble("outsideTempC", 21.0d);
        boolean zOptBoolean8 = o.optBoolean("tirePressureOk", true);
        double dOptDouble5 = o.optDouble("tireFl", 0.0d);
        double dOptDouble6 = o.optDouble("tireFr", 0.0d);
        double dOptDouble7 = o.optDouble("tireRl", 0.0d);
        double dOptDouble8 = o.optDouble("tireRr", 0.0d);
        int iOptInt4 = o.optInt("odometerKm", 12345);
        String strOptString5 = o.optString("location", "");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        return new VehicleState(strOptString, strOptString2, strOptString3, strOptString4, zOptBoolean, zOptBoolean2, doorState, zOptBoolean3, zOptBoolean4, zOptBoolean5, iOptInt, iOptInt2, zOptBoolean6, dOptDouble, zOptBoolean7, dOptDouble2, iOptInt3, dOptDouble3, dOptDouble4, zOptBoolean8, dOptDouble5, dOptDouble6, dOptDouble7, dOptDouble8, iOptInt4, strOptString5, o.optDouble("lat", 0.0d), o.optDouble("lon", 0.0d), o.optLong("updatedAt", System.currentTimeMillis()));
    }
}
