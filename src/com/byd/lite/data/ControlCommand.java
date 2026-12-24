package com.byd.lite.data;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.byd.lite.ui.ac.AcScheduleEngine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\b\u0086\u0081\u0002\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001'B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006("}, d2 = {"Lcom/byd/lite/data/ControlCommand;", "", "id", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "label", "group", "Lcom/byd/lite/data/ControlGroup;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/data/ControlGroup;)V", "getId", "()Ljava/lang/String;", "getType", "getLabel", "getGroup", "()Lcom/byd/lite/data/ControlGroup;", AcScheduleEngine.ACTION_LOCK, AcScheduleEngine.ACTION_UNLOCK, AcScheduleEngine.ACTION_AC_ON, "AC_OFF", "SEAT_HEAT", "SEAT_VENT", "WARM_BATTERY", "WINDOW_CLOSE", "WINDOW_OPEN", "SKY_VENT", "TRUNK_OPEN", "TRUNK_CLOSE", "CHARGE_L_OPEN", "CHARGE_L_CLOSE", "CHARGE_R_OPEN", "CHARGE_R_CLOSE", "WING_OPEN", "WING_CLOSE", "FRONT_HATCH_OPEN", "FRONT_HATCH_CLOSE", "SHUTDOWN", "FLASH", "FIND_CAR", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public enum ControlCommand {
    LOCK("1002", "LOCKDOOR", "车门上锁", ControlGroup.LOCKING),
    UNLOCK("1001", "OPENDOOR", "车门解锁", ControlGroup.LOCKING),
    AC_ON("1003", "OPENAIR", "开启空调", ControlGroup.CLIMATE),
    AC_OFF("1030", "CLOSEAIR", "关闭空调", ControlGroup.CLIMATE),
    SEAT_HEAT("1013", "VENTILATIONHEATING", "座椅加热", ControlGroup.CLIMATE),
    SEAT_VENT("1012", "VENTILATIONHEATING", "座椅通风", ControlGroup.CLIMATE),
    WARM_BATTERY("1027", "WARMBATTERY", "电池预热", ControlGroup.CLIMATE),
    WINDOW_CLOSE("1007", "CLOSEWINDOW", "关闭车窗", ControlGroup.WINDOW),
    WINDOW_OPEN("1028", "DOWNWINDOW", "开启车窗", ControlGroup.WINDOW),
    SKY_VENT("1029", "OPENAIR", "天窗透气", ControlGroup.WINDOW),
    TRUNK_OPEN("1019", "OPENTRUNK", "开后备箱", ControlGroup.TRUNK),
    TRUNK_CLOSE("1020", "CLOSETRUNK", "关后备箱", ControlGroup.TRUNK),
    CHARGE_L_OPEN("1031", "CHARGINGCOVER", "开左充电口", ControlGroup.CHARGE),
    CHARGE_L_CLOSE("1032", "CHARGINGCOVER", "关左充电口", ControlGroup.CHARGE),
    CHARGE_R_OPEN("1033", "CHARGINGCOVER", "开右充电口", ControlGroup.CHARGE),
    CHARGE_R_CLOSE("1034", "CHARGINGCOVER", "关右充电口", ControlGroup.CHARGE),
    WING_OPEN("1043", "BUTTERFLY_WING_DOOR", "开蝶翼门", ControlGroup.WING),
    WING_CLOSE("1044", "BUTTERFLY_WING_DOOR", "关蝶翼门", ControlGroup.WING),
    FRONT_HATCH_OPEN("1041", "FRONTHATCH", "开前舱盖", ControlGroup.HATCH),
    FRONT_HATCH_CLOSE("1042", "FRONTHATCH", "关前舱盖", ControlGroup.HATCH),
    SHUTDOWN("1009", "CLOSEAIR", "车辆熄火", ControlGroup.POWER),
    FLASH("1010", "FLASHLIGHTNOWHISTLE", "闪灯", ControlGroup.FIND),
    FIND_CAR("1005", "FINDCAR", "闪灯鸣笛", ControlGroup.FIND);

    private static final Map<String, ControlCommand> byId;
    private final ControlGroup group;
    private final String id;
    private final String label;
    private final String type;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ControlCommand> getEntries() {
        return $ENTRIES;
    }

    ControlCommand(String str, String str2, String str3, ControlGroup controlGroup) {
        this.id = str;
        this.type = str2;
        this.label = str3;
        this.group = controlGroup;
    }

    public final String getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ControlGroup getGroup() {
        return this.group;
    }

    static {
        EnumEntries<ControlCommand> entries = getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
        for (ControlCommand controlCommand : entries) {
            linkedHashMap.put(controlCommand.id, controlCommand);
        }
        byId = linkedHashMap;
    }

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/byd/lite/data/ControlCommand$Companion;", "", "<init>", "()V", "byId", "", "", "Lcom/byd/lite/data/ControlCommand;", "fromId", "id", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ControlCommand fromId(String id) {
            if (id != null) {
                return (ControlCommand) ControlCommand.byId.get(id);
            }
            return null;
        }
    }
}
