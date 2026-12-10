package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class ObservableThrottleLatest<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f174151c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f174152d;

    /* JADX INFO: renamed from: f */
    final Scheduler f174153f;

    /* JADX INFO: renamed from: g */
    final boolean f174154g;

    /* JADX INFO: loaded from: classes7.dex */
    static final class ThrottleLatestObserver<T> extends AtomicInteger implements Observer<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final Observer f174155b;

        /* JADX INFO: renamed from: c */
        final long f174156c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f174157d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f174158f;

        /* JADX INFO: renamed from: g */
        final boolean f174159g;

        /* JADX INFO: renamed from: h */
        final AtomicReference f174160h = new AtomicReference();

        /* JADX INFO: renamed from: i */
        Disposable f174161i;

        /* JADX INFO: renamed from: j */
        volatile boolean f174162j;

        /* JADX INFO: renamed from: k */
        Throwable f174163k;

        /* JADX INFO: renamed from: l */
        volatile boolean f174164l;

        /* JADX INFO: renamed from: m */
        volatile boolean f174165m;

        /* JADX INFO: renamed from: n */
        boolean f174166n;

        ThrottleLatestObserver(Observer observer, long j3, TimeUnit timeUnit, Scheduler.Worker worker, boolean z2) {
            this.f174155b = observer;
            this.f174156c = j3;
            this.f174157d = timeUnit;
            this.f174158f = worker;
            this.f174159g = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174161i, disposable)) {
                this.f174161i = disposable;
                this.f174155b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150206b() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference atomicReference = this.f174160h;
            Observer observer = this.f174155b;
            int iAddAndGet = 1;
            while (!this.f174164l) {
                boolean z2 = this.f174162j;
                if (z2 && this.f174163k != null) {
                    atomicReference.lazySet(null);
                    observer.onError(this.f174163k);
                    this.f174158f.dispose();
                    return;
                }
                boolean z3 = atomicReference.get() == null;
                if (z2) {
                    Object andSet = atomicReference.getAndSet(null);
                    if (!z3 && this.f174159g) {
                        observer.onNext(andSet);
                    }
                    observer.onComplete();
                    this.f174158f.dispose();
                    return;
                }
                if (z3) {
                    if (this.f174165m) {
                        this.f174166n = false;
                        this.f174165m = false;
                    }
                } else if (!this.f174166n || this.f174165m) {
                    observer.onNext(atomicReference.getAndSet(null));
                    this.f174165m = false;
                    this.f174166n = true;
                    this.f174158f.mo149438c(this, this.f174156c, this.f174157d);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174164l;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174164l = true;
            this.f174161i.dispose();
            this.f174158f.dispose();
            if (getAndIncrement() == 0) {
                this.f174160h.lazySet(null);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174162j = true;
            m150206b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174163k = th;
            this.f174162j = true;
            m150206b();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174160h.set(obj);
            m150206b();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f174165m = true;
            m150206b();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new ThrottleLatestObserver(observer, this.f174151c, this.f174152d, this.f174153f.mo149430c(), this.f174154g));
    }
}
