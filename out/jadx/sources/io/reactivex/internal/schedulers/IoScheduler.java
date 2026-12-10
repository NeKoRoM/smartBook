package io.reactivex.internal.schedulers;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class IoScheduler extends Scheduler {

    /* JADX INFO: renamed from: g */
    static final RxThreadFactory f174882g;

    /* JADX INFO: renamed from: h */
    static final RxThreadFactory f174883h;

    /* JADX INFO: renamed from: k */
    static final ThreadWorker f174886k;

    /* JADX INFO: renamed from: l */
    static boolean f174887l;

    /* JADX INFO: renamed from: m */
    static final CachedWorkerPool f174888m;

    /* JADX INFO: renamed from: d */
    final ThreadFactory f174889d;

    /* JADX INFO: renamed from: f */
    final AtomicReference f174890f;

    /* JADX INFO: renamed from: j */
    private static final TimeUnit f174885j = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: i */
    private static final long f174884i = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* JADX INFO: loaded from: classes14.dex */
    static final class CachedWorkerPool implements Runnable {

        /* JADX INFO: renamed from: b */
        private final long f174891b;

        /* JADX INFO: renamed from: c */
        private final ConcurrentLinkedQueue f174892c;

        /* JADX INFO: renamed from: d */
        final CompositeDisposable f174893d;

        /* JADX INFO: renamed from: f */
        private final ScheduledExecutorService f174894f;

        /* JADX INFO: renamed from: g */
        private final Future f174895g;

        /* JADX INFO: renamed from: h */
        private final ThreadFactory f174896h;

        CachedWorkerPool(long j3, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j3) : 0L;
            this.f174891b = nanos;
            this.f174892c = new ConcurrentLinkedQueue();
            this.f174893d = new CompositeDisposable();
            this.f174896h = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, IoScheduler.f174883h);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.f174894f = scheduledExecutorServiceNewScheduledThreadPool;
            this.f174895g = scheduledFutureScheduleWithFixedDelay;
        }

        /* JADX INFO: renamed from: a */
        void m150356a() {
            if (this.f174892c.isEmpty()) {
                return;
            }
            long jM150358c = m150358c();
            for (ThreadWorker threadWorker : this.f174892c) {
                if (threadWorker.m150361j() > jM150358c) {
                    return;
                }
                if (this.f174892c.remove(threadWorker)) {
                    this.f174893d.mo149456a(threadWorker);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        ThreadWorker m150357b() {
            if (this.f174893d.mo149435d()) {
                return IoScheduler.f174886k;
            }
            while (!this.f174892c.isEmpty()) {
                ThreadWorker threadWorker = (ThreadWorker) this.f174892c.poll();
                if (threadWorker != null) {
                    return threadWorker;
                }
            }
            ThreadWorker threadWorker2 = new ThreadWorker(this.f174896h);
            this.f174893d.mo149458c(threadWorker2);
            return threadWorker2;
        }

        /* JADX INFO: renamed from: c */
        long m150358c() {
            return System.nanoTime();
        }

        /* JADX INFO: renamed from: d */
        void m150359d(ThreadWorker threadWorker) {
            threadWorker.m150362k(m150358c() + this.f174891b);
            this.f174892c.offer(threadWorker);
        }

        /* JADX INFO: renamed from: e */
        void m150360e() {
            this.f174893d.dispose();
            Future future = this.f174895g;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f174894f;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m150356a();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class EventLoopWorker extends Scheduler.Worker implements Runnable {

        /* JADX INFO: renamed from: c */
        private final CachedWorkerPool f174898c;

        /* JADX INFO: renamed from: d */
        private final ThreadWorker f174899d;

        /* JADX INFO: renamed from: f */
        final AtomicBoolean f174900f = new AtomicBoolean();

        /* JADX INFO: renamed from: b */
        private final CompositeDisposable f174897b = new CompositeDisposable();

        EventLoopWorker(CachedWorkerPool cachedWorkerPool) {
            this.f174898c = cachedWorkerPool;
            this.f174899d = cachedWorkerPool.m150357b();
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: c */
        public Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit) {
            return this.f174897b.mo149435d() ? EmptyDisposable.INSTANCE : this.f174899d.m150363f(runnable, j3, timeUnit, this.f174897b);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174900f.get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174900f.compareAndSet(false, true)) {
                this.f174897b.dispose();
                if (IoScheduler.f174887l) {
                    this.f174899d.m150363f(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.f174898c.m150359d(this.f174899d);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f174898c.m150359d(this.f174899d);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class ThreadWorker extends NewThreadWorker {

        /* JADX INFO: renamed from: d */
        private long f174901d;

        ThreadWorker(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f174901d = 0L;
        }

        /* JADX INFO: renamed from: j */
        public long m150361j() {
            return this.f174901d;
        }

        /* JADX INFO: renamed from: k */
        public void m150362k(long j3) {
            this.f174901d = j3;
        }
    }

    static {
        ThreadWorker threadWorker = new ThreadWorker(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        f174886k = threadWorker;
        threadWorker.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        f174882g = rxThreadFactory;
        f174883h = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        f174887l = Boolean.getBoolean("rx2.io-scheduled-release");
        CachedWorkerPool cachedWorkerPool = new CachedWorkerPool(0L, null, rxThreadFactory);
        f174888m = cachedWorkerPool;
        cachedWorkerPool.m150360e();
    }

    public IoScheduler() {
        this(f174882g);
    }

    public IoScheduler(ThreadFactory threadFactory) {
        this.f174889d = threadFactory;
        this.f174890f = new AtomicReference(f174888m);
        m150355i();
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: c */
    public Scheduler.Worker mo149430c() {
        return new EventLoopWorker((CachedWorkerPool) this.f174890f.get());
    }

    /* JADX INFO: renamed from: i */
    public void m150355i() {
        CachedWorkerPool cachedWorkerPool = new CachedWorkerPool(f174884i, f174885j, this.f174889d);
        if (AbstractC0565k.m3758a(this.f174890f, f174888m, cachedWorkerPool)) {
            return;
        }
        cachedWorkerPool.m150360e();
    }
}
