package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableCount<T> extends AbstractObservableWithUpstream<T, Long> {

    /* JADX INFO: loaded from: classes11.dex */
    static final class CountObserver implements Observer<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173359b;

        /* JADX INFO: renamed from: c */
        Disposable f173360c;

        /* JADX INFO: renamed from: d */
        long f173361d;

        CountObserver(Observer observer) {
            this.f173359b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173360c, disposable)) {
                this.f173360c = disposable;
                this.f173359b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173360c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173360c.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173359b.onNext(Long.valueOf(this.f173361d));
            this.f173359b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173359b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173361d++;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new CountObserver(observer));
    }
}
