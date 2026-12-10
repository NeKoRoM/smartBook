package io.reactivex.processors;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes7.dex */
@SchedulerSupport
@BackpressureSupport
public final class MulticastProcessor<T> extends FlowableProcessor<T> {

    /* JADX INFO: renamed from: p */
    static final MulticastSubscription[] f175163p = new MulticastSubscription[0];

    /* JADX INFO: renamed from: q */
    static final MulticastSubscription[] f175164q = new MulticastSubscription[0];

    /* JADX INFO: renamed from: c */
    final AtomicInteger f175165c;

    /* JADX INFO: renamed from: d */
    final AtomicReference f175166d;

    /* JADX INFO: renamed from: f */
    final AtomicReference f175167f;

    /* JADX INFO: renamed from: g */
    final AtomicBoolean f175168g;

    /* JADX INFO: renamed from: h */
    final int f175169h;

    /* JADX INFO: renamed from: i */
    final int f175170i;

    /* JADX INFO: renamed from: j */
    final boolean f175171j;

    /* JADX INFO: renamed from: k */
    volatile SimpleQueue f175172k;

    /* JADX INFO: renamed from: l */
    volatile boolean f175173l;

    /* JADX INFO: renamed from: m */
    volatile Throwable f175174m;

    /* JADX INFO: renamed from: n */
    int f175175n;

    /* JADX INFO: renamed from: o */
    int f175176o;

    static final class MulticastSubscription<T> extends AtomicLong implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f175177b;

        /* JADX INFO: renamed from: c */
        final MulticastProcessor f175178c;

        /* JADX INFO: renamed from: d */
        long f175179d;

        MulticastSubscription(Subscriber subscriber, MulticastProcessor multicastProcessor) {
            this.f175177b = subscriber;
            this.f175178c = multicastProcessor;
        }

        /* JADX INFO: renamed from: a */
        void m150559a() {
            if (get() != Long.MIN_VALUE) {
                this.f175177b.onComplete();
            }
        }

        /* JADX INFO: renamed from: b */
        void m150560b(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.f175177b.onError(th);
            }
        }

        /* JADX INFO: renamed from: c */
        void m150561c(Object obj) {
            if (get() != Long.MIN_VALUE) {
                this.f175179d++;
                this.f175177b.onNext(obj);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f175178c.m150558C(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            long j4;
            long j5;
            if (SubscriptionHelper.m150426j(j3)) {
                do {
                    j4 = get();
                    if (j4 == Long.MIN_VALUE) {
                        return;
                    }
                    if (j4 == Long.MAX_VALUE) {
                        return;
                    } else {
                        j5 = j4 + j3;
                    }
                } while (!compareAndSet(j4, j5 >= 0 ? j5 : Long.MAX_VALUE));
                this.f175178c.m150557B();
            }
        }
    }

    /* JADX INFO: renamed from: A */
    boolean m150556A(MulticastSubscription multicastSubscription) {
        MulticastSubscription[] multicastSubscriptionArr;
        MulticastSubscription[] multicastSubscriptionArr2;
        do {
            multicastSubscriptionArr = (MulticastSubscription[]) this.f175167f.get();
            if (multicastSubscriptionArr == f175164q) {
                return false;
            }
            int length = multicastSubscriptionArr.length;
            multicastSubscriptionArr2 = new MulticastSubscription[length + 1];
            System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
            multicastSubscriptionArr2[length] = multicastSubscription;
        } while (!AbstractC0565k.m3758a(this.f175167f, multicastSubscriptionArr, multicastSubscriptionArr2));
        return true;
    }

    /* JADX INFO: renamed from: B */
    void m150557B() {
        Object objPoll;
        if (this.f175165c.getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference = this.f175167f;
        int i3 = this.f175175n;
        int i4 = this.f175170i;
        int i5 = this.f175176o;
        int iAddAndGet = 1;
        while (true) {
            SimpleQueue simpleQueue = this.f175172k;
            if (simpleQueue != null) {
                MulticastSubscription[] multicastSubscriptionArr = (MulticastSubscription[]) atomicReference.get();
                if (multicastSubscriptionArr.length != 0) {
                    int length = multicastSubscriptionArr.length;
                    long j3 = -1;
                    long jMin = -1;
                    int i6 = 0;
                    while (i6 < length) {
                        MulticastSubscription multicastSubscription = multicastSubscriptionArr[i6];
                        long j4 = multicastSubscription.get();
                        if (j4 >= 0) {
                            jMin = jMin == j3 ? j4 - multicastSubscription.f175179d : Math.min(jMin, j4 - multicastSubscription.f175179d);
                        }
                        i6++;
                        j3 = -1;
                    }
                    int i7 = i3;
                    while (true) {
                        if (jMin > 0) {
                            MulticastSubscription[] multicastSubscriptionArr2 = (MulticastSubscription[]) atomicReference.get();
                            if (multicastSubscriptionArr2 == f175164q) {
                                simpleQueue.clear();
                                return;
                            }
                            if (multicastSubscriptionArr == multicastSubscriptionArr2) {
                                boolean z2 = this.f175173l;
                                try {
                                    objPoll = simpleQueue.poll();
                                } catch (Throwable th) {
                                    Exceptions.m149474b(th);
                                    SubscriptionHelper.m150419a(this.f175166d);
                                    this.f175174m = th;
                                    this.f175173l = true;
                                    objPoll = null;
                                    z2 = true;
                                }
                                boolean z3 = objPoll == null;
                                if (z2 && z3) {
                                    Throwable th2 = this.f175174m;
                                    if (th2 != null) {
                                        for (MulticastSubscription multicastSubscription2 : (MulticastSubscription[]) atomicReference.getAndSet(f175164q)) {
                                            multicastSubscription2.m150560b(th2);
                                        }
                                        return;
                                    }
                                    for (MulticastSubscription multicastSubscription3 : (MulticastSubscription[]) atomicReference.getAndSet(f175164q)) {
                                        multicastSubscription3.m150559a();
                                    }
                                    return;
                                }
                                if (!z3) {
                                    for (MulticastSubscription multicastSubscription4 : multicastSubscriptionArr) {
                                        multicastSubscription4.m150561c(objPoll);
                                    }
                                    jMin--;
                                    if (i5 != 1 && (i7 = i7 + 1) == i4) {
                                        ((Subscription) this.f175166d.get()).request(i4);
                                        i7 = 0;
                                    }
                                }
                            }
                            i3 = i7;
                        }
                        if (jMin == 0) {
                            MulticastSubscription[] multicastSubscriptionArr3 = (MulticastSubscription[]) atomicReference.get();
                            MulticastSubscription[] multicastSubscriptionArr4 = f175164q;
                            if (multicastSubscriptionArr3 == multicastSubscriptionArr4) {
                                simpleQueue.clear();
                                return;
                            }
                            if (multicastSubscriptionArr != multicastSubscriptionArr3) {
                                i3 = i7;
                            } else if (this.f175173l && simpleQueue.isEmpty()) {
                                Throwable th3 = this.f175174m;
                                if (th3 != null) {
                                    for (MulticastSubscription multicastSubscription5 : (MulticastSubscription[]) atomicReference.getAndSet(multicastSubscriptionArr4)) {
                                        multicastSubscription5.m150560b(th3);
                                    }
                                    return;
                                }
                                for (MulticastSubscription multicastSubscription6 : (MulticastSubscription[]) atomicReference.getAndSet(multicastSubscriptionArr4)) {
                                    multicastSubscription6.m150559a();
                                }
                                return;
                            }
                        }
                        i3 = i7;
                    }
                }
            }
            this.f175175n = i3;
            iAddAndGet = this.f175165c.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    void m150558C(MulticastSubscription multicastSubscription) {
        while (true) {
            MulticastSubscription[] multicastSubscriptionArr = (MulticastSubscription[]) this.f175167f.get();
            int length = multicastSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (multicastSubscriptionArr[i3] == multicastSubscription) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length != 1) {
                MulticastSubscription[] multicastSubscriptionArr2 = new MulticastSubscription[length - 1];
                System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, i3);
                System.arraycopy(multicastSubscriptionArr, i3 + 1, multicastSubscriptionArr2, i3, (length - i3) - 1);
                if (AbstractC0565k.m3758a(this.f175167f, multicastSubscriptionArr, multicastSubscriptionArr2)) {
                    return;
                }
            } else if (this.f175171j) {
                if (AbstractC0565k.m3758a(this.f175167f, multicastSubscriptionArr, f175164q)) {
                    SubscriptionHelper.m150419a(this.f175166d);
                    this.f175168g.set(true);
                    return;
                }
            } else if (AbstractC0565k.m3758a(this.f175167f, multicastSubscriptionArr, f175163p)) {
                return;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150424g(this.f175166d, subscription)) {
            if (subscription instanceof QueueSubscription) {
                QueueSubscription queueSubscription = (QueueSubscription) subscription;
                int iMo149502j = queueSubscription.mo149502j(3);
                if (iMo149502j == 1) {
                    this.f175176o = iMo149502j;
                    this.f175172k = queueSubscription;
                    this.f175173l = true;
                    m150557B();
                    return;
                }
                if (iMo149502j == 2) {
                    this.f175176o = iMo149502j;
                    this.f175172k = queueSubscription;
                    subscription.request(this.f175169h);
                    return;
                }
            }
            this.f175172k = new SpscArrayQueue(this.f175169h);
            subscription.request(this.f175169h);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f175168g.compareAndSet(false, true)) {
            this.f175173l = true;
            m150557B();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f175168g.compareAndSet(false, true)) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175174m = th;
        this.f175173l = true;
        m150557B();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        if (this.f175168g.get()) {
            return;
        }
        if (this.f175176o == 0) {
            ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            if (!this.f175172k.offer(obj)) {
                SubscriptionHelper.m150419a(this.f175166d);
                onError(new MissingBackpressureException());
                return;
            }
        }
        m150557B();
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        Throwable th;
        MulticastSubscription multicastSubscription = new MulticastSubscription(subscriber, this);
        subscriber.mo149384e(multicastSubscription);
        if (m150556A(multicastSubscription)) {
            if (multicastSubscription.get() == Long.MIN_VALUE) {
                m150558C(multicastSubscription);
                return;
            } else {
                m150557B();
                return;
            }
        }
        if ((this.f175168g.get() || !this.f175171j) && (th = this.f175174m) != null) {
            subscriber.onError(th);
        } else {
            subscriber.onComplete();
        }
    }
}
