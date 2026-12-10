package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ExecutorScheduler extends Scheduler {

    /* JADX INFO: renamed from: g */
    static final Scheduler f174853g = Schedulers.m150589b();

    /* JADX INFO: renamed from: d */
    final boolean f174854d;

    /* JADX INFO: renamed from: f */
    final Executor f174855f;

    final class DelayedDispose implements Runnable {

        /* JADX INFO: renamed from: b */
        private final DelayedRunnable f174856b;

        DelayedDispose(DelayedRunnable delayedRunnable) {
            this.f174856b = delayedRunnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            DelayedRunnable delayedRunnable = this.f174856b;
            delayedRunnable.f174859c.m149505a(ExecutorScheduler.this.mo149432f(delayedRunnable));
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, Disposable, SchedulerRunnableIntrospection {

        /* JADX INFO: renamed from: b */
        final SequentialDisposable f174858b;

        /* JADX INFO: renamed from: c */
        final SequentialDisposable f174859c;

        DelayedRunnable(Runnable runnable) {
            super(runnable);
            this.f174858b = new SequentialDisposable();
            this.f174859c = new SequentialDisposable();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == null;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (getAndSet(null) != null) {
                this.f174858b.dispose();
                this.f174859c.dispose();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                    lazySet(null);
                    this.f174858b.lazySet(DisposableHelper.DISPOSED);
                    SequentialDisposable sequentialDisposable = this.f174859c;
                } finally {
                    lazySet(null);
                    this.f174858b.lazySet(DisposableHelper.DISPOSED);
                    this.f174859c.lazySet(DisposableHelper.DISPOSED);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class ExecutorWorker extends Scheduler.Worker implements Runnable {

        /* JADX INFO: renamed from: b */
        final boolean f174860b;

        /* JADX INFO: renamed from: c */
        final Executor f174861c;

        /* JADX INFO: renamed from: f */
        volatile boolean f174863f;

        /* JADX INFO: renamed from: g */
        final AtomicInteger f174864g = new AtomicInteger();

        /* JADX INFO: renamed from: h */
        final CompositeDisposable f174865h = new CompositeDisposable();

        /* JADX INFO: renamed from: d */
        final MpscLinkedQueue f174862d = new MpscLinkedQueue();

        /* JADX INFO: loaded from: classes14.dex */
        static final class BooleanRunnable extends AtomicBoolean implements Runnable, Disposable {

            /* JADX INFO: renamed from: b */
            final Runnable f174866b;

            BooleanRunnable(Runnable runnable) {
                this.f174866b = runnable;
            }

            @Override // io.reactivex.disposables.Disposable
            /* JADX INFO: renamed from: d */
            public boolean mo149435d() {
                return get();
            }

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                lazySet(true);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.f174866b.run();
                } finally {
                    lazySet(true);
                }
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        static final class InterruptibleRunnable extends AtomicInteger implements Runnable, Disposable {

            /* JADX INFO: renamed from: b */
            final Runnable f174867b;

            /* JADX INFO: renamed from: c */
            final DisposableContainer f174868c;

            /* JADX INFO: renamed from: d */
            volatile Thread f174869d;

            InterruptibleRunnable(Runnable runnable, DisposableContainer disposableContainer) {
                this.f174867b = runnable;
                this.f174868c = disposableContainer;
            }

            /* JADX INFO: renamed from: a */
            void m150351a() {
                DisposableContainer disposableContainer = this.f174868c;
                if (disposableContainer != null) {
                    disposableContainer.mo149457b(this);
                }
            }

            @Override // io.reactivex.disposables.Disposable
            /* JADX INFO: renamed from: d */
            public boolean mo149435d() {
                return get() >= 2;
            }

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                while (true) {
                    int i3 = get();
                    if (i3 >= 2) {
                        return;
                    }
                    if (i3 == 0) {
                        if (compareAndSet(0, 4)) {
                            m150351a();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.f174869d;
                        if (thread != null) {
                            thread.interrupt();
                            this.f174869d = null;
                        }
                        set(4);
                        m150351a();
                        return;
                    }
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.f174869d = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.f174869d = null;
                        return;
                    }
                    try {
                        this.f174867b.run();
                        this.f174869d = null;
                        if (compareAndSet(1, 2)) {
                        }
                    } finally {
                        this.f174869d = null;
                        if (compareAndSet(1, 2)) {
                            m150351a();
                        } else {
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                        }
                    }
                }
            }
        }

        final class SequentialDispose implements Runnable {

            /* JADX INFO: renamed from: b */
            private final SequentialDisposable f174870b;

            /* JADX INFO: renamed from: c */
            private final Runnable f174871c;

            SequentialDispose(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.f174870b = sequentialDisposable;
                this.f174871c = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f174870b.m149505a(ExecutorWorker.this.mo149437b(this.f174871c));
            }
        }

        public ExecutorWorker(Executor executor, boolean z2) {
            this.f174861c = executor;
            this.f174860b = z2;
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: b */
        public Disposable mo149437b(Runnable runnable) {
            Disposable booleanRunnable;
            if (this.f174863f) {
                return EmptyDisposable.INSTANCE;
            }
            Runnable runnableM150540u = RxJavaPlugins.m150540u(runnable);
            if (this.f174860b) {
                booleanRunnable = new InterruptibleRunnable(runnableM150540u, this.f174865h);
                this.f174865h.mo149458c(booleanRunnable);
            } else {
                booleanRunnable = new BooleanRunnable(runnableM150540u);
            }
            this.f174862d.offer(booleanRunnable);
            if (this.f174864g.getAndIncrement() == 0) {
                try {
                    this.f174861c.execute(this);
                } catch (RejectedExecutionException e3) {
                    this.f174863f = true;
                    this.f174862d.clear();
                    RxJavaPlugins.m150538s(e3);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return booleanRunnable;
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: c */
        public Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit) {
            if (j3 <= 0) {
                return mo149437b(runnable);
            }
            if (this.f174863f) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new SequentialDispose(sequentialDisposable2, RxJavaPlugins.m150540u(runnable)), this.f174865h);
            this.f174865h.mo149458c(scheduledRunnable);
            Executor executor = this.f174861c;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.m150368a(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j3, timeUnit));
                } catch (RejectedExecutionException e3) {
                    this.f174863f = true;
                    RxJavaPlugins.m150538s(e3);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.m150368a(new DisposeOnCancel(ExecutorScheduler.f174853g.mo149433g(scheduledRunnable, j3, timeUnit)));
            }
            sequentialDisposable.m149505a(scheduledRunnable);
            return sequentialDisposable2;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174863f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174863f) {
                return;
            }
            this.f174863f = true;
            this.f174865h.dispose();
            if (this.f174864g.getAndIncrement() == 0) {
                this.f174862d.clear();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            MpscLinkedQueue mpscLinkedQueue = this.f174862d;
            int iAddAndGet = 1;
            while (!this.f174863f) {
                while (true) {
                    Runnable runnable = (Runnable) mpscLinkedQueue.poll();
                    if (runnable == null) {
                        break;
                    }
                    runnable.run();
                    if (this.f174863f) {
                        mpscLinkedQueue.clear();
                        return;
                    }
                }
                if (this.f174863f) {
                    mpscLinkedQueue.clear();
                    return;
                } else {
                    iAddAndGet = this.f174864g.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            mpscLinkedQueue.clear();
        }
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: c */
    public Scheduler.Worker mo149430c() {
        return new ExecutorWorker(this.f174855f, this.f174854d);
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: f */
    public Disposable mo149432f(Runnable runnable) {
        Runnable runnableM150540u = RxJavaPlugins.m150540u(runnable);
        try {
            if (this.f174855f instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableM150540u);
                scheduledDirectTask.m150345a(((ExecutorService) this.f174855f).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            if (this.f174854d) {
                ExecutorWorker.InterruptibleRunnable interruptibleRunnable = new ExecutorWorker.InterruptibleRunnable(runnableM150540u, null);
                this.f174855f.execute(interruptibleRunnable);
                return interruptibleRunnable;
            }
            ExecutorWorker.BooleanRunnable booleanRunnable = new ExecutorWorker.BooleanRunnable(runnableM150540u);
            this.f174855f.execute(booleanRunnable);
            return booleanRunnable;
        } catch (RejectedExecutionException e3) {
            RxJavaPlugins.m150538s(e3);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: g */
    public Disposable mo149433g(Runnable runnable, long j3, TimeUnit timeUnit) {
        Runnable runnableM150540u = RxJavaPlugins.m150540u(runnable);
        if (!(this.f174855f instanceof ScheduledExecutorService)) {
            DelayedRunnable delayedRunnable = new DelayedRunnable(runnableM150540u);
            delayedRunnable.f174858b.m149505a(f174853g.mo149433g(new DelayedDispose(delayedRunnable), j3, timeUnit));
            return delayedRunnable;
        }
        try {
            ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableM150540u);
            scheduledDirectTask.m150345a(((ScheduledExecutorService) this.f174855f).schedule(scheduledDirectTask, j3, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e3) {
            RxJavaPlugins.m150538s(e3);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: h */
    public Disposable mo149434h(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
        if (!(this.f174855f instanceof ScheduledExecutorService)) {
            return super.mo149434h(runnable, j3, j4, timeUnit);
        }
        try {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(RxJavaPlugins.m150540u(runnable));
            scheduledDirectPeriodicTask.m150345a(((ScheduledExecutorService) this.f174855f).scheduleAtFixedRate(scheduledDirectPeriodicTask, j3, j4, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e3) {
            RxJavaPlugins.m150538s(e3);
            return EmptyDisposable.INSTANCE;
        }
    }
}
