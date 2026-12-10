package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableZip<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final Publisher[] f172531c;

    /* JADX INFO: renamed from: d */
    final Iterable f172532d;

    /* JADX INFO: renamed from: f */
    final Function f172533f;

    /* JADX INFO: renamed from: g */
    final int f172534g;

    /* JADX INFO: renamed from: h */
    final boolean f172535h;

    /* JADX INFO: loaded from: classes8.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172536b;

        /* JADX INFO: renamed from: c */
        final ZipSubscriber[] f172537c;

        /* JADX INFO: renamed from: d */
        final Function f172538d;

        /* JADX INFO: renamed from: f */
        final AtomicLong f172539f;

        /* JADX INFO: renamed from: g */
        final AtomicThrowable f172540g;

        /* JADX INFO: renamed from: h */
        final boolean f172541h;

        /* JADX INFO: renamed from: i */
        volatile boolean f172542i;

        /* JADX INFO: renamed from: j */
        final Object[] f172543j;

        ZipCoordinator(Subscriber subscriber, Function function, int i3, int i4, boolean z2) {
            this.f172536b = subscriber;
            this.f172538d = function;
            this.f172541h = z2;
            ZipSubscriber[] zipSubscriberArr = new ZipSubscriber[i3];
            for (int i5 = 0; i5 < i3; i5++) {
                zipSubscriberArr[i5] = new ZipSubscriber(this, i4);
            }
            this.f172543j = new Object[i3];
            this.f172537c = zipSubscriberArr;
            this.f172539f = new AtomicLong();
            this.f172540g = new AtomicThrowable();
        }

        /* JADX INFO: renamed from: a */
        void m149888a() {
            for (ZipSubscriber zipSubscriber : this.f172537c) {
                zipSubscriber.cancel();
            }
        }

        /* JADX INFO: renamed from: b */
        void m149889b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172536b;
            ZipSubscriber[] zipSubscriberArr = this.f172537c;
            int length = zipSubscriberArr.length;
            Object[] objArr = this.f172543j;
            int iAddAndGet = 1;
            do {
                long j3 = this.f172539f.get();
                long j4 = 0;
                while (j3 != j4) {
                    if (this.f172542i) {
                        return;
                    }
                    if (!this.f172541h && this.f172540g.get() != null) {
                        m149888a();
                        subscriber.onError(this.f172540g.m150437b());
                        return;
                    }
                    boolean z2 = false;
                    for (int i3 = 0; i3 < length; i3++) {
                        ZipSubscriber zipSubscriber = zipSubscriberArr[i3];
                        if (objArr[i3] == null) {
                            try {
                                boolean z3 = zipSubscriber.f172549h;
                                SimpleQueue simpleQueue = zipSubscriber.f172547f;
                                Object objPoll = simpleQueue != null ? simpleQueue.poll() : null;
                                boolean z4 = objPoll == null;
                                if (z3 && z4) {
                                    m149888a();
                                    if (this.f172540g.get() != null) {
                                        subscriber.onError(this.f172540g.m150437b());
                                        return;
                                    } else {
                                        subscriber.onComplete();
                                        return;
                                    }
                                }
                                if (z4) {
                                    z2 = true;
                                } else {
                                    objArr[i3] = objPoll;
                                }
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                this.f172540g.m150436a(th);
                                if (!this.f172541h) {
                                    m149888a();
                                    subscriber.onError(this.f172540g.m150437b());
                                    return;
                                }
                            }
                        }
                    }
                    if (z2) {
                        break;
                    }
                    try {
                        subscriber.onNext(ObjectHelper.m149532d(this.f172538d.apply(objArr.clone()), "The zipper returned a null value"));
                        j4++;
                        Arrays.fill(objArr, (Object) null);
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        m149888a();
                        this.f172540g.m150436a(th2);
                        subscriber.onError(this.f172540g.m150437b());
                        return;
                    }
                }
                if (j3 == j4) {
                    if (this.f172542i) {
                        return;
                    }
                    if (!this.f172541h && this.f172540g.get() != null) {
                        m149888a();
                        subscriber.onError(this.f172540g.m150437b());
                        return;
                    }
                    for (int i4 = 0; i4 < length; i4++) {
                        ZipSubscriber zipSubscriber2 = zipSubscriberArr[i4];
                        if (objArr[i4] == null) {
                            try {
                                boolean z5 = zipSubscriber2.f172549h;
                                SimpleQueue simpleQueue2 = zipSubscriber2.f172547f;
                                Object objPoll2 = simpleQueue2 != null ? simpleQueue2.poll() : null;
                                boolean z6 = objPoll2 == null;
                                if (z5 && z6) {
                                    m149888a();
                                    if (this.f172540g.get() != null) {
                                        subscriber.onError(this.f172540g.m150437b());
                                        return;
                                    } else {
                                        subscriber.onComplete();
                                        return;
                                    }
                                }
                                if (!z6) {
                                    objArr[i4] = objPoll2;
                                }
                            } catch (Throwable th3) {
                                Exceptions.m149474b(th3);
                                this.f172540g.m150436a(th3);
                                if (!this.f172541h) {
                                    m149888a();
                                    subscriber.onError(this.f172540g.m150437b());
                                    return;
                                }
                            }
                        }
                    }
                }
                if (j4 != 0) {
                    for (ZipSubscriber zipSubscriber3 : zipSubscriberArr) {
                        zipSubscriber3.request(j4);
                    }
                    if (j3 != Long.MAX_VALUE) {
                        this.f172539f.addAndGet(-j4);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        /* JADX INFO: renamed from: c */
        void m149890c(ZipSubscriber zipSubscriber, Throwable th) {
            if (!this.f172540g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                zipSubscriber.f172549h = true;
                m149889b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f172542i) {
                return;
            }
            this.f172542i = true;
            m149888a();
        }

        /* JADX INFO: renamed from: d */
        void m149891d(Publisher[] publisherArr, int i3) {
            ZipSubscriber[] zipSubscriberArr = this.f172537c;
            for (int i4 = 0; i4 < i3 && !this.f172542i; i4++) {
                if (!this.f172541h && this.f172540g.get() != null) {
                    return;
                }
                publisherArr[i4].mo149366f(zipSubscriberArr[i4]);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172539f, j3);
                m149889b();
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class ZipSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final ZipCoordinator f172544b;

        /* JADX INFO: renamed from: c */
        final int f172545c;

        /* JADX INFO: renamed from: d */
        final int f172546d;

        /* JADX INFO: renamed from: f */
        SimpleQueue f172547f;

        /* JADX INFO: renamed from: g */
        long f172548g;

        /* JADX INFO: renamed from: h */
        volatile boolean f172549h;

        /* JADX INFO: renamed from: i */
        int f172550i;

        ZipSubscriber(ZipCoordinator zipCoordinator, int i3) {
            this.f172544b = zipCoordinator;
            this.f172545c = i3;
            this.f172546d = i3 - (i3 >> 2);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f172550i = iMo149502j;
                        this.f172547f = queueSubscription;
                        this.f172549h = true;
                        this.f172544b.m149889b();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f172550i = iMo149502j;
                        this.f172547f = queueSubscription;
                        subscription.request(this.f172545c);
                        return;
                    }
                }
                this.f172547f = new SpscArrayQueue(this.f172545c);
                subscription.request(this.f172545c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172549h = true;
            this.f172544b.m149889b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172544b.m149890c(this, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172550i != 2) {
                this.f172547f.offer(obj);
            }
            this.f172544b.m149889b();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (this.f172550i != 1) {
                long j4 = this.f172548g + j3;
                if (j4 < this.f172546d) {
                    this.f172548g = j4;
                } else {
                    this.f172548g = 0L;
                    get().request(j4);
                }
            }
        }
    }

    public FlowableZip(Publisher[] publisherArr, Iterable iterable, Function function, int i3, boolean z2) {
        this.f172531c = publisherArr;
        this.f172532d = iterable;
        this.f172533f = function;
        this.f172534g = i3;
        this.f172535h = z2;
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        int length;
        Publisher[] publisherArr = this.f172531c;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            length = 0;
            for (Publisher publisher : this.f172532d) {
                if (length == publisherArr.length) {
                    Publisher[] publisherArr2 = new Publisher[(length >> 2) + length];
                    System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                    publisherArr = publisherArr2;
                }
                publisherArr[length] = publisher;
                length++;
            }
        } else {
            length = publisherArr.length;
        }
        int i3 = length;
        if (i3 == 0) {
            EmptySubscription.m150411a(subscriber);
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(subscriber, this.f172533f, i3, this.f172534g, this.f172535h);
        subscriber.mo149384e(zipCoordinator);
        zipCoordinator.m149891d(publisherArr, i3);
    }
}
