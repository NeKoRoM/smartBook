package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableAllSingle<T> extends Single<Boolean> implements FuseToObservable<Boolean> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173131b;

    /* JADX INFO: renamed from: c */
    final Predicate f173132c;

    /* JADX INFO: loaded from: classes11.dex */
    static final class AllObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f173133b;

        /* JADX INFO: renamed from: c */
        final Predicate f173134c;

        /* JADX INFO: renamed from: d */
        Disposable f173135d;

        /* JADX INFO: renamed from: f */
        boolean f173136f;

        AllObserver(SingleObserver singleObserver, Predicate predicate) {
            this.f173133b = singleObserver;
            this.f173134c = predicate;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173135d, disposable)) {
                this.f173135d = disposable;
                this.f173133b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173135d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173135d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173136f) {
                return;
            }
            this.f173136f = true;
            this.f173133b.onSuccess(Boolean.TRUE);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173136f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173136f = true;
                this.f173133b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173136f) {
                return;
            }
            try {
                if (this.f173134c.test(obj)) {
                    return;
                }
                this.f173136f = true;
                this.f173135d.dispose();
                this.f173133b.onSuccess(Boolean.FALSE);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173135d.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f173131b.mo149407b(new AllObserver(singleObserver, this.f173132c));
    }
}
