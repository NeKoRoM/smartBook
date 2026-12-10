package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes13.dex */
public final class FlowableSkipWhile<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Predicate f172179d;

    /* JADX INFO: loaded from: classes11.dex */
    static final class SkipWhileSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172180b;

        /* JADX INFO: renamed from: c */
        final Predicate f172181c;

        /* JADX INFO: renamed from: d */
        Subscription f172182d;

        /* JADX INFO: renamed from: f */
        boolean f172183f;

        SkipWhileSubscriber(Subscriber subscriber, Predicate predicate) {
            this.f172180b = subscriber;
            this.f172181c = predicate;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172182d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172182d, subscription)) {
                this.f172182d = subscription;
                this.f172180b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172180b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172180b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172183f) {
                this.f172180b.onNext(obj);
                return;
            }
            try {
                if (this.f172181c.test(obj)) {
                    this.f172182d.request(1L);
                } else {
                    this.f172183f = true;
                    this.f172180b.onNext(obj);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172182d.cancel();
                this.f172180b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f172182d.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new SkipWhileSubscriber(subscriber, this.f172179d));
    }
}
