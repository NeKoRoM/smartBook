package com.google.firebase.messaging.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes13.dex */
public class PoolableExecutors {

    /* JADX INFO: renamed from: a */
    private static final ExecutorFactory f91363a;

    /* JADX INFO: renamed from: b */
    private static volatile ExecutorFactory f91364b;

    /* JADX INFO: loaded from: classes14.dex */
    private static class DefaultExecutorFactory implements ExecutorFactory {
        private DefaultExecutorFactory() {
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        /* JADX INFO: renamed from: a */
        public ExecutorService mo85589a(ThreadFactory threadFactory, ThreadPriority threadPriority) {
            return m85591b(1, threadFactory, threadPriority);
        }

        /* JADX INFO: renamed from: b */
        public ExecutorService m85591b(int i3, ThreadFactory threadFactory, ThreadPriority threadPriority) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i3, i3, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        DefaultExecutorFactory defaultExecutorFactory = new DefaultExecutorFactory();
        f91363a = defaultExecutorFactory;
        f91364b = defaultExecutorFactory;
    }

    /* JADX INFO: renamed from: a */
    public static ExecutorFactory m85590a() {
        return f91364b;
    }
}
