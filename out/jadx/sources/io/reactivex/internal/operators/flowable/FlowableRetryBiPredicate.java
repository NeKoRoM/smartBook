package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public final class FlowableRetryBiPredicate<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final BiPredicate f172039d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class RetryBiSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f172040b;

        /* JADX INFO: renamed from: c */
        final SubscriptionArbiter f172041c;

        /* JADX INFO: renamed from: d */
        final Publisher f172042d;

        /* JADX INFO: renamed from: f */
        final BiPredicate f172043f;

        /* JADX INFO: renamed from: g */
        int f172044g;

        /* JADX INFO: renamed from: h */
        long f172045h;

        RetryBiSubscriber(Subscriber subscriber, BiPredicate biPredicate, SubscriptionArbiter subscriptionArbiter, Publisher publisher) {
            this.f172040b = subscriber;
            this.f172041c = subscriptionArbiter;
            this.f172042d = publisher;
            this.f172043f = biPredicate;
        }

        /* JADX INFO: renamed from: a */
        void m149816a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f172041c.m150415f()) {
                    long j3 = this.f172045h;
                    if (j3 != 0) {
                        this.f172045h = 0L;
                        this.f172041c.m150417i(j3);
                    }
                    this.f172042d.mo149366f(this);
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
            this.f172041c.m150418j(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172040b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            try {
                BiPredicate biPredicate = this.f172043f;
                int i3 = this.f172044g + 1;
                this.f172044g = i3;
                if (biPredicate.mo149476a(Integer.valueOf(i3), th)) {
                    m149816a();
                } else {
                    this.f172040b.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f172040b.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172045h++;
            this.f172040b.onNext(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.mo149384e(subscriptionArbiter);
        new RetryBiSubscriber(subscriber, this.f172039d, subscriptionArbiter, this.f171006c).m149816a();
    }
}
