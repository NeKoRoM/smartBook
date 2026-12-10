package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowableWindowBoundarySupplier<T, B> extends AbstractFlowableWithUpstream<T, Flowable<T>> {

    /* JADX INFO: renamed from: d */
    final Callable f172445d;

    /* JADX INFO: renamed from: f */
    final int f172446f;

    /* JADX INFO: loaded from: classes14.dex */
    static final class WindowBoundaryInnerSubscriber<T, B> extends DisposableSubscriber<B> {

        /* JADX INFO: renamed from: c */
        final WindowBoundaryMainSubscriber f172447c;

        /* JADX INFO: renamed from: d */
        boolean f172448d;

        WindowBoundaryInnerSubscriber(WindowBoundaryMainSubscriber windowBoundaryMainSubscriber) {
            this.f172447c = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172448d) {
                return;
            }
            this.f172448d = true;
            this.f172447c.m149870c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172448d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172448d = true;
                this.f172447c.m149871d(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172448d) {
                return;
            }
            this.f172448d = true;
            dispose();
            this.f172447c.m149872f(this);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: p */
        static final WindowBoundaryInnerSubscriber f172449p = new WindowBoundaryInnerSubscriber(null);

        /* JADX INFO: renamed from: q */
        static final Object f172450q = new Object();

        /* JADX INFO: renamed from: b */
        final Subscriber f172451b;

        /* JADX INFO: renamed from: c */
        final int f172452c;

        /* JADX INFO: renamed from: j */
        final Callable f172458j;

        /* JADX INFO: renamed from: l */
        Subscription f172460l;

        /* JADX INFO: renamed from: m */
        volatile boolean f172461m;

        /* JADX INFO: renamed from: n */
        UnicastProcessor f172462n;

        /* JADX INFO: renamed from: o */
        long f172463o;

        /* JADX INFO: renamed from: d */
        final AtomicReference f172453d = new AtomicReference();

        /* JADX INFO: renamed from: f */
        final AtomicInteger f172454f = new AtomicInteger(1);

        /* JADX INFO: renamed from: g */
        final MpscLinkedQueue f172455g = new MpscLinkedQueue();

        /* JADX INFO: renamed from: h */
        final AtomicThrowable f172456h = new AtomicThrowable();

        /* JADX INFO: renamed from: i */
        final AtomicBoolean f172457i = new AtomicBoolean();

        /* JADX INFO: renamed from: k */
        final AtomicLong f172459k = new AtomicLong();

        WindowBoundaryMainSubscriber(Subscriber subscriber, int i3, Callable callable) {
            this.f172451b = subscriber;
            this.f172452c = i3;
            this.f172458j = callable;
        }

        /* JADX INFO: renamed from: a */
        void m149868a() {
            AtomicReference atomicReference = this.f172453d;
            WindowBoundaryInnerSubscriber windowBoundaryInnerSubscriber = f172449p;
            Disposable disposable = (Disposable) atomicReference.getAndSet(windowBoundaryInnerSubscriber);
            if (disposable == null || disposable == windowBoundaryInnerSubscriber) {
                return;
            }
            disposable.dispose();
        }

        /* JADX INFO: renamed from: b */
        void m149869b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172451b;
            MpscLinkedQueue mpscLinkedQueue = this.f172455g;
            AtomicThrowable atomicThrowable = this.f172456h;
            long j3 = this.f172463o;
            int iAddAndGet = 1;
            while (this.f172454f.get() != 0) {
                UnicastProcessor unicastProcessor = this.f172462n;
                boolean z2 = this.f172461m;
                if (z2 && atomicThrowable.get() != null) {
                    mpscLinkedQueue.clear();
                    Throwable thM150437b = atomicThrowable.m150437b();
                    if (unicastProcessor != null) {
                        this.f172462n = null;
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
                            this.f172462n = null;
                            unicastProcessor.onComplete();
                        }
                        subscriber.onComplete();
                        return;
                    }
                    if (unicastProcessor != null) {
                        this.f172462n = null;
                        unicastProcessor.onError(thM150437b2);
                    }
                    subscriber.onError(thM150437b2);
                    return;
                }
                if (z3) {
                    this.f172463o = j3;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != f172450q) {
                    unicastProcessor.onNext(objPoll);
                } else {
                    if (unicastProcessor != null) {
                        this.f172462n = null;
                        unicastProcessor.onComplete();
                    }
                    if (!this.f172457i.get()) {
                        if (j3 != this.f172459k.get()) {
                            UnicastProcessor unicastProcessorM150582D = UnicastProcessor.m150582D(this.f172452c, this);
                            this.f172462n = unicastProcessorM150582D;
                            this.f172454f.getAndIncrement();
                            try {
                                Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f172458j.call(), "The other Callable returned a null Publisher");
                                WindowBoundaryInnerSubscriber windowBoundaryInnerSubscriber = new WindowBoundaryInnerSubscriber(this);
                                if (AbstractC0565k.m3758a(this.f172453d, null, windowBoundaryInnerSubscriber)) {
                                    publisher.mo149366f(windowBoundaryInnerSubscriber);
                                    j3++;
                                    subscriber.onNext(unicastProcessorM150582D);
                                }
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                atomicThrowable.m150436a(th);
                                this.f172461m = true;
                            }
                        } else {
                            this.f172460l.cancel();
                            m149868a();
                            atomicThrowable.m150436a(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                            this.f172461m = true;
                        }
                    }
                }
            }
            mpscLinkedQueue.clear();
            this.f172462n = null;
        }

        /* JADX INFO: renamed from: c */
        void m149870c() {
            this.f172460l.cancel();
            this.f172461m = true;
            m149869b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f172457i.compareAndSet(false, true)) {
                m149868a();
                if (this.f172454f.decrementAndGet() == 0) {
                    this.f172460l.cancel();
                }
            }
        }

        /* JADX INFO: renamed from: d */
        void m149871d(Throwable th) {
            this.f172460l.cancel();
            if (!this.f172456h.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172461m = true;
                m149869b();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172460l, subscription)) {
                this.f172460l = subscription;
                this.f172451b.mo149384e(this);
                this.f172455g.offer(f172450q);
                m149869b();
                subscription.request(Long.MAX_VALUE);
            }
        }

        /* JADX INFO: renamed from: f */
        void m149872f(WindowBoundaryInnerSubscriber windowBoundaryInnerSubscriber) {
            AbstractC0565k.m3758a(this.f172453d, windowBoundaryInnerSubscriber, null);
            this.f172455g.offer(f172450q);
            m149869b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            m149868a();
            this.f172461m = true;
            m149869b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            m149868a();
            if (!this.f172456h.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172461m = true;
                m149869b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172455g.offer(obj);
            m149869b();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            BackpressureHelper.m150438a(this.f172459k, j3);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f172454f.decrementAndGet() == 0) {
                this.f172460l.cancel();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new WindowBoundaryMainSubscriber(subscriber, this.f172446f, this.f172445d));
    }
}
