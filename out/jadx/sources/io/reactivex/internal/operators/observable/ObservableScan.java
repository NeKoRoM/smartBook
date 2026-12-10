package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableScan<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final BiFunction f173967c;

    /* JADX INFO: loaded from: classes10.dex */
    static final class ScanObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173968b;

        /* JADX INFO: renamed from: c */
        final BiFunction f173969c;

        /* JADX INFO: renamed from: d */
        Disposable f173970d;

        /* JADX INFO: renamed from: f */
        Object f173971f;

        /* JADX INFO: renamed from: g */
        boolean f173972g;

        ScanObserver(Observer observer, BiFunction biFunction) {
            this.f173968b = observer;
            this.f173969c = biFunction;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173970d, disposable)) {
                this.f173970d = disposable;
                this.f173968b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173970d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173970d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173972g) {
                return;
            }
            this.f173972g = true;
            this.f173968b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173972g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173972g = true;
                this.f173968b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173972g) {
                return;
            }
            Observer observer = this.f173968b;
            Object obj2 = this.f173971f;
            if (obj2 == null) {
                this.f173971f = obj;
                observer.onNext(obj);
                return;
            }
            try {
                Object objM149532d = ObjectHelper.m149532d(this.f173969c.apply(obj2, obj), "The value returned by the accumulator is null");
                this.f173971f = objM149532d;
                observer.onNext(objM149532d);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173970d.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new ScanObserver(observer, this.f173967c));
    }
}
