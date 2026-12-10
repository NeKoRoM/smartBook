package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableSkip<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f172147d;

    /* JADX INFO: loaded from: classes6.dex */
    static final class SkipSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172148b;

        /* JADX INFO: renamed from: c */
        long f172149c;

        /* JADX INFO: renamed from: d */
        Subscription f172150d;

        SkipSubscriber(Subscriber subscriber, long j3) {
            this.f172148b = subscriber;
            this.f172149c = j3;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172150d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172150d, subscription)) {
                long j3 = this.f172149c;
                this.f172150d = subscription;
                this.f172148b.mo149384e(this);
                subscription.request(j3);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172148b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172148b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            long j3 = this.f172149c;
            if (j3 != 0) {
                this.f172149c = j3 - 1;
            } else {
                this.f172148b.onNext(obj);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f172150d.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new SkipSubscriber(subscriber, this.f172147d));
    }
}
