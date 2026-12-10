package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class ParallelCollect<T, C> extends ParallelFlowable<C> {

    /* JADX INFO: renamed from: a */
    final ParallelFlowable f174399a;

    /* JADX INFO: renamed from: b */
    final Callable f174400b;

    /* JADX INFO: renamed from: c */
    final BiConsumer f174401c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class ParallelCollectSubscriber<T, C> extends DeferredScalarSubscriber<T, C> {

        /* JADX INFO: renamed from: g */
        final BiConsumer f174402g;

        /* JADX INFO: renamed from: h */
        Object f174403h;

        /* JADX INFO: renamed from: i */
        boolean f174404i;

        ParallelCollectSubscriber(Subscriber subscriber, Object obj, BiConsumer biConsumer) {
            super(subscriber);
            this.f174403h = obj;
            this.f174402g = biConsumer;
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f174978d.cancel();
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174978d, subscription)) {
                this.f174978d = subscription;
                this.f175019b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174404i) {
                return;
            }
            this.f174404i = true;
            Object obj = this.f174403h;
            this.f174403h = null;
            m150408d(obj);
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174404i) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174404i = true;
            this.f174403h = null;
            this.f175019b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f174404i) {
                return;
            }
            try {
                this.f174402g.accept(this.f174403h, obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                cancel();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174399a.mo150253a();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: b */
    public void mo150254b(Subscriber[] subscriberArr) {
        if (m150517c(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber[] subscriberArr2 = new Subscriber[length];
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    subscriberArr2[i3] = new ParallelCollectSubscriber(subscriberArr[i3], ObjectHelper.m149532d(this.f174400b.call(), "The initialSupplier returned a null value"), this.f174401c);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    m150255d(subscriberArr, th);
                    return;
                }
            }
            this.f174399a.mo150254b(subscriberArr2);
        }
    }

    /* JADX INFO: renamed from: d */
    void m150255d(Subscriber[] subscriberArr, Throwable th) {
        for (Subscriber subscriber : subscriberArr) {
            EmptySubscription.m150412b(th, subscriber);
        }
    }
}
