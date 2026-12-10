package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableToListSingle<T, U extends Collection<? super T>> extends Single<U> implements FuseToObservable<U> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f174219b;

    /* JADX INFO: renamed from: c */
    final Callable f174220c;

    /* JADX INFO: loaded from: classes4.dex */
    static final class ToListObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174221b;

        /* JADX INFO: renamed from: c */
        Collection f174222c;

        /* JADX INFO: renamed from: d */
        Disposable f174223d;

        ToListObserver(SingleObserver singleObserver, Collection collection) {
            this.f174221b = singleObserver;
            this.f174222c = collection;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174223d, disposable)) {
                this.f174223d = disposable;
                this.f174221b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174223d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174223d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Collection collection = this.f174222c;
            this.f174222c = null;
            this.f174221b.onSuccess(collection);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174222c = null;
            this.f174221b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174222c.add(obj);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    public void mo149441c(SingleObserver singleObserver) {
        try {
            this.f174219b.mo149407b(new ToListObserver(singleObserver, (Collection) ObjectHelper.m149532d(this.f174220c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149501p(th, singleObserver);
        }
    }
}
