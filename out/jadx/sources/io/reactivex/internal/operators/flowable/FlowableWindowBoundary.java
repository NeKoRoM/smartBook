package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableWindowBoundary<T, B> extends AbstractFlowableWithUpstream<T, Flowable<T>> {

    /* JADX INFO: renamed from: d */
    final Publisher f172410d;

    /* JADX INFO: renamed from: f */
    final int f172411f;

    /* JADX INFO: loaded from: classes.dex */
    static final class WindowBoundaryInnerSubscriber<T, B> extends DisposableSubscriber<B> {

        /* JADX INFO: renamed from: c */
        final WindowBoundaryMainSubscriber f172412c;

        /* JADX INFO: renamed from: d */
        boolean f172413d;

        WindowBoundaryInnerSubscriber(WindowBoundaryMainSubscriber windowBoundaryMainSubscriber) {
            this.f172412c = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172413d) {
                return;
            }
            this.f172413d = true;
            this.f172412c.m149861b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172413d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172413d = true;
                this.f172412c.m149862c(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172413d) {
                return;
            }
            this.f172412c.m149863d();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: o */
        static final Object f172414o = new Object();

        /* JADX INFO: renamed from: b */
        final Subscriber f172415b;

        /* JADX INFO: renamed from: c */
        final int f172416c;

        /* JADX INFO: renamed from: d */
        final WindowBoundaryInnerSubscriber f172417d = new WindowBoundaryInnerSubscriber(this);

        /* JADX INFO: renamed from: f */
        final AtomicReference f172418f = new AtomicReference();

        /* JADX INFO: renamed from: g */
        final AtomicInteger f172419g = new AtomicInteger(1);

        /* JADX INFO: renamed from: h */
        final MpscLinkedQueue f172420h = new MpscLinkedQueue();

        /* JADX INFO: renamed from: i */
        final AtomicThrowable f172421i = new AtomicThrowable();

        /* JADX INFO: renamed from: j */
        final AtomicBoolean f172422j = new AtomicBoolean();

        /* JADX INFO: renamed from: k */
        final AtomicLong f172423k = new AtomicLong();

        /* JADX INFO: renamed from: l */
        volatile boolean f172424l;

        /* JADX INFO: renamed from: m */
        UnicastProcessor f172425m;

        /* JADX INFO: renamed from: n */
        long f172426n;

        WindowBoundaryMainSubscriber(Subscriber subscriber, int i3) {
            this.f172415b = subscriber;
            this.f172416c = i3;
        }

        /* JADX INFO: renamed from: a */
        void m149860a() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172415b;
            MpscLinkedQueue mpscLinkedQueue = this.f172420h;
            AtomicThrowable atomicThrowable = this.f172421i;
            long j3 = this.f172426n;
            int iAddAndGet = 1;
            while (this.f172419g.get() != 0) {
                UnicastProcessor unicastProcessor = this.f172425m;
                boolean z2 = this.f172424l;
                if (z2 && atomicThrowable.get() != null) {
                    mpscLinkedQueue.clear();
                    Throwable thM150437b = atomicThrowable.m150437b();
                    if (unicastProcessor != null) {
                        this.f172425m = null;
                        unicastProcessor.onError(thM150437b);
                    }
                    subscriber.onError(thM150437b);
                    return;
                }
                Object objPoll = mpscLinkedQueue.poll();
                boolean z3 = objPoll == null;
                if (z2 && z3) {
                    Throwable thM150437b2 = atomicThrowable.m150437b();
                    if (thM150437b2 == null) {
                        if (unicastProcessor != null) {
                            this.f172425m = null;
                            unicastProcessor.onComplete();
                        }
                        subscriber.onComplete();
                        return;
                    }
                    if (unicastProcessor != null) {
                        this.f172425m = null;
                        unicastProcessor.onError(thM150437b2);
                    }
                    subscriber.onError(thM150437b2);
                    return;
                }
                if (z3) {
                    this.f172426n = j3;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != f172414o) {
                    unicastProcessor.onNext(objPoll);
                } else {
                    if (unicastProcessor != null) {
                        this.f172425m = null;
                        unicastProcessor.onComplete();
                    }
                    if (!this.f172422j.get()) {
                        UnicastProcessor unicastProcessorM150582D = UnicastProcessor.m150582D(this.f172416c, this);
                        this.f172425m = unicastProcessorM150582D;
                        this.f172419g.getAndIncrement();
                        if (j3 != this.f172423k.get()) {
                            j3++;
                            subscriber.onNext(unicastProcessorM150582D);
                        } else {
                            SubscriptionHelper.m150419a(this.f172418f);
                            this.f172417d.dispose();
                            atomicThrowable.m150436a(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                            this.f172424l = true;
                        }
                    }
                }
            }
            mpscLinkedQueue.clear();
            this.f172425m = null;
        }

        /* JADX INFO: renamed from: b */
        void m149861b() {
            SubscriptionHelper.m150419a(this.f172418f);
            this.f172424l = true;
            m149860a();
        }

        /* JADX INFO: renamed from: c */
        void m149862c(Throwable th) {
            SubscriptionHelper.m150419a(this.f172418f);
            if (!this.f172421i.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172424l = true;
                m149860a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f172422j.compareAndSet(false, true)) {
                this.f172417d.dispose();
                if (this.f172419g.decrementAndGet() == 0) {
                    SubscriptionHelper.m150419a(this.f172418f);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        void m149863d() {
            this.f172420h.offer(f172414o);
            m149860a();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this.f172418f, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172417d.dispose();
            this.f172424l = true;
            m149860a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172417d.dispose();
            if (!this.f172421i.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172424l = true;
                m149860a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172420h.offer(obj);
            m149860a();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            BackpressureHelper.m150438a(this.f172423k, j3);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f172419g.decrementAndGet() == 0) {
                SubscriptionHelper.m150419a(this.f172418f);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        WindowBoundaryMainSubscriber windowBoundaryMainSubscriber = new WindowBoundaryMainSubscriber(subscriber, this.f172411f);
        subscriber.mo149384e(windowBoundaryMainSubscriber);
        windowBoundaryMainSubscriber.m149863d();
        this.f172410d.mo149366f(windowBoundaryMainSubscriber.f172417d);
        this.f171006c.m149379v(windowBoundaryMainSubscriber);
    }
}
