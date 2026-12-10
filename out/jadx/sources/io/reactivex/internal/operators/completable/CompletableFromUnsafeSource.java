package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableFromUnsafeSource extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170905b;

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170905b.mo149356b(completableObserver);
    }
}
