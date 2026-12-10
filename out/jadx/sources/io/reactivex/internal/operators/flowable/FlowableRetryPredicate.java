package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableRetryPredicate<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Predicate f172046d;

    /* JADX INFO: renamed from: f */
    final long f172047f;

    /* JADX INFO: loaded from: classes9.dex */
    static final class RetrySubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f172048b;

        /* JADX INFO: renamed from: c */
        final SubscriptionArbiter f172049c;

        /* JADX INFO: renamed from: d */
        final Publisher f172050d;

        /* JADX INFO: renamed from: f */
        final Predicate f172051f;

        /* JADX INFO: renamed from: g */
        long f172052g;

        /* JADX INFO: renamed from: h */
        long f172053h;

        RetrySubscriber(Subscriber subscriber, long j3, Predicate predicate, SubscriptionArbiter subscriptionArbiter, Publisher publisher) {
            this.f172048b = subscriber;
            this.f172049c = subscriptionArbiter;
            this.f172050d = publisher;
            this.f172051f = predicate;
            this.f172052g = j3;
        }

        /* JADX INFO: renamed from: a */
        void m149817a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f172049c.m150415f()) {
                    long j3 = this.f172053h;
                    if (j3 != 0) {
                        this.f172053h = 0L;
                        this.f172049c.m150417i(j3);
                    }
                    this.f172050d.mo149366f(this);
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
            this.f172049c.m150418j(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172048b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            long j3 = this.f172052g;
            if (j3 != Long.MAX_VALUE) {
                this.f172052g = j3 - 1;
            }
            if (j3 == 0) {
                this.f172048b.onError(th);
                return;
            }
            try {
                if (this.f172051f.test(th)) {
                    m149817a();
                } else {
                    this.f172048b.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f172048b.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172053h++;
            this.f172048b.onNext(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.mo149384e(subscriptionArbiter);
        new RetrySubscriber(subscriber, this.f172047f, this.f172046d, subscriptionArbiter, this.f171006c).m149817a();
    }
}
