package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.fuseable.ScalarCallable;

/* JADX INFO: loaded from: classes9.dex */
public final class MaybeJust<T> extends Maybe<T> implements ScalarCallable<T> {

    /* JADX INFO: renamed from: b */
    final Object f172754b;

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        maybeObserver.mo149387a(Disposables.m149462a());
        maybeObserver.onSuccess(this.f172754b);
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f172754b;
    }
}
