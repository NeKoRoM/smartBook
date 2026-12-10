package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableTakeLast<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final int f172226d;

    /* JADX INFO: loaded from: classes12.dex */
    static final class TakeLastSubscriber<T> extends ArrayDeque<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172227b;

        /* JADX INFO: renamed from: c */
        final int f172228c;

        /* JADX INFO: renamed from: d */
        Subscription f172229d;

        /* JADX INFO: renamed from: f */
        volatile boolean f172230f;

        /* JADX INFO: renamed from: g */
        volatile boolean f172231g;

        /* JADX INFO: renamed from: h */
        final AtomicLong f172232h = new AtomicLong();

        /* JADX INFO: renamed from: i */
        final AtomicInteger f172233i = new AtomicInteger();

        TakeLastSubscriber(Subscriber subscriber, int i3) {
            this.f172227b = subscriber;
            this.f172228c = i3;
        }

        /* JADX INFO: renamed from: b */
        void m149845b() {
            if (this.f172233i.getAndIncrement() == 0) {
                Subscriber subscriber = this.f172227b;
                long jAddAndGet = this.f172232h.get();
                while (!this.f172231g) {
                    if (this.f172230f) {
                        long j3 = 0;
                        while (j3 != jAddAndGet) {
                            if (this.f172231g) {
                                return;
                            }
                            T tPoll = poll();
                            if (tPoll == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onNext(tPoll);
                                j3++;
                            }
                        }
                        if (j3 != 0 && jAddAndGet != Long.MAX_VALUE) {
                            jAddAndGet = this.f172232h.addAndGet(-j3);
                        }
                    }
                    if (this.f172233i.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172231g = true;
            this.f172229d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172229d, subscription)) {
                this.f172229d = subscription;
                this.f172227b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172230f = true;
            m149845b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172227b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172228c == size()) {
                poll();
            }
            offer(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172232h, j3);
                m149845b();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new TakeLastSubscriber(subscriber, this.f172226d));
    }
}
