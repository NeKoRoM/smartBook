package io.reactivex.internal.subscribers;

import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes4.dex */
public final class BlockingFirstSubscriber<T> extends BlockingBaseSubscriber<T> {
    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.f174966b == null) {
            this.f174967c = th;
        } else {
            RxJavaPlugins.m150538s(th);
        }
        countDown();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        if (this.f174966b == null) {
            this.f174966b = obj;
            this.f174968d.cancel();
            countDown();
        }
    }
}
