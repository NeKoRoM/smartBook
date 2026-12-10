package io.reactivex.internal.operators.observable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class ObservableFlatMapCompletableCompletable<T> extends Completable implements FuseToObservable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173524b;

    /* JADX INFO: renamed from: c */
    final Function f173525c;

    /* JADX INFO: renamed from: d */
    final boolean f173526d;

    /* JADX INFO: loaded from: classes8.dex */
    static final class FlatMapCompletableMainObserver<T> extends AtomicInteger implements Disposable, Observer<T> {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f173527b;

        /* JADX INFO: renamed from: d */
        final Function f173529d;

        /* JADX INFO: renamed from: f */
        final boolean f173530f;

        /* JADX INFO: renamed from: h */
        Disposable f173532h;

        /* JADX INFO: renamed from: i */
        volatile boolean f173533i;

        /* JADX INFO: renamed from: c */
        final AtomicThrowable f173528c = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final CompositeDisposable f173531g = new CompositeDisposable();

        /* JADX INFO: loaded from: classes7.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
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

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                FlatMapCompletableMainObserver.this.m150056b(this);
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                FlatMapCompletableMainObserver.this.m150057c(this, th);
            }
        }

        FlatMapCompletableMainObserver(CompletableObserver completableObserver, Function function, boolean z2) {
            this.f173527b = completableObserver;
            this.f173529d = function;
            this.f173530f = z2;
            lazySet(1);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173532h, disposable)) {
                this.f173532h = disposable;
                this.f173527b.mo149358a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150056b(InnerObserver innerObserver) {
            this.f173531g.mo149457b(innerObserver);
            onComplete();
        }

        /* JADX INFO: renamed from: c */
        void m150057c(InnerObserver innerObserver, Throwable th) {
            this.f173531g.mo149457b(innerObserver);
            onError(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173532h.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173533i = true;
            this.f173532h.dispose();
            this.f173531g.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable thM150437b = this.f173528c.m150437b();
                if (thM150437b != null) {
                    this.f173527b.onError(thM150437b);
                } else {
                    this.f173527b.onComplete();
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173528c.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173530f) {
                if (decrementAndGet() == 0) {
                    this.f173527b.onError(this.f173528c.m150437b());
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                this.f173527b.onError(this.f173528c.m150437b());
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.m149532d(this.f173529d.apply(obj), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.f173533i || !this.f173531g.mo149458c(innerObserver)) {
                    return;
                }
                completableSource.mo149356b(innerObserver);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173532h.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f173524b.mo149407b(new FlatMapCompletableMainObserver(completableObserver, this.f173525c, this.f173526d));
    }
}
