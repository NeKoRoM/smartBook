package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOperator;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes10.dex */
public final class SingleLift<T, R> extends Single<R> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174737b;

    /* JADX INFO: renamed from: c */
    final SingleOperator f174738c;

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        try {
            this.f174737b.mo149440b((SingleObserver) ObjectHelper.m149532d(this.f174738c.m149444a(singleObserver), "The onLift returned a null SingleObserver"));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149501p(th, singleObserver);
        }
    }
}
