package com.bytedance.sdk.component.qsH;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class NjR implements ThreadFactory {
    public static final String THREAD_GROUP_NAME_PRE = "csj_g_";
    public static final String THREAD_NAME_PRE = "csj_";
    private final AtomicInteger AlY;

    /* JADX INFO: renamed from: Sg */
    protected final String f64568Sg;
    protected final ThreadGroup YFl;

    /* JADX INFO: renamed from: tN */
    protected int f64569tN;

    public NjR(int i3, String str) {
        this.AlY = new AtomicInteger(1);
        this.f64569tN = i3;
        this.YFl = new ThreadGroup(THREAD_GROUP_NAME_PRE.concat(String.valueOf(str)));
        this.f64568Sg = THREAD_NAME_PRE.concat(String.valueOf(str));
    }

    public NjR(String str) {
        this(5, str);
    }

    protected Thread YFl(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadYFl = YFl(this.YFl, runnable, this.f64568Sg + this.AlY.getAndIncrement());
        if (threadYFl.isDaemon()) {
            threadYFl.setDaemon(false);
        }
        int i3 = this.f64569tN;
        if (i3 > 10 || i3 <= 0) {
            this.f64569tN = 5;
        }
        threadYFl.setPriority(this.f64569tN);
        return threadYFl;
    }
}
