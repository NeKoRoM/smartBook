package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleFromCallable<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final Callable f174717b;

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        Disposable disposableM149463b = Disposables.m149463b();
        singleObserver.mo149442a(disposableM149463b);
        if (disposableM149463b.mo149435d()) {
            return;
        }
        try {
            Object objM149532d = ObjectHelper.m149532d(this.f174717b.call(), "The callable returned a null value");
            if (disposableM149463b.mo149435d()) {
                return;
            }
            singleObserver.onSuccess(objM149532d);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            if (disposableM149463b.mo149435d()) {
                RxJavaPlugins.m150538s(th);
            } else {
                singleObserver.onError(th);
            }
        }
    }
}
