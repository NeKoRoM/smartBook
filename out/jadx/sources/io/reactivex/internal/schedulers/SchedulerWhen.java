package io.reactivex.internal.schedulers;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Function;
import io.reactivex.processors.FlowableProcessor;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public class SchedulerWhen extends Scheduler implements Disposable {

    /* JADX INFO: renamed from: h */
    static final Disposable f174918h = new SubscribedDisposable();

    /* JADX INFO: renamed from: i */
    static final Disposable f174919i = Disposables.m149462a();

    /* JADX INFO: renamed from: d */
    private final Scheduler f174920d;

    /* JADX INFO: renamed from: f */
    private final FlowableProcessor f174921f;

    /* JADX INFO: renamed from: g */
    private Disposable f174922g;

    static final class CreateWorkerFunction implements Function<ScheduledAction, Completable> {

        /* JADX INFO: renamed from: b */
        final Scheduler.Worker f174923b;

        /* JADX INFO: loaded from: classes.dex */
        final class WorkerCompletable extends Completable {

            /* JADX INFO: renamed from: b */
            final ScheduledAction f174924b;

            WorkerCompletable(ScheduledAction scheduledAction) {
                this.f174924b = scheduledAction;
            }

            @Override // io.reactivex.Completable
            /* JADX INFO: renamed from: c */
            protected void mo149357c(CompletableObserver completableObserver) {
                completableObserver.mo149358a(this.f174924b);
                this.f174924b.m150378a(CreateWorkerFunction.this.f174923b, completableObserver);
            }
        }

        CreateWorkerFunction(Scheduler.Worker worker) {
            this.f174923b = worker;
        }

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Completable apply(ScheduledAction scheduledAction) {
            return new WorkerCompletable(scheduledAction);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static class DelayedAction extends ScheduledAction {

        /* JADX INFO: renamed from: b */
        private final Runnable f174926b;

        /* JADX INFO: renamed from: c */
        private final long f174927c;

        /* JADX INFO: renamed from: d */
        private final TimeUnit f174928d;

        DelayedAction(Runnable runnable, long j3, TimeUnit timeUnit) {
            this.f174926b = runnable;
            this.f174927c = j3;
            this.f174928d = timeUnit;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        /* JADX INFO: renamed from: b */
        protected Disposable mo150377b(Scheduler.Worker worker, CompletableObserver completableObserver) {
            return worker.mo149438c(new OnCompletedAction(this.f174926b, completableObserver), this.f174927c, this.f174928d);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static class ImmediateAction extends ScheduledAction {

        /* JADX INFO: renamed from: b */
        private final Runnable f174929b;

        ImmediateAction(Runnable runnable) {
            this.f174929b = runnable;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        /* JADX INFO: renamed from: b */
        protected Disposable mo150377b(Scheduler.Worker worker, CompletableObserver completableObserver) {
            return worker.mo149437b(new OnCompletedAction(this.f174929b, completableObserver));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class OnCompletedAction implements Runnable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f174930b;

        /* JADX INFO: renamed from: c */
        final Runnable f174931c;

        OnCompletedAction(Runnable runnable, CompletableObserver completableObserver) {
            this.f174931c = runnable;
            this.f174930b = completableObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f174931c.run();
            } finally {
                this.f174930b.onComplete();
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class QueueWorker extends Scheduler.Worker {

        /* JADX INFO: renamed from: b */
        private final AtomicBoolean f174932b = new AtomicBoolean();

        /* JADX INFO: renamed from: c */
        private final FlowableProcessor f174933c;

        /* JADX INFO: renamed from: d */
        private final Scheduler.Worker f174934d;

        QueueWorker(FlowableProcessor flowableProcessor, Scheduler.Worker worker) {
            this.f174933c = flowableProcessor;
            this.f174934d = worker;
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: b */
        public Disposable mo149437b(Runnable runnable) {
            ImmediateAction immediateAction = new ImmediateAction(runnable);
            this.f174933c.onNext(immediateAction);
            return immediateAction;
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: c */
        public Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit) {
            DelayedAction delayedAction = new DelayedAction(runnable, j3, timeUnit);
            this.f174933c.onNext(delayedAction);
            return delayedAction;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174932b.get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174932b.compareAndSet(false, true)) {
                this.f174933c.onComplete();
                this.f174934d.dispose();
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static abstract class ScheduledAction extends AtomicReference<Disposable> implements Disposable {
        ScheduledAction() {
            super(SchedulerWhen.f174918h);
        }

        /* JADX INFO: renamed from: a */
        void m150378a(Scheduler.Worker worker, CompletableObserver completableObserver) {
            Disposable disposable;
            Disposable disposable2 = get();
            if (disposable2 != SchedulerWhen.f174919i && disposable2 == (disposable = SchedulerWhen.f174918h)) {
                Disposable disposableMo150377b = mo150377b(worker, completableObserver);
                if (compareAndSet(disposable, disposableMo150377b)) {
                    return;
                }
                disposableMo150377b.dispose();
            }
        }

        /* JADX INFO: renamed from: b */
        protected abstract Disposable mo150377b(Scheduler.Worker worker, CompletableObserver completableObserver);

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get().mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Disposable disposable;
            Disposable disposable2 = SchedulerWhen.f174919i;
            do {
                disposable = get();
                if (disposable == SchedulerWhen.f174919i) {
                    return;
                }
            } while (!compareAndSet(disposable, disposable2));
            if (disposable != SchedulerWhen.f174918h) {
                disposable.dispose();
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class SubscribedDisposable implements Disposable {
        SubscribedDisposable() {
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return false;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
        }
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: c */
    public Scheduler.Worker mo149430c() {
        Scheduler.Worker workerMo149430c = this.f174920d.mo149430c();
        FlowableProcessor flowableProcessorM150555z = UnicastProcessor.m150580B().m150555z();
        Flowable flowableM149367i = flowableProcessorM150555z.m149367i(new CreateWorkerFunction(workerMo149430c));
        QueueWorker queueWorker = new QueueWorker(flowableProcessorM150555z, workerMo149430c);
        this.f174921f.onNext(flowableM149367i);
        return queueWorker;
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f174922g.mo149435d();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.f174922g.dispose();
    }
}
