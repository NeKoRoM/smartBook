package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes10.dex */
public final class SingleError<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final Callable f174677b;

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        try {
            th = (Throwable) ObjectHelper.m149532d(this.f174677b.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            Exceptions.m149474b(th);
        }
        EmptyDisposable.m149501p(th, singleObserver);
    }
}
