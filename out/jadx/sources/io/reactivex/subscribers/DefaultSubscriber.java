package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.util.EndConsumerHelper;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DefaultSubscriber<T> implements FlowableSubscriber<T> {

    /* JADX INFO: renamed from: b */
    Subscription f175352b;

    /* JADX INFO: renamed from: a */
    protected void m150640a() {
        m150641b(Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: b */
    protected final void m150641b(long j3) {
        Subscription subscription = this.f175352b;
        if (subscription != null) {
            subscription.request(j3);
        }
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public final void mo149384e(Subscription subscription) {
        if (EndConsumerHelper.m150454f(this.f175352b, subscription, getClass())) {
            this.f175352b = subscription;
            m150640a();
        }
    }
}
