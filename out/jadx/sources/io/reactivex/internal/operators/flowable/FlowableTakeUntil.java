package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableTakeUntil<T, U> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Publisher f172255d;

    /* JADX INFO: loaded from: classes9.dex */
    static final class TakeUntilMainSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172256b;

        /* JADX INFO: renamed from: c */
        final AtomicLong f172257c = new AtomicLong();

        /* JADX INFO: renamed from: d */
        final AtomicReference f172258d = new AtomicReference();

        /* JADX INFO: renamed from: g */
        final OtherSubscriber f172260g = new OtherSubscriber();

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f172259f = new AtomicThrowable();

        /* JADX INFO: loaded from: classes7.dex */
        final class OtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
            OtherSubscriber() {
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            /* JADX INFO: renamed from: e */
            public void mo149384e(Subscription subscription) {
                SubscriptionHelper.m150425i(this, subscription, Long.MAX_VALUE);
            }

            @Override // org.reactivestreams.Subscriber
            public void onComplete() {
                SubscriptionHelper.m150419a(TakeUntilMainSubscriber.this.f172258d);
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                HalfSerializer.m150461b(takeUntilMainSubscriber.f172256b, takeUntilMainSubscriber, takeUntilMainSubscriber.f172259f);
            }

            @Override // org.reactivestreams.Subscriber
            public void onError(Throwable th) {
                SubscriptionHelper.m150419a(TakeUntilMainSubscriber.this.f172258d);
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                HalfSerializer.m150463d(takeUntilMainSubscriber.f172256b, th, takeUntilMainSubscriber, takeUntilMainSubscriber.f172259f);
            }

            @Override // org.reactivestreams.Subscriber
            public void onNext(Object obj) {
                SubscriptionHelper.m150419a(this);
                onComplete();
            }
        }

        TakeUntilMainSubscriber(Subscriber subscriber) {
            this.f172256b = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f172258d);
            SubscriptionHelper.m150419a(this.f172260g);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this.f172258d, this.f172257c, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            SubscriptionHelper.m150419a(this.f172260g);
            HalfSerializer.m150461b(this.f172256b, this, this.f172259f);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            SubscriptionHelper.m150419a(this.f172260g);
            HalfSerializer.m150463d(this.f172256b, th, this, this.f172259f);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            HalfSerializer.m150465f(this.f172256b, obj, this, this.f172259f);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this.f172258d, this.f172257c, j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        TakeUntilMainSubscriber takeUntilMainSubscriber = new TakeUntilMainSubscriber(subscriber);
        subscriber.mo149384e(takeUntilMainSubscriber);
        this.f172255d.mo149366f(takeUntilMainSubscriber.f172260g);
        this.f171006c.m149379v(takeUntilMainSubscriber);
    }
}
