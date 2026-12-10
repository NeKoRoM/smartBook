package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class SingleDoOnSuccess<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174662b;

    /* JADX INFO: renamed from: c */
    final Consumer f174663c;

    /* JADX INFO: loaded from: classes11.dex */
    final class DoOnSuccess implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174664b;

        DoOnSuccess(SingleObserver singleObserver) {
            this.f174664b = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174664b.mo149442a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174664b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                SingleDoOnSuccess.this.f174663c.accept(obj);
                this.f174664b.onSuccess(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174664b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174662b.mo149440b(new DoOnSuccess(singleObserver));
    }
}
