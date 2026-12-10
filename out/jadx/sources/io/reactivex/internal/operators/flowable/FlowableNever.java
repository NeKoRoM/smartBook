package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.EmptySubscription;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableNever extends Flowable<Object> {

    /* JADX INFO: renamed from: c */
    public static final Flowable f171793c = new FlowableNever();

    private FlowableNever() {
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        subscriber.mo149384e(EmptySubscription.INSTANCE);
    }
}
