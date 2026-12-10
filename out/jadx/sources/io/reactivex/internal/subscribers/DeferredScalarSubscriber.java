package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes12.dex */
public abstract class DeferredScalarSubscriber<T, R> extends DeferredScalarSubscription<R> implements FlowableSubscriber<T> {

    /* JADX INFO: renamed from: d */
    protected Subscription f174978d;

    /* JADX INFO: renamed from: f */
    protected boolean f174979f;

    public DeferredScalarSubscriber(Subscriber subscriber) {
        super(subscriber);
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
    public void cancel() {
        super.cancel();
        this.f174978d.cancel();
    }

    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150427k(this.f174978d, subscription)) {
            this.f174978d = subscription;
            this.f175019b.mo149384e(this);
            subscription.request(Long.MAX_VALUE);
        }
    }

    public void onComplete() {
        if (this.f174979f) {
            m150408d(this.f175020c);
        } else {
            this.f175019b.onComplete();
        }
    }

    public void onError(Throwable th) {
        this.f175020c = null;
        this.f175019b.onError(th);
    }
}
