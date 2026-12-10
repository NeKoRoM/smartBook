package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableFromCallable<T> extends Flowable<T> implements Callable<T> {

    /* JADX INFO: renamed from: c */
    final Callable f171564c;

    @Override // java.util.concurrent.Callable
    public Object call() {
        return ObjectHelper.m149532d(this.f171564c.call(), "The callable returned a null value");
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(subscriber);
        subscriber.mo149384e(deferredScalarSubscription);
        try {
            deferredScalarSubscription.m150408d(ObjectHelper.m149532d(this.f171564c.call(), "The callable returned a null value"));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            if (deferredScalarSubscription.m150409i()) {
                RxJavaPlugins.m150538s(th);
            } else {
                subscriber.onError(th);
            }
        }
    }
}
