package org.reactivestreams;

/* JADX INFO: loaded from: classes9.dex */
public interface Subscriber<T> {
    /* JADX INFO: renamed from: e */
    void mo149384e(Subscription subscription);

    void onComplete();

    void onError(Throwable th);

    void onNext(Object obj);
}
