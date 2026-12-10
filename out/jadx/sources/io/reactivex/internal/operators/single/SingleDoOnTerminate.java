package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleDoOnTerminate<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174666b;

    /* JADX INFO: renamed from: c */
    final Action f174667c;

    /* JADX INFO: loaded from: classes12.dex */
    final class DoOnTerminate implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174668b;

        DoOnTerminate(SingleObserver singleObserver) {
            this.f174668b = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174668b.mo149442a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            try {
                SingleDoOnTerminate.this.f174667c.run();
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                th = new CompositeException(th, th2);
            }
            this.f174668b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                SingleDoOnTerminate.this.f174667c.run();
                this.f174668b.onSuccess(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174668b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174666b.mo149440b(new DoOnTerminate(singleObserver));
    }
}
