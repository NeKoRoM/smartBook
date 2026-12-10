package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.functions.Consumer;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableAutoConnect<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final ConnectableObservable f173157b;

    /* JADX INFO: renamed from: c */
    final int f173158c;

    /* JADX INFO: renamed from: d */
    final Consumer f173159d;

    /* JADX INFO: renamed from: f */
    final AtomicInteger f173160f;

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173157b.mo149407b(observer);
        if (this.f173160f.incrementAndGet() == this.f173158c) {
            this.f173157b.mo150128G(this.f173159d);
        }
    }
}
