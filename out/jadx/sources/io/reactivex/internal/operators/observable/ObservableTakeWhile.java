package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes10.dex */
public final class ObservableTakeWhile<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Predicate f174136c;

    /* JADX INFO: loaded from: classes6.dex */
    static final class TakeWhileObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174137b;

        /* JADX INFO: renamed from: c */
        final Predicate f174138c;

        /* JADX INFO: renamed from: d */
        Disposable f174139d;

        /* JADX INFO: renamed from: f */
        boolean f174140f;

        TakeWhileObserver(Observer observer, Predicate predicate) {
            this.f174137b = observer;
            this.f174138c = predicate;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174139d, disposable)) {
                this.f174139d = disposable;
                this.f174137b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174139d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174139d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174140f) {
                return;
            }
            this.f174140f = true;
            this.f174137b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174140f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174140f = true;
                this.f174137b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174140f) {
                return;
            }
            try {
                if (this.f174138c.test(obj)) {
                    this.f174137b.onNext(obj);
                    return;
                }
                this.f174140f = true;
                this.f174139d.dispose();
                this.f174137b.onComplete();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174139d.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new TakeWhileObserver(observer, this.f174136c));
    }
}
