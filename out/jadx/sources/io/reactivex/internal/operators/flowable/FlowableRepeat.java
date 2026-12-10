package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableRepeat<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f171974d;

    /* JADX INFO: loaded from: classes9.dex */
    static final class RepeatSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f171975b;

        /* JADX INFO: renamed from: c */
        final SubscriptionArbiter f171976c;

        /* JADX INFO: renamed from: d */
        final Publisher f171977d;

        /* JADX INFO: renamed from: f */
        long f171978f;

        /* JADX INFO: renamed from: g */
        long f171979g;

        RepeatSubscriber(Subscriber subscriber, long j3, SubscriptionArbiter subscriptionArbiter, Publisher publisher) {
            this.f171975b = subscriber;
            this.f171976c = subscriptionArbiter;
            this.f171977d = publisher;
            this.f171978f = j3;
        }

        /* JADX INFO: renamed from: a */
        void m149787a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f171976c.m150415f()) {
                    long j3 = this.f171979g;
                    if (j3 != 0) {
                        this.f171979g = 0L;
                        this.f171976c.m150417i(j3);
                    }
                    this.f171977d.mo149366f(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            this.f171976c.m150418j(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            long j3 = this.f171978f;
            if (j3 != Long.MAX_VALUE) {
                this.f171978f = j3 - 1;
            }
            if (j3 != 0) {
                m149787a();
            } else {
                this.f171975b.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171975b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171979g++;
            this.f171975b.onNext(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.mo149384e(subscriptionArbiter);
        long j3 = this.f171974d;
        new RepeatSubscriber(subscriber, j3 != Long.MAX_VALUE ? j3 - 1 : Long.MAX_VALUE, subscriptionArbiter, this.f171006c).m149787a();
    }
}
