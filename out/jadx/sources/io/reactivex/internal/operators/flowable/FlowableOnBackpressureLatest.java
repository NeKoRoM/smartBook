package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableOnBackpressureLatest<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: loaded from: classes10.dex */
    static final class BackpressureLatestSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171849b;

        /* JADX INFO: renamed from: c */
        Subscription f171850c;

        /* JADX INFO: renamed from: d */
        volatile boolean f171851d;

        /* JADX INFO: renamed from: f */
        Throwable f171852f;

        /* JADX INFO: renamed from: g */
        volatile boolean f171853g;

        /* JADX INFO: renamed from: h */
        final AtomicLong f171854h = new AtomicLong();

        /* JADX INFO: renamed from: i */
        final AtomicReference f171855i = new AtomicReference();

        BackpressureLatestSubscriber(Subscriber subscriber) {
            this.f171849b = subscriber;
        }

        /* JADX INFO: renamed from: a */
        boolean m149757a(boolean z2, boolean z3, Subscriber subscriber, AtomicReference atomicReference) {
            if (this.f171853g) {
                atomicReference.lazySet(null);
                return true;
            }
            if (!z2) {
                return false;
            }
            Throwable th = this.f171852f;
            if (th != null) {
                atomicReference.lazySet(null);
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
        void m149758b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f171849b;
            AtomicLong atomicLong = this.f171854h;
            AtomicReference atomicReference = this.f171855i;
            int iAddAndGet = 1;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == atomicLong.get()) {
                        break;
                    }
                    boolean z2 = this.f171851d;
                    Object andSet = atomicReference.getAndSet(null);
                    boolean z3 = andSet == null;
                    if (m149757a(z2, z3, subscriber, atomicReference)) {
                        return;
                    }
                    if (z3) {
                        break;
                    }
                    subscriber.onNext(andSet);
                    j3++;
                }
                if (j3 == atomicLong.get()) {
                    if (m149757a(this.f171851d, atomicReference.get() == null, subscriber, atomicReference)) {
                        return;
                    }
                }
                if (j3 != 0) {
                    BackpressureHelper.m150442e(atomicLong, j3);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171853g) {
                return;
            }
            this.f171853g = true;
            this.f171850c.cancel();
            if (getAndIncrement() == 0) {
                this.f171855i.lazySet(null);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171850c, subscription)) {
                this.f171850c = subscription;
                this.f171849b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171851d = true;
            m149758b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171852f = th;
            this.f171851d = true;
            m149758b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171855i.lazySet(obj);
            m149758b();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171854h, j3);
                m149758b();
            }
        }
    }

    public FlowableOnBackpressureLatest(Flowable flowable) {
        super(flowable);
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new BackpressureLatestSubscriber(subscriber));
    }
}
