package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;

/* JADX INFO: loaded from: classes12.dex */
public final class SingleContains<T> extends Single<Boolean> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174583b;

    /* JADX INFO: renamed from: c */
    final Object f174584c;

    /* JADX INFO: renamed from: d */
    final BiPredicate f174585d;

    /* JADX INFO: loaded from: classes9.dex */
    final class ContainsSingleObserver implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        private final SingleObserver f174586b;

        ContainsSingleObserver(SingleObserver singleObserver) {
            this.f174586b = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174586b.mo149442a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174586b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                SingleContains singleContains = SingleContains.this;
                this.f174586b.onSuccess(Boolean.valueOf(singleContains.f174585d.mo149476a(obj, singleContains.f174584c)));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174586b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174583b.mo149440b(new ContainsSingleObserver(singleObserver));
    }
}
