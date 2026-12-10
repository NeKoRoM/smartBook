package io.reactivex.processors;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Scheduler;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes9.dex */
public final class ReplayProcessor<T> extends FlowableProcessor<T> {

    /* JADX INFO: renamed from: g */
    private static final Object[] f175186g = new Object[0];

    /* JADX INFO: renamed from: h */
    static final ReplaySubscription[] f175187h = new ReplaySubscription[0];

    /* JADX INFO: renamed from: i */
    static final ReplaySubscription[] f175188i = new ReplaySubscription[0];

    /* JADX INFO: renamed from: c */
    final ReplayBuffer f175189c;

    /* JADX INFO: renamed from: d */
    boolean f175190d;

    /* JADX INFO: renamed from: f */
    final AtomicReference f175191f;

    /* JADX INFO: loaded from: classes4.dex */
    static final class Node<T> extends AtomicReference<Node<T>> {

        /* JADX INFO: renamed from: b */
        final Object f175192b;

        Node(Object obj) {
            this.f175192b = obj;
        }
    }

    interface ReplayBuffer<T> {
        /* JADX INFO: renamed from: a */
        void mo150570a(Object obj);

        /* JADX INFO: renamed from: b */
        void mo150571b();

        /* JADX INFO: renamed from: c */
        void mo150572c(ReplaySubscription replaySubscription);

        /* JADX INFO: renamed from: d */
        void mo150573d(Throwable th);
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class ReplaySubscription<T> extends AtomicInteger implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f175193b;

        /* JADX INFO: renamed from: c */
        final ReplayProcessor f175194c;

        /* JADX INFO: renamed from: d */
        Object f175195d;

        /* JADX INFO: renamed from: f */
        final AtomicLong f175196f = new AtomicLong();

        /* JADX INFO: renamed from: g */
        volatile boolean f175197g;

        /* JADX INFO: renamed from: h */
        long f175198h;

        ReplaySubscription(Subscriber subscriber, ReplayProcessor replayProcessor) {
            this.f175193b = subscriber;
            this.f175194c = replayProcessor;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f175197g) {
                return;
            }
            this.f175197g = true;
            this.f175194c.m150569B(this);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f175196f, j3);
                this.f175194c.f175189c.mo150572c(this);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> implements ReplayBuffer<T> {

        /* JADX INFO: renamed from: a */
        final int f175199a;

        /* JADX INFO: renamed from: b */
        final long f175200b;

        /* JADX INFO: renamed from: c */
        final TimeUnit f175201c;

        /* JADX INFO: renamed from: d */
        final Scheduler f175202d;

        /* JADX INFO: renamed from: e */
        int f175203e;

        /* JADX INFO: renamed from: f */
        volatile TimedNode f175204f;

        /* JADX INFO: renamed from: g */
        TimedNode f175205g;

        /* JADX INFO: renamed from: h */
        Throwable f175206h;

        /* JADX INFO: renamed from: i */
        volatile boolean f175207i;

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: a */
        public void mo150570a(Object obj) {
            TimedNode timedNode = new TimedNode(obj, this.f175202d.mo149431e(this.f175201c));
            TimedNode timedNode2 = this.f175205g;
            this.f175205g = timedNode;
            this.f175203e++;
            timedNode2.set(timedNode);
            m150575f();
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: b */
        public void mo150571b() {
            m150576g();
            this.f175207i = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: c */
        public void mo150572c(ReplaySubscription replaySubscription) {
            if (replaySubscription.getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = replaySubscription.f175193b;
            TimedNode<T> timedNodeM150574e = (TimedNode) replaySubscription.f175195d;
            if (timedNodeM150574e == null) {
                timedNodeM150574e = m150574e();
            }
            long j3 = replaySubscription.f175198h;
            int iAddAndGet = 1;
            do {
                long j4 = replaySubscription.f175196f.get();
                while (j3 != j4) {
                    if (replaySubscription.f175197g) {
                        replaySubscription.f175195d = null;
                        return;
                    }
                    boolean z2 = this.f175207i;
                    TimedNode<T> timedNode = timedNodeM150574e.get();
                    boolean z3 = timedNode == null;
                    if (z2 && z3) {
                        replaySubscription.f175195d = null;
                        replaySubscription.f175197g = true;
                        Throwable th = this.f175206h;
                        if (th == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th);
                            return;
                        }
                    }
                    if (z3) {
                        break;
                    }
                    subscriber.onNext(timedNode.f175214b);
                    j3++;
                    timedNodeM150574e = timedNode;
                }
                if (j3 == j4) {
                    if (replaySubscription.f175197g) {
                        replaySubscription.f175195d = null;
                        return;
                    }
                    if (this.f175207i && timedNodeM150574e.get() == null) {
                        replaySubscription.f175195d = null;
                        replaySubscription.f175197g = true;
                        Throwable th2 = this.f175206h;
                        if (th2 == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th2);
                            return;
                        }
                    }
                }
                replaySubscription.f175195d = timedNodeM150574e;
                replaySubscription.f175198h = j3;
                iAddAndGet = replaySubscription.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: d */
        public void mo150573d(Throwable th) {
            m150576g();
            this.f175206h = th;
            this.f175207i = true;
        }

        /* JADX INFO: renamed from: e */
        TimedNode m150574e() {
            TimedNode<T> timedNode;
            TimedNode<T> timedNode2 = this.f175204f;
            long jMo149431e = this.f175202d.mo149431e(this.f175201c) - this.f175200b;
            TimedNode<T> timedNode3 = timedNode2.get();
            while (true) {
                TimedNode<T> timedNode4 = timedNode3;
                timedNode = timedNode2;
                timedNode2 = timedNode4;
                if (timedNode2 == null || timedNode2.f175215c > jMo149431e) {
                    break;
                }
                timedNode3 = timedNode2.get();
            }
            return timedNode;
        }

        /* JADX INFO: renamed from: f */
        void m150575f() {
            int i3 = this.f175203e;
            if (i3 > this.f175199a) {
                this.f175203e = i3 - 1;
                this.f175204f = this.f175204f.get();
            }
            long jMo149431e = this.f175202d.mo149431e(this.f175201c) - this.f175200b;
            TimedNode<T> timedNode = this.f175204f;
            while (this.f175203e > 1) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    this.f175204f = timedNode;
                    return;
                } else if (timedNode2.f175215c > jMo149431e) {
                    this.f175204f = timedNode;
                    return;
                } else {
                    this.f175203e--;
                    timedNode = timedNode2;
                }
            }
            this.f175204f = timedNode;
        }

        /* JADX INFO: renamed from: g */
        void m150576g() {
            long jMo149431e = this.f175202d.mo149431e(this.f175201c) - this.f175200b;
            TimedNode<T> timedNode = this.f175204f;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    if (timedNode.f175214b != null) {
                        this.f175204f = new TimedNode(null, 0L);
                        return;
                    } else {
                        this.f175204f = timedNode;
                        return;
                    }
                }
                if (timedNode2.f175215c > jMo149431e) {
                    if (timedNode.f175214b == null) {
                        this.f175204f = timedNode;
                        return;
                    }
                    TimedNode timedNode3 = new TimedNode(null, 0L);
                    timedNode3.lazySet(timedNode.get());
                    this.f175204f = timedNode3;
                    return;
                }
                timedNode = timedNode2;
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class SizeBoundReplayBuffer<T> implements ReplayBuffer<T> {

        /* JADX INFO: renamed from: a */
        final int f175208a;

        /* JADX INFO: renamed from: b */
        int f175209b;

        /* JADX INFO: renamed from: c */
        volatile Node f175210c;

        /* JADX INFO: renamed from: d */
        Node f175211d;

        /* JADX INFO: renamed from: e */
        Throwable f175212e;

        /* JADX INFO: renamed from: f */
        volatile boolean f175213f;

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: a */
        public void mo150570a(Object obj) {
            Node node = new Node(obj);
            Node node2 = this.f175211d;
            this.f175211d = node;
            this.f175209b++;
            node2.set(node);
            m150577e();
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: b */
        public void mo150571b() {
            m150578f();
            this.f175213f = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: c */
        public void mo150572c(ReplaySubscription replaySubscription) {
            if (replaySubscription.getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = replaySubscription.f175193b;
            Node<T> node = (Node) replaySubscription.f175195d;
            if (node == null) {
                node = this.f175210c;
            }
            long j3 = replaySubscription.f175198h;
            int iAddAndGet = 1;
            do {
                long j4 = replaySubscription.f175196f.get();
                while (j3 != j4) {
                    if (replaySubscription.f175197g) {
                        replaySubscription.f175195d = null;
                        return;
                    }
                    boolean z2 = this.f175213f;
                    Node<T> node2 = node.get();
                    boolean z3 = node2 == null;
                    if (z2 && z3) {
                        replaySubscription.f175195d = null;
                        replaySubscription.f175197g = true;
                        Throwable th = this.f175212e;
                        if (th == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th);
                            return;
                        }
                    }
                    if (z3) {
                        break;
                    }
                    subscriber.onNext(node2.f175192b);
                    j3++;
                    node = node2;
                }
                if (j3 == j4) {
                    if (replaySubscription.f175197g) {
                        replaySubscription.f175195d = null;
                        return;
                    }
                    if (this.f175213f && node.get() == null) {
                        replaySubscription.f175195d = null;
                        replaySubscription.f175197g = true;
                        Throwable th2 = this.f175212e;
                        if (th2 == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th2);
                            return;
                        }
                    }
                }
                replaySubscription.f175195d = node;
                replaySubscription.f175198h = j3;
                iAddAndGet = replaySubscription.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: d */
        public void mo150573d(Throwable th) {
            this.f175212e = th;
            m150578f();
            this.f175213f = true;
        }

        /* JADX INFO: renamed from: e */
        void m150577e() {
            int i3 = this.f175209b;
            if (i3 > this.f175208a) {
                this.f175209b = i3 - 1;
                this.f175210c = this.f175210c.get();
            }
        }

        /* JADX INFO: renamed from: f */
        public void m150578f() {
            if (this.f175210c.f175192b != null) {
                Node node = new Node(null);
                node.lazySet(this.f175210c.get());
                this.f175210c = node;
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {

        /* JADX INFO: renamed from: b */
        final Object f175214b;

        /* JADX INFO: renamed from: c */
        final long f175215c;

        TimedNode(Object obj, long j3) {
            this.f175214b = obj;
            this.f175215c = j3;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class UnboundedReplayBuffer<T> implements ReplayBuffer<T> {

        /* JADX INFO: renamed from: a */
        final List f175216a;

        /* JADX INFO: renamed from: b */
        Throwable f175217b;

        /* JADX INFO: renamed from: c */
        volatile boolean f175218c;

        /* JADX INFO: renamed from: d */
        volatile int f175219d;

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: a */
        public void mo150570a(Object obj) {
            this.f175216a.add(obj);
            this.f175219d++;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: b */
        public void mo150571b() {
            this.f175218c = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: c */
        public void mo150572c(ReplaySubscription replaySubscription) {
            int iIntValue;
            if (replaySubscription.getAndIncrement() != 0) {
                return;
            }
            List list = this.f175216a;
            Subscriber subscriber = replaySubscription.f175193b;
            Integer num = (Integer) replaySubscription.f175195d;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                replaySubscription.f175195d = 0;
            }
            long j3 = replaySubscription.f175198h;
            int iAddAndGet = 1;
            do {
                long j4 = replaySubscription.f175196f.get();
                while (j3 != j4) {
                    if (replaySubscription.f175197g) {
                        replaySubscription.f175195d = null;
                        return;
                    }
                    boolean z2 = this.f175218c;
                    int i3 = this.f175219d;
                    if (z2 && iIntValue == i3) {
                        replaySubscription.f175195d = null;
                        replaySubscription.f175197g = true;
                        Throwable th = this.f175217b;
                        if (th == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th);
                            return;
                        }
                    }
                    if (iIntValue == i3) {
                        break;
                    }
                    subscriber.onNext(list.get(iIntValue));
                    iIntValue++;
                    j3++;
                }
                if (j3 == j4) {
                    if (replaySubscription.f175197g) {
                        replaySubscription.f175195d = null;
                        return;
                    }
                    boolean z3 = this.f175218c;
                    int i4 = this.f175219d;
                    if (z3 && iIntValue == i4) {
                        replaySubscription.f175195d = null;
                        replaySubscription.f175197g = true;
                        Throwable th2 = this.f175217b;
                        if (th2 == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th2);
                            return;
                        }
                    }
                }
                replaySubscription.f175195d = Integer.valueOf(iIntValue);
                replaySubscription.f175198h = j3;
                iAddAndGet = replaySubscription.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* JADX INFO: renamed from: d */
        public void mo150573d(Throwable th) {
            this.f175217b = th;
            this.f175218c = true;
        }
    }

    /* JADX INFO: renamed from: A */
    boolean m150568A(ReplaySubscription replaySubscription) {
        ReplaySubscription[] replaySubscriptionArr;
        ReplaySubscription[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = (ReplaySubscription[]) this.f175191f.get();
            if (replaySubscriptionArr == f175188i) {
                return false;
            }
            int length = replaySubscriptionArr.length;
            replaySubscriptionArr2 = new ReplaySubscription[length + 1];
            System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr2, 0, length);
            replaySubscriptionArr2[length] = replaySubscription;
        } while (!AbstractC0565k.m3758a(this.f175191f, replaySubscriptionArr, replaySubscriptionArr2));
        return true;
    }

    /* JADX INFO: renamed from: B */
    void m150569B(ReplaySubscription replaySubscription) {
        ReplaySubscription[] replaySubscriptionArr;
        ReplaySubscription[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = (ReplaySubscription[]) this.f175191f.get();
            if (replaySubscriptionArr == f175188i || replaySubscriptionArr == f175187h) {
                return;
            }
            int length = replaySubscriptionArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (replaySubscriptionArr[i3] == replaySubscription) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                replaySubscriptionArr2 = f175187h;
            } else {
                ReplaySubscription[] replaySubscriptionArr3 = new ReplaySubscription[length - 1];
                System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr3, 0, i3);
                System.arraycopy(replaySubscriptionArr, i3 + 1, replaySubscriptionArr3, i3, (length - i3) - 1);
                replaySubscriptionArr2 = replaySubscriptionArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175191f, replaySubscriptionArr, replaySubscriptionArr2));
    }

    @Override // org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (this.f175190d) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f175190d) {
            return;
        }
        this.f175190d = true;
        ReplayBuffer replayBuffer = this.f175189c;
        replayBuffer.mo150571b();
        for (ReplaySubscription replaySubscription : (ReplaySubscription[]) this.f175191f.getAndSet(f175188i)) {
            replayBuffer.mo150572c(replaySubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175190d) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175190d = true;
        ReplayBuffer replayBuffer = this.f175189c;
        replayBuffer.mo150573d(th);
        for (ReplaySubscription replaySubscription : (ReplaySubscription[]) this.f175191f.getAndSet(f175188i)) {
            replayBuffer.mo150572c(replaySubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175190d) {
            return;
        }
        ReplayBuffer replayBuffer = this.f175189c;
        replayBuffer.mo150570a(obj);
        for (ReplaySubscription replaySubscription : (ReplaySubscription[]) this.f175191f.get()) {
            replayBuffer.mo150572c(replaySubscription);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        ReplaySubscription replaySubscription = new ReplaySubscription(subscriber, this);
        subscriber.mo149384e(replaySubscription);
        if (m150568A(replaySubscription) && replaySubscription.f175197g) {
            m150569B(replaySubscription);
        } else {
            this.f175189c.mo150572c(replaySubscription);
        }
    }
}
