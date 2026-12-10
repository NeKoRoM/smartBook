package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableNever extends Observable<Object> {

    /* JADX INFO: renamed from: b */
    public static final Observable f173768b = new ObservableNever();

    private ObservableNever() {
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        observer.mo104236a(EmptyDisposable.NEVER);
    }
}
