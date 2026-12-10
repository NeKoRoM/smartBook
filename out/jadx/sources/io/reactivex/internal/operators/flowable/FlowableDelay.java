package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableDelay<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f171345d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f171346f;

    /* JADX INFO: renamed from: g */
    final Scheduler f171347g;

    /* JADX INFO: renamed from: h */
    final boolean f171348h;

    /* JADX INFO: loaded from: classes11.dex */
    static final class DelaySubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171349b;

        /* JADX INFO: renamed from: c */
        final long f171350c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f171351d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f171352f;

        /* JADX INFO: renamed from: g */
        final boolean f171353g;

        /* JADX INFO: renamed from: h */
        Subscription f171354h;

        /* JADX INFO: loaded from: classes10.dex */
        final class OnComplete implements Runnable {
            OnComplete() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelaySubscriber.this.f171349b.onComplete();
                } finally {
                    DelaySubscriber.this.f171352f.dispose();
                }
            }
        }

        final class OnError implements Runnable {

            /* JADX INFO: renamed from: b */
            private final Throwable f171356b;

            OnError(Throwable th) {
                this.f171356b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelaySubscriber.this.f171349b.onError(this.f171356b);
                } finally {
                    DelaySubscriber.this.f171352f.dispose();
                }
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        final class OnNext implements Runnable {

            /* JADX INFO: renamed from: b */
            private final Object f171358b;

            OnNext(Object obj) {
                this.f171358b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                DelaySubscriber.this.f171349b.onNext(this.f171358b);
            }
        }

        DelaySubscriber(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler.Worker worker, boolean z2) {
            this.f171349b = subscriber;
            this.f171350c = j3;
            this.f171351d = timeUnit;
            this.f171352f = worker;
            this.f171353g = z2;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171354h.cancel();
            this.f171352f.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171354h, subscription)) {
                this.f171354h = subscription;
                this.f171349b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171352f.mo149438c(new OnComplete(), this.f171350c, this.f171351d);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171352f.mo149438c(new OnError(th), this.f171353g ? this.f171350c : 0L, this.f171351d);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171352f.mo149438c(new OnNext(obj), this.f171350c, this.f171351d);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f171354h.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new DelaySubscriber(this.f171348h ? subscriber : new SerializedSubscriber(subscriber), this.f171345d, this.f171346f, this.f171347g.mo149430c(), this.f171348h));
    }
}
