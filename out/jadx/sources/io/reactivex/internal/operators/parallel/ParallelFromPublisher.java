package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class ParallelFromPublisher<T> extends ParallelFlowable<T> {

    /* JADX INFO: renamed from: a */
    final Publisher f174446a;

    /* JADX INFO: renamed from: b */
    final int f174447b;

    /* JADX INFO: renamed from: c */
    final int f174448c;

    /* JADX INFO: loaded from: classes13.dex */
    static final class ParallelDispatcher<T> extends AtomicInteger implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber[] f174449b;

        /* JADX INFO: renamed from: c */
        final AtomicLongArray f174450c;

        /* JADX INFO: renamed from: d */
        final long[] f174451d;

        /* JADX INFO: renamed from: f */
        final int f174452f;

        /* JADX INFO: renamed from: g */
        final int f174453g;

        /* JADX INFO: renamed from: h */
        Subscription f174454h;

        /* JADX INFO: renamed from: i */
        SimpleQueue f174455i;

        /* JADX INFO: renamed from: j */
        Throwable f174456j;

        /* JADX INFO: renamed from: k */
        volatile boolean f174457k;

        /* JADX INFO: renamed from: l */
        int f174458l;

        /* JADX INFO: renamed from: m */
        volatile boolean f174459m;

        /* JADX INFO: renamed from: n */
        final AtomicInteger f174460n = new AtomicInteger();

        /* JADX INFO: renamed from: o */
        int f174461o;

        /* JADX INFO: renamed from: p */
        int f174462p;

        final class RailSubscription implements Subscription {

            /* JADX INFO: renamed from: b */
            final int f174463b;

            /* JADX INFO: renamed from: c */
            final int f174464c;

            RailSubscription(int i3, int i4) {
                this.f174463b = i3;
                this.f174464c = i4;
            }

            @Override // org.reactivestreams.Subscription
            public void cancel() {
                if (ParallelDispatcher.this.f174450c.compareAndSet(this.f174463b + this.f174464c, 0L, 1L)) {
                    ParallelDispatcher parallelDispatcher = ParallelDispatcher.this;
                    int i3 = this.f174464c;
                    parallelDispatcher.m150256a(i3 + i3);
                }
            }

            @Override // org.reactivestreams.Subscription
            public void request(long j3) {
                long j4;
                if (SubscriptionHelper.m150426j(j3)) {
                    AtomicLongArray atomicLongArray = ParallelDispatcher.this.f174450c;
                    do {
                        j4 = atomicLongArray.get(this.f174463b);
                        if (j4 == Long.MAX_VALUE) {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.f174463b, j4, BackpressureHelper.m150440c(j4, j3)));
                    if (ParallelDispatcher.this.f174460n.get() == this.f174464c) {
                        ParallelDispatcher.this.m150257b();
                    }
                }
            }
        }

        ParallelDispatcher(Subscriber[] subscriberArr, int i3) {
            this.f174449b = subscriberArr;
            this.f174452f = i3;
            this.f174453g = i3 - (i3 >> 2);
            int length = subscriberArr.length;
            int i4 = length + length;
            AtomicLongArray atomicLongArray = new AtomicLongArray(i4 + 1);
            this.f174450c = atomicLongArray;
            atomicLongArray.lazySet(i4, length);
            this.f174451d = new long[length];
        }

        /* JADX INFO: renamed from: a */
        void m150256a(int i3) {
            if (this.f174450c.decrementAndGet(i3) == 0) {
                this.f174459m = true;
                this.f174454h.cancel();
                if (getAndIncrement() == 0) {
                    this.f174455i.clear();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m150257b() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.f174462p == 1) {
                m150259d();
            } else {
                m150258c();
            }
        }

        /* JADX INFO: renamed from: c */
        void m150258c() {
            Throwable th;
            SimpleQueue simpleQueue = this.f174455i;
            Subscriber[] subscriberArr = this.f174449b;
            AtomicLongArray atomicLongArray = this.f174450c;
            long[] jArr = this.f174451d;
            int length = jArr.length;
            int i3 = this.f174458l;
            int i4 = this.f174461o;
            int iAddAndGet = 1;
            while (true) {
                int i5 = 0;
                int i6 = 0;
                do {
                    if (this.f174459m) {
                        simpleQueue.clear();
                        return;
                    }
                    boolean z2 = this.f174457k;
                    if (z2 && (th = this.f174456j) != null) {
                        simpleQueue.clear();
                        int length2 = subscriberArr.length;
                        while (i5 < length2) {
                            subscriberArr[i5].onError(th);
                            i5++;
                        }
                        return;
                    }
                    boolean zIsEmpty = simpleQueue.isEmpty();
                    if (z2 && zIsEmpty) {
                        int length3 = subscriberArr.length;
                        while (i5 < length3) {
                            subscriberArr[i5].onComplete();
                            i5++;
                        }
                        return;
                    }
                    if (zIsEmpty) {
                        break;
                    }
                    long j3 = atomicLongArray.get(i3);
                    long j4 = jArr[i3];
                    if (j3 == j4 || atomicLongArray.get(length + i3) != 0) {
                        i6++;
                    } else {
                        try {
                            Object objPoll = simpleQueue.poll();
                            if (objPoll == null) {
                                break;
                            }
                            subscriberArr[i3].onNext(objPoll);
                            jArr[i3] = j4 + 1;
                            i4++;
                            if (i4 == this.f174453g) {
                                this.f174454h.request(i4);
                                i4 = 0;
                            }
                            i6 = 0;
                        } catch (Throwable th2) {
                            Exceptions.m149474b(th2);
                            this.f174454h.cancel();
                            int length4 = subscriberArr.length;
                            while (i5 < length4) {
                                subscriberArr[i5].onError(th2);
                                i5++;
                            }
                            return;
                        }
                    }
                    i3++;
                    if (i3 == length) {
                        i3 = 0;
                    }
                } while (i6 != length);
                int i7 = get();
                if (i7 == iAddAndGet) {
                    this.f174458l = i3;
                    this.f174461o = i4;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i7;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        void m150259d() {
            SimpleQueue simpleQueue = this.f174455i;
            Subscriber[] subscriberArr = this.f174449b;
            AtomicLongArray atomicLongArray = this.f174450c;
            long[] jArr = this.f174451d;
            int length = jArr.length;
            int i3 = this.f174458l;
            int iAddAndGet = 1;
            while (true) {
                int i4 = 0;
                int i5 = 0;
                do {
                    if (this.f174459m) {
                        simpleQueue.clear();
                        return;
                    }
                    if (simpleQueue.isEmpty()) {
                        int length2 = subscriberArr.length;
                        while (i4 < length2) {
                            subscriberArr[i4].onComplete();
                            i4++;
                        }
                        return;
                    }
                    long j3 = atomicLongArray.get(i3);
                    long j4 = jArr[i3];
                    if (j3 == j4 || atomicLongArray.get(length + i3) != 0) {
                        i5++;
                    } else {
                        try {
                            Object objPoll = simpleQueue.poll();
                            if (objPoll == null) {
                                int length3 = subscriberArr.length;
                                while (i4 < length3) {
                                    subscriberArr[i4].onComplete();
                                    i4++;
                                }
                                return;
                            }
                            subscriberArr[i3].onNext(objPoll);
                            jArr[i3] = j4 + 1;
                            i5 = 0;
                        } catch (Throwable th) {
                            Exceptions.m149474b(th);
                            this.f174454h.cancel();
                            int length4 = subscriberArr.length;
                            while (i4 < length4) {
                                subscriberArr[i4].onError(th);
                                i4++;
                            }
                            return;
                        }
                    }
                    i3++;
                    if (i3 == length) {
                        i3 = 0;
                    }
                } while (i5 != length);
                int i6 = get();
                if (i6 == iAddAndGet) {
                    this.f174458l = i3;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i6;
                }
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174454h, subscription)) {
                this.f174454h = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f174462p = iMo149502j;
                        this.f174455i = queueSubscription;
                        this.f174457k = true;
                        m150260f();
                        m150257b();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f174462p = iMo149502j;
                        this.f174455i = queueSubscription;
                        m150260f();
                        subscription.request(this.f174452f);
                        return;
                    }
                }
                this.f174455i = new SpscArrayQueue(this.f174452f);
                m150260f();
                subscription.request(this.f174452f);
            }
        }

        /* JADX INFO: renamed from: f */
        void m150260f() {
            Subscriber[] subscriberArr = this.f174449b;
            int length = subscriberArr.length;
            int i3 = 0;
            while (i3 < length && !this.f174459m) {
                int i4 = i3 + 1;
                this.f174460n.lazySet(i4);
                subscriberArr[i3].mo149384e(new RailSubscription(i3, length));
                i3 = i4;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f174457k = true;
            m150257b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f174456j = th;
            this.f174457k = true;
            m150257b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f174462p != 0 || this.f174455i.offer(obj)) {
                m150257b();
            } else {
                this.f174454h.cancel();
                onError(new MissingBackpressureException("Queue is full?"));
            }
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174447b;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: b */
    public void mo150254b(Subscriber[] subscriberArr) {
        if (m150517c(subscriberArr)) {
            this.f174446a.mo149366f(new ParallelDispatcher(subscriberArr, this.f174448c));
        }
    }
}
