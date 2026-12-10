package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EmptyComponent;

/* JADX INFO: loaded from: classes9.dex */
public final class ObservableDetach<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: loaded from: classes7.dex */
    static final class DetachObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        Observer f173424b;

        /* JADX INFO: renamed from: c */
        Disposable f173425c;

        DetachObserver(Observer observer) {
            this.f173424b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173425c, disposable)) {
                this.f173425c = disposable;
                this.f173424b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173425c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Disposable disposable = this.f173425c;
            this.f173425c = EmptyComponent.INSTANCE;
            this.f173424b = EmptyComponent.m150447b();
            disposable.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Observer observer = this.f173424b;
            this.f173425c = EmptyComponent.INSTANCE;
            this.f173424b = EmptyComponent.m150447b();
            observer.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            Observer observer = this.f173424b;
            this.f173425c = EmptyComponent.INSTANCE;
            this.f173424b = EmptyComponent.m150447b();
            observer.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173424b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new DetachObserver(observer));
    }
}
