package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableTimer extends Completable {

    /* JADX INFO: renamed from: b */
    final long f170985b;

    /* JADX INFO: renamed from: c */
    final TimeUnit f170986c;

    /* JADX INFO: renamed from: d */
    final Scheduler f170987d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class TimerDisposable extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170988b;

        TimerDisposable(CompletableObserver completableObserver) {
            this.f170988b = completableObserver;
        }

        /* JADX INFO: renamed from: a */
        void m149579a(Disposable disposable) {
            DisposableHelper.m149489c(this, disposable);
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

        @Override // java.lang.Runnable
        public void run() {
            this.f170988b.onComplete();
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        TimerDisposable timerDisposable = new TimerDisposable(completableObserver);
        completableObserver.mo149358a(timerDisposable);
        timerDisposable.m149579a(this.f170987d.mo149433g(timerDisposable, this.f170985b, this.f170986c));
    }
}
