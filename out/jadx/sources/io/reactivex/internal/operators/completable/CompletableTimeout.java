package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes13.dex */
public final class CompletableTimeout extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170972b;

    /* JADX INFO: renamed from: c */
    final long f170973c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f170974d;

    /* JADX INFO: renamed from: f */
    final Scheduler f170975f;

    /* JADX INFO: renamed from: g */
    final CompletableSource f170976g;

    /* JADX INFO: loaded from: classes7.dex */
    final class DisposeTask implements Runnable {

        /* JADX INFO: renamed from: b */
        private final AtomicBoolean f170977b;

        /* JADX INFO: renamed from: c */
        final CompositeDisposable f170978c;

        /* JADX INFO: renamed from: d */
        final CompletableObserver f170979d;

        /* JADX INFO: loaded from: classes10.dex */
        final class DisposeObserver implements CompletableObserver {
            DisposeObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposeTask.this.f170978c.mo149458c(disposable);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                DisposeTask.this.f170978c.dispose();
                DisposeTask.this.f170979d.onComplete();
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                DisposeTask.this.f170978c.dispose();
                DisposeTask.this.f170979d.onError(th);
            }
        }

        DisposeTask(AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, CompletableObserver completableObserver) {
            this.f170977b = atomicBoolean;
            this.f170978c = compositeDisposable;
            this.f170979d = completableObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f170977b.compareAndSet(false, true)) {
                this.f170978c.m149459e();
                CompletableSource completableSource = CompletableTimeout.this.f170976g;
                if (completableSource != null) {
                    completableSource.mo149356b(new DisposeObserver());
                    return;
                }
                CompletableObserver completableObserver = this.f170979d;
                CompletableTimeout completableTimeout = CompletableTimeout.this;
                completableObserver.onError(new TimeoutException(ExceptionHelper.m150458d(completableTimeout.f170973c, completableTimeout.f170974d)));
            }
        }
    }

    static final class TimeOutObserver implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        private final CompositeDisposable f170982b;

        /* JADX INFO: renamed from: c */
        private final AtomicBoolean f170983c;

        /* JADX INFO: renamed from: d */
        private final CompletableObserver f170984d;

        TimeOutObserver(CompositeDisposable compositeDisposable, AtomicBoolean atomicBoolean, CompletableObserver completableObserver) {
            this.f170982b = compositeDisposable;
            this.f170983c = atomicBoolean;
            this.f170984d = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            this.f170982b.mo149458c(disposable);
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            if (this.f170983c.compareAndSet(false, true)) {
                this.f170982b.dispose();
                this.f170984d.onComplete();
            }
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            if (!this.f170983c.compareAndSet(false, true)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f170982b.dispose();
                this.f170984d.onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.mo149358a(compositeDisposable);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        compositeDisposable.mo149458c(this.f170975f.mo149433g(new DisposeTask(atomicBoolean, compositeDisposable, completableObserver), this.f170973c, this.f170974d));
        this.f170972b.mo149356b(new TimeOutObserver(compositeDisposable, atomicBoolean, completableObserver));
    }
}
