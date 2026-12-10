package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableLastSingle<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173719b;

    /* JADX INFO: renamed from: c */
    final Object f173720c;

    /* JADX INFO: loaded from: classes4.dex */
    static final class LastObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f173721b;

        /* JADX INFO: renamed from: c */
        final Object f173722c;

        /* JADX INFO: renamed from: d */
        Disposable f173723d;

        /* JADX INFO: renamed from: f */
        Object f173724f;

        LastObserver(SingleObserver singleObserver, Object obj) {
            this.f173721b = singleObserver;
            this.f173722c = obj;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173723d, disposable)) {
                this.f173723d = disposable;
                this.f173721b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173723d == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173723d.dispose();
            this.f173723d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173723d = DisposableHelper.DISPOSED;
            Object obj = this.f173724f;
            if (obj != null) {
                this.f173724f = null;
                this.f173721b.onSuccess(obj);
                return;
            }
            Object obj2 = this.f173722c;
            if (obj2 != null) {
                this.f173721b.onSuccess(obj2);
            } else {
                this.f173721b.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173723d = DisposableHelper.DISPOSED;
            this.f173724f = null;
            this.f173721b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173724f = obj;
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f173719b.mo149407b(new LastObserver(singleObserver, this.f173720c));
    }
}
