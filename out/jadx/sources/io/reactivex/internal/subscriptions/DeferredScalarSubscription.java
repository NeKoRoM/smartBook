package io.reactivex.internal.subscriptions;

import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public class DeferredScalarSubscription<T> extends BasicIntQueueSubscription<T> {

    /* JADX INFO: renamed from: b */
    protected final Subscriber f175019b;

    /* JADX INFO: renamed from: c */
    protected Object f175020c;

    public DeferredScalarSubscription(Subscriber subscriber) {
        this.f175019b = subscriber;
    }

    public void cancel() {
        set(4);
        this.f175020c = null;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
        lazySet(32);
        this.f175020c = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m150408d(Object obj) {
        int i3 = get();
        while (i3 != 8) {
            if ((i3 & (-3)) != 0) {
                return;
            }
            if (i3 == 2) {
                lazySet(3);
                Subscriber subscriber = this.f175019b;
                subscriber.onNext(obj);
                if (get() != 4) {
                    subscriber.onComplete();
                    return;
                }
                return;
            }
            this.f175020c = obj;
            if (compareAndSet(0, 1)) {
                return;
            }
            i3 = get();
            if (i3 == 4) {
                this.f175020c = null;
                return;
            }
        }
        this.f175020c = obj;
        lazySet(16);
        Subscriber subscriber2 = this.f175019b;
        subscriber2.onNext(obj);
        if (get() != 4) {
            subscriber2.onComplete();
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m150409i() {
        return get() == 4;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    /* JADX INFO: renamed from: j */
    public final int mo149502j(int i3) {
        if ((i3 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m150410o() {
        return getAndSet(4) != 4;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        Object obj = this.f175020c;
        this.f175020c = null;
        return obj;
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j3) {
        Object obj;
        if (SubscriptionHelper.m150426j(j3)) {
            do {
                int i3 = get();
                if ((i3 & (-2)) != 0) {
                    return;
                }
                if (i3 == 1) {
                    if (!compareAndSet(1, 3) || (obj = this.f175020c) == null) {
                        return;
                    }
                    this.f175020c = null;
                    Subscriber subscriber = this.f175019b;
                    subscriber.onNext(obj);
                    if (get() != 4) {
                        subscriber.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }
}
