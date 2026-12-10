package com.byd.lite;

import java.util.concurrent.CountDownLatch;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: RcContinuation.smali */
/* JADX INFO: loaded from: classes2.dex */
public final class RcContinuation implements Continuation {
    private final CountDownLatch latch = new CountDownLatch(1);
    private volatile Object result;

    public Object await() throws InterruptedException {
        this.latch.await();
        return this.result;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        this.result = obj;
        this.latch.countDown();
    }
}
