package com.google.android.exoplayer2.util;

import java.lang.Exception;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class RunnableFutureTask<R, E extends Exception> implements RunnableFuture<R> {

    /* JADX INFO: renamed from: b */
    private final ConditionVariable f80579b = new ConditionVariable();

    /* JADX INFO: renamed from: c */
    private final ConditionVariable f80580c = new ConditionVariable();

    /* JADX INFO: renamed from: d */
    private final Object f80581d = new Object();

    /* JADX INFO: renamed from: f */
    private Exception f80582f;

    /* JADX INFO: renamed from: g */
    private Object f80583g;

    /* JADX INFO: renamed from: h */
    private Thread f80584h;

    /* JADX INFO: renamed from: i */
    private boolean f80585i;

    protected RunnableFutureTask() {
    }

    /* JADX INFO: renamed from: e */
    private Object m73896e() throws ExecutionException {
        if (this.f80585i) {
            throw new CancellationException();
        }
        if (this.f80582f == null) {
            return this.f80583g;
        }
        throw new ExecutionException(this.f80582f);
    }

    /* JADX INFO: renamed from: a */
    public final void m73897a() {
        this.f80580c.m73628c();
    }

    /* JADX INFO: renamed from: b */
    public final void m73898b() {
        this.f80579b.m73628c();
    }

    /* JADX INFO: renamed from: c */
    protected void mo70575c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        synchronized (this.f80581d) {
            try {
                if (!this.f80585i && !this.f80580c.m73630e()) {
                    this.f80585i = true;
                    mo70575c();
                    Thread thread = this.f80584h;
                    if (thread == null) {
                        this.f80579b.m73631f();
                        this.f80580c.m73631f();
                    } else if (z2) {
                        thread.interrupt();
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected abstract Object mo70576d();

    @Override // java.util.concurrent.Future
    public final Object get() {
        this.f80580c.m73626a();
        return m73896e();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) throws TimeoutException {
        if (this.f80580c.m73627b(TimeUnit.MILLISECONDS.convert(j3, timeUnit))) {
            return m73896e();
        }
        throw new TimeoutException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f80585i;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f80580c.m73630e();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f80581d) {
            try {
                if (this.f80585i) {
                    return;
                }
                this.f80584h = Thread.currentThread();
                this.f80579b.m73631f();
                try {
                    try {
                        this.f80583g = mo70576d();
                        synchronized (this.f80581d) {
                            this.f80580c.m73631f();
                            this.f80584h = null;
                            Thread.interrupted();
                        }
                    } catch (Throwable th) {
                        synchronized (this.f80581d) {
                            this.f80580c.m73631f();
                            this.f80584h = null;
                            Thread.interrupted();
                            throw th;
                        }
                    }
                } catch (Exception e3) {
                    this.f80582f = e3;
                    synchronized (this.f80581d) {
                        this.f80580c.m73631f();
                        this.f80584h = null;
                        Thread.interrupted();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
