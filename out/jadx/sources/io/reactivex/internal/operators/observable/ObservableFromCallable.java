package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes9.dex */
public final class ObservableFromCallable<T> extends Observable<T> implements Callable<T> {

    /* JADX INFO: renamed from: b */
    final Callable f173569b;

    @Override // java.util.concurrent.Callable
    public Object call() {
        return ObjectHelper.m149532d(this.f173569b.call(), "The callable returned a null value");
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(observer);
        observer.mo104236a(deferredScalarDisposable);
        if (deferredScalarDisposable.mo149435d()) {
            return;
        }
        try {
            deferredScalarDisposable.m149541c(ObjectHelper.m149532d(this.f173569b.call(), "Callable returned null"));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            if (deferredScalarDisposable.mo149435d()) {
                RxJavaPlugins.m150538s(th);
            } else {
                observer.onError(th);
            }
        }
    }
}
