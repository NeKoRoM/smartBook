package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;

/* JADX INFO: loaded from: classes12.dex */
public final class SingleDoOnEvent<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174653b;

    /* JADX INFO: renamed from: c */
    final BiConsumer f174654c;

    /* JADX INFO: loaded from: classes14.dex */
    final class DoOnEvent implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        private final SingleObserver f174655b;

        DoOnEvent(SingleObserver singleObserver) {
            this.f174655b = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174655b.mo149442a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            try {
                SingleDoOnEvent.this.f174654c.accept(null, th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                th = new CompositeException(th, th2);
            }
            this.f174655b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                SingleDoOnEvent.this.f174654c.accept(obj, null);
                this.f174655b.onSuccess(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174655b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174653b.mo149440b(new DoOnEvent(singleObserver));
    }
}
