package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class NewThreadWorker extends Scheduler.Worker implements Disposable {

    /* JADX INFO: renamed from: b */
    private final ScheduledExecutorService f174904b;

    /* JADX INFO: renamed from: c */
    volatile boolean f174905c;

    public NewThreadWorker(ThreadFactory threadFactory) {
        this.f174904b = SchedulerPoolFactory.m150369a(threadFactory);
    }

    @Override // io.reactivex.Scheduler.Worker
    /* JADX INFO: renamed from: b */
    public Disposable mo149437b(Runnable runnable) {
        return mo149438c(runnable, 0L, null);
    }

    @Override // io.reactivex.Scheduler.Worker
    /* JADX INFO: renamed from: c */
    public Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit) {
        return this.f174905c ? EmptyDisposable.INSTANCE : m150363f(runnable, j3, timeUnit, null);
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f174905c;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        if (this.f174905c) {
            return;
        }
        this.f174905c = true;
        this.f174904b.shutdownNow();
    }

    /* JADX INFO: renamed from: f */
    public ScheduledRunnable m150363f(Runnable runnable, long j3, TimeUnit timeUnit, DisposableContainer disposableContainer) {
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.m150540u(runnable), disposableContainer);
        if (disposableContainer != null && !disposableContainer.mo149458c(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            scheduledRunnable.m150368a(j3 <= 0 ? this.f174904b.submit((Callable) scheduledRunnable) : this.f174904b.schedule((Callable) scheduledRunnable, j3, timeUnit));
        } catch (RejectedExecutionException e3) {
            if (disposableContainer != null) {
                disposableContainer.mo149456a(scheduledRunnable);
            }
            RxJavaPlugins.m150538s(e3);
        }
        return scheduledRunnable;
    }

    /* JADX INFO: renamed from: g */
    public Disposable m150364g(Runnable runnable, long j3, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.m150540u(runnable));
        try {
            scheduledDirectTask.m150345a(j3 <= 0 ? this.f174904b.submit(scheduledDirectTask) : this.f174904b.schedule(scheduledDirectTask, j3, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e3) {
            RxJavaPlugins.m150538s(e3);
            return EmptyDisposable.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: h */
    public Disposable m150365h(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
        Runnable runnableM150540u = RxJavaPlugins.m150540u(runnable);
        if (j4 <= 0) {
            InstantPeriodicTask instantPeriodicTask = new InstantPeriodicTask(runnableM150540u, this.f174904b);
            try {
                instantPeriodicTask.m150353b(j3 <= 0 ? this.f174904b.submit(instantPeriodicTask) : this.f174904b.schedule(instantPeriodicTask, j3, timeUnit));
                return instantPeriodicTask;
            } catch (RejectedExecutionException e3) {
                RxJavaPlugins.m150538s(e3);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableM150540u);
        try {
            scheduledDirectPeriodicTask.m150345a(this.f174904b.scheduleAtFixedRate(scheduledDirectPeriodicTask, j3, j4, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e4) {
            RxJavaPlugins.m150538s(e4);
            return EmptyDisposable.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m150366i() {
        if (this.f174905c) {
            return;
        }
        this.f174905c = true;
        this.f174904b.shutdown();
    }
}
