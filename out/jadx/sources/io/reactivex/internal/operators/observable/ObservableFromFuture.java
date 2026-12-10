package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableFromFuture<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final Future f173570b;

    /* JADX INFO: renamed from: c */
    final long f173571c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f173572d;

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(observer);
        observer.mo104236a(deferredScalarDisposable);
        if (deferredScalarDisposable.mo149435d()) {
            return;
        }
        try {
            TimeUnit timeUnit = this.f173572d;
            deferredScalarDisposable.m149541c(ObjectHelper.m149532d(timeUnit != null ? this.f173570b.get(this.f173571c, timeUnit) : this.f173570b.get(), "Future returned null"));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            if (deferredScalarDisposable.mo149435d()) {
                return;
            }
            observer.onError(th);
        }
    }
}
