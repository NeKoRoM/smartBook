package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes12.dex */
public final class CompletableDetach extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170874b;

    /* JADX INFO: loaded from: classes6.dex */
    static final class DetachCompletableObserver implements CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        CompletableObserver f170875b;

        /* JADX INFO: renamed from: c */
        Disposable f170876c;

        DetachCompletableObserver(CompletableObserver completableObserver) {
            this.f170875b = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f170876c, disposable)) {
                this.f170876c = disposable;
                this.f170875b.mo149358a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170876c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170875b = null;
            this.f170876c.dispose();
            this.f170876c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            this.f170876c = DisposableHelper.DISPOSED;
            CompletableObserver completableObserver = this.f170875b;
            if (completableObserver != null) {
                this.f170875b = null;
                completableObserver.onComplete();
            }
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170876c = DisposableHelper.DISPOSED;
            CompletableObserver completableObserver = this.f170875b;
            if (completableObserver != null) {
                this.f170875b = null;
                completableObserver.onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170874b.mo149356b(new DetachCompletableObserver(completableObserver));
    }
}
