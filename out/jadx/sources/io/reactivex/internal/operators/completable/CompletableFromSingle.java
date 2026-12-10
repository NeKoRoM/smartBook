package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes12.dex */
public final class CompletableFromSingle<T> extends Completable {

    /* JADX INFO: renamed from: b */
    final SingleSource f170903b;

    /* JADX INFO: loaded from: classes10.dex */
    static final class CompletableFromSingleObserver<T> implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170904b;

        CompletableFromSingleObserver(CompletableObserver completableObserver) {
            this.f170904b = completableObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f170904b.mo149358a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f170904b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f170904b.onComplete();
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170903b.mo149440b(new CompletableFromSingleObserver(completableObserver));
    }
}
