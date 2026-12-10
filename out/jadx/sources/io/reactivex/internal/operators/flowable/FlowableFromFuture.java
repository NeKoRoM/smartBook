package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableFromFuture<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Future f171565c;

    /* JADX INFO: renamed from: d */
    final long f171566d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f171567f;

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(subscriber);
        subscriber.mo149384e(deferredScalarSubscription);
        try {
            TimeUnit timeUnit = this.f171567f;
            Object obj = timeUnit != null ? this.f171565c.get(this.f171566d, timeUnit) : this.f171565c.get();
            if (obj == null) {
                subscriber.onError(new NullPointerException("The future returned null"));
            } else {
                deferredScalarSubscription.m150408d(obj);
            }
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            if (deferredScalarSubscription.m150409i()) {
                return;
            }
            subscriber.onError(th);
        }
    }
}
