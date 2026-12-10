package io.reactivex;

import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes13.dex */
public interface Observer<T> {
    /* JADX INFO: renamed from: a */
    void mo104236a(Disposable disposable);

    void onComplete();

    void onError(Throwable th);

    void onNext(Object obj);
}
