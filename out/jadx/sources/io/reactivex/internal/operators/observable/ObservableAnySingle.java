package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableAnySingle<T> extends Single<Boolean> implements FuseToObservable<Boolean> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173151b;

    /* JADX INFO: renamed from: c */
    final Predicate f173152c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class AnyObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f173153b;

        /* JADX INFO: renamed from: c */
        final Predicate f173154c;

        /* JADX INFO: renamed from: d */
        Disposable f173155d;

        /* JADX INFO: renamed from: f */
        boolean f173156f;

        AnyObserver(SingleObserver singleObserver, Predicate predicate) {
            this.f173153b = singleObserver;
            this.f173154c = predicate;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173155d, disposable)) {
                this.f173155d = disposable;
                this.f173153b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173155d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173155d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173156f) {
                return;
            }
            this.f173156f = true;
            this.f173153b.onSuccess(Boolean.FALSE);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173156f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173156f = true;
                this.f173153b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173156f) {
                return;
            }
            try {
                if (this.f173154c.test(obj)) {
                    this.f173156f = true;
                    this.f173155d.dispose();
                    this.f173153b.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173155d.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f173151b.mo149407b(new AnyObserver(singleObserver, this.f173152c));
    }
}
