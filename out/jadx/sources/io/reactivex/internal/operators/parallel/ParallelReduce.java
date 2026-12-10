package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class ParallelReduce<T, R> extends ParallelFlowable<R> {

    /* JADX INFO: renamed from: a */
    final ParallelFlowable f174517a;

    /* JADX INFO: renamed from: b */
    final Callable f174518b;

    /* JADX INFO: renamed from: c */
    final BiFunction f174519c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class ParallelReduceSubscriber<T, R> extends DeferredScalarSubscriber<T, R> {

        /* JADX INFO: renamed from: g */
        final BiFunction f174520g;

        /* JADX INFO: renamed from: h */
        Object f174521h;

        /* JADX INFO: renamed from: i */
        boolean f174522i;

        ParallelReduceSubscriber(Subscriber subscriber, Object obj, BiFunction biFunction) {
            super(subscriber);
            this.f174521h = obj;
            this.f174520g = biFunction;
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
            if (this.f174522i) {
                return;
            }
            this.f174522i = true;
            Object obj = this.f174521h;
            this.f174521h = null;
            m150408d(obj);
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174522i) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174522i = true;
            this.f174521h = null;
            this.f175019b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f174522i) {
                return;
            }
            try {
                this.f174521h = ObjectHelper.m149532d(this.f174520g.apply(this.f174521h, obj), "The reducer returned a null value");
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
        return this.f174517a.mo150253a();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: b */
    public void mo150254b(Subscriber[] subscriberArr) {
        if (m150517c(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber[] subscriberArr2 = new Subscriber[length];
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    subscriberArr2[i3] = new ParallelReduceSubscriber(subscriberArr[i3], ObjectHelper.m149532d(this.f174518b.call(), "The initialSupplier returned a null value"), this.f174519c);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    m150273d(subscriberArr, th);
                    return;
                }
            }
            this.f174517a.mo150254b(subscriberArr2);
        }
    }

    /* JADX INFO: renamed from: d */
    void m150273d(Subscriber[] subscriberArr, Throwable th) {
        for (Subscriber subscriber : subscriberArr) {
            EmptySubscription.m150412b(th, subscriber);
        }
    }
}
