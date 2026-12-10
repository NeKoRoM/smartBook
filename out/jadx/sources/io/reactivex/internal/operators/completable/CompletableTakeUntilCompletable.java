package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableTakeUntilCompletable extends Completable {

    /* JADX INFO: renamed from: b */
    final Completable f170966b;

    /* JADX INFO: renamed from: c */
    final CompletableSource f170967c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class TakeUntilMainObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170968b;

        /* JADX INFO: renamed from: c */
        final OtherObserver f170969c = new OtherObserver(this);

        /* JADX INFO: renamed from: d */
        final AtomicBoolean f170970d = new AtomicBoolean();

        /* JADX INFO: loaded from: classes8.dex */
        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* JADX INFO: renamed from: b */
            final TakeUntilMainObserver f170971b;

            OtherObserver(TakeUntilMainObserver takeUntilMainObserver) {
                this.f170971b = takeUntilMainObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                this.f170971b.m149577b();
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                this.f170971b.m149578c(th);
            }
        }

        TakeUntilMainObserver(CompletableObserver completableObserver) {
            this.f170968b = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m149577b() {
            if (this.f170970d.compareAndSet(false, true)) {
                DisposableHelper.m149487a(this);
                this.f170968b.onComplete();
            }
        }

        /* JADX INFO: renamed from: c */
        void m149578c(Throwable th) {
            if (!this.f170970d.compareAndSet(false, true)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this);
                this.f170968b.onError(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170970d.get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f170970d.compareAndSet(false, true)) {
                DisposableHelper.m149487a(this);
                DisposableHelper.m149487a(this.f170969c);
            }
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            if (this.f170970d.compareAndSet(false, true)) {
                DisposableHelper.m149487a(this.f170969c);
                this.f170968b.onComplete();
            }
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            if (!this.f170970d.compareAndSet(false, true)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this.f170969c);
                this.f170968b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(completableObserver);
        completableObserver.mo149358a(takeUntilMainObserver);
        this.f170967c.mo149356b(takeUntilMainObserver.f170969c);
        this.f170966b.mo149356b(takeUntilMainObserver);
    }
}
