package io.reactivex.observables;

import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.util.ConnectConsumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ConnectableObservable<T> extends Observable<T> {
    /* JADX INFO: renamed from: F */
    public final Disposable m150502F() {
        ConnectConsumer connectConsumer = new ConnectConsumer();
        mo150128G(connectConsumer);
        return connectConsumer.f175042b;
    }

    /* JADX INFO: renamed from: G */
    public abstract void mo150128G(Consumer consumer);
}
