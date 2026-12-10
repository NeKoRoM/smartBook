package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes9.dex */
public final class CompletableHide extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170906b;

    /* JADX INFO: loaded from: classes14.dex */
    static final class HideCompletableObserver implements CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170907b;

        /* JADX INFO: renamed from: c */
        Disposable f170908c;

        HideCompletableObserver(CompletableObserver completableObserver) {
            this.f170907b = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f170908c, disposable)) {
                this.f170908c = disposable;
                this.f170907b.mo149358a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170908c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170908c.dispose();
            this.f170908c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            this.f170907b.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170907b.onError(th);
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170906b.mo149356b(new HideCompletableObserver(completableObserver));
    }
}
