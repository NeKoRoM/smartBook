package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableTake<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f172220d;

    /* JADX INFO: loaded from: classes10.dex */
    static final class TakeSubscriber<T> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172221b;

        /* JADX INFO: renamed from: c */
        final long f172222c;

        /* JADX INFO: renamed from: d */
        boolean f172223d;

        /* JADX INFO: renamed from: f */
        Subscription f172224f;

        /* JADX INFO: renamed from: g */
        long f172225g;

        TakeSubscriber(Subscriber subscriber, long j3) {
            this.f172221b = subscriber;
            this.f172222c = j3;
            this.f172225g = j3;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172224f.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172224f, subscription)) {
                this.f172224f = subscription;
                if (this.f172222c != 0) {
                    this.f172221b.mo149384e(this);
                    return;
                }
                subscription.cancel();
                this.f172223d = true;
                EmptySubscription.m150411a(this.f172221b);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172223d) {
                return;
            }
            this.f172223d = true;
            this.f172221b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172223d) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172223d = true;
            this.f172224f.cancel();
            this.f172221b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172223d) {
                return;
            }
            long j3 = this.f172225g;
            long j4 = j3 - 1;
            this.f172225g = j4;
            if (j3 > 0) {
                boolean z2 = j4 == 0;
                this.f172221b.onNext(obj);
                if (z2) {
                    this.f172224f.cancel();
                    onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                if (get() || !compareAndSet(false, true) || j3 < this.f172222c) {
                    this.f172224f.request(j3);
                } else {
                    this.f172224f.request(Long.MAX_VALUE);
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new TakeSubscriber(subscriber, this.f172220d));
    }
}
