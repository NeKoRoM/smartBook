package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableElementAt<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f171422d;

    /* JADX INFO: renamed from: f */
    final Object f171423f;

    /* JADX INFO: renamed from: g */
    final boolean f171424g;

    /* JADX INFO: loaded from: classes13.dex */
    static final class ElementAtSubscriber<T> extends DeferredScalarSubscription<T> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: d */
        final long f171425d;

        /* JADX INFO: renamed from: f */
        final Object f171426f;

        /* JADX INFO: renamed from: g */
        final boolean f171427g;

        /* JADX INFO: renamed from: h */
        Subscription f171428h;

        /* JADX INFO: renamed from: i */
        long f171429i;

        /* JADX INFO: renamed from: j */
        boolean f171430j;

        ElementAtSubscriber(Subscriber subscriber, long j3, Object obj, boolean z2) {
            super(subscriber);
            this.f171425d = j3;
            this.f171426f = obj;
            this.f171427g = z2;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f171428h.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171428h, subscription)) {
                this.f171428h = subscription;
                this.f175019b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171430j) {
                return;
            }
            this.f171430j = true;
            Object obj = this.f171426f;
            if (obj != null) {
                m150408d(obj);
            } else if (this.f171427g) {
                this.f175019b.onError(new NoSuchElementException());
            } else {
                this.f175019b.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171430j) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171430j = true;
                this.f175019b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171430j) {
                return;
            }
            long j3 = this.f171429i;
            if (j3 != this.f171425d) {
                this.f171429i = j3 + 1;
                return;
            }
            this.f171430j = true;
            this.f171428h.cancel();
            m150408d(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new ElementAtSubscriber(subscriber, this.f171422d, this.f171423f, this.f171424g));
    }
}
