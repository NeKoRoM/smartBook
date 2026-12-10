package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowableLimit<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f171737d;

    /* JADX INFO: loaded from: classes8.dex */
    static final class LimitSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171738b;

        /* JADX INFO: renamed from: c */
        long f171739c;

        /* JADX INFO: renamed from: d */
        Subscription f171740d;

        LimitSubscriber(Subscriber subscriber, long j3) {
            this.f171738b = subscriber;
            this.f171739c = j3;
            lazySet(j3);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171740d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171740d, subscription)) {
                if (this.f171739c == 0) {
                    subscription.cancel();
                    EmptySubscription.m150411a(this.f171738b);
                } else {
                    this.f171740d = subscription;
                    this.f171738b.mo149384e(this);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171739c > 0) {
                this.f171739c = 0L;
                this.f171738b.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171739c <= 0) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171739c = 0L;
                this.f171738b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            long j3 = this.f171739c;
            if (j3 > 0) {
                long j4 = j3 - 1;
                this.f171739c = j4;
                this.f171738b.onNext(obj);
                if (j4 == 0) {
                    this.f171740d.cancel();
                    this.f171738b.onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            long j4;
            long j5;
            if (SubscriptionHelper.m150426j(j3)) {
                do {
                    j4 = get();
                    if (j4 == 0) {
                        return;
                    } else {
                        j5 = j4 <= j3 ? j4 : j3;
                    }
                } while (!compareAndSet(j4, j4 - j5));
                this.f171740d.request(j5);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new LimitSubscriber(subscriber, this.f171737d));
    }
}
