package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes9.dex */
public final class SingleOnErrorReturn<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174751b;

    /* JADX INFO: renamed from: c */
    final Function f174752c;

    /* JADX INFO: renamed from: d */
    final Object f174753d;

    /* JADX INFO: loaded from: classes7.dex */
    final class OnErrorReturn implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        private final SingleObserver f174754b;

        OnErrorReturn(SingleObserver singleObserver) {
            this.f174754b = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174754b.mo149442a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            Object objApply;
            SingleOnErrorReturn singleOnErrorReturn = SingleOnErrorReturn.this;
            Function function = singleOnErrorReturn.f174752c;
            if (function != null) {
                try {
                    objApply = function.apply(th);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    this.f174754b.onError(new CompositeException(th, th2));
                    return;
                }
            } else {
                objApply = singleOnErrorReturn.f174753d;
            }
            if (objApply != null) {
                this.f174754b.onSuccess(objApply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(th);
            this.f174754b.onError(nullPointerException);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174754b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174751b.mo149440b(new OnErrorReturn(singleObserver));
    }
}
