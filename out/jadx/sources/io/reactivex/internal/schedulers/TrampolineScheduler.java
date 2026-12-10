package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class TrampolineScheduler extends Scheduler {

    /* JADX INFO: renamed from: d */
    private static final TrampolineScheduler f174942d = new TrampolineScheduler();

    /* JADX INFO: loaded from: classes14.dex */
    static final class SleepingRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        private final Runnable f174943b;

        /* JADX INFO: renamed from: c */
        private final TrampolineWorker f174944c;

        /* JADX INFO: renamed from: d */
        private final long f174945d;

        SleepingRunnable(Runnable runnable, TrampolineWorker trampolineWorker, long j3) {
            this.f174943b = runnable;
            this.f174944c = trampolineWorker;
            this.f174945d = j3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f174944c.f174953f) {
                return;
            }
            long jMo149436a = this.f174944c.mo149436a(TimeUnit.MILLISECONDS);
            long j3 = this.f174945d;
            if (j3 > jMo149436a) {
                try {
                    Thread.sleep(j3 - jMo149436a);
                } catch (InterruptedException e3) {
                    Thread.currentThread().interrupt();
                    RxJavaPlugins.m150538s(e3);
                    return;
                }
            }
            if (this.f174944c.f174953f) {
                return;
            }
            this.f174943b.run();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class TimedRunnable implements Comparable<TimedRunnable> {

        /* JADX INFO: renamed from: b */
        final Runnable f174946b;

        /* JADX INFO: renamed from: c */
        final long f174947c;

        /* JADX INFO: renamed from: d */
        final int f174948d;

        /* JADX INFO: renamed from: f */
        volatile boolean f174949f;

        TimedRunnable(Runnable runnable, Long l2, int i3) {
            this.f174946b = runnable;
            this.f174947c = l2.longValue();
            this.f174948d = i3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(TimedRunnable timedRunnable) {
            int iM149530b = ObjectHelper.m149530b(this.f174947c, timedRunnable.f174947c);
            return iM149530b == 0 ? ObjectHelper.m149529a(this.f174948d, timedRunnable.f174948d) : iM149530b;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class TrampolineWorker extends Scheduler.Worker implements Disposable {

        /* JADX INFO: renamed from: b */
        final PriorityBlockingQueue f174950b = new PriorityBlockingQueue();

        /* JADX INFO: renamed from: c */
        private final AtomicInteger f174951c = new AtomicInteger();

        /* JADX INFO: renamed from: d */
        final AtomicInteger f174952d = new AtomicInteger();

        /* JADX INFO: renamed from: f */
        volatile boolean f174953f;

        /* JADX INFO: loaded from: classes9.dex */
        final class AppendToQueueTask implements Runnable {

            /* JADX INFO: renamed from: b */
            final TimedRunnable f174954b;

            AppendToQueueTask(TimedRunnable timedRunnable) {
                this.f174954b = timedRunnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f174954b.f174949f = true;
                TrampolineWorker.this.f174950b.remove(this.f174954b);
            }
        }

        TrampolineWorker() {
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: b */
        public Disposable mo149437b(Runnable runnable) {
            return m150382f(runnable, mo149436a(TimeUnit.MILLISECONDS));
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: c */
        public Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit) {
            long jMo149436a = mo149436a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j3);
            return m150382f(new SleepingRunnable(runnable, this, jMo149436a), jMo149436a);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174953f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174953f = true;
        }

        /* JADX INFO: renamed from: f */
        Disposable m150382f(Runnable runnable, long j3) {
            if (this.f174953f) {
                return EmptyDisposable.INSTANCE;
            }
            TimedRunnable timedRunnable = new TimedRunnable(runnable, Long.valueOf(j3), this.f174952d.incrementAndGet());
            this.f174950b.add(timedRunnable);
            if (this.f174951c.getAndIncrement() != 0) {
                return Disposables.m149464c(new AppendToQueueTask(timedRunnable));
            }
            int iAddAndGet = 1;
            while (!this.f174953f) {
                TimedRunnable timedRunnable2 = (TimedRunnable) this.f174950b.poll();
                if (timedRunnable2 == null) {
                    iAddAndGet = this.f174951c.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!timedRunnable2.f174949f) {
                    timedRunnable2.f174946b.run();
                }
            }
            this.f174950b.clear();
            return EmptyDisposable.INSTANCE;
        }
    }

    TrampolineScheduler() {
    }

    /* JADX INFO: renamed from: i */
    public static TrampolineScheduler m150380i() {
        return f174942d;
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: c */
    public Scheduler.Worker mo149430c() {
        return new TrampolineWorker();
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: f */
    public Disposable mo149432f(Runnable runnable) {
        RxJavaPlugins.m150540u(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: g */
    public Disposable mo149433g(Runnable runnable, long j3, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j3);
            RxJavaPlugins.m150540u(runnable).run();
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            RxJavaPlugins.m150538s(e3);
        }
        return EmptyDisposable.INSTANCE;
    }
}
