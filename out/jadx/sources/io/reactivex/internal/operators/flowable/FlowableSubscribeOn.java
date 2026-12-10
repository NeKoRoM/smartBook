package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes13.dex */
public final class FlowableSubscribeOn<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Scheduler f172184d;

    /* JADX INFO: renamed from: f */
    final boolean f172185f;

    /* JADX INFO: loaded from: classes5.dex */
    static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final Subscriber f172186b;

        /* JADX INFO: renamed from: c */
        final Scheduler.Worker f172187c;

        /* JADX INFO: renamed from: d */
        final AtomicReference f172188d = new AtomicReference();

        /* JADX INFO: renamed from: f */
        final AtomicLong f172189f = new AtomicLong();

        /* JADX INFO: renamed from: g */
        final boolean f172190g;

        /* JADX INFO: renamed from: h */
        Publisher f172191h;

        /* JADX INFO: loaded from: classes4.dex */
        static final class Request implements Runnable {

            /* JADX INFO: renamed from: b */
            final Subscription f172192b;

            /* JADX INFO: renamed from: c */
            final long f172193c;

            Request(Subscription subscription, long j3) {
                this.f172192b = subscription;
                this.f172193c = j3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f172192b.request(this.f172193c);
            }
        }

        SubscribeOnSubscriber(Subscriber subscriber, Scheduler.Worker worker, Publisher publisher, boolean z2) {
            this.f172186b = subscriber;
            this.f172187c = worker;
            this.f172191h = publisher;
            this.f172190g = !z2;
        }

        /* JADX INFO: renamed from: a */
        void m149840a(long j3, Subscription subscription) {
            if (this.f172190g || Thread.currentThread() == get()) {
                subscription.request(j3);
            } else {
                this.f172187c.mo149437b(new Request(subscription, j3));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f172188d);
            this.f172187c.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this.f172188d, subscription)) {
                long andSet = this.f172189f.getAndSet(0L);
                if (andSet != 0) {
                    m149840a(andSet, subscription);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172186b.onComplete();
            this.f172187c.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172186b.onError(th);
            this.f172187c.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172186b.onNext(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                Subscription subscription = (Subscription) this.f172188d.get();
                if (subscription != null) {
                    m149840a(j3, subscription);
                    return;
                }
                BackpressureHelper.m150438a(this.f172189f, j3);
                Subscription subscription2 = (Subscription) this.f172188d.get();
                if (subscription2 != null) {
                    long andSet = this.f172189f.getAndSet(0L);
                    if (andSet != 0) {
                        m149840a(andSet, subscription2);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            Publisher publisher = this.f172191h;
            this.f172191h = null;
            publisher.mo149366f(this);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        Scheduler.Worker workerMo149430c = this.f172184d.mo149430c();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(subscriber, workerMo149430c, this.f171006c, this.f172185f);
        subscriber.mo149384e(subscribeOnSubscriber);
        workerMo149430c.mo149437b(subscribeOnSubscriber);
    }
}
