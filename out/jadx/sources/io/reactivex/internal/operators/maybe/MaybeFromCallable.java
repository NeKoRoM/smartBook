package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class MaybeFromCallable<T> extends Maybe<T> implements Callable<T> {

    /* JADX INFO: renamed from: b */
    final Callable f172731b;

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        Disposable disposableM149463b = Disposables.m149463b();
        maybeObserver.mo149387a(disposableM149463b);
        if (disposableM149463b.mo149435d()) {
            return;
        }
        try {
            Object objCall = this.f172731b.call();
            if (disposableM149463b.mo149435d()) {
                return;
            }
            if (objCall == null) {
                maybeObserver.onComplete();
            } else {
                maybeObserver.onSuccess(objCall);
            }
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            if (disposableM149463b.mo149435d()) {
                RxJavaPlugins.m150538s(th);
            } else {
                maybeObserver.onError(th);
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f172731b.call();
    }
}
