package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes8.dex */
public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements Observer<T> {

    /* JADX INFO: renamed from: d */
    protected Disposable f170783d;

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (DisposableHelper.m149494k(this.f170783d, disposable)) {
            this.f170783d = disposable;
            this.f170781b.mo104236a(this);
        }
    }

    @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
    public void dispose() {
        super.dispose();
        this.f170783d.dispose();
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        Object obj = this.f170782c;
        if (obj == null) {
            m149540b();
        } else {
            this.f170782c = null;
            m149541c(obj);
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        this.f170782c = null;
        m149542e(th);
    }
}
