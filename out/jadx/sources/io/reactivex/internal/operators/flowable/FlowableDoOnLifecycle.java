package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.LongConsumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes9.dex */
public final class FlowableDoOnLifecycle<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    private final Consumer f171414d;

    /* JADX INFO: renamed from: f */
    private final LongConsumer f171415f;

    /* JADX INFO: renamed from: g */
    private final Action f171416g;

    /* JADX INFO: loaded from: classes10.dex */
    static final class SubscriptionLambdaSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171417b;

        /* JADX INFO: renamed from: c */
        final Consumer f171418c;

        /* JADX INFO: renamed from: d */
        final LongConsumer f171419d;

        /* JADX INFO: renamed from: f */
        final Action f171420f;

        /* JADX INFO: renamed from: g */
        Subscription f171421g;

        SubscriptionLambdaSubscriber(Subscriber subscriber, Consumer consumer, LongConsumer longConsumer, Action action) {
            this.f171417b = subscriber;
            this.f171418c = consumer;
            this.f171420f = action;
            this.f171419d = longConsumer;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Subscription subscription = this.f171421g;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                this.f171421g = subscriptionHelper;
                try {
                    this.f171420f.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
                subscription.cancel();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            try {
                this.f171418c.accept(subscription);
                if (SubscriptionHelper.m150427k(this.f171421g, subscription)) {
                    this.f171421g = subscription;
                    this.f171417b.mo149384e(this);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                subscription.cancel();
                this.f171421g = SubscriptionHelper.CANCELLED;
                EmptySubscription.m150412b(th, this.f171417b);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171421g != SubscriptionHelper.CANCELLED) {
                this.f171417b.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171421g != SubscriptionHelper.CANCELLED) {
                this.f171417b.onError(th);
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171417b.onNext(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            try {
                this.f171419d.mo149485a(j3);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
            this.f171421g.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new SubscriptionLambdaSubscriber(subscriber, this.f171414d, this.f171415f, this.f171416g));
    }
}
