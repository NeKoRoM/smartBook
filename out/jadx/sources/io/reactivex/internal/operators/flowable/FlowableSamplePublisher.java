package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableSamplePublisher<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Publisher f172055c;

    /* JADX INFO: renamed from: d */
    final Publisher f172056d;

    /* JADX INFO: renamed from: f */
    final boolean f172057f;

    /* JADX INFO: loaded from: classes2.dex */
    static final class SampleMainEmitLast<T> extends SamplePublisherSubscriber<T> {

        /* JADX INFO: renamed from: h */
        final AtomicInteger f172058h;

        /* JADX INFO: renamed from: i */
        volatile boolean f172059i;

        SampleMainEmitLast(Subscriber subscriber, Publisher publisher) {
            super(subscriber, publisher);
            this.f172058h = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        /* JADX INFO: renamed from: b */
        void mo149818b() {
            this.f172059i = true;
            if (this.f172058h.getAndIncrement() == 0) {
                m149821c();
                this.f172060b.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        /* JADX INFO: renamed from: f */
        void mo149819f() {
            if (this.f172058h.getAndIncrement() == 0) {
                do {
                    boolean z2 = this.f172059i;
                    m149821c();
                    if (z2) {
                        this.f172060b.onComplete();
                        return;
                    }
                } while (this.f172058h.decrementAndGet() != 0);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class SampleMainNoLast<T> extends SamplePublisherSubscriber<T> {
        SampleMainNoLast(Subscriber subscriber, Publisher publisher) {
            super(subscriber, publisher);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        /* JADX INFO: renamed from: b */
        void mo149818b() {
            this.f172060b.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        /* JADX INFO: renamed from: f */
        void mo149819f() {
            m149821c();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static abstract class SamplePublisherSubscriber<T> extends AtomicReference<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172060b;

        /* JADX INFO: renamed from: c */
        final Publisher f172061c;

        /* JADX INFO: renamed from: d */
        final AtomicLong f172062d = new AtomicLong();

        /* JADX INFO: renamed from: f */
        final AtomicReference f172063f = new AtomicReference();

        /* JADX INFO: renamed from: g */
        Subscription f172064g;

        SamplePublisherSubscriber(Subscriber subscriber, Publisher publisher) {
            this.f172060b = subscriber;
            this.f172061c = publisher;
        }

        /* JADX INFO: renamed from: a */
        public void m149820a() {
            this.f172064g.cancel();
            mo149818b();
        }

        /* JADX INFO: renamed from: b */
        abstract void mo149818b();

        /* JADX INFO: renamed from: c */
        void m149821c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.f172062d.get() != 0) {
                    this.f172060b.onNext(andSet);
                    BackpressureHelper.m150442e(this.f172062d, 1L);
                } else {
                    cancel();
                    this.f172060b.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f172063f);
            this.f172064g.cancel();
        }

        /* JADX INFO: renamed from: d */
        public void m149822d(Throwable th) {
            this.f172064g.cancel();
            this.f172060b.onError(th);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172064g, subscription)) {
                this.f172064g = subscription;
                this.f172060b.mo149384e(this);
                if (this.f172063f.get() == null) {
                    this.f172061c.mo149366f(new SamplerSubscriber(this));
                    subscription.request(Long.MAX_VALUE);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        abstract void mo149819f();

        /* JADX INFO: renamed from: g */
        void m149823g(Subscription subscription) {
            SubscriptionHelper.m150425i(this.f172063f, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            SubscriptionHelper.m150419a(this.f172063f);
            mo149818b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            SubscriptionHelper.m150419a(this.f172063f);
            this.f172060b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            lazySet(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172062d, j3);
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class SamplerSubscriber<T> implements FlowableSubscriber<Object> {

        /* JADX INFO: renamed from: b */
        final SamplePublisherSubscriber f172065b;

        SamplerSubscriber(SamplePublisherSubscriber samplePublisherSubscriber) {
            this.f172065b = samplePublisherSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            this.f172065b.m149823g(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172065b.m149820a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172065b.m149822d(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172065b.mo149819f();
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        if (this.f172057f) {
            this.f172055c.mo149366f(new SampleMainEmitLast(serializedSubscriber, this.f172056d));
        } else {
            this.f172055c.mo149366f(new SampleMainNoLast(serializedSubscriber, this.f172056d));
        }
    }
}
