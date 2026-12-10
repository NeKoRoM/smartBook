package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableWithLatestFrom<T, U, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final BiFunction f172507d;

    /* JADX INFO: renamed from: f */
    final Publisher f172508f;

    /* JADX INFO: loaded from: classes10.dex */
    final class FlowableWithLatestSubscriber implements FlowableSubscriber<U> {

        /* JADX INFO: renamed from: b */
        private final WithLatestFromSubscriber f172509b;

        FlowableWithLatestSubscriber(WithLatestFromSubscriber withLatestFromSubscriber) {
            this.f172509b = withLatestFromSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (this.f172509b.m149881b(subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172509b.m149880a(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172509b.lazySet(obj);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements ConditionalSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172511b;

        /* JADX INFO: renamed from: c */
        final BiFunction f172512c;

        /* JADX INFO: renamed from: d */
        final AtomicReference f172513d = new AtomicReference();

        /* JADX INFO: renamed from: f */
        final AtomicLong f172514f = new AtomicLong();

        /* JADX INFO: renamed from: g */
        final AtomicReference f172515g = new AtomicReference();

        WithLatestFromSubscriber(Subscriber subscriber, BiFunction biFunction) {
            this.f172511b = subscriber;
            this.f172512c = biFunction;
        }

        /* JADX INFO: renamed from: a */
        public void m149880a(Throwable th) {
            SubscriptionHelper.m150419a(this.f172513d);
            this.f172511b.onError(th);
        }

        /* JADX INFO: renamed from: b */
        public boolean m149881b(Subscription subscription) {
            return SubscriptionHelper.m150424g(this.f172515g, subscription);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f172513d);
            SubscriptionHelper.m150419a(this.f172515g);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this.f172513d, this.f172514f, subscription);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            U u2 = get();
            if (u2 != null) {
                try {
                    this.f172511b.onNext(ObjectHelper.m149532d(this.f172512c.apply(obj, u2), "The combiner returned a null value"));
                    return true;
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    cancel();
                    this.f172511b.onError(th);
                }
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            SubscriptionHelper.m150419a(this.f172515g);
            this.f172511b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            SubscriptionHelper.m150419a(this.f172515g);
            this.f172511b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (mo149534n(obj)) {
                return;
            }
            ((Subscription) this.f172513d.get()).request(1L);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this.f172513d, this.f172514f, j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(serializedSubscriber, this.f172507d);
        serializedSubscriber.mo149384e(withLatestFromSubscriber);
        this.f172508f.mo149366f(new FlowableWithLatestSubscriber(withLatestFromSubscriber));
        this.f171006c.m149379v(withLatestFromSubscriber);
    }
}
