package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.GroupedFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.EmptyComponent;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes13.dex */
public final class FlowableGroupBy<T, K, V> extends AbstractFlowableWithUpstream<T, GroupedFlowable<K, V>> {

    /* JADX INFO: renamed from: d */
    final Function f171588d;

    /* JADX INFO: renamed from: f */
    final Function f171589f;

    /* JADX INFO: renamed from: g */
    final int f171590g;

    /* JADX INFO: renamed from: h */
    final boolean f171591h;

    /* JADX INFO: renamed from: i */
    final Function f171592i;

    /* JADX INFO: loaded from: classes4.dex */
    static final class EvictionAction<K, V> implements Consumer<GroupedUnicast<K, V>> {

        /* JADX INFO: renamed from: b */
        final Queue f171593b;

        EvictionAction(Queue queue) {
            this.f171593b = queue;
        }

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(GroupedUnicast groupedUnicast) {
            this.f171593b.offer(groupedUnicast);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<GroupedFlowable<K, V>> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: s */
        static final Object f171594s = new Object();

        /* JADX INFO: renamed from: b */
        final Subscriber f171595b;

        /* JADX INFO: renamed from: c */
        final Function f171596c;

        /* JADX INFO: renamed from: d */
        final Function f171597d;

        /* JADX INFO: renamed from: f */
        final int f171598f;

        /* JADX INFO: renamed from: g */
        final boolean f171599g;

        /* JADX INFO: renamed from: h */
        final Map f171600h;

        /* JADX INFO: renamed from: i */
        final SpscLinkedArrayQueue f171601i;

        /* JADX INFO: renamed from: j */
        final Queue f171602j;

        /* JADX INFO: renamed from: k */
        Subscription f171603k;

        /* JADX INFO: renamed from: l */
        final AtomicBoolean f171604l = new AtomicBoolean();

        /* JADX INFO: renamed from: m */
        final AtomicLong f171605m = new AtomicLong();

        /* JADX INFO: renamed from: n */
        final AtomicInteger f171606n = new AtomicInteger(1);

        /* JADX INFO: renamed from: o */
        Throwable f171607o;

        /* JADX INFO: renamed from: p */
        volatile boolean f171608p;

        /* JADX INFO: renamed from: q */
        boolean f171609q;

        /* JADX INFO: renamed from: r */
        boolean f171610r;

        public GroupBySubscriber(Subscriber subscriber, Function function, Function function2, int i3, boolean z2, Map map, Queue queue) {
            this.f171595b = subscriber;
            this.f171596c = function;
            this.f171597d = function2;
            this.f171598f = i3;
            this.f171599g = z2;
            this.f171600h = map;
            this.f171602j = queue;
            this.f171601i = new SpscLinkedArrayQueue(i3);
        }

        /* JADX INFO: renamed from: o */
        private void m149692o() {
            if (this.f171602j != null) {
                int i3 = 0;
                while (true) {
                    GroupedUnicast groupedUnicast = (GroupedUnicast) this.f171602j.poll();
                    if (groupedUnicast == null) {
                        break;
                    }
                    groupedUnicast.onComplete();
                    i3++;
                }
                if (i3 != 0) {
                    this.f171606n.addAndGet(-i3);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m149693c() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.f171610r) {
                m149696p();
            } else {
                m149697q();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171604l.compareAndSet(false, true)) {
                m149692o();
                if (this.f171606n.decrementAndGet() == 0) {
                    this.f171603k.cancel();
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f171601i.clear();
        }

        /* JADX INFO: renamed from: d */
        public void m149694d(Object obj) {
            if (obj == null) {
                obj = f171594s;
            }
            this.f171600h.remove(obj);
            if (this.f171606n.decrementAndGet() == 0) {
                this.f171603k.cancel();
                if (this.f171610r || getAndIncrement() != 0) {
                    return;
                }
                this.f171601i.clear();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171603k, subscription)) {
                this.f171603k = subscription;
                this.f171595b.mo149384e(this);
                subscription.request(this.f171598f);
            }
        }

        /* JADX INFO: renamed from: i */
        boolean m149695i(boolean z2, boolean z3, Subscriber subscriber, SpscLinkedArrayQueue spscLinkedArrayQueue) {
            if (this.f171604l.get()) {
                spscLinkedArrayQueue.clear();
                return true;
            }
            if (this.f171599g) {
                if (!z2 || !z3) {
                    return false;
                }
                Throwable th = this.f171607o;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            if (!z2) {
                return false;
            }
            Throwable th2 = this.f171607o;
            if (th2 != null) {
                spscLinkedArrayQueue.clear();
                subscriber.onError(th2);
                return true;
            }
            if (!z3) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f171601i.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.f171610r = true;
            return 2;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171609q) {
                return;
            }
            Iterator<V> it = this.f171600h.values().iterator();
            while (it.hasNext()) {
                ((GroupedUnicast) it.next()).onComplete();
            }
            this.f171600h.clear();
            Queue queue = this.f171602j;
            if (queue != null) {
                queue.clear();
            }
            this.f171609q = true;
            this.f171608p = true;
            m149693c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171609q) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171609q = true;
            Iterator<V> it = this.f171600h.values().iterator();
            while (it.hasNext()) {
                ((GroupedUnicast) it.next()).onError(th);
            }
            this.f171600h.clear();
            Queue queue = this.f171602j;
            if (queue != null) {
                queue.clear();
            }
            this.f171607o = th;
            this.f171608p = true;
            m149693c();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            boolean z2;
            if (this.f171609q) {
                return;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171601i;
            try {
                Object objApply = this.f171596c.apply(obj);
                Object obj2 = objApply != null ? objApply : f171594s;
                GroupedUnicast groupedUnicastM149699z = (GroupedUnicast) this.f171600h.get(obj2);
                if (groupedUnicastM149699z != null) {
                    z2 = false;
                } else {
                    if (this.f171604l.get()) {
                        return;
                    }
                    groupedUnicastM149699z = GroupedUnicast.m149699z(objApply, this.f171598f, this, this.f171599g);
                    this.f171600h.put(obj2, groupedUnicastM149699z);
                    this.f171606n.getAndIncrement();
                    z2 = true;
                }
                try {
                    groupedUnicastM149699z.onNext(ObjectHelper.m149532d(this.f171597d.apply(obj), "The valueSelector returned null"));
                    m149692o();
                    if (z2) {
                        spscLinkedArrayQueue.offer(groupedUnicastM149699z);
                        m149693c();
                    }
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f171603k.cancel();
                    onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f171603k.cancel();
                onError(th2);
            }
        }

        /* JADX INFO: renamed from: p */
        void m149696p() {
            Throwable th;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171601i;
            Subscriber subscriber = this.f171595b;
            int iAddAndGet = 1;
            while (!this.f171604l.get()) {
                boolean z2 = this.f171608p;
                if (z2 && !this.f171599g && (th = this.f171607o) != null) {
                    spscLinkedArrayQueue.clear();
                    subscriber.onError(th);
                    return;
                }
                subscriber.onNext(null);
                if (z2) {
                    Throwable th2 = this.f171607o;
                    if (th2 != null) {
                        subscriber.onError(th2);
                        return;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: q */
        void m149697q() {
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171601i;
            Subscriber subscriber = this.f171595b;
            int iAddAndGet = 1;
            do {
                long j3 = this.f171605m.get();
                long j4 = 0;
                while (j4 != j3) {
                    boolean z2 = this.f171608p;
                    GroupedFlowable groupedFlowable = (GroupedFlowable) spscLinkedArrayQueue.poll();
                    boolean z3 = groupedFlowable == null;
                    if (m149695i(z2, z3, subscriber, spscLinkedArrayQueue)) {
                        return;
                    }
                    if (z3) {
                        break;
                    }
                    subscriber.onNext(groupedFlowable);
                    j4++;
                }
                if (j4 == j3 && m149695i(this.f171608p, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue)) {
                    return;
                }
                if (j4 != 0) {
                    if (j3 != Long.MAX_VALUE) {
                        this.f171605m.addAndGet(-j4);
                    }
                    this.f171603k.request(j4);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public GroupedFlowable poll() {
            return (GroupedFlowable) this.f171601i.poll();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171605m, j3);
                m149693c();
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class GroupedUnicast<K, T> extends GroupedFlowable<K, T> {

        /* JADX INFO: renamed from: d */
        final State f171611d;

        protected GroupedUnicast(Object obj, State state) {
            super(obj);
            this.f171611d = state;
        }

        /* JADX INFO: renamed from: z */
        public static GroupedUnicast m149699z(Object obj, int i3, GroupBySubscriber groupBySubscriber, boolean z2) {
            return new GroupedUnicast(obj, new State(i3, groupBySubscriber, obj, z2));
        }

        public void onComplete() {
            this.f171611d.onComplete();
        }

        public void onError(Throwable th) {
            this.f171611d.onError(th);
        }

        public void onNext(Object obj) {
            this.f171611d.onNext(obj);
        }

        @Override // io.reactivex.Flowable
        /* JADX INFO: renamed from: w */
        protected void mo149380w(Subscriber subscriber) {
            this.f171611d.mo149366f(subscriber);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class State<T, K> extends BasicIntQueueSubscription<T> implements Publisher<T> {

        /* JADX INFO: renamed from: b */
        final Object f171612b;

        /* JADX INFO: renamed from: c */
        final SpscLinkedArrayQueue f171613c;

        /* JADX INFO: renamed from: d */
        final GroupBySubscriber f171614d;

        /* JADX INFO: renamed from: f */
        final boolean f171615f;

        /* JADX INFO: renamed from: h */
        volatile boolean f171617h;

        /* JADX INFO: renamed from: i */
        Throwable f171618i;

        /* JADX INFO: renamed from: m */
        boolean f171622m;

        /* JADX INFO: renamed from: n */
        int f171623n;

        /* JADX INFO: renamed from: g */
        final AtomicLong f171616g = new AtomicLong();

        /* JADX INFO: renamed from: j */
        final AtomicBoolean f171619j = new AtomicBoolean();

        /* JADX INFO: renamed from: k */
        final AtomicReference f171620k = new AtomicReference();

        /* JADX INFO: renamed from: l */
        final AtomicBoolean f171621l = new AtomicBoolean();

        State(int i3, GroupBySubscriber groupBySubscriber, Object obj, boolean z2) {
            this.f171613c = new SpscLinkedArrayQueue(i3);
            this.f171614d = groupBySubscriber;
            this.f171612b = obj;
            this.f171615f = z2;
        }

        /* JADX INFO: renamed from: c */
        void m149700c() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.f171622m) {
                m149702i();
            } else {
                m149703o();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171619j.compareAndSet(false, true)) {
                this.f171614d.m149694d(this.f171612b);
                m149700c();
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171613c;
            while (spscLinkedArrayQueue.poll() != null) {
                this.f171623n++;
            }
            m149704p();
        }

        /* JADX INFO: renamed from: d */
        boolean m149701d(boolean z2, boolean z3, Subscriber subscriber, boolean z4, long j3) {
            if (this.f171619j.get()) {
                while (this.f171613c.poll() != null) {
                    j3++;
                }
                if (j3 != 0) {
                    this.f171614d.f171603k.request(j3);
                }
                return true;
            }
            if (!z2) {
                return false;
            }
            if (z4) {
                if (!z3) {
                    return false;
                }
                Throwable th = this.f171618i;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f171618i;
            if (th2 != null) {
                this.f171613c.clear();
                subscriber.onError(th2);
                return true;
            }
            if (!z3) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // org.reactivestreams.Publisher
        /* JADX INFO: renamed from: f */
        public void mo149366f(Subscriber subscriber) {
            if (!this.f171621l.compareAndSet(false, true)) {
                EmptySubscription.m150412b(new IllegalStateException("Only one Subscriber allowed!"), subscriber);
                return;
            }
            subscriber.mo149384e(this);
            this.f171620k.lazySet(subscriber);
            m149700c();
        }

        /* JADX INFO: renamed from: i */
        void m149702i() {
            Throwable th;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171613c;
            Subscriber subscriber = (Subscriber) this.f171620k.get();
            int iAddAndGet = 1;
            while (true) {
                if (subscriber != null) {
                    if (this.f171619j.get()) {
                        return;
                    }
                    boolean z2 = this.f171617h;
                    if (z2 && !this.f171615f && (th = this.f171618i) != null) {
                        spscLinkedArrayQueue.clear();
                        subscriber.onError(th);
                        return;
                    }
                    subscriber.onNext(null);
                    if (z2) {
                        Throwable th2 = this.f171618i;
                        if (th2 != null) {
                            subscriber.onError(th2);
                            return;
                        } else {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (subscriber == null) {
                    subscriber = (Subscriber) this.f171620k.get();
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            if (!this.f171613c.isEmpty()) {
                return false;
            }
            m149704p();
            return true;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.f171622m = true;
            return 2;
        }

        /* JADX INFO: renamed from: o */
        void m149703o() {
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171613c;
            boolean z2 = this.f171615f;
            Subscriber subscriber = (Subscriber) this.f171620k.get();
            int iAddAndGet = 1;
            while (true) {
                if (subscriber != null) {
                    long j3 = this.f171616g.get();
                    long j4 = 0;
                    while (j4 != j3) {
                        boolean z3 = this.f171617h;
                        Object objPoll = spscLinkedArrayQueue.poll();
                        boolean z4 = objPoll == null;
                        long j5 = j4;
                        if (m149701d(z3, z4, subscriber, z2, j4)) {
                            return;
                        }
                        if (z4) {
                            j4 = j5;
                            break;
                        } else {
                            subscriber.onNext(objPoll);
                            j4 = j5 + 1;
                        }
                    }
                    if (j4 == j3) {
                        long j6 = j4;
                        if (m149701d(this.f171617h, spscLinkedArrayQueue.isEmpty(), subscriber, z2, j4)) {
                            return;
                        } else {
                            j4 = j6;
                        }
                    }
                    if (j4 != 0) {
                        if (j3 != Long.MAX_VALUE) {
                            this.f171616g.addAndGet(-j4);
                        }
                        this.f171614d.f171603k.request(j4);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (subscriber == null) {
                    subscriber = (Subscriber) this.f171620k.get();
                }
            }
        }

        public void onComplete() {
            this.f171617h = true;
            m149700c();
        }

        public void onError(Throwable th) {
            this.f171618i = th;
            this.f171617h = true;
            m149700c();
        }

        public void onNext(Object obj) {
            this.f171613c.offer(obj);
            m149700c();
        }

        /* JADX INFO: renamed from: p */
        void m149704p() {
            int i3 = this.f171623n;
            if (i3 != 0) {
                this.f171623n = 0;
                this.f171614d.f171603k.request(i3);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f171613c.poll();
            if (objPoll != null) {
                this.f171623n++;
                return objPoll;
            }
            m149704p();
            return null;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171616g, j3);
                m149700c();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map concurrentHashMap;
        try {
            if (this.f171592i == null) {
                concurrentHashMap = new ConcurrentHashMap();
                concurrentLinkedQueue = null;
            } else {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                concurrentHashMap = (Map) this.f171592i.apply(new EvictionAction(concurrentLinkedQueue));
            }
            this.f171006c.m149379v(new GroupBySubscriber(subscriber, this.f171588d, this.f171589f, this.f171590g, this.f171591h, concurrentHashMap, concurrentLinkedQueue));
        } catch (Exception e3) {
            Exceptions.m149474b(e3);
            subscriber.mo149384e(EmptyComponent.INSTANCE);
            subscriber.onError(e3);
        }
    }
}
