package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes9.dex */
public class StrictSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

    /* JADX INFO: renamed from: b */
    final Subscriber f175009b;

    /* JADX INFO: renamed from: c */
    final AtomicThrowable f175010c = new AtomicThrowable();

    /* JADX INFO: renamed from: d */
    final AtomicLong f175011d = new AtomicLong();

    /* JADX INFO: renamed from: f */
    final AtomicReference f175012f = new AtomicReference();

    /* JADX INFO: renamed from: g */
    final AtomicBoolean f175013g = new AtomicBoolean();

    /* JADX INFO: renamed from: h */
    volatile boolean f175014h;

    public StrictSubscriber(Subscriber subscriber) {
        this.f175009b = subscriber;
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        if (this.f175014h) {
            return;
        }
        SubscriptionHelper.m150419a(this.f175012f);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (this.f175013g.compareAndSet(false, true)) {
            this.f175009b.mo149384e(this);
            SubscriptionHelper.m150421c(this.f175012f, this.f175011d, subscription);
        } else {
            subscription.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        this.f175014h = true;
        HalfSerializer.m150461b(this.f175009b, this, this.f175010c);
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        this.f175014h = true;
        HalfSerializer.m150463d(this.f175009b, th, this, this.f175010c);
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        HalfSerializer.m150465f(this.f175009b, obj, this, this.f175010c);
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        if (j3 > 0) {
            SubscriptionHelper.m150420b(this.f175012f, this.f175011d, j3);
            return;
        }
        cancel();
        onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j3));
    }
}
