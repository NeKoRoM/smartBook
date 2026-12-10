package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableSubscribeOn extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170961b;

    /* JADX INFO: renamed from: c */
    final Scheduler f170962c;

    /* JADX INFO: loaded from: classes12.dex */
    static final class SubscribeOnObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170963b;

        /* JADX INFO: renamed from: c */
        final SequentialDisposable f170964c = new SequentialDisposable();

        /* JADX INFO: renamed from: d */
        final CompletableSource f170965d;

        SubscribeOnObserver(CompletableObserver completableObserver, CompletableSource completableSource) {
            this.f170963b = completableObserver;
            this.f170965d = completableSource;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
            this.f170964c.dispose();
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            this.f170963b.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170963b.onError(th);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f170965d.mo149356b(this);
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(completableObserver, this.f170961b);
        completableObserver.mo149358a(subscribeOnObserver);
        subscribeOnObserver.f170964c.m149505a(this.f170962c.mo149432f(subscribeOnObserver));
    }
}
