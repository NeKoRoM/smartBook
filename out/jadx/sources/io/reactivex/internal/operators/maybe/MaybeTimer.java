package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class MaybeTimer extends Maybe<Long> {

    /* JADX INFO: renamed from: b */
    final long f172845b;

    /* JADX INFO: renamed from: c */
    final TimeUnit f172846c;

    /* JADX INFO: renamed from: d */
    final Scheduler f172847d;

    /* JADX INFO: loaded from: classes2.dex */
    static final class TimerDisposable extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172848b;

        TimerDisposable(MaybeObserver maybeObserver) {
            this.f172848b = maybeObserver;
        }

        /* JADX INFO: renamed from: a */
        void m149927a(Disposable disposable) {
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
            this.f172848b.onSuccess(0L);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        TimerDisposable timerDisposable = new TimerDisposable(maybeObserver);
        maybeObserver.mo149387a(timerDisposable);
        timerDisposable.m149927a(this.f172847d.mo149433g(timerDisposable, this.f172845b, this.f172846c));
    }
}
