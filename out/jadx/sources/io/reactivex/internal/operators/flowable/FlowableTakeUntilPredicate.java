package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableTakeUntilPredicate<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Predicate f172262d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class InnerSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172263b;

        /* JADX INFO: renamed from: c */
        final Predicate f172264c;

        /* JADX INFO: renamed from: d */
        Subscription f172265d;

        /* JADX INFO: renamed from: f */
        boolean f172266f;

        InnerSubscriber(Subscriber subscriber, Predicate predicate) {
            this.f172263b = subscriber;
            this.f172264c = predicate;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172265d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172265d, subscription)) {
                this.f172265d = subscription;
                this.f172263b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172266f) {
                return;
            }
            this.f172266f = true;
            this.f172263b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172266f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172266f = true;
                this.f172263b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172266f) {
                return;
            }
            this.f172263b.onNext(obj);
            try {
                if (this.f172264c.test(obj)) {
                    this.f172266f = true;
                    this.f172265d.cancel();
                    this.f172263b.onComplete();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172265d.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f172265d.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new InnerSubscriber(subscriber, this.f172262d));
    }
}
