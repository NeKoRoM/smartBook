package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposables;

/* JADX INFO: loaded from: classes.dex */
public final class SingleJust<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final Object f174736b;

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        singleObserver.mo149442a(Disposables.m149462a());
        singleObserver.onSuccess(this.f174736b);
    }
}
