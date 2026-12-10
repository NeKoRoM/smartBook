package com.bytedance.sdk.component.p138wN.YFl;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class YFl implements ThreadFactory {

    /* JADX INFO: renamed from: Sg */
    private final AtomicInteger f64812Sg = new AtomicInteger(1);
    private final ThreadGroup YFl;

    public YFl(String str) {
        this.YFl = new ThreadGroup("tt_img_".concat(String.valueOf(str)));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.YFl, runnable, "tt_img_" + this.f64812Sg.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }
}
