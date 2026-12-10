package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableCollectSingle<T, U> extends Single<U> implements FuseToObservable<U> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173274b;

    /* JADX INFO: renamed from: c */
    final Callable f173275c;

    /* JADX INFO: renamed from: d */
    final BiConsumer f173276d;

    /* JADX INFO: loaded from: classes11.dex */
    static final class CollectObserver<T, U> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f173277b;

        /* JADX INFO: renamed from: c */
        final BiConsumer f173278c;

        /* JADX INFO: renamed from: d */
        final Object f173279d;

        /* JADX INFO: renamed from: f */
        Disposable f173280f;

        /* JADX INFO: renamed from: g */
        boolean f173281g;

        CollectObserver(SingleObserver singleObserver, Object obj, BiConsumer biConsumer) {
            this.f173277b = singleObserver;
            this.f173278c = biConsumer;
            this.f173279d = obj;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173280f, disposable)) {
                this.f173280f = disposable;
                this.f173277b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173280f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173280f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173281g) {
                return;
            }
            this.f173281g = true;
            this.f173277b.onSuccess(this.f173279d);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173281g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173281g = true;
                this.f173277b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173281g) {
                return;
            }
            try {
                this.f173278c.accept(this.f173279d, obj);
            } catch (Throwable th) {
                this.f173280f.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        try {
            this.f173274b.mo149407b(new CollectObserver(singleObserver, ObjectHelper.m149532d(this.f173275c.call(), "The initialSupplier returned a null value"), this.f173276d));
        } catch (Throwable th) {
            EmptyDisposable.m149501p(th, singleObserver);
        }
    }
}
