package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableSwitchMap<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final Function f172199d;

    /* JADX INFO: renamed from: f */
    final int f172200f;

    /* JADX INFO: renamed from: g */
    final boolean f172201g;

    /* JADX INFO: loaded from: classes6.dex */
    static final class SwitchMapInnerSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<R> {

        /* JADX INFO: renamed from: b */
        final SwitchMapSubscriber f172202b;

        /* JADX INFO: renamed from: c */
        final long f172203c;

        /* JADX INFO: renamed from: d */
        final int f172204d;

        /* JADX INFO: renamed from: f */
        volatile SimpleQueue f172205f;

        /* JADX INFO: renamed from: g */
        volatile boolean f172206g;

        /* JADX INFO: renamed from: h */
        int f172207h;

        SwitchMapInnerSubscriber(SwitchMapSubscriber switchMapSubscriber, long j3, int i3) {
            this.f172202b = switchMapSubscriber;
            this.f172203c = j3;
            this.f172204d = i3;
        }

        /* JADX INFO: renamed from: a */
        public void m149841a() {
            SubscriptionHelper.m150419a(this);
        }

        /* JADX INFO: renamed from: b */
        public void m149842b(long j3) {
            if (this.f172207h != 1) {
                get().request(j3);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f172207h = iMo149502j;
                        this.f172205f = queueSubscription;
                        this.f172206g = true;
                        this.f172202b.m149844b();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f172207h = iMo149502j;
                        this.f172205f = queueSubscription;
                        subscription.request(this.f172204d);
                        return;
                    }
                }
                this.f172205f = new SpscArrayQueue(this.f172204d);
                subscription.request(this.f172204d);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            SwitchMapSubscriber switchMapSubscriber = this.f172202b;
            if (this.f172203c == switchMapSubscriber.f172219m) {
                this.f172206g = true;
                switchMapSubscriber.m149844b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            SwitchMapSubscriber switchMapSubscriber = this.f172202b;
            if (this.f172203c != switchMapSubscriber.f172219m || !switchMapSubscriber.f172214h.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!switchMapSubscriber.f172212f) {
                switchMapSubscriber.f172216j.cancel();
                switchMapSubscriber.f172213g = true;
            }
            this.f172206g = true;
            switchMapSubscriber.m149844b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            SwitchMapSubscriber switchMapSubscriber = this.f172202b;
            if (this.f172203c == switchMapSubscriber.f172219m) {
                if (this.f172207h != 0 || this.f172205f.offer(obj)) {
                    switchMapSubscriber.m149844b();
                } else {
                    onError(new MissingBackpressureException("Queue full?!"));
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class SwitchMapSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: n */
        static final SwitchMapInnerSubscriber f172208n;

        /* JADX INFO: renamed from: b */
        final Subscriber f172209b;

        /* JADX INFO: renamed from: c */
        final Function f172210c;

        /* JADX INFO: renamed from: d */
        final int f172211d;

        /* JADX INFO: renamed from: f */
        final boolean f172212f;

        /* JADX INFO: renamed from: g */
        volatile boolean f172213g;

        /* JADX INFO: renamed from: i */
        volatile boolean f172215i;

        /* JADX INFO: renamed from: j */
        Subscription f172216j;

        /* JADX INFO: renamed from: m */
        volatile long f172219m;

        /* JADX INFO: renamed from: k */
        final AtomicReference f172217k = new AtomicReference();

        /* JADX INFO: renamed from: l */
        final AtomicLong f172218l = new AtomicLong();

        /* JADX INFO: renamed from: h */
        final AtomicThrowable f172214h = new AtomicThrowable();

        static {
            SwitchMapInnerSubscriber switchMapInnerSubscriber = new SwitchMapInnerSubscriber(null, -1L, 1);
            f172208n = switchMapInnerSubscriber;
            switchMapInnerSubscriber.m149841a();
        }

        SwitchMapSubscriber(Subscriber subscriber, Function function, int i3, boolean z2) {
            this.f172209b = subscriber;
            this.f172210c = function;
            this.f172211d = i3;
            this.f172212f = z2;
        }

        /* JADX INFO: renamed from: a */
        void m149843a() {
            SwitchMapInnerSubscriber switchMapInnerSubscriber;
            SwitchMapInnerSubscriber switchMapInnerSubscriber2 = (SwitchMapInnerSubscriber) this.f172217k.get();
            SwitchMapInnerSubscriber switchMapInnerSubscriber3 = f172208n;
            if (switchMapInnerSubscriber2 == switchMapInnerSubscriber3 || (switchMapInnerSubscriber = (SwitchMapInnerSubscriber) this.f172217k.getAndSet(switchMapInnerSubscriber3)) == switchMapInnerSubscriber3 || switchMapInnerSubscriber == null) {
                return;
            }
            switchMapInnerSubscriber.m149841a();
        }

        /* JADX INFO: renamed from: b */
        void m149844b() {
            boolean z2;
            Object objPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172209b;
            int iAddAndGet = 1;
            while (!this.f172215i) {
                if (this.f172213g) {
                    if (this.f172212f) {
                        if (this.f172217k.get() == null) {
                            if (this.f172214h.get() != null) {
                                subscriber.onError(this.f172214h.m150437b());
                                return;
                            } else {
                                subscriber.onComplete();
                                return;
                            }
                        }
                    } else if (this.f172214h.get() != null) {
                        m149843a();
                        subscriber.onError(this.f172214h.m150437b());
                        return;
                    } else if (this.f172217k.get() == null) {
                        subscriber.onComplete();
                        return;
                    }
                }
                SwitchMapInnerSubscriber switchMapInnerSubscriber = (SwitchMapInnerSubscriber) this.f172217k.get();
                SimpleQueue simpleQueue = switchMapInnerSubscriber != null ? switchMapInnerSubscriber.f172205f : null;
                if (simpleQueue != null) {
                    if (switchMapInnerSubscriber.f172206g) {
                        if (this.f172212f) {
                            if (simpleQueue.isEmpty()) {
                                AbstractC0565k.m3758a(this.f172217k, switchMapInnerSubscriber, null);
                            }
                        } else if (this.f172214h.get() != null) {
                            m149843a();
                            subscriber.onError(this.f172214h.m150437b());
                            return;
                        } else if (simpleQueue.isEmpty()) {
                            AbstractC0565k.m3758a(this.f172217k, switchMapInnerSubscriber, null);
                        }
                    }
                    long j3 = this.f172218l.get();
                    long j4 = 0;
                    while (true) {
                        z2 = false;
                        if (j4 != j3) {
                            if (!this.f172215i) {
                                boolean z3 = switchMapInnerSubscriber.f172206g;
                                try {
                                    objPoll = simpleQueue.poll();
                                } catch (Throwable th) {
                                    Exceptions.m149474b(th);
                                    switchMapInnerSubscriber.m149841a();
                                    this.f172214h.m150436a(th);
                                    objPoll = null;
                                    z3 = true;
                                }
                                boolean z4 = objPoll == null;
                                if (switchMapInnerSubscriber == this.f172217k.get()) {
                                    if (z3) {
                                        if (this.f172212f) {
                                            if (z4) {
                                                AbstractC0565k.m3758a(this.f172217k, switchMapInnerSubscriber, null);
                                            }
                                        } else if (this.f172214h.get() != null) {
                                            subscriber.onError(this.f172214h.m150437b());
                                            return;
                                        } else if (z4) {
                                            AbstractC0565k.m3758a(this.f172217k, switchMapInnerSubscriber, null);
                                        }
                                    }
                                    if (z4) {
                                        break;
                                    }
                                    subscriber.onNext(objPoll);
                                    j4++;
                                }
                                z2 = true;
                                break;
                            }
                            return;
                        }
                        break;
                    }
                    if (j4 != 0 && !this.f172215i) {
                        if (j3 != Long.MAX_VALUE) {
                            this.f172218l.addAndGet(-j4);
                        }
                        switchMapInnerSubscriber.m149842b(j4);
                    }
                    if (z2) {
                        continue;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f172215i) {
                return;
            }
            this.f172215i = true;
            this.f172216j.cancel();
            m149843a();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172216j, subscription)) {
                this.f172216j = subscription;
                this.f172209b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172213g) {
                return;
            }
            this.f172213g = true;
            m149844b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172213g || !this.f172214h.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f172212f) {
                m149843a();
            }
            this.f172213g = true;
            m149844b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            SwitchMapInnerSubscriber switchMapInnerSubscriber;
            if (this.f172213g) {
                return;
            }
            long j3 = this.f172219m + 1;
            this.f172219m = j3;
            SwitchMapInnerSubscriber switchMapInnerSubscriber2 = (SwitchMapInnerSubscriber) this.f172217k.get();
            if (switchMapInnerSubscriber2 != null) {
                switchMapInnerSubscriber2.m149841a();
            }
            try {
                Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f172210c.apply(obj), "The publisher returned is null");
                SwitchMapInnerSubscriber switchMapInnerSubscriber3 = new SwitchMapInnerSubscriber(this, j3, this.f172211d);
                do {
                    switchMapInnerSubscriber = (SwitchMapInnerSubscriber) this.f172217k.get();
                    if (switchMapInnerSubscriber == f172208n) {
                        return;
                    }
                } while (!AbstractC0565k.m3758a(this.f172217k, switchMapInnerSubscriber, switchMapInnerSubscriber3));
                publisher.mo149366f(switchMapInnerSubscriber3);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172216j.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172218l, j3);
                if (this.f172219m == 0) {
                    this.f172216j.request(Long.MAX_VALUE);
                } else {
                    m149844b();
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (FlowableScalarXMap.m149827a(this.f171006c, subscriber, this.f172199d)) {
            return;
        }
        this.f171006c.m149379v(new SwitchMapSubscriber(subscriber, this.f172199d, this.f172200f, this.f172201g));
    }
}
