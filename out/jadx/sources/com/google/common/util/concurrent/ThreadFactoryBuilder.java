package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
@CanIgnoreReturnValue
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class ThreadFactoryBuilder {

    /* JADX INFO: renamed from: a */
    private String f88596a = null;

    /* JADX INFO: renamed from: b */
    private Boolean f88597b = null;

    /* JADX INFO: renamed from: c */
    private Integer f88598c = null;

    /* JADX INFO: renamed from: d */
    private Thread.UncaughtExceptionHandler f88599d = null;

    /* JADX INFO: renamed from: e */
    private ThreadFactory f88600e = null;

    /* JADX INFO: renamed from: c */
    private static ThreadFactory m82221c(ThreadFactoryBuilder threadFactoryBuilder) {
        final String str = threadFactoryBuilder.f88596a;
        final Boolean bool = threadFactoryBuilder.f88597b;
        final Integer num = threadFactoryBuilder.f88598c;
        final Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadFactoryBuilder.f88599d;
        ThreadFactory threadFactoryDefaultThreadFactory = threadFactoryBuilder.f88600e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        final ThreadFactory threadFactory = threadFactoryDefaultThreadFactory;
        final AtomicLong atomicLong = str != null ? new AtomicLong(0L) : null;
        return new ThreadFactory() { // from class: com.google.common.util.concurrent.ThreadFactoryBuilder.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = threadFactory.newThread(runnable);
                String str2 = str;
                if (str2 != null) {
                    AtomicLong atomicLong2 = atomicLong;
                    Objects.requireNonNull(atomicLong2);
                    threadNewThread.setName(ThreadFactoryBuilder.m82222d(str2, Long.valueOf(atomicLong2.getAndIncrement())));
                }
                Boolean bool2 = bool;
                if (bool2 != null) {
                    threadNewThread.setDaemon(bool2.booleanValue());
                }
                Integer num2 = num;
                if (num2 != null) {
                    threadNewThread.setPriority(num2.intValue());
                }
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandler;
                if (uncaughtExceptionHandler2 != null) {
                    threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler2);
                }
                return threadNewThread;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static String m82222d(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    /* JADX INFO: renamed from: b */
    public ThreadFactory m82223b() {
        return m82221c(this);
    }

    /* JADX INFO: renamed from: e */
    public ThreadFactoryBuilder m82224e(boolean z2) {
        this.f88597b = Boolean.valueOf(z2);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public ThreadFactoryBuilder m82225f(String str) {
        m82222d(str, 0);
        this.f88596a = str;
        return this;
    }
}
