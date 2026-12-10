package io.reactivex.processors;

import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes13.dex */
public final class UnicastProcessor<T> extends FlowableProcessor<T> {

    /* JADX INFO: renamed from: c */
    final SpscLinkedArrayQueue f175224c;

    /* JADX INFO: renamed from: d */
    final AtomicReference f175225d;

    /* JADX INFO: renamed from: f */
    final boolean f175226f;

    /* JADX INFO: renamed from: g */
    volatile boolean f175227g;

    /* JADX INFO: renamed from: h */
    Throwable f175228h;

    /* JADX INFO: renamed from: i */
    final AtomicReference f175229i;

    /* JADX INFO: renamed from: j */
    volatile boolean f175230j;

    /* JADX INFO: renamed from: k */
    final AtomicBoolean f175231k;

    /* JADX INFO: renamed from: l */
    final BasicIntQueueSubscription f175232l;

    /* JADX INFO: renamed from: m */
    final AtomicLong f175233m;

    /* JADX INFO: renamed from: n */
    boolean f175234n;

    /* JADX INFO: loaded from: classes12.dex */
    final class UnicastQueueSubscription extends BasicIntQueueSubscription<T> {
        UnicastQueueSubscription() {
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (UnicastProcessor.this.f175230j) {
                return;
            }
            UnicastProcessor.this.f175230j = true;
            UnicastProcessor.this.m150584E();
            UnicastProcessor.this.f175229i.lazySet(null);
            if (UnicastProcessor.this.f175232l.getAndIncrement() == 0) {
                UnicastProcessor.this.f175229i.lazySet(null);
                UnicastProcessor unicastProcessor = UnicastProcessor.this;
                if (unicastProcessor.f175234n) {
                    return;
                }
                unicastProcessor.f175224c.clear();
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            UnicastProcessor.this.f175224c.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return UnicastProcessor.this.f175224c.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            UnicastProcessor.this.f175234n = true;
            return 2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            return UnicastProcessor.this.f175224c.poll();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(UnicastProcessor.this.f175233m, j3);
                UnicastProcessor.this.m150585F();
            }
        }
    }

    UnicastProcessor(int i3) {
        this(i3, null, true);
    }

    UnicastProcessor(int i3, Runnable runnable) {
        this(i3, runnable, true);
    }

    UnicastProcessor(int i3, Runnable runnable, boolean z2) {
        this.f175224c = new SpscLinkedArrayQueue(ObjectHelper.m149533e(i3, "capacityHint"));
        this.f175225d = new AtomicReference(runnable);
        this.f175226f = z2;
        this.f175229i = new AtomicReference();
        this.f175231k = new AtomicBoolean();
        this.f175232l = new UnicastQueueSubscription();
        this.f175233m = new AtomicLong();
    }

    /* JADX INFO: renamed from: B */
    public static UnicastProcessor m150580B() {
        return new UnicastProcessor(Flowable.m149361a());
    }

    /* JADX INFO: renamed from: C */
    public static UnicastProcessor m150581C(int i3) {
        return new UnicastProcessor(i3);
    }

    /* JADX INFO: renamed from: D */
    public static UnicastProcessor m150582D(int i3, Runnable runnable) {
        ObjectHelper.m149532d(runnable, "onTerminate");
        return new UnicastProcessor(i3, runnable);
    }

    /* JADX INFO: renamed from: A */
    boolean m150583A(boolean z2, boolean z3, boolean z4, Subscriber subscriber, SpscLinkedArrayQueue spscLinkedArrayQueue) {
        if (this.f175230j) {
            spscLinkedArrayQueue.clear();
            this.f175229i.lazySet(null);
            return true;
        }
        if (!z3) {
            return false;
        }
        if (z2 && this.f175228h != null) {
            spscLinkedArrayQueue.clear();
            this.f175229i.lazySet(null);
            subscriber.onError(this.f175228h);
            return true;
        }
        if (!z4) {
            return false;
        }
        Throwable th = this.f175228h;
        this.f175229i.lazySet(null);
        if (th != null) {
            subscriber.onError(th);
        } else {
            subscriber.onComplete();
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    void m150584E() {
        Runnable runnable = (Runnable) this.f175225d.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: F */
    void m150585F() {
        if (this.f175232l.getAndIncrement() != 0) {
            return;
        }
        Subscriber subscriber = (Subscriber) this.f175229i.get();
        int iAddAndGet = 1;
        while (subscriber == null) {
            iAddAndGet = this.f175232l.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                subscriber = (Subscriber) this.f175229i.get();
            }
        }
        if (this.f175234n) {
            m150586G(subscriber);
        } else {
            m150587H(subscriber);
        }
    }

    /* JADX INFO: renamed from: G */
    void m150586G(Subscriber subscriber) {
        SpscLinkedArrayQueue spscLinkedArrayQueue = this.f175224c;
        boolean z2 = this.f175226f;
        int iAddAndGet = 1;
        while (!this.f175230j) {
            boolean z3 = this.f175227g;
            if (!z2 && z3 && this.f175228h != null) {
                spscLinkedArrayQueue.clear();
                this.f175229i.lazySet(null);
                subscriber.onError(this.f175228h);
                return;
            }
            subscriber.onNext(null);
            if (z3) {
                this.f175229i.lazySet(null);
                Throwable th = this.f175228h;
                if (th != null) {
                    subscriber.onError(th);
                    return;
                } else {
                    subscriber.onComplete();
                    return;
                }
            }
            iAddAndGet = this.f175232l.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        this.f175229i.lazySet(null);
    }

    /* JADX INFO: renamed from: H */
    void m150587H(Subscriber subscriber) {
        long j3;
        SpscLinkedArrayQueue spscLinkedArrayQueue = this.f175224c;
        boolean z2 = !this.f175226f;
        int iAddAndGet = 1;
        do {
            long j4 = this.f175233m.get();
            long j5 = 0;
            while (true) {
                if (j4 == j5) {
                    j3 = j5;
                    break;
                }
                boolean z3 = this.f175227g;
                Object objPoll = spscLinkedArrayQueue.poll();
                boolean z4 = objPoll == null;
                j3 = j5;
                if (m150583A(z2, z3, z4, subscriber, spscLinkedArrayQueue)) {
                    return;
                }
                if (z4) {
                    break;
                }
                subscriber.onNext(objPoll);
                j5 = 1 + j3;
            }
            if (j4 == j5 && m150583A(z2, this.f175227g, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue)) {
                return;
            }
            if (j3 != 0 && j4 != Long.MAX_VALUE) {
                this.f175233m.addAndGet(-j3);
            }
            iAddAndGet = this.f175232l.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (this.f175227g || this.f175230j) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f175227g || this.f175230j) {
            return;
        }
        this.f175227g = true;
        m150584E();
        m150585F();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175227g || this.f175230j) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175228h = th;
        this.f175227g = true;
        m150584E();
        m150585F();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175227g || this.f175230j) {
            return;
        }
        this.f175224c.offer(obj);
        m150585F();
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (this.f175231k.get() || !this.f175231k.compareAndSet(false, true)) {
            EmptySubscription.m150412b(new IllegalStateException("This processor allows only a single Subscriber"), subscriber);
            return;
        }
        subscriber.mo149384e(this.f175232l);
        this.f175229i.set(subscriber);
        if (this.f175230j) {
            this.f175229i.lazySet(null);
        } else {
            m150585F();
        }
    }
}
