package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableThrottleLatest<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f172283d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f172284f;

    /* JADX INFO: renamed from: g */
    final Scheduler f172285g;

    /* JADX INFO: renamed from: h */
    final boolean f172286h;

    /* JADX INFO: loaded from: classes11.dex */
    static final class ThrottleLatestSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final Subscriber f172287b;

        /* JADX INFO: renamed from: c */
        final long f172288c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f172289d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f172290f;

        /* JADX INFO: renamed from: g */
        final boolean f172291g;

        /* JADX INFO: renamed from: h */
        final AtomicReference f172292h = new AtomicReference();

        /* JADX INFO: renamed from: i */
        final AtomicLong f172293i = new AtomicLong();

        /* JADX INFO: renamed from: j */
        Subscription f172294j;

        /* JADX INFO: renamed from: k */
        volatile boolean f172295k;

        /* JADX INFO: renamed from: l */
        Throwable f172296l;

        /* JADX INFO: renamed from: m */
        volatile boolean f172297m;

        /* JADX INFO: renamed from: n */
        volatile boolean f172298n;

        /* JADX INFO: renamed from: o */
        long f172299o;

        /* JADX INFO: renamed from: p */
        boolean f172300p;

        ThrottleLatestSubscriber(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler.Worker worker, boolean z2) {
            this.f172287b = subscriber;
            this.f172288c = j3;
            this.f172289d = timeUnit;
            this.f172290f = worker;
            this.f172291g = z2;
        }

        /* JADX INFO: renamed from: a */
        void m149849a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference atomicReference = this.f172292h;
            AtomicLong atomicLong = this.f172293i;
            Subscriber subscriber = this.f172287b;
            int iAddAndGet = 1;
            while (!this.f172297m) {
                boolean z2 = this.f172295k;
                if (z2 && this.f172296l != null) {
                    atomicReference.lazySet(null);
                    subscriber.onError(this.f172296l);
                    this.f172290f.dispose();
                    return;
                }
                boolean z3 = atomicReference.get() == null;
                if (z2) {
                    if (z3 || !this.f172291g) {
                        atomicReference.lazySet(null);
                        subscriber.onComplete();
                    } else {
                        Object andSet = atomicReference.getAndSet(null);
                        long j3 = this.f172299o;
                        if (j3 != atomicLong.get()) {
                            this.f172299o = j3 + 1;
                            subscriber.onNext(andSet);
                            subscriber.onComplete();
                        } else {
                            subscriber.onError(new MissingBackpressureException("Could not emit final value due to lack of requests"));
                        }
                    }
                    this.f172290f.dispose();
                    return;
                }
                if (z3) {
                    if (this.f172298n) {
                        this.f172300p = false;
                        this.f172298n = false;
                    }
                } else if (!this.f172300p || this.f172298n) {
                    Object andSet2 = atomicReference.getAndSet(null);
                    long j4 = this.f172299o;
                    if (j4 == atomicLong.get()) {
                        this.f172294j.cancel();
                        subscriber.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
                        this.f172290f.dispose();
                        return;
                    } else {
                        subscriber.onNext(andSet2);
                        this.f172299o = j4 + 1;
                        this.f172298n = false;
                        this.f172300p = true;
                        this.f172290f.mo149438c(this, this.f172288c, this.f172289d);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172297m = true;
            this.f172294j.cancel();
            this.f172290f.dispose();
            if (getAndIncrement() == 0) {
                this.f172292h.lazySet(null);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172294j, subscription)) {
                this.f172294j = subscription;
                this.f172287b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172295k = true;
            m149849a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172296l = th;
            this.f172295k = true;
            m149849a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172292h.set(obj);
            m149849a();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172293i, j3);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f172298n = true;
            m149849a();
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new ThrottleLatestSubscriber(subscriber, this.f172283d, this.f172284f, this.f172285g.mo149430c(), this.f172286h));
    }
}
