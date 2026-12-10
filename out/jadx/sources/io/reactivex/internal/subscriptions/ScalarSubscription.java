package io.reactivex.internal.subscriptions;

import io.reactivex.internal.fuseable.QueueSubscription;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements QueueSubscription<T> {

    /* JADX INFO: renamed from: b */
    final Object f175023b;

    /* JADX INFO: renamed from: c */
    final Subscriber f175024c;

    public ScalarSubscription(Subscriber subscriber, Object obj) {
        this.f175024c = subscriber;
        this.f175023b = obj;
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        lazySet(2);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        lazySet(1);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    /* JADX INFO: renamed from: j */
    public int mo149502j(int i3) {
        return i3 & 1;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.f175023b;
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        if (SubscriptionHelper.m150426j(j3) && compareAndSet(0, 1)) {
            Subscriber subscriber = this.f175024c;
            subscriber.onNext(this.f175023b);
            if (get() != 2) {
                subscriber.onComplete();
            }
        }
    }
}
