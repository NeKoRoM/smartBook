package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes6.dex */
public final class FlowableSingle<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Object f172129d;

    /* JADX INFO: renamed from: f */
    final boolean f172130f;

    /* JADX INFO: loaded from: classes11.dex */
    static final class SingleElementSubscriber<T> extends DeferredScalarSubscription<T> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: d */
        final Object f172131d;

        /* JADX INFO: renamed from: f */
        final boolean f172132f;

        /* JADX INFO: renamed from: g */
        Subscription f172133g;

        /* JADX INFO: renamed from: h */
        boolean f172134h;

        SingleElementSubscriber(Subscriber subscriber, Object obj, boolean z2) {
            super(subscriber);
            this.f172131d = obj;
            this.f172132f = z2;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f172133g.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172133g, subscription)) {
                this.f172133g = subscription;
                this.f175019b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172134h) {
                return;
            }
            this.f172134h = true;
            Object obj = this.f175020c;
            this.f175020c = null;
            if (obj == null) {
                obj = this.f172131d;
            }
            if (obj != null) {
                m150408d(obj);
            } else if (this.f172132f) {
                this.f175019b.onError(new NoSuchElementException());
            } else {
                this.f175019b.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172134h) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172134h = true;
                this.f175019b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172134h) {
                return;
            }
            if (this.f175020c == null) {
                this.f175020c = obj;
                return;
            }
            this.f172134h = true;
            this.f172133g.cancel();
            this.f175019b.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new SingleElementSubscriber(subscriber, this.f172129d, this.f172130f));
    }
}
