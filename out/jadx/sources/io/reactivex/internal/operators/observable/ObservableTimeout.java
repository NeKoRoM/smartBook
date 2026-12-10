package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableTimeout<T, U, V> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final ObservableSource f174174c;

    /* JADX INFO: renamed from: d */
    final Function f174175d;

    /* JADX INFO: renamed from: f */
    final ObservableSource f174176f;

    /* JADX INFO: loaded from: classes9.dex */
    static final class TimeoutConsumer extends AtomicReference<Disposable> implements Observer<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final TimeoutSelectorSupport f174177b;

        /* JADX INFO: renamed from: c */
        final long f174178c;

        TimeoutConsumer(long j3, TimeoutSelectorSupport timeoutSelectorSupport) {
            this.f174178c = j3;
            this.f174177b = timeoutSelectorSupport;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj != disposableHelper) {
                lazySet(disposableHelper);
                this.f174177b.mo150208c(this.f174178c);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj == disposableHelper) {
                RxJavaPlugins.m150538s(th);
            } else {
                lazySet(disposableHelper);
                this.f174177b.mo150207b(this.f174178c, th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            Disposable disposable = (Disposable) get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper) {
                disposable.dispose();
                lazySet(disposableHelper);
                this.f174177b.mo150208c(this.f174178c);
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, TimeoutSelectorSupport {

        /* JADX INFO: renamed from: b */
        final Observer f174179b;

        /* JADX INFO: renamed from: c */
        final Function f174180c;

        /* JADX INFO: renamed from: d */
        final SequentialDisposable f174181d = new SequentialDisposable();

        /* JADX INFO: renamed from: f */
        final AtomicLong f174182f = new AtomicLong();

        /* JADX INFO: renamed from: g */
        final AtomicReference f174183g = new AtomicReference();

        /* JADX INFO: renamed from: h */
        ObservableSource f174184h;

        TimeoutFallbackObserver(Observer observer, Function function, ObservableSource observableSource) {
            this.f174179b = observer;
            this.f174180c = function;
            this.f174184h = observableSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f174183g, disposable);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeout.TimeoutSelectorSupport
        /* JADX INFO: renamed from: b */
        public void mo150207b(long j3, Throwable th) {
            if (!this.f174182f.compareAndSet(j3, Long.MAX_VALUE)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this);
                this.f174179b.onError(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        /* JADX INFO: renamed from: c */
        public void mo150208c(long j3) {
            if (this.f174182f.compareAndSet(j3, Long.MAX_VALUE)) {
                DisposableHelper.m149487a(this.f174183g);
                ObservableSource observableSource = this.f174184h;
                this.f174184h = null;
                observableSource.mo149407b(new ObservableTimeoutTimed.FallbackObserver(this.f174179b, this));
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f174183g);
            DisposableHelper.m149487a(this);
            this.f174181d.dispose();
        }

        /* JADX INFO: renamed from: e */
        void m150209e(ObservableSource observableSource) {
            if (observableSource != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.f174181d.m149505a(timeoutConsumer)) {
                    observableSource.mo149407b(timeoutConsumer);
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174182f.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f174181d.dispose();
                this.f174179b.onComplete();
                this.f174181d.dispose();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174182f.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174181d.dispose();
            this.f174179b.onError(th);
            this.f174181d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            long j3 = this.f174182f.get();
            if (j3 != Long.MAX_VALUE) {
                long j4 = 1 + j3;
                if (this.f174182f.compareAndSet(j3, j4)) {
                    Disposable disposable = this.f174181d.get();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.f174179b.onNext(obj);
                    try {
                        ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f174180c.apply(obj), "The itemTimeoutIndicator returned a null ObservableSource.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j4, this);
                        if (this.f174181d.m149505a(timeoutConsumer)) {
                            observableSource.mo149407b(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        ((Disposable) this.f174183g.get()).dispose();
                        this.f174182f.getAndSet(Long.MAX_VALUE);
                        this.f174179b.onError(th);
                    }
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class TimeoutObserver<T> extends AtomicLong implements Observer<T>, Disposable, TimeoutSelectorSupport {

        /* JADX INFO: renamed from: b */
        final Observer f174185b;

        /* JADX INFO: renamed from: c */
        final Function f174186c;

        /* JADX INFO: renamed from: d */
        final SequentialDisposable f174187d = new SequentialDisposable();

        /* JADX INFO: renamed from: f */
        final AtomicReference f174188f = new AtomicReference();

        TimeoutObserver(Observer observer, Function function) {
            this.f174185b = observer;
            this.f174186c = function;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f174188f, disposable);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeout.TimeoutSelectorSupport
        /* JADX INFO: renamed from: b */
        public void mo150207b(long j3, Throwable th) {
            if (!compareAndSet(j3, Long.MAX_VALUE)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this.f174188f);
                this.f174185b.onError(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        /* JADX INFO: renamed from: c */
        public void mo150208c(long j3) {
            if (compareAndSet(j3, Long.MAX_VALUE)) {
                DisposableHelper.m149487a(this.f174188f);
                this.f174185b.onError(new TimeoutException());
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f174188f.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f174188f);
            this.f174187d.dispose();
        }

        /* JADX INFO: renamed from: e */
        void m150210e(ObservableSource observableSource) {
            if (observableSource != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.f174187d.m149505a(timeoutConsumer)) {
                    observableSource.mo149407b(timeoutConsumer);
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f174187d.dispose();
                this.f174185b.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174187d.dispose();
                this.f174185b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            long j3 = get();
            if (j3 != Long.MAX_VALUE) {
                long j4 = 1 + j3;
                if (compareAndSet(j3, j4)) {
                    Disposable disposable = this.f174187d.get();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.f174185b.onNext(obj);
                    try {
                        ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f174186c.apply(obj), "The itemTimeoutIndicator returned a null ObservableSource.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j4, this);
                        if (this.f174187d.m149505a(timeoutConsumer)) {
                            observableSource.mo149407b(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        ((Disposable) this.f174188f.get()).dispose();
                        getAndSet(Long.MAX_VALUE);
                        this.f174185b.onError(th);
                    }
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    interface TimeoutSelectorSupport extends ObservableTimeoutTimed.TimeoutSupport {
        /* JADX INFO: renamed from: b */
        void mo150207b(long j3, Throwable th);
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        if (this.f174176f == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(observer, this.f174175d);
            observer.mo104236a(timeoutObserver);
            timeoutObserver.m150210e(this.f174174c);
            this.f173099b.mo149407b(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(observer, this.f174175d, this.f174176f);
        observer.mo104236a(timeoutFallbackObserver);
        timeoutFallbackObserver.m150209e(this.f174174c);
        this.f173099b.mo149407b(timeoutFallbackObserver);
    }
}
