package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableHide<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: loaded from: classes11.dex */
    static final class HideSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171651b;

        /* JADX INFO: renamed from: c */
        Subscription f171652c;

        HideSubscriber(Subscriber subscriber) {
            this.f171651b = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171652c.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171652c, subscription)) {
                this.f171652c = subscription;
                this.f171651b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171651b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171651b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171651b.onNext(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f171652c.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new HideSubscriber(subscriber));
    }
}
