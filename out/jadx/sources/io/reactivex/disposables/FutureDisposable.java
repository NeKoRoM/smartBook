package io.reactivex.disposables;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
final class FutureDisposable extends AtomicReference<Future<?>> implements Disposable {

    /* JADX INFO: renamed from: b */
    private final boolean f170700b;

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        Future<?> future = get();
        return future == null || future.isDone();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        Future<?> andSet = getAndSet(null);
        if (andSet != null) {
            andSet.cancel(this.f170700b);
        }
    }
}
