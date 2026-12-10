package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.fuseable.ScalarCallable;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableJust<T> extends Flowable<T> implements ScalarCallable<T> {

    /* JADX INFO: renamed from: c */
    private final Object f171725c;

    public FlowableJust(Object obj) {
        this.f171725c = obj;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f171725c;
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        subscriber.mo149384e(new ScalarSubscription(subscriber, this.f171725c));
    }
}
