package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BlockingBaseObserver<T> extends CountDownLatch implements Observer<T>, Disposable {

    /* JADX INFO: renamed from: b */
    Object f170767b;

    /* JADX INFO: renamed from: c */
    Throwable f170768c;

    /* JADX INFO: renamed from: d */
    Disposable f170769d;

    /* JADX INFO: renamed from: f */
    volatile boolean f170770f;

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public final void mo104236a(Disposable disposable) {
        this.f170769d = disposable;
        if (this.f170770f) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return this.f170770f;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.f170770f = true;
        Disposable disposable = this.f170769d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        countDown();
    }
}
