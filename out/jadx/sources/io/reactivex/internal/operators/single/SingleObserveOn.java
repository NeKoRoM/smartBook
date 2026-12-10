package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class SingleObserveOn<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174745b;

    /* JADX INFO: renamed from: c */
    final Scheduler f174746c;

    /* JADX INFO: loaded from: classes13.dex */
    static final class ObserveOnSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174747b;

        /* JADX INFO: renamed from: c */
        final Scheduler f174748c;

        /* JADX INFO: renamed from: d */
        Object f174749d;

        /* JADX INFO: renamed from: f */
        Throwable f174750f;

        ObserveOnSingleObserver(SingleObserver singleObserver, Scheduler scheduler) {
            this.f174747b = singleObserver;
            this.f174748c = scheduler;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f174747b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174750f = th;
            DisposableHelper.m149489c(this, this.f174748c.mo149432f(this));
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174749d = obj;
            DisposableHelper.m149489c(this, this.f174748c.mo149432f(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f174750f;
            if (th != null) {
                this.f174747b.onError(th);
            } else {
                this.f174747b.onSuccess(this.f174749d);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174745b.mo149440b(new ObserveOnSingleObserver(singleObserver, this.f174746c));
    }
}
