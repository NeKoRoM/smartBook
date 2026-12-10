package io.reactivex.internal.subscribers;

/* JADX INFO: loaded from: classes12.dex */
public final class BlockingLastSubscriber<T> extends BlockingBaseSubscriber<T> {
    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        this.f174966b = null;
        this.f174967c = th;
        countDown();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        this.f174966b = obj;
    }
}
