package com.byd.lite.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/byd/lite/data/ControlGroup;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "LOCKING", "CLIMATE", "WINDOW", "TRUNK", "CHARGE", "WING", "HATCH", "POWER", "FIND", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public enum ControlGroup {
    LOCKING("车锁"),
    CLIMATE("空调"),
    WINDOW("车窗"),
    TRUNK("后备箱"),
    CHARGE("充电口"),
    WING("蝶翼门"),
    HATCH("前舱盖"),
    POWER("动力"),
    FIND("寻车");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String label;

    public static EnumEntries<ControlGroup> getEntries() {
        return $ENTRIES;
    }

    ControlGroup(String str) {
        this.label = str;
    }

    public final String getLabel() {
        return this.label;
    }
}
