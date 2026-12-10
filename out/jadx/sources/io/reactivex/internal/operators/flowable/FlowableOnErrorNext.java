package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableOnErrorNext<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Function f171856d;

    /* JADX INFO: renamed from: f */
    final boolean f171857f;

    /* JADX INFO: loaded from: classes14.dex */
    static final class OnErrorNextSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: k */
        final Subscriber f171858k;

        /* JADX INFO: renamed from: l */
        final Function f171859l;

        /* JADX INFO: renamed from: m */
        final boolean f171860m;

        /* JADX INFO: renamed from: n */
        boolean f171861n;

        /* JADX INFO: renamed from: o */
        boolean f171862o;

        /* JADX INFO: renamed from: p */
        long f171863p;

        OnErrorNextSubscriber(Subscriber subscriber, Function function, boolean z2) {
            super(false);
            this.f171858k = subscriber;
            this.f171859l = function;
            this.f171860m = z2;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            m150418j(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171862o) {
                return;
            }
            this.f171862o = true;
            this.f171861n = true;
            this.f171858k.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171861n) {
                if (this.f171862o) {
                    RxJavaPlugins.m150538s(th);
                    return;
                } else {
                    this.f171858k.onError(th);
                    return;
                }
            }
            this.f171861n = true;
            if (this.f171860m && !(th instanceof Exception)) {
                this.f171858k.onError(th);
                return;
            }
            try {
                Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171859l.apply(th), "The nextSupplier returned a null Publisher");
                long j3 = this.f171863p;
                if (j3 != 0) {
                    m150417i(j3);
                }
                publisher.mo149366f(this);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f171858k.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171862o) {
                return;
            }
            if (!this.f171861n) {
                this.f171863p++;
            }
            this.f171858k.onNext(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        OnErrorNextSubscriber onErrorNextSubscriber = new OnErrorNextSubscriber(subscriber, this.f171856d, this.f171857f);
        subscriber.mo149384e(onErrorNextSubscriber);
        this.f171006c.m149379v(onErrorNextSubscriber);
    }
}
