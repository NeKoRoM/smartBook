package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class SingleSubscribeOn<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174760b;

    /* JADX INFO: renamed from: c */
    final Scheduler f174761c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class SubscribeOnObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174762b;

        /* JADX INFO: renamed from: c */
        final SequentialDisposable f174763c = new SequentialDisposable();

        /* JADX INFO: renamed from: d */
        final SingleSource f174764d;

        SubscribeOnObserver(SingleObserver singleObserver, SingleSource singleSource) {
            this.f174762b = singleObserver;
            this.f174764d = singleSource;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
            this.f174763c.dispose();
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174762b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174762b.onSuccess(obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f174764d.mo149440b(this);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(singleObserver, this.f174760b);
        singleObserver.mo149442a(subscribeOnObserver);
        subscribeOnObserver.f174763c.m149505a(this.f174761c.mo149432f(subscribeOnObserver));
    }
}
