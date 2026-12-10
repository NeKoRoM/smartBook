package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleDoOnError<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174649b;

    /* JADX INFO: renamed from: c */
    final Consumer f174650c;

    /* JADX INFO: loaded from: classes4.dex */
    final class DoOnError implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        private final SingleObserver f174651b;

        DoOnError(SingleObserver singleObserver) {
            this.f174651b = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174651b.mo149442a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            try {
                SingleDoOnError.this.f174650c.accept(th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                th = new CompositeException(th, th2);
            }
            this.f174651b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174651b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174649b.mo149440b(new DoOnError(singleObserver));
    }
}
