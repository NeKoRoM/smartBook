package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Processor;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableWindow<T> extends AbstractFlowableWithUpstream<T, Flowable<T>> {

    /* JADX INFO: renamed from: d */
    final long f172375d;

    /* JADX INFO: renamed from: f */
    final long f172376f;

    /* JADX INFO: renamed from: g */
    final int f172377g;

    /* JADX INFO: loaded from: classes5.dex */
    static final class WindowExactSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final Subscriber f172378b;

        /* JADX INFO: renamed from: c */
        final long f172379c;

        /* JADX INFO: renamed from: d */
        final AtomicBoolean f172380d;

        /* JADX INFO: renamed from: f */
        final int f172381f;

        /* JADX INFO: renamed from: g */
        long f172382g;

        /* JADX INFO: renamed from: h */
        Subscription f172383h;

        /* JADX INFO: renamed from: i */
        UnicastProcessor f172384i;

        WindowExactSubscriber(Subscriber subscriber, long j3, int i3) {
            super(1);
            this.f172378b = subscriber;
            this.f172379c = j3;
            this.f172380d = new AtomicBoolean();
            this.f172381f = i3;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f172380d.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172383h, subscription)) {
                this.f172383h = subscription;
                this.f172378b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            UnicastProcessor unicastProcessor = this.f172384i;
            if (unicastProcessor != null) {
                this.f172384i = null;
                unicastProcessor.onComplete();
            }
            this.f172378b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            UnicastProcessor unicastProcessor = this.f172384i;
            if (unicastProcessor != null) {
                this.f172384i = null;
                unicastProcessor.onError(th);
            }
            this.f172378b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            long j3 = this.f172382g;
            UnicastProcessor unicastProcessorM150582D = this.f172384i;
            if (j3 == 0) {
                getAndIncrement();
                unicastProcessorM150582D = UnicastProcessor.m150582D(this.f172381f, this);
                this.f172384i = unicastProcessorM150582D;
                this.f172378b.onNext(unicastProcessorM150582D);
            }
            long j4 = j3 + 1;
            unicastProcessorM150582D.onNext(obj);
            if (j4 != this.f172379c) {
                this.f172382g = j4;
                return;
            }
            this.f172382g = 0L;
            this.f172384i = null;
            unicastProcessorM150582D.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                this.f172383h.request(BackpressureHelper.m150441d(this.f172379c, j3));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f172383h.cancel();
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class WindowOverlapSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final Subscriber f172385b;

        /* JADX INFO: renamed from: c */
        final SpscLinkedArrayQueue f172386c;

        /* JADX INFO: renamed from: d */
        final long f172387d;

        /* JADX INFO: renamed from: f */
        final long f172388f;

        /* JADX INFO: renamed from: g */
        final ArrayDeque f172389g;

        /* JADX INFO: renamed from: h */
        final AtomicBoolean f172390h;

        /* JADX INFO: renamed from: i */
        final AtomicBoolean f172391i;

        /* JADX INFO: renamed from: j */
        final AtomicLong f172392j;

        /* JADX INFO: renamed from: k */
        final AtomicInteger f172393k;

        /* JADX INFO: renamed from: l */
        final int f172394l;

        /* JADX INFO: renamed from: m */
        long f172395m;

        /* JADX INFO: renamed from: n */
        long f172396n;

        /* JADX INFO: renamed from: o */
        Subscription f172397o;

        /* JADX INFO: renamed from: p */
        volatile boolean f172398p;

        /* JADX INFO: renamed from: q */
        Throwable f172399q;

        /* JADX INFO: renamed from: r */
        volatile boolean f172400r;

        WindowOverlapSubscriber(Subscriber subscriber, long j3, long j4, int i3) {
            super(1);
            this.f172385b = subscriber;
            this.f172387d = j3;
            this.f172388f = j4;
            this.f172386c = new SpscLinkedArrayQueue(i3);
            this.f172389g = new ArrayDeque();
            this.f172390h = new AtomicBoolean();
            this.f172391i = new AtomicBoolean();
            this.f172392j = new AtomicLong();
            this.f172393k = new AtomicInteger();
            this.f172394l = i3;
        }

        /* JADX INFO: renamed from: a */
        boolean m149858a(boolean z2, boolean z3, Subscriber subscriber, SpscLinkedArrayQueue spscLinkedArrayQueue) {
            if (this.f172400r) {
                spscLinkedArrayQueue.clear();
                return true;
            }
            if (!z2) {
                return false;
            }
            Throwable th = this.f172399q;
            if (th != null) {
                spscLinkedArrayQueue.clear();
                subscriber.onError(th);
                return true;
            }
            if (!z3) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        /* JADX INFO: renamed from: b */
        void m149859b() {
            if (this.f172393k.getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172385b;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f172386c;
            int iAddAndGet = 1;
            do {
                long j3 = this.f172392j.get();
                long j4 = 0;
                while (j4 != j3) {
                    boolean z2 = this.f172398p;
                    UnicastProcessor unicastProcessor = (UnicastProcessor) spscLinkedArrayQueue.poll();
                    boolean z3 = unicastProcessor == null;
                    if (m149858a(z2, z3, subscriber, spscLinkedArrayQueue)) {
                        return;
                    }
                    if (z3) {
                        break;
                    }
                    subscriber.onNext(unicastProcessor);
                    j4++;
                }
                if (j4 == j3 && m149858a(this.f172398p, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue)) {
                    return;
                }
                if (j4 != 0 && j3 != Long.MAX_VALUE) {
                    this.f172392j.addAndGet(-j4);
                }
                iAddAndGet = this.f172393k.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172400r = true;
            if (this.f172390h.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172397o, subscription)) {
                this.f172397o = subscription;
                this.f172385b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172398p) {
                return;
            }
            Iterator it = this.f172389g.iterator();
            while (it.hasNext()) {
                ((Processor) it.next()).onComplete();
            }
            this.f172389g.clear();
            this.f172398p = true;
            m149859b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172398p) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            Iterator it = this.f172389g.iterator();
            while (it.hasNext()) {
                ((Processor) it.next()).onError(th);
            }
            this.f172389g.clear();
            this.f172399q = th;
            this.f172398p = true;
            m149859b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172398p) {
                return;
            }
            long j3 = this.f172395m;
            if (j3 == 0 && !this.f172400r) {
                getAndIncrement();
                UnicastProcessor unicastProcessorM150582D = UnicastProcessor.m150582D(this.f172394l, this);
                this.f172389g.offer(unicastProcessorM150582D);
                this.f172386c.offer(unicastProcessorM150582D);
                m149859b();
            }
            long j4 = j3 + 1;
            Iterator it = this.f172389g.iterator();
            while (it.hasNext()) {
                ((Processor) it.next()).onNext(obj);
            }
            long j5 = this.f172396n + 1;
            if (j5 == this.f172387d) {
                this.f172396n = j5 - this.f172388f;
                Processor processor = (Processor) this.f172389g.poll();
                if (processor != null) {
                    processor.onComplete();
                }
            } else {
                this.f172396n = j5;
            }
            if (j4 == this.f172388f) {
                this.f172395m = 0L;
            } else {
                this.f172395m = j4;
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172392j, j3);
                if (this.f172391i.get() || !this.f172391i.compareAndSet(false, true)) {
                    this.f172397o.request(BackpressureHelper.m150441d(this.f172388f, j3));
                } else {
                    this.f172397o.request(BackpressureHelper.m150440c(this.f172387d, BackpressureHelper.m150441d(this.f172388f, j3 - 1)));
                }
                m149859b();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f172397o.cancel();
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class WindowSkipSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final Subscriber f172401b;

        /* JADX INFO: renamed from: c */
        final long f172402c;

        /* JADX INFO: renamed from: d */
        final long f172403d;

        /* JADX INFO: renamed from: f */
        final AtomicBoolean f172404f;

        /* JADX INFO: renamed from: g */
        final AtomicBoolean f172405g;

        /* JADX INFO: renamed from: h */
        final int f172406h;

        /* JADX INFO: renamed from: i */
        long f172407i;

        /* JADX INFO: renamed from: j */
        Subscription f172408j;

        /* JADX INFO: renamed from: k */
        UnicastProcessor f172409k;

        WindowSkipSubscriber(Subscriber subscriber, long j3, long j4, int i3) {
            super(1);
            this.f172401b = subscriber;
            this.f172402c = j3;
            this.f172403d = j4;
            this.f172404f = new AtomicBoolean();
            this.f172405g = new AtomicBoolean();
            this.f172406h = i3;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f172404f.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172408j, subscription)) {
                this.f172408j = subscription;
                this.f172401b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            UnicastProcessor unicastProcessor = this.f172409k;
            if (unicastProcessor != null) {
                this.f172409k = null;
                unicastProcessor.onComplete();
            }
            this.f172401b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            UnicastProcessor unicastProcessor = this.f172409k;
            if (unicastProcessor != null) {
                this.f172409k = null;
                unicastProcessor.onError(th);
            }
            this.f172401b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            long j3 = this.f172407i;
            UnicastProcessor unicastProcessorM150582D = this.f172409k;
            if (j3 == 0) {
                getAndIncrement();
                unicastProcessorM150582D = UnicastProcessor.m150582D(this.f172406h, this);
                this.f172409k = unicastProcessorM150582D;
                this.f172401b.onNext(unicastProcessorM150582D);
            }
            long j4 = j3 + 1;
            if (unicastProcessorM150582D != null) {
                unicastProcessorM150582D.onNext(obj);
            }
            if (j4 == this.f172402c) {
                this.f172409k = null;
                unicastProcessorM150582D.onComplete();
            }
            if (j4 == this.f172403d) {
                this.f172407i = 0L;
            } else {
                this.f172407i = j4;
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                if (this.f172405g.get() || !this.f172405g.compareAndSet(false, true)) {
                    this.f172408j.request(BackpressureHelper.m150441d(this.f172403d, j3));
                } else {
                    this.f172408j.request(BackpressureHelper.m150440c(BackpressureHelper.m150441d(this.f172402c, j3), BackpressureHelper.m150441d(this.f172403d - this.f172402c, j3 - 1)));
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f172408j.cancel();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        long j3 = this.f172376f;
        long j4 = this.f172375d;
        if (j3 == j4) {
            this.f171006c.m149379v(new WindowExactSubscriber(subscriber, this.f172375d, this.f172377g));
        } else if (j3 > j4) {
            this.f171006c.m149379v(new WindowSkipSubscriber(subscriber, this.f172375d, this.f172376f, this.f172377g));
        } else {
            this.f171006c.m149379v(new WindowOverlapSubscriber(subscriber, this.f172375d, this.f172376f, this.f172377g));
        }
    }
}
