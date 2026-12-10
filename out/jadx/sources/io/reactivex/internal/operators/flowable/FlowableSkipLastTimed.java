package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableSkipLastTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f172155d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f172156f;

    /* JADX INFO: renamed from: g */
    final Scheduler f172157g;

    /* JADX INFO: renamed from: h */
    final int f172158h;

    /* JADX INFO: renamed from: i */
    final boolean f172159i;

    /* JADX INFO: loaded from: classes8.dex */
    static final class SkipLastTimedSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172160b;

        /* JADX INFO: renamed from: c */
        final long f172161c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f172162d;

        /* JADX INFO: renamed from: f */
        final Scheduler f172163f;

        /* JADX INFO: renamed from: g */
        final SpscLinkedArrayQueue f172164g;

        /* JADX INFO: renamed from: h */
        final boolean f172165h;

        /* JADX INFO: renamed from: i */
        Subscription f172166i;

        /* JADX INFO: renamed from: j */
        final AtomicLong f172167j = new AtomicLong();

        /* JADX INFO: renamed from: k */
        volatile boolean f172168k;

        /* JADX INFO: renamed from: l */
        volatile boolean f172169l;

        /* JADX INFO: renamed from: m */
        Throwable f172170m;

        SkipLastTimedSubscriber(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler scheduler, int i3, boolean z2) {
            this.f172160b = subscriber;
            this.f172161c = j3;
            this.f172162d = timeUnit;
            this.f172163f = scheduler;
            this.f172164g = new SpscLinkedArrayQueue(i3);
            this.f172165h = z2;
        }

        /* JADX INFO: renamed from: a */
        boolean m149838a(boolean z2, boolean z3, Subscriber subscriber, boolean z4) {
            if (this.f172168k) {
                this.f172164g.clear();
                return true;
            }
            if (!z2) {
                return false;
            }
            if (z4) {
                if (!z3) {
                    return false;
                }
                Throwable th = this.f172170m;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f172170m;
            if (th2 != null) {
                this.f172164g.clear();
                subscriber.onError(th2);
                return true;
            }
            if (!z3) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        /* JADX INFO: renamed from: b */
        void m149839b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172160b;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f172164g;
            boolean z2 = this.f172165h;
            TimeUnit timeUnit = this.f172162d;
            Scheduler scheduler = this.f172163f;
            long j3 = this.f172161c;
            int iAddAndGet = 1;
            do {
                long j4 = this.f172167j.get();
                long j5 = 0;
                while (j5 != j4) {
                    boolean z3 = this.f172169l;
                    Long l2 = (Long) spscLinkedArrayQueue.peek();
                    boolean z4 = l2 == null;
                    boolean z5 = (z4 || l2.longValue() <= scheduler.mo149431e(timeUnit) - j3) ? z4 : true;
                    if (m149838a(z3, z5, subscriber, z2)) {
                        return;
                    }
                    if (z5) {
                        break;
                    }
                    spscLinkedArrayQueue.poll();
                    subscriber.onNext(spscLinkedArrayQueue.poll());
                    j5++;
                }
                if (j5 != 0) {
                    BackpressureHelper.m150442e(this.f172167j, j5);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f172168k) {
                return;
            }
            this.f172168k = true;
            this.f172166i.cancel();
            if (getAndIncrement() == 0) {
                this.f172164g.clear();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172166i, subscription)) {
                this.f172166i = subscription;
                this.f172160b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172169l = true;
            m149839b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172170m = th;
            this.f172169l = true;
            m149839b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172164g.m150343p(Long.valueOf(this.f172163f.mo149431e(this.f172162d)), obj);
            m149839b();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172167j, j3);
                m149839b();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new SkipLastTimedSubscriber(subscriber, this.f172155d, this.f172156f, this.f172157g, this.f172158h, this.f172159i));
    }
}
