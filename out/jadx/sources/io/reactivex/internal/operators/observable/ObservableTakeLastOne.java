package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes2.dex */
public final class ObservableTakeLastOne<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: loaded from: classes14.dex */
    static final class TakeLastOneObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174106b;

        /* JADX INFO: renamed from: c */
        Disposable f174107c;

        /* JADX INFO: renamed from: d */
        Object f174108d;

        TakeLastOneObserver(Observer observer) {
            this.f174106b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174107c, disposable)) {
                this.f174107c = disposable;
                this.f174106b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150202b() {
            Object obj = this.f174108d;
            if (obj != null) {
                this.f174108d = null;
                this.f174106b.onNext(obj);
            }
            this.f174106b.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174107c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174108d = null;
            this.f174107c.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            m150202b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174108d = null;
            this.f174106b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174108d = obj;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new TakeLastOneObserver(observer));
    }
}
