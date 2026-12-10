package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableTimeoutTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f174189c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f174190d;

    /* JADX INFO: renamed from: f */
    final Scheduler f174191f;

    /* JADX INFO: renamed from: g */
    final ObservableSource f174192g;

    /* JADX INFO: loaded from: classes10.dex */
    static final class FallbackObserver<T> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f174193b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f174194c;

        FallbackObserver(Observer observer, AtomicReference atomicReference) {
            this.f174193b = observer;
            this.f174194c = atomicReference;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149489c(this.f174194c, disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174193b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174193b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174193b.onNext(obj);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, TimeoutSupport {

        /* JADX INFO: renamed from: b */
        final Observer f174195b;

        /* JADX INFO: renamed from: c */
        final long f174196c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f174197d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f174198f;

        /* JADX INFO: renamed from: g */
        final SequentialDisposable f174199g = new SequentialDisposable();

        /* JADX INFO: renamed from: h */
        final AtomicLong f174200h = new AtomicLong();

        /* JADX INFO: renamed from: i */
        final AtomicReference f174201i = new AtomicReference();

        /* JADX INFO: renamed from: j */
        ObservableSource f174202j;

        TimeoutFallbackObserver(Observer observer, long j3, TimeUnit timeUnit, Scheduler.Worker worker, ObservableSource observableSource) {
            this.f174195b = observer;
            this.f174196c = j3;
            this.f174197d = timeUnit;
            this.f174198f = worker;
            this.f174202j = observableSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f174201i, disposable);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        /* JADX INFO: renamed from: c */
        public void mo150208c(long j3) {
            if (this.f174200h.compareAndSet(j3, Long.MAX_VALUE)) {
                DisposableHelper.m149487a(this.f174201i);
                ObservableSource observableSource = this.f174202j;
                this.f174202j = null;
                observableSource.mo149407b(new FallbackObserver(this.f174195b, this));
                this.f174198f.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f174201i);
            DisposableHelper.m149487a(this);
            this.f174198f.dispose();
        }

        /* JADX INFO: renamed from: e */
        void m150211e(long j3) {
            this.f174199g.m149505a(this.f174198f.mo149438c(new TimeoutTask(j3, this), this.f174196c, this.f174197d));
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174200h.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f174199g.dispose();
                this.f174195b.onComplete();
                this.f174198f.dispose();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174200h.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174199g.dispose();
            this.f174195b.onError(th);
            this.f174198f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            long j3 = this.f174200h.get();
            if (j3 != Long.MAX_VALUE) {
                long j4 = 1 + j3;
                if (this.f174200h.compareAndSet(j3, j4)) {
                    this.f174199g.get().dispose();
                    this.f174195b.onNext(obj);
                    m150211e(j4);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class TimeoutObserver<T> extends AtomicLong implements Observer<T>, Disposable, TimeoutSupport {

        /* JADX INFO: renamed from: b */
        final Observer f174203b;

        /* JADX INFO: renamed from: c */
        final long f174204c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f174205d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f174206f;

        /* JADX INFO: renamed from: g */
        final SequentialDisposable f174207g = new SequentialDisposable();

        /* JADX INFO: renamed from: h */
        final AtomicReference f174208h = new AtomicReference();

        TimeoutObserver(Observer observer, long j3, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f174203b = observer;
            this.f174204c = j3;
            this.f174205d = timeUnit;
            this.f174206f = worker;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f174208h, disposable);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        /* JADX INFO: renamed from: c */
        public void mo150208c(long j3) {
            if (compareAndSet(j3, Long.MAX_VALUE)) {
                DisposableHelper.m149487a(this.f174208h);
                this.f174203b.onError(new TimeoutException(ExceptionHelper.m150458d(this.f174204c, this.f174205d)));
                this.f174206f.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f174208h.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f174208h);
            this.f174206f.dispose();
        }

        /* JADX INFO: renamed from: e */
        void m150212e(long j3) {
            this.f174207g.m149505a(this.f174206f.mo149438c(new TimeoutTask(j3, this), this.f174204c, this.f174205d));
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f174207g.dispose();
                this.f174203b.onComplete();
                this.f174206f.dispose();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174207g.dispose();
            this.f174203b.onError(th);
            this.f174206f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            long j3 = get();
            if (j3 != Long.MAX_VALUE) {
                long j4 = 1 + j3;
                if (compareAndSet(j3, j4)) {
                    this.f174207g.get().dispose();
                    this.f174203b.onNext(obj);
                    m150212e(j4);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    interface TimeoutSupport {
        /* JADX INFO: renamed from: c */
        void mo150208c(long j3);
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class TimeoutTask implements Runnable {

        /* JADX INFO: renamed from: b */
        final TimeoutSupport f174209b;

        /* JADX INFO: renamed from: c */
        final long f174210c;

        TimeoutTask(long j3, TimeoutSupport timeoutSupport) {
            this.f174210c = j3;
            this.f174209b = timeoutSupport;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f174209b.mo150208c(this.f174210c);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        if (this.f174192g == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(observer, this.f174189c, this.f174190d, this.f174191f.mo149430c());
            observer.mo104236a(timeoutObserver);
            timeoutObserver.m150212e(0L);
            this.f173099b.mo149407b(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(observer, this.f174189c, this.f174190d, this.f174191f.mo149430c(), this.f174192g);
        observer.mo104236a(timeoutFallbackObserver);
        timeoutFallbackObserver.m150211e(0L);
        this.f173099b.mo149407b(timeoutFallbackObserver);
    }
}
