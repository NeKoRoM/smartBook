package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.fuseable.ScalarCallable;

/* JADX INFO: loaded from: classes8.dex */
public final class MaybeEmpty extends Maybe<Object> implements ScalarCallable<Object> {

    /* JADX INFO: renamed from: b */
    public static final MaybeEmpty f172655b = new MaybeEmpty();

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        EmptyDisposable.m149496b(maybeObserver);
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return null;
    }
}
