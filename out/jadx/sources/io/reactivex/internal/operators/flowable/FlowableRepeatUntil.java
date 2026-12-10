package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableRepeatUntil<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final BooleanSupplier f171980d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class RepeatSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f171981b;

        /* JADX INFO: renamed from: c */
        final SubscriptionArbiter f171982c;

        /* JADX INFO: renamed from: d */
        final Publisher f171983d;

        /* JADX INFO: renamed from: f */
        final BooleanSupplier f171984f;

        /* JADX INFO: renamed from: g */
        long f171985g;

        RepeatSubscriber(Subscriber subscriber, BooleanSupplier booleanSupplier, SubscriptionArbiter subscriptionArbiter, Publisher publisher) {
            this.f171981b = subscriber;
            this.f171982c = subscriptionArbiter;
            this.f171983d = publisher;
            this.f171984f = booleanSupplier;
        }

        /* JADX INFO: renamed from: a */
        void m149788a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f171982c.m150415f()) {
                    long j3 = this.f171985g;
                    if (j3 != 0) {
                        this.f171985g = 0L;
                        this.f171982c.m150417i(j3);
                    }
                    this.f171983d.mo149366f(this);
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
            this.f171982c.m150418j(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            try {
                if (this.f171984f.mo149477a()) {
                    this.f171981b.onComplete();
                } else {
                    m149788a();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171981b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171981b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171985g++;
            this.f171981b.onNext(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.mo149384e(subscriptionArbiter);
        new RepeatSubscriber(subscriber, this.f171980d, subscriptionArbiter, this.f171006c).m149788a();
    }
}
