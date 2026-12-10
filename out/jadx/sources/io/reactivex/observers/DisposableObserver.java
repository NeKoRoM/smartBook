package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DisposableObserver<T> implements Observer<T>, Disposable {

    /* JADX INFO: renamed from: b */
    final AtomicReference f175089b = new AtomicReference();

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public final void mo104236a(Disposable disposable) {
        if (EndConsumerHelper.m150451c(this.f175089b, disposable, getClass())) {
            m150507b();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m150507b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return this.f175089b.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.m149487a(this.f175089b);
    }
}
