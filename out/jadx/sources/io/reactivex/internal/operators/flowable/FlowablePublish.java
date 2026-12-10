package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowablePublish<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, FlowablePublishClassic<T> {

    /* JADX INFO: renamed from: c */
    final Flowable f171866c;

    /* JADX INFO: renamed from: d */
    final AtomicReference f171867d;

    /* JADX INFO: renamed from: f */
    final int f171868f;

    /* JADX INFO: renamed from: g */
    final Publisher f171869g;

    /* JADX INFO: loaded from: classes.dex */
    static final class FlowablePublisher<T> implements Publisher<T> {

        /* JADX INFO: renamed from: b */
        private final AtomicReference f171870b;

        /* JADX INFO: renamed from: c */
        private final int f171871c;

        @Override // org.reactivestreams.Publisher
        /* JADX INFO: renamed from: f */
        public void mo149366f(Subscriber subscriber) {
            PublishSubscriber publishSubscriber;
            InnerSubscriber innerSubscriber = new InnerSubscriber(subscriber);
            subscriber.mo149384e(innerSubscriber);
            while (true) {
                publishSubscriber = (PublishSubscriber) this.f171870b.get();
                if (publishSubscriber == null || publishSubscriber.mo149435d()) {
                    PublishSubscriber publishSubscriber2 = new PublishSubscriber(this.f171870b, this.f171871c);
                    if (AbstractC0565k.m3758a(this.f171870b, publishSubscriber, publishSubscriber2)) {
                        publishSubscriber = publishSubscriber2;
                    } else {
                        continue;
                    }
                }
                if (publishSubscriber.m149759a(innerSubscriber)) {
                    break;
                }
            }
            if (innerSubscriber.get() == Long.MIN_VALUE) {
                publishSubscriber.m149762f(innerSubscriber);
            } else {
                innerSubscriber.f171873c = publishSubscriber;
            }
            publishSubscriber.m149761c();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class InnerSubscriber<T> extends AtomicLong implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171872b;

        /* JADX INFO: renamed from: c */
        volatile PublishSubscriber f171873c;

        /* JADX INFO: renamed from: d */
        long f171874d;

        InnerSubscriber(Subscriber subscriber) {
            this.f171872b = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            PublishSubscriber publishSubscriber;
            if (get() == Long.MIN_VALUE || getAndSet(Long.MIN_VALUE) == Long.MIN_VALUE || (publishSubscriber = this.f171873c) == null) {
                return;
            }
            publishSubscriber.m149762f(this);
            publishSubscriber.m149761c();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150439b(this, j3);
                PublishSubscriber publishSubscriber = this.f171873c;
                if (publishSubscriber != null) {
                    publishSubscriber.m149761c();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class PublishSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: k */
        static final InnerSubscriber[] f171875k = new InnerSubscriber[0];

        /* JADX INFO: renamed from: l */
        static final InnerSubscriber[] f171876l = new InnerSubscriber[0];

        /* JADX INFO: renamed from: b */
        final AtomicReference f171877b;

        /* JADX INFO: renamed from: c */
        final int f171878c;

        /* JADX INFO: renamed from: h */
        volatile Object f171882h;

        /* JADX INFO: renamed from: i */
        int f171883i;

        /* JADX INFO: renamed from: j */
        volatile SimpleQueue f171884j;

        /* JADX INFO: renamed from: g */
        final AtomicReference f171881g = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final AtomicReference f171879d = new AtomicReference(f171875k);

        /* JADX INFO: renamed from: f */
        final AtomicBoolean f171880f = new AtomicBoolean();

        PublishSubscriber(AtomicReference atomicReference, int i3) {
            this.f171877b = atomicReference;
            this.f171878c = i3;
        }

        /* JADX INFO: renamed from: a */
        boolean m149759a(InnerSubscriber innerSubscriber) {
            InnerSubscriber[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.f171879d.get();
                if (innerSubscriberArr == f171876l) {
                    return false;
                }
                int length = innerSubscriberArr.length;
                innerSubscriberArr2 = new InnerSubscriber[length + 1];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
            } while (!AbstractC0565k.m3758a(this.f171879d, innerSubscriberArr, innerSubscriberArr2));
            return true;
        }

        /* JADX INFO: renamed from: b */
        boolean m149760b(Object obj, boolean z2) {
            int i3 = 0;
            if (obj != null) {
                if (!NotificationLite.m150479m(obj)) {
                    Throwable thM150477j = NotificationLite.m150477j(obj);
                    AbstractC0565k.m3758a(this.f171877b, this, null);
                    InnerSubscriber[] innerSubscriberArr = (InnerSubscriber[]) this.f171879d.getAndSet(f171876l);
                    if (innerSubscriberArr.length != 0) {
                        int length = innerSubscriberArr.length;
                        while (i3 < length) {
                            innerSubscriberArr[i3].f171872b.onError(thM150477j);
                            i3++;
                        }
                    } else {
                        RxJavaPlugins.m150538s(thM150477j);
                    }
                    return true;
                }
                if (z2) {
                    AbstractC0565k.m3758a(this.f171877b, this, null);
                    InnerSubscriber[] innerSubscriberArr2 = (InnerSubscriber[]) this.f171879d.getAndSet(f171876l);
                    int length2 = innerSubscriberArr2.length;
                    while (i3 < length2) {
                        innerSubscriberArr2[i3].f171872b.onComplete();
                        i3++;
                    }
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: c */
        void m149761c() {
            Object objPoll;
            Object objPoll2;
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference atomicReference = this.f171879d;
            int i3 = 1;
            InnerSubscriber[] innerSubscriberArr = (InnerSubscriber[]) atomicReference.get();
            int iAddAndGet = 1;
            while (true) {
                Object obj = this.f171882h;
                SimpleQueue simpleQueue = this.f171884j;
                boolean z2 = simpleQueue == null || simpleQueue.isEmpty();
                if (m149760b(obj, z2)) {
                    return;
                }
                if (!z2) {
                    int length = innerSubscriberArr.length;
                    int i4 = 0;
                    long jMin = Long.MAX_VALUE;
                    for (InnerSubscriber innerSubscriber : innerSubscriberArr) {
                        long j3 = innerSubscriber.get();
                        if (j3 != Long.MIN_VALUE) {
                            jMin = Math.min(jMin, j3 - innerSubscriber.f171874d);
                        } else {
                            i4++;
                        }
                    }
                    if (length == i4) {
                        Object objM150476i = this.f171882h;
                        try {
                            objPoll = simpleQueue.poll();
                        } catch (Throwable th) {
                            Exceptions.m149474b(th);
                            ((Subscription) this.f171881g.get()).cancel();
                            objM150476i = NotificationLite.m150476i(th);
                            this.f171882h = objM150476i;
                            objPoll = null;
                        }
                        if (m149760b(objM150476i, objPoll == null)) {
                            return;
                        }
                        if (this.f171883i != i3) {
                            ((Subscription) this.f171881g.get()).request(1L);
                        }
                    } else {
                        int i5 = 0;
                        while (true) {
                            long j4 = i5;
                            if (j4 < jMin) {
                                Object objM150476i2 = this.f171882h;
                                try {
                                    objPoll2 = simpleQueue.poll();
                                } catch (Throwable th2) {
                                    Exceptions.m149474b(th2);
                                    ((Subscription) this.f171881g.get()).cancel();
                                    objM150476i2 = NotificationLite.m150476i(th2);
                                    this.f171882h = objM150476i2;
                                    objPoll2 = null;
                                }
                                boolean z3 = objPoll2 == null;
                                if (m149760b(objM150476i2, z3)) {
                                    return;
                                }
                                if (z3) {
                                    z2 = z3;
                                } else {
                                    Object objM150478k = NotificationLite.m150478k(objPoll2);
                                    int length2 = innerSubscriberArr.length;
                                    int i6 = 0;
                                    boolean z4 = false;
                                    while (i6 < length2) {
                                        InnerSubscriber innerSubscriber2 = innerSubscriberArr[i6];
                                        long j5 = innerSubscriber2.get();
                                        if (j5 != Long.MIN_VALUE) {
                                            if (j5 != Long.MAX_VALUE) {
                                                innerSubscriber2.f171874d++;
                                            }
                                            innerSubscriber2.f171872b.onNext(objM150478k);
                                        } else {
                                            z4 = true;
                                        }
                                        i6++;
                                        simpleQueue = simpleQueue;
                                        z3 = z3;
                                    }
                                    SimpleQueue simpleQueue2 = simpleQueue;
                                    boolean z5 = z3;
                                    i5++;
                                    InnerSubscriber[] innerSubscriberArr2 = (InnerSubscriber[]) atomicReference.get();
                                    if (z4 || innerSubscriberArr2 != innerSubscriberArr) {
                                        if (i5 != 0 && this.f171883i != 1) {
                                            ((Subscription) this.f171881g.get()).request(i5);
                                        }
                                        innerSubscriberArr = innerSubscriberArr2;
                                        i3 = 1;
                                    } else {
                                        simpleQueue = simpleQueue2;
                                        z2 = z5;
                                    }
                                }
                            }
                            if (i5 != 0) {
                                i3 = 1;
                                if (this.f171883i != 1) {
                                    ((Subscription) this.f171881g.get()).request(j4);
                                }
                            } else {
                                i3 = 1;
                            }
                            if (jMin == 0 || z2) {
                            }
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    innerSubscriberArr = (InnerSubscriber[]) atomicReference.get();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171879d.get() == f171876l;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Object obj = this.f171879d.get();
            Object obj2 = f171876l;
            if (obj == obj2 || ((InnerSubscriber[]) this.f171879d.getAndSet(obj2)) == obj2) {
                return;
            }
            AbstractC0565k.m3758a(this.f171877b, this, null);
            SubscriptionHelper.m150419a(this.f171881g);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this.f171881g, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f171883i = iMo149502j;
                        this.f171884j = queueSubscription;
                        this.f171882h = NotificationLite.m150474e();
                        m149761c();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f171883i = iMo149502j;
                        this.f171884j = queueSubscription;
                        subscription.request(this.f171878c);
                        return;
                    }
                }
                this.f171884j = new SpscArrayQueue(this.f171878c);
                subscription.request(this.f171878c);
            }
        }

        /* JADX INFO: renamed from: f */
        void m149762f(InnerSubscriber innerSubscriber) {
            InnerSubscriber[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.f171879d.get();
                int length = innerSubscriberArr.length;
                if (length == 0) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    } else if (innerSubscriberArr[i3].equals(innerSubscriber)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriberArr2 = f171875k;
                } else {
                    InnerSubscriber[] innerSubscriberArr3 = new InnerSubscriber[length - 1];
                    System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i3);
                    System.arraycopy(innerSubscriberArr, i3 + 1, innerSubscriberArr3, i3, (length - i3) - 1);
                    innerSubscriberArr2 = innerSubscriberArr3;
                }
            } while (!AbstractC0565k.m3758a(this.f171879d, innerSubscriberArr, innerSubscriberArr2));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171882h == null) {
                this.f171882h = NotificationLite.m150474e();
                m149761c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171882h != null) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171882h = NotificationLite.m150476i(th);
                m149761c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171883i != 0 || this.f171884j.offer(obj)) {
                m149761c();
            } else {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171869g.mo149366f(subscriber);
    }

    @Override // io.reactivex.flowables.ConnectableFlowable
    /* JADX INFO: renamed from: z */
    public void mo149475z(Consumer consumer) {
        PublishSubscriber publishSubscriber;
        while (true) {
            publishSubscriber = (PublishSubscriber) this.f171867d.get();
            if (publishSubscriber != null && !publishSubscriber.mo149435d()) {
                break;
            }
            PublishSubscriber publishSubscriber2 = new PublishSubscriber(this.f171867d, this.f171868f);
            if (AbstractC0565k.m3758a(this.f171867d, publishSubscriber, publishSubscriber2)) {
                publishSubscriber = publishSubscriber2;
                break;
            }
        }
        boolean z2 = false;
        if (!publishSubscriber.f171880f.get() && publishSubscriber.f171880f.compareAndSet(false, true)) {
            z2 = true;
        }
        try {
            consumer.accept(publishSubscriber);
            if (z2) {
                this.f171866c.m149379v(publishSubscriber);
            }
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            throw ExceptionHelper.m150459e(th);
        }
    }
}
