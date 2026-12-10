package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableCollect<T, U> extends AbstractFlowableWithUpstream<T, U> {

    /* JADX INFO: renamed from: d */
    final Callable f171189d;

    /* JADX INFO: renamed from: f */
    final BiConsumer f171190f;

    /* JADX INFO: loaded from: classes3.dex */
    static final class CollectSubscriber<T, U> extends DeferredScalarSubscription<U> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: d */
        final BiConsumer f171191d;

        /* JADX INFO: renamed from: f */
        final Object f171192f;

        /* JADX INFO: renamed from: g */
        Subscription f171193g;

        /* JADX INFO: renamed from: h */
        boolean f171194h;

        CollectSubscriber(Subscriber subscriber, Object obj, BiConsumer biConsumer) {
            super(subscriber);
            this.f171191d = biConsumer;
            this.f171192f = obj;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f171193g.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171193g, subscription)) {
                this.f171193g = subscription;
                this.f175019b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171194h) {
                return;
            }
            this.f171194h = true;
            m150408d(this.f171192f);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171194h) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171194h = true;
                this.f175019b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171194h) {
                return;
            }
            try {
                this.f171191d.accept(this.f171192f, obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171193g.cancel();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        try {
            this.f171006c.m149379v(new CollectSubscriber(subscriber, ObjectHelper.m149532d(this.f171189d.call(), "The initial value supplied is null"), this.f171190f));
        } catch (Throwable th) {
            EmptySubscription.m150412b(th, subscriber);
        }
    }
}
