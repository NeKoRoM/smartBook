package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class CompletableObserveOn extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170937b;

    /* JADX INFO: renamed from: c */
    final Scheduler f170938c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class ObserveOnCompletableObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170939b;

        /* JADX INFO: renamed from: c */
        final Scheduler f170940c;

        /* JADX INFO: renamed from: d */
        Throwable f170941d;

        ObserveOnCompletableObserver(CompletableObserver completableObserver, Scheduler scheduler) {
            this.f170939b = completableObserver;
            this.f170940c = scheduler;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f170939b.mo149358a(this);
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

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            DisposableHelper.m149489c(this, this.f170940c.mo149432f(this));
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170941d = th;
            DisposableHelper.m149489c(this, this.f170940c.mo149432f(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f170941d;
            if (th == null) {
                this.f170939b.onComplete();
            } else {
                this.f170941d = null;
                this.f170939b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170937b.mo149356b(new ObserveOnCompletableObserver(completableObserver, this.f170938c));
    }
}
