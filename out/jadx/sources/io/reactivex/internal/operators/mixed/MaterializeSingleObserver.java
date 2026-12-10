package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Notification;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes14.dex */
@Experimental
public final class MaterializeSingleObserver<T> implements SingleObserver<T>, MaybeObserver<T>, CompletableObserver, Disposable {

    /* JADX INFO: renamed from: b */
    final SingleObserver f172995b;

    /* JADX INFO: renamed from: c */
    Disposable f172996c;

    public MaterializeSingleObserver(SingleObserver singleObserver) {
        this.f172995b = singleObserver;
    }

    @Override // io.reactivex.SingleObserver
    /* JADX INFO: renamed from: a */
    public void mo149442a(Disposable disposable) {
        if (DisposableHelper.m149494k(this.f172996c, disposable)) {
            this.f172996c = disposable;
            this.f172995b.mo149442a(this);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f172996c.mo149435d();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.f172996c.dispose();
    }

    @Override // io.reactivex.MaybeObserver
    public void onComplete() {
        this.f172995b.onSuccess(Notification.m149390a());
    }

    @Override // io.reactivex.SingleObserver
    public void onError(Throwable th) {
        this.f172995b.onSuccess(Notification.m149391b(th));
    }

    @Override // io.reactivex.SingleObserver
    public void onSuccess(Object obj) {
        this.f172995b.onSuccess(Notification.m149392c(obj));
    }
}
