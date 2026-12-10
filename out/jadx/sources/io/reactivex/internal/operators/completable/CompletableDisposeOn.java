package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes2.dex */
public final class CompletableDisposeOn extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170877b;

    /* JADX INFO: renamed from: c */
    final Scheduler f170878c;

    /* JADX INFO: loaded from: classes5.dex */
    static final class DisposeOnObserver implements CompletableObserver, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170879b;

        /* JADX INFO: renamed from: c */
        final Scheduler f170880c;

        /* JADX INFO: renamed from: d */
        Disposable f170881d;

        /* JADX INFO: renamed from: f */
        volatile boolean f170882f;

        DisposeOnObserver(CompletableObserver completableObserver, Scheduler scheduler) {
            this.f170879b = completableObserver;
            this.f170880c = scheduler;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f170881d, disposable)) {
                this.f170881d = disposable;
                this.f170879b.mo149358a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170882f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170882f = true;
            this.f170880c.mo149432f(this);
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            if (this.f170882f) {
                return;
            }
            this.f170879b.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            if (this.f170882f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f170879b.onError(th);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f170881d.dispose();
            this.f170881d = DisposableHelper.DISPOSED;
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170877b.mo149356b(new DisposeOnObserver(completableObserver, this.f170878c));
    }
}
