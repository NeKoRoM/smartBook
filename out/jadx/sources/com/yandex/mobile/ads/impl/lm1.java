package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.lang.Exception;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class lm1<R, E extends Exception> implements RunnableFuture<R> {

    /* JADX INFO: renamed from: b */
    private final C22850yo f155189b = new C22850yo();

    /* JADX INFO: renamed from: c */
    private final C22850yo f155190c = new C22850yo();

    /* JADX INFO: renamed from: d */
    private final Object f155191d = new Object();

    /* JADX INFO: renamed from: e */
    @Nullable
    private Exception f155192e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private Thread f155193f;

    /* JADX INFO: renamed from: g */
    private boolean f155194g;

    protected lm1() {
    }

    /* JADX INFO: renamed from: a */
    public final void m138621a() {
        this.f155190c.m143284b();
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo116333b();

    /* JADX INFO: renamed from: c */
    protected abstract void mo116334c() throws Exception;

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        synchronized (this.f155191d) {
            try {
                if (!this.f155194g && !this.f155190c.m143286d()) {
                    this.f155194g = true;
                    mo116333b();
                    Thread thread = this.f155193f;
                    if (thread == null) {
                        this.f155189b.m143287e();
                        this.f155190c.m143287e();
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

    @Override // java.util.concurrent.Future
    public final R get() throws ExecutionException, InterruptedException {
        this.f155190c.m143282a();
        if (this.f155194g) {
            throw new CancellationException();
        }
        if (this.f155192e == null) {
            return null;
        }
        throw new ExecutionException(this.f155192e);
    }

    @Override // java.util.concurrent.Future
    public final R get(long j3, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!this.f155190c.m143283a(TimeUnit.MILLISECONDS.convert(j3, timeUnit))) {
            throw new TimeoutException();
        }
        if (this.f155194g) {
            throw new CancellationException();
        }
        if (this.f155192e == null) {
            return null;
        }
        throw new ExecutionException(this.f155192e);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f155194g;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f155190c.m143286d();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f155191d) {
            try {
                if (this.f155194g) {
                    return;
                }
                this.f155193f = Thread.currentThread();
                this.f155189b.m143287e();
                try {
                    try {
                        mo116334c();
                        synchronized (this.f155191d) {
                            this.f155190c.m143287e();
                            this.f155193f = null;
                            Thread.interrupted();
                        }
                    } catch (Exception e3) {
                        this.f155192e = e3;
                        synchronized (this.f155191d) {
                            this.f155190c.m143287e();
                            this.f155193f = null;
                            Thread.interrupted();
                        }
                    }
                } catch (Throwable th) {
                    synchronized (this.f155191d) {
                        this.f155190c.m143287e();
                        this.f155193f = null;
                        Thread.interrupted();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
