package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowableDelaySubscriptionOther<T, U> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Publisher f171360c;

    /* JADX INFO: renamed from: d */
    final Publisher f171361d;

    /* JADX INFO: loaded from: classes6.dex */
    static final class MainSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171362b;

        /* JADX INFO: renamed from: c */
        final Publisher f171363c;

        /* JADX INFO: renamed from: d */
        final OtherSubscriber f171364d = new OtherSubscriber();

        /* JADX INFO: renamed from: f */
        final AtomicReference f171365f = new AtomicReference();

        /* JADX INFO: loaded from: classes2.dex */
        final class OtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
            OtherSubscriber() {
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            /* JADX INFO: renamed from: e */
            public void mo149384e(Subscription subscription) {
                if (SubscriptionHelper.m150424g(this, subscription)) {
                    subscription.request(Long.MAX_VALUE);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public void onComplete() {
                if (get() != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.m149647a();
                }
            }

            @Override // org.reactivestreams.Subscriber
            public void onError(Throwable th) {
                if (get() != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.f171362b.onError(th);
                } else {
                    RxJavaPlugins.m150538s(th);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public void onNext(Object obj) {
                Subscription subscription = get();
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (subscription != subscriptionHelper) {
                    lazySet(subscriptionHelper);
                    subscription.cancel();
                    MainSubscriber.this.m149647a();
                }
            }
        }

        MainSubscriber(Subscriber subscriber, Publisher publisher) {
            this.f171362b = subscriber;
            this.f171363c = publisher;
        }

        /* JADX INFO: renamed from: a */
        void m149647a() {
            this.f171363c.mo149366f(this);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f171364d);
            SubscriptionHelper.m150419a(this.f171365f);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this.f171365f, this, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171362b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171362b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171362b.onNext(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                SubscriptionHelper.m150420b(this.f171365f, this, j3);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        MainSubscriber mainSubscriber = new MainSubscriber(subscriber, this.f171360c);
        subscriber.mo149384e(mainSubscriber);
        this.f171361d.mo149366f(mainSubscriber.f171364d);
    }
}
