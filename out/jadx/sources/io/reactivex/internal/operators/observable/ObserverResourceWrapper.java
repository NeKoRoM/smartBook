package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class ObserverResourceWrapper<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

    /* JADX INFO: renamed from: b */
    final Observer f174397b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f174398c = new AtomicReference();

    public ObserverResourceWrapper(Observer observer) {
        this.f174397b = observer;
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (DisposableHelper.m149492i(this.f174398c, disposable)) {
            this.f174397b.mo104236a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m150252b(Disposable disposable) {
        DisposableHelper.m149491g(this, disposable);
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f174398c.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        DisposableHelper.m149487a(this.f174398c);
        DisposableHelper.m149487a(this);
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        dispose();
        this.f174397b.onComplete();
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        dispose();
        this.f174397b.onError(th);
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        this.f174397b.onNext(obj);
    }
}
