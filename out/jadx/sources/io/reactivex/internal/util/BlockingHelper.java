package io.reactivex.internal.util;

import io.reactivex.internal.schedulers.NonBlockingThread;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes2.dex */
public final class BlockingHelper {
    /* JADX INFO: renamed from: a */
    public static void m150444a() {
        if (RxJavaPlugins.m150529j()) {
            if ((Thread.currentThread() instanceof NonBlockingThread) || RxJavaPlugins.m150537r()) {
                throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
            }
        }
    }
}
