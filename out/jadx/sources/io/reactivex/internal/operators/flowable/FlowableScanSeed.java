package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableScanSeed<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final BiFunction f172086d;

    /* JADX INFO: renamed from: f */
    final Callable f172087f;

    /* JADX INFO: loaded from: classes5.dex */
    static final class ScanSeedSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172088b;

        /* JADX INFO: renamed from: c */
        final BiFunction f172089c;

        /* JADX INFO: renamed from: d */
        final SimplePlainQueue f172090d;

        /* JADX INFO: renamed from: f */
        final AtomicLong f172091f;

        /* JADX INFO: renamed from: g */
        final int f172092g;

        /* JADX INFO: renamed from: h */
        final int f172093h;

        /* JADX INFO: renamed from: i */
        volatile boolean f172094i;

        /* JADX INFO: renamed from: j */
        volatile boolean f172095j;

        /* JADX INFO: renamed from: k */
        Throwable f172096k;

        /* JADX INFO: renamed from: l */
        Subscription f172097l;

        /* JADX INFO: renamed from: m */
        Object f172098m;

        /* JADX INFO: renamed from: n */
        int f172099n;

        ScanSeedSubscriber(Subscriber subscriber, BiFunction biFunction, Object obj, int i3) {
            this.f172088b = subscriber;
            this.f172089c = biFunction;
            this.f172098m = obj;
            this.f172092g = i3;
            this.f172093h = i3 - (i3 >> 2);
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(i3);
            this.f172090d = spscArrayQueue;
            spscArrayQueue.offer(obj);
            this.f172091f = new AtomicLong();
        }

        /* JADX INFO: renamed from: a */
        void m149828a() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172088b;
            SimplePlainQueue simplePlainQueue = this.f172090d;
            int i3 = this.f172093h;
            int i4 = this.f172099n;
            int iAddAndGet = 1;
            do {
                long j3 = this.f172091f.get();
                long j4 = 0;
                while (j4 != j3) {
                    if (this.f172094i) {
                        simplePlainQueue.clear();
                        return;
                    }
                    boolean z2 = this.f172095j;
                    if (z2 && (th = this.f172096k) != null) {
                        simplePlainQueue.clear();
                        subscriber.onError(th);
                        return;
                    }
                    Object objPoll = simplePlainQueue.poll();
                    boolean z3 = objPoll == null;
                    if (z2 && z3) {
                        subscriber.onComplete();
                        return;
                    }
                    if (z3) {
                        break;
                    }
                    subscriber.onNext(objPoll);
                    j4++;
                    i4++;
                    if (i4 == i3) {
                        this.f172097l.request(i3);
                        i4 = 0;
                    }
                }
                if (j4 == j3 && this.f172095j) {
                    Throwable th2 = this.f172096k;
                    if (th2 != null) {
                        simplePlainQueue.clear();
                        subscriber.onError(th2);
                        return;
                    } else if (simplePlainQueue.isEmpty()) {
                        subscriber.onComplete();
                        return;
                    }
                }
                if (j4 != 0) {
                    BackpressureHelper.m150442e(this.f172091f, j4);
                }
                this.f172099n = i4;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172094i = true;
            this.f172097l.cancel();
            if (getAndIncrement() == 0) {
                this.f172090d.clear();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172097l, subscription)) {
                this.f172097l = subscription;
                this.f172088b.mo149384e(this);
                subscription.request(this.f172092g - 1);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172095j) {
                return;
            }
            this.f172095j = true;
            m149828a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172095j) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172096k = th;
            this.f172095j = true;
            m149828a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172095j) {
                return;
            }
            try {
                Object objM149532d = ObjectHelper.m149532d(this.f172089c.apply(this.f172098m, obj), "The accumulator returned a null value");
                this.f172098m = objM149532d;
                this.f172090d.offer(objM149532d);
                m149828a();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172097l.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172091f, j3);
                m149828a();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        try {
            this.f171006c.m149379v(new ScanSeedSubscriber(subscriber, this.f172086d, ObjectHelper.m149532d(this.f172087f.call(), "The seed supplied is null"), Flowable.m149361a()));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptySubscription.m150412b(th, subscriber);
        }
    }
}
