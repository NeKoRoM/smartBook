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
public final class FlowableTakeLastTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f172235d;

    /* JADX INFO: renamed from: f */
    final long f172236f;

    /* JADX INFO: renamed from: g */
    final TimeUnit f172237g;

    /* JADX INFO: renamed from: h */
    final Scheduler f172238h;

    /* JADX INFO: renamed from: i */
    final int f172239i;

    /* JADX INFO: renamed from: j */
    final boolean f172240j;

    /* JADX INFO: loaded from: classes2.dex */
    static final class TakeLastTimedSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172241b;

        /* JADX INFO: renamed from: c */
        final long f172242c;

        /* JADX INFO: renamed from: d */
        final long f172243d;

        /* JADX INFO: renamed from: f */
        final TimeUnit f172244f;

        /* JADX INFO: renamed from: g */
        final Scheduler f172245g;

        /* JADX INFO: renamed from: h */
        final SpscLinkedArrayQueue f172246h;

        /* JADX INFO: renamed from: i */
        final boolean f172247i;

        /* JADX INFO: renamed from: j */
        Subscription f172248j;

        /* JADX INFO: renamed from: k */
        final AtomicLong f172249k = new AtomicLong();

        /* JADX INFO: renamed from: l */
        volatile boolean f172250l;

        /* JADX INFO: renamed from: m */
        volatile boolean f172251m;

        /* JADX INFO: renamed from: n */
        Throwable f172252n;

        TakeLastTimedSubscriber(Subscriber subscriber, long j3, long j4, TimeUnit timeUnit, Scheduler scheduler, int i3, boolean z2) {
            this.f172241b = subscriber;
            this.f172242c = j3;
            this.f172243d = j4;
            this.f172244f = timeUnit;
            this.f172245g = scheduler;
            this.f172246h = new SpscLinkedArrayQueue(i3);
            this.f172247i = z2;
        }

        /* JADX INFO: renamed from: a */
        boolean m149846a(boolean z2, Subscriber subscriber, boolean z3) {
            if (this.f172250l) {
                this.f172246h.clear();
                return true;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.f172252n;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f172252n;
            if (th2 != null) {
                this.f172246h.clear();
                subscriber.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        /* JADX INFO: renamed from: b */
        void m149847b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172241b;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f172246h;
            boolean z2 = this.f172247i;
            int iAddAndGet = 1;
            do {
                if (this.f172251m) {
                    if (m149846a(spscLinkedArrayQueue.isEmpty(), subscriber, z2)) {
                        return;
                    }
                    long j3 = this.f172249k.get();
                    long j4 = 0;
                    while (true) {
                        if (m149846a(spscLinkedArrayQueue.peek() == null, subscriber, z2)) {
                            return;
                        }
                        if (j3 == j4) {
                            if (j4 == 0) {
                                break;
                            }
                            BackpressureHelper.m150442e(this.f172249k, j4);
                            break;
                        } else {
                            spscLinkedArrayQueue.poll();
                            subscriber.onNext(spscLinkedArrayQueue.poll());
                            j4++;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        /* JADX INFO: renamed from: c */
        void m149848c(long j3, SpscLinkedArrayQueue spscLinkedArrayQueue) {
            long j4 = this.f172243d;
            long j5 = this.f172242c;
            boolean z2 = j5 == Long.MAX_VALUE;
            while (!spscLinkedArrayQueue.isEmpty()) {
                if (((Long) spscLinkedArrayQueue.peek()).longValue() >= j3 - j4 && (z2 || (spscLinkedArrayQueue.m150344r() >> 1) <= j5)) {
                    return;
                }
                spscLinkedArrayQueue.poll();
                spscLinkedArrayQueue.poll();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f172250l) {
                return;
            }
            this.f172250l = true;
            this.f172248j.cancel();
            if (getAndIncrement() == 0) {
                this.f172246h.clear();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172248j, subscription)) {
                this.f172248j = subscription;
                this.f172241b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            m149848c(this.f172245g.mo149431e(this.f172244f), this.f172246h);
            this.f172251m = true;
            m149847b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172247i) {
                m149848c(this.f172245g.mo149431e(this.f172244f), this.f172246h);
            }
            this.f172252n = th;
            this.f172251m = true;
            m149847b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f172246h;
            long jMo149431e = this.f172245g.mo149431e(this.f172244f);
            spscLinkedArrayQueue.m150343p(Long.valueOf(jMo149431e), obj);
            m149848c(jMo149431e, spscLinkedArrayQueue);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172249k, j3);
                m149847b();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new TakeLastTimedSubscriber(subscriber, this.f172235d, this.f172236f, this.f172237g, this.f172238h, this.f172239i, this.f172240j));
    }
}
