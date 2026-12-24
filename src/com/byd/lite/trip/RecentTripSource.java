package com.byd.lite.trip;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: RecentTrip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J\b\u0010\u0016\u001a\u00020\u0015H\u0007R/\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012"}, d2 = {"Lcom/byd/lite/trip/RecentTripSource;", "", "<init>", "()V", "<set-?>", "Lcom/byd/lite/trip/RecentTripProvider;", "provider", "getProvider$main", "()Lcom/byd/lite/trip/RecentTripProvider;", "setProvider", "(Lcom/byd/lite/trip/RecentTripProvider;)V", "provider$delegate", "Landroidx/compose/runtime/MutableState;", "", "revision", "getRevision$main", "()I", "setRevision", "(I)V", "revision$delegate", "install", "", "refresh"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RecentTripSource {
    public static final int $stable = 0;
    public static final RecentTripSource INSTANCE = new RecentTripSource();

    /* JADX INFO: renamed from: provider$delegate, reason: from kotlin metadata */
    private static final MutableState provider = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: revision$delegate, reason: from kotlin metadata */
    private static final MutableState revision = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    private RecentTripSource() {
    }

    private final void setProvider(RecentTripProvider recentTripProvider) {
        provider.setValue(recentTripProvider);
    }

    public final RecentTripProvider getProvider$main() {
        return (RecentTripProvider) provider.getValue();
    }

    private final void setRevision(int i) {
        revision.setValue(Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int getRevision$main() {
        return ((Number) revision.getValue()).intValue();
    }

    @JvmStatic
    public static final void install(RecentTripProvider provider2) {
        RecentTripSource recentTripSource = INSTANCE;
        recentTripSource.setProvider(provider2);
        recentTripSource.setRevision(recentTripSource.getRevision$main() + 1);
    }

    @JvmStatic
    public static final void refresh() {
        RecentTripSource recentTripSource = INSTANCE;
        recentTripSource.setRevision(recentTripSource.getRevision$main() + 1);
    }
}
