package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class BlockingSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {

    /* JADX INFO: renamed from: c */
    public static final Object f174970c = new Object();

    /* JADX INFO: renamed from: b */
    final Queue f174971b;

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        if (SubscriptionHelper.m150419a(this)) {
            this.f174971b.offer(f174970c);
        }
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150424g(this, subscription)) {
            this.f174971b.offer(NotificationLite.m150482q(this));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        this.f174971b.offer(NotificationLite.m150474e());
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        this.f174971b.offer(NotificationLite.m150476i(th));
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        this.f174971b.offer(NotificationLite.m150481p(obj));
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        get().request(j3);
    }
}
