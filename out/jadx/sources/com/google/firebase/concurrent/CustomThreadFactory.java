package com.google.firebase.concurrent;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
class CustomThreadFactory implements ThreadFactory {

    /* JADX INFO: renamed from: g */
    private static final ThreadFactory f89000g = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: b */
    private final AtomicLong f89001b = new AtomicLong();

    /* JADX INFO: renamed from: c */
    private final String f89002c;

    /* JADX INFO: renamed from: d */
    private final int f89003d;

    /* JADX INFO: renamed from: f */
    private final StrictMode.ThreadPolicy f89004f;

    CustomThreadFactory(String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        this.f89002c = str;
        this.f89003d = i3;
        this.f89004f = threadPolicy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m82572b(Runnable runnable) {
        Process.setThreadPriority(this.f89003d);
        StrictMode.ThreadPolicy threadPolicy = this.f89004f;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = f89000g.newThread(new Runnable() { // from class: com.google.firebase.concurrent.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f89042b.m82572b(runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f89002c, Long.valueOf(this.f89001b.getAndIncrement())));
        return threadNewThread;
    }
}
