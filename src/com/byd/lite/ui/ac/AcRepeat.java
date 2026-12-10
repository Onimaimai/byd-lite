package com.byd.lite.ui.ac;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AcSchedule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/byd/lite/ui/ac/AcRepeat;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "ONCE", "DAILY", "WEEKDAYS", "WEEKENDS", "CUSTOM", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public enum AcRepeat {
    ONCE("仅一次"),
    DAILY("每天"),
    WEEKDAYS("工作日"),
    WEEKENDS("周末"),
    CUSTOM("自定义");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String label;

    public static EnumEntries<AcRepeat> getEntries() {
        return $ENTRIES;
    }

    AcRepeat(String str) {
        this.label = str;
    }

    public final String getLabel() {
        return this.label;
    }
}
