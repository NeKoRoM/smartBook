package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes9.dex */
public final class MaybeNever extends Maybe<Object> {

    /* JADX INFO: renamed from: b */
    public static final MaybeNever f172775b = new MaybeNever();

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        maybeObserver.mo149387a(EmptyDisposable.NEVER);
    }
}
