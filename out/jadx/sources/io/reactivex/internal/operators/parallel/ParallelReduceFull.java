package io.reactivex.internal.operators.parallel;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class ParallelReduceFull<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final ParallelFlowable f174523c;

    /* JADX INFO: renamed from: d */
    final BiFunction f174524d;

    /* JADX INFO: loaded from: classes8.dex */
    static final class ParallelReduceFullInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final ParallelReduceFullMainSubscriber f174525b;

        /* JADX INFO: renamed from: c */
        final BiFunction f174526c;

        /* JADX INFO: renamed from: d */
        Object f174527d;

        /* JADX INFO: renamed from: f */
        boolean f174528f;

        ParallelReduceFullInnerSubscriber(ParallelReduceFullMainSubscriber parallelReduceFullMainSubscriber, BiFunction biFunction) {
            this.f174525b = parallelReduceFullMainSubscriber;
            this.f174526c = biFunction;
        }

        /* JADX INFO: renamed from: a */
        void m150274a() {
            SubscriptionHelper.m150419a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174528f) {
                return;
            }
            this.f174528f = true;
            this.f174525b.m150277q(this.f174527d);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174528f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174528f = true;
                this.f174525b.m150275b(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f174528f) {
                return;
            }
            Object obj2 = this.f174527d;
            if (obj2 == null) {
                this.f174527d = obj;
                return;
            }
            try {
                this.f174527d = ObjectHelper.m149532d(this.f174526c.apply(obj2, obj), "The reducer returned a null value");
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                get().cancel();
                onError(th);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {

        /* JADX INFO: renamed from: d */
        final ParallelReduceFullInnerSubscriber[] f174529d;

        /* JADX INFO: renamed from: f */
        final BiFunction f174530f;

        /* JADX INFO: renamed from: g */
        final AtomicReference f174531g;

        /* JADX INFO: renamed from: h */
        final AtomicInteger f174532h;

        /* JADX INFO: renamed from: i */
        final AtomicReference f174533i;

        ParallelReduceFullMainSubscriber(Subscriber subscriber, int i3, BiFunction biFunction) {
            super(subscriber);
            this.f174531g = new AtomicReference();
            this.f174532h = new AtomicInteger();
            this.f174533i = new AtomicReference();
            ParallelReduceFullInnerSubscriber[] parallelReduceFullInnerSubscriberArr = new ParallelReduceFullInnerSubscriber[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                parallelReduceFullInnerSubscriberArr[i4] = new ParallelReduceFullInnerSubscriber(this, biFunction);
            }
            this.f174529d = parallelReduceFullInnerSubscriberArr;
            this.f174530f = biFunction;
            this.f174532h.lazySet(i3);
        }

        /* JADX INFO: renamed from: b */
        void m150275b(Throwable th) {
            if (AbstractC0565k.m3758a(this.f174533i, null, th)) {
                cancel();
                this.f175019b.onError(th);
            } else if (th != this.f174533i.get()) {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            for (ParallelReduceFullInnerSubscriber parallelReduceFullInnerSubscriber : this.f174529d) {
                parallelReduceFullInnerSubscriber.m150274a();
            }
        }

        /* JADX INFO: renamed from: p */
        SlotPair m150276p(Object obj) {
            SlotPair slotPair;
            int iM150279b;
            while (true) {
                slotPair = (SlotPair) this.f174531g.get();
                if (slotPair == null) {
                    slotPair = new SlotPair();
                    if (!AbstractC0565k.m3758a(this.f174531g, null, slotPair)) {
                        continue;
                    }
                }
                iM150279b = slotPair.m150279b();
                if (iM150279b >= 0) {
                    break;
                }
                AbstractC0565k.m3758a(this.f174531g, slotPair, null);
            }
            if (iM150279b == 0) {
                slotPair.f174534b = obj;
            } else {
                slotPair.f174535c = obj;
            }
            if (!slotPair.m150278a()) {
                return null;
            }
            AbstractC0565k.m3758a(this.f174531g, slotPair, null);
            return slotPair;
        }

        /* JADX INFO: renamed from: q */
        void m150277q(Object obj) {
            if (obj != null) {
                while (true) {
                    SlotPair slotPairM150276p = m150276p(obj);
                    if (slotPairM150276p == null) {
                        break;
                    }
                    try {
                        obj = ObjectHelper.m149532d(this.f174530f.apply(slotPairM150276p.f174534b, slotPairM150276p.f174535c), "The reducer returned a null value");
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        m150275b(th);
                        return;
                    }
                }
            }
            if (this.f174532h.decrementAndGet() == 0) {
                SlotPair slotPair = (SlotPair) this.f174531g.get();
                this.f174531g.lazySet(null);
                if (slotPair != null) {
                    m150408d(slotPair.f174534b);
                } else {
                    this.f175019b.onComplete();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class SlotPair<T> extends AtomicInteger {

        /* JADX INFO: renamed from: b */
        Object f174534b;

        /* JADX INFO: renamed from: c */
        Object f174535c;

        /* JADX INFO: renamed from: d */
        final AtomicInteger f174536d = new AtomicInteger();

        SlotPair() {
        }

        /* JADX INFO: renamed from: a */
        boolean m150278a() {
            return this.f174536d.incrementAndGet() == 2;
        }

        /* JADX INFO: renamed from: b */
        int m150279b() {
            int i3;
            do {
                i3 = get();
                if (i3 >= 2) {
                    return -1;
                }
            } while (!compareAndSet(i3, i3 + 1));
            return i3;
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        ParallelReduceFullMainSubscriber parallelReduceFullMainSubscriber = new ParallelReduceFullMainSubscriber(subscriber, this.f174523c.mo150253a(), this.f174524d);
        subscriber.mo149384e(parallelReduceFullMainSubscriber);
        this.f174523c.mo150254b(parallelReduceFullMainSubscriber.f174529d);
    }
}
