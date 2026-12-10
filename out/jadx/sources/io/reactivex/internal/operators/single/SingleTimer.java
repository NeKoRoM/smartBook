package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class SingleTimer extends Single<Long> {

    /* JADX INFO: renamed from: b */
    final long f174782b;

    /* JADX INFO: renamed from: c */
    final TimeUnit f174783c;

    /* JADX INFO: renamed from: d */
    final Scheduler f174784d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class TimerDisposable extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174785b;

        TimerDisposable(SingleObserver singleObserver) {
            this.f174785b = singleObserver;
        }

        /* JADX INFO: renamed from: a */
        void m150303a(Disposable disposable) {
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
            this.f174785b.onSuccess(0L);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        TimerDisposable timerDisposable = new TimerDisposable(singleObserver);
        singleObserver.mo149442a(timerDisposable);
        timerDisposable.m150303a(this.f174784d.mo149433g(timerDisposable, this.f174782b, this.f174783c));
    }
}
