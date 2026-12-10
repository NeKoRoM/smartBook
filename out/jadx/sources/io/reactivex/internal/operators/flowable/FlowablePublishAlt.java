package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
public final class FlowablePublishAlt<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, ResettableConnectable {

    /* JADX INFO: renamed from: c */
    final Publisher f171885c;

    /* JADX INFO: renamed from: d */
    final int f171886d;

    /* JADX INFO: renamed from: f */
    final AtomicReference f171887f;

    /* JADX INFO: loaded from: classes6.dex */
    static final class InnerSubscription<T> extends AtomicLong implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171888b;

        /* JADX INFO: renamed from: c */
        final PublishConnection f171889c;

        /* JADX INFO: renamed from: d */
        long f171890d;

        InnerSubscription(Subscriber subscriber, PublishConnection publishConnection) {
            this.f171888b = subscriber;
            this.f171889c = publishConnection;
        }

        /* JADX INFO: renamed from: a */
        public boolean m149763a() {
            return get() == Long.MIN_VALUE;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f171889c.m149767f(this);
                this.f171889c.m149766c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            BackpressureHelper.m150439b(this, j3);
            this.f171889c.m149766c();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class PublishConnection<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: m */
        static final InnerSubscription[] f171891m = new InnerSubscription[0];

        /* JADX INFO: renamed from: n */
        static final InnerSubscription[] f171892n = new InnerSubscription[0];

        /* JADX INFO: renamed from: b */
        final AtomicReference f171893b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f171894c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final AtomicBoolean f171895d = new AtomicBoolean();

        /* JADX INFO: renamed from: f */
        final AtomicReference f171896f = new AtomicReference(f171891m);

        /* JADX INFO: renamed from: g */
        final int f171897g;

        /* JADX INFO: renamed from: h */
        volatile SimpleQueue f171898h;

        /* JADX INFO: renamed from: i */
        int f171899i;

        /* JADX INFO: renamed from: j */
        volatile boolean f171900j;

        /* JADX INFO: renamed from: k */
        Throwable f171901k;

        /* JADX INFO: renamed from: l */
        int f171902l;

        PublishConnection(AtomicReference atomicReference, int i3) {
            this.f171893b = atomicReference;
            this.f171897g = i3;
        }

        /* JADX INFO: renamed from: a */
        boolean m149764a(InnerSubscription innerSubscription) {
            InnerSubscription[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            do {
                innerSubscriptionArr = (InnerSubscription[]) this.f171896f.get();
                if (innerSubscriptionArr == f171892n) {
                    return false;
                }
                int length = innerSubscriptionArr.length;
                innerSubscriptionArr2 = new InnerSubscription[length + 1];
                System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr2, 0, length);
                innerSubscriptionArr2[length] = innerSubscription;
            } while (!AbstractC0565k.m3758a(this.f171896f, innerSubscriptionArr, innerSubscriptionArr2));
            return true;
        }

        /* JADX INFO: renamed from: b */
        boolean m149765b(boolean z2, boolean z3) {
            if (!z2 || !z3) {
                return false;
            }
            Throwable th = this.f171901k;
            if (th != null) {
                m149768g(th);
                return true;
            }
            for (InnerSubscription innerSubscription : (InnerSubscription[]) this.f171896f.getAndSet(f171892n)) {
                if (!innerSubscription.m149763a()) {
                    innerSubscription.f171888b.onComplete();
                }
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        void m149766c() {
            if (getAndIncrement() != 0) {
                return;
            }
            SimpleQueue simpleQueue = this.f171898h;
            int i3 = this.f171902l;
            int i4 = this.f171897g;
            int i5 = i4 - (i4 >> 2);
            boolean z2 = this.f171899i != 1;
            int iAddAndGet = 1;
            SimpleQueue simpleQueue2 = simpleQueue;
            int i6 = i3;
            while (true) {
                if (simpleQueue2 != null) {
                    InnerSubscription[] innerSubscriptionArr = (InnerSubscription[]) this.f171896f.get();
                    long jMin = Long.MAX_VALUE;
                    boolean z3 = false;
                    for (InnerSubscription innerSubscription : innerSubscriptionArr) {
                        long j3 = innerSubscription.get();
                        if (j3 != Long.MIN_VALUE) {
                            jMin = Math.min(j3 - innerSubscription.f171890d, jMin);
                            z3 = true;
                        }
                    }
                    long j4 = 0;
                    if (!z3) {
                        jMin = 0;
                    }
                    while (true) {
                        if (jMin != j4) {
                            boolean z4 = this.f171900j;
                            try {
                                Object objPoll = simpleQueue2.poll();
                                boolean z5 = objPoll == null;
                                if (m149765b(z4, z5)) {
                                    return;
                                }
                                if (!z5) {
                                    for (InnerSubscription innerSubscription2 : innerSubscriptionArr) {
                                        if (!innerSubscription2.m149763a()) {
                                            innerSubscription2.f171888b.onNext(objPoll);
                                            innerSubscription2.f171890d++;
                                        }
                                    }
                                    if (z2 && (i6 = i6 + 1) == i5) {
                                        ((Subscription) this.f171894c.get()).request(i5);
                                        i6 = 0;
                                    }
                                    jMin--;
                                    if (innerSubscriptionArr == this.f171896f.get()) {
                                        j4 = 0;
                                    }
                                }
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                ((Subscription) this.f171894c.get()).cancel();
                                simpleQueue2.clear();
                                this.f171900j = true;
                                m149768g(th);
                                return;
                            }
                        }
                        if (m149765b(this.f171900j, simpleQueue2.isEmpty())) {
                            return;
                        }
                    }
                }
                this.f171902l = i6;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (simpleQueue2 == null) {
                    simpleQueue2 = this.f171898h;
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171896f.get() == f171892n;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171896f.getAndSet(f171892n);
            AbstractC0565k.m3758a(this.f171893b, this, null);
            SubscriptionHelper.m150419a(this.f171894c);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this.f171894c, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f171899i = iMo149502j;
                        this.f171898h = queueSubscription;
                        this.f171900j = true;
                        m149766c();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f171899i = iMo149502j;
                        this.f171898h = queueSubscription;
                        subscription.request(this.f171897g);
                        return;
                    }
                }
                this.f171898h = new SpscArrayQueue(this.f171897g);
                subscription.request(this.f171897g);
            }
        }

        /* JADX INFO: renamed from: f */
        void m149767f(InnerSubscription innerSubscription) {
            InnerSubscription[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            do {
                innerSubscriptionArr = (InnerSubscription[]) this.f171896f.get();
                int length = innerSubscriptionArr.length;
                if (length == 0) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    } else if (innerSubscriptionArr[i3] == innerSubscription) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriptionArr2 = f171891m;
                } else {
                    InnerSubscription[] innerSubscriptionArr3 = new InnerSubscription[length - 1];
                    System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr3, 0, i3);
                    System.arraycopy(innerSubscriptionArr, i3 + 1, innerSubscriptionArr3, i3, (length - i3) - 1);
                    innerSubscriptionArr2 = innerSubscriptionArr3;
                }
            } while (!AbstractC0565k.m3758a(this.f171896f, innerSubscriptionArr, innerSubscriptionArr2));
        }

        /* JADX INFO: renamed from: g */
        void m149768g(Throwable th) {
            for (InnerSubscription innerSubscription : (InnerSubscription[]) this.f171896f.getAndSet(f171892n)) {
                if (!innerSubscription.m149763a()) {
                    innerSubscription.f171888b.onError(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171900j = true;
            m149766c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171900j) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171901k = th;
            this.f171900j = true;
            m149766c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171899i != 0 || this.f171898h.offer(obj)) {
                m149766c();
            } else {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            }
        }
    }

    @Override // io.reactivex.internal.disposables.ResettableConnectable
    /* JADX INFO: renamed from: c */
    public void mo149504c(Disposable disposable) {
        AbstractC0565k.m3758a(this.f171887f, (PublishConnection) disposable, null);
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        PublishConnection publishConnection;
        while (true) {
            publishConnection = (PublishConnection) this.f171887f.get();
            if (publishConnection != null) {
                break;
            }
            PublishConnection publishConnection2 = new PublishConnection(this.f171887f, this.f171886d);
            if (AbstractC0565k.m3758a(this.f171887f, publishConnection, publishConnection2)) {
                publishConnection = publishConnection2;
                break;
            }
        }
        InnerSubscription innerSubscription = new InnerSubscription(subscriber, publishConnection);
        subscriber.mo149384e(innerSubscription);
        if (publishConnection.m149764a(innerSubscription)) {
            if (innerSubscription.m149763a()) {
                publishConnection.m149767f(innerSubscription);
                return;
            } else {
                publishConnection.m149766c();
                return;
            }
        }
        Throwable th = publishConnection.f171901k;
        if (th != null) {
            subscriber.onError(th);
        } else {
            subscriber.onComplete();
        }
    }

    @Override // io.reactivex.flowables.ConnectableFlowable
    /* JADX INFO: renamed from: z */
    public void mo149475z(Consumer consumer) {
        PublishConnection publishConnection;
        while (true) {
            publishConnection = (PublishConnection) this.f171887f.get();
            if (publishConnection != null && !publishConnection.mo149435d()) {
                break;
            }
            PublishConnection publishConnection2 = new PublishConnection(this.f171887f, this.f171886d);
            if (AbstractC0565k.m3758a(this.f171887f, publishConnection, publishConnection2)) {
                publishConnection = publishConnection2;
                break;
            }
        }
        boolean z2 = false;
        if (!publishConnection.f171895d.get() && publishConnection.f171895d.compareAndSet(false, true)) {
            z2 = true;
        }
        try {
            consumer.accept(publishConnection);
            if (z2) {
                this.f171885c.mo149366f(publishConnection);
            }
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            throw ExceptionHelper.m150459e(th);
        }
    }
}
