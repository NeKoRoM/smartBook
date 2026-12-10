package io.reactivex;

import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes13.dex */
public interface CompletableObserver {
    /* JADX INFO: renamed from: a */
    void mo149358a(Disposable disposable);

    void onComplete();

    void onError(Throwable th);
}
