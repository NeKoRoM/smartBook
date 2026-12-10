package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableObserveOn<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Scheduler f171794d;

    /* JADX INFO: renamed from: f */
    final boolean f171795f;

    /* JADX INFO: renamed from: g */
    final int f171796g;

    /* JADX INFO: loaded from: classes8.dex */
    static abstract class BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T>, Runnable {

        /* JADX INFO: renamed from: b */
        final Scheduler.Worker f171797b;

        /* JADX INFO: renamed from: c */
        final boolean f171798c;

        /* JADX INFO: renamed from: d */
        final int f171799d;

        /* JADX INFO: renamed from: f */
        final int f171800f;

        /* JADX INFO: renamed from: g */
        final AtomicLong f171801g = new AtomicLong();

        /* JADX INFO: renamed from: h */
        Subscription f171802h;

        /* JADX INFO: renamed from: i */
        SimpleQueue f171803i;

        /* JADX INFO: renamed from: j */
        volatile boolean f171804j;

        /* JADX INFO: renamed from: k */
        volatile boolean f171805k;

        /* JADX INFO: renamed from: l */
        Throwable f171806l;

        /* JADX INFO: renamed from: m */
        int f171807m;

        /* JADX INFO: renamed from: n */
        long f171808n;

        /* JADX INFO: renamed from: o */
        boolean f171809o;

        BaseObserveOnSubscriber(Scheduler.Worker worker, boolean z2, int i3) {
            this.f171797b = worker;
            this.f171798c = z2;
            this.f171799d = i3;
            this.f171800f = i3 - (i3 >> 2);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.f171804j) {
                return;
            }
            this.f171804j = true;
            this.f171802h.cancel();
            this.f171797b.dispose();
            if (this.f171809o || getAndIncrement() != 0) {
                return;
            }
            this.f171803i.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.f171803i.clear();
        }

        /* JADX INFO: renamed from: d */
        final boolean m149748d(boolean z2, boolean z3, Subscriber subscriber) {
            if (this.f171804j) {
                clear();
                return true;
            }
            if (!z2) {
                return false;
            }
            if (this.f171798c) {
                if (!z3) {
                    return false;
                }
                this.f171804j = true;
                Throwable th = this.f171806l;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                this.f171797b.dispose();
                return true;
            }
            Throwable th2 = this.f171806l;
            if (th2 != null) {
                this.f171804j = true;
                clear();
                subscriber.onError(th2);
                this.f171797b.dispose();
                return true;
            }
            if (!z3) {
                return false;
            }
            this.f171804j = true;
            subscriber.onComplete();
            this.f171797b.dispose();
            return true;
        }

        /* JADX INFO: renamed from: i */
        abstract void mo149749i();

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.f171803i.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public final int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.f171809o = true;
            return 2;
        }

        /* JADX INFO: renamed from: o */
        abstract void mo149750o();

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.f171805k) {
                return;
            }
            this.f171805k = true;
            m149752q();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.f171805k) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171806l = th;
            this.f171805k = true;
            m149752q();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            if (this.f171805k) {
                return;
            }
            if (this.f171807m == 2) {
                m149752q();
                return;
            }
            if (!this.f171803i.offer(obj)) {
                this.f171802h.cancel();
                this.f171806l = new MissingBackpressureException("Queue is full?!");
                this.f171805k = true;
            }
            m149752q();
        }

        /* JADX INFO: renamed from: p */
        abstract void mo149751p();

        /* JADX INFO: renamed from: q */
        final void m149752q() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.f171797b.mo149437b(this);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171801g, j3);
                m149752q();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f171809o) {
                mo149750o();
            } else if (this.f171807m == 1) {
                mo149751p();
            } else {
                mo149749i();
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class ObserveOnConditionalSubscriber<T> extends BaseObserveOnSubscriber<T> {

        /* JADX INFO: renamed from: p */
        final ConditionalSubscriber f171810p;

        /* JADX INFO: renamed from: q */
        long f171811q;

        ObserveOnConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Scheduler.Worker worker, boolean z2, int i3) {
            super(worker, z2, i3);
            this.f171810p = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171802h, subscription)) {
                this.f171802h = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f171807m = 1;
                        this.f171803i = queueSubscription;
                        this.f171805k = true;
                        this.f171810p.mo149384e(this);
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f171807m = 2;
                        this.f171803i = queueSubscription;
                        this.f171810p.mo149384e(this);
                        subscription.request(this.f171799d);
                        return;
                    }
                }
                this.f171803i = new SpscArrayQueue(this.f171799d);
                this.f171810p.mo149384e(this);
                subscription.request(this.f171799d);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* JADX INFO: renamed from: i */
        void mo149749i() {
            ConditionalSubscriber conditionalSubscriber = this.f171810p;
            SimpleQueue simpleQueue = this.f171803i;
            long j3 = this.f171808n;
            long j4 = this.f171811q;
            int iAddAndGet = 1;
            while (true) {
                long j5 = this.f171801g.get();
                while (j3 != j5) {
                    boolean z2 = this.f171805k;
                    try {
                        Object objPoll = simpleQueue.poll();
                        boolean z3 = objPoll == null;
                        if (m149748d(z2, z3, conditionalSubscriber)) {
                            return;
                        }
                        if (z3) {
                            break;
                        }
                        if (conditionalSubscriber.mo149534n(objPoll)) {
                            j3++;
                        }
                        j4++;
                        if (j4 == this.f171800f) {
                            this.f171802h.request(j4);
                            j4 = 0;
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f171804j = true;
                        this.f171802h.cancel();
                        simpleQueue.clear();
                        conditionalSubscriber.onError(th);
                        this.f171797b.dispose();
                        return;
                    }
                }
                if (j3 == j5 && m149748d(this.f171805k, simpleQueue.isEmpty(), conditionalSubscriber)) {
                    return;
                }
                int i3 = get();
                if (iAddAndGet == i3) {
                    this.f171808n = j3;
                    this.f171811q = j4;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i3;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* JADX INFO: renamed from: o */
        void mo149750o() {
            int iAddAndGet = 1;
            while (!this.f171804j) {
                boolean z2 = this.f171805k;
                this.f171810p.onNext(null);
                if (z2) {
                    this.f171804j = true;
                    Throwable th = this.f171806l;
                    if (th != null) {
                        this.f171810p.onError(th);
                    } else {
                        this.f171810p.onComplete();
                    }
                    this.f171797b.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* JADX INFO: renamed from: p */
        void mo149751p() {
            ConditionalSubscriber conditionalSubscriber = this.f171810p;
            SimpleQueue simpleQueue = this.f171803i;
            long j3 = this.f171808n;
            int iAddAndGet = 1;
            while (true) {
                long j4 = this.f171801g.get();
                while (j3 != j4) {
                    try {
                        Object objPoll = simpleQueue.poll();
                        if (this.f171804j) {
                            return;
                        }
                        if (objPoll == null) {
                            this.f171804j = true;
                            conditionalSubscriber.onComplete();
                            this.f171797b.dispose();
                            return;
                        } else if (conditionalSubscriber.mo149534n(objPoll)) {
                            j3++;
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f171804j = true;
                        this.f171802h.cancel();
                        conditionalSubscriber.onError(th);
                        this.f171797b.dispose();
                        return;
                    }
                }
                if (this.f171804j) {
                    return;
                }
                if (simpleQueue.isEmpty()) {
                    this.f171804j = true;
                    conditionalSubscriber.onComplete();
                    this.f171797b.dispose();
                    return;
                } else {
                    int i3 = get();
                    if (iAddAndGet == i3) {
                        this.f171808n = j3;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i3;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f171803i.poll();
            if (objPoll != null && this.f171807m != 1) {
                long j3 = this.f171811q + 1;
                if (j3 == this.f171800f) {
                    this.f171811q = 0L;
                    this.f171802h.request(j3);
                } else {
                    this.f171811q = j3;
                }
            }
            return objPoll;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class ObserveOnSubscriber<T> extends BaseObserveOnSubscriber<T> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: p */
        final Subscriber f171812p;

        ObserveOnSubscriber(Subscriber subscriber, Scheduler.Worker worker, boolean z2, int i3) {
            super(worker, z2, i3);
            this.f171812p = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171802h, subscription)) {
                this.f171802h = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f171807m = 1;
                        this.f171803i = queueSubscription;
                        this.f171805k = true;
                        this.f171812p.mo149384e(this);
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f171807m = 2;
                        this.f171803i = queueSubscription;
                        this.f171812p.mo149384e(this);
                        subscription.request(this.f171799d);
                        return;
                    }
                }
                this.f171803i = new SpscArrayQueue(this.f171799d);
                this.f171812p.mo149384e(this);
                subscription.request(this.f171799d);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* JADX INFO: renamed from: i */
        void mo149749i() {
            Subscriber subscriber = this.f171812p;
            SimpleQueue simpleQueue = this.f171803i;
            long j3 = this.f171808n;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.f171801g.get();
                while (j3 != jAddAndGet) {
                    boolean z2 = this.f171805k;
                    try {
                        Object objPoll = simpleQueue.poll();
                        boolean z3 = objPoll == null;
                        if (m149748d(z2, z3, subscriber)) {
                            return;
                        }
                        if (z3) {
                            break;
                        }
                        subscriber.onNext(objPoll);
                        j3++;
                        if (j3 == this.f171800f) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = this.f171801g.addAndGet(-j3);
                            }
                            this.f171802h.request(j3);
                            j3 = 0;
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f171804j = true;
                        this.f171802h.cancel();
                        simpleQueue.clear();
                        subscriber.onError(th);
                        this.f171797b.dispose();
                        return;
                    }
                }
                if (j3 == jAddAndGet && m149748d(this.f171805k, simpleQueue.isEmpty(), subscriber)) {
                    return;
                }
                int i3 = get();
                if (iAddAndGet == i3) {
                    this.f171808n = j3;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i3;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* JADX INFO: renamed from: o */
        void mo149750o() {
            int iAddAndGet = 1;
            while (!this.f171804j) {
                boolean z2 = this.f171805k;
                this.f171812p.onNext(null);
                if (z2) {
                    this.f171804j = true;
                    Throwable th = this.f171806l;
                    if (th != null) {
                        this.f171812p.onError(th);
                    } else {
                        this.f171812p.onComplete();
                    }
                    this.f171797b.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* JADX INFO: renamed from: p */
        void mo149751p() {
            Subscriber subscriber = this.f171812p;
            SimpleQueue simpleQueue = this.f171803i;
            long j3 = this.f171808n;
            int iAddAndGet = 1;
            while (true) {
                long j4 = this.f171801g.get();
                while (j3 != j4) {
                    try {
                        Object objPoll = simpleQueue.poll();
                        if (this.f171804j) {
                            return;
                        }
                        if (objPoll == null) {
                            this.f171804j = true;
                            subscriber.onComplete();
                            this.f171797b.dispose();
                            return;
                        }
                        subscriber.onNext(objPoll);
                        j3++;
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f171804j = true;
                        this.f171802h.cancel();
                        subscriber.onError(th);
                        this.f171797b.dispose();
                        return;
                    }
                }
                if (this.f171804j) {
                    return;
                }
                if (simpleQueue.isEmpty()) {
                    this.f171804j = true;
                    subscriber.onComplete();
                    this.f171797b.dispose();
                    return;
                } else {
                    int i3 = get();
                    if (iAddAndGet == i3) {
                        this.f171808n = j3;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i3;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f171803i.poll();
            if (objPoll != null && this.f171807m != 1) {
                long j3 = this.f171808n + 1;
                if (j3 == this.f171800f) {
                    this.f171808n = 0L;
                    this.f171802h.request(j3);
                } else {
                    this.f171808n = j3;
                }
            }
            return objPoll;
        }
    }

    public FlowableObserveOn(Flowable flowable, Scheduler scheduler, boolean z2, int i3) {
        super(flowable);
        this.f171794d = scheduler;
        this.f171795f = z2;
        this.f171796g = i3;
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        Scheduler.Worker workerMo149430c = this.f171794d.mo149430c();
        if (subscriber instanceof ConditionalSubscriber) {
            this.f171006c.m149379v(new ObserveOnConditionalSubscriber((ConditionalSubscriber) subscriber, workerMo149430c, this.f171795f, this.f171796g));
        } else {
            this.f171006c.m149379v(new ObserveOnSubscriber(subscriber, workerMo149430c, this.f171795f, this.f171796g));
        }
    }
}
