package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleNever extends Single<Object> {

    /* JADX INFO: renamed from: b */
    public static final Single f174744b = new SingleNever();

    private SingleNever() {
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        singleObserver.mo149442a(EmptyDisposable.NEVER);
    }
}
