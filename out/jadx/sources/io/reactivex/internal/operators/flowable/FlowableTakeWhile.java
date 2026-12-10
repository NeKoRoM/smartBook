package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public final class FlowableTakeWhile<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Predicate f172267d;

    /* JADX INFO: loaded from: classes14.dex */
    static final class TakeWhileSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172268b;

        /* JADX INFO: renamed from: c */
        final Predicate f172269c;

        /* JADX INFO: renamed from: d */
        Subscription f172270d;

        /* JADX INFO: renamed from: f */
        boolean f172271f;

        TakeWhileSubscriber(Subscriber subscriber, Predicate predicate) {
            this.f172268b = subscriber;
            this.f172269c = predicate;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172270d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172270d, subscription)) {
                this.f172270d = subscription;
                this.f172268b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172271f) {
                return;
            }
            this.f172271f = true;
            this.f172268b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172271f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172271f = true;
                this.f172268b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172271f) {
                return;
            }
            try {
                if (this.f172269c.test(obj)) {
                    this.f172268b.onNext(obj);
                    return;
                }
                this.f172271f = true;
                this.f172270d.cancel();
                this.f172268b.onComplete();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172270d.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f172270d.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new TakeWhileSubscriber(subscriber, this.f172267d));
    }
}
