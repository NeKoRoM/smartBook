package io.reactivex;

import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes2.dex */
public interface SingleObserver<T> {
    /* JADX INFO: renamed from: a */
    void mo149442a(Disposable disposable);

    void onError(Throwable th);

    void onSuccess(Object obj);
}
