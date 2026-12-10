package androidx.work.impl.utils;

import androidx.work.impl.utils.taskexecutor.SerialExecutor;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class SerialExecutorImpl implements SerialExecutor {

    /* JADX INFO: renamed from: c */
    private final Executor f49342c;

    /* JADX INFO: renamed from: d */
    private Runnable f49343d;

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f49341b = new ArrayDeque();

    /* JADX INFO: renamed from: f */
    final Object f49344f = new Object();

    /* JADX INFO: loaded from: classes6.dex */
    static class Task implements Runnable {

        /* JADX INFO: renamed from: b */
        final SerialExecutorImpl f49345b;

        /* JADX INFO: renamed from: c */
        final Runnable f49346c;

        Task(SerialExecutorImpl serialExecutorImpl, Runnable runnable) {
            this.f49345b = serialExecutorImpl;
            this.f49346c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f49346c.run();
                synchronized (this.f49345b.f49344f) {
                    this.f49345b.m42493a();
                }
            } catch (Throwable th) {
                synchronized (this.f49345b.f49344f) {
                    this.f49345b.m42493a();
                    throw th;
                }
            }
        }
    }

    public SerialExecutorImpl(Executor executor) {
        this.f49342c = executor;
    }

    /* JADX INFO: renamed from: a */
    void m42493a() {
        Runnable runnable = (Runnable) this.f49341b.poll();
        this.f49343d = runnable;
        if (runnable != null) {
            this.f49342c.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f49344f) {
            try {
                this.f49341b.add(new Task(this, runnable));
                if (this.f49343d == null) {
                    m42493a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.utils.taskexecutor.SerialExecutor
    /* JADX INFO: renamed from: p */
    public boolean mo42494p() {
        boolean z2;
        synchronized (this.f49344f) {
            z2 = !this.f49341b.isEmpty();
        }
        return z2;
    }
}
