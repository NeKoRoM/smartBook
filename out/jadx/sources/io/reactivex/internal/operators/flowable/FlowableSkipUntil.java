package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableSkipUntil<T, U> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Publisher f172171d;

    /* JADX INFO: loaded from: classes9.dex */
    static final class SkipUntilMainSubscriber<T> extends AtomicInteger implements ConditionalSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172172b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f172173c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final AtomicLong f172174d = new AtomicLong();

        /* JADX INFO: renamed from: f */
        final OtherSubscriber f172175f = new OtherSubscriber();

        /* JADX INFO: renamed from: g */
        final AtomicThrowable f172176g = new AtomicThrowable();

        /* JADX INFO: renamed from: h */
        volatile boolean f172177h;

        /* JADX INFO: loaded from: classes10.dex */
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
                SkipUntilMainSubscriber.this.f172177h = true;
            }

            @Override // org.reactivestreams.Subscriber
            public void onError(Throwable th) {
                SubscriptionHelper.m150419a(SkipUntilMainSubscriber.this.f172173c);
                SkipUntilMainSubscriber skipUntilMainSubscriber = SkipUntilMainSubscriber.this;
                HalfSerializer.m150463d(skipUntilMainSubscriber.f172172b, th, skipUntilMainSubscriber, skipUntilMainSubscriber.f172176g);
            }

            @Override // org.reactivestreams.Subscriber
            public void onNext(Object obj) {
                SkipUntilMainSubscriber.this.f172177h = true;
                get().cancel();
            }
        }

        SkipUntilMainSubscriber(Subscriber subscriber) {
            this.f172172b = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f172173c);
            SubscriptionHelper.m150419a(this.f172175f);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this.f172173c, this.f172174d, subscription);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            if (!this.f172177h) {
                return false;
            }
            HalfSerializer.m150465f(this.f172172b, obj, this, this.f172176g);
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            SubscriptionHelper.m150419a(this.f172175f);
            HalfSerializer.m150461b(this.f172172b, this, this.f172176g);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            SubscriptionHelper.m150419a(this.f172175f);
            HalfSerializer.m150463d(this.f172172b, th, this, this.f172176g);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (mo149534n(obj)) {
                return;
            }
            ((Subscription) this.f172173c.get()).request(1L);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this.f172173c, this.f172174d, j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        SkipUntilMainSubscriber skipUntilMainSubscriber = new SkipUntilMainSubscriber(subscriber);
        subscriber.mo149384e(skipUntilMainSubscriber);
        this.f172171d.mo149366f(skipUntilMainSubscriber.f172175f);
        this.f171006c.m149379v(skipUntilMainSubscriber);
    }
}
