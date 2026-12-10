package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

/* JADX INFO: loaded from: classes.dex */
@Experimental
public final class MaybeMaterialize<T> extends Single<Notification<T>> {

    /* JADX INFO: renamed from: b */
    final Maybe f172760b;

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f172760b.mo149385b(new MaterializeSingleObserver(singleObserver));
    }
}
