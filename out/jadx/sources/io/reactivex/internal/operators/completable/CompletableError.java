package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes12.dex */
public final class CompletableError extends Completable {

    /* JADX INFO: renamed from: b */
    final Throwable f170893b;

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        EmptyDisposable.m149498e(this.f170893b, completableObserver);
    }
}
