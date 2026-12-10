package com.bytedance.sdk.component.qsH.p127tN;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class AlY implements ThreadFactory {

    /* JADX INFO: renamed from: Sg */
    protected final String f64586Sg;
    protected final ThreadGroup YFl;

    /* JADX INFO: renamed from: tN */
    private final AtomicInteger f64587tN = new AtomicInteger(1);

    public AlY(String str) {
        this.YFl = new ThreadGroup("pag_g_".concat(String.valueOf(str)));
        this.f64586Sg = YFl(str);
    }

    public static String YFl(String str) {
        return "pag_".concat(String.valueOf(str));
    }

    protected Thread YFl(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadYFl = YFl(this.YFl, runnable, this.f64586Sg + "_" + this.f64587tN.getAndIncrement());
        if (threadYFl.isDaemon()) {
            threadYFl.setDaemon(false);
        }
        return threadYFl;
    }
}
