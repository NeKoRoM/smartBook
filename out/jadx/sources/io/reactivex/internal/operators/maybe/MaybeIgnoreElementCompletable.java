package io.reactivex.internal.operators.maybe;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToMaybe;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeIgnoreElementCompletable<T> extends Completable implements FuseToMaybe<T> {

    /* JADX INFO: renamed from: b */
    final MaybeSource f172746b;

    /* JADX INFO: loaded from: classes8.dex */
    static final class IgnoreMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f172747b;

        /* JADX INFO: renamed from: c */
        Disposable f172748c;

        IgnoreMaybeObserver(CompletableObserver completableObserver) {
            this.f172747b = completableObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172748c, disposable)) {
                this.f172748c = disposable;
                this.f172747b.mo149358a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172748c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172748c.dispose();
            this.f172748c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172748c = DisposableHelper.DISPOSED;
            this.f172747b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172748c = DisposableHelper.DISPOSED;
            this.f172747b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172748c = DisposableHelper.DISPOSED;
            this.f172747b.onComplete();
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f172746b.mo149385b(new IgnoreMaybeObserver(completableObserver));
    }
}
