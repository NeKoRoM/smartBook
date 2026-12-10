package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableCountSingle<T> extends Single<Long> implements FuseToObservable<Long> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173362b;

    /* JADX INFO: loaded from: classes14.dex */
    static final class CountObserver implements Observer<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f173363b;

        /* JADX INFO: renamed from: c */
        Disposable f173364c;

        /* JADX INFO: renamed from: d */
        long f173365d;

        CountObserver(SingleObserver singleObserver) {
            this.f173363b = singleObserver;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173364c, disposable)) {
                this.f173364c = disposable;
                this.f173363b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173364c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173364c.dispose();
            this.f173364c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173364c = DisposableHelper.DISPOSED;
            this.f173363b.onSuccess(Long.valueOf(this.f173365d));
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173364c = DisposableHelper.DISPOSED;
            this.f173363b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173365d++;
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    public void mo149441c(SingleObserver singleObserver) {
        this.f173362b.mo149407b(new CountObserver(singleObserver));
    }
}
