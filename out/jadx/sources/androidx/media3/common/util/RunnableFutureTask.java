package androidx.media3.common.util;

import java.lang.Exception;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public abstract class RunnableFutureTask<R, E extends Exception> implements RunnableFuture<R> {

    /* JADX INFO: renamed from: b */
    private final ConditionVariable f39920b = new ConditionVariable();

    /* JADX INFO: renamed from: c */
    private final ConditionVariable f39921c = new ConditionVariable();

    /* JADX INFO: renamed from: d */
    private final Object f39922d = new Object();

    /* JADX INFO: renamed from: f */
    private Exception f39923f;

    /* JADX INFO: renamed from: g */
    private Object f39924g;

    /* JADX INFO: renamed from: h */
    private Thread f39925h;

    /* JADX INFO: renamed from: i */
    private boolean f39926i;

    protected RunnableFutureTask() {
    }

    /* JADX INFO: renamed from: e */
    private Object m32877e() throws ExecutionException {
        if (this.f39926i) {
            throw new CancellationException();
        }
        if (this.f39923f == null) {
            return this.f39924g;
        }
        throw new ExecutionException(this.f39923f);
    }

    /* JADX INFO: renamed from: a */
    public final void m32878a() {
        this.f39921c.m32682c();
    }

    /* JADX INFO: renamed from: b */
    public final void m32879b() {
        this.f39920b.m32682c();
    }

    /* JADX INFO: renamed from: c */
    protected void mo32880c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        synchronized (this.f39922d) {
            try {
                if (!this.f39926i && !this.f39921c.m32684e()) {
                    this.f39926i = true;
                    mo32880c();
                    Thread thread = this.f39925h;
                    if (thread == null) {
                        this.f39920b.m32685f();
                        this.f39921c.m32685f();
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
    protected abstract Object mo32881d();

    @Override // java.util.concurrent.Future
    public final Object get() {
        this.f39921c.m32680a();
        return m32877e();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) throws TimeoutException {
        if (this.f39921c.m32681b(TimeUnit.MILLISECONDS.convert(j3, timeUnit))) {
            return m32877e();
        }
        throw new TimeoutException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f39926i;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f39921c.m32684e();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f39922d) {
            try {
                if (this.f39926i) {
                    return;
                }
                this.f39925h = Thread.currentThread();
                this.f39920b.m32685f();
                try {
                    try {
                        this.f39924g = mo32881d();
                        synchronized (this.f39922d) {
                            this.f39921c.m32685f();
                            this.f39925h = null;
                            Thread.interrupted();
                        }
                    } catch (Throwable th) {
                        synchronized (this.f39922d) {
                            this.f39921c.m32685f();
                            this.f39925h = null;
                            Thread.interrupted();
                            throw th;
                        }
                    }
                } catch (Exception e3) {
                    this.f39923f = e3;
                    synchronized (this.f39922d) {
                        this.f39921c.m32685f();
                        this.f39925h = null;
                        Thread.interrupted();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
