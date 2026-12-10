package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeDefer<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final Callable f172609b;

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        try {
            ((MaybeSource) ObjectHelper.m149532d(this.f172609b.call(), "The maybeSupplier returned a null MaybeSource")).mo149385b(maybeObserver);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149499i(th, maybeObserver);
        }
    }
}
