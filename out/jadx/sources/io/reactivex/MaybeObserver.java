package io.reactivex;

import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes7.dex */
public interface MaybeObserver<T> {
    /* JADX INFO: renamed from: a */
    void mo149387a(Disposable disposable);

    void onComplete();

    void onError(Throwable th);

    void onSuccess(Object obj);
}
