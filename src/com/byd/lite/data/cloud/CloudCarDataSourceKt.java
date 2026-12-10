package com.byd.lite.data.cloud;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.byd.lite.data.ControlCommand;
import com.byd.lite.data.DoorState;
import com.byd.lite.data.VehicleState;
import com.byd.lite.ui.ac.AcSchedule;
import com.byd.lite.ui.ac.AcScheduleStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CloudCarDataSource.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u001a\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007*\u00020\u0001H\u0002\u001a\"\u0010\n\u001a\u00020\u000b*\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002\u001a\u0014\u0010\n\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0002¨\u0006\r"}, d2 = {"controlParamsFor", "Lorg/json/JSONObject;", "command", "Lcom/byd/lite/data/ControlCommand;", "context", "Landroid/content/Context;", "flatten", "", "", "", "toVehicleState", "Lcom/byd/lite/data/VehicleState;", "base", "app"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class CloudCarDataSourceKt {

    /* JADX INFO: compiled from: CloudCarDataSource.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ControlCommand.values().length];
            try {
                iArr[ControlCommand.AC_ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject controlParamsFor(ControlCommand controlCommand, Context context) throws JSONException {
        if (WhenMappings.$EnumSwitchMapping$0[controlCommand.ordinal()] != 1) {
            return null;
        }
        AcSchedule acScheduleLoad = AcScheduleStore.INSTANCE.load(context);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mainSettingTemp", RangesKt.coerceIn(8, 1, 17));
        jSONObject.put("cycleMode", acScheduleLoad.getCycleMode());
        jSONObject.put("remoteMode", 4);
        jSONObject.put("copilotSettingTemp", 0);
        jSONObject.put("timeSpan", 1);
        jSONObject.put("ventilateStatus", 2);
        return jSONObject;
    }

    private static final Map<String, Object> flatten(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        flatten$walk(map, jSONObject);
        return map;
    }

    private static final void flatten$walk(HashMap<String, Object> map, JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                map.putIfAbsent(next, obj);
                flatten$walk(map, (JSONObject) obj);
            } else {
                map.putIfAbsent(next, obj);
            }
        }
    }

    private static final String toVehicleState$raw(Map<String, ? extends Object> map, String str) {
        Object obj = map.get(str);
        if (obj == null || Intrinsics.areEqual(obj, JSONObject.NULL)) {
            return null;
        }
        String string = obj.toString();
        return StringsKt.isBlank(string) ? null : string;
    }

    private static final Double toVehicleState$num(Map<String, ? extends Object> map, String str) {
        Double doubleOrNull;
        String vehicleState$raw = toVehicleState$raw(map, str);
        if (vehicleState$raw != null && (doubleOrNull = StringsKt.toDoubleOrNull(vehicleState$raw)) != null) {
            double dDoubleValue = doubleOrNull.doubleValue();
            if (dDoubleValue > -999.0d && dDoubleValue != -129.0d) {
                return Double.valueOf(dDoubleValue);
            }
        }
        return null;
    }

    private static final int toVehicleState$intOr(Map<String, ? extends Object> map, String str, int i) {
        Double vehicleState$num = toVehicleState$num(map, str);
        return vehicleState$num != null ? (int) vehicleState$num.doubleValue() : i;
    }

    private static final double toVehicleState$dblOr(Map<String, ? extends Object> map, String str, double d) {
        Double vehicleState$num = toVehicleState$num(map, str);
        return vehicleState$num != null ? vehicleState$num.doubleValue() : d;
    }

    private static final boolean toVehicleState$door(Map<String, ? extends Object> map, String str) {
        return Intrinsics.areEqual(toVehicleState$raw(map, str), "1");
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0258 A[EDGE_INSN: B:144:0x0258->B:145:0x025a BREAK  A[LOOP:3: B:138:0x0242->B:218:?]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    private static final VehicleState toVehicleState(Map<String, ? extends Object> map, VehicleState vehicleState) {
        Boolean boolValueOf;
        boolean locked;
        boolean z;
        boolean z2;
        Double doubleOrNull;
        Double doubleOrNull2;
        String str;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        boolean z3;
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"leftFrontDoorLock", "rightFrontDoorLock", "leftRearDoorLock", "rightRearDoorLock"});
        ArrayList arrayList = new ArrayList();
        Iterator it = listListOf.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String vehicleState$raw = toVehicleState$raw(map, (String) it.next());
            Integer intOrNull5 = vehicleState$raw != null ? StringsKt.toIntOrNull(vehicleState$raw) : null;
            if (intOrNull5 != null) {
                arrayList.add(intOrNull5);
            }
        }
        ArrayList arrayList2 = arrayList;
        String vehicleState$raw2 = toVehicleState$raw(map, "vehicleState");
        Integer intOrNull6 = vehicleState$raw2 != null ? StringsKt.toIntOrNull(vehicleState$raw2) : null;
        if (arrayList2.size() == 4) {
            ArrayList arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z3 = true;
                        break;
                    }
                    if (((Number) it2.next()).intValue() == 1) {
                        z3 = false;
                        break;
                    }
                }
            } else {
                z3 = true;
                break;
            }
            boolValueOf = Boolean.valueOf(z3);
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            if (boolValueOf.booleanValue() || ((intOrNull6 != null && intOrNull6.intValue() == 1) || (intOrNull6 != null && intOrNull6.intValue() == 2))) {
                locked = true;
            } else {
                locked = false;
            }
        } else if (intOrNull6 != null) {
            if (intOrNull6.intValue() == 1 || intOrNull6.intValue() == 2) {
                locked = true;
            } else {
                locked = false;
            }
        } else {
            locked = vehicleState.getLocked();
        }
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"leftFrontWindow", "rightFrontWindow", "leftRearWindow", "rightRearWindow"});
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = listListOf2.iterator();
        while (it3.hasNext()) {
            String vehicleState$raw3 = toVehicleState$raw(map, (String) it3.next());
            Integer intOrNull7 = vehicleState$raw3 != null ? StringsKt.toIntOrNull(vehicleState$raw3) : null;
            if (intOrNull7 != null) {
                arrayList4.add(intOrNull7);
            }
        }
        ArrayList arrayList5 = arrayList4;
        if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
            Iterator it4 = arrayList5.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z = false;
                    break;
                }
                if (((Number) it4.next()).intValue() == 2) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        String vehicleState$raw4 = toVehicleState$raw(map, "skylight");
        boolean z4 = (vehicleState$raw4 == null || (intOrNull4 = StringsKt.toIntOrNull(vehicleState$raw4)) == null || intOrNull4.intValue() != 2) ? false : true;
        String vehicleState$raw5 = toVehicleState$raw(map, "chargeState");
        boolean z5 = (vehicleState$raw5 == null || (intOrNull3 = StringsKt.toIntOrNull(vehicleState$raw5)) == null || intOrNull3.intValue() != 1) ? false : true;
        String vehicleState$raw6 = toVehicleState$raw(map, "chargeGunConnectStatus");
        if (vehicleState$raw6 != null && (intOrNull2 = StringsKt.toIntOrNull(vehicleState$raw6)) != null) {
            intOrNull2.intValue();
        }
        String vehicleState$raw7 = toVehicleState$raw(map, NotificationCompat.CATEGORY_STATUS);
        boolean z6 = (vehicleState$raw7 == null || (intOrNull = StringsKt.toIntOrNull(vehicleState$raw7)) == null || intOrNull.intValue() != 1) ? false : true;
        String vehicleState$raw8 = toVehicleState$raw(map, "gpsOnlineStatus");
        Integer intOrNull8 = vehicleState$raw8 != null ? StringsKt.toIntOrNull(vehicleState$raw8) : null;
        String vehicleState$raw9 = toVehicleState$raw(map, "onlineState");
        Integer intOrNull9 = vehicleState$raw9 != null ? StringsKt.toIntOrNull(vehicleState$raw9) : null;
        boolean z7 = intOrNull9 == null ? intOrNull8 == null || intOrNull8.intValue() < 0 || intOrNull8.intValue() == 1 : intOrNull9.intValue() != 2;
        int iCoerceIn = RangesKt.coerceIn(toVehicleState$intOr(map, "elecPercent", vehicleState.getBatteryPercent()), 0, 100);
        int vehicleState$intOr = toVehicleState$intOr(map, "enduranceMileage", toVehicleState$intOr(map, "evEndurance", vehicleState.getRangeKm()));
        List listListOf3 = CollectionsKt.listOf((Object[]) new String[]{"leftFrontTireStatus", "rightFrontTireStatus", "leftRearTireStatus", "rightRearTireStatus"});
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = listListOf3.iterator();
        while (it5.hasNext()) {
            String vehicleState$raw10 = toVehicleState$raw(map, (String) it5.next());
            Integer intOrNull10 = vehicleState$raw10 != null ? StringsKt.toIntOrNull(vehicleState$raw10) : null;
            if (intOrNull10 != null) {
                arrayList6.add(intOrNull10);
            }
        }
        ArrayList arrayList7 = arrayList6;
        if (!arrayList7.isEmpty()) {
            ArrayList arrayList8 = arrayList7;
            if (!(arrayList8 instanceof Collection) || !arrayList8.isEmpty()) {
                Iterator it6 = arrayList8.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        z2 = true;
                        break;
                    }
                    if (((Number) it6.next()).intValue() != 0) {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = true;
                break;
            }
        } else {
            z2 = true;
            break;
        }
        String vehicleState$raw11 = toVehicleState$raw(map, "gpsLatitude");
        String vehicleState$raw12 = toVehicleState$raw(map, "gpsLongitude");
        String str2 = vehicleState$raw11;
        String location = (str2 == null || StringsKt.isBlank(str2) || (str = vehicleState$raw12) == null || StringsKt.isBlank(str)) ? vehicleState.getLocation() : vehicleState$raw11 + ", " + vehicleState$raw12;
        DoorState doorState = new DoorState(toVehicleState$door(map, "leftFrontDoor"), toVehicleState$door(map, "rightFrontDoor"), toVehicleState$door(map, "leftRearDoor"), toVehicleState$door(map, "rightRearDoor"));
        boolean vehicleState$door = toVehicleState$door(map, "trunkLid");
        double d = 0.0d;
        if (z5) {
            double vehicleState$dblOr = toVehicleState$dblOr(map, "rate", 0.0d);
            d = vehicleState$dblOr < 0.0d ? -vehicleState$dblOr : vehicleState$dblOr;
        }
        double d2 = d;
        Double vehicleState$num = toVehicleState$num(map, "mainSettingTemp");
        double dDoubleValue = vehicleState$num != null ? vehicleState$num.doubleValue() : vehicleState.getAcTempC();
        Double vehicleState$num2 = toVehicleState$num(map, "cycleChoice");
        int iDoubleValue = vehicleState$num2 != null ? (int) vehicleState$num2.doubleValue() : vehicleState.getCycleMode();
        double vehicleState$dblOr2 = toVehicleState$dblOr(map, "tempInCar", vehicleState.getInsideTempC());
        double vehicleState$dblOr3 = toVehicleState$dblOr(map, "tempOutCar", vehicleState.getOutsideTempC());
        Double vehicleState$num3 = toVehicleState$num(map, "leftFrontTirepressure");
        double dDoubleValue2 = vehicleState$num3 != null ? vehicleState$num3.doubleValue() : vehicleState.getTireFl();
        Double vehicleState$num4 = toVehicleState$num(map, "rightFrontTirepressure");
        double dDoubleValue3 = vehicleState$num4 != null ? vehicleState$num4.doubleValue() : vehicleState.getTireFr();
        Double vehicleState$num5 = toVehicleState$num(map, "leftRearTirepressure");
        double dDoubleValue4 = vehicleState$num5 != null ? vehicleState$num5.doubleValue() : vehicleState.getTireRl();
        Double vehicleState$num6 = toVehicleState$num(map, "rightRearTirepressure");
        return VehicleState.copy$default(vehicleState, null, null, null, null, z7, locked, doorState, z, vehicleState$door, z4, iCoerceIn, vehicleState$intOr, z5, d2, z6, dDoubleValue, iDoubleValue, vehicleState$dblOr2, vehicleState$dblOr3, z2, dDoubleValue2, dDoubleValue3, dDoubleValue4, vehicleState$num6 != null ? vehicleState$num6.doubleValue() : vehicleState.getTireRr(), toVehicleState$intOr(map, "totalMileage", vehicleState.getOdometerKm()), location, (vehicleState$raw11 == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(vehicleState$raw11)) == null) ? vehicleState.getLat() : doubleOrNull2.doubleValue(), (vehicleState$raw12 == null || (doubleOrNull = StringsKt.toDoubleOrNull(vehicleState$raw12)) == null) ? vehicleState.getLon() : doubleOrNull.doubleValue(), System.currentTimeMillis(), 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VehicleState toVehicleState(JSONObject jSONObject, VehicleState vehicleState) {
        return toVehicleState((Map<String, ? extends Object>) flatten(jSONObject), vehicleState);
    }
}
