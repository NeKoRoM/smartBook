package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableOnBackpressureDrop<T> extends AbstractFlowableWithUpstream<T, T> implements Consumer<T> {

    /* JADX INFO: renamed from: d */
    final Consumer f171841d;

    /* JADX INFO: loaded from: classes6.dex */
    static final class BackpressureDropSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171842b;

        /* JADX INFO: renamed from: c */
        final Consumer f171843c;

        /* JADX INFO: renamed from: d */
        Subscription f171844d;

        /* JADX INFO: renamed from: f */
        boolean f171845f;

        BackpressureDropSubscriber(Subscriber subscriber, Consumer consumer) {
            this.f171842b = subscriber;
            this.f171843c = consumer;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171844d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171844d, subscription)) {
                this.f171844d = subscription;
                this.f171842b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171845f) {
                return;
            }
            this.f171845f = true;
            this.f171842b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171845f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171845f = true;
                this.f171842b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171845f) {
                return;
            }
            if (get() != 0) {
                this.f171842b.onNext(obj);
                BackpressureHelper.m150442e(this, 1L);
                return;
            }
            try {
                this.f171843c.accept(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this, j3);
            }
        }
    }

    public FlowableOnBackpressureDrop(Flowable flowable) {
        super(flowable);
        this.f171841d = this;
    }

    @Override // io.reactivex.functions.Consumer
    public void accept(Object obj) {
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new BackpressureDropSubscriber(subscriber, this.f171841d));
    }
}
