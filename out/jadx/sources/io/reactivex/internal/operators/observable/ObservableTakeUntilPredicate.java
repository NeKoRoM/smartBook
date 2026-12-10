package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableTakeUntilPredicate<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Predicate f174131c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class TakeUntilPredicateObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174132b;

        /* JADX INFO: renamed from: c */
        final Predicate f174133c;

        /* JADX INFO: renamed from: d */
        Disposable f174134d;

        /* JADX INFO: renamed from: f */
        boolean f174135f;

        TakeUntilPredicateObserver(Observer observer, Predicate predicate) {
            this.f174132b = observer;
            this.f174133c = predicate;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174134d, disposable)) {
                this.f174134d = disposable;
                this.f174132b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174134d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174134d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174135f) {
                return;
            }
            this.f174135f = true;
            this.f174132b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174135f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174135f = true;
                this.f174132b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174135f) {
                return;
            }
            this.f174132b.onNext(obj);
            try {
                if (this.f174133c.test(obj)) {
                    this.f174135f = true;
                    this.f174134d.dispose();
                    this.f174132b.onComplete();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174134d.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new TakeUntilPredicateObserver(observer, this.f174131c));
    }
}
