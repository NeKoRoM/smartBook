package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class BlockingObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

    /* JADX INFO: renamed from: c */
    public static final Object f170775c = new Object();

    /* JADX INFO: renamed from: b */
    final Queue f170776b;

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        DisposableHelper.m149492i(this, disposable);
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        if (DisposableHelper.m149487a(this)) {
            this.f170776b.offer(f170775c);
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        this.f170776b.offer(NotificationLite.m150474e());
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        this.f170776b.offer(NotificationLite.m150476i(th));
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        this.f170776b.offer(NotificationLite.m150481p(obj));
    }
}
