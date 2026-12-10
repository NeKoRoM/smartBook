package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableNever extends Completable {

    /* JADX INFO: renamed from: b */
    public static final Completable f170936b = new CompletableNever();

    private CompletableNever() {
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        completableObserver.mo149358a(EmptyDisposable.NEVER);
    }
}
