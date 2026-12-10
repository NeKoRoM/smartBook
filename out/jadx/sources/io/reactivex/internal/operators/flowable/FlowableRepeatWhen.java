package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.FlowableProcessor;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public final class FlowableRepeatWhen<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Function f171986d;

    /* JADX INFO: loaded from: classes13.dex */
    static final class RepeatWhenSubscriber<T> extends WhenSourceSubscriber<T, Object> {
        RepeatWhenSubscriber(Subscriber subscriber, FlowableProcessor flowableProcessor, Subscription subscription) {
            super(subscriber, flowableProcessor, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            m149789k(0);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171993m.cancel();
            this.f171991k.onError(th);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class WhenReceiver<T, U> extends AtomicInteger implements FlowableSubscriber<Object>, Subscription {

        /* JADX INFO: renamed from: b */
        final Publisher f171987b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f171988c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final AtomicLong f171989d = new AtomicLong();

        /* JADX INFO: renamed from: f */
        WhenSourceSubscriber f171990f;

        WhenReceiver(Publisher publisher) {
            this.f171987b = publisher;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f171988c);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this.f171988c, this.f171989d, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171990f.cancel();
            this.f171990f.f171991k.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171990f.cancel();
            this.f171990f.f171991k.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (getAndIncrement() == 0) {
                while (this.f171988c.get() != SubscriptionHelper.CANCELLED) {
                    this.f171987b.mo149366f(this.f171990f);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this.f171988c, this.f171989d, j3);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static abstract class WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: k */
        protected final Subscriber f171991k;

        /* JADX INFO: renamed from: l */
        protected final FlowableProcessor f171992l;

        /* JADX INFO: renamed from: m */
        protected final Subscription f171993m;

        /* JADX INFO: renamed from: n */
        private long f171994n;

        WhenSourceSubscriber(Subscriber subscriber, FlowableProcessor flowableProcessor, Subscription subscription) {
            super(false);
            this.f171991k = subscriber;
            this.f171992l = flowableProcessor;
            this.f171993m = subscription;
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.f171993m.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public final void mo149384e(Subscription subscription) {
            m150418j(subscription);
        }

        /* JADX INFO: renamed from: k */
        protected final void m149789k(Object obj) {
            m150418j(EmptySubscription.INSTANCE);
            long j3 = this.f171994n;
            if (j3 != 0) {
                this.f171994n = 0L;
                m150417i(j3);
            }
            this.f171993m.request(1L);
            this.f171992l.onNext(obj);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            this.f171994n++;
            this.f171991k.onNext(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        FlowableProcessor flowableProcessorM150555z = UnicastProcessor.m150581C(8).m150555z();
        try {
            Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171986d.apply(flowableProcessorM150555z), "handler returned a null Publisher");
            WhenReceiver whenReceiver = new WhenReceiver(this.f171006c);
            RepeatWhenSubscriber repeatWhenSubscriber = new RepeatWhenSubscriber(serializedSubscriber, flowableProcessorM150555z, whenReceiver);
            whenReceiver.f171990f = repeatWhenSubscriber;
            subscriber.mo149384e(repeatWhenSubscriber);
            publisher.mo149366f(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptySubscription.m150412b(th, subscriber);
        }
    }
}
