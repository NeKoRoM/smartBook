package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableConcatMapEager<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final Function f171260d;

    /* JADX INFO: renamed from: f */
    final int f171261f;

    /* JADX INFO: renamed from: g */
    final int f171262g;

    /* JADX INFO: renamed from: h */
    final ErrorMode f171263h;

    /* JADX INFO: loaded from: classes5.dex */
    static final class ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, InnerQueuedSubscriberSupport<R> {

        /* JADX INFO: renamed from: b */
        final Subscriber f171264b;

        /* JADX INFO: renamed from: c */
        final Function f171265c;

        /* JADX INFO: renamed from: d */
        final int f171266d;

        /* JADX INFO: renamed from: f */
        final int f171267f;

        /* JADX INFO: renamed from: g */
        final ErrorMode f171268g;

        /* JADX INFO: renamed from: h */
        final AtomicThrowable f171269h = new AtomicThrowable();

        /* JADX INFO: renamed from: i */
        final AtomicLong f171270i = new AtomicLong();

        /* JADX INFO: renamed from: j */
        final SpscLinkedArrayQueue f171271j;

        /* JADX INFO: renamed from: k */
        Subscription f171272k;

        /* JADX INFO: renamed from: l */
        volatile boolean f171273l;

        /* JADX INFO: renamed from: m */
        volatile boolean f171274m;

        /* JADX INFO: renamed from: n */
        volatile InnerQueuedSubscriber f171275n;

        ConcatMapEagerDelayErrorSubscriber(Subscriber subscriber, Function function, int i3, int i4, ErrorMode errorMode) {
            this.f171264b = subscriber;
            this.f171265c = function;
            this.f171266d = i3;
            this.f171267f = i4;
            this.f171268g = errorMode;
            this.f171271j = new SpscLinkedArrayQueue(Math.min(i4, i3));
        }

        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        /* JADX INFO: renamed from: a */
        public void mo149627a(InnerQueuedSubscriber innerQueuedSubscriber) {
            innerQueuedSubscriber.m150394d();
            mo149629c();
        }

        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        /* JADX INFO: renamed from: b */
        public void mo149628b(InnerQueuedSubscriber innerQueuedSubscriber, Throwable th) {
            if (!this.f171269h.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            innerQueuedSubscriber.m150394d();
            if (this.f171268g != ErrorMode.END) {
                this.f171272k.cancel();
            }
            mo149629c();
        }

        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        /* JADX INFO: renamed from: c */
        public void mo149629c() {
            InnerQueuedSubscriber innerQueuedSubscriber;
            boolean z2;
            long j3;
            long j4;
            SimpleQueue simpleQueueM150392b;
            if (getAndIncrement() != 0) {
                return;
            }
            InnerQueuedSubscriber innerQueuedSubscriber2 = this.f171275n;
            Subscriber subscriber = this.f171264b;
            ErrorMode errorMode = this.f171268g;
            int iAddAndGet = 1;
            while (true) {
                long j5 = this.f171270i.get();
                if (innerQueuedSubscriber2 != null) {
                    innerQueuedSubscriber = innerQueuedSubscriber2;
                } else {
                    if (errorMode != ErrorMode.END && this.f171269h.get() != null) {
                        m149631f();
                        subscriber.onError(this.f171269h.m150437b());
                        return;
                    }
                    boolean z3 = this.f171274m;
                    innerQueuedSubscriber = (InnerQueuedSubscriber) this.f171271j.poll();
                    if (z3 && innerQueuedSubscriber == null) {
                        Throwable thM150437b = this.f171269h.m150437b();
                        if (thM150437b != null) {
                            subscriber.onError(thM150437b);
                            return;
                        } else {
                            subscriber.onComplete();
                            return;
                        }
                    }
                    if (innerQueuedSubscriber != null) {
                        this.f171275n = innerQueuedSubscriber;
                    }
                }
                if (innerQueuedSubscriber == null || (simpleQueueM150392b = innerQueuedSubscriber.m150392b()) == null) {
                    z2 = false;
                    j3 = 0;
                    j4 = 0;
                } else {
                    j4 = 0;
                    while (true) {
                        if (j4 != j5) {
                            if (this.f171273l) {
                                m149631f();
                                return;
                            }
                            if (errorMode == ErrorMode.IMMEDIATE && this.f171269h.get() != null) {
                                this.f171275n = null;
                                innerQueuedSubscriber.cancel();
                                m149631f();
                                subscriber.onError(this.f171269h.m150437b());
                                return;
                            }
                            boolean zM150391a = innerQueuedSubscriber.m150391a();
                            try {
                                Object objPoll = simpleQueueM150392b.poll();
                                boolean z4 = objPoll == null;
                                if (zM150391a && z4) {
                                    this.f171275n = null;
                                    this.f171272k.request(1L);
                                    innerQueuedSubscriber = null;
                                    z2 = true;
                                    break;
                                }
                                if (!z4) {
                                    subscriber.onNext(objPoll);
                                    j4++;
                                    innerQueuedSubscriber.m150393c();
                                }
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                this.f171275n = null;
                                innerQueuedSubscriber.cancel();
                                m149631f();
                                subscriber.onError(th);
                                return;
                            }
                        }
                        z2 = false;
                        break;
                    }
                    if (j4 == j5) {
                        if (this.f171273l) {
                            m149631f();
                            return;
                        }
                        if (errorMode == ErrorMode.IMMEDIATE && this.f171269h.get() != null) {
                            this.f171275n = null;
                            innerQueuedSubscriber.cancel();
                            m149631f();
                            subscriber.onError(this.f171269h.m150437b());
                            return;
                        }
                        boolean zM150391a2 = innerQueuedSubscriber.m150391a();
                        boolean zIsEmpty = simpleQueueM150392b.isEmpty();
                        if (zM150391a2 && zIsEmpty) {
                            this.f171275n = null;
                            this.f171272k.request(1L);
                            innerQueuedSubscriber = null;
                            z2 = true;
                        }
                    }
                    j3 = 0;
                }
                if (j4 != j3 && j5 != Long.MAX_VALUE) {
                    this.f171270i.addAndGet(-j4);
                }
                if (!z2 && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                    return;
                } else {
                    innerQueuedSubscriber2 = innerQueuedSubscriber;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171273l) {
                return;
            }
            this.f171273l = true;
            this.f171272k.cancel();
            m149632g();
        }

        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        /* JADX INFO: renamed from: d */
        public void mo149630d(InnerQueuedSubscriber innerQueuedSubscriber, Object obj) {
            if (innerQueuedSubscriber.m150392b().offer(obj)) {
                mo149629c();
            } else {
                innerQueuedSubscriber.cancel();
                mo149628b(innerQueuedSubscriber, new MissingBackpressureException());
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171272k, subscription)) {
                this.f171272k = subscription;
                this.f171264b.mo149384e(this);
                int i3 = this.f171266d;
                subscription.request(i3 == Integer.MAX_VALUE ? Long.MAX_VALUE : i3);
            }
        }

        /* JADX INFO: renamed from: f */
        void m149631f() {
            InnerQueuedSubscriber innerQueuedSubscriber = this.f171275n;
            this.f171275n = null;
            if (innerQueuedSubscriber != null) {
                innerQueuedSubscriber.cancel();
            }
            while (true) {
                InnerQueuedSubscriber innerQueuedSubscriber2 = (InnerQueuedSubscriber) this.f171271j.poll();
                if (innerQueuedSubscriber2 == null) {
                    return;
                } else {
                    innerQueuedSubscriber2.cancel();
                }
            }
        }

        /* JADX INFO: renamed from: g */
        void m149632g() {
            if (getAndIncrement() == 0) {
                do {
                    m149631f();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171274m = true;
            mo149629c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f171269h.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171274m = true;
                mo149629c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            try {
                Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171265c.apply(obj), "The mapper returned a null Publisher");
                InnerQueuedSubscriber innerQueuedSubscriber = new InnerQueuedSubscriber(this, this.f171267f);
                if (this.f171273l) {
                    return;
                }
                this.f171271j.offer(innerQueuedSubscriber);
                publisher.mo149366f(innerQueuedSubscriber);
                if (this.f171273l) {
                    innerQueuedSubscriber.cancel();
                    m149632g();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171272k.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171270i, j3);
                mo149629c();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new ConcatMapEagerDelayErrorSubscriber(subscriber, this.f171260d, this.f171261f, this.f171262g, this.f171263h));
    }
}
