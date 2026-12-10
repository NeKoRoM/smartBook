package com.google.firebase.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes10.dex */
final class PausableExecutorImpl implements PausableExecutor {

    /* JADX INFO: renamed from: b */
    private volatile boolean f89019b;

    /* JADX INFO: renamed from: c */
    private final Executor f89020c;

    /* JADX INFO: renamed from: d */
    final LinkedBlockingQueue f89021d;

    /* JADX INFO: renamed from: a */
    private void m82635a() {
        if (this.f89019b) {
            return;
        }
        Runnable runnable = (Runnable) this.f89021d.poll();
        while (runnable != null) {
            this.f89020c.execute(runnable);
            runnable = !this.f89019b ? (Runnable) this.f89021d.poll() : null;
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f89021d.offer(runnable);
        m82635a();
    }
}
