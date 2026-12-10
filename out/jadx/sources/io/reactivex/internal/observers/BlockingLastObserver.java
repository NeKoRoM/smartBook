package io.reactivex.internal.observers;

/* JADX INFO: loaded from: classes10.dex */
public final class BlockingLastObserver<T> extends BlockingBaseObserver<T> {
    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        this.f170767b = null;
        this.f170768c = th;
        countDown();
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        this.f170767b = obj;
    }
}
