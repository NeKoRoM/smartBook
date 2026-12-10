package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleUnsubscribeOn<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174790b;

    /* JADX INFO: renamed from: c */
    final Scheduler f174791c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class UnsubscribeOnSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174792b;

        /* JADX INFO: renamed from: c */
        final Scheduler f174793c;

        /* JADX INFO: renamed from: d */
        Disposable f174794d;

        UnsubscribeOnSingleObserver(SingleObserver singleObserver, Scheduler scheduler) {
            this.f174792b = singleObserver;
            this.f174793c = scheduler;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f174792b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            Disposable andSet = getAndSet(disposableHelper);
            if (andSet != disposableHelper) {
                this.f174794d = andSet;
                this.f174793c.mo149432f(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174792b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174792b.onSuccess(obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f174794d.dispose();
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174790b.mo149440b(new UnsubscribeOnSingleObserver(singleObserver, this.f174791c));
    }
}
