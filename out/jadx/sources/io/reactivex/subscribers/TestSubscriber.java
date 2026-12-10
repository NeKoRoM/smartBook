package io.reactivex.subscribers;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.observers.BaseTestConsumer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes12.dex */
public class TestSubscriber<T> extends BaseTestConsumer<T, TestSubscriber<T>> implements FlowableSubscriber<T>, Subscription, Disposable {

    /* JADX INFO: renamed from: k */
    private final Subscriber f175366k;

    /* JADX INFO: renamed from: l */
    private volatile boolean f175367l;

    /* JADX INFO: renamed from: m */
    private final AtomicReference f175368m;

    /* JADX INFO: renamed from: n */
    private final AtomicLong f175369n;

    /* JADX INFO: renamed from: o */
    private QueueSubscription f175370o;

    /* JADX INFO: loaded from: classes9.dex */
    enum EmptySubscriber implements FlowableSubscriber<Object> {
        INSTANCE;

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m150649b() {
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        if (this.f175367l) {
            return;
        }
        this.f175367l = true;
        SubscriptionHelper.m150419a(this.f175368m);
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return this.f175367l;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        cancel();
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        this.f175075g = Thread.currentThread();
        if (subscription == null) {
            this.f175073d.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!AbstractC0565k.m3758a(this.f175368m, null, subscription)) {
            subscription.cancel();
            if (this.f175368m.get() != SubscriptionHelper.CANCELLED) {
                this.f175073d.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + subscription));
                return;
            }
            return;
        }
        int i3 = this.f175077i;
        if (i3 != 0 && (subscription instanceof QueueSubscription)) {
            QueueSubscription queueSubscription = (QueueSubscription) subscription;
            this.f175370o = queueSubscription;
            int iMo149502j = queueSubscription.mo149502j(i3);
            this.f175078j = iMo149502j;
            if (iMo149502j == 1) {
                this.f175076h = true;
                this.f175075g = Thread.currentThread();
                while (true) {
                    try {
                        Object objPoll = this.f175370o.poll();
                        if (objPoll == null) {
                            this.f175074f++;
                            return;
                        }
                        this.f175072c.add(objPoll);
                    } catch (Throwable th) {
                        this.f175073d.add(th);
                        return;
                    }
                }
            }
        }
        this.f175366k.mo149384e(subscription);
        long andSet = this.f175369n.getAndSet(0L);
        if (andSet != 0) {
            subscription.request(andSet);
        }
        m150649b();
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (!this.f175076h) {
            this.f175076h = true;
            if (this.f175368m.get() == null) {
                this.f175073d.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f175075g = Thread.currentThread();
            this.f175074f++;
            this.f175366k.onComplete();
        } finally {
            this.f175071b.countDown();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (!this.f175076h) {
            this.f175076h = true;
            if (this.f175368m.get() == null) {
                this.f175073d.add(new NullPointerException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f175075g = Thread.currentThread();
            this.f175073d.add(th);
            if (th == null) {
                this.f175073d.add(new IllegalStateException("onError received a null Throwable"));
            }
            this.f175366k.onError(th);
        } finally {
            this.f175071b.countDown();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        if (!this.f175076h) {
            this.f175076h = true;
            if (this.f175368m.get() == null) {
                this.f175073d.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f175075g = Thread.currentThread();
        if (this.f175078j != 2) {
            this.f175072c.add(obj);
            if (obj == null) {
                this.f175073d.add(new NullPointerException("onNext received a null value"));
            }
            this.f175366k.onNext(obj);
            return;
        }
        while (true) {
            try {
                Object objPoll = this.f175370o.poll();
                if (objPoll == null) {
                    return;
                } else {
                    this.f175072c.add(objPoll);
                }
            } catch (Throwable th) {
                this.f175073d.add(th);
                this.f175370o.cancel();
                return;
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j3) {
        SubscriptionHelper.m150420b(this.f175368m, this.f175369n, j3);
    }
}
