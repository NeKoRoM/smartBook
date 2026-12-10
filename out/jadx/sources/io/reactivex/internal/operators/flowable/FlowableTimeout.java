package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableTimeout<T, U, V> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Publisher f172308d;

    /* JADX INFO: renamed from: f */
    final Function f172309f;

    /* JADX INFO: renamed from: g */
    final Publisher f172310g;

    /* JADX INFO: loaded from: classes5.dex */
    static final class TimeoutConsumer extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final TimeoutSelectorSupport f172311b;

        /* JADX INFO: renamed from: c */
        final long f172312c;

        TimeoutConsumer(long j3, TimeoutSelectorSupport timeoutSelectorSupport) {
            this.f172312c = j3;
            this.f172311b = timeoutSelectorSupport;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            SubscriptionHelper.m150419a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Object obj = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (obj != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.f172311b.mo149851c(this.f172312c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Object obj = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (obj == subscriptionHelper) {
                RxJavaPlugins.m150538s(th);
            } else {
                lazySet(subscriptionHelper);
                this.f172311b.mo149850b(this.f172312c, th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            Subscription subscription = (Subscription) get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                subscription.cancel();
                lazySet(subscriptionHelper);
                this.f172311b.mo149851c(this.f172312c);
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T>, TimeoutSelectorSupport {

        /* JADX INFO: renamed from: k */
        final Subscriber f172313k;

        /* JADX INFO: renamed from: l */
        final Function f172314l;

        /* JADX INFO: renamed from: m */
        final SequentialDisposable f172315m;

        /* JADX INFO: renamed from: n */
        final AtomicReference f172316n;

        /* JADX INFO: renamed from: o */
        final AtomicLong f172317o;

        /* JADX INFO: renamed from: p */
        Publisher f172318p;

        /* JADX INFO: renamed from: q */
        long f172319q;

        TimeoutFallbackSubscriber(Subscriber subscriber, Function function, Publisher publisher) {
            super(true);
            this.f172313k = subscriber;
            this.f172314l = function;
            this.f172315m = new SequentialDisposable();
            this.f172316n = new AtomicReference();
            this.f172318p = publisher;
            this.f172317o = new AtomicLong();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeout.TimeoutSelectorSupport
        /* JADX INFO: renamed from: b */
        public void mo149850b(long j3, Throwable th) {
            if (!this.f172317o.compareAndSet(j3, Long.MAX_VALUE)) {
                RxJavaPlugins.m150538s(th);
            } else {
                SubscriptionHelper.m150419a(this.f172316n);
                this.f172313k.onError(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        /* JADX INFO: renamed from: c */
        public void mo149851c(long j3) {
            if (this.f172317o.compareAndSet(j3, Long.MAX_VALUE)) {
                SubscriptionHelper.m150419a(this.f172316n);
                Publisher publisher = this.f172318p;
                this.f172318p = null;
                long j4 = this.f172319q;
                if (j4 != 0) {
                    m150417i(j4);
                }
                publisher.mo149366f(new FlowableTimeoutTimed.FallbackSubscriber(this.f172313k, this));
            }
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f172315m.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this.f172316n, subscription)) {
                m150418j(subscription);
            }
        }

        /* JADX INFO: renamed from: k */
        void m149852k(Publisher publisher) {
            if (publisher != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.f172315m.m149505a(timeoutConsumer)) {
                    publisher.mo149366f(timeoutConsumer);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172317o.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f172315m.dispose();
                this.f172313k.onComplete();
                this.f172315m.dispose();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172317o.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172315m.dispose();
            this.f172313k.onError(th);
            this.f172315m.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            long j3 = this.f172317o.get();
            if (j3 != Long.MAX_VALUE) {
                long j4 = j3 + 1;
                if (this.f172317o.compareAndSet(j3, j4)) {
                    Disposable disposable = this.f172315m.get();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.f172319q++;
                    this.f172313k.onNext(obj);
                    try {
                        Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f172314l.apply(obj), "The itemTimeoutIndicator returned a null Publisher.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j4, this);
                        if (this.f172315m.m149505a(timeoutConsumer)) {
                            publisher.mo149366f(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        ((Subscription) this.f172316n.get()).cancel();
                        this.f172317o.getAndSet(Long.MAX_VALUE);
                        this.f172313k.onError(th);
                    }
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    interface TimeoutSelectorSupport extends FlowableTimeoutTimed.TimeoutSupport {
        /* JADX INFO: renamed from: b */
        void mo149850b(long j3, Throwable th);
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class TimeoutSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, TimeoutSelectorSupport {

        /* JADX INFO: renamed from: b */
        final Subscriber f172320b;

        /* JADX INFO: renamed from: c */
        final Function f172321c;

        /* JADX INFO: renamed from: d */
        final SequentialDisposable f172322d = new SequentialDisposable();

        /* JADX INFO: renamed from: f */
        final AtomicReference f172323f = new AtomicReference();

        /* JADX INFO: renamed from: g */
        final AtomicLong f172324g = new AtomicLong();

        TimeoutSubscriber(Subscriber subscriber, Function function) {
            this.f172320b = subscriber;
            this.f172321c = function;
        }

        /* JADX INFO: renamed from: a */
        void m149853a(Publisher publisher) {
            if (publisher != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.f172322d.m149505a(timeoutConsumer)) {
                    publisher.mo149366f(timeoutConsumer);
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeout.TimeoutSelectorSupport
        /* JADX INFO: renamed from: b */
        public void mo149850b(long j3, Throwable th) {
            if (!compareAndSet(j3, Long.MAX_VALUE)) {
                RxJavaPlugins.m150538s(th);
            } else {
                SubscriptionHelper.m150419a(this.f172323f);
                this.f172320b.onError(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        /* JADX INFO: renamed from: c */
        public void mo149851c(long j3) {
            if (compareAndSet(j3, Long.MAX_VALUE)) {
                SubscriptionHelper.m150419a(this.f172323f);
                this.f172320b.onError(new TimeoutException());
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f172323f);
            this.f172322d.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this.f172323f, this.f172324g, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f172322d.dispose();
                this.f172320b.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172322d.dispose();
                this.f172320b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            long j3 = get();
            if (j3 != Long.MAX_VALUE) {
                long j4 = 1 + j3;
                if (compareAndSet(j3, j4)) {
                    Disposable disposable = this.f172322d.get();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.f172320b.onNext(obj);
                    try {
                        Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f172321c.apply(obj), "The itemTimeoutIndicator returned a null Publisher.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j4, this);
                        if (this.f172322d.m149505a(timeoutConsumer)) {
                            publisher.mo149366f(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        ((Subscription) this.f172323f.get()).cancel();
                        getAndSet(Long.MAX_VALUE);
                        this.f172320b.onError(th);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this.f172323f, this.f172324g, j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (this.f172310g == null) {
            TimeoutSubscriber timeoutSubscriber = new TimeoutSubscriber(subscriber, this.f172309f);
            subscriber.mo149384e(timeoutSubscriber);
            timeoutSubscriber.m149853a(this.f172308d);
            this.f171006c.m149379v(timeoutSubscriber);
            return;
        }
        TimeoutFallbackSubscriber timeoutFallbackSubscriber = new TimeoutFallbackSubscriber(subscriber, this.f172309f, this.f172310g);
        subscriber.mo149384e(timeoutFallbackSubscriber);
        timeoutFallbackSubscriber.m149852k(this.f172308d);
        this.f171006c.m149379v(timeoutFallbackSubscriber);
    }
}
