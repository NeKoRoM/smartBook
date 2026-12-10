package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.schedulers.Timed;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableTimeInterval<T> extends AbstractFlowableWithUpstream<T, Timed<T>> {

    /* JADX INFO: renamed from: d */
    final Scheduler f172301d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f172302f;

    /* JADX INFO: loaded from: classes10.dex */
    static final class TimeIntervalSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172303b;

        /* JADX INFO: renamed from: c */
        final TimeUnit f172304c;

        /* JADX INFO: renamed from: d */
        final Scheduler f172305d;

        /* JADX INFO: renamed from: f */
        Subscription f172306f;

        /* JADX INFO: renamed from: g */
        long f172307g;

        TimeIntervalSubscriber(Subscriber subscriber, TimeUnit timeUnit, Scheduler scheduler) {
            this.f172303b = subscriber;
            this.f172305d = scheduler;
            this.f172304c = timeUnit;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172306f.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172306f, subscription)) {
                this.f172307g = this.f172305d.mo149431e(this.f172304c);
                this.f172306f = subscription;
                this.f172303b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172303b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172303b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            long jMo149431e = this.f172305d.mo149431e(this.f172304c);
            long j3 = this.f172307g;
            this.f172307g = jMo149431e;
            this.f172303b.onNext(new Timed(obj, jMo149431e - j3, this.f172304c));
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f172306f.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new TimeIntervalSubscriber(subscriber, this.f172302f, this.f172301d));
    }
}
