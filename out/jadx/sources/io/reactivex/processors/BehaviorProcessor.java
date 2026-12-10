package io.reactivex.processors;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public final class BehaviorProcessor<T> extends FlowableProcessor<T> {

    /* JADX INFO: renamed from: j */
    static final Object[] f175146j = new Object[0];

    /* JADX INFO: renamed from: k */
    static final BehaviorSubscription[] f175147k = new BehaviorSubscription[0];

    /* JADX INFO: renamed from: l */
    static final BehaviorSubscription[] f175148l = new BehaviorSubscription[0];

    /* JADX INFO: renamed from: c */
    final AtomicReference f175149c;

    /* JADX INFO: renamed from: d */
    final Lock f175150d;

    /* JADX INFO: renamed from: f */
    final Lock f175151f;

    /* JADX INFO: renamed from: g */
    final AtomicReference f175152g;

    /* JADX INFO: renamed from: h */
    final AtomicReference f175153h;

    /* JADX INFO: renamed from: i */
    long f175154i;

    /* JADX INFO: loaded from: classes5.dex */
    static final class BehaviorSubscription<T> extends AtomicLong implements Subscription, AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {

        /* JADX INFO: renamed from: b */
        final Subscriber f175155b;

        /* JADX INFO: renamed from: c */
        final BehaviorProcessor f175156c;

        /* JADX INFO: renamed from: d */
        boolean f175157d;

        /* JADX INFO: renamed from: f */
        boolean f175158f;

        /* JADX INFO: renamed from: g */
        AppendOnlyLinkedArrayList f175159g;

        /* JADX INFO: renamed from: h */
        boolean f175160h;

        /* JADX INFO: renamed from: i */
        volatile boolean f175161i;

        /* JADX INFO: renamed from: j */
        long f175162j;

        BehaviorSubscription(Subscriber subscriber, BehaviorProcessor behaviorProcessor) {
            this.f175155b = subscriber;
            this.f175156c = behaviorProcessor;
        }

        /* JADX INFO: renamed from: a */
        void m150552a() {
            if (this.f175161i) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f175161i) {
                        return;
                    }
                    if (this.f175157d) {
                        return;
                    }
                    BehaviorProcessor behaviorProcessor = this.f175156c;
                    Lock lock = behaviorProcessor.f175150d;
                    lock.lock();
                    this.f175162j = behaviorProcessor.f175154i;
                    Object obj = behaviorProcessor.f175152g.get();
                    lock.unlock();
                    this.f175158f = obj != null;
                    this.f175157d = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    m150553b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m150553b() {
            AppendOnlyLinkedArrayList appendOnlyLinkedArrayList;
            while (!this.f175161i) {
                synchronized (this) {
                    try {
                        appendOnlyLinkedArrayList = this.f175159g;
                        if (appendOnlyLinkedArrayList == null) {
                            this.f175158f = false;
                            return;
                        }
                        this.f175159g = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                appendOnlyLinkedArrayList.m150431d(this);
            }
        }

        /* JADX INFO: renamed from: c */
        void m150554c(Object obj, long j3) {
            if (this.f175161i) {
                return;
            }
            if (!this.f175160h) {
                synchronized (this) {
                    try {
                        if (this.f175161i) {
                            return;
                        }
                        if (this.f175162j == j3) {
                            return;
                        }
                        if (this.f175158f) {
                            AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175159g;
                            if (appendOnlyLinkedArrayList == null) {
                                appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                                this.f175159g = appendOnlyLinkedArrayList;
                            }
                            appendOnlyLinkedArrayList.m150430c(obj);
                            return;
                        }
                        this.f175157d = true;
                        this.f175160h = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f175161i) {
                return;
            }
            this.f175161i = true;
            this.f175156c.m150549B(this);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this, j3);
            }
        }

        @Override // io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate, io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            if (this.f175161i) {
                return true;
            }
            if (NotificationLite.m150479m(obj)) {
                this.f175155b.onComplete();
                return true;
            }
            if (NotificationLite.m150480n(obj)) {
                this.f175155b.onError(NotificationLite.m150477j(obj));
                return true;
            }
            long j3 = get();
            if (j3 == 0) {
                cancel();
                this.f175155b.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                return true;
            }
            this.f175155b.onNext(NotificationLite.m150478k(obj));
            if (j3 == Long.MAX_VALUE) {
                return false;
            }
            decrementAndGet();
            return false;
        }
    }

    /* JADX INFO: renamed from: A */
    boolean m150548A(BehaviorSubscription behaviorSubscription) {
        BehaviorSubscription[] behaviorSubscriptionArr;
        BehaviorSubscription[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = (BehaviorSubscription[]) this.f175149c.get();
            if (behaviorSubscriptionArr == f175148l) {
                return false;
            }
            int length = behaviorSubscriptionArr.length;
            behaviorSubscriptionArr2 = new BehaviorSubscription[length + 1];
            System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr2, 0, length);
            behaviorSubscriptionArr2[length] = behaviorSubscription;
        } while (!AbstractC0565k.m3758a(this.f175149c, behaviorSubscriptionArr, behaviorSubscriptionArr2));
        return true;
    }

    /* JADX INFO: renamed from: B */
    void m150549B(BehaviorSubscription behaviorSubscription) {
        BehaviorSubscription[] behaviorSubscriptionArr;
        BehaviorSubscription[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = (BehaviorSubscription[]) this.f175149c.get();
            int length = behaviorSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (behaviorSubscriptionArr[i3] == behaviorSubscription) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                behaviorSubscriptionArr2 = f175147k;
            } else {
                BehaviorSubscription[] behaviorSubscriptionArr3 = new BehaviorSubscription[length - 1];
                System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr3, 0, i3);
                System.arraycopy(behaviorSubscriptionArr, i3 + 1, behaviorSubscriptionArr3, i3, (length - i3) - 1);
                behaviorSubscriptionArr2 = behaviorSubscriptionArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175149c, behaviorSubscriptionArr, behaviorSubscriptionArr2));
    }

    /* JADX INFO: renamed from: C */
    void m150550C(Object obj) {
        Lock lock = this.f175151f;
        lock.lock();
        this.f175154i++;
        this.f175152g.lazySet(obj);
        lock.unlock();
    }

    /* JADX INFO: renamed from: D */
    BehaviorSubscription[] m150551D(Object obj) {
        BehaviorSubscription[] behaviorSubscriptionArr = (BehaviorSubscription[]) this.f175149c.get();
        BehaviorSubscription[] behaviorSubscriptionArr2 = f175148l;
        if (behaviorSubscriptionArr != behaviorSubscriptionArr2 && (behaviorSubscriptionArr = (BehaviorSubscription[]) this.f175149c.getAndSet(behaviorSubscriptionArr2)) != behaviorSubscriptionArr2) {
            m150550C(obj);
        }
        return behaviorSubscriptionArr;
    }

    @Override // org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (this.f175153h.get() != null) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (AbstractC0565k.m3758a(this.f175153h, null, ExceptionHelper.f175049a)) {
            Object objM150474e = NotificationLite.m150474e();
            for (BehaviorSubscription behaviorSubscription : m150551D(objM150474e)) {
                behaviorSubscription.m150554c(objM150474e, this.f175154i);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!AbstractC0565k.m3758a(this.f175153h, null, th)) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        Object objM150476i = NotificationLite.m150476i(th);
        for (BehaviorSubscription behaviorSubscription : m150551D(objM150476i)) {
            behaviorSubscription.m150554c(objM150476i, this.f175154i);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175153h.get() != null) {
            return;
        }
        Object objM150481p = NotificationLite.m150481p(obj);
        m150550C(objM150481p);
        for (BehaviorSubscription behaviorSubscription : (BehaviorSubscription[]) this.f175149c.get()) {
            behaviorSubscription.m150554c(objM150481p, this.f175154i);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        BehaviorSubscription behaviorSubscription = new BehaviorSubscription(subscriber, this);
        subscriber.mo149384e(behaviorSubscription);
        if (m150548A(behaviorSubscription)) {
            if (behaviorSubscription.f175161i) {
                m150549B(behaviorSubscription);
                return;
            } else {
                behaviorSubscription.m150552a();
                return;
            }
        }
        Throwable th = (Throwable) this.f175153h.get();
        if (th == ExceptionHelper.f175049a) {
            subscriber.onComplete();
        } else {
            subscriber.onError(th);
        }
    }
}
