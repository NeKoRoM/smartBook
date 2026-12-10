package org.apache.commons.lang3.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BackgroundInitializer<T> implements ConcurrentInitializer<T> {

    /* JADX INFO: renamed from: a */
    private ExecutorService f185614a;

    /* JADX INFO: renamed from: b */
    private ExecutorService f185615b;

    /* JADX INFO: renamed from: c */
    private Future f185616c;

    /* JADX INFO: loaded from: classes3.dex */
    private class InitializationTask implements Callable<T> {

        /* JADX INFO: renamed from: b */
        private final ExecutorService f185617b;

        InitializationTask(ExecutorService executorService) {
            this.f185617b = executorService;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            try {
                return BackgroundInitializer.this.mo163298h();
            } finally {
                ExecutorService executorService = this.f185617b;
                if (executorService != null) {
                    executorService.shutdown();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private ExecutorService m163291a() {
        return Executors.newFixedThreadPool(mo163297g());
    }

    /* JADX INFO: renamed from: b */
    private Callable m163292b(ExecutorService executorService) {
        return new InitializationTask(executorService);
    }

    /* JADX INFO: renamed from: c */
    public Object m163293c() throws ConcurrentException {
        try {
            return m163296f().get();
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            throw new ConcurrentException(e3);
        } catch (ExecutionException e4) {
            ConcurrentUtils.m163310c(e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    protected final synchronized ExecutorService m163294d() {
        return this.f185615b;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized ExecutorService m163295e() {
        return this.f185614a;
    }

    /* JADX INFO: renamed from: f */
    public synchronized Future m163296f() {
        Future future;
        future = this.f185616c;
        if (future == null) {
            throw new IllegalStateException("start() must be called first!");
        }
        return future;
    }

    /* JADX INFO: renamed from: g */
    protected int mo163297g() {
        return 1;
    }

    /* JADX INFO: renamed from: h */
    protected abstract Object mo163298h();

    /* JADX INFO: renamed from: i */
    public synchronized boolean m163299i() {
        return this.f185616c != null;
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m163300j(ExecutorService executorService) {
        if (m163299i()) {
            throw new IllegalStateException("Cannot set ExecutorService after start()!");
        }
        this.f185614a = executorService;
    }

    /* JADX INFO: renamed from: k */
    public synchronized boolean m163301k() {
        ExecutorService executorServiceM163291a;
        try {
            if (m163299i()) {
                return false;
            }
            ExecutorService executorServiceM163295e = m163295e();
            this.f185615b = executorServiceM163295e;
            if (executorServiceM163295e == null) {
                executorServiceM163291a = m163291a();
                this.f185615b = executorServiceM163291a;
            } else {
                executorServiceM163291a = null;
            }
            this.f185616c = this.f185615b.submit(m163292b(executorServiceM163291a));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
