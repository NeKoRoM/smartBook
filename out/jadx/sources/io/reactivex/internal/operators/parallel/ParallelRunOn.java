package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class ParallelRunOn<T> extends ParallelFlowable<T> {

    /* JADX INFO: renamed from: a */
    final ParallelFlowable f174537a;

    /* JADX INFO: renamed from: b */
    final Scheduler f174538b;

    /* JADX INFO: renamed from: c */
    final int f174539c;

    /* JADX INFO: loaded from: classes14.dex */
    static abstract class BaseRunOnSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final int f174540b;

        /* JADX INFO: renamed from: c */
        final int f174541c;

        /* JADX INFO: renamed from: d */
        final SpscArrayQueue f174542d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f174543f;

        /* JADX INFO: renamed from: g */
        Subscription f174544g;

        /* JADX INFO: renamed from: h */
        volatile boolean f174545h;

        /* JADX INFO: renamed from: i */
        Throwable f174546i;

        /* JADX INFO: renamed from: j */
        final AtomicLong f174547j = new AtomicLong();

        /* JADX INFO: renamed from: k */
        volatile boolean f174548k;

        /* JADX INFO: renamed from: l */
        int f174549l;

        BaseRunOnSubscriber(int i3, SpscArrayQueue spscArrayQueue, Scheduler.Worker worker) {
            this.f174540b = i3;
            this.f174542d = spscArrayQueue;
            this.f174541c = i3 - (i3 >> 2);
            this.f174543f = worker;
        }

        /* JADX INFO: renamed from: a */
        final void m150281a() {
            if (getAndIncrement() == 0) {
                this.f174543f.mo149437b(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.f174548k) {
                return;
            }
            this.f174548k = true;
            this.f174544g.cancel();
            this.f174543f.dispose();
            if (getAndIncrement() == 0) {
                this.f174542d.clear();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.f174545h) {
                return;
            }
            this.f174545h = true;
            m150281a();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.f174545h) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174546i = th;
            this.f174545h = true;
            m150281a();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            if (this.f174545h) {
                return;
            }
            if (this.f174542d.offer(obj)) {
                m150281a();
            } else {
                this.f174544g.cancel();
                onError(new MissingBackpressureException("Queue is full?!"));
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f174547j, j3);
                m150281a();
            }
        }
    }

    final class MultiWorkerCallback implements SchedulerMultiWorkerSupport.WorkerCallback {

        /* JADX INFO: renamed from: a */
        final Subscriber[] f174550a;

        /* JADX INFO: renamed from: b */
        final Subscriber[] f174551b;

        MultiWorkerCallback(Subscriber[] subscriberArr, Subscriber[] subscriberArr2) {
            this.f174550a = subscriberArr;
            this.f174551b = subscriberArr2;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport.WorkerCallback
        /* JADX INFO: renamed from: a */
        public void mo150282a(int i3, Scheduler.Worker worker) {
            ParallelRunOn.this.m150280d(i3, this.f174550a, this.f174551b, worker);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class RunOnConditionalSubscriber<T> extends BaseRunOnSubscriber<T> {

        /* JADX INFO: renamed from: m */
        final ConditionalSubscriber f174553m;

        RunOnConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, int i3, SpscArrayQueue spscArrayQueue, Scheduler.Worker worker) {
            super(i3, spscArrayQueue, worker);
            this.f174553m = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174544g, subscription)) {
                this.f174544g = subscription;
                this.f174553m.mo149384e(this);
                subscription.request(this.f174540b);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            int i3 = this.f174549l;
            SpscArrayQueue spscArrayQueue = this.f174542d;
            ConditionalSubscriber conditionalSubscriber = this.f174553m;
            int i4 = this.f174541c;
            int iAddAndGet = 1;
            while (true) {
                long j3 = this.f174547j.get();
                long j4 = 0;
                while (j4 != j3) {
                    if (this.f174548k) {
                        spscArrayQueue.clear();
                        return;
                    }
                    boolean z2 = this.f174545h;
                    if (z2 && (th = this.f174546i) != null) {
                        spscArrayQueue.clear();
                        conditionalSubscriber.onError(th);
                        this.f174543f.dispose();
                        return;
                    }
                    Object objPoll = spscArrayQueue.poll();
                    boolean z3 = objPoll == null;
                    if (z2 && z3) {
                        conditionalSubscriber.onComplete();
                        this.f174543f.dispose();
                        return;
                    } else {
                        if (z3) {
                            break;
                        }
                        if (conditionalSubscriber.mo149534n(objPoll)) {
                            j4++;
                        }
                        i3++;
                        if (i3 == i4) {
                            this.f174544g.request(i3);
                            i3 = 0;
                        }
                    }
                }
                if (j4 == j3) {
                    if (this.f174548k) {
                        spscArrayQueue.clear();
                        return;
                    }
                    if (this.f174545h) {
                        Throwable th2 = this.f174546i;
                        if (th2 != null) {
                            spscArrayQueue.clear();
                            conditionalSubscriber.onError(th2);
                            this.f174543f.dispose();
                            return;
                        } else if (spscArrayQueue.isEmpty()) {
                            conditionalSubscriber.onComplete();
                            this.f174543f.dispose();
                            return;
                        }
                    }
                }
                if (j4 != 0 && j3 != Long.MAX_VALUE) {
                    this.f174547j.addAndGet(-j4);
                }
                int i5 = get();
                if (i5 == iAddAndGet) {
                    this.f174549l = i3;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i5;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class RunOnSubscriber<T> extends BaseRunOnSubscriber<T> {

        /* JADX INFO: renamed from: m */
        final Subscriber f174554m;

        RunOnSubscriber(Subscriber subscriber, int i3, SpscArrayQueue spscArrayQueue, Scheduler.Worker worker) {
            super(i3, spscArrayQueue, worker);
            this.f174554m = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174544g, subscription)) {
                this.f174544g = subscription;
                this.f174554m.mo149384e(this);
                subscription.request(this.f174540b);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            int i3 = this.f174549l;
            SpscArrayQueue spscArrayQueue = this.f174542d;
            Subscriber subscriber = this.f174554m;
            int i4 = this.f174541c;
            int iAddAndGet = 1;
            while (true) {
                long j3 = this.f174547j.get();
                long j4 = 0;
                while (j4 != j3) {
                    if (this.f174548k) {
                        spscArrayQueue.clear();
                        return;
                    }
                    boolean z2 = this.f174545h;
                    if (z2 && (th = this.f174546i) != null) {
                        spscArrayQueue.clear();
                        subscriber.onError(th);
                        this.f174543f.dispose();
                        return;
                    }
                    Object objPoll = spscArrayQueue.poll();
                    boolean z3 = objPoll == null;
                    if (z2 && z3) {
                        subscriber.onComplete();
                        this.f174543f.dispose();
                        return;
                    } else {
                        if (z3) {
                            break;
                        }
                        subscriber.onNext(objPoll);
                        j4++;
                        i3++;
                        if (i3 == i4) {
                            this.f174544g.request(i3);
                            i3 = 0;
                        }
                    }
                }
                if (j4 == j3) {
                    if (this.f174548k) {
                        spscArrayQueue.clear();
                        return;
                    }
                    if (this.f174545h) {
                        Throwable th2 = this.f174546i;
                        if (th2 != null) {
                            spscArrayQueue.clear();
                            subscriber.onError(th2);
                            this.f174543f.dispose();
                            return;
                        } else if (spscArrayQueue.isEmpty()) {
                            subscriber.onComplete();
                            this.f174543f.dispose();
                            return;
                        }
                    }
                }
                if (j4 != 0 && j3 != Long.MAX_VALUE) {
                    this.f174547j.addAndGet(-j4);
                }
                int i5 = get();
                if (i5 == iAddAndGet) {
                    this.f174549l = i3;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i5;
                }
            }
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174537a.mo150253a();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: b */
    public void mo150254b(Subscriber[] subscriberArr) {
        if (m150517c(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber[] subscriberArr2 = new Subscriber[length];
            Object obj = this.f174538b;
            if (obj instanceof SchedulerMultiWorkerSupport) {
                ((SchedulerMultiWorkerSupport) obj).mo150347a(length, new MultiWorkerCallback(subscriberArr, subscriberArr2));
            } else {
                for (int i3 = 0; i3 < length; i3++) {
                    m150280d(i3, subscriberArr, subscriberArr2, this.f174538b.mo149430c());
                }
            }
            this.f174537a.mo150254b(subscriberArr2);
        }
    }

    /* JADX INFO: renamed from: d */
    void m150280d(int i3, Subscriber[] subscriberArr, Subscriber[] subscriberArr2, Scheduler.Worker worker) {
        Subscriber subscriber = subscriberArr[i3];
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.f174539c);
        if (subscriber instanceof ConditionalSubscriber) {
            subscriberArr2[i3] = new RunOnConditionalSubscriber((ConditionalSubscriber) subscriber, this.f174539c, spscArrayQueue, worker);
        } else {
            subscriberArr2[i3] = new RunOnSubscriber(subscriber, this.f174539c, spscArrayQueue, worker);
        }
    }
}
