package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public final class SingleDelay<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174591b;

    /* JADX INFO: renamed from: c */
    final long f174592c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f174593d;

    /* JADX INFO: renamed from: f */
    final Scheduler f174594f;

    /* JADX INFO: renamed from: g */
    final boolean f174595g;

    /* JADX INFO: loaded from: classes13.dex */
    final class Delay implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        private final SequentialDisposable f174596b;

        /* JADX INFO: renamed from: c */
        final SingleObserver f174597c;

        /* JADX INFO: loaded from: classes3.dex */
        final class OnError implements Runnable {

            /* JADX INFO: renamed from: b */
            private final Throwable f174599b;

            OnError(Throwable th) {
                this.f174599b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                Delay.this.f174597c.onError(this.f174599b);
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        final class OnSuccess implements Runnable {

            /* JADX INFO: renamed from: b */
            private final Object f174601b;

            OnSuccess(Object obj) {
                this.f174601b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                Delay.this.f174597c.onSuccess(this.f174601b);
            }
        }

        Delay(SequentialDisposable sequentialDisposable, SingleObserver singleObserver) {
            this.f174596b = sequentialDisposable;
            this.f174597c = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174596b.m149505a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            SequentialDisposable sequentialDisposable = this.f174596b;
            Scheduler scheduler = SingleDelay.this.f174594f;
            OnError onError = new OnError(th);
            SingleDelay singleDelay = SingleDelay.this;
            sequentialDisposable.m149505a(scheduler.mo149433g(onError, singleDelay.f174595g ? singleDelay.f174592c : 0L, singleDelay.f174593d));
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            SequentialDisposable sequentialDisposable = this.f174596b;
            Scheduler scheduler = SingleDelay.this.f174594f;
            OnSuccess onSuccess = new OnSuccess(obj);
            SingleDelay singleDelay = SingleDelay.this;
            sequentialDisposable.m149505a(scheduler.mo149433g(onSuccess, singleDelay.f174592c, singleDelay.f174593d));
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        singleObserver.mo149442a(sequentialDisposable);
        this.f174591b.mo149440b(new Delay(sequentialDisposable, singleObserver));
    }
}
