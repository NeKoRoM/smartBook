package io.reactivex.internal.operators.flowable;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableReduceWithSingle<T, R> extends Single<R> {

    /* JADX INFO: renamed from: b */
    final Publisher f171956b;

    /* JADX INFO: renamed from: c */
    final Callable f171957c;

    /* JADX INFO: renamed from: d */
    final BiFunction f171958d;

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        try {
            this.f171956b.mo149366f(new FlowableReduceSeedSingle.ReduceSeedObserver(singleObserver, this.f171958d, ObjectHelper.m149532d(this.f171957c.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149501p(th, singleObserver);
        }
    }
}
