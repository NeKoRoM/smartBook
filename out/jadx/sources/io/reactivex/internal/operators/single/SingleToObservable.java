package io.reactivex.internal.operators.single;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleToObservable<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174788b;

    /* JADX INFO: loaded from: classes8.dex */
    static final class SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements SingleObserver<T> {

        /* JADX INFO: renamed from: d */
        Disposable f174789d;

        SingleToObservableObserver(Observer observer) {
            super(observer);
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174789d, disposable)) {
                this.f174789d = disposable;
                this.f170781b.mo104236a(this);
            }
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
        public void dispose() {
            super.dispose();
            this.f174789d.dispose();
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            m149542e(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            m149541c(obj);
        }
    }

    public SingleToObservable(SingleSource singleSource) {
        this.f174788b = singleSource;
    }

    /* JADX INFO: renamed from: F */
    public static SingleObserver m150304F(Observer observer) {
        return new SingleToObservableObserver(observer);
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f174788b.mo149440b(m150304F(observer));
    }
}
