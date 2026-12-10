package io.reactivex.internal.operators.completable;

import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.internal.observers.SubscriberCompletableObserver;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableToFlowable<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final CompletableSource f170989c;

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f170989c.mo149356b(new SubscriberCompletableObserver(subscriber));
    }
}
