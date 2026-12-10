package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
abstract class AbstractDirectTask extends AtomicReference<Future<?>> implements Disposable, SchedulerRunnableIntrospection {

    /* JADX INFO: renamed from: d */
    protected static final FutureTask f174834d;

    /* JADX INFO: renamed from: f */
    protected static final FutureTask f174835f;

    /* JADX INFO: renamed from: b */
    protected final Runnable f174836b;

    /* JADX INFO: renamed from: c */
    protected Thread f174837c;

    static {
        Runnable runnable = Functions.f170716b;
        f174834d = new FutureTask(runnable, null);
        f174835f = new FutureTask(runnable, null);
    }

    AbstractDirectTask(Runnable runnable) {
        this.f174836b = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final void m150345a(Future future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f174834d) {
                return;
            }
            if (future2 == f174835f) {
                future.cancel(this.f174837c != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        Future<?> future = get();
        return future == f174834d || future == f174835f;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        FutureTask futureTask;
        Future<?> future = get();
        if (future == f174834d || future == (futureTask = f174835f) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f174837c != Thread.currentThread());
    }
}
