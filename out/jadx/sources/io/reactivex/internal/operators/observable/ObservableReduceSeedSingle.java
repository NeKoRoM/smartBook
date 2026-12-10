package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes12.dex */
public final class ObservableReduceSeedSingle<T, R> extends Single<R> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173839b;

    /* JADX INFO: renamed from: c */
    final Object f173840c;

    /* JADX INFO: renamed from: d */
    final BiFunction f173841d;

    /* JADX INFO: loaded from: classes13.dex */
    static final class ReduceSeedObserver<T, R> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f173842b;

        /* JADX INFO: renamed from: c */
        final BiFunction f173843c;

        /* JADX INFO: renamed from: d */
        Object f173844d;

        /* JADX INFO: renamed from: f */
        Disposable f173845f;

        ReduceSeedObserver(SingleObserver singleObserver, BiFunction biFunction, Object obj) {
            this.f173842b = singleObserver;
            this.f173844d = obj;
            this.f173843c = biFunction;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173845f, disposable)) {
                this.f173845f = disposable;
                this.f173842b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173845f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173845f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Object obj = this.f173844d;
            if (obj != null) {
                this.f173844d = null;
                this.f173842b.onSuccess(obj);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173844d == null) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173844d = null;
                this.f173842b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            Object obj2 = this.f173844d;
            if (obj2 != null) {
                try {
                    this.f173844d = ObjectHelper.m149532d(this.f173843c.apply(obj2, obj), "The reducer returned a null value");
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f173845f.dispose();
                    onError(th);
                }
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f173839b.mo149407b(new ReduceSeedObserver(singleObserver, this.f173841d, this.f173840c));
    }
}
