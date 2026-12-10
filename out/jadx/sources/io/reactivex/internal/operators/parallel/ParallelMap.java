package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class ParallelMap<T, R> extends ParallelFlowable<R> {

    /* JADX INFO: renamed from: a */
    final ParallelFlowable f174480a;

    /* JADX INFO: renamed from: b */
    final Function f174481b;

    /* JADX INFO: loaded from: classes11.dex */
    static final class ParallelMapConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final ConditionalSubscriber f174482b;

        /* JADX INFO: renamed from: c */
        final Function f174483c;

        /* JADX INFO: renamed from: d */
        Subscription f174484d;

        /* JADX INFO: renamed from: f */
        boolean f174485f;

        ParallelMapConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Function function) {
            this.f174482b = conditionalSubscriber;
            this.f174483c = function;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f174484d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174484d, subscription)) {
                this.f174484d = subscription;
                this.f174482b.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            if (this.f174485f) {
                return false;
            }
            try {
                return this.f174482b.mo149534n(ObjectHelper.m149532d(this.f174483c.apply(obj), "The mapper returned a null value"));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                cancel();
                onError(th);
                return false;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174485f) {
                return;
            }
            this.f174485f = true;
            this.f174482b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174485f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174485f = true;
                this.f174482b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f174485f) {
                return;
            }
            try {
                this.f174482b.onNext(ObjectHelper.m149532d(this.f174483c.apply(obj), "The mapper returned a null value"));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f174484d.request(j3);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class ParallelMapSubscriber<T, R> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f174486b;

        /* JADX INFO: renamed from: c */
        final Function f174487c;

        /* JADX INFO: renamed from: d */
        Subscription f174488d;

        /* JADX INFO: renamed from: f */
        boolean f174489f;

        ParallelMapSubscriber(Subscriber subscriber, Function function) {
            this.f174486b = subscriber;
            this.f174487c = function;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f174488d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174488d, subscription)) {
                this.f174488d = subscription;
                this.f174486b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174489f) {
                return;
            }
            this.f174489f = true;
            this.f174486b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174489f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174489f = true;
                this.f174486b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f174489f) {
                return;
            }
            try {
                this.f174486b.onNext(ObjectHelper.m149532d(this.f174487c.apply(obj), "The mapper returned a null value"));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f174488d.request(j3);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174480a.mo150253a();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: b */
    public void mo150254b(Subscriber[] subscriberArr) {
        if (m150517c(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber[] subscriberArr2 = new Subscriber[length];
            for (int i3 = 0; i3 < length; i3++) {
                Subscriber subscriber = subscriberArr[i3];
                if (subscriber instanceof ConditionalSubscriber) {
                    subscriberArr2[i3] = new ParallelMapConditionalSubscriber((ConditionalSubscriber) subscriber, this.f174481b);
                } else {
                    subscriberArr2[i3] = new ParallelMapSubscriber(subscriber, this.f174481b);
                }
            }
            this.f174480a.mo150254b(subscriberArr2);
        }
    }
}
