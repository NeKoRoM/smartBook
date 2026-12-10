package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableFromCallable extends Completable {

    /* JADX INFO: renamed from: b */
    final Callable f170896b;

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        Disposable disposableM149463b = Disposables.m149463b();
        completableObserver.mo149358a(disposableM149463b);
        try {
            this.f170896b.call();
            if (disposableM149463b.mo149435d()) {
                return;
            }
            completableObserver.onComplete();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            if (disposableM149463b.mo149435d()) {
                RxJavaPlugins.m150538s(th);
            } else {
                completableObserver.onError(th);
            }
        }
    }
}
