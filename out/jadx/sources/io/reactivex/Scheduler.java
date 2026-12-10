package io.reactivex;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.schedulers.NewThreadWorker;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Scheduler {

    /* JADX INFO: renamed from: b */
    static boolean f170662b = Boolean.getBoolean("rx2.scheduler.use-nanotime");

    /* JADX INFO: renamed from: c */
    static final long f170663c = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: loaded from: classes6.dex */
    static final class DisposeTask implements Disposable, Runnable, SchedulerRunnableIntrospection {

        /* JADX INFO: renamed from: b */
        final Runnable f170664b;

        /* JADX INFO: renamed from: c */
        final Worker f170665c;

        /* JADX INFO: renamed from: d */
        Thread f170666d;

        DisposeTask(Runnable runnable, Worker worker) {
            this.f170664b = runnable;
            this.f170665c = worker;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170665c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f170666d == Thread.currentThread()) {
                Worker worker = this.f170665c;
                if (worker instanceof NewThreadWorker) {
                    ((NewThreadWorker) worker).m150366i();
                    return;
                }
            }
            this.f170665c.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f170666d = Thread.currentThread();
            try {
                this.f170664b.run();
            } finally {
                dispose();
                this.f170666d = null;
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class PeriodicDirectTask implements Disposable, Runnable, SchedulerRunnableIntrospection {

        /* JADX INFO: renamed from: b */
        final Runnable f170667b;

        /* JADX INFO: renamed from: c */
        final Worker f170668c;

        /* JADX INFO: renamed from: d */
        volatile boolean f170669d;

        PeriodicDirectTask(Runnable runnable, Worker worker) {
            this.f170667b = runnable;
            this.f170668c = worker;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170669d;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170669d = true;
            this.f170668c.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f170669d) {
                return;
            }
            try {
                this.f170667b.run();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f170668c.dispose();
                throw ExceptionHelper.m150459e(th);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class Worker implements Disposable {

        /* JADX INFO: loaded from: classes7.dex */
        final class PeriodicTask implements Runnable, SchedulerRunnableIntrospection {

            /* JADX INFO: renamed from: b */
            final Runnable f170670b;

            /* JADX INFO: renamed from: c */
            final SequentialDisposable f170671c;

            /* JADX INFO: renamed from: d */
            final long f170672d;

            /* JADX INFO: renamed from: f */
            long f170673f;

            /* JADX INFO: renamed from: g */
            long f170674g;

            /* JADX INFO: renamed from: h */
            long f170675h;

            PeriodicTask(long j3, Runnable runnable, long j4, SequentialDisposable sequentialDisposable, long j5) {
                this.f170670b = runnable;
                this.f170671c = sequentialDisposable;
                this.f170672d = j5;
                this.f170674g = j4;
                this.f170675h = j3;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0035  */
            @Override // java.lang.Runnable
            public void run() {
                long j3;
                this.f170670b.run();
                if (this.f170671c.mo149435d()) {
                    return;
                }
                Worker worker = Worker.this;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long jMo149436a = worker.mo149436a(timeUnit);
                long j4 = Scheduler.f170663c;
                long j5 = jMo149436a + j4;
                long j6 = this.f170674g;
                if (j5 >= j6) {
                    long j7 = this.f170672d;
                    if (jMo149436a >= j6 + j7 + j4) {
                        long j8 = this.f170672d;
                        long j9 = jMo149436a + j8;
                        long j10 = this.f170673f + 1;
                        this.f170673f = j10;
                        this.f170675h = j9 - (j8 * j10);
                        j3 = j9;
                    } else {
                        long j11 = this.f170675h;
                        long j12 = this.f170673f + 1;
                        this.f170673f = j12;
                        j3 = j11 + (j12 * j7);
                    }
                } else {
                    long j13 = this.f170672d;
                    long j14 = jMo149436a + j13;
                    long j15 = this.f170673f + 1;
                    this.f170673f = j15;
                    this.f170675h = j14 - (j13 * j15);
                    j3 = j14;
                }
                this.f170674g = jMo149436a;
                this.f170671c.m149505a(Worker.this.mo149438c(this, j3 - jMo149436a, timeUnit));
            }
        }

        /* JADX INFO: renamed from: a */
        public long mo149436a(TimeUnit timeUnit) {
            return Scheduler.m149429b(timeUnit);
        }

        /* JADX INFO: renamed from: b */
        public Disposable mo149437b(Runnable runnable) {
            return mo149438c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        /* JADX INFO: renamed from: c */
        public abstract Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit);

        /* JADX INFO: renamed from: e */
        public Disposable mo149439e(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable runnableM150540u = RxJavaPlugins.m150540u(runnable);
            long nanos = timeUnit.toNanos(j4);
            long jMo149436a = mo149436a(TimeUnit.NANOSECONDS);
            Disposable disposableMo149438c = mo149438c(new PeriodicTask(jMo149436a + timeUnit.toNanos(j3), runnableM150540u, jMo149436a, sequentialDisposable2, nanos), j3, timeUnit);
            if (disposableMo149438c == EmptyDisposable.INSTANCE) {
                return disposableMo149438c;
            }
            sequentialDisposable.m149505a(disposableMo149438c);
            return sequentialDisposable2;
        }
    }

    /* JADX INFO: renamed from: b */
    static long m149429b(TimeUnit timeUnit) {
        return !f170662b ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: c */
    public abstract Worker mo149430c();

    /* JADX INFO: renamed from: e */
    public long mo149431e(TimeUnit timeUnit) {
        return m149429b(timeUnit);
    }

    /* JADX INFO: renamed from: f */
    public Disposable mo149432f(Runnable runnable) {
        return mo149433g(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: g */
    public Disposable mo149433g(Runnable runnable, long j3, TimeUnit timeUnit) {
        Worker workerMo149430c = mo149430c();
        DisposeTask disposeTask = new DisposeTask(RxJavaPlugins.m150540u(runnable), workerMo149430c);
        workerMo149430c.mo149438c(disposeTask, j3, timeUnit);
        return disposeTask;
    }

    /* JADX INFO: renamed from: h */
    public Disposable mo149434h(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
        Worker workerMo149430c = mo149430c();
        PeriodicDirectTask periodicDirectTask = new PeriodicDirectTask(RxJavaPlugins.m150540u(runnable), workerMo149430c);
        Disposable disposableMo149439e = workerMo149430c.mo149439e(periodicDirectTask, j3, j4, timeUnit);
        return disposableMo149439e == EmptyDisposable.INSTANCE ? disposableMo149439e : periodicDirectTask;
    }
}
