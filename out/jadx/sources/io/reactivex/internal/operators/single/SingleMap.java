package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleMap<T, R> extends Single<R> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174739b;

    /* JADX INFO: renamed from: c */
    final Function f174740c;

    /* JADX INFO: loaded from: classes4.dex */
    static final class MapSingleObserver<T, R> implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174741b;

        /* JADX INFO: renamed from: c */
        final Function f174742c;

        MapSingleObserver(SingleObserver singleObserver, Function function) {
            this.f174741b = singleObserver;
            this.f174742c = function;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174741b.mo149442a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174741b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                this.f174741b.onSuccess(ObjectHelper.m149532d(this.f174742c.apply(obj), "The mapper function returned a null value."));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174739b.mo149440b(new MapSingleObserver(singleObserver, this.f174740c));
    }
}
