package com.byd.lite.data.cloud;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BydGeekApi.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, d2 = {"Lcom/byd/lite/data/cloud/BydSession;", "", "userId", "", "superId", "signToken", "encryToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "getSuperId", "getSignToken", "getEncryToken", "identifier", "getIdentifier", "isValid", "", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class BydSession {
    public static final int $stable = 0;
    private final String encryToken;
    private final String signToken;
    private final String superId;
    private final String userId;

    public BydSession() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ BydSession copy$default(BydSession bydSession, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bydSession.userId;
        }
        if ((i & 2) != 0) {
            str2 = bydSession.superId;
        }
        if ((i & 4) != 0) {
            str3 = bydSession.signToken;
        }
        if ((i & 8) != 0) {
            str4 = bydSession.encryToken;
        }
        return bydSession.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSuperId() {
        return this.superId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSignToken() {
        return this.signToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEncryToken() {
        return this.encryToken;
    }

    public final BydSession copy(String userId, String superId, String signToken, String encryToken) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(superId, "superId");
        Intrinsics.checkNotNullParameter(signToken, "signToken");
        Intrinsics.checkNotNullParameter(encryToken, "encryToken");
        return new BydSession(userId, superId, signToken, encryToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BydSession)) {
            return false;
        }
        BydSession bydSession = (BydSession) other;
        return Intrinsics.areEqual(this.userId, bydSession.userId) && Intrinsics.areEqual(this.superId, bydSession.superId) && Intrinsics.areEqual(this.signToken, bydSession.signToken) && Intrinsics.areEqual(this.encryToken, bydSession.encryToken);
    }

    public int hashCode() {
        return (((((this.userId.hashCode() * 31) + this.superId.hashCode()) * 31) + this.signToken.hashCode()) * 31) + this.encryToken.hashCode();
    }

    public String toString() {
        return "BydSession(userId=" + this.userId + ", superId=" + this.superId + ", signToken=" + this.signToken + ", encryToken=" + this.encryToken + ")";
    }

    public BydSession(String userId, String superId, String signToken, String encryToken) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(superId, "superId");
        Intrinsics.checkNotNullParameter(signToken, "signToken");
        Intrinsics.checkNotNullParameter(encryToken, "encryToken");
        this.userId = userId;
        this.superId = superId;
        this.signToken = signToken;
        this.encryToken = encryToken;
    }

    public /* synthetic */ BydSession(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getSuperId() {
        return this.superId;
    }

    public final String getSignToken() {
        return this.signToken;
    }

    public final String getEncryToken() {
        return this.encryToken;
    }

    public final String getIdentifier() {
        String str = this.superId;
        if (StringsKt.isBlank(str)) {
            str = this.userId;
        }
        return str;
    }

    public final boolean isValid() {
        return (StringsKt.isBlank(getIdentifier()) || StringsKt.isBlank(this.signToken) || StringsKt.isBlank(this.encryToken)) ? false : true;
    }
}
