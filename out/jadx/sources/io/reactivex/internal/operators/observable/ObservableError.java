package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableError<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final Callable f173484b;

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        try {
            th = (Throwable) ObjectHelper.m149532d(this.f173484b.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            Exceptions.m149474b(th);
        }
        EmptyDisposable.m149500n(th, observer);
    }
}
