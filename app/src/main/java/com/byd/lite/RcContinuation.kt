package com.byd.lite

import java.util.concurrent.CountDownLatch
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

/** 让同步代码阻塞等待 suspend send() 的 Continuation。 */
class RcContinuation : Continuation<Any?> {
    private val latch = CountDownLatch(1)

    @Volatile
    private var result: Any? = null

    override val context: CoroutineContext = EmptyCoroutineContext

    fun await(): Any? {
        latch.await()
        return result
    }

    override fun resumeWith(result: Result<Any?>) {
        this.result = result.getOrNull()
        latch.countDown()
    }
}
