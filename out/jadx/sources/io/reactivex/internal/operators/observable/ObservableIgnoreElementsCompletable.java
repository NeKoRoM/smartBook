package io.reactivex.internal.operators.observable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToObservable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableIgnoreElementsCompletable<T> extends Completable implements FuseToObservable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173647b;

    /* JADX INFO: loaded from: classes10.dex */
    static final class IgnoreObservable<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f173648b;

        /* JADX INFO: renamed from: c */
        Disposable f173649c;

        IgnoreObservable(CompletableObserver completableObserver) {
            this.f173648b = completableObserver;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f173649c = disposable;
            this.f173648b.mo149358a(this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173649c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173649c.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173648b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173648b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
        }
    }

    public ObservableIgnoreElementsCompletable(ObservableSource observableSource) {
        this.f173647b = observableSource;
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        this.f173647b.mo149407b(new IgnoreObservable(completableObserver));
    }
}
