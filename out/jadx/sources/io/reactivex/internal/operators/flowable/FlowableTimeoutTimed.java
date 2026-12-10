package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableTimeoutTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f172325d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f172326f;

    /* JADX INFO: renamed from: g */
    final Scheduler f172327g;

    /* JADX INFO: renamed from: h */
    final Publisher f172328h;

    /* JADX INFO: loaded from: classes3.dex */
    static final class FallbackSubscriber<T> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f172329b;

        /* JADX INFO: renamed from: c */
        final SubscriptionArbiter f172330c;

        FallbackSubscriber(Subscriber subscriber, SubscriptionArbiter subscriptionArbiter) {
            this.f172329b = subscriber;
            this.f172330c = subscriptionArbiter;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            this.f172330c.m150418j(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172329b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172329b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172329b.onNext(obj);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T>, TimeoutSupport {

        /* JADX INFO: renamed from: k */
        final Subscriber f172331k;

        /* JADX INFO: renamed from: l */
        final long f172332l;

        /* JADX INFO: renamed from: m */
        final TimeUnit f172333m;

        /* JADX INFO: renamed from: n */
        final Scheduler.Worker f172334n;

        /* JADX INFO: renamed from: o */
        final SequentialDisposable f172335o;

        /* JADX INFO: renamed from: p */
        final AtomicReference f172336p;

        /* JADX INFO: renamed from: q */
        final AtomicLong f172337q;

        /* JADX INFO: renamed from: r */
        long f172338r;

        /* JADX INFO: renamed from: s */
        Publisher f172339s;

        TimeoutFallbackSubscriber(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler.Worker worker, Publisher publisher) {
            super(true);
            this.f172331k = subscriber;
            this.f172332l = j3;
            this.f172333m = timeUnit;
            this.f172334n = worker;
            this.f172339s = publisher;
            this.f172335o = new SequentialDisposable();
            this.f172336p = new AtomicReference();
            this.f172337q = new AtomicLong();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        /* JADX INFO: renamed from: c */
        public void mo149851c(long j3) {
            if (this.f172337q.compareAndSet(j3, Long.MAX_VALUE)) {
                SubscriptionHelper.m150419a(this.f172336p);
                long j4 = this.f172338r;
                if (j4 != 0) {
                    m150417i(j4);
                }
                Publisher publisher = this.f172339s;
                this.f172339s = null;
                publisher.mo149366f(new FallbackSubscriber(this.f172331k, this));
                this.f172334n.dispose();
            }
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f172334n.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this.f172336p, subscription)) {
                m150418j(subscription);
            }
        }

        /* JADX INFO: renamed from: k */
        void m149854k(long j3) {
            this.f172335o.m149505a(this.f172334n.mo149438c(new TimeoutTask(j3, this), this.f172332l, this.f172333m));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172337q.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f172335o.dispose();
                this.f172331k.onComplete();
                this.f172334n.dispose();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172337q.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172335o.dispose();
            this.f172331k.onError(th);
            this.f172334n.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            long j3 = this.f172337q.get();
            if (j3 != Long.MAX_VALUE) {
                long j4 = j3 + 1;
                if (this.f172337q.compareAndSet(j3, j4)) {
                    this.f172335o.get().dispose();
                    this.f172338r++;
                    this.f172331k.onNext(obj);
                    m149854k(j4);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class TimeoutSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, TimeoutSupport {

        /* JADX INFO: renamed from: b */
        final Subscriber f172340b;

        /* JADX INFO: renamed from: c */
        final long f172341c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f172342d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f172343f;

        /* JADX INFO: renamed from: g */
        final SequentialDisposable f172344g = new SequentialDisposable();

        /* JADX INFO: renamed from: h */
        final AtomicReference f172345h = new AtomicReference();

        /* JADX INFO: renamed from: i */
        final AtomicLong f172346i = new AtomicLong();

        TimeoutSubscriber(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f172340b = subscriber;
            this.f172341c = j3;
            this.f172342d = timeUnit;
            this.f172343f = worker;
        }

        /* JADX INFO: renamed from: a */
        void m149855a(long j3) {
            this.f172344g.m149505a(this.f172343f.mo149438c(new TimeoutTask(j3, this), this.f172341c, this.f172342d));
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        /* JADX INFO: renamed from: c */
        public void mo149851c(long j3) {
            if (compareAndSet(j3, Long.MAX_VALUE)) {
                SubscriptionHelper.m150419a(this.f172345h);
                this.f172340b.onError(new TimeoutException(ExceptionHelper.m150458d(this.f172341c, this.f172342d)));
                this.f172343f.dispose();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f172345h);
            this.f172343f.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this.f172345h, this.f172346i, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f172344g.dispose();
                this.f172340b.onComplete();
                this.f172343f.dispose();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172344g.dispose();
            this.f172340b.onError(th);
            this.f172343f.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            long j3 = get();
            if (j3 != Long.MAX_VALUE) {
                long j4 = 1 + j3;
                if (compareAndSet(j3, j4)) {
                    this.f172344g.get().dispose();
                    this.f172340b.onNext(obj);
                    m149855a(j4);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this.f172345h, this.f172346i, j3);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    interface TimeoutSupport {
        /* JADX INFO: renamed from: c */
        void mo149851c(long j3);
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class TimeoutTask implements Runnable {

        /* JADX INFO: renamed from: b */
        final TimeoutSupport f172347b;

        /* JADX INFO: renamed from: c */
        final long f172348c;

        TimeoutTask(long j3, TimeoutSupport timeoutSupport) {
            this.f172348c = j3;
            this.f172347b = timeoutSupport;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f172347b.mo149851c(this.f172348c);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (this.f172328h == null) {
            TimeoutSubscriber timeoutSubscriber = new TimeoutSubscriber(subscriber, this.f172325d, this.f172326f, this.f172327g.mo149430c());
            subscriber.mo149384e(timeoutSubscriber);
            timeoutSubscriber.m149855a(0L);
            this.f171006c.m149379v(timeoutSubscriber);
            return;
        }
        TimeoutFallbackSubscriber timeoutFallbackSubscriber = new TimeoutFallbackSubscriber(subscriber, this.f172325d, this.f172326f, this.f172327g.mo149430c(), this.f172328h);
        subscriber.mo149384e(timeoutFallbackSubscriber);
        timeoutFallbackSubscriber.m149854k(0L);
        this.f171006c.m149379v(timeoutFallbackSubscriber);
    }
}
