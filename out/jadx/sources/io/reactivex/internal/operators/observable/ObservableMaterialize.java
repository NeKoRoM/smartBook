package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes9.dex */
public final class ObservableMaterialize<T> extends AbstractObservableWithUpstream<T, Notification<T>> {

    /* JADX INFO: loaded from: classes10.dex */
    static final class MaterializeObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173736b;

        /* JADX INFO: renamed from: c */
        Disposable f173737c;

        MaterializeObserver(Observer observer) {
            this.f173736b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173737c, disposable)) {
                this.f173737c = disposable;
                this.f173736b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173737c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173737c.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173736b.onNext(Notification.m149390a());
            this.f173736b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173736b.onNext(Notification.m149391b(th));
            this.f173736b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173736b.onNext(Notification.m149392c(obj));
        }
    }

    public ObservableMaterialize(ObservableSource observableSource) {
        super(observableSource);
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new MaterializeObserver(observer));
    }
}
