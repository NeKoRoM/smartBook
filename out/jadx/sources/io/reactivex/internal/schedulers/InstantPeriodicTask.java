package io.reactivex.internal.schedulers;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
final class InstantPeriodicTask implements Callable<Void>, Disposable {

    /* JADX INFO: renamed from: h */
    static final FutureTask f174876h = new FutureTask(Functions.f170716b, null);

    /* JADX INFO: renamed from: b */
    final Runnable f174877b;

    /* JADX INFO: renamed from: f */
    final ExecutorService f174880f;

    /* JADX INFO: renamed from: g */
    Thread f174881g;

    /* JADX INFO: renamed from: d */
    final AtomicReference f174879d = new AtomicReference();

    /* JADX INFO: renamed from: c */
    final AtomicReference f174878c = new AtomicReference();

    InstantPeriodicTask(Runnable runnable, ExecutorService executorService) {
        this.f174877b = runnable;
        this.f174880f = executorService;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.f174881g = Thread.currentThread();
        try {
            this.f174877b.run();
            m150354c(this.f174880f.submit(this));
            this.f174881g = null;
        } catch (Throwable th) {
            this.f174881g = null;
            RxJavaPlugins.m150538s(th);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    void m150353b(Future future) {
        Future future2;
        do {
            future2 = (Future) this.f174879d.get();
            if (future2 == f174876h) {
                future.cancel(this.f174881g != Thread.currentThread());
                return;
            }
        } while (!AbstractC0565k.m3758a(this.f174879d, future2, future));
    }

    /* JADX INFO: renamed from: c */
    void m150354c(Future future) {
        Future future2;
        do {
            future2 = (Future) this.f174878c.get();
            if (future2 == f174876h) {
                future.cancel(this.f174881g != Thread.currentThread());
                return;
            }
        } while (!AbstractC0565k.m3758a(this.f174878c, future2, future));
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f174879d.get() == f174876h;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        AtomicReference atomicReference = this.f174879d;
        FutureTask futureTask = f174876h;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        if (future != null && future != futureTask) {
            future.cancel(this.f174881g != Thread.currentThread());
        }
        Future future2 = (Future) this.f174878c.getAndSet(futureTask);
        if (future2 == null || future2 == futureTask) {
            return;
        }
        future2.cancel(this.f174881g != Thread.currentThread());
    }
}
