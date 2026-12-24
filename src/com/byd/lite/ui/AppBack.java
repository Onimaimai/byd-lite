package com.byd.lite.ui;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: AppBack.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0007J\b\u0010\n\u001a\u00020\u0006H\u0007R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/byd/lite/ui/AppBack;", "", "<init>", "()V", "handler", "Lkotlin/Function0;", "", "install", "", "h", "handle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppBack {
    private static volatile Function0<Boolean> handler;
    public static final AppBack INSTANCE = new AppBack();
    public static final int $stable = 8;

    private AppBack() {
    }

    @JvmStatic
    public static final void install(Function0<Boolean> h) {
        handler = h;
    }

    @JvmStatic
    public static final boolean handle() {
        Function0<Boolean> function0 = handler;
        if (function0 == null) {
            return false;
        }
        try {
            return function0.invoke().booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }
}
