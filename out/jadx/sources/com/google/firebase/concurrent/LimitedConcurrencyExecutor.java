package com.google.firebase.concurrent;

import com.google.firebase.components.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes11.dex */
class LimitedConcurrencyExecutor implements Executor {

    /* JADX INFO: renamed from: b */
    private final Executor f89015b;

    /* JADX INFO: renamed from: c */
    private final Semaphore f89016c;

    /* JADX INFO: renamed from: d */
    private final LinkedBlockingQueue f89017d = new LinkedBlockingQueue();

    LimitedConcurrencyExecutor(Executor executor, int i3) {
        Preconditions.m82558a(i3 > 0, "concurrency must be positive.");
        this.f89015b = executor;
        this.f89016c = new Semaphore(i3, true);
    }

    /* JADX INFO: renamed from: b */
    private Runnable m82628b(final Runnable runnable) {
        return new Runnable() { // from class: com.google.firebase.concurrent.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f89085b.m82629c(runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m82629c(Runnable runnable) {
        try {
            runnable.run();
        } finally {
            this.f89016c.release();
            m82630d();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m82630d() {
        while (this.f89016c.tryAcquire()) {
            Runnable runnable = (Runnable) this.f89017d.poll();
            if (runnable == null) {
                this.f89016c.release();
                return;
            }
            this.f89015b.execute(m82628b(runnable));
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f89017d.offer(runnable);
        m82630d();
    }
}
