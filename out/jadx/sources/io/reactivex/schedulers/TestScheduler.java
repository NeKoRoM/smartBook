package io.reactivex.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class TestScheduler extends Scheduler {

    /* JADX INFO: renamed from: d */
    final Queue f175245d;

    /* JADX INFO: renamed from: f */
    long f175246f;

    /* JADX INFO: renamed from: g */
    volatile long f175247g;

    /* JADX INFO: loaded from: classes7.dex */
    final class TestWorker extends Scheduler.Worker {

        /* JADX INFO: renamed from: b */
        volatile boolean f175248b;

        /* JADX INFO: loaded from: classes5.dex */
        final class QueueRemove implements Runnable {

            /* JADX INFO: renamed from: b */
            final TimedRunnable f175250b;

            QueueRemove(TimedRunnable timedRunnable) {
                this.f175250b = timedRunnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                TestScheduler.this.f175245d.remove(this.f175250b);
            }
        }

        TestWorker() {
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: a */
        public long mo149436a(TimeUnit timeUnit) {
            return TestScheduler.this.mo149431e(timeUnit);
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: b */
        public Disposable mo149437b(Runnable runnable) {
            if (this.f175248b) {
                return EmptyDisposable.INSTANCE;
            }
            TestScheduler testScheduler = TestScheduler.this;
            long j3 = testScheduler.f175246f;
            testScheduler.f175246f = 1 + j3;
            TimedRunnable timedRunnable = new TimedRunnable(this, 0L, runnable, j3);
            TestScheduler.this.f175245d.add(timedRunnable);
            return Disposables.m149464c(new QueueRemove(timedRunnable));
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: c */
        public Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit) {
            if (this.f175248b) {
                return EmptyDisposable.INSTANCE;
            }
            long nanos = TestScheduler.this.f175247g + timeUnit.toNanos(j3);
            TestScheduler testScheduler = TestScheduler.this;
            long j4 = testScheduler.f175246f;
            testScheduler.f175246f = 1 + j4;
            TimedRunnable timedRunnable = new TimedRunnable(this, nanos, runnable, j4);
            TestScheduler.this.f175245d.add(timedRunnable);
            return Disposables.m149464c(new QueueRemove(timedRunnable));
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f175248b;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f175248b = true;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class TimedRunnable implements Comparable<TimedRunnable> {

        /* JADX INFO: renamed from: b */
        final long f175252b;

        /* JADX INFO: renamed from: c */
        final Runnable f175253c;

        /* JADX INFO: renamed from: d */
        final TestWorker f175254d;

        /* JADX INFO: renamed from: f */
        final long f175255f;

        TimedRunnable(TestWorker testWorker, long j3, Runnable runnable, long j4) {
            this.f175252b = j3;
            this.f175253c = runnable;
            this.f175254d = testWorker;
            this.f175255f = j4;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(TimedRunnable timedRunnable) {
            long j3 = this.f175252b;
            long j4 = timedRunnable.f175252b;
            return j3 == j4 ? ObjectHelper.m149530b(this.f175255f, timedRunnable.f175255f) : ObjectHelper.m149530b(j3, j4);
        }

        public String toString() {
            return String.format("TimedRunnable(time = %d, run = %s)", Long.valueOf(this.f175252b), this.f175253c.toString());
        }
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: c */
    public Scheduler.Worker mo149430c() {
        return new TestWorker();
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: e */
    public long mo149431e(TimeUnit timeUnit) {
        return timeUnit.convert(this.f175247g, TimeUnit.NANOSECONDS);
    }
}
