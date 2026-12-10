package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableReduceWithSingle<T, R> extends Single<R> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173846b;

    /* JADX INFO: renamed from: c */
    final Callable f173847c;

    /* JADX INFO: renamed from: d */
    final BiFunction f173848d;

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        try {
            this.f173846b.mo149407b(new ObservableReduceSeedSingle.ReduceSeedObserver(singleObserver, this.f173848d, ObjectHelper.m149532d(this.f173847c.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149501p(th, singleObserver);
        }
    }
}
