package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes12.dex */
public final class ObservableHide<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: loaded from: classes7.dex */
    static final class HideDisposable<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173643b;

        /* JADX INFO: renamed from: c */
        Disposable f173644c;

        HideDisposable(Observer observer) {
            this.f173643b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173644c, disposable)) {
                this.f173644c = disposable;
                this.f173643b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173644c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173644c.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173643b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173643b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173643b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new HideDisposable(observer));
    }
}
