package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableSkipLast<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final int f172151d;

    /* JADX INFO: loaded from: classes12.dex */
    static final class SkipLastSubscriber<T> extends ArrayDeque<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172152b;

        /* JADX INFO: renamed from: c */
        final int f172153c;

        /* JADX INFO: renamed from: d */
        Subscription f172154d;

        SkipLastSubscriber(Subscriber subscriber, int i3) {
            super(i3);
            this.f172152b = subscriber;
            this.f172153c = i3;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172154d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172154d, subscription)) {
                this.f172154d = subscription;
                this.f172152b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172152b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172152b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172153c == size()) {
                this.f172152b.onNext(poll());
            } else {
                this.f172154d.request(1L);
            }
            offer(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f172154d.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new SkipLastSubscriber(subscriber, this.f172151d));
    }
}
