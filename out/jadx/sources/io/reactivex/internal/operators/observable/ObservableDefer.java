package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableDefer<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final Callable f173396b;

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        try {
            ((ObservableSource) ObjectHelper.m149532d(this.f173396b.call(), "null ObservableSource supplied")).mo149407b(observer);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149500n(th, observer);
        }
    }
}
