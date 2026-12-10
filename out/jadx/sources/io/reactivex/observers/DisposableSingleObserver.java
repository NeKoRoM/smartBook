package io.reactivex.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public abstract class DisposableSingleObserver<T> implements SingleObserver<T>, Disposable {

    /* JADX INFO: renamed from: b */
    final AtomicReference f175090b;

    @Override // io.reactivex.SingleObserver
    /* JADX INFO: renamed from: a */
    public final void mo149442a(Disposable disposable) {
        if (EndConsumerHelper.m150451c(this.f175090b, disposable, getClass())) {
            m150508b();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m150508b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return this.f175090b.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.m149487a(this.f175090b);
    }
}
