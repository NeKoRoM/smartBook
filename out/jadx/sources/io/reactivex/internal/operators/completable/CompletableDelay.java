package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableDelay extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170863b;

    /* JADX INFO: renamed from: c */
    final long f170864c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f170865d;

    /* JADX INFO: renamed from: f */
    final Scheduler f170866f;

    /* JADX INFO: renamed from: g */
    final boolean f170867g;

    /* JADX INFO: loaded from: classes14.dex */
    static final class Delay extends AtomicReference<Disposable> implements CompletableObserver, Runnable, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170868b;

        /* JADX INFO: renamed from: c */
        final long f170869c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f170870d;

        /* JADX INFO: renamed from: f */
        final Scheduler f170871f;

        /* JADX INFO: renamed from: g */
        final boolean f170872g;

        /* JADX INFO: renamed from: h */
        Throwable f170873h;

        Delay(CompletableObserver completableObserver, long j3, TimeUnit timeUnit, Scheduler scheduler, boolean z2) {
            this.f170868b = completableObserver;
            this.f170869c = j3;
            this.f170870d = timeUnit;
            this.f170871f = scheduler;
            this.f170872g = z2;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f170868b.mo149358a(this);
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
            DisposableHelper.m149489c(this, this.f170871f.mo149433g(this, this.f170869c, this.f170870d));
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170873h = th;
            DisposableHelper.m149489c(this, this.f170871f.mo149433g(this, this.f170872g ? this.f170869c : 0L, this.f170870d));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f170873h;
            this.f170873h = null;
            if (th != null) {
                this.f170868b.onError(th);
            } else {
                this.f170868b.onComplete();
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170863b.mo149356b(new Delay(completableObserver, this.f170864c, this.f170865d, this.f170866f, this.f170867g));
    }
}
