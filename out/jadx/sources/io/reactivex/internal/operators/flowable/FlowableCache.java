package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowableCache<T> extends AbstractFlowableWithUpstream<T, T> implements FlowableSubscriber<T> {

    /* JADX INFO: renamed from: n */
    static final CacheSubscription[] f171170n = new CacheSubscription[0];

    /* JADX INFO: renamed from: o */
    static final CacheSubscription[] f171171o = new CacheSubscription[0];

    /* JADX INFO: renamed from: d */
    final AtomicBoolean f171172d;

    /* JADX INFO: renamed from: f */
    final int f171173f;

    /* JADX INFO: renamed from: g */
    final AtomicReference f171174g;

    /* JADX INFO: renamed from: h */
    volatile long f171175h;

    /* JADX INFO: renamed from: i */
    final Node f171176i;

    /* JADX INFO: renamed from: j */
    Node f171177j;

    /* JADX INFO: renamed from: k */
    int f171178k;

    /* JADX INFO: renamed from: l */
    Throwable f171179l;

    /* JADX INFO: renamed from: m */
    volatile boolean f171180m;

    /* JADX INFO: loaded from: classes12.dex */
    static final class CacheSubscription<T> extends AtomicInteger implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171181b;

        /* JADX INFO: renamed from: c */
        final FlowableCache f171182c;

        /* JADX INFO: renamed from: d */
        final AtomicLong f171183d = new AtomicLong();

        /* JADX INFO: renamed from: f */
        Node f171184f;

        /* JADX INFO: renamed from: g */
        int f171185g;

        /* JADX INFO: renamed from: h */
        long f171186h;

        CacheSubscription(Subscriber subscriber, FlowableCache flowableCache) {
            this.f171181b = subscriber;
            this.f171182c = flowableCache;
            this.f171184f = flowableCache.f171176i;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171183d.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f171182c.m149607A(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150439b(this.f171183d, j3);
                this.f171182c.m149608B(this);
            }
        }
    }

    static final class Node<T> {

        /* JADX INFO: renamed from: a */
        final Object[] f171187a;

        /* JADX INFO: renamed from: b */
        volatile Node f171188b;

        Node(int i3) {
            this.f171187a = new Object[i3];
        }
    }

    /* JADX INFO: renamed from: A */
    void m149607A(CacheSubscription cacheSubscription) {
        CacheSubscription[] cacheSubscriptionArr;
        CacheSubscription[] cacheSubscriptionArr2;
        do {
            cacheSubscriptionArr = (CacheSubscription[]) this.f171174g.get();
            int length = cacheSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (cacheSubscriptionArr[i3] == cacheSubscription) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                cacheSubscriptionArr2 = f171170n;
            } else {
                CacheSubscription[] cacheSubscriptionArr3 = new CacheSubscription[length - 1];
                System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr3, 0, i3);
                System.arraycopy(cacheSubscriptionArr, i3 + 1, cacheSubscriptionArr3, i3, (length - i3) - 1);
                cacheSubscriptionArr2 = cacheSubscriptionArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f171174g, cacheSubscriptionArr, cacheSubscriptionArr2));
    }

    /* JADX INFO: renamed from: B */
    void m149608B(CacheSubscription cacheSubscription) {
        if (cacheSubscription.getAndIncrement() != 0) {
            return;
        }
        long j3 = cacheSubscription.f171186h;
        int i3 = cacheSubscription.f171185g;
        Node node = cacheSubscription.f171184f;
        AtomicLong atomicLong = cacheSubscription.f171183d;
        Subscriber subscriber = cacheSubscription.f171181b;
        int i4 = this.f171173f;
        int iAddAndGet = 1;
        while (true) {
            boolean z2 = this.f171180m;
            boolean z3 = this.f171175h == j3;
            if (z2 && z3) {
                cacheSubscription.f171184f = null;
                Throwable th = this.f171179l;
                if (th != null) {
                    subscriber.onError(th);
                    return;
                } else {
                    subscriber.onComplete();
                    return;
                }
            }
            if (!z3) {
                long j4 = atomicLong.get();
                if (j4 == Long.MIN_VALUE) {
                    cacheSubscription.f171184f = null;
                    return;
                } else if (j4 != j3) {
                    if (i3 == i4) {
                        node = node.f171188b;
                        i3 = 0;
                    }
                    subscriber.onNext(node.f171187a[i3]);
                    i3++;
                    j3++;
                }
            }
            cacheSubscription.f171186h = j3;
            cacheSubscription.f171185g = i3;
            cacheSubscription.f171184f = node;
            iAddAndGet = cacheSubscription.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        this.f171180m = true;
        for (CacheSubscription cacheSubscription : (CacheSubscription[]) this.f171174g.getAndSet(f171171o)) {
            m149608B(cacheSubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.f171180m) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f171179l = th;
        this.f171180m = true;
        for (CacheSubscription cacheSubscription : (CacheSubscription[]) this.f171174g.getAndSet(f171171o)) {
            m149608B(cacheSubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        int i3 = this.f171178k;
        if (i3 == this.f171173f) {
            Node node = new Node(i3);
            node.f171187a[0] = obj;
            this.f171178k = 1;
            this.f171177j.f171188b = node;
            this.f171177j = node;
        } else {
            this.f171177j.f171187a[i3] = obj;
            this.f171178k = i3 + 1;
        }
        this.f171175h++;
        for (CacheSubscription cacheSubscription : (CacheSubscription[]) this.f171174g.get()) {
            m149608B(cacheSubscription);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        CacheSubscription cacheSubscription = new CacheSubscription(subscriber, this);
        subscriber.mo149384e(cacheSubscription);
        m149609z(cacheSubscription);
        if (this.f171172d.get() || !this.f171172d.compareAndSet(false, true)) {
            m149608B(cacheSubscription);
        } else {
            this.f171006c.m149379v(this);
        }
    }

    /* JADX INFO: renamed from: z */
    void m149609z(CacheSubscription cacheSubscription) {
        CacheSubscription[] cacheSubscriptionArr;
        CacheSubscription[] cacheSubscriptionArr2;
        do {
            cacheSubscriptionArr = (CacheSubscription[]) this.f171174g.get();
            if (cacheSubscriptionArr == f171171o) {
                return;
            }
            int length = cacheSubscriptionArr.length;
            cacheSubscriptionArr2 = new CacheSubscription[length + 1];
            System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr2, 0, length);
            cacheSubscriptionArr2[length] = cacheSubscription;
        } while (!AbstractC0565k.m3758a(this.f171174g, cacheSubscriptionArr, cacheSubscriptionArr2));
    }
}
