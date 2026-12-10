package org.apache.commons.lang3.concurrent;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class BasicThreadFactory implements ThreadFactory {

    /* JADX INFO: renamed from: b */
    private final AtomicLong f185619b;

    /* JADX INFO: renamed from: c */
    private final ThreadFactory f185620c;

    /* JADX INFO: renamed from: d */
    private final Thread.UncaughtExceptionHandler f185621d;

    /* JADX INFO: renamed from: f */
    private final String f185622f;

    /* JADX INFO: renamed from: g */
    private final Integer f185623g;

    /* JADX INFO: renamed from: h */
    private final Boolean f185624h;

    /* JADX INFO: loaded from: classes11.dex */
    public static class Builder implements org.apache.commons.lang3.builder.Builder<BasicThreadFactory> {
    }

    /* JADX INFO: renamed from: f */
    private void m163302f(Thread thread) {
        if (m163304b() != null) {
            thread.setName(String.format(m163304b(), Long.valueOf(this.f185619b.incrementAndGet())));
        }
        if (m163306d() != null) {
            thread.setUncaughtExceptionHandler(m163306d());
        }
        if (m163305c() != null) {
            thread.setPriority(m163305c().intValue());
        }
        if (m163303a() != null) {
            thread.setDaemon(m163303a().booleanValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m163303a() {
        return this.f185624h;
    }

    /* JADX INFO: renamed from: b */
    public final String m163304b() {
        return this.f185622f;
    }

    /* JADX INFO: renamed from: c */
    public final Integer m163305c() {
        return this.f185623g;
    }

    /* JADX INFO: renamed from: d */
    public final Thread.UncaughtExceptionHandler m163306d() {
        return this.f185621d;
    }

    /* JADX INFO: renamed from: e */
    public final ThreadFactory m163307e() {
        return this.f185620c;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = m163307e().newThread(runnable);
        m163302f(threadNewThread);
        return threadNewThread;
    }
}
