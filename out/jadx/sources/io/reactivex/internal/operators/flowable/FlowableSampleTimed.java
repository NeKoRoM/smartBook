package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableSampleTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f172066d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f172067f;

    /* JADX INFO: renamed from: g */
    final Scheduler f172068g;

    /* JADX INFO: renamed from: h */
    final boolean f172069h;

    /* JADX INFO: loaded from: classes2.dex */
    static final class SampleTimedEmitLast<T> extends SampleTimedSubscriber<T> {

        /* JADX INFO: renamed from: j */
        final AtomicInteger f172070j;

        SampleTimedEmitLast(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            super(subscriber, j3, timeUnit, scheduler);
            this.f172070j = new AtomicInteger(1);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        /* JADX INFO: renamed from: b */
        void mo149824b() {
            m149826c();
            if (this.f172070j.decrementAndGet() == 0) {
                this.f172071b.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f172070j.incrementAndGet() == 2) {
                m149826c();
                if (this.f172070j.decrementAndGet() == 0) {
                    this.f172071b.onComplete();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class SampleTimedNoLast<T> extends SampleTimedSubscriber<T> {
        SampleTimedNoLast(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            super(subscriber, j3, timeUnit, scheduler);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        /* JADX INFO: renamed from: b */
        void mo149824b() {
            this.f172071b.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            m149826c();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static abstract class SampleTimedSubscriber<T> extends AtomicReference<T> implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final Subscriber f172071b;

        /* JADX INFO: renamed from: c */
        final long f172072c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f172073d;

        /* JADX INFO: renamed from: f */
        final Scheduler f172074f;

        /* JADX INFO: renamed from: g */
        final AtomicLong f172075g = new AtomicLong();

        /* JADX INFO: renamed from: h */
        final SequentialDisposable f172076h = new SequentialDisposable();

        /* JADX INFO: renamed from: i */
        Subscription f172077i;

        SampleTimedSubscriber(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            this.f172071b = subscriber;
            this.f172072c = j3;
            this.f172073d = timeUnit;
            this.f172074f = scheduler;
        }

        /* JADX INFO: renamed from: a */
        void m149825a() {
            DisposableHelper.m149487a(this.f172076h);
        }

        /* JADX INFO: renamed from: b */
        abstract void mo149824b();

        /* JADX INFO: renamed from: c */
        void m149826c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.f172075g.get() != 0) {
                    this.f172071b.onNext(andSet);
                    BackpressureHelper.m150442e(this.f172075g, 1L);
                } else {
                    cancel();
                    this.f172071b.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            m149825a();
            this.f172077i.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172077i, subscription)) {
                this.f172077i = subscription;
                this.f172071b.mo149384e(this);
                SequentialDisposable sequentialDisposable = this.f172076h;
                Scheduler scheduler = this.f172074f;
                long j3 = this.f172072c;
                sequentialDisposable.m149505a(scheduler.mo149434h(this, j3, j3, this.f172073d));
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            m149825a();
            mo149824b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            m149825a();
            this.f172071b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            lazySet(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172075g, j3);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        if (this.f172069h) {
            this.f171006c.m149379v(new SampleTimedEmitLast(serializedSubscriber, this.f172066d, this.f172067f, this.f172068g));
        } else {
            this.f171006c.m149379v(new SampleTimedNoLast(serializedSubscriber, this.f172066d, this.f172067f, this.f172068g));
        }
    }
}
