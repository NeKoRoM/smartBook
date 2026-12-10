package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

/* JADX INFO: loaded from: classes.dex */
@Experimental
public final class CompletableMaterialize<T> extends Single<Notification<T>> {

    /* JADX INFO: renamed from: b */
    final Completable f170911b;

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f170911b.mo149356b(new MaterializeSingleObserver(singleObserver));
    }
}
