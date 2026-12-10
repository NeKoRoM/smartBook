package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableErrorSupplier extends Completable {

    /* JADX INFO: renamed from: b */
    final Callable f170894b;

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        try {
            th = (Throwable) ObjectHelper.m149532d(this.f170894b.call(), "The error returned is null");
        } catch (Throwable th) {
            th = th;
            Exceptions.m149474b(th);
        }
        EmptyDisposable.m149498e(th, completableObserver);
    }
}
