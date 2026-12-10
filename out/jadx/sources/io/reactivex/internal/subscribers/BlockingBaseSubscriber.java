package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.CountDownLatch;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BlockingBaseSubscriber<T> extends CountDownLatch implements FlowableSubscriber<T> {

    /* JADX INFO: renamed from: b */
    Object f174966b;

    /* JADX INFO: renamed from: c */
    Throwable f174967c;

    /* JADX INFO: renamed from: d */
    Subscription f174968d;

    /* JADX INFO: renamed from: f */
    volatile boolean f174969f;

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public final void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150427k(this.f174968d, subscription)) {
            this.f174968d = subscription;
            if (this.f174969f) {
                return;
            }
            subscription.request(Long.MAX_VALUE);
            if (this.f174969f) {
                this.f174968d = SubscriptionHelper.CANCELLED;
                subscription.cancel();
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        countDown();
    }
}
