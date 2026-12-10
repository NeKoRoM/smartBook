package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableAny<T> extends AbstractFlowableWithUpstream<T, Boolean> {

    /* JADX INFO: renamed from: d */
    final Predicate f171056d;

    /* JADX INFO: loaded from: classes13.dex */
    static final class AnySubscriber<T> extends DeferredScalarSubscription<Boolean> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: d */
        final Predicate f171057d;

        /* JADX INFO: renamed from: f */
        Subscription f171058f;

        /* JADX INFO: renamed from: g */
        boolean f171059g;

        AnySubscriber(Subscriber subscriber, Predicate predicate) {
            super(subscriber);
            this.f171057d = predicate;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f171058f.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171058f, subscription)) {
                this.f171058f = subscription;
                this.f175019b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171059g) {
                return;
            }
            this.f171059g = true;
            m150408d(Boolean.FALSE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171059g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171059g = true;
                this.f175019b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171059g) {
                return;
            }
            try {
                if (this.f171057d.test(obj)) {
                    this.f171059g = true;
                    this.f171058f.cancel();
                    m150408d(Boolean.TRUE);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171058f.cancel();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new AnySubscriber(subscriber, this.f171056d));
    }
}
