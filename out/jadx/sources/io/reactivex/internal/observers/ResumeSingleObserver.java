package io.reactivex.internal.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ResumeSingleObserver<T> implements SingleObserver<T> {

    /* JADX INFO: renamed from: b */
    final AtomicReference f170813b;

    /* JADX INFO: renamed from: c */
    final SingleObserver f170814c;

    public ResumeSingleObserver(AtomicReference atomicReference, SingleObserver singleObserver) {
        this.f170813b = atomicReference;
        this.f170814c = singleObserver;
    }

    @Override // io.reactivex.SingleObserver
    /* JADX INFO: renamed from: a */
    public void mo149442a(Disposable disposable) {
        DisposableHelper.m149489c(this.f170813b, disposable);
    }

    @Override // io.reactivex.SingleObserver
    public void onError(Throwable th) {
        this.f170814c.onError(th);
    }

    @Override // io.reactivex.SingleObserver
    public void onSuccess(Object obj) {
        this.f170814c.onSuccess(obj);
    }
}
