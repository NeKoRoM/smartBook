package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposables;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeError<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final Throwable f172665b;

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        maybeObserver.mo149387a(Disposables.m149462a());
        maybeObserver.onError(this.f172665b);
    }
}
