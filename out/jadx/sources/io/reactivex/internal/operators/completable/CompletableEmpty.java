package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableEmpty extends Completable {

    /* JADX INFO: renamed from: b */
    public static final Completable f170892b = new CompletableEmpty();

    private CompletableEmpty() {
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        EmptyDisposable.m149495a(completableObserver);
    }
}
