package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class ParallelJoin<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final ParallelFlowable f174466c;

    /* JADX INFO: renamed from: d */
    final int f174467d;

    /* JADX INFO: renamed from: f */
    final boolean f174468f;

    /* JADX INFO: loaded from: classes10.dex */
    static final class JoinInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final JoinSubscriptionBase f174469b;

        /* JADX INFO: renamed from: c */
        final int f174470c;

        /* JADX INFO: renamed from: d */
        final int f174471d;

        /* JADX INFO: renamed from: f */
        long f174472f;

        /* JADX INFO: renamed from: g */
        volatile SimplePlainQueue f174473g;

        JoinInnerSubscriber(JoinSubscriptionBase joinSubscriptionBase, int i3) {
            this.f174469b = joinSubscriptionBase;
            this.f174470c = i3;
            this.f174471d = i3 - (i3 >> 2);
        }

        /* JADX INFO: renamed from: a */
        public boolean m150261a() {
            return SubscriptionHelper.m150419a(this);
        }

        /* JADX INFO: renamed from: b */
        SimplePlainQueue m150262b() {
            SimplePlainQueue simplePlainQueue = this.f174473g;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.f174470c);
            this.f174473g = spscArrayQueue;
            return spscArrayQueue;
        }

        /* JADX INFO: renamed from: c */
        public void m150263c(long j3) {
            long j4 = this.f174472f + j3;
            if (j4 < this.f174471d) {
                this.f174472f = j4;
            } else {
                this.f174472f = 0L;
                get().request(j4);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m150264d() {
            long j3 = this.f174472f + 1;
            if (j3 != this.f174471d) {
                this.f174472f = j3;
            } else {
                this.f174472f = 0L;
                get().request(j3);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this, subscription, this.f174470c);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f174469b.mo150266d();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f174469b.mo150267e(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f174469b.mo150268f(this, obj);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class JoinSubscription<T> extends JoinSubscriptionBase<T> {
        JoinSubscription(Subscriber subscriber, int i3, int i4) {
            super(subscriber, i3, i4);
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* JADX INFO: renamed from: c */
        void mo150265c() {
            if (getAndIncrement() != 0) {
                return;
            }
            m150269g();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* JADX INFO: renamed from: d */
        public void mo150266d() {
            this.f174479h.decrementAndGet();
            mo150265c();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* JADX INFO: renamed from: e */
        public void mo150267e(Throwable th) {
            if (this.f174476d.compareAndSet(null, th)) {
                m150270a();
                mo150265c();
            } else if (th != this.f174476d.get()) {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* JADX INFO: renamed from: f */
        public void mo150268f(JoinInnerSubscriber joinInnerSubscriber, Object obj) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.f174477f.get() != 0) {
                    this.f174474b.onNext(obj);
                    if (this.f174477f.get() != Long.MAX_VALUE) {
                        this.f174477f.decrementAndGet();
                    }
                    joinInnerSubscriber.m150263c(1L);
                } else if (!joinInnerSubscriber.m150262b().offer(obj)) {
                    m150270a();
                    MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Queue full?!");
                    if (this.f174476d.compareAndSet(null, missingBackpressureException)) {
                        this.f174474b.onError(missingBackpressureException);
                        return;
                    } else {
                        RxJavaPlugins.m150538s(missingBackpressureException);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!joinInnerSubscriber.m150262b().offer(obj)) {
                m150270a();
                mo150267e(new MissingBackpressureException("Queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            m150269g();
        }

        /* JADX INFO: renamed from: g */
        void m150269g() {
            boolean z2;
            Object objPoll;
            JoinInnerSubscriber[] joinInnerSubscriberArr = this.f174475c;
            int length = joinInnerSubscriberArr.length;
            Subscriber subscriber = this.f174474b;
            int i3 = 1;
            while (true) {
                long j3 = this.f174477f.get();
                long j4 = 0;
                while (j4 != j3) {
                    if (this.f174478g) {
                        m150271b();
                        return;
                    }
                    Throwable th = this.f174476d.get();
                    if (th != null) {
                        m150271b();
                        subscriber.onError(th);
                        return;
                    }
                    boolean z3 = this.f174479h.get() == 0;
                    boolean z4 = true;
                    for (JoinInnerSubscriber joinInnerSubscriber : joinInnerSubscriberArr) {
                        SimplePlainQueue simplePlainQueue = joinInnerSubscriber.f174473g;
                        if (simplePlainQueue != null && (objPoll = simplePlainQueue.poll()) != null) {
                            subscriber.onNext(objPoll);
                            joinInnerSubscriber.m150264d();
                            j4++;
                            if (j4 == j3) {
                                break;
                            } else {
                                z4 = false;
                            }
                        }
                    }
                    if (!z3 || !z4) {
                        if (z4) {
                            break;
                        }
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                if (j4 == j3) {
                    if (this.f174478g) {
                        m150271b();
                        return;
                    }
                    Throwable th2 = this.f174476d.get();
                    if (th2 != null) {
                        m150271b();
                        subscriber.onError(th2);
                        return;
                    }
                    boolean z5 = this.f174479h.get() == 0;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            z2 = true;
                            break;
                        }
                        SimplePlainQueue simplePlainQueue2 = joinInnerSubscriberArr[i4].f174473g;
                        if (simplePlainQueue2 != null && !simplePlainQueue2.isEmpty()) {
                            z2 = false;
                            break;
                        }
                        i4++;
                    }
                    if (z5 && z2) {
                        subscriber.onComplete();
                        return;
                    }
                }
                if (j4 != 0 && j3 != Long.MAX_VALUE) {
                    this.f174477f.addAndGet(-j4);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i3 && (iAddAndGet = addAndGet(-i3)) == 0) {
                    return;
                } else {
                    i3 = iAddAndGet;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static abstract class JoinSubscriptionBase<T> extends AtomicInteger implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f174474b;

        /* JADX INFO: renamed from: c */
        final JoinInnerSubscriber[] f174475c;

        /* JADX INFO: renamed from: g */
        volatile boolean f174478g;

        /* JADX INFO: renamed from: d */
        final AtomicThrowable f174476d = new AtomicThrowable();

        /* JADX INFO: renamed from: f */
        final AtomicLong f174477f = new AtomicLong();

        /* JADX INFO: renamed from: h */
        final AtomicInteger f174479h = new AtomicInteger();

        JoinSubscriptionBase(Subscriber subscriber, int i3, int i4) {
            this.f174474b = subscriber;
            JoinInnerSubscriber[] joinInnerSubscriberArr = new JoinInnerSubscriber[i3];
            for (int i5 = 0; i5 < i3; i5++) {
                joinInnerSubscriberArr[i5] = new JoinInnerSubscriber(this, i4);
            }
            this.f174475c = joinInnerSubscriberArr;
            this.f174479h.lazySet(i3);
        }

        /* JADX INFO: renamed from: a */
        void m150270a() {
            for (JoinInnerSubscriber joinInnerSubscriber : this.f174475c) {
                joinInnerSubscriber.m150261a();
            }
        }

        /* JADX INFO: renamed from: b */
        void m150271b() {
            for (JoinInnerSubscriber joinInnerSubscriber : this.f174475c) {
                joinInnerSubscriber.f174473g = null;
            }
        }

        /* JADX INFO: renamed from: c */
        abstract void mo150265c();

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f174478g) {
                return;
            }
            this.f174478g = true;
            m150270a();
            if (getAndIncrement() == 0) {
                m150271b();
            }
        }

        /* JADX INFO: renamed from: d */
        abstract void mo150266d();

        /* JADX INFO: renamed from: e */
        abstract void mo150267e(Throwable th);

        /* JADX INFO: renamed from: f */
        abstract void mo150268f(JoinInnerSubscriber joinInnerSubscriber, Object obj);

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f174477f, j3);
                mo150265c();
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class JoinSubscriptionDelayError<T> extends JoinSubscriptionBase<T> {
        JoinSubscriptionDelayError(Subscriber subscriber, int i3, int i4) {
            super(subscriber, i3, i4);
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* JADX INFO: renamed from: c */
        void mo150265c() {
            if (getAndIncrement() != 0) {
                return;
            }
            m150272g();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* JADX INFO: renamed from: d */
        void mo150266d() {
            this.f174479h.decrementAndGet();
            mo150265c();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* JADX INFO: renamed from: e */
        void mo150267e(Throwable th) {
            this.f174476d.m150436a(th);
            this.f174479h.decrementAndGet();
            mo150265c();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* JADX INFO: renamed from: f */
        void mo150268f(JoinInnerSubscriber joinInnerSubscriber, Object obj) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.f174477f.get() != 0) {
                    this.f174474b.onNext(obj);
                    if (this.f174477f.get() != Long.MAX_VALUE) {
                        this.f174477f.decrementAndGet();
                    }
                    joinInnerSubscriber.m150263c(1L);
                } else if (!joinInnerSubscriber.m150262b().offer(obj)) {
                    joinInnerSubscriber.m150261a();
                    this.f174476d.m150436a(new MissingBackpressureException("Queue full?!"));
                    this.f174479h.decrementAndGet();
                    m150272g();
                    return;
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                if (!joinInnerSubscriber.m150262b().offer(obj) && joinInnerSubscriber.m150261a()) {
                    this.f174476d.m150436a(new MissingBackpressureException("Queue full?!"));
                    this.f174479h.decrementAndGet();
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m150272g();
        }

        /* JADX INFO: renamed from: g */
        void m150272g() {
            boolean z2;
            Object objPoll;
            JoinInnerSubscriber[] joinInnerSubscriberArr = this.f174475c;
            int length = joinInnerSubscriberArr.length;
            Subscriber subscriber = this.f174474b;
            int i3 = 1;
            while (true) {
                long j3 = this.f174477f.get();
                long j4 = 0;
                while (j4 != j3) {
                    if (this.f174478g) {
                        m150271b();
                        return;
                    }
                    boolean z3 = this.f174479h.get() == 0;
                    boolean z4 = true;
                    for (JoinInnerSubscriber joinInnerSubscriber : joinInnerSubscriberArr) {
                        SimplePlainQueue simplePlainQueue = joinInnerSubscriber.f174473g;
                        if (simplePlainQueue != null && (objPoll = simplePlainQueue.poll()) != null) {
                            subscriber.onNext(objPoll);
                            joinInnerSubscriber.m150264d();
                            j4++;
                            if (j4 == j3) {
                                break;
                            } else {
                                z4 = false;
                            }
                        }
                    }
                    if (z3 && z4) {
                        if (this.f174476d.get() != null) {
                            subscriber.onError(this.f174476d.m150437b());
                            return;
                        } else {
                            subscriber.onComplete();
                            return;
                        }
                    }
                    if (z4) {
                        break;
                    }
                }
                if (j4 == j3) {
                    if (this.f174478g) {
                        m150271b();
                        return;
                    }
                    boolean z5 = this.f174479h.get() == 0;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            z2 = true;
                            break;
                        }
                        SimplePlainQueue simplePlainQueue2 = joinInnerSubscriberArr[i4].f174473g;
                        if (simplePlainQueue2 != null && !simplePlainQueue2.isEmpty()) {
                            z2 = false;
                            break;
                        }
                        i4++;
                    }
                    if (z5 && z2) {
                        if (this.f174476d.get() != null) {
                            subscriber.onError(this.f174476d.m150437b());
                            return;
                        } else {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                if (j4 != 0 && j3 != Long.MAX_VALUE) {
                    this.f174477f.addAndGet(-j4);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i3 && (iAddAndGet = addAndGet(-i3)) == 0) {
                    return;
                } else {
                    i3 = iAddAndGet;
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        JoinSubscriptionBase joinSubscriptionDelayError = this.f174468f ? new JoinSubscriptionDelayError(subscriber, this.f174466c.mo150253a(), this.f174467d) : new JoinSubscription(subscriber, this.f174466c.mo150253a(), this.f174467d);
        subscriber.mo149384e(joinSubscriptionDelayError);
        this.f174466c.mo150254b(joinSubscriptionDelayError.f174475c);
    }
}
