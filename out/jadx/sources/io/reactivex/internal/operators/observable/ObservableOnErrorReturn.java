package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableOnErrorReturn<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Function f173791c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class OnErrorReturnObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173792b;

        /* JADX INFO: renamed from: c */
        final Function f173793c;

        /* JADX INFO: renamed from: d */
        Disposable f173794d;

        OnErrorReturnObserver(Observer observer, Function function) {
            this.f173792b = observer;
            this.f173793c = function;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173794d, disposable)) {
                this.f173794d = disposable;
                this.f173792b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173794d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173794d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173792b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            try {
                Object objApply = this.f173793c.apply(th);
                if (objApply != null) {
                    this.f173792b.onNext(objApply);
                    this.f173792b.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.f173792b.onError(nullPointerException);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f173792b.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173792b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new OnErrorReturnObserver(observer, this.f173791c));
    }
}
