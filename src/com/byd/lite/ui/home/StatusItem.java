package com.byd.lite.ui.home;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/byd/lite/ui/home/StatusItem;", "", "iconRes", "", "label", "", "value", "highlight", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Z)V", "getIconRes", "()I", "getLabel", "()Ljava/lang/String;", "getValue", "getHighlight", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
final /* data */ class StatusItem {
    private final boolean highlight;
    private final int iconRes;
    private final String label;
    private final String value;

    public static /* synthetic */ StatusItem copy$default(StatusItem statusItem, int i, String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = statusItem.iconRes;
        }
        if ((i2 & 2) != 0) {
            str = statusItem.label;
        }
        if ((i2 & 4) != 0) {
            str2 = statusItem.value;
        }
        if ((i2 & 8) != 0) {
            z = statusItem.highlight;
        }
        return statusItem.copy(i, str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHighlight() {
        return this.highlight;
    }

    public final StatusItem copy(int iconRes, String label, String value, boolean highlight) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        return new StatusItem(iconRes, label, value, highlight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatusItem)) {
            return false;
        }
        StatusItem statusItem = (StatusItem) other;
        return this.iconRes == statusItem.iconRes && Intrinsics.areEqual(this.label, statusItem.label) && Intrinsics.areEqual(this.value, statusItem.value) && this.highlight == statusItem.highlight;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.iconRes) * 31) + this.label.hashCode()) * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.highlight);
    }

    public String toString() {
        return "StatusItem(iconRes=" + this.iconRes + ", label=" + this.label + ", value=" + this.value + ", highlight=" + this.highlight + ")";
    }

    public StatusItem(int i, String label, String value, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        this.iconRes = i;
        this.label = label;
        this.value = value;
        this.highlight = z;
    }

    public /* synthetic */ StatusItem(int i, String str, String str2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, (i2 & 8) != 0 ? false : z);
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean getHighlight() {
        return this.highlight;
    }
}
