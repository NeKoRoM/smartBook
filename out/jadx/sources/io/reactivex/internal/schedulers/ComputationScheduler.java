package io.reactivex.internal.schedulers;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ComputationScheduler extends Scheduler implements SchedulerMultiWorkerSupport {

    /* JADX INFO: renamed from: g */
    static final FixedSchedulerPool f174838g;

    /* JADX INFO: renamed from: h */
    static final RxThreadFactory f174839h;

    /* JADX INFO: renamed from: i */
    static final int f174840i = m150346i(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* JADX INFO: renamed from: j */
    static final PoolWorker f174841j;

    /* JADX INFO: renamed from: d */
    final ThreadFactory f174842d;

    /* JADX INFO: renamed from: f */
    final AtomicReference f174843f;

    /* JADX INFO: loaded from: classes.dex */
    static final class EventLoopWorker extends Scheduler.Worker {

        /* JADX INFO: renamed from: b */
        private final ListCompositeDisposable f174844b;

        /* JADX INFO: renamed from: c */
        private final CompositeDisposable f174845c;

        /* JADX INFO: renamed from: d */
        private final ListCompositeDisposable f174846d;

        /* JADX INFO: renamed from: f */
        private final PoolWorker f174847f;

        /* JADX INFO: renamed from: g */
        volatile boolean f174848g;

        EventLoopWorker(PoolWorker poolWorker) {
            this.f174847f = poolWorker;
            ListCompositeDisposable listCompositeDisposable = new ListCompositeDisposable();
            this.f174844b = listCompositeDisposable;
            CompositeDisposable compositeDisposable = new CompositeDisposable();
            this.f174845c = compositeDisposable;
            ListCompositeDisposable listCompositeDisposable2 = new ListCompositeDisposable();
            this.f174846d = listCompositeDisposable2;
            listCompositeDisposable2.mo149458c(listCompositeDisposable);
            listCompositeDisposable2.mo149458c(compositeDisposable);
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: b */
        public Disposable mo149437b(Runnable runnable) {
            return this.f174848g ? EmptyDisposable.INSTANCE : this.f174847f.m150363f(runnable, 0L, TimeUnit.MILLISECONDS, this.f174844b);
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: c */
        public Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit) {
            return this.f174848g ? EmptyDisposable.INSTANCE : this.f174847f.m150363f(runnable, j3, timeUnit, this.f174845c);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174848g;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174848g) {
                return;
            }
            this.f174848g = true;
            this.f174846d.dispose();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class FixedSchedulerPool implements SchedulerMultiWorkerSupport {

        /* JADX INFO: renamed from: b */
        final int f174849b;

        /* JADX INFO: renamed from: c */
        final PoolWorker[] f174850c;

        /* JADX INFO: renamed from: d */
        long f174851d;

        FixedSchedulerPool(int i3, ThreadFactory threadFactory) {
            this.f174849b = i3;
            this.f174850c = new PoolWorker[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                this.f174850c[i4] = new PoolWorker(threadFactory);
            }
        }

        @Override // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport
        /* JADX INFO: renamed from: a */
        public void mo150347a(int i3, SchedulerMultiWorkerSupport.WorkerCallback workerCallback) {
            int i4 = this.f174849b;
            if (i4 == 0) {
                for (int i5 = 0; i5 < i3; i5++) {
                    workerCallback.mo150282a(i5, ComputationScheduler.f174841j);
                }
                return;
            }
            int i6 = ((int) this.f174851d) % i4;
            for (int i7 = 0; i7 < i3; i7++) {
                workerCallback.mo150282a(i7, new EventLoopWorker(this.f174850c[i6]));
                i6++;
                if (i6 == i4) {
                    i6 = 0;
                }
            }
            this.f174851d = i6;
        }

        /* JADX INFO: renamed from: b */
        public PoolWorker m150349b() {
            int i3 = this.f174849b;
            if (i3 == 0) {
                return ComputationScheduler.f174841j;
            }
            PoolWorker[] poolWorkerArr = this.f174850c;
            long j3 = this.f174851d;
            this.f174851d = 1 + j3;
            return poolWorkerArr[(int) (j3 % ((long) i3))];
        }

        /* JADX INFO: renamed from: c */
        public void m150350c() {
            for (PoolWorker poolWorker : this.f174850c) {
                poolWorker.dispose();
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class PoolWorker extends NewThreadWorker {
        PoolWorker(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        PoolWorker poolWorker = new PoolWorker(new RxThreadFactory("RxComputationShutdown"));
        f174841j = poolWorker;
        poolWorker.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f174839h = rxThreadFactory;
        FixedSchedulerPool fixedSchedulerPool = new FixedSchedulerPool(0, rxThreadFactory);
        f174838g = fixedSchedulerPool;
        fixedSchedulerPool.m150350c();
    }

    public ComputationScheduler() {
        this(f174839h);
    }

    public ComputationScheduler(ThreadFactory threadFactory) {
        this.f174842d = threadFactory;
        this.f174843f = new AtomicReference(f174838g);
        m150348j();
    }

    /* JADX INFO: renamed from: i */
    static int m150346i(int i3, int i4) {
        return (i4 <= 0 || i4 > i3) ? i3 : i4;
    }

    @Override // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport
    /* JADX INFO: renamed from: a */
    public void mo150347a(int i3, SchedulerMultiWorkerSupport.WorkerCallback workerCallback) {
        ObjectHelper.m149533e(i3, "number > 0 required");
        ((FixedSchedulerPool) this.f174843f.get()).mo150347a(i3, workerCallback);
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: c */
    public Scheduler.Worker mo149430c() {
        return new EventLoopWorker(((FixedSchedulerPool) this.f174843f.get()).m150349b());
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: g */
    public Disposable mo149433g(Runnable runnable, long j3, TimeUnit timeUnit) {
        return ((FixedSchedulerPool) this.f174843f.get()).m150349b().m150364g(runnable, j3, timeUnit);
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: h */
    public Disposable mo149434h(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
        return ((FixedSchedulerPool) this.f174843f.get()).m150349b().m150365h(runnable, j3, j4, timeUnit);
    }

    /* JADX INFO: renamed from: j */
    public void m150348j() {
        FixedSchedulerPool fixedSchedulerPool = new FixedSchedulerPool(f174840i, this.f174842d);
        if (AbstractC0565k.m3758a(this.f174843f, f174838g, fixedSchedulerPool)) {
            return;
        }
        fixedSchedulerPool.m150350c();
    }
}
