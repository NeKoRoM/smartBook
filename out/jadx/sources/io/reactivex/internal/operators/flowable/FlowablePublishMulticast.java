package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowablePublishMulticast<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final Function f171903d;

    /* JADX INFO: renamed from: f */
    final int f171904f;

    /* JADX INFO: renamed from: g */
    final boolean f171905g;

    /* JADX INFO: loaded from: classes12.dex */
    static final class MulticastProcessor<T> extends Flowable<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: o */
        static final MulticastSubscription[] f171906o = new MulticastSubscription[0];

        /* JADX INFO: renamed from: p */
        static final MulticastSubscription[] f171907p = new MulticastSubscription[0];

        /* JADX INFO: renamed from: f */
        final int f171910f;

        /* JADX INFO: renamed from: g */
        final int f171911g;

        /* JADX INFO: renamed from: h */
        final boolean f171912h;

        /* JADX INFO: renamed from: j */
        volatile SimpleQueue f171914j;

        /* JADX INFO: renamed from: k */
        int f171915k;

        /* JADX INFO: renamed from: l */
        volatile boolean f171916l;

        /* JADX INFO: renamed from: m */
        Throwable f171917m;

        /* JADX INFO: renamed from: n */
        int f171918n;

        /* JADX INFO: renamed from: c */
        final AtomicInteger f171908c = new AtomicInteger();

        /* JADX INFO: renamed from: i */
        final AtomicReference f171913i = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final AtomicReference f171909d = new AtomicReference(f171906o);

        MulticastProcessor(int i3, boolean z2) {
            this.f171910f = i3;
            this.f171911g = i3 - (i3 >> 2);
            this.f171912h = z2;
        }

        /* JADX INFO: renamed from: A */
        void m149769A() {
            for (MulticastSubscription multicastSubscription : (MulticastSubscription[]) this.f171909d.getAndSet(f171907p)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.f171919b.onComplete();
                }
            }
        }

        /* JADX INFO: renamed from: B */
        void m149770B() {
            AtomicReference atomicReference;
            Throwable th;
            Throwable th2;
            if (this.f171908c.getAndIncrement() != 0) {
                return;
            }
            SimpleQueue simpleQueue = this.f171914j;
            int i3 = this.f171918n;
            int i4 = this.f171911g;
            boolean z2 = this.f171915k != 1;
            AtomicReference atomicReference2 = this.f171909d;
            MulticastSubscription[] multicastSubscriptionArr = (MulticastSubscription[]) atomicReference2.get();
            int iAddAndGet = 1;
            while (true) {
                int length = multicastSubscriptionArr.length;
                if (simpleQueue == null || length == 0) {
                    atomicReference = atomicReference2;
                } else {
                    int length2 = multicastSubscriptionArr.length;
                    long j3 = Long.MAX_VALUE;
                    long j4 = Long.MAX_VALUE;
                    int i5 = 0;
                    while (i5 < length2) {
                        MulticastSubscription multicastSubscription = multicastSubscriptionArr[i5];
                        AtomicReference atomicReference3 = atomicReference2;
                        long j5 = multicastSubscription.get() - multicastSubscription.f171921d;
                        if (j5 == Long.MIN_VALUE) {
                            length--;
                        } else if (j4 > j5) {
                            j4 = j5;
                        }
                        i5++;
                        atomicReference2 = atomicReference3;
                    }
                    atomicReference = atomicReference2;
                    long j6 = 0;
                    if (length == 0) {
                        j4 = 0;
                    }
                    while (true) {
                        if (j4 != j6) {
                            if (mo149435d()) {
                                simpleQueue.clear();
                                return;
                            }
                            boolean z3 = this.f171916l;
                            if (z3 && !this.f171912h && (th2 = this.f171917m) != null) {
                                m149771C(th2);
                                return;
                            }
                            try {
                                Object objPoll = simpleQueue.poll();
                                boolean z4 = objPoll == null;
                                if (z3 && z4) {
                                    Throwable th3 = this.f171917m;
                                    if (th3 != null) {
                                        m149771C(th3);
                                        return;
                                    } else {
                                        m149769A();
                                        return;
                                    }
                                }
                                if (!z4) {
                                    int length3 = multicastSubscriptionArr.length;
                                    int i6 = 0;
                                    boolean z5 = false;
                                    while (i6 < length3) {
                                        MulticastSubscription multicastSubscription2 = multicastSubscriptionArr[i6];
                                        long j7 = multicastSubscription2.get();
                                        if (j7 != Long.MIN_VALUE) {
                                            if (j7 != j3) {
                                                multicastSubscription2.f171921d++;
                                            }
                                            multicastSubscription2.f171919b.onNext(objPoll);
                                        } else {
                                            z5 = true;
                                        }
                                        i6++;
                                        j3 = Long.MAX_VALUE;
                                    }
                                    j4--;
                                    if (z2 && (i3 = i3 + 1) == i4) {
                                        ((Subscription) this.f171913i.get()).request(i4);
                                        i3 = 0;
                                    }
                                    MulticastSubscription[] multicastSubscriptionArr2 = (MulticastSubscription[]) atomicReference.get();
                                    if (z5 || multicastSubscriptionArr2 != multicastSubscriptionArr) {
                                        multicastSubscriptionArr = multicastSubscriptionArr2;
                                    } else {
                                        j6 = 0;
                                        j3 = Long.MAX_VALUE;
                                    }
                                }
                                atomicReference2 = atomicReference;
                            } catch (Throwable th4) {
                                Exceptions.m149474b(th4);
                                SubscriptionHelper.m150419a(this.f171913i);
                                m149771C(th4);
                                return;
                            }
                        }
                        if (j4 == j6) {
                            if (mo149435d()) {
                                simpleQueue.clear();
                                return;
                            }
                            boolean z6 = this.f171916l;
                            if (z6 && !this.f171912h && (th = this.f171917m) != null) {
                                m149771C(th);
                                return;
                            }
                            if (z6 && simpleQueue.isEmpty()) {
                                Throwable th5 = this.f171917m;
                                if (th5 != null) {
                                    m149771C(th5);
                                    return;
                                } else {
                                    m149769A();
                                    return;
                                }
                            }
                        }
                    }
                }
                this.f171918n = i3;
                iAddAndGet = this.f171908c.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (simpleQueue == null) {
                    simpleQueue = this.f171914j;
                }
                multicastSubscriptionArr = (MulticastSubscription[]) atomicReference.get();
                atomicReference2 = atomicReference;
            }
        }

        /* JADX INFO: renamed from: C */
        void m149771C(Throwable th) {
            for (MulticastSubscription multicastSubscription : (MulticastSubscription[]) this.f171909d.getAndSet(f171907p)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.f171919b.onError(th);
                }
            }
        }

        /* JADX INFO: renamed from: D */
        void m149772D(MulticastSubscription multicastSubscription) {
            MulticastSubscription[] multicastSubscriptionArr;
            MulticastSubscription[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = (MulticastSubscription[]) this.f171909d.get();
                int length = multicastSubscriptionArr.length;
                if (length == 0) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    } else if (multicastSubscriptionArr[i3] == multicastSubscription) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                if (length == 1) {
                    multicastSubscriptionArr2 = f171906o;
                } else {
                    MulticastSubscription[] multicastSubscriptionArr3 = new MulticastSubscription[length - 1];
                    System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr3, 0, i3);
                    System.arraycopy(multicastSubscriptionArr, i3 + 1, multicastSubscriptionArr3, i3, (length - i3) - 1);
                    multicastSubscriptionArr2 = multicastSubscriptionArr3;
                }
            } while (!AbstractC0565k.m3758a(this.f171909d, multicastSubscriptionArr, multicastSubscriptionArr2));
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171913i.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            SimpleQueue simpleQueue;
            SubscriptionHelper.m150419a(this.f171913i);
            if (this.f171908c.getAndIncrement() != 0 || (simpleQueue = this.f171914j) == null) {
                return;
            }
            simpleQueue.clear();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this.f171913i, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(3);
                    if (iMo149502j == 1) {
                        this.f171915k = iMo149502j;
                        this.f171914j = queueSubscription;
                        this.f171916l = true;
                        m149770B();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f171915k = iMo149502j;
                        this.f171914j = queueSubscription;
                        QueueDrainHelper.m150500j(subscription, this.f171910f);
                        return;
                    }
                }
                this.f171914j = QueueDrainHelper.m150493c(this.f171910f);
                QueueDrainHelper.m150500j(subscription, this.f171910f);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171916l) {
                return;
            }
            this.f171916l = true;
            m149770B();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171916l) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171917m = th;
            this.f171916l = true;
            m149770B();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171916l) {
                return;
            }
            if (this.f171915k != 0 || this.f171914j.offer(obj)) {
                m149770B();
            } else {
                ((Subscription) this.f171913i.get()).cancel();
                onError(new MissingBackpressureException());
            }
        }

        @Override // io.reactivex.Flowable
        /* JADX INFO: renamed from: w */
        protected void mo149380w(Subscriber subscriber) {
            MulticastSubscription multicastSubscription = new MulticastSubscription(subscriber, this);
            subscriber.mo149384e(multicastSubscription);
            if (m149773z(multicastSubscription)) {
                if (multicastSubscription.m149774a()) {
                    m149772D(multicastSubscription);
                    return;
                } else {
                    m149770B();
                    return;
                }
            }
            Throwable th = this.f171917m;
            if (th != null) {
                subscriber.onError(th);
            } else {
                subscriber.onComplete();
            }
        }

        /* JADX INFO: renamed from: z */
        boolean m149773z(MulticastSubscription multicastSubscription) {
            MulticastSubscription[] multicastSubscriptionArr;
            MulticastSubscription[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = (MulticastSubscription[]) this.f171909d.get();
                if (multicastSubscriptionArr == f171907p) {
                    return false;
                }
                int length = multicastSubscriptionArr.length;
                multicastSubscriptionArr2 = new MulticastSubscription[length + 1];
                System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
                multicastSubscriptionArr2[length] = multicastSubscription;
            } while (!AbstractC0565k.m3758a(this.f171909d, multicastSubscriptionArr, multicastSubscriptionArr2));
            return true;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class MulticastSubscription<T> extends AtomicLong implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171919b;

        /* JADX INFO: renamed from: c */
        final MulticastProcessor f171920c;

        /* JADX INFO: renamed from: d */
        long f171921d;

        MulticastSubscription(Subscriber subscriber, MulticastProcessor multicastProcessor) {
            this.f171919b = subscriber;
            this.f171920c = multicastProcessor;
        }

        /* JADX INFO: renamed from: a */
        public boolean m149774a() {
            return get() == Long.MIN_VALUE;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f171920c.m149772D(this);
                this.f171920c.m149770B();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150439b(this, j3);
                this.f171920c.m149770B();
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class OutputCanceller<R> implements FlowableSubscriber<R>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171922b;

        /* JADX INFO: renamed from: c */
        final MulticastProcessor f171923c;

        /* JADX INFO: renamed from: d */
        Subscription f171924d;

        OutputCanceller(Subscriber subscriber, MulticastProcessor multicastProcessor) {
            this.f171922b = subscriber;
            this.f171923c = multicastProcessor;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171924d.cancel();
            this.f171923c.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171924d, subscription)) {
                this.f171924d = subscription;
                this.f171922b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171922b.onComplete();
            this.f171923c.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171922b.onError(th);
            this.f171923c.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171922b.onNext(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f171924d.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        MulticastProcessor multicastProcessor = new MulticastProcessor(this.f171904f, this.f171905g);
        try {
            ((Publisher) ObjectHelper.m149532d(this.f171903d.apply(multicastProcessor), "selector returned a null Publisher")).mo149366f(new OutputCanceller(subscriber, multicastProcessor));
            this.f171006c.m149379v(multicastProcessor);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptySubscription.m150412b(th, subscriber);
        }
    }
}
