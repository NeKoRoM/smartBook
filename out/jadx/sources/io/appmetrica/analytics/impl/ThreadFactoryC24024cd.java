package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.cd */
/* JADX INFO: loaded from: classes4.dex */
public final class ThreadFactoryC24024cd implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f164520a = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public static int m144986a() {
        return f164520a.incrementAndGet();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new InterruptionSafeThread(runnable, ((String) null) + "-" + f164520a.incrementAndGet());
    }
}
