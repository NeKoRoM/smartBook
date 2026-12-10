package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes6.dex */
public final class ObservableSkipWhile<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Predicate f174062c;

    /* JADX INFO: loaded from: classes3.dex */
    static final class SkipWhileObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174063b;

        /* JADX INFO: renamed from: c */
        final Predicate f174064c;

        /* JADX INFO: renamed from: d */
        Disposable f174065d;

        /* JADX INFO: renamed from: f */
        boolean f174066f;

        SkipWhileObserver(Observer observer, Predicate predicate) {
            this.f174063b = observer;
            this.f174064c = predicate;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174065d, disposable)) {
                this.f174065d = disposable;
                this.f174063b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174065d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174065d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174063b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174063b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174066f) {
                this.f174063b.onNext(obj);
                return;
            }
            try {
                if (this.f174064c.test(obj)) {
                    return;
                }
                this.f174066f = true;
                this.f174063b.onNext(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174065d.dispose();
                this.f174063b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new SkipWhileObserver(observer, this.f174062c));
    }
}
