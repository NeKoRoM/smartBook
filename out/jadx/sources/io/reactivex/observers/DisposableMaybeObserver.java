package io.reactivex.observers;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DisposableMaybeObserver<T> implements MaybeObserver<T>, Disposable {

    /* JADX INFO: renamed from: b */
    final AtomicReference f175088b;

    @Override // io.reactivex.MaybeObserver
    /* JADX INFO: renamed from: a */
    public final void mo149387a(Disposable disposable) {
        if (EndConsumerHelper.m150451c(this.f175088b, disposable, getClass())) {
            m150506b();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m150506b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return this.f175088b.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.m149487a(this.f175088b);
    }
}
