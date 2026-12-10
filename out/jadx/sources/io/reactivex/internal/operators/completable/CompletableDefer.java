package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableDefer extends Completable {

    /* JADX INFO: renamed from: b */
    final Callable f170862b;

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        try {
            ((CompletableSource) ObjectHelper.m149532d(this.f170862b.call(), "The completableSupplier returned a null CompletableSource")).mo149356b(completableObserver);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149498e(th, completableObserver);
        }
    }
}
