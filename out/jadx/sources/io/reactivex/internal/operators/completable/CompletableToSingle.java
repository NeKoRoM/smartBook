package io.reactivex.internal.operators.completable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableToSingle<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170993b;

    /* JADX INFO: renamed from: c */
    final Callable f170994c;

    /* JADX INFO: renamed from: d */
    final Object f170995d;

    /* JADX INFO: loaded from: classes14.dex */
    final class ToSingle implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        private final SingleObserver f170996b;

        ToSingle(SingleObserver singleObserver) {
            this.f170996b = singleObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            this.f170996b.mo149442a(disposable);
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            Object objCall;
            CompletableToSingle completableToSingle = CompletableToSingle.this;
            Callable callable = completableToSingle.f170994c;
            if (callable != null) {
                try {
                    objCall = callable.call();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f170996b.onError(th);
                    return;
                }
            } else {
                objCall = completableToSingle.f170995d;
            }
            if (objCall == null) {
                this.f170996b.onError(new NullPointerException("The value supplied is null"));
            } else {
                this.f170996b.onSuccess(objCall);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170996b.onError(th);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f170993b.mo149356b(new ToSingle(singleObserver));
    }
}
