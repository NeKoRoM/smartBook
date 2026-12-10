package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableDelaySubscriptionOther<T, U> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173412b;

    /* JADX INFO: renamed from: c */
    final ObservableSource f173413c;

    /* JADX INFO: loaded from: classes12.dex */
    final class DelayObserver implements Observer<U> {

        /* JADX INFO: renamed from: b */
        final SequentialDisposable f173414b;

        /* JADX INFO: renamed from: c */
        final Observer f173415c;

        /* JADX INFO: renamed from: d */
        boolean f173416d;

        /* JADX INFO: loaded from: classes10.dex */
        final class OnComplete implements Observer<T> {
            OnComplete() {
            }

            @Override // io.reactivex.Observer
            /* JADX INFO: renamed from: a */
            public void mo104236a(Disposable disposable) {
                DelayObserver.this.f173414b.m149506b(disposable);
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                DelayObserver.this.f173415c.onComplete();
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                DelayObserver.this.f173415c.onError(th);
            }

            @Override // io.reactivex.Observer
            public void onNext(Object obj) {
                DelayObserver.this.f173415c.onNext(obj);
            }
        }

        DelayObserver(SequentialDisposable sequentialDisposable, Observer observer) {
            this.f173414b = sequentialDisposable;
            this.f173415c = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f173414b.m149506b(disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173416d) {
                return;
            }
            this.f173416d = true;
            ObservableDelaySubscriptionOther.this.f173412b.mo149407b(new OnComplete());
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173416d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173416d = true;
                this.f173415c.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            onComplete();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.mo104236a(sequentialDisposable);
        this.f173413c.mo149407b(new DelayObserver(sequentialDisposable, observer));
    }
}
