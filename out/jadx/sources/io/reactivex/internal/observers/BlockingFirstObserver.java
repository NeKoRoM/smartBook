package io.reactivex.internal.observers;

/* JADX INFO: loaded from: classes8.dex */
public final class BlockingFirstObserver<T> extends BlockingBaseObserver<T> {
    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (this.f170767b == null) {
            this.f170768c = th;
        }
        countDown();
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        if (this.f170767b == null) {
            this.f170767b = obj;
            this.f170769d.dispose();
            countDown();
        }
    }
}
