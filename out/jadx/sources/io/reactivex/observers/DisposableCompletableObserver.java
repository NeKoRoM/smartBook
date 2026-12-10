package io.reactivex.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public abstract class DisposableCompletableObserver implements CompletableObserver, Disposable {

    /* JADX INFO: renamed from: b */
    final AtomicReference f175087b;

    @Override // io.reactivex.CompletableObserver
    /* JADX INFO: renamed from: a */
    public final void mo149358a(Disposable disposable) {
        if (EndConsumerHelper.m150451c(this.f175087b, disposable, getClass())) {
            m150505b();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m150505b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return this.f175087b.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.m149487a(this.f175087b);
    }
}
