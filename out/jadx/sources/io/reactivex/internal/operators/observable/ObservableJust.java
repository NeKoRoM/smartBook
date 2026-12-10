package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.fuseable.ScalarCallable;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableJust<T> extends Observable<T> implements ScalarCallable<T> {

    /* JADX INFO: renamed from: b */
    private final Object f173714b;

    public ObservableJust(Object obj) {
        this.f173714b = obj;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f173714b;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(observer, this.f173714b);
        observer.mo104236a(scalarDisposable);
        scalarDisposable.run();
    }
}
