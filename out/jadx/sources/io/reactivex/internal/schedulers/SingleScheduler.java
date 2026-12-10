package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleScheduler extends Scheduler {

    /* JADX INFO: renamed from: g */
    static final RxThreadFactory f174935g;

    /* JADX INFO: renamed from: h */
    static final ScheduledExecutorService f174936h;

    /* JADX INFO: renamed from: d */
    final ThreadFactory f174937d;

    /* JADX INFO: renamed from: f */
    final AtomicReference f174938f;

    /* JADX INFO: loaded from: classes7.dex */
    static final class ScheduledWorker extends Scheduler.Worker {

        /* JADX INFO: renamed from: b */
        final ScheduledExecutorService f174939b;

        /* JADX INFO: renamed from: c */
        final CompositeDisposable f174940c = new CompositeDisposable();

        /* JADX INFO: renamed from: d */
        volatile boolean f174941d;

        ScheduledWorker(ScheduledExecutorService scheduledExecutorService) {
            this.f174939b = scheduledExecutorService;
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: c */
        public Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit) {
            if (this.f174941d) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.m150540u(runnable), this.f174940c);
            this.f174940c.mo149458c(scheduledRunnable);
            try {
                scheduledRunnable.m150368a(j3 <= 0 ? this.f174939b.submit((Callable) scheduledRunnable) : this.f174939b.schedule((Callable) scheduledRunnable, j3, timeUnit));
                return scheduledRunnable;
            } catch (RejectedExecutionException e3) {
                dispose();
                RxJavaPlugins.m150538s(e3);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174941d;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174941d) {
                return;
            }
            this.f174941d = true;
            this.f174940c.dispose();
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f174936h = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f174935g = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public SingleScheduler() {
        this(f174935g);
    }

    public SingleScheduler(ThreadFactory threadFactory) {
        AtomicReference atomicReference = new AtomicReference();
        this.f174938f = atomicReference;
        this.f174937d = threadFactory;
        atomicReference.lazySet(m150379i(threadFactory));
    }

    /* JADX INFO: renamed from: i */
    static ScheduledExecutorService m150379i(ThreadFactory threadFactory) {
        return SchedulerPoolFactory.m150369a(threadFactory);
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: c */
    public Scheduler.Worker mo149430c() {
        return new ScheduledWorker((ScheduledExecutorService) this.f174938f.get());
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: g */
    public Disposable mo149433g(Runnable runnable, long j3, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.m150540u(runnable));
        try {
            scheduledDirectTask.m150345a(j3 <= 0 ? ((ScheduledExecutorService) this.f174938f.get()).submit(scheduledDirectTask) : ((ScheduledExecutorService) this.f174938f.get()).schedule(scheduledDirectTask, j3, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e3) {
            RxJavaPlugins.m150538s(e3);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: h */
    public Disposable mo149434h(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
        Runnable runnableM150540u = RxJavaPlugins.m150540u(runnable);
        if (j4 > 0) {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableM150540u);
            try {
                scheduledDirectPeriodicTask.m150345a(((ScheduledExecutorService) this.f174938f.get()).scheduleAtFixedRate(scheduledDirectPeriodicTask, j3, j4, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e3) {
                RxJavaPlugins.m150538s(e3);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f174938f.get();
        InstantPeriodicTask instantPeriodicTask = new InstantPeriodicTask(runnableM150540u, scheduledExecutorService);
        try {
            instantPeriodicTask.m150353b(j3 <= 0 ? scheduledExecutorService.submit(instantPeriodicTask) : scheduledExecutorService.schedule(instantPeriodicTask, j3, timeUnit));
            return instantPeriodicTask;
        } catch (RejectedExecutionException e4) {
            RxJavaPlugins.m150538s(e4);
            return EmptyDisposable.INSTANCE;
        }
    }
}
