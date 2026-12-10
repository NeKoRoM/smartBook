package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableScan<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final BiFunction f172080d;

    /* JADX INFO: loaded from: classes9.dex */
    static final class ScanSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172081b;

        /* JADX INFO: renamed from: c */
        final BiFunction f172082c;

        /* JADX INFO: renamed from: d */
        Subscription f172083d;

        /* JADX INFO: renamed from: f */
        Object f172084f;

        /* JADX INFO: renamed from: g */
        boolean f172085g;

        ScanSubscriber(Subscriber subscriber, BiFunction biFunction) {
            this.f172081b = subscriber;
            this.f172082c = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172083d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172083d, subscription)) {
                this.f172083d = subscription;
                this.f172081b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172085g) {
                return;
            }
            this.f172085g = true;
            this.f172081b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172085g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172085g = true;
                this.f172081b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172085g) {
                return;
            }
            Subscriber subscriber = this.f172081b;
            Object obj2 = this.f172084f;
            if (obj2 == null) {
                this.f172084f = obj;
                subscriber.onNext(obj);
                return;
            }
            try {
                Object objM149532d = ObjectHelper.m149532d(this.f172082c.apply(obj2, obj), "The value returned by the accumulator is null");
                this.f172084f = objM149532d;
                subscriber.onNext(objM149532d);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172083d.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f172083d.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new ScanSubscriber(subscriber, this.f172080d));
    }
}
