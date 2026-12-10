package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class ExecutorUtils {
    /* JADX INFO: renamed from: a */
    private static void m82929a(String str, ExecutorService executorService) {
        m82930b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: b */
    private static void m82930b(final String str, final ExecutorService executorService, final long j3, final TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new BackgroundPriorityRunnable() { // from class: com.google.firebase.crashlytics.internal.common.ExecutorUtils.2
            @Override // com.google.firebase.crashlytics.internal.common.BackgroundPriorityRunnable
            /* JADX INFO: renamed from: a */
            public void mo82732a() {
                try {
                    Logger.m82701f().m82702b("Executing shutdown hook for " + str);
                    executorService.shutdown();
                    if (executorService.awaitTermination(j3, timeUnit)) {
                        return;
                    }
                    Logger.m82701f().m82702b(str + " did not shut down in the allocated time. Requesting immediate shutdown.");
                    executorService.shutdownNow();
                } catch (InterruptedException unused) {
                    Logger.m82701f().m82702b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", str));
                    executorService.shutdownNow();
                }
            }
        }, "Crashlytics Shutdown Hook for " + str));
    }

    /* JADX INFO: renamed from: c */
    public static ExecutorService m82931c(String str) {
        ExecutorService executorServiceM82933e = m82933e(m82932d(str), new ThreadPoolExecutor.DiscardPolicy());
        m82929a(str, executorServiceM82933e);
        return executorServiceM82933e;
    }

    /* JADX INFO: renamed from: d */
    public static ThreadFactory m82932d(final String str) {
        final AtomicLong atomicLong = new AtomicLong(1L);
        return new ThreadFactory() { // from class: com.google.firebase.crashlytics.internal.common.ExecutorUtils.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(new BackgroundPriorityRunnable() { // from class: com.google.firebase.crashlytics.internal.common.ExecutorUtils.1.1
                    @Override // com.google.firebase.crashlytics.internal.common.BackgroundPriorityRunnable
                    /* JADX INFO: renamed from: a */
                    public void mo82732a() {
                        runnable.run();
                    }
                });
                threadNewThread.setName(str + atomicLong.getAndIncrement());
                return threadNewThread;
            }
        };
    }

    /* JADX INFO: renamed from: e */
    private static ExecutorService m82933e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
