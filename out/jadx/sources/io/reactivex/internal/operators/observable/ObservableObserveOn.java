package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes9.dex */
public final class ObservableObserveOn<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Scheduler f173769c;

    /* JADX INFO: renamed from: d */
    final boolean f173770d;

    /* JADX INFO: renamed from: f */
    final int f173771f;

    /* JADX INFO: loaded from: classes7.dex */
    static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T>, Runnable {

        /* JADX INFO: renamed from: b */
        final Observer f173772b;

        /* JADX INFO: renamed from: c */
        final Scheduler.Worker f173773c;

        /* JADX INFO: renamed from: d */
        final boolean f173774d;

        /* JADX INFO: renamed from: f */
        final int f173775f;

        /* JADX INFO: renamed from: g */
        SimpleQueue f173776g;

        /* JADX INFO: renamed from: h */
        Disposable f173777h;

        /* JADX INFO: renamed from: i */
        Throwable f173778i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173779j;

        /* JADX INFO: renamed from: k */
        volatile boolean f173780k;

        /* JADX INFO: renamed from: l */
        int f173781l;

        /* JADX INFO: renamed from: m */
        boolean f173782m;

        ObserveOnObserver(Observer observer, Scheduler.Worker worker, boolean z2, int i3) {
            this.f173772b = observer;
            this.f173773c = worker;
            this.f173774d = z2;
            this.f173775f = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173777h, disposable)) {
                this.f173777h = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iMo149502j = queueDisposable.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f173781l = iMo149502j;
                        this.f173776g = queueDisposable;
                        this.f173779j = true;
                        this.f173772b.mo104236a(this);
                        m150126f();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f173781l = iMo149502j;
                        this.f173776g = queueDisposable;
                        this.f173772b.mo104236a(this);
                        return;
                    }
                }
                this.f173776g = new SpscLinkedArrayQueue(this.f173775f);
                this.f173772b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        boolean m150123b(boolean z2, boolean z3, Observer observer) {
            if (this.f173780k) {
                this.f173776g.clear();
                return true;
            }
            if (!z2) {
                return false;
            }
            Throwable th = this.f173778i;
            if (this.f173774d) {
                if (!z3) {
                    return false;
                }
                this.f173780k = true;
                if (th != null) {
                    observer.onError(th);
                } else {
                    observer.onComplete();
                }
                this.f173773c.dispose();
                return true;
            }
            if (th != null) {
                this.f173780k = true;
                this.f173776g.clear();
                observer.onError(th);
                this.f173773c.dispose();
                return true;
            }
            if (!z3) {
                return false;
            }
            this.f173780k = true;
            observer.onComplete();
            this.f173773c.dispose();
            return true;
        }

        /* JADX INFO: renamed from: c */
        void m150124c() {
            int iAddAndGet = 1;
            while (!this.f173780k) {
                boolean z2 = this.f173779j;
                Throwable th = this.f173778i;
                if (!this.f173774d && z2 && th != null) {
                    this.f173780k = true;
                    this.f173772b.onError(this.f173778i);
                    this.f173773c.dispose();
                    return;
                }
                this.f173772b.onNext(null);
                if (z2) {
                    this.f173780k = true;
                    Throwable th2 = this.f173778i;
                    if (th2 != null) {
                        this.f173772b.onError(th2);
                    } else {
                        this.f173772b.onComplete();
                    }
                    this.f173773c.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f173776g.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173780k;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173780k) {
                return;
            }
            this.f173780k = true;
            this.f173777h.dispose();
            this.f173773c.dispose();
            if (this.f173782m || getAndIncrement() != 0) {
                return;
            }
            this.f173776g.clear();
        }

        /* JADX INFO: renamed from: e */
        void m150125e() {
            SimpleQueue simpleQueue = this.f173776g;
            Observer observer = this.f173772b;
            int iAddAndGet = 1;
            while (!m150123b(this.f173779j, simpleQueue.isEmpty(), observer)) {
                while (true) {
                    boolean z2 = this.f173779j;
                    try {
                        Object objPoll = simpleQueue.poll();
                        boolean z3 = objPoll == null;
                        if (m150123b(z2, z3, observer)) {
                            return;
                        }
                        if (z3) {
                            break;
                        } else {
                            observer.onNext(objPoll);
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f173780k = true;
                        this.f173777h.dispose();
                        simpleQueue.clear();
                        observer.onError(th);
                        this.f173773c.dispose();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        void m150126f() {
            if (getAndIncrement() == 0) {
                this.f173773c.mo149437b(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f173776g.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.f173782m = true;
            return 2;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173779j) {
                return;
            }
            this.f173779j = true;
            m150126f();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173779j) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f173778i = th;
            this.f173779j = true;
            m150126f();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173779j) {
                return;
            }
            if (this.f173781l != 2) {
                this.f173776g.offer(obj);
            }
            m150126f();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            return this.f173776g.poll();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f173782m) {
                m150124c();
            } else {
                m150125e();
            }
        }
    }

    public ObservableObserveOn(ObservableSource observableSource, Scheduler scheduler, boolean z2, int i3) {
        super(observableSource);
        this.f173769c = scheduler;
        this.f173770d = z2;
        this.f173771f = i3;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        Scheduler scheduler = this.f173769c;
        if (scheduler instanceof TrampolineScheduler) {
            this.f173099b.mo149407b(observer);
        } else {
            this.f173099b.mo149407b(new ObserveOnObserver(observer, scheduler.mo149430c(), this.f173770d, this.f173771f));
        }
    }
}
